// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class na3 implements ha6, ha9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ na3(uj ujVar, int i, mj8 mj8Var, mj8 mj8Var2) {
        this.b = ujVar;
        this.a = i;
    }

    @Override // ha9
    public final boolean d(int i, View view) {
        v79 v79Var;
        w79 w79Var = (w79) this.b;
        if (this.a == 5 || (v79Var = w79Var.h0) == null || !(view instanceof u79)) {
            return false;
        }
        v79Var.a(w79Var, ((u79) view).e, true, false);
        return true;
    }

    @Override // ha6
    public final void invoke(Object obj) {
        uj ujVar = (uj) this.b;
        vj vjVar = (vj) obj;
        vjVar.getClass();
        vjVar.y(ujVar, this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ na3(w79 w79Var, int i) {
        this.b = w79Var;
        this.a = i;
    }
}
