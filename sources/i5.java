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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class i5 {
    public static boolean a;

    public static boolean a(int i, TLRPC.User user) {
        String p;
        if (user != null && (p = jfc.p(user)) != null) {
            try {
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher(ef7.s1(i).l4.i3.f);
                if (matcher.find()) {
                    if (p.equalsIgnoreCase(matcher.group(1))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                ed4.g(e, true);
                return false;
            }
        }
        return false;
    }

    public static void b(int i) {
        if (a || wec.t0 != i) {
            return;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        if (context == null) {
            return;
        }
        e S = LaunchActivity.S();
        c(i, S != null ? S.getResourceProvider() : null, context);
    }

    public static void c(int i, trb trbVar, Context context) {
        if (a) {
            return;
        }
        byte b = 1;
        byte b2 = 0;
        nx0 h = jl9.h(1, trbVar, context, false);
        lh7 lh7Var = new lh7(i, context, r5, b);
        LinearLayout i2 = jl9.i(context, 1);
        i2.setPadding(hl.M(16.0f), hl.M(20.0f), hl.M(16.0f), hl.M(8.0f));
        i2.setClipChildren(false);
        i2.setClipToPadding(false);
        s59 s59Var = new s59(context);
        s59Var.f(R.raw.media_forbidden, hl.M(115.0f), hl.M(115.0f), null);
        s59Var.d();
        i2.addView(s59Var, rwe.t(lq7.z1, lq7.z1, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        tn8.v(textView, 1, 20.0f);
        tn8.x(textView, xrb.G6, trbVar, null, 2131754691);
        textView.setGravity(17);
        i2.addView(textView, rwe.t(-1, -2, 17, 0, 0, 0, 23));
        v74 v74Var = new v74(1, trbVar, context);
        v74Var.a(R.drawable.msg_block2, xd6.M0(2131754702, null), xd6.M0(2131754703, null));
        i2.addView(v74Var, rwe.t(-1, -2, 17, 0, 0, 0, 0));
        v74 v74Var2 = new v74(1, trbVar, context);
        v74Var2.a(R.drawable.menu_privacy, xd6.M0(2131754700, null), xd6.M0(2131754701, null));
        i2.addView(v74Var2, rwe.t(-1, -2, 17, 0, 0, 0, 0));
        v74 v74Var3 = new v74(1, trbVar, context);
        v74Var3.a(R.drawable.menu_feature_hourglass, xd6.M0(2131754698, null), hl.O2(xd6.a0(null, null, 2131754699, xd6.f0(ef7.s1(i).l4.h3.f())), -1, 0, new c1(lh7Var, (byte) 2), null));
        i2.addView(v74Var3, rwe.t(-1, -2, 17, 0, 0, 0, 0));
        d51 d51Var = new d51(trbVar, context, true);
        d51Var.i(xd6.M0(2131754693, null), false, true);
        d51Var.setOnClickListener(new k1(lh7Var, b));
        i2.addView(d51Var, rwe.t(-1, 48, 7, 0, 13, 0, 4));
        d51 d51Var2 = new d51(trbVar, context, false);
        d51Var2.i(xd6.M0(2131754692, null), false, true);
        d51Var2.setOnClickListener(new g5(r5, b2));
        i2.addView(d51Var2, rwe.t(-1, 48, 7, 0, 0, 0, 0));
        h.O = i2;
        nx0[] nx0VarArr = {h};
        h.T0 = false;
        h.J();
        a = true;
        nx0VarArr[0].show();
        nx0VarArr[0].setOnDismissListener(new h5(b2));
    }
}
