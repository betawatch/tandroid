// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class hu0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, int i, long j, long j2, TL_bots.BotVerifierSettings botVerifierSettings, cu0 cu0Var) {
        String str;
        TLRPC.Chat chat;
        if (j2 >= 0) {
            TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(j2));
            str = ogc.l(X1);
            chat = X1;
        } else {
            TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-j2));
            if (M0 == null) {
                str = "";
                chat = M0;
            } else {
                str = M0.title;
                chat = M0;
            }
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = gl.M(28.0f);
        int M2 = gl.M(28.0f);
        int i2 = ctb.Ti;
        ShapeDrawable c0 = ctb.c0(M, M2, ctb.w0(null, i2, false));
        wtb M3 = aub.M(i2);
        frameLayout2.setBackground(c0);
        aub.j(frameLayout2, c0, M3, null, null);
        ne0 ne0Var = new ne0(activity);
        ne0Var.setRoundRadius(gl.M(28.0f));
        bc0 bc0Var = new bc0((ysb) null);
        bc0Var.k(chat);
        ne0Var.g(chat, bc0Var);
        frameLayout2.addView(ne0Var, uxe.e(28, 28, 51));
        ne0 ne0Var2 = new ne0(activity);
        ne0Var2.setEmojiColorFilter(new PorterDuffColorFilter(ctb.w0(null, ctb.z9, false), PorterDuff.Mode.SRC_IN));
        ne0Var2.setAnimatedEmojiDrawable(vl.m(i, botVerifierSettings.icon, null, 3));
        frameLayout2.addView(ne0Var2, uxe.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        dra draVar = new dra(activity);
        aub.W(draVar, ctb.j5, null);
        draVar.setTextSize(13);
        draVar.setEllipsizeByGradient(true);
        draVar.l(str, false);
        draVar.setWidthWrapContent(true);
        frameLayout2.addView(draVar, uxe.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        frameLayout.addView(frameLayout2, uxe.d(-2, -2.0f, 17, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean[] zArr = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M02 = ve6.M0(2131752970, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M02;
        hdVar.U = ve6.M0(j2 >= 0 ? 2131752971 : 2131752972, null);
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
        alertDialog$Builder.j(ve6.M0(2131746040, null), new fu0(zArr, i, j, j2, cu0Var));
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }
}
