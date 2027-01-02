// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class hj9 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new hj9());
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r2 instanceof gkc) == false) goto L10;
     */
    @Override // yef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        ij9 ij9Var = (ij9) view;
        em0 em0Var = (em0) zefVar.H;
        ii9 ii9Var = (ii9) zefVar.I;
        ArrayList arrayList = ij9Var.H;
        ij9Var.a = em0Var;
        ij9Var.R = ii9Var;
        ij9Var.c(em0Var);
        if (em0Var != null) {
            em0 em0Var2 = ij9Var.a;
            if (em0Var2 != null) {
                oic oicVar = em0Var2.b;
                if (!(oicVar instanceof bjc)) {
                }
            }
            if (em0Var.g == null) {
                em0Var.g = new x17();
            }
        }
        ij9Var.p();
        ij9Var.w.e();
        if (ij9Var.d0 >= arrayList.size()) {
            ij9Var.d0 = Math.max(0, arrayList.size() - 1);
        }
        ij9Var.e0 = 0.0f;
        ij9Var.b0.f(true, ij9Var.m() ? 1.0f : 0.0f);
        ij9Var.q(false);
        ij9Var.requestLayout();
        ij9Var.invalidate();
    }

    @Override // yef
    public final boolean c(zef zefVar, zef zefVar2) {
        return zefVar.d == zefVar2.d;
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        ij9 ij9Var = new ij9(context, aveVar);
        ij9Var.setBackground(new zg9(eve.u0(eve.X5, aveVar)));
        return ij9Var;
    }

    @Override // yef
    public final boolean e(zef zefVar, zef zefVar2) {
        return zefVar.d == zefVar2.d;
    }

    @Override // yef
    public final boolean f() {
        return false;
    }
}
