// default package

import android.text.Layout;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ok9 implements pj7 {
    public final pk9 a;
    public final eqe b;

    public ok9(pk9 pk9Var, eqe eqeVar) {
        this.a = pk9Var;
        this.b = eqeVar;
    }

    @Override // pj7
    public final Layout a() {
        dqe dqeVar = this.b.b;
        if (dqeVar == null) {
            return null;
        }
        return dqeVar.a();
    }

    @Override // pj7
    public final boolean e() {
        return this.a.Q;
    }

    @Override // pj7
    public final View g() {
        return null;
    }

    @Override // pj7
    public final String h() {
        return this.a.P;
    }
}
