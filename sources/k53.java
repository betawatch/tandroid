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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class k53 {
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
            String k = w50.k(new StringBuilder("'"), (String) arrayList.get(i), "'");
            str2 = i == 0 ? k : i == arrayList.size() - 1 ? qo6.a0(null, null, 2131751642, str2, k) : qo6.a0(null, null, 2131751644, str2, k);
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

    public static CharSequence d(int i, String str, TreeSet treeSet, String str2, f53 f53Var, krd krdVar) {
        if (str2 != null) {
            String upperCase = str2.toUpperCase(Locale.US);
            upperCase.getClass();
            switch (upperCase) {
                case "OWNER_USERNAMES_LIMIT_EXCEEDED":
                    return qo6.a0(null, null, 2131751648, Integer.valueOf(kq7.w1(i).r4.f0.f()), b(treeSet));
                case "PREMIUM_ACCOUNT_REQUIRED":
                    String c = c(str, treeSet);
                    return an.R2(c == null ? qo6.M0(2131751646, null) : qo6.a0(null, null, 2131751647, c), ord.Rc, krdVar, f53Var, false);
                case "ADDITIONAL_USERNAME_SUFFIX_MISSING":
                    return qo6.a0(null, null, 2131751645, b(treeSet));
                case "USERNAME_INVALID":
                    return qo6.M0(2131743105, null);
                case "USERNAME_PURCHASE_AVAILABLE":
                case "USERNAME_OCCUPIED":
                    return qo6.M0(2131743107, null);
                case "BOT_USERNAMES_LIMIT_EXCEEDED":
                    return qo6.M0(2131751651, null);
            }
        }
        return null;
    }

    public static void e(Context context, int i, TLRPC.User user, TLRPC.TL_requestPeerTypeCreateBot tL_requestPeerTypeCreateBot, boolean z, qhe qheVar, krd krdVar, x51 x51Var) {
        String str;
        Runnable[] runnableArr;
        CharSequence R2;
        x51 x51Var2;
        if (!user.bot_can_manage_bots) {
            if (x51Var == null) {
                e T = LaunchActivity.T();
                if (T == null) {
                    qheVar.a(null);
                    return;
                }
                x51Var2 = x51.b0(T);
            } else {
                x51Var2 = x51Var;
            }
            x51Var2.Q(R.raw.error, 36, an.Q2(ord.u0(ord.pj, krdVar), qo6.a0(null, null, 2131751653, TextUtils.isEmpty(zfe.p(user)) ? zfe.r(user) : "@" + zfe.p(user)))).j();
            qheVar.a(null);
            return;
        }
        TreeSet treeSet = new TreeSet();
        Set<String> set = kq7.w1(i).r4.C0.f;
        if (set != null) {
            for (String str2 : set) {
                if (!TextUtils.isEmpty(str2)) {
                    treeSet.add(str2.toLowerCase(Locale.US));
                }
            }
        }
        treeSet.remove("bot");
        d01 h = de9.h(1, krdVar, context, true);
        j53 j53Var = new j53(context);
        j53Var.setClipChildren(false);
        j53Var.setClipToPadding(false);
        j53Var.setOrientation(1);
        h.Q = j53Var;
        vg0 vg0Var = new vg0(context);
        je0 je0Var = new je0((krd) null);
        je0Var.q(user);
        vg0Var.g(user, je0Var);
        vg0Var.setRoundRadius(an.M(40.0f));
        j53Var.addView(vg0Var, tzg.t(80, 80, 49, 0, 22, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(an.o());
        int i2 = ord.A6;
        qsd.X(textView, i2, krdVar);
        sw2.q(20.0f, 1, 2131751654, textView, null);
        textView.setGravity(17);
        j53Var.addView(textView, tzg.t(-1, -2, 55, 16, 0, 16, 5));
        TextView textView2 = new TextView(context);
        qsd.X(textView2, i2, krdVar);
        textView2.setTextSize(1, 14.0f);
        String a0 = qo6.a0(null, null, 2131751655, zfe.r(user));
        int i3 = ord.Rc;
        textView2.setText(an.R2(a0, i3, krdVar, null, true));
        textView2.setGravity(17);
        j53Var.addView(textView2, tzg.t(-1, -2, 55, 16, 0, 16, 22));
        q04 q04Var = new q04(context, qo6.M0(2131751657, null), false, false, -1, krdVar);
        q04Var.d.setImeOptions(5);
        int M = an.M(16.0f);
        int i4 = ord.X5;
        ShapeDrawable Z = ord.Z(M, ord.u0(i4, krdVar));
        msd M2 = qsd.M(i4);
        q04Var.setBackground(Z);
        qsd.j(q04Var, Z, M2, null, krdVar);
        q04Var.setText(tL_requestPeerTypeCreateBot.suggested_name);
        j53Var.addView(q04Var, tzg.t(-1, -2, 55, 12, 0, 12, 0));
        xod xodVar = new xod(context, krdVar);
        xodVar.setText(qo6.M0(2131751656, null));
        j53Var.addView(xodVar, tzg.t(-1, -2, 55, 9, 0, 9, 0));
        q04 q04Var2 = new q04(context, qo6.M0(2131751652, null), false, false, 32, krdVar);
        LinearLayout j = de9.j(context, 0);
        q04Var2.removeView(q04Var2.d);
        qsd.A(q04Var2.d, ord.B6, krdVar);
        q04Var2.d.setPadding(0, an.M(15.0f), an.M(63.0f), an.M(15.0f));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 17.0f);
        textView3.setText("@");
        qsd.X(textView3, i2, krdVar);
        textView3.setGravity(17);
        textView3.setPadding(0, an.M(15.0f), 0, an.M(15.0f));
        j.addView(textView3, tzg.k(21.0f, -1.0f, 0.0f, 0.0f, -2, -1));
        j.addView(q04Var2.d, tzg.q(0, -1, 119.0f, 1, 0, 0, 0, 0));
        q04Var2.addView(j, tzg.c(-1.0f, -1));
        Drawable Z2 = ord.Z(an.M(16.0f), ord.u0(i4, krdVar));
        msd M3 = qsd.M(i4);
        q04Var2.setBackground(Z2);
        qsd.j(q04Var2, Z2, M3, null, krdVar);
        q04Var2.d.setImeOptions(6);
        q04Var2.d.setInputType(e38.a2);
        q04Var2.d.setSingleLine(true);
        String str3 = tL_requestPeerTypeCreateBot.suggested_username;
        if (str3 != null) {
            str3 = str3.trim();
        }
        q04Var2.setText(str3);
        j53Var.addView(q04Var2, tzg.t(-1, -2, 55, 12, 0, 12, 0));
        q04Var.d.setOnEditorActionListener(new t6(q04Var2, (byte) 11));
        xod xodVar2 = new xod(context, krdVar);
        j53Var.addView(xodVar2, tzg.t(-1, -2, 55, 9, 0, 9, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        String str4 = str3;
        linearLayout.setPadding(an.M(12.0f), an.M(12.0f), an.M(12.0f), an.M(12.0f));
        linearLayout.setClipToPadding(false);
        j53Var.addView(linearLayout, tzg.o(-1, -2));
        z71 z71Var = new z71(krdVar, context, true);
        z71Var.setRoundRadius(24);
        z71Var.e();
        z71Var.setColor(ord.q1(0.1f, ord.u0(i2, krdVar)));
        if (z71Var.getBackground() != null) {
            Drawable background = z71Var.getBackground();
            msd K = qsd.K(0.1f, i2);
            z71Var.setBackground(background);
            str = null;
            qsd.j(z71Var, background, K, null, krdVar);
        } else {
            str = null;
        }
        z71Var.setText(qo6.M0(2131752532, str));
        linearLayout.addView(z71Var, tzg.q(0, 48, 119.0f, 1, 0, 0, 5, 0));
        z71 g = ayb.g(24, krdVar, context, true);
        g.setText(qo6.M0(2131751664, null));
        linearLayout.addView(g, tzg.q(0, 48, 119.0f, 1, 5, 0, 0, 0));
        h.U0 = false;
        h.R0 = true;
        h.n = true;
        h.q0(ord.U6);
        h.D();
        new WeakReference(h);
        boolean[] zArr = new boolean[1];
        boolean[] zArr2 = new boolean[1];
        String[] strArr = new String[1];
        int[] iArr = {-1};
        int[] iArr2 = {-1};
        int[] iArr3 = new int[1];
        Runnable[] runnableArr2 = new Runnable[1];
        int[] iArr4 = {4};
        f53 f53Var = new f53(h, i, (byte) 0);
        String b = b(treeSet);
        if (TextUtils.isEmpty(b)) {
            R2 = qo6.M0(2131751649, null);
            runnableArr = runnableArr2;
        } else {
            runnableArr = runnableArr2;
            R2 = an.R2(qo6.a0(null, null, 2131751643, b), i3, krdVar, f53Var, false);
        }
        p33 p33Var = new p33(xodVar2, R2, krdVar, (byte) 1);
        n27 n27Var = new n27(iArr3, runnableArr, iArr2, i, (byte) 19);
        sz2 sz2Var = new sz2(q04Var2, treeSet, (byte) 9);
        g53 g53Var = new g53(zArr2, iArr, n27Var, strArr, g, q04Var2, treeSet, p33Var, xodVar2, krdVar, iArr3, runnableArr, iArr2, i, f53Var, h);
        p33Var.run();
        h53 h53Var = new h53(zArr2, iArr, q04Var2, treeSet, strArr, g53Var, q04Var, iArr4, n27Var, g, z, i, user, zArr, qheVar, h, f53Var, krdVar, xodVar2, context);
        q04Var2.d.addTextChangedListener(new i53(sz2Var, g53Var));
        sz2Var.run();
        if (!TextUtils.isEmpty(str4)) {
            g53Var.run();
        }
        q04Var2.d.setOnEditorActionListener(new t6(h53Var, (byte) 12));
        z71Var.setOnClickListener(new li(h, (byte) 5));
        g.setEnabled(false);
        g.setOnClickListener(new t91(h53Var, (byte) 24));
        h.setOnDismissListener(new e53(zArr2, n27Var, zArr, qheVar, iArr, i));
        h.show();
    }
}
