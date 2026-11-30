// default package

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class tcf implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tcf(Object obj, byte b) {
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
        zef zefVar = (zef) this.b;
        synchronized (zefVar) {
            SparseArray sparseArray = zefVar.e;
            rif rifVar = (rif) sparseArray.get(i);
            if (rifVar == null) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            zefVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                rifVar.c(new v30("Not supported by GmsCore", null));
                return true;
            }
            switch (rifVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        rifVar.b(null);
                        return true;
                    }
                    rifVar.c(new v30("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    rifVar.b(bundle);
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
                    xgf xgfVar = (xgf) this.b;
                    synchronized (xgfVar.a) {
                        laf lafVar = (laf) message.obj;
                        vcf vcfVar = (vcf) xgfVar.a.get(lafVar);
                        if (vcfVar != null && vcfVar.a.isEmpty()) {
                            if (vcfVar.c) {
                                laf lafVar2 = vcfVar.e;
                                xgf xgfVar2 = vcfVar.h;
                                xgfVar2.c.removeMessages(1, lafVar2);
                                xgfVar2.d.K(xgfVar2.b, vcfVar);
                                vcfVar.c = false;
                                vcfVar.b = (byte) 2;
                            }
                            xgfVar.a.remove(lafVar);
                        }
                    }
                } else {
                    if (i != 1) {
                        return false;
                    }
                    xgf xgfVar3 = (xgf) this.b;
                    synchronized (xgfVar3.a) {
                        laf lafVar3 = (laf) message.obj;
                        vcf vcfVar2 = (vcf) xgfVar3.a.get(lafVar3);
                        if (vcfVar2 != null && vcfVar2.b == 3) {
                            String valueOf = String.valueOf(lafVar3);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = vcfVar2.f;
                            if (componentName == null) {
                                lafVar3.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = lafVar3.b;
                                vye.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            vcfVar2.onServiceDisconnected(componentName);
                        }
                    }
                }
                return true;
        }
    }
}
