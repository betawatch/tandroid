// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class eg9 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new eg9());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        n57 n57Var;
        x17 x17Var;
        fg9 fg9Var = (fg9) view;
        em0 em0Var = (em0) zefVar.H;
        ki9 ki9Var = (ki9) zefVar.I;
        fg9Var.a = em0Var;
        fg9Var.W = ki9Var;
        fg9Var.Q = md6.a0;
        fg9Var.c(em0Var);
        fg9Var.J.e();
        dsb j = fg9Var.j();
        if (fg9Var.b0 != j) {
            fg9Var.b0 = j;
            if (j == null) {
                n57Var = null;
            } else {
                lgc lgcVar = new lgc();
                lgcVar.out = true;
                lgcVar.id = -Long.valueOf(j.id).hashCode();
                lgcVar.peer_id = new umc();
                umc umcVar = new umc();
                lgcVar.from_id = umcVar;
                ylc ylcVar = lgcVar.peer_id;
                int i = fg9Var.n;
                long e = yhf.h(i).e();
                ylcVar.user_id = e;
                umcVar.user_id = e;
                lgcVar.date = (int) (System.currentTimeMillis() / 1000);
                lgcVar.message = "";
                kec kecVar = new kec();
                lgcVar.media = kecVar;
                kecVar.flags |= 3;
                kecVar.document = j;
                lgcVar.flags |= 768;
                em0 em0Var2 = fg9Var.a;
                if (em0Var2 != null && (x17Var = em0Var2.g) != null && !TextUtils.isEmpty(x17Var.e)) {
                    lgcVar.attachPath = fg9Var.a.g.e;
                }
                n57Var = new n57(i, lgcVar, false, true);
            }
            fg9Var.a0 = n57Var;
        }
        fg9Var.h(j);
        fg9Var.l();
        if (fg9Var.R) {
            fg9Var.m(false);
        }
        fg9Var.requestLayout();
        fg9Var.invalidate();
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        fg9 fg9Var = new fg9(i, aveVar, context);
        fg9Var.setBackground(new zg9(eve.u0(eve.X5, aveVar)));
        fg9Var.d0 = true;
        return fg9Var;
    }

    @Override // yef
    public final boolean f() {
        return false;
    }
}
