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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class i5 {
    public static boolean a;

    public static boolean a(int i, TLRPC.User user) {
        String p;
        if (user != null && (p = nec.p(user)) != null) {
            try {
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher(ye7.t1(i).m4.h3.f);
                if (matcher.find()) {
                    if (p.equalsIgnoreCase(matcher.group(1))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                fd4.g(e, true);
                return false;
            }
        }
        return false;
    }

    public static void b(int i) {
        if (a || aec.t0 != i) {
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

    public static void c(int i, wqb wqbVar, Context context) {
        if (a) {
            return;
        }
        byte b = 1;
        byte b2 = 0;
        my0 h = mk9.h(1, wqbVar, context, false);
        eh7 eh7Var = new eh7(i, context, r5, b);
        LinearLayout j = mk9.j(context, 1);
        j.setPadding(hm.L(16.0f), hm.L(20.0f), hm.L(16.0f), hm.L(8.0f));
        j.setClipChildren(false);
        j.setClipToPadding(false);
        t49 t49Var = new t49(context);
        t49Var.f(R.raw.media_forbidden, hm.L(115.0f), hm.L(115.0f), null);
        t49Var.d();
        j.addView(t49Var, dve.t(op7.z1, op7.z1, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        um8.v(textView, 1, 20.0f);
        um8.x(textView, brb.G6, wqbVar, null, 2131754691);
        textView.setGravity(17);
        j.addView(textView, dve.t(-1, -2, 17, 0, 0, 0, 23));
        n84 n84Var = new n84(1, wqbVar, context);
        n84Var.a(R.drawable.msg_block2, nd6.M0(2131754702, null), nd6.M0(2131754703, null));
        j.addView(n84Var, dve.t(-1, -2, 17, 0, 0, 0, 0));
        n84 n84Var2 = new n84(1, wqbVar, context);
        n84Var2.a(R.drawable.menu_privacy, nd6.M0(2131754700, null), nd6.M0(2131754701, null));
        j.addView(n84Var2, dve.t(-1, -2, 17, 0, 0, 0, 0));
        n84 n84Var3 = new n84(1, wqbVar, context);
        n84Var3.a(R.drawable.menu_feature_hourglass, nd6.M0(2131754698, null), hm.N2(nd6.a0(null, null, 2131754699, nd6.f0(ye7.t1(i).m4.g3.f())), -1, 0, new c1(eh7Var, (byte) 2), null));
        j.addView(n84Var3, dve.t(-1, -2, 17, 0, 0, 0, 0));
        c61 c61Var = new c61(wqbVar, context, true);
        c61Var.i(nd6.M0(2131754693, null), false, true);
        c61Var.setOnClickListener(new k1(eh7Var, b));
        j.addView(c61Var, dve.t(-1, 48, 7, 0, 13, 0, 4));
        c61 c61Var2 = new c61(wqbVar, context, false);
        c61Var2.i(nd6.M0(2131754692, null), false, true);
        c61Var2.setOnClickListener(new g5(r5, b2));
        j.addView(c61Var2, dve.t(-1, 48, 7, 0, 0, 0, 0));
        h.O = j;
        my0[] my0VarArr = {h};
        h.T0 = false;
        h.J();
        a = true;
        my0VarArr[0].show();
        my0VarArr[0].setOnDismissListener(new h5(b2));
    }
}
