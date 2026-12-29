// default package

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class abi implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ abi(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(Message message) {
        int i = message.arg1;
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 30);
            sb.append("Received response to request: ");
            sb.append(i);
            Log.d("MessengerIpcClient", sb.toString());
        }
        fdi fdiVar = (fdi) this.b;
        synchronized (fdiVar) {
            SparseArray sparseArray = fdiVar.e;
            ygi ygiVar = (ygi) sparseArray.get(i);
            if (ygiVar == null) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            fdiVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                ygiVar.c(new y50("Not supported by GmsCore", null));
                return true;
            }
            switch (ygiVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        ygiVar.b(null);
                        return true;
                    }
                    ygiVar.c(new y50("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    ygiVar.b(bundle);
                    return true;
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.a) {
            case 0:
                return a(message);
            default:
                int i = message.what;
                if (i == 0) {
                    efi efiVar = (efi) this.b;
                    synchronized (efiVar.a) {
                        s8i s8iVar = (s8i) message.obj;
                        cbi cbiVar = (cbi) efiVar.a.get(s8iVar);
                        if (cbiVar != null && cbiVar.a.isEmpty()) {
                            if (cbiVar.c) {
                                s8i s8iVar2 = cbiVar.e;
                                efi efiVar2 = cbiVar.h;
                                efiVar2.c.removeMessages(1, s8iVar2);
                                efiVar2.d.Q(efiVar2.b, cbiVar);
                                cbiVar.c = false;
                                cbiVar.b = (byte) 2;
                            }
                            efiVar.a.remove(s8iVar);
                        }
                    }
                } else {
                    if (i != 1) {
                        return false;
                    }
                    efi efiVar3 = (efi) this.b;
                    synchronized (efiVar3.a) {
                        s8i s8iVar3 = (s8i) message.obj;
                        cbi cbiVar2 = (cbi) efiVar3.a.get(s8iVar3);
                        if (cbiVar2 != null && cbiVar2.b == 3) {
                            String valueOf = String.valueOf(s8iVar3);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = cbiVar2.f;
                            if (componentName == null) {
                                s8iVar3.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = s8iVar3.b;
                                ryh.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            cbiVar2.onServiceDisconnected(componentName);
                        }
                    }
                }
                return true;
        }
    }
}
