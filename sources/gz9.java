// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class gz9 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new gz9());
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r2 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockSlideshow) == false) goto L10;
     */
    @Override // yqc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        hz9 hz9Var = (hz9) view;
        mm0 mm0Var = (mm0) zqcVar.H;
        dy9 dy9Var = (dy9) zqcVar.I;
        ArrayList arrayList = hz9Var.H;
        hz9Var.a = mm0Var;
        hz9Var.R = dy9Var;
        hz9Var.c(mm0Var);
        if (mm0Var != null) {
            mm0 mm0Var2 = hz9Var.a;
            if (mm0Var2 != null) {
                TL_iv.PageBlock pageBlock = mm0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockCollage)) {
                }
            }
            if (mm0Var.g == null) {
                mm0Var.g = new nc7();
            }
        }
        hz9Var.p();
        hz9Var.w.b();
        if (hz9Var.d0 >= arrayList.size()) {
            hz9Var.d0 = Math.max(0, arrayList.size() - 1);
        }
        hz9Var.e0 = 0.0f;
        hz9Var.b0.e(true, hz9Var.m() ? 1.0f : 0.0f);
        hz9Var.q(false);
        hz9Var.requestLayout();
        hz9Var.invalidate();
    }

    @Override // yqc
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.d == zqcVar2.d;
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        hz9 hz9Var = new hz9(context, f6cVar);
        hz9Var.setBackground(new qw9(j6c.u0(j6c.X5, f6cVar)));
        return hz9Var;
    }

    @Override // yqc
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.d == zqcVar2.d;
    }

    @Override // yqc
    public final boolean f() {
        return false;
    }
}
