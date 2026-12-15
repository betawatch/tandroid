// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class ev0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, int i, long j, long j2, TL_bots.BotVerifierSettings botVerifierSettings, zu0 zu0Var) {
        String str;
        TLRPC.Chat chat;
        if (j2 >= 0) {
            TLRPC.User X1 = oj7.s1(i).X1(Long.valueOf(j2));
            str = wlc.l(X1);
            chat = X1;
        } else {
            TLRPC.Chat M0 = oj7.s1(i).M0(Long.valueOf(-j2));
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
        int i2 = gyb.Li;
        ShapeDrawable Z = gyb.Z(M, M2, gyb.v0(null, i2, false));
        ezb M3 = izb.M(i2);
        frameLayout2.setBackground(Z);
        izb.j(frameLayout2, Z, M3, null, null);
        mf0 mf0Var = new mf0(activity);
        mf0Var.setRoundRadius(bm.M(28.0f));
        ad0 ad0Var = new ad0((cyb) null);
        ad0Var.k(chat);
        mf0Var.g(chat, ad0Var);
        frameLayout2.addView(mf0Var, l3f.e(28, 28, 51));
        mf0 mf0Var2 = new mf0(activity);
        mf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(gyb.v0(null, gyb.t9, false), PorterDuff.Mode.SRC_IN));
        mf0Var2.setAnimatedEmojiDrawable(qm.m(i, botVerifierSettings.icon, null, 3));
        frameLayout2.addView(mf0Var2, l3f.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        yva yvaVar = new yva(activity);
        izb.W(yvaVar, gyb.d5, null);
        yvaVar.setTextSize(13);
        yvaVar.setEllipsizeByGradient(true);
        yvaVar.l(str, false);
        yvaVar.setWidthWrapContent(true);
        frameLayout2.addView(yvaVar, l3f.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        frameLayout.addView(frameLayout2, l3f.d(-2, -2.0f, 17, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean[] zArr = new boolean[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M02 = ki6.M0(2131752972, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M02;
        deVar.U = ki6.M0(j2 >= 0 ? 2131752973 : 2131752974, null);
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
        alertDialog$Builder.j(ki6.M0(2131745963, null), new cv0(zArr, i, j, j2, zu0Var));
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }
}
