// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class evd implements pk9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ fyd b;
    public final /* synthetic */ String c;
    public final /* synthetic */ sk9 d;

    public /* synthetic */ evd(fyd fydVar, sk9 sk9Var, String str) {
        this.b = fydVar;
        this.d = sk9Var;
        this.c = str;
    }

    @Override // pk9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        sk9 sk9Var = this.d;
        String str = this.c;
        fyd fydVar = this.b;
        n0g n0gVar = (n0g) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                raf.j("Not active connection", fydVar.G != 1);
                if (sk9Var != null) {
                    cqd cqdVar = (cqd) n0gVar.k();
                    Parcel R = cqdVar.R();
                    R.writeString(str);
                    cqdVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                break;
            default:
                raf.j("Not active connection", fydVar.G != 1);
                cqd cqdVar2 = (cqd) n0gVar.k();
                Parcel R2 = cqdVar2.R();
                R2.writeString(str);
                cqdVar2.W(R2, 12);
                if (sk9Var != null) {
                    cqd cqdVar3 = (cqd) n0gVar.k();
                    Parcel R3 = cqdVar3.R();
                    R3.writeString(str);
                    cqdVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                break;
        }
    }

    public /* synthetic */ evd(fyd fydVar, String str, sk9 sk9Var) {
        this.b = fydVar;
        this.c = str;
        this.d = sk9Var;
    }
}
