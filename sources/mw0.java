// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class mw0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, int i, long j, long j2, TL_bots.BotVerifierSettings botVerifierSettings, hw0 hw0Var) {
        String str;
        TLRPC.Chat chat;
        if (j2 >= 0) {
            TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(j2));
            str = nee.l(b2);
            chat = b2;
        } else {
            TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-j2));
            if (O0 == null) {
                str = "";
                chat = O0;
            } else {
                str = O0.title;
                chat = O0;
            }
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = an.M(28.0f);
        int M2 = an.M(28.0f);
        int i2 = fqd.Li;
        ShapeDrawable a0 = fqd.a0(M, M2, fqd.v0(null, i2, false));
        drd M3 = hrd.M(i2);
        frameLayout2.setBackground(a0);
        hrd.j(frameLayout2, a0, M3, null, null);
        vg0 vg0Var = new vg0(activity);
        vg0Var.setRoundRadius(an.M(28.0f));
        je0 je0Var = new je0((bqd) null);
        je0Var.k(chat);
        vg0Var.g(chat, je0Var);
        frameLayout2.addView(vg0Var, hyg.e(28, 28, 51));
        vg0 vg0Var2 = new vg0(activity);
        vg0Var2.setEmojiColorFilter(new PorterDuffColorFilter(fqd.v0(null, fqd.t9, false), PorterDuff.Mode.SRC_IN));
        vg0Var2.setAnimatedEmojiDrawable(pn.m(i, botVerifierSettings.icon, null, 3));
        frameLayout2.addView(vg0Var2, hyg.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        j4b j4bVar = new j4b(activity);
        hrd.W(j4bVar, fqd.d5, null);
        j4bVar.setTextSize(13);
        j4bVar.setEllipsizeByGradient(true);
        j4bVar.l(str, false);
        j4bVar.setWidthWrapContent(true);
        frameLayout2.addView(j4bVar, hyg.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        frameLayout.addView(frameLayout2, hyg.d(-2, -2.0f, 17, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean[] zArr = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = oo6.M0(2131752940, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.M0(j2 >= 0 ? 2131752941 : 2131752942, null);
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        alertDialog$Builder.j(oo6.M0(2131745885, null), new kw0(zArr, i, j, j2, hw0Var));
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }
}
