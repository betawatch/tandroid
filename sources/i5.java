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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class i5 {
    public static boolean a;

    public static boolean a(int i, TLRPC.User user) {
        String p;
        if (user != null && (p = rjc.p(user)) != null) {
            try {
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher(li7.s1(i).n4.j3.f);
                if (matcher.find()) {
                    if (p.equalsIgnoreCase(matcher.group(1))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                lf4.g(e, true);
                return false;
            }
        }
        return false;
    }

    public static void b(int i) {
        if (a || djc.t0 != i) {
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

    public static void c(int i, ewb ewbVar, Context context) {
        if (a) {
            return;
        }
        byte b = 1;
        byte b2 = 0;
        vy0 h = gp9.h(1, ewbVar, context, false);
        pk7 pk7Var = new pk7(i, context, r5, b);
        LinearLayout j = gp9.j(context, 1);
        j.setPadding(am.M(16.0f), am.M(20.0f), am.M(16.0f), am.M(8.0f));
        j.setClipChildren(false);
        j.setClipToPadding(false);
        ca9 ca9Var = new ca9(context);
        ca9Var.f(R.raw.media_forbidden, am.M(115.0f), am.M(115.0f), null);
        ca9Var.d();
        j.addView(ca9Var, b1f.t(ru7.z1, ru7.z1, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        zr8.v(textView, 1, 20.0f);
        zr8.x(textView, jwb.G6, ewbVar, null, 2131754691);
        textView.setGravity(17);
        j.addView(textView, b1f.t(-1, -2, 17, 0, 0, 0, 23));
        s94 s94Var = new s94(1, ewbVar, context);
        s94Var.a(R.drawable.msg_block2, jh6.M0(2131754702, null), jh6.M0(2131754703, null));
        j.addView(s94Var, b1f.t(-1, -2, 17, 0, 0, 0, 0));
        s94 s94Var2 = new s94(1, ewbVar, context);
        s94Var2.a(R.drawable.menu_privacy, jh6.M0(2131754700, null), jh6.M0(2131754701, null));
        j.addView(s94Var2, b1f.t(-1, -2, 17, 0, 0, 0, 0));
        s94 s94Var3 = new s94(1, ewbVar, context);
        s94Var3.a(R.drawable.menu_feature_hourglass, jh6.M0(2131754698, null), am.Q2(jh6.a0(null, null, 2131754699, jh6.f0(li7.s1(i).n4.i3.f())), -1, 0, new c1(pk7Var, (byte) 2), null));
        j.addView(s94Var3, b1f.t(-1, -2, 17, 0, 0, 0, 0));
        l61 l61Var = new l61(ewbVar, context, true);
        l61Var.i(jh6.M0(2131754693, null), false, true);
        l61Var.setOnClickListener(new k1(pk7Var, b));
        j.addView(l61Var, b1f.t(-1, 48, 7, 0, 13, 0, 4));
        l61 l61Var2 = new l61(ewbVar, context, false);
        l61Var2.i(jh6.M0(2131754692, null), false, true);
        l61Var2.setOnClickListener(new g5(r5, b2));
        j.addView(l61Var2, b1f.t(-1, 48, 7, 0, 0, 0, 0));
        h.N = j;
        vy0[] vy0VarArr = {h};
        h.R0 = false;
        h.F();
        a = true;
        vy0VarArr[0].show();
        vy0VarArr[0].setOnDismissListener(new h5(b2));
    }
}
