// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class l33 {
    public static boolean a(String str, String str2) {
        return str.length() >= str2.length() && str.regionMatches(true, str.length() - str2.length(), str2, 0, str2.length());
    }

    public static String b(TreeSet treeSet) {
        ArrayList arrayList = new ArrayList(treeSet.size());
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!"gay".equalsIgnoreCase(str)) {
                arrayList.add(str);
            }
        }
        Collections.sort(arrayList);
        String str2 = "";
        int i = 0;
        while (i < arrayList.size()) {
            String l = o40.l(new StringBuilder("'"), (String) arrayList.get(i), "'");
            str2 = i == 0 ? l : i == arrayList.size() - 1 ? ii6.a0(null, null, 2131751678, str2, l) : ii6.a0(null, null, 2131751680, str2, l);
            i++;
        }
        return str2;
    }

    public static String c(String str, TreeSet treeSet) {
        String str2 = null;
        if (a(str, "bot")) {
            return null;
        }
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            if (!TextUtils.isEmpty(str3) && a(str, str3) && (str2 == null || str3.length() > str2.length())) {
                str2 = str3;
            }
        }
        return str2;
    }

    public static CharSequence d(int i, String str, TreeSet treeSet, String str2, f33 f33Var, ayb aybVar) {
        if (str2 != null) {
            String upperCase = str2.toUpperCase(Locale.US);
            upperCase.getClass();
            switch (upperCase) {
                case "OWNER_USERNAMES_LIMIT_EXCEEDED":
                    return ii6.a0(null, null, 2131751684, Integer.valueOf(mj7.s1(i).n4.a0.f()), b(treeSet));
                case "PREMIUM_ACCOUNT_REQUIRED":
                    String c = c(str, treeSet);
                    return bm.P2(c == null ? ii6.M0(2131751682, null) : ii6.a0(null, null, 2131751683, c), eyb.Rc, aybVar, f33Var, false);
                case "ADDITIONAL_USERNAME_SUFFIX_MISSING":
                    return ii6.a0(null, null, 2131751681, b(treeSet));
                case "USERNAME_INVALID":
                    return ii6.M0(2131743214, null);
                case "USERNAME_PURCHASE_AVAILABLE":
                case "USERNAME_OCCUPIED":
                    return ii6.M0(2131743216, null);
                case "BOT_USERNAMES_LIMIT_EXCEEDED":
                    return ii6.M0(2131751687, null);
            }
        }
        return null;
    }

    public static void e(Context context, int i, TLRPC.User user, TLRPC.TL_requestPeerTypeCreateBot tL_requestPeerTypeCreateBot, boolean z, zmc zmcVar, ayb aybVar, m41 m41Var) {
        String str;
        boolean[] zArr;
        byte b;
        CharSequence P2;
        m41 m41Var2;
        if (!user.bot_can_manage_bots) {
            if (m41Var == null) {
                e S = LaunchActivity.S();
                if (S == null) {
                    zmcVar.a(null);
                    return;
                }
                m41Var2 = m41.b0(S);
            } else {
                m41Var2 = m41Var;
            }
            m41Var2.Q(R.raw.error, 36, bm.O2(eyb.u0(eyb.pj, aybVar), ii6.a0(null, null, 2131751689, TextUtils.isEmpty(tlc.p(user)) ? tlc.r(user) : "@" + tlc.p(user)))).j();
            zmcVar.a(null);
            return;
        }
        TreeSet treeSet = new TreeSet();
        Set<String> set = mj7.s1(i).n4.v0.f;
        if (set != null) {
            for (String str2 : set) {
                if (!TextUtils.isEmpty(str2)) {
                    treeSet.add(str2.toLowerCase(Locale.US));
                }
            }
        }
        treeSet.remove("bot");
        vy0 g = qs9.g(1, aybVar, context, true);
        k33 k33Var = new k33(context);
        k33Var.setClipChildren(false);
        k33Var.setClipToPadding(false);
        k33Var.setOrientation(1);
        g.N = k33Var;
        mf0 mf0Var = new mf0(context);
        ad0 ad0Var = new ad0((ayb) null);
        ad0Var.q(user);
        mf0Var.g(user, ad0Var);
        mf0Var.setRoundRadius(bm.M(40.0f));
        k33Var.addView(mf0Var, j3f.t(80, 80, 49, 0, 22, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        int i2 = eyb.A6;
        gzb.X(textView, i2, aybVar);
        zu2.p(20.0f, 1, 2131751690, textView, null);
        textView.setGravity(17);
        k33Var.addView(textView, j3f.t(-1, -2, 55, 16, 0, 16, 5));
        TextView textView2 = new TextView(context);
        gzb.X(textView2, i2, aybVar);
        textView2.setTextSize(1, 14.0f);
        String a0 = ii6.a0(null, null, 2131751691, tlc.r(user));
        int i3 = eyb.Rc;
        textView2.setText(bm.P2(a0, i3, aybVar, null, true));
        textView2.setGravity(17);
        k33Var.addView(textView2, j3f.t(-1, -2, 55, 16, 0, 16, 22));
        ax3 ax3Var = new ax3(context, ii6.M0(2131751693, null), false, false, -1, aybVar);
        ax3Var.d.setImeOptions(5);
        int M = bm.M(16.0f);
        int i4 = eyb.X5;
        ShapeDrawable Y = eyb.Y(M, eyb.u0(i4, aybVar));
        czb M2 = gzb.M(i4);
        ax3Var.setBackground(Y);
        gzb.j(ax3Var, Y, M2, null, aybVar);
        ax3Var.setText(tL_requestPeerTypeCreateBot.suggested_name);
        k33Var.addView(ax3Var, j3f.t(-1, -2, 55, 12, 0, 12, 0));
        ovb ovbVar = new ovb(context, aybVar);
        ovbVar.setText(ii6.M0(2131751692, null));
        k33Var.addView(ovbVar, j3f.t(-1, -2, 55, 9, 0, 9, 0));
        ax3 ax3Var2 = new ax3(context, ii6.M0(2131751688, null), false, false, 32, aybVar);
        LinearLayout i5 = qs9.i(context, 0);
        ax3Var2.removeView(ax3Var2.d);
        gzb.A(ax3Var2.d, eyb.B6, aybVar);
        ax3Var2.d.setPadding(0, bm.M(15.0f), bm.M(63.0f), bm.M(15.0f));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 17.0f);
        textView3.setText("@");
        gzb.X(textView3, i2, aybVar);
        textView3.setGravity(17);
        textView3.setPadding(0, bm.M(15.0f), 0, bm.M(15.0f));
        i5.addView(textView3, j3f.k(21.0f, -1.0f, 0.0f, 0.0f, -2, -1));
        i5.addView(ax3Var2.d, j3f.q(0, -1, 119.0f, 1, 0, 0, 0, 0));
        ax3Var2.addView(i5, j3f.c(-1.0f, -1));
        Drawable Y2 = eyb.Y(bm.M(16.0f), eyb.u0(i4, aybVar));
        czb M3 = gzb.M(i4);
        ax3Var2.setBackground(Y2);
        gzb.j(ax3Var2, Y2, M3, null, aybVar);
        ax3Var2.d.setImeOptions(6);
        ax3Var2.d.setInputType(sv7.a2);
        ax3Var2.d.setSingleLine(true);
        String str3 = tL_requestPeerTypeCreateBot.suggested_username;
        if (str3 != null) {
            str3 = str3.trim();
        }
        ax3Var2.setText(str3);
        k33Var.addView(ax3Var2, j3f.t(-1, -2, 55, 12, 0, 12, 0));
        ax3Var.d.setOnEditorActionListener(new t6(ax3Var2, (byte) 10));
        ovb ovbVar2 = new ovb(context, aybVar);
        k33Var.addView(ovbVar2, j3f.t(-1, -2, 55, 9, 0, 9, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        String str4 = str3;
        linearLayout.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        linearLayout.setClipToPadding(false);
        k33Var.addView(linearLayout, j3f.o(-1, -2));
        o61 o61Var = new o61(aybVar, context, true);
        o61Var.setRoundRadius(24);
        o61Var.e();
        o61Var.setColor(eyb.p1(0.1f, eyb.u0(i2, aybVar)));
        if (o61Var.getBackground() != null) {
            Drawable background = o61Var.getBackground();
            czb K = gzb.K(0.1f, i2);
            o61Var.setBackground(background);
            str = null;
            gzb.j(o61Var, background, K, null, aybVar);
        } else {
            str = null;
        }
        o61Var.setText(ii6.M0(2131752564, str));
        linearLayout.addView(o61Var, j3f.q(0, 48, 119.0f, 1, 0, 0, 5, 0));
        o61 i6 = l4c.i(24, aybVar, context, true);
        i6.setText(ii6.M0(2131751700, null));
        linearLayout.addView(i6, j3f.q(0, 48, 119.0f, 1, 5, 0, 0, 0));
        g.R0 = false;
        g.O0 = true;
        g.n = true;
        g.p0(eyb.U6);
        g.G();
        new WeakReference(g);
        boolean[] zArr2 = new boolean[1];
        boolean[] zArr3 = new boolean[1];
        String[] strArr = new String[1];
        int[] iArr = {-1};
        int[] iArr2 = {-1};
        int[] iArr3 = new int[1];
        Runnable[] runnableArr = new Runnable[1];
        int[] iArr4 = {4};
        f33 f33Var = new f33((Object) g, i, (byte) 0);
        String b2 = b(treeSet);
        if (TextUtils.isEmpty(b2)) {
            P2 = ii6.M0(2131751685, null);
            zArr = zArr2;
            b = 0;
        } else {
            zArr = zArr2;
            b = 0;
            P2 = bm.P2(ii6.a0(null, null, 2131751679, b2), i3, aybVar, f33Var, false);
        }
        g33 g33Var = new g33(ovbVar2, P2, aybVar, b);
        nv6 nv6Var = new nv6(iArr3, runnableArr, iArr2, i, (byte) 19);
        ty2 ty2Var = new ty2(ax3Var2, treeSet, (byte) 7);
        h33 h33Var = new h33(zArr3, iArr, nv6Var, strArr, i6, ax3Var2, treeSet, g33Var, ovbVar2, aybVar, iArr3, runnableArr, iArr2, i, f33Var, g);
        g33Var.run();
        boolean[] zArr4 = zArr;
        i33 i33Var = new i33(zArr3, iArr, ax3Var2, treeSet, strArr, h33Var, ax3Var, iArr4, nv6Var, i6, z, i, user, zArr4, zmcVar, g, f33Var, aybVar, ovbVar2, context);
        ax3Var2.d.addTextChangedListener(new j33(ty2Var, h33Var));
        ty2Var.run();
        if (!TextUtils.isEmpty(str4)) {
            h33Var.run();
        }
        ax3Var2.d.setOnEditorActionListener(new t6(i33Var, (byte) 11));
        o61Var.setOnClickListener(new lh(g, (byte) 5));
        i6.setEnabled(false);
        i6.setOnClickListener(new x81(i33Var, (byte) 23));
        g.setOnDismissListener(new e33(zArr3, nv6Var, zArr4, zmcVar, iArr, i));
        g.show();
    }
}
