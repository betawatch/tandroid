// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class kmd implements me9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ lpd b;
    public final /* synthetic */ String c;
    public final /* synthetic */ pe9 d;

    public /* synthetic */ kmd(lpd lpdVar, pe9 pe9Var, String str) {
        this.b = lpdVar;
        this.d = pe9Var;
        this.c = str;
    }

    @Override // me9
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        pe9 pe9Var = this.d;
        String str = this.c;
        lpd lpdVar = this.b;
        trf trfVar = (trf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                x1f.j("Not active connection", lpdVar.G != 1);
                if (pe9Var != null) {
                    jhd jhdVar = (jhd) trfVar.k();
                    Parcel R = jhdVar.R();
                    R.writeString(str);
                    jhdVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                break;
            default:
                x1f.j("Not active connection", lpdVar.G != 1);
                jhd jhdVar2 = (jhd) trfVar.k();
                Parcel R2 = jhdVar2.R();
                R2.writeString(str);
                jhdVar2.W(R2, 12);
                if (pe9Var != null) {
                    jhd jhdVar3 = (jhd) trfVar.k();
                    Parcel R3 = jhdVar3.R();
                    R3.writeString(str);
                    jhdVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                break;
        }
    }

    public /* synthetic */ kmd(lpd lpdVar, String str, pe9 pe9Var) {
        this.b = lpdVar;
        this.c = str;
        this.d = pe9Var;
    }
}
