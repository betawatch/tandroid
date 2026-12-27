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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class j53 {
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
            str2 = i == 0 ? k : i == arrayList.size() - 1 ? oo6.a0(null, null, 2131751642, str2, k) : oo6.a0(null, null, 2131751644, str2, k);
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

    public static CharSequence d(int i, String str, TreeSet treeSet, String str2, e53 e53Var, bqd bqdVar) {
        if (str2 != null) {
            String upperCase = str2.toUpperCase(Locale.US);
            upperCase.getClass();
            switch (upperCase) {
                case "OWNER_USERNAMES_LIMIT_EXCEEDED":
                    return oo6.a0(null, null, 2131751648, Integer.valueOf(wp7.w1(i).r4.e0.f()), b(treeSet));
                case "PREMIUM_ACCOUNT_REQUIRED":
                    String c = c(str, treeSet);
                    return an.R2(c == null ? oo6.M0(2131751646, null) : oo6.a0(null, null, 2131751647, c), fqd.Rc, bqdVar, e53Var, false);
                case "ADDITIONAL_USERNAME_SUFFIX_MISSING":
                    return oo6.a0(null, null, 2131751645, b(treeSet));
                case "USERNAME_INVALID":
                    return oo6.M0(2131743105, null);
                case "USERNAME_PURCHASE_AVAILABLE":
                case "USERNAME_OCCUPIED":
                    return oo6.M0(2131743107, null);
                case "BOT_USERNAMES_LIMIT_EXCEEDED":
                    return oo6.M0(2131751651, null);
            }
        }
        return null;
    }

    public static void e(Context context, int i, TLRPC.User user, TLRPC.TL_requestPeerTypeCreateBot tL_requestPeerTypeCreateBot, boolean z, ege egeVar, bqd bqdVar, w51 w51Var) {
        String str;
        Runnable[] runnableArr;
        CharSequence R2;
        w51 w51Var2;
        if (!user.bot_can_manage_bots) {
            if (w51Var == null) {
                e T = LaunchActivity.T();
                if (T == null) {
                    egeVar.a(null);
                    return;
                }
                w51Var2 = w51.b0(T);
            } else {
                w51Var2 = w51Var;
            }
            w51Var2.Q(R.raw.error, 36, an.Q2(fqd.u0(fqd.pj, bqdVar), oo6.a0(null, null, 2131751653, TextUtils.isEmpty(nee.p(user)) ? nee.r(user) : "@" + nee.p(user)))).j();
            egeVar.a(null);
            return;
        }
        TreeSet treeSet = new TreeSet();
        Set<String> set = wp7.w1(i).r4.B0.f;
        if (set != null) {
            for (String str2 : set) {
                if (!TextUtils.isEmpty(str2)) {
                    treeSet.add(str2.toLowerCase(Locale.US));
                }
            }
        }
        treeSet.remove("bot");
        d01 h = dd9.h(1, bqdVar, context, true);
        i53 i53Var = new i53(context);
        i53Var.setClipChildren(false);
        i53Var.setClipToPadding(false);
        i53Var.setOrientation(1);
        h.Q = i53Var;
        vg0 vg0Var = new vg0(context);
        je0 je0Var = new je0((bqd) null);
        je0Var.q(user);
        vg0Var.g(user, je0Var);
        vg0Var.setRoundRadius(an.M(40.0f));
        i53Var.addView(vg0Var, hyg.t(80, 80, 49, 0, 22, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(an.o());
        int i2 = fqd.A6;
        hrd.X(textView, i2, bqdVar);
        rw2.q(20.0f, 1, 2131751654, textView, null);
        textView.setGravity(17);
        i53Var.addView(textView, hyg.t(-1, -2, 55, 16, 0, 16, 5));
        TextView textView2 = new TextView(context);
        hrd.X(textView2, i2, bqdVar);
        textView2.setTextSize(1, 14.0f);
        String a0 = oo6.a0(null, null, 2131751655, nee.r(user));
        int i3 = fqd.Rc;
        textView2.setText(an.R2(a0, i3, bqdVar, null, true));
        textView2.setGravity(17);
        i53Var.addView(textView2, hyg.t(-1, -2, 55, 16, 0, 16, 22));
        p04 p04Var = new p04(context, oo6.M0(2131751657, null), false, false, -1, bqdVar);
        p04Var.d.setImeOptions(5);
        int M = an.M(16.0f);
        int i4 = fqd.X5;
        ShapeDrawable Z = fqd.Z(M, fqd.u0(i4, bqdVar));
        drd M2 = hrd.M(i4);
        p04Var.setBackground(Z);
        hrd.j(p04Var, Z, M2, null, bqdVar);
        p04Var.setText(tL_requestPeerTypeCreateBot.suggested_name);
        i53Var.addView(p04Var, hyg.t(-1, -2, 55, 12, 0, 12, 0));
        ond ondVar = new ond(context, bqdVar);
        ondVar.setText(oo6.M0(2131751656, null));
        i53Var.addView(ondVar, hyg.t(-1, -2, 55, 9, 0, 9, 0));
        p04 p04Var2 = new p04(context, oo6.M0(2131751652, null), false, false, 32, bqdVar);
        LinearLayout j = dd9.j(context, 0);
        p04Var2.removeView(p04Var2.d);
        hrd.A(p04Var2.d, fqd.B6, bqdVar);
        p04Var2.d.setPadding(0, an.M(15.0f), an.M(63.0f), an.M(15.0f));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 17.0f);
        textView3.setText("@");
        hrd.X(textView3, i2, bqdVar);
        textView3.setGravity(17);
        textView3.setPadding(0, an.M(15.0f), 0, an.M(15.0f));
        j.addView(textView3, hyg.k(21.0f, -1.0f, 0.0f, 0.0f, -2, -1));
        j.addView(p04Var2.d, hyg.q(0, -1, 119.0f, 1, 0, 0, 0, 0));
        p04Var2.addView(j, hyg.c(-1.0f, -1));
        Drawable Z2 = fqd.Z(an.M(16.0f), fqd.u0(i4, bqdVar));
        drd M3 = hrd.M(i4);
        p04Var2.setBackground(Z2);
        hrd.j(p04Var2, Z2, M3, null, bqdVar);
        p04Var2.d.setImeOptions(6);
        p04Var2.d.setInputType(q28.a2);
        p04Var2.d.setSingleLine(true);
        String str3 = tL_requestPeerTypeCreateBot.suggested_username;
        if (str3 != null) {
            str3 = str3.trim();
        }
        p04Var2.setText(str3);
        i53Var.addView(p04Var2, hyg.t(-1, -2, 55, 12, 0, 12, 0));
        p04Var.d.setOnEditorActionListener(new t6(p04Var2, (byte) 11));
        ond ondVar2 = new ond(context, bqdVar);
        i53Var.addView(ondVar2, hyg.t(-1, -2, 55, 9, 0, 9, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        String str4 = str3;
        linearLayout.setPadding(an.M(12.0f), an.M(12.0f), an.M(12.0f), an.M(12.0f));
        linearLayout.setClipToPadding(false);
        i53Var.addView(linearLayout, hyg.o(-1, -2));
        y71 y71Var = new y71(bqdVar, context, true);
        y71Var.setRoundRadius(24);
        y71Var.e();
        y71Var.setColor(fqd.q1(0.1f, fqd.u0(i2, bqdVar)));
        if (y71Var.getBackground() != null) {
            Drawable background = y71Var.getBackground();
            drd K = hrd.K(0.1f, i2);
            y71Var.setBackground(background);
            str = null;
            hrd.j(y71Var, background, K, null, bqdVar);
        } else {
            str = null;
        }
        y71Var.setText(oo6.M0(2131752532, str));
        linearLayout.addView(y71Var, hyg.q(0, 48, 119.0f, 1, 0, 0, 5, 0));
        y71 g = uwb.g(24, bqdVar, context, true);
        g.setText(oo6.M0(2131751664, null));
        linearLayout.addView(g, hyg.q(0, 48, 119.0f, 1, 5, 0, 0, 0));
        h.U0 = false;
        h.R0 = true;
        h.n = true;
        h.q0(fqd.U6);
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
        e53 e53Var = new e53(h, i, (byte) 0);
        String b = b(treeSet);
        if (TextUtils.isEmpty(b)) {
            R2 = oo6.M0(2131751649, null);
            runnableArr = runnableArr2;
        } else {
            runnableArr = runnableArr2;
            R2 = an.R2(oo6.a0(null, null, 2131751643, b), i3, bqdVar, e53Var, false);
        }
        o33 o33Var = new o33(ondVar2, R2, bqdVar, (byte) 1);
        z17 z17Var = new z17(iArr3, runnableArr, iArr2, i, (byte) 19);
        rz2 rz2Var = new rz2(p04Var2, treeSet, (byte) 9);
        f53 f53Var = new f53(zArr2, iArr, z17Var, strArr, g, p04Var2, treeSet, o33Var, ondVar2, bqdVar, iArr3, runnableArr, iArr2, i, e53Var, h);
        o33Var.run();
        g53 g53Var = new g53(zArr2, iArr, p04Var2, treeSet, strArr, f53Var, p04Var, iArr4, z17Var, g, z, i, user, zArr, egeVar, h, e53Var, bqdVar, ondVar2, context);
        p04Var2.d.addTextChangedListener(new h53(rz2Var, f53Var));
        rz2Var.run();
        if (!TextUtils.isEmpty(str4)) {
            f53Var.run();
        }
        p04Var2.d.setOnEditorActionListener(new t6(g53Var, (byte) 12));
        y71Var.setOnClickListener(new li(h, (byte) 5));
        g.setEnabled(false);
        g.setOnClickListener(new s91(g53Var, (byte) 24));
        h.setOnDismissListener(new d53(zArr2, z17Var, zArr, egeVar, iArr, i));
        h.show();
    }
}
