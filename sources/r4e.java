// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class r4e implements ir9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ r7e b;
    public final /* synthetic */ String c;
    public final /* synthetic */ lr9 d;

    public /* synthetic */ r4e(r7e r7eVar, lr9 lr9Var, String str) {
        this.b = r7eVar;
        this.d = lr9Var;
        this.c = str;
    }

    @Override // ir9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        lr9 lr9Var = this.d;
        String str = this.c;
        r7e r7eVar = this.b;
        x9g x9gVar = (x9g) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                zkf.j("Not active connection", r7eVar.G != 1);
                if (lr9Var != null) {
                    szd szdVar = (szd) x9gVar.k();
                    Parcel R = szdVar.R();
                    R.writeString(str);
                    szdVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                break;
            default:
                zkf.j("Not active connection", r7eVar.G != 1);
                szd szdVar2 = (szd) x9gVar.k();
                Parcel R2 = szdVar2.R();
                R2.writeString(str);
                szdVar2.W(R2, 12);
                if (lr9Var != null) {
                    szd szdVar3 = (szd) x9gVar.k();
                    Parcel R3 = szdVar3.R();
                    R3.writeString(str);
                    szdVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                break;
        }
    }

    public /* synthetic */ r4e(r7e r7eVar, String str, lr9 lr9Var) {
        this.b = r7eVar;
        this.c = str;
        this.d = lr9Var;
    }
}
