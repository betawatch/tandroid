// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class mv0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, int i, long j, long j2, TL_bots.BotVerifierSettings botVerifierSettings, hv0 hv0Var) {
        String str;
        bxb bxbVar;
        if (j2 >= 0) {
            k2d b2 = mk7.w1(i).b2(Long.valueOf(j2));
            str = faf.l(b2);
            bxbVar = b2;
        } else {
            bxb O0 = mk7.w1(i).O0(Long.valueOf(-j2));
            if (O0 == null) {
                str = "";
                bxbVar = O0;
            } else {
                str = O0.title;
                bxbVar = O0;
            }
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = nm.M(28.0f);
        int M2 = nm.M(28.0f);
        int i2 = yle.Li;
        ShapeDrawable a0 = yle.a0(M, M2, yle.v0(null, i2, false));
        wme M3 = ane.M(i2);
        frameLayout2.setBackground(a0);
        ane.j(frameLayout2, a0, M3, null, null);
        cg0 cg0Var = new cg0(activity);
        cg0Var.setRoundRadius(nm.M(28.0f));
        sd0 sd0Var = new sd0((ule) null);
        sd0Var.n(bxbVar);
        cg0Var.g(bxbVar, sd0Var);
        frameLayout2.addView(cg0Var, euh.e(28, 28, 51));
        cg0 cg0Var2 = new cg0(activity);
        cg0Var2.setEmojiColorFilter(new PorterDuffColorFilter(yle.v0(null, yle.t9, false), PorterDuff.Mode.SRC_IN));
        cg0Var2.setAnimatedEmojiDrawable(cn.m(i, botVerifierSettings.icon, null, 3));
        frameLayout2.addView(cg0Var2, euh.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        bwa bwaVar = new bwa(activity);
        ane.W(bwaVar, yle.d5, null);
        bwaVar.setTextSize(13);
        bwaVar.setEllipsizeByGradient(true);
        bwaVar.l(str, false);
        bwaVar.setWidthWrapContent(true);
        frameLayout2.addView(bwaVar, euh.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        frameLayout.addView(frameLayout2, euh.d(-2, -2.0f, 17, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean[] zArr = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = fj6.M0(2131752940, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(j2 >= 0 ? 2131752941 : 2131752942, null);
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        alertDialog$Builder.j(fj6.M0(2131745852, null), new kv0(zArr, i, j, j2, hv0Var));
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }
}
