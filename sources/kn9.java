// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class kn9 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new kn9());
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r2 instanceof olc) == false) goto L10;
     */
    @Override // zef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        ln9 ln9Var = (ln9) view;
        hm0 hm0Var = (hm0) affVar.H;
        hm9 hm9Var = (hm9) affVar.I;
        ArrayList arrayList = ln9Var.H;
        ln9Var.a = hm0Var;
        ln9Var.R = hm9Var;
        ln9Var.c(hm0Var);
        if (hm0Var != null) {
            hm0 hm0Var2 = ln9Var.a;
            if (hm0Var2 != null) {
                wjc wjcVar = hm0Var2.b;
                if (!(wjcVar instanceof jkc)) {
                }
            }
            if (hm0Var.g == null) {
                hm0Var.g = new f47();
            }
        }
        ln9Var.p();
        ln9Var.w.f();
        if (ln9Var.d0 >= arrayList.size()) {
            ln9Var.d0 = Math.max(0, arrayList.size() - 1);
        }
        ln9Var.e0 = 0.0f;
        ln9Var.b0.f(true, ln9Var.n() ? 1.0f : 0.0f);
        ln9Var.q(false);
        ln9Var.requestLayout();
        ln9Var.invalidate();
    }

    @Override // zef
    public final boolean c(aff affVar, aff affVar2) {
        return affVar.d == affVar2.d;
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        ln9 ln9Var = new ln9(context, wueVar);
        ln9Var.setBackground(new wk9(ave.u0(ave.X5, wueVar)));
        return ln9Var;
    }

    @Override // zef
    public final boolean e(aff affVar, aff affVar2) {
        return affVar.d == affVar2.d;
    }

    @Override // zef
    public final boolean f() {
        return false;
    }
}
