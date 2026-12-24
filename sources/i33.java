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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class i33 {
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
            str2 = i == 0 ? l : i == arrayList.size() - 1 ? wi6.a0(null, null, 2131751675, str2, l) : wi6.a0(null, null, 2131751677, str2, l);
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

    public static CharSequence d(int i, String str, TreeSet treeSet, String str2, d33 d33Var, k0c k0cVar) {
        if (str2 != null) {
            String upperCase = str2.toUpperCase(Locale.US);
            upperCase.getClass();
            switch (upperCase) {
                case "OWNER_USERNAMES_LIMIT_EXCEEDED":
                    return wi6.a0(null, null, 2131751681, Integer.valueOf(pk7.u1(i).n4.f0.f()), b(treeSet));
                case "PREMIUM_ACCOUNT_REQUIRED":
                    String c = c(str, treeSet);
                    return bm.Q2(c == null ? wi6.M0(2131751679, null) : wi6.a0(null, null, 2131751680, c), p0c.Rc, k0cVar, d33Var, false);
                case "ADDITIONAL_USERNAME_SUFFIX_MISSING":
                    return wi6.a0(null, null, 2131751678, b(treeSet));
                case "USERNAME_INVALID":
                    return wi6.M0(2131743133, null);
                case "USERNAME_PURCHASE_AVAILABLE":
                case "USERNAME_OCCUPIED":
                    return wi6.M0(2131743135, null);
                case "BOT_USERNAMES_LIMIT_EXCEEDED":
                    return wi6.M0(2131751684, null);
            }
        }
        return null;
    }

    public static void e(Context context, int i, TLRPC.User user, TLRPC.TL_requestPeerTypeCreateBot tL_requestPeerTypeCreateBot, boolean z, cqc cqcVar, k0c k0cVar, j41 j41Var) {
        String str;
        boolean[] zArr;
        CharSequence Q2;
        j41 j41Var2;
        if (!user.bot_can_manage_bots) {
            if (j41Var == null) {
                e T = LaunchActivity.T();
                if (T == null) {
                    cqcVar.a(null);
                    return;
                }
                j41Var2 = j41.b0(T);
            } else {
                j41Var2 = j41Var;
            }
            j41Var2.Q(R.raw.error, 36, bm.P2(p0c.u0(p0c.pj, k0cVar), wi6.a0(null, null, 2131751686, TextUtils.isEmpty(moc.p(user)) ? moc.r(user) : "@" + moc.p(user)))).j();
            cqcVar.a(null);
            return;
        }
        TreeSet treeSet = new TreeSet();
        Set<String> set = pk7.u1(i).n4.A0.f;
        if (set != null) {
            for (String str2 : set) {
                if (!TextUtils.isEmpty(str2)) {
                    treeSet.add(str2.toLowerCase(Locale.US));
                }
            }
        }
        treeSet.remove("bot");
        ry0 g = nu9.g(1, k0cVar, context, true);
        h33 h33Var = new h33(context);
        h33Var.setClipChildren(false);
        h33Var.setClipToPadding(false);
        h33Var.setOrientation(1);
        g.N = h33Var;
        mf0 mf0Var = new mf0(context);
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.q(user);
        mf0Var.g(user, ad0Var);
        mf0Var.setRoundRadius(bm.M(40.0f));
        h33Var.addView(mf0Var, n6f.t(80, 80, 49, 0, 22, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        int i2 = p0c.A6;
        r1c.X(textView, i2, k0cVar);
        xu2.p(20.0f, 1, 2131751687, textView, null);
        textView.setGravity(17);
        h33Var.addView(textView, n6f.t(-1, -2, 55, 16, 0, 16, 5));
        TextView textView2 = new TextView(context);
        r1c.X(textView2, i2, k0cVar);
        textView2.setTextSize(1, 14.0f);
        String a0 = wi6.a0(null, null, 2131751688, moc.r(user));
        int i3 = p0c.Rc;
        textView2.setText(bm.Q2(a0, i3, k0cVar, null, true));
        textView2.setGravity(17);
        h33Var.addView(textView2, n6f.t(-1, -2, 55, 16, 0, 16, 22));
        bx3 bx3Var = new bx3(context, wi6.M0(2131751690, null), false, false, -1, k0cVar);
        bx3Var.d.setImeOptions(5);
        int M = bm.M(16.0f);
        int i4 = p0c.X5;
        ShapeDrawable Z = p0c.Z(M, p0c.u0(i4, k0cVar));
        n1c M2 = r1c.M(i4);
        bx3Var.setBackground(Z);
        r1c.j(bx3Var, Z, M2, null, k0cVar);
        bx3Var.setText(tL_requestPeerTypeCreateBot.suggested_name);
        h33Var.addView(bx3Var, n6f.t(-1, -2, 55, 12, 0, 12, 0));
        wxb wxbVar = new wxb(context, k0cVar);
        wxbVar.setText(wi6.M0(2131751689, null));
        h33Var.addView(wxbVar, n6f.t(-1, -2, 55, 9, 0, 9, 0));
        bx3 bx3Var2 = new bx3(context, wi6.M0(2131751685, null), false, false, 32, k0cVar);
        LinearLayout i5 = nu9.i(context, 0);
        bx3Var2.removeView(bx3Var2.d);
        r1c.A(bx3Var2.d, p0c.B6, k0cVar);
        bx3Var2.d.setPadding(0, bm.M(15.0f), bm.M(63.0f), bm.M(15.0f));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 17.0f);
        textView3.setText("@");
        r1c.X(textView3, i2, k0cVar);
        textView3.setGravity(17);
        textView3.setPadding(0, bm.M(15.0f), 0, bm.M(15.0f));
        i5.addView(textView3, n6f.k(21.0f, -1.0f, 0.0f, 0.0f, -2, -1));
        i5.addView(bx3Var2.d, n6f.q(0, -1, 119.0f, 1, 0, 0, 0, 0));
        bx3Var2.addView(i5, n6f.c(-1.0f, -1));
        Drawable Z2 = p0c.Z(bm.M(16.0f), p0c.u0(i4, k0cVar));
        n1c M3 = r1c.M(i4);
        bx3Var2.setBackground(Z2);
        r1c.j(bx3Var2, Z2, M3, null, k0cVar);
        bx3Var2.d.setImeOptions(6);
        bx3Var2.d.setInputType(xw7.a2);
        bx3Var2.d.setSingleLine(true);
        String str3 = tL_requestPeerTypeCreateBot.suggested_username;
        if (str3 != null) {
            str3 = str3.trim();
        }
        bx3Var2.setText(str3);
        h33Var.addView(bx3Var2, n6f.t(-1, -2, 55, 12, 0, 12, 0));
        bx3Var.d.setOnEditorActionListener(new t6(bx3Var2, (byte) 10));
        wxb wxbVar2 = new wxb(context, k0cVar);
        h33Var.addView(wxbVar2, n6f.t(-1, -2, 55, 9, 0, 9, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        String str4 = str3;
        linearLayout.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        linearLayout.setClipToPadding(false);
        h33Var.addView(linearLayout, n6f.o(-1, -2));
        l61 l61Var = new l61(k0cVar, context, true);
        l61Var.setRoundRadius(24);
        l61Var.e();
        l61Var.setColor(p0c.p1(0.1f, p0c.u0(i2, k0cVar)));
        if (l61Var.getBackground() != null) {
            Drawable background = l61Var.getBackground();
            n1c K = r1c.K(0.1f, i2);
            l61Var.setBackground(background);
            str = null;
            r1c.j(l61Var, background, K, null, k0cVar);
        } else {
            str = null;
        }
        l61Var.setText(wi6.M0(2131752564, str));
        linearLayout.addView(l61Var, n6f.q(0, 48, 119.0f, 1, 0, 0, 5, 0));
        l61 i6 = m0c.i(24, k0cVar, context, true);
        i6.setText(wi6.M0(2131751697, null));
        linearLayout.addView(i6, n6f.q(0, 48, 119.0f, 1, 5, 0, 0, 0));
        g.R0 = false;
        g.O0 = true;
        g.n = true;
        g.q0(p0c.U6);
        g.F();
        new WeakReference(g);
        boolean[] zArr2 = new boolean[1];
        boolean[] zArr3 = new boolean[1];
        String[] strArr = new String[1];
        int[] iArr = {-1};
        int[] iArr2 = {-1};
        int[] iArr3 = new int[1];
        Runnable[] runnableArr = new Runnable[1];
        int[] iArr4 = {4};
        d33 d33Var = new d33((Object) g, i, (byte) 0);
        String b = b(treeSet);
        if (TextUtils.isEmpty(b)) {
            Q2 = wi6.M0(2131751682, null);
            zArr = zArr2;
        } else {
            zArr = zArr2;
            Q2 = bm.Q2(wi6.a0(null, null, 2131751676, b), i3, k0cVar, d33Var, false);
        }
        n13 n13Var = new n13(wxbVar2, Q2, k0cVar, (byte) 1);
        rw6 rw6Var = new rw6(iArr3, runnableArr, iArr2, i, (byte) 19);
        qy2 qy2Var = new qy2(bx3Var2, treeSet, (byte) 7);
        e33 e33Var = new e33(zArr3, iArr, rw6Var, strArr, i6, bx3Var2, treeSet, n13Var, wxbVar2, k0cVar, iArr3, runnableArr, iArr2, i, d33Var, g);
        n13Var.run();
        boolean[] zArr4 = zArr;
        f33 f33Var = new f33(zArr3, iArr, bx3Var2, treeSet, strArr, e33Var, bx3Var, iArr4, rw6Var, i6, z, i, user, zArr4, cqcVar, g, d33Var, k0cVar, wxbVar2, context);
        bx3Var2.d.addTextChangedListener(new g33(qy2Var, e33Var));
        qy2Var.run();
        if (!TextUtils.isEmpty(str4)) {
            e33Var.run();
        }
        bx3Var2.d.setOnEditorActionListener(new t6(f33Var, (byte) 11));
        l61Var.setOnClickListener(new lh(g, (byte) 5));
        i6.setEnabled(false);
        i6.setOnClickListener(new u81(f33Var, (byte) 23));
        g.setOnDismissListener(new c33(zArr3, rw6Var, zArr4, cqcVar, iArr, i));
        g.show();
    }
}
