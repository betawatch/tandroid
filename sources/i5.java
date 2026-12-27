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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class i5 {
    public static boolean a;

    public static boolean a(int i, TLRPC.User user) {
        String p;
        if (user != null && (p = nee.p(user)) != null) {
            try {
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher(wp7.w1(i).r4.p3.f);
                if (matcher.find()) {
                    if (p.equalsIgnoreCase(matcher.group(1))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                lk4.g(e, true);
                return false;
            }
        }
        return false;
    }

    public static void b(int i) {
        if (a || aee.w0 != i) {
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

    public static void c(int i, bqd bqdVar, Context context) {
        if (a) {
            return;
        }
        byte b = 1;
        byte b2 = 0;
        d01 h = dd9.h(1, bqdVar, context, false);
        bs7 bs7Var = new bs7(i, context, r5, b);
        LinearLayout j = dd9.j(context, 1);
        j.setPadding(an.M(16.0f), an.M(20.0f), an.M(16.0f), an.M(8.0f));
        j.setClipChildren(false);
        j.setClipToPadding(false);
        ti9 ti9Var = new ti9(context);
        ti9Var.f(R.raw.media_forbidden, an.M(115.0f), an.M(115.0f), null);
        ti9Var.d();
        j.addView(ti9Var, hyg.t(q28.z1, q28.z1, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        g09.w(textView, 1, 20.0f);
        g09.y(textView, fqd.A6, bqdVar, null, 2131754691);
        textView.setGravity(17);
        j.addView(textView, hyg.t(-1, -2, 17, 0, 0, 0, 23));
        le4 le4Var = new le4(1, bqdVar, context);
        le4Var.a(R.drawable.msg_block2, oo6.M0(2131754702, null), oo6.M0(2131754703, null));
        j.addView(le4Var, hyg.t(-1, -2, 17, 0, 0, 0, 0));
        le4 le4Var2 = new le4(1, bqdVar, context);
        le4Var2.a(R.drawable.menu_privacy, oo6.M0(2131754700, null), oo6.M0(2131754701, null));
        j.addView(le4Var2, hyg.t(-1, -2, 17, 0, 0, 0, 0));
        le4 le4Var3 = new le4(1, bqdVar, context);
        le4Var3.a(R.drawable.menu_feature_hourglass, oo6.M0(2131754698, null), an.S2(oo6.a0(null, null, 2131754699, oo6.f0(wp7.w1(i).r4.o3.f())), -1, 0, new b1(bs7Var, (byte) 2), null));
        j.addView(le4Var3, hyg.t(-1, -2, 17, 0, 0, 0, 0));
        y71 y71Var = new y71(bqdVar, context, true);
        y71Var.i(oo6.M0(2131754693, null), false, true);
        y71Var.setOnClickListener(new j1(bs7Var, b));
        j.addView(y71Var, hyg.t(-1, 48, 7, 0, 13, 0, 4));
        y71 y71Var2 = new y71(bqdVar, context, false);
        y71Var2.i(oo6.M0(2131754692, null), false, true);
        y71Var2.setOnClickListener(new g5(r5, b2));
        j.addView(y71Var2, hyg.t(-1, 48, 7, 0, 0, 0, 0));
        h.Q = j;
        d01[] d01VarArr = {h};
        h.U0 = false;
        h.D();
        a = true;
        d01VarArr[0].show();
        d01VarArr[0].setOnDismissListener(new h5(b2));
    }
}
