// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class akd implements kc9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ and b;
    public final /* synthetic */ String c;
    public final /* synthetic */ nc9 d;

    public /* synthetic */ akd(and andVar, nc9 nc9Var, String str) {
        this.b = andVar;
        this.d = nc9Var;
        this.c = str;
    }

    @Override // kc9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        nc9 nc9Var = this.d;
        String str = this.c;
        and andVar = this.b;
        kpf kpfVar = (kpf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                hze.j("Not active connection", andVar.G != 1);
                if (nc9Var != null) {
                    zed zedVar = (zed) kpfVar.k();
                    Parcel R = zedVar.R();
                    R.writeString(str);
                    zedVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                break;
            default:
                hze.j("Not active connection", andVar.G != 1);
                zed zedVar2 = (zed) kpfVar.k();
                Parcel R2 = zedVar2.R();
                R2.writeString(str);
                zedVar2.W(R2, 12);
                if (nc9Var != null) {
                    zed zedVar3 = (zed) kpfVar.k();
                    Parcel R3 = zedVar3.R();
                    R3.writeString(str);
                    zedVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                break;
        }
    }

    public /* synthetic */ akd(and andVar, String str, nc9 nc9Var) {
        this.b = andVar;
        this.c = str;
        this.d = nc9Var;
    }
}
