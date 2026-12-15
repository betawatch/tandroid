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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class i5 {
    public static boolean a;

    public static boolean a(int i, TLRPC.User user) {
        String p;
        if (user != null && (p = tlc.p(user)) != null) {
            try {
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher(mj7.s1(i).n4.i3.f);
                if (matcher.find()) {
                    if (p.equalsIgnoreCase(matcher.group(1))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                cg4.g(e, true);
                return false;
            }
        }
        return false;
    }

    public static void b(int i) {
        if (a || glc.t0 != i) {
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

    public static void c(int i, ayb aybVar, Context context) {
        if (a) {
            return;
        }
        byte b = 1;
        byte b2 = 0;
        vy0 g = qs9.g(1, aybVar, context, false);
        ql7 ql7Var = new ql7(i, context, r5, b);
        LinearLayout i2 = qs9.i(context, 1);
        i2.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
        i2.setClipChildren(false);
        i2.setClipToPadding(false);
        hb9 hb9Var = new hb9(context);
        hb9Var.f(R.raw.media_forbidden, bm.M(115.0f), bm.M(115.0f), null);
        hb9Var.d();
        i2.addView(hb9Var, j3f.t(sv7.z1, sv7.z1, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        dt8.w(textView, 1, 20.0f);
        dt8.y(textView, eyb.A6, aybVar, null, 2131754691);
        textView.setGravity(17);
        i2.addView(textView, j3f.t(-1, -2, 17, 0, 0, 0, 23));
        ja4 ja4Var = new ja4(1, aybVar, context);
        ja4Var.a(R.drawable.msg_block2, ii6.M0(2131754702, null), ii6.M0(2131754703, null));
        i2.addView(ja4Var, j3f.t(-1, -2, 17, 0, 0, 0, 0));
        ja4 ja4Var2 = new ja4(1, aybVar, context);
        ja4Var2.a(R.drawable.menu_privacy, ii6.M0(2131754700, null), ii6.M0(2131754701, null));
        i2.addView(ja4Var2, j3f.t(-1, -2, 17, 0, 0, 0, 0));
        ja4 ja4Var3 = new ja4(1, aybVar, context);
        ja4Var3.a(R.drawable.menu_feature_hourglass, ii6.M0(2131754698, null), bm.Q2(ii6.a0(null, null, 2131754699, ii6.f0(mj7.s1(i).n4.h3.f())), -1, 0, new c1(ql7Var, (byte) 2), null));
        i2.addView(ja4Var3, j3f.t(-1, -2, 17, 0, 0, 0, 0));
        o61 o61Var = new o61(aybVar, context, true);
        o61Var.i(ii6.M0(2131754693, null), false, true);
        o61Var.setOnClickListener(new k1(ql7Var, b));
        i2.addView(o61Var, j3f.t(-1, 48, 7, 0, 13, 0, 4));
        o61 o61Var2 = new o61(aybVar, context, false);
        o61Var2.i(ii6.M0(2131754692, null), false, true);
        o61Var2.setOnClickListener(new g5(r5, b2));
        i2.addView(o61Var2, j3f.t(-1, 48, 7, 0, 0, 0, 0));
        g.N = i2;
        vy0[] vy0VarArr = {g};
        g.R0 = false;
        g.G();
        a = true;
        vy0VarArr[0].show();
        vy0VarArr[0].setOnDismissListener(new h5(b2));
    }
}
