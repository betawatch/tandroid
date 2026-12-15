// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class ev0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, int i, long j, long j2, TL_bots.BotVerifierSettings botVerifierSettings, zu0 zu0Var) {
        String str;
        TLRPC.Chat chat;
        if (j2 >= 0) {
            TLRPC.User X1 = mj7.s1(i).X1(Long.valueOf(j2));
            str = tlc.l(X1);
            chat = X1;
        } else {
            TLRPC.Chat M0 = mj7.s1(i).M0(Long.valueOf(-j2));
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
        int M = bm.M(28.0f);
        int M2 = bm.M(28.0f);
        int i2 = eyb.Li;
        ShapeDrawable Z = eyb.Z(M, M2, eyb.v0(null, i2, false));
        czb M3 = gzb.M(i2);
        frameLayout2.setBackground(Z);
        gzb.j(frameLayout2, Z, M3, null, null);
        mf0 mf0Var = new mf0(activity);
        mf0Var.setRoundRadius(bm.M(28.0f));
        ad0 ad0Var = new ad0((ayb) null);
        ad0Var.k(chat);
        mf0Var.g(chat, ad0Var);
        frameLayout2.addView(mf0Var, j3f.e(28, 28, 51));
        mf0 mf0Var2 = new mf0(activity);
        mf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(eyb.v0(null, eyb.t9, false), PorterDuff.Mode.SRC_IN));
        mf0Var2.setAnimatedEmojiDrawable(qm.m(i, botVerifierSettings.icon, null, 3));
        frameLayout2.addView(mf0Var2, j3f.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        wva wvaVar = new wva(activity);
        gzb.W(wvaVar, eyb.d5, null);
        wvaVar.setTextSize(13);
        wvaVar.setEllipsizeByGradient(true);
        wvaVar.l(str, false);
        wvaVar.setWidthWrapContent(true);
        frameLayout2.addView(wvaVar, j3f.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        frameLayout.addView(frameLayout2, j3f.d(-2, -2.0f, 17, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean[] zArr = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M02 = ii6.M0(2131752972, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M02;
        deVar.U = ii6.M0(j2 >= 0 ? 2131752973 : 2131752974, null);
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        alertDialog$Builder.j(ii6.M0(2131745963, null), new cv0(zArr, i, j, j2, zu0Var));
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }
}
