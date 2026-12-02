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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public abstract class i5 {
    public static boolean a;

    public static boolean a(int i, TLRPC.User user) {
        String p;
        if (user != null && (p = rgc.p(user)) != null) {
            try {
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher(fg7.s1(i).l4.i3.f);
                if (matcher.find()) {
                    if (p.equalsIgnoreCase(matcher.group(1))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                zd4.g(e, true);
                return false;
            }
        }
        return false;
    }

    public static void b(int i) {
        if (a || dgc.t0 != i) {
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

    public static void c(int i, atb atbVar, Context context) {
        if (a) {
            return;
        }
        byte b = 1;
        byte b2 = 0;
        yx0 h = nm9.h(1, atbVar, context, false);
        li7 li7Var = new li7(i, context, r5, b);
        LinearLayout i2 = nm9.i(context, 1);
        i2.setPadding(gl.M(16.0f), gl.M(20.0f), gl.M(16.0f), gl.M(8.0f));
        i2.setClipChildren(false);
        i2.setClipToPadding(false);
        w69 w69Var = new w69(context);
        w69Var.f(R.raw.media_forbidden, gl.M(115.0f), gl.M(115.0f), null);
        w69Var.d();
        i2.addView(w69Var, vxe.t(or7.z1, or7.z1, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        zo8.v(textView, 1, 20.0f);
        zo8.x(textView, etb.G6, atbVar, null, 2131754691);
        textView.setGravity(17);
        i2.addView(textView, vxe.t(-1, -2, 17, 0, 0, 0, 23));
        q84 q84Var = new q84(1, atbVar, context);
        q84Var.a(R.drawable.msg_block2, ue6.M0(2131754702, null), ue6.M0(2131754703, null));
        i2.addView(q84Var, vxe.t(-1, -2, 17, 0, 0, 0, 0));
        q84 q84Var2 = new q84(1, atbVar, context);
        q84Var2.a(R.drawable.menu_privacy, ue6.M0(2131754700, null), ue6.M0(2131754701, null));
        i2.addView(q84Var2, vxe.t(-1, -2, 17, 0, 0, 0, 0));
        q84 q84Var3 = new q84(1, atbVar, context);
        q84Var3.a(R.drawable.menu_feature_hourglass, ue6.M0(2131754698, null), gl.O2(ue6.a0(null, null, 2131754699, ue6.f0(fg7.s1(i).l4.h3.f())), -1, 0, new c1(li7Var, (byte) 2), null));
        i2.addView(q84Var3, vxe.t(-1, -2, 17, 0, 0, 0, 0));
        o51 o51Var = new o51(atbVar, context, true);
        o51Var.i(ue6.M0(2131754693, null), false, true);
        o51Var.setOnClickListener(new k1(li7Var, b));
        i2.addView(o51Var, vxe.t(-1, 48, 7, 0, 13, 0, 4));
        o51 o51Var2 = new o51(atbVar, context, false);
        o51Var2.i(ue6.M0(2131754692, null), false, true);
        o51Var2.setOnClickListener(new g5(r5, b2));
        i2.addView(o51Var2, vxe.t(-1, 48, 7, 0, 0, 0, 0));
        h.N = i2;
        yx0[] yx0VarArr = {h};
        h.R0 = false;
        h.G();
        a = true;
        yx0VarArr[0].show();
        yx0VarArr[0].setOnDismissListener(new h5(b2));
    }
}
