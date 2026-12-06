// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fc3 implements pc6, sd9, nd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fc3(ik ikVar, int i, wm8 wm8Var, wm8 wm8Var2) {
        this.b = ikVar;
        this.a = i;
    }

    @Override // sd9
    public final boolean d(int i, View view) {
        hb9 hb9Var;
        ib9 ib9Var = (ib9) this.b;
        if (this.a == 5 || (hb9Var = ib9Var.h0) == null || !(view instanceof gb9)) {
            return false;
        }
        hb9Var.p(ib9Var, ((gb9) view).e, true, false);
        return true;
    }

    @Override // pc6
    public final void invoke(Object obj) {
        ik ikVar = (ik) this.b;
        jk jkVar = (jk) obj;
        jkVar.getClass();
        jkVar.y(ikVar, this.a);
    }

    @Override // nd9
    public final int run() {
        jwa jwaVar = (jwa) this.b;
        return jwaVar.a.H1(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fc3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
