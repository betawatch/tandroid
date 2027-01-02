// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class kzg {
    public static boolean a;

    public static boolean a(int i, w8d w8dVar) {
        String p;
        if (w8dVar != null && (p = hif.p(w8dVar)) != null) {
            try {
                Matcher matcher = Pattern.compile("t\\.me/([a-zA-Z0-9]+)/?").matcher((String) rd7.w1(i).r4.r3.g);
                if (matcher.find()) {
                    if (p.equalsIgnoreCase(matcher.group(1))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                xc4.g(e, true);
                return false;
            }
        }
        return false;
    }

    public static void b(int i) {
        if (a || yhf.w0 != i) {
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

    public static void c(int i, ave aveVar, Context context) {
        if (a) {
            return;
        }
        byte b = 1;
        byte b2 = 0;
        ny0 g = s98.g(1, aveVar, context, false);
        ce7 ce7Var = new ce7(i, context, r5, b);
        LinearLayout j = s98.j(context, 1);
        j.setPadding(pm.M(16.0f), pm.M(20.0f), pm.M(16.0f), pm.M(8.0f));
        j.setClipChildren(false);
        j.setClipToPadding(false);
        p39 p39Var = new p39(context);
        p39Var.f(R.raw.media_forbidden, pm.M(115.0f), pm.M(115.0f), null);
        p39Var.d();
        j.addView(p39Var, f2i.t(jq7.z1, jq7.z1, 17, 0, 0, 0, 9));
        TextView textView = new TextView(context);
        qm8.w(textView, 1, 20.0f);
        qm8.y(textView, eve.A6, aveVar, null, 2131754691);
        textView.setGravity(17);
        j.addView(textView, f2i.t(-1, -2, 17, 0, 0, 0, 23));
        f74 f74Var = new f74(1, aveVar, context);
        f74Var.a(R.drawable.msg_block2, md6.M0(2131754702, null), md6.M0(2131754703, null));
        j.addView(f74Var, f2i.t(-1, -2, 17, 0, 0, 0, 0));
        f74 f74Var2 = new f74(1, aveVar, context);
        f74Var2.a(R.drawable.menu_privacy, md6.M0(2131754700, null), md6.M0(2131754701, null));
        j.addView(f74Var2, f2i.t(-1, -2, 17, 0, 0, 0, 0));
        f74 f74Var3 = new f74(1, aveVar, context);
        f74Var3.a(R.drawable.menu_feature_hourglass, md6.M0(2131754698, null), pm.S2(md6.a0(null, null, 2131754699, md6.f0(rd7.w1(i).r4.q3.f())), -1, 0, new b1(ce7Var, (byte) 2), null));
        j.addView(f74Var3, f2i.t(-1, -2, 17, 0, 0, 0, 0));
        e61 e61Var = new e61(aveVar, context, true);
        e61Var.i(md6.M0(2131754693, null), false, true);
        e61Var.setOnClickListener(new j1(ce7Var, b));
        j.addView(e61Var, f2i.t(-1, 48, 7, 0, 13, 0, 4));
        e61 e61Var2 = new e61(aveVar, context, false);
        e61Var2.i(md6.M0(2131754692, null), false, true);
        e61Var2.setOnClickListener(new i5(r5, b2));
        j.addView(e61Var2, f2i.t(-1, 48, 7, 0, 0, 0, 0));
        g.Q = j;
        ny0[] ny0VarArr = {g};
        g.U0 = false;
        g.D();
        a = true;
        ny0VarArr[0].show();
        ny0VarArr[0].setOnDismissListener(new j5(b2));
    }
}
