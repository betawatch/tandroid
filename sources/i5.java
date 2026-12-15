// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class i5 {
    public static boolean a;

    public static boolean a(int i, TLRPC.User user) {
        String p;
        if (user != null && (p = rlc.p(user)) != null) {
            try {
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher(lj7.s1(i).n4.i3.f);
                if (matcher.find()) {
                    if (p.equalsIgnoreCase(matcher.group(1))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                bg4.g(e, true);
                return false;
            }
        }
        return false;
    }

    public static void b(int i) {
        if (a || dlc.t0 != i) {
            return;
        }
        Context context = LaunchActivity.I1;
        if (context == null) {
            context = a.b;
        }
        if (context == null) {
            return;
        }
        e S = LaunchActivity.S();
        c(i, S != null ? S.getResourceProvider() : null, context);
    }

    public static void c(int i, yxb yxbVar, Context context) {
        if (a) {
            return;
        }
        byte b = 1;
        byte b2 = 0;
        vy0 g = ps9.g(1, yxbVar, context, false);
        pl7 pl7Var = new pl7(i, context, r5, b);
        LinearLayout i2 = ps9.i(context, 1);
        i2.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
        i2.setClipChildren(false);
        i2.setClipToPadding(false);
        gb9 gb9Var = new gb9(context);
        gb9Var.f(R.raw.media_forbidden, bm.M(115.0f), bm.M(115.0f), null);
        gb9Var.d();
        i2.addView(gb9Var, h3f.t(rv7.z1, rv7.z1, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        ct8.w(textView, 1, 20.0f);
        ct8.y(textView, cyb.A6, yxbVar, null, 2131754691);
        textView.setGravity(17);
        i2.addView(textView, h3f.t(-1, -2, 17, 0, 0, 0, 23));
        ia4 ia4Var = new ia4(1, yxbVar, context);
        ia4Var.a(R.drawable.msg_block2, hi6.M0(2131754702, null), hi6.M0(2131754703, null));
        i2.addView(ia4Var, h3f.t(-1, -2, 17, 0, 0, 0, 0));
        ia4 ia4Var2 = new ia4(1, yxbVar, context);
        ia4Var2.a(R.drawable.menu_privacy, hi6.M0(2131754700, null), hi6.M0(2131754701, null));
        i2.addView(ia4Var2, h3f.t(-1, -2, 17, 0, 0, 0, 0));
        ia4 ia4Var3 = new ia4(1, yxbVar, context);
        ia4Var3.a(R.drawable.menu_feature_hourglass, hi6.M0(2131754698, null), bm.Q2(hi6.a0(null, null, 2131754699, hi6.f0(lj7.s1(i).n4.h3.f())), -1, 0, new c1(pl7Var, (byte) 2), null));
        i2.addView(ia4Var3, h3f.t(-1, -2, 17, 0, 0, 0, 0));
        o61 o61Var = new o61(yxbVar, context, true);
        o61Var.i(hi6.M0(2131754693, null), false, true);
        o61Var.setOnClickListener(new k1(pl7Var, b));
        i2.addView(o61Var, h3f.t(-1, 48, 7, 0, 13, 0, 4));
        o61 o61Var2 = new o61(yxbVar, context, false);
        o61Var2.i(hi6.M0(2131754692, null), false, true);
        o61Var2.setOnClickListener(new g5(r5, b2));
        i2.addView(o61Var2, h3f.t(-1, 48, 7, 0, 0, 0, 0));
        g.N = i2;
        vy0[] vy0VarArr = {g};
        g.R0 = false;
        g.G();
        a = true;
        vy0VarArr[0].show();
        vy0VarArr[0].setOnDismissListener(new h5(b2));
    }
}
