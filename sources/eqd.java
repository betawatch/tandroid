// default package

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class eqd implements vh9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xsd b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ eqd(xsd xsdVar, String str, String str2, byte b) {
        this.a = b;
        this.b = xsdVar;
        this.c = str;
        this.d = str2;
    }

    @Override // vh9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                xsd xsdVar = this.b;
                String str = this.c;
                String str2 = this.d;
                hvf hvfVar = (hvf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                o5f.j("Not connected to device", xsdVar.G == 2);
                vkd vkdVar = (vkd) hvfVar.k();
                Parcel R = vkdVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = fud.a;
                R.writeInt(0);
                vkdVar.W(R, 14);
                synchronized (xsdVar.s) {
                    if (xsdVar.p != null) {
                        xsdVar.i(2477);
                    }
                    xsdVar.p = taskCompletionSource;
                }
                return;
            default:
                xsd xsdVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                hvf hvfVar2 = (hvf) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = xsdVar2.C;
                long incrementAndGet = xsdVar2.r.incrementAndGet();
                o5f.j("Not connected to device", xsdVar2.G == 2);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    vkd vkdVar2 = (vkd) hvfVar2.k();
                    Parcel R2 = vkdVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    vkdVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
