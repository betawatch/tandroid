// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ak9 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new ak9());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        z77 z77Var;
        f47 f47Var;
        bk9 bk9Var = (bk9) view;
        hm0 hm0Var = (hm0) affVar.H;
        jm9 jm9Var = (jm9) affVar.I;
        bk9Var.a = hm0Var;
        bk9Var.W = jm9Var;
        bk9Var.Q = rf6.a0;
        bk9Var.c(hm0Var);
        bk9Var.J.f();
        TLRPC.Document j = bk9Var.j();
        if (bk9Var.b0 != j) {
            bk9Var.b0 = j;
            if (j == null) {
                z77Var = null;
            } else {
                thc thcVar = new thc();
                thcVar.out = true;
                thcVar.id = -Long.valueOf(j.id).hashCode();
                thcVar.peer_id = new wnc();
                wnc wncVar = new wnc();
                thcVar.from_id = wncVar;
                bnc bncVar = thcVar.peer_id;
                int i = bk9Var.n;
                long e = zhf.h(i).e();
                bncVar.user_id = e;
                wncVar.user_id = e;
                thcVar.date = (int) (System.currentTimeMillis() / 1000);
                thcVar.message = "";
                rfc rfcVar = new rfc();
                thcVar.media = rfcVar;
                rfcVar.flags |= 3;
                rfcVar.document = j;
                thcVar.flags |= 768;
                hm0 hm0Var2 = bk9Var.a;
                if (hm0Var2 != null && (f47Var = hm0Var2.g) != null && !TextUtils.isEmpty(f47Var.e)) {
                    thcVar.attachPath = bk9Var.a.g.e;
                }
                z77Var = new z77(i, thcVar, false, true);
            }
            bk9Var.a0 = z77Var;
        }
        bk9Var.h(j);
        bk9Var.l();
        if (bk9Var.R) {
            bk9Var.n(false);
        }
        bk9Var.requestLayout();
        bk9Var.invalidate();
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        bk9 bk9Var = new bk9(i, wueVar, context);
        bk9Var.setBackground(new wk9(ave.u0(ave.X5, wueVar)));
        bk9Var.d0 = true;
        return bk9Var;
    }

    @Override // zef
    public final boolean f() {
        return false;
    }
}
