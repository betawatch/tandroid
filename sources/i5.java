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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class i5 {
    public static boolean a;

    public static boolean a(int i, TLRPC.User user) {
        String p;
        if (user != null && (p = zfe.p(user)) != null) {
            try {
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher(kq7.w1(i).r4.q3.f);
                if (matcher.find()) {
                    if (p.equalsIgnoreCase(matcher.group(1))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                mk4.g(e, true);
                return false;
            }
        }
        return false;
    }

    public static void b(int i) {
        if (a || mfe.w0 != i) {
            return;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        if (context == null) {
            return;
        }
        e T = LaunchActivity.T();
        c(i, T != null ? T.getResourceProvider() : null, context);
    }

    public static void c(int i, krd krdVar, Context context) {
        if (a) {
            return;
        }
        byte b = 1;
        byte b2 = 0;
        d01 h = de9.h(1, krdVar, context, false);
        ps7 ps7Var = new ps7(i, context, r5, b);
        LinearLayout j = de9.j(context, 1);
        j.setPadding(an.M(16.0f), an.M(20.0f), an.M(16.0f), an.M(8.0f));
        j.setClipChildren(false);
        j.setClipToPadding(false);
        tj9 tj9Var = new tj9(context);
        tj9Var.f(R.raw.media_forbidden, an.M(115.0f), an.M(115.0f), null);
        tj9Var.d();
        j.addView(tj9Var, tzg.t(e38.z1, e38.z1, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        g19.w(textView, 1, 20.0f);
        g19.y(textView, ord.A6, krdVar, null, 2131754691);
        textView.setGravity(17);
        j.addView(textView, tzg.t(-1, -2, 17, 0, 0, 0, 23));
        me4 me4Var = new me4(1, krdVar, context);
        me4Var.a(R.drawable.msg_block2, qo6.M0(2131754702, null), qo6.M0(2131754703, null));
        j.addView(me4Var, tzg.t(-1, -2, 17, 0, 0, 0, 0));
        me4 me4Var2 = new me4(1, krdVar, context);
        me4Var2.a(R.drawable.menu_privacy, qo6.M0(2131754700, null), qo6.M0(2131754701, null));
        j.addView(me4Var2, tzg.t(-1, -2, 17, 0, 0, 0, 0));
        me4 me4Var3 = new me4(1, krdVar, context);
        me4Var3.a(R.drawable.menu_feature_hourglass, qo6.M0(2131754698, null), an.S2(qo6.a0(null, null, 2131754699, qo6.f0(kq7.w1(i).r4.p3.f())), -1, 0, new b1(ps7Var, (byte) 2), null));
        j.addView(me4Var3, tzg.t(-1, -2, 17, 0, 0, 0, 0));
        z71 z71Var = new z71(krdVar, context, true);
        z71Var.i(qo6.M0(2131754693, null), false, true);
        z71Var.setOnClickListener(new j1(ps7Var, b));
        j.addView(z71Var, tzg.t(-1, 48, 7, 0, 13, 0, 4));
        z71 z71Var2 = new z71(krdVar, context, false);
        z71Var2.i(qo6.M0(2131754692, null), false, true);
        z71Var2.setOnClickListener(new g5(r5, b2));
        j.addView(z71Var2, tzg.t(-1, 48, 7, 0, 0, 0, 0));
        h.Q = j;
        d01[] d01VarArr = {h};
        h.U0 = false;
        h.D();
        a = true;
        d01VarArr[0].show();
        d01VarArr[0].setOnDismissListener(new h5(b2));
    }
}
