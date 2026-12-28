// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class mv0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, int i, long j, long j2, TL_bots.BotVerifierSettings botVerifierSettings, hv0 hv0Var) {
        String str;
        tub tubVar;
        if (j2 >= 0) {
            qzc b2 = gj7.w1(i).b2(Long.valueOf(j2));
            str = n6f.l(b2);
            tubVar = b2;
        } else {
            tub O0 = gj7.w1(i).O0(Long.valueOf(-j2));
            if (O0 == null) {
                str = "";
                tubVar = O0;
            } else {
                str = O0.title;
                tubVar = O0;
            }
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = nm.M(28.0f);
        int M2 = nm.M(28.0f);
        int i2 = aje.Li;
        ShapeDrawable a0 = aje.a0(M, M2, aje.v0(null, i2, false));
        yje M3 = cke.M(i2);
        frameLayout2.setBackground(a0);
        cke.j(frameLayout2, a0, M3, null, null);
        cg0 cg0Var = new cg0(activity);
        cg0Var.setRoundRadius(nm.M(28.0f));
        sd0 sd0Var = new sd0((wie) null);
        sd0Var.n(tubVar);
        cg0Var.g(tubVar, sd0Var);
        frameLayout2.addView(cg0Var, nqh.e(28, 28, 51));
        cg0 cg0Var2 = new cg0(activity);
        cg0Var2.setEmojiColorFilter(new PorterDuffColorFilter(aje.v0(null, aje.t9, false), PorterDuff.Mode.SRC_IN));
        cg0Var2.setAnimatedEmojiDrawable(cn.m(i, botVerifierSettings.icon, null, 3));
        frameLayout2.addView(cg0Var2, nqh.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        hua huaVar = new hua(activity);
        cke.W(huaVar, aje.d5, null);
        huaVar.setTextSize(13);
        huaVar.setEllipsizeByGradient(true);
        huaVar.l(str, false);
        huaVar.setWidthWrapContent(true);
        frameLayout2.addView(huaVar, nqh.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        frameLayout.addView(frameLayout2, nqh.d(-2, -2.0f, 17, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean[] zArr = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = ki6.M0(2131752940, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(j2 >= 0 ? 2131752941 : 2131752942, null);
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        alertDialog$Builder.j(ki6.M0(2131745885, null), new kv0(zArr, i, j, j2, hv0Var));
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }
}
