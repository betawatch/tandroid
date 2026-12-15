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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
            str2 = i == 0 ? l : i == arrayList.size() - 1 ? hi6.a0(null, null, 2131751678, str2, l) : hi6.a0(null, null, 2131751680, str2, l);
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

    public static CharSequence d(int i, String str, TreeSet treeSet, String str2, f33 f33Var, yxb yxbVar) {
        if (str2 != null) {
            String upperCase = str2.toUpperCase(Locale.US);
            upperCase.getClass();
            switch (upperCase) {
                case "OWNER_USERNAMES_LIMIT_EXCEEDED":
                    return hi6.a0(null, null, 2131751684, Integer.valueOf(lj7.s1(i).n4.a0.f()), b(treeSet));
                case "PREMIUM_ACCOUNT_REQUIRED":
                    String c = c(str, treeSet);
                    return bm.P2(c == null ? hi6.M0(2131751682, null) : hi6.a0(null, null, 2131751683, c), cyb.Rc, yxbVar, f33Var, false);
                case "ADDITIONAL_USERNAME_SUFFIX_MISSING":
                    return hi6.a0(null, null, 2131751681, b(treeSet));
                case "USERNAME_INVALID":
                    return hi6.M0(2131743214, null);
                case "USERNAME_PURCHASE_AVAILABLE":
                case "USERNAME_OCCUPIED":
                    return hi6.M0(2131743216, null);
                case "BOT_USERNAMES_LIMIT_EXCEEDED":
                    return hi6.M0(2131751687, null);
            }
        }
        return null;
    }

    public static void e(Context context, int i, TLRPC.User user, TLRPC.TL_requestPeerTypeCreateBot tL_requestPeerTypeCreateBot, boolean z, xmc xmcVar, yxb yxbVar, m41 m41Var) {
        String str;
        boolean[] zArr;
        byte b;
        CharSequence P2;
        m41 m41Var2;
        if (!user.bot_can_manage_bots) {
            if (m41Var == null) {
                e S = LaunchActivity.S();
                if (S == null) {
                    xmcVar.a(null);
                    return;
                }
                m41Var2 = m41.b0(S);
            } else {
                m41Var2 = m41Var;
            }
            m41Var2.Q(R.raw.error, 36, bm.O2(cyb.u0(cyb.pj, yxbVar), hi6.a0(null, null, 2131751689, TextUtils.isEmpty(rlc.p(user)) ? rlc.r(user) : "@" + rlc.p(user)))).j();
            xmcVar.a(null);
            return;
        }
        TreeSet treeSet = new TreeSet();
        Set<String> set = lj7.s1(i).n4.v0.f;
        if (set != null) {
            for (String str2 : set) {
                if (!TextUtils.isEmpty(str2)) {
                    treeSet.add(str2.toLowerCase(Locale.US));
                }
            }
        }
        treeSet.remove("bot");
        vy0 g = ps9.g(1, yxbVar, context, true);
        k33 k33Var = new k33(context);
        k33Var.setClipChildren(false);
        k33Var.setClipToPadding(false);
        k33Var.setOrientation(1);
        g.N = k33Var;
        mf0 mf0Var = new mf0(context);
        ad0 ad0Var = new ad0((yxb) null);
        ad0Var.q(user);
        mf0Var.g(user, ad0Var);
        mf0Var.setRoundRadius(bm.M(40.0f));
        k33Var.addView(mf0Var, h3f.t(80, 80, 49, 0, 22, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        int i2 = cyb.A6;
        ezb.X(textView, i2, yxbVar);
        zu2.p(20.0f, 1, 2131751690, textView, null);
        textView.setGravity(17);
        k33Var.addView(textView, h3f.t(-1, -2, 55, 16, 0, 16, 5));
        TextView textView2 = new TextView(context);
        ezb.X(textView2, i2, yxbVar);
        textView2.setTextSize(1, 14.0f);
        String a0 = hi6.a0(null, null, 2131751691, rlc.r(user));
        int i3 = cyb.Rc;
        textView2.setText(bm.P2(a0, i3, yxbVar, null, true));
        textView2.setGravity(17);
        k33Var.addView(textView2, h3f.t(-1, -2, 55, 16, 0, 16, 22));
        zw3 zw3Var = new zw3(context, hi6.M0(2131751693, null), false, false, -1, yxbVar);
        zw3Var.d.setImeOptions(5);
        int M = bm.M(16.0f);
        int i4 = cyb.X5;
        ShapeDrawable Y = cyb.Y(M, cyb.u0(i4, yxbVar));
        azb M2 = ezb.M(i4);
        zw3Var.setBackground(Y);
        ezb.j(zw3Var, Y, M2, null, yxbVar);
        zw3Var.setText(tL_requestPeerTypeCreateBot.suggested_name);
        k33Var.addView(zw3Var, h3f.t(-1, -2, 55, 12, 0, 12, 0));
        mvb mvbVar = new mvb(context, yxbVar);
        mvbVar.setText(hi6.M0(2131751692, null));
        k33Var.addView(mvbVar, h3f.t(-1, -2, 55, 9, 0, 9, 0));
        zw3 zw3Var2 = new zw3(context, hi6.M0(2131751688, null), false, false, 32, yxbVar);
        LinearLayout i5 = ps9.i(context, 0);
        zw3Var2.removeView(zw3Var2.d);
        ezb.A(zw3Var2.d, cyb.B6, yxbVar);
        zw3Var2.d.setPadding(0, bm.M(15.0f), bm.M(63.0f), bm.M(15.0f));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 17.0f);
        textView3.setText("@");
        ezb.X(textView3, i2, yxbVar);
        textView3.setGravity(17);
        textView3.setPadding(0, bm.M(15.0f), 0, bm.M(15.0f));
        i5.addView(textView3, h3f.k(21.0f, -1.0f, 0.0f, 0.0f, -2, -1));
        i5.addView(zw3Var2.d, h3f.q(0, -1, 119.0f, 1, 0, 0, 0, 0));
        zw3Var2.addView(i5, h3f.c(-1.0f, -1));
        Drawable Y2 = cyb.Y(bm.M(16.0f), cyb.u0(i4, yxbVar));
        azb M3 = ezb.M(i4);
        zw3Var2.setBackground(Y2);
        ezb.j(zw3Var2, Y2, M3, null, yxbVar);
        zw3Var2.d.setImeOptions(6);
        zw3Var2.d.setInputType(rv7.a2);
        zw3Var2.d.setSingleLine(true);
        String str3 = tL_requestPeerTypeCreateBot.suggested_username;
        if (str3 != null) {
            str3 = str3.trim();
        }
        zw3Var2.setText(str3);
        k33Var.addView(zw3Var2, h3f.t(-1, -2, 55, 12, 0, 12, 0));
        zw3Var.d.setOnEditorActionListener(new t6(zw3Var2, (byte) 10));
        mvb mvbVar2 = new mvb(context, yxbVar);
        k33Var.addView(mvbVar2, h3f.t(-1, -2, 55, 9, 0, 9, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        String str4 = str3;
        linearLayout.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        linearLayout.setClipToPadding(false);
        k33Var.addView(linearLayout, h3f.o(-1, -2));
        o61 o61Var = new o61(yxbVar, context, true);
        o61Var.setRoundRadius(24);
        o61Var.e();
        o61Var.setColor(cyb.p1(0.1f, cyb.u0(i2, yxbVar)));
        if (o61Var.getBackground() != null) {
            Drawable background = o61Var.getBackground();
            azb K = ezb.K(0.1f, i2);
            o61Var.setBackground(background);
            str = null;
            ezb.j(o61Var, background, K, null, yxbVar);
        } else {
            str = null;
        }
        o61Var.setText(hi6.M0(2131752564, str));
        linearLayout.addView(o61Var, h3f.q(0, 48, 119.0f, 1, 0, 0, 5, 0));
        o61 i6 = j4c.i(24, yxbVar, context, true);
        i6.setText(hi6.M0(2131751700, null));
        linearLayout.addView(i6, h3f.q(0, 48, 119.0f, 1, 5, 0, 0, 0));
        g.R0 = false;
        g.O0 = true;
        g.n = true;
        g.p0(cyb.U6);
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
            P2 = hi6.M0(2131751685, null);
            zArr = zArr2;
            b = 0;
        } else {
            zArr = zArr2;
            b = 0;
            P2 = bm.P2(hi6.a0(null, null, 2131751679, b2), i3, yxbVar, f33Var, false);
        }
        g33 g33Var = new g33(mvbVar2, P2, yxbVar, b);
        mv6 mv6Var = new mv6(iArr3, runnableArr, iArr2, i, (byte) 19);
        ty2 ty2Var = new ty2(zw3Var2, treeSet, (byte) 7);
        h33 h33Var = new h33(zArr3, iArr, mv6Var, strArr, i6, zw3Var2, treeSet, g33Var, mvbVar2, yxbVar, iArr3, runnableArr, iArr2, i, f33Var, g);
        g33Var.run();
        boolean[] zArr4 = zArr;
        i33 i33Var = new i33(zArr3, iArr, zw3Var2, treeSet, strArr, h33Var, zw3Var, iArr4, mv6Var, i6, z, i, user, zArr4, xmcVar, g, f33Var, yxbVar, mvbVar2, context);
        zw3Var2.d.addTextChangedListener(new j33(ty2Var, h33Var));
        ty2Var.run();
        if (!TextUtils.isEmpty(str4)) {
            h33Var.run();
        }
        zw3Var2.d.setOnEditorActionListener(new t6(i33Var, (byte) 11));
        o61Var.setOnClickListener(new lh(g, (byte) 5));
        i6.setEnabled(false);
        i6.setOnClickListener(new x81(i33Var, (byte) 23));
        g.setOnDismissListener(new e33(zArr3, mv6Var, zArr4, xmcVar, iArr, i));
        g.show();
    }
}
