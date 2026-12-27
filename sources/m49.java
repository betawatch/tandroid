// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class m49 implements id9 {
    public final /* synthetic */ byte a = 1;
    public final id9 b;
    public final yo4 c;

    public m49(yo4 yo4Var, id9 id9Var) {
        this.c = yo4Var;
        this.b = id9Var;
    }

    @Override // jd9
    public final Object get() {
        byte b = this.a;
        yo4 yo4Var = this.c;
        id9 id9Var = this.b;
        switch (b) {
            case 0:
                return new l49((Context) yo4Var.b, (kge) id9Var.get());
            default:
                return new nq9((rt) id9Var.get(), (b23) yo4Var.b);
        }
    }

    public m49(id9 id9Var, yo4 yo4Var) {
        this.b = id9Var;
        this.c = yo4Var;
    }
}
