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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class i5 {
    public static boolean a;

    public static boolean a(int i, TLRPC.User user) {
        String p;
        if (user != null && (p = ogc.p(user)) != null) {
            try {
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher(fg7.s1(i).l4.i3.f);
                if (matcher.find()) {
                    if (p.equalsIgnoreCase(matcher.group(1))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                ae4.g(e, true);
                return false;
            }
        }
        return false;
    }

    public static void b(int i) {
        if (a || bgc.t0 != i) {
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

    public static void c(int i, ysb ysbVar, Context context) {
        if (a) {
            return;
        }
        byte b = 1;
        byte b2 = 0;
        yx0 h = mm9.h(1, ysbVar, context, false);
        mi7 mi7Var = new mi7(i, context, r5, b);
        LinearLayout i2 = mm9.i(context, 1);
        i2.setPadding(gl.M(16.0f), gl.M(20.0f), gl.M(16.0f), gl.M(8.0f));
        i2.setClipChildren(false);
        i2.setClipToPadding(false);
        u69 u69Var = new u69(context);
        u69Var.f(R.raw.media_forbidden, gl.M(115.0f), gl.M(115.0f), null);
        u69Var.d();
        i2.addView(u69Var, uxe.t(nr7.z1, nr7.z1, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        yo8.v(textView, 1, 20.0f);
        yo8.x(textView, ctb.G6, ysbVar, null, 2131754691);
        textView.setGravity(17);
        i2.addView(textView, uxe.t(-1, -2, 17, 0, 0, 0, 23));
        r84 r84Var = new r84(1, ysbVar, context);
        r84Var.a(R.drawable.msg_block2, ve6.M0(2131754702, null), ve6.M0(2131754703, null));
        i2.addView(r84Var, uxe.t(-1, -2, 17, 0, 0, 0, 0));
        r84 r84Var2 = new r84(1, ysbVar, context);
        r84Var2.a(R.drawable.menu_privacy, ve6.M0(2131754700, null), ve6.M0(2131754701, null));
        i2.addView(r84Var2, uxe.t(-1, -2, 17, 0, 0, 0, 0));
        r84 r84Var3 = new r84(1, ysbVar, context);
        r84Var3.a(R.drawable.menu_feature_hourglass, ve6.M0(2131754698, null), gl.O2(ve6.a0(null, null, 2131754699, ve6.f0(fg7.s1(i).l4.h3.f())), -1, 0, new c1(mi7Var, (byte) 2), null));
        i2.addView(r84Var3, uxe.t(-1, -2, 17, 0, 0, 0, 0));
        o51 o51Var = new o51(ysbVar, context, true);
        o51Var.i(ve6.M0(2131754693, null), false, true);
        o51Var.setOnClickListener(new k1(mi7Var, b));
        i2.addView(o51Var, uxe.t(-1, 48, 7, 0, 13, 0, 4));
        o51 o51Var2 = new o51(ysbVar, context, false);
        o51Var2.i(ve6.M0(2131754692, null), false, true);
        o51Var2.setOnClickListener(new g5(r5, b2));
        i2.addView(o51Var2, uxe.t(-1, 48, 7, 0, 0, 0, 0));
        h.N = i2;
        yx0[] yx0VarArr = {h};
        h.R0 = false;
        h.G();
        a = true;
        yx0VarArr[0].show();
        yx0VarArr[0].setOnDismissListener(new h5(b2));
    }
}
