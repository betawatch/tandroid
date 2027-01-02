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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class brh {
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
            String k = b50.k(new StringBuilder("'"), (String) arrayList.get(i), "'");
            str2 = i == 0 ? k : i == arrayList.size() - 1 ? md6.a0(null, null, 2131751642, str2, k) : md6.a0(null, null, 2131751644, str2, k);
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

    public static CharSequence d(int i, String str, TreeSet treeSet, String str2, wz2 wz2Var, ave aveVar) {
        if (str2 != null) {
            String upperCase = str2.toUpperCase(Locale.US);
            upperCase.getClass();
            switch (upperCase) {
                case "OWNER_USERNAMES_LIMIT_EXCEEDED":
                    return md6.a0(null, null, 2131751648, Integer.valueOf(rd7.w1(i).r4.f0.f()), b(treeSet));
                case "PREMIUM_ACCOUNT_REQUIRED":
                    String c = c(str, treeSet);
                    return pm.R2(c == null ? md6.M0(2131751646, null) : md6.a0(null, null, 2131751647, c), eve.Rc, aveVar, wz2Var, false);
                case "ADDITIONAL_USERNAME_SUFFIX_MISSING":
                    return md6.a0(null, null, 2131751645, b(treeSet));
                case "USERNAME_INVALID":
                    return md6.M0(2131743007, null);
                case "USERNAME_PURCHASE_AVAILABLE":
                case "USERNAME_OCCUPIED":
                    return md6.M0(2131743009, null);
                case "BOT_USERNAMES_LIMIT_EXCEEDED":
                    return md6.M0(2131751651, null);
            }
        }
        return null;
    }

    public static void e(Context context, int i, w8d w8dVar, hrc hrcVar, boolean z, xjf xjfVar, ave aveVar, d41 d41Var) {
        String str;
        Runnable[] runnableArr;
        CharSequence R2;
        d41 d41Var2;
        if (!w8dVar.bot_can_manage_bots) {
            if (d41Var == null) {
                e T = LaunchActivity.T();
                if (T == null) {
                    xjfVar.a(null);
                    return;
                }
                d41Var2 = d41.b0(T);
            } else {
                d41Var2 = d41Var;
            }
            d41Var2.Q(R.raw.error, 36, pm.Q2(eve.u0(eve.pj, aveVar), md6.a0(null, null, 2131751653, TextUtils.isEmpty(hif.p(w8dVar)) ? hif.r(w8dVar) : "@" + hif.p(w8dVar)))).j();
            xjfVar.a(null);
            return;
        }
        TreeSet treeSet = new TreeSet();
        Set<String> set = (Set) rd7.w1(i).r4.C0.g;
        if (set != null) {
            for (String str2 : set) {
                if (!TextUtils.isEmpty(str2)) {
                    treeSet.add(str2.toLowerCase(Locale.US));
                }
            }
        }
        treeSet.remove("bot");
        ny0 g = s98.g(1, aveVar, context, true);
        zz2 zz2Var = new zz2(context);
        zz2Var.setClipChildren(false);
        zz2Var.setClipToPadding(false);
        zz2Var.setOrientation(1);
        g.Q = zz2Var;
        vf0 vf0Var = new vf0(context);
        md0 md0Var = new md0((ave) null);
        md0Var.p(w8dVar);
        vf0Var.h(w8dVar, md0Var);
        vf0Var.setRoundRadius(pm.M(40.0f));
        zz2Var.addView(vf0Var, f2i.t(80, 80, 49, 0, 22, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(pm.o());
        int i2 = eve.A6;
        fwe.X(textView, i2, aveVar);
        s98.l(20.0f, 1, 2131751654, textView, null);
        textView.setGravity(17);
        zz2Var.addView(textView, f2i.t(-1, -2, 55, 16, 0, 16, 5));
        TextView textView2 = new TextView(context);
        fwe.X(textView2, i2, aveVar);
        textView2.setTextSize(1, 14.0f);
        String a0 = md6.a0(null, null, 2131751655, hif.r(w8dVar));
        int i3 = eve.Rc;
        textView2.setText(pm.R2(a0, i3, aveVar, null, true));
        textView2.setGravity(17);
        zz2Var.addView(textView2, f2i.t(-1, -2, 55, 16, 0, 16, 22));
        qu3 qu3Var = new qu3(context, md6.M0(2131751657, null), false, false, -1, aveVar);
        qu3Var.d.setImeOptions(5);
        int M = pm.M(16.0f);
        int i4 = eve.X5;
        ShapeDrawable Z = eve.Z(M, eve.u0(i4, aveVar));
        bwe M2 = fwe.M(i4);
        qu3Var.setBackground(Z);
        fwe.j(qu3Var, Z, M2, null, aveVar);
        qu3Var.setText(hrcVar.suggested_name);
        zz2Var.addView(qu3Var, f2i.t(-1, -2, 55, 12, 0, 12, 0));
        mse mseVar = new mse(context, aveVar);
        mseVar.setText(md6.M0(2131751656, null));
        zz2Var.addView(mseVar, f2i.t(-1, -2, 55, 9, 0, 9, 0));
        qu3 qu3Var2 = new qu3(context, md6.M0(2131751652, null), false, false, 32, aveVar);
        LinearLayout j = s98.j(context, 0);
        qu3Var2.removeView(qu3Var2.d);
        fwe.A(qu3Var2.d, eve.B6, aveVar);
        qu3Var2.d.setPadding(0, pm.M(15.0f), pm.M(63.0f), pm.M(15.0f));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 17.0f);
        textView3.setText("@");
        fwe.X(textView3, i2, aveVar);
        textView3.setGravity(17);
        textView3.setPadding(0, pm.M(15.0f), 0, pm.M(15.0f));
        j.addView(textView3, f2i.k(21.0f, -1.0f, 0.0f, 0.0f, -2, -1));
        j.addView(qu3Var2.d, f2i.q(0, -1, 119.0f, 1, 0, 0, 0, 0));
        qu3Var2.addView(j, f2i.c(-1.0f, -1));
        Drawable Z2 = eve.Z(pm.M(16.0f), eve.u0(i4, aveVar));
        bwe M3 = fwe.M(i4);
        qu3Var2.setBackground(Z2);
        fwe.j(qu3Var2, Z2, M3, null, aveVar);
        qu3Var2.d.setImeOptions(6);
        qu3Var2.d.setInputType(jq7.a2);
        qu3Var2.d.setSingleLine(true);
        String str3 = hrcVar.suggested_username;
        if (str3 != null) {
            str3 = str3.trim();
        }
        qu3Var2.setText(str3);
        zz2Var.addView(qu3Var2, f2i.t(-1, -2, 55, 12, 0, 12, 0));
        qu3Var.d.setOnEditorActionListener(new u6(qu3Var2, (byte) 11));
        mse mseVar2 = new mse(context, aveVar);
        zz2Var.addView(mseVar2, f2i.t(-1, -2, 55, 9, 0, 9, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        String str4 = str3;
        linearLayout.setPadding(pm.M(12.0f), pm.M(12.0f), pm.M(12.0f), pm.M(12.0f));
        linearLayout.setClipToPadding(false);
        zz2Var.addView(linearLayout, f2i.o(-1, -2));
        e61 e61Var = new e61(aveVar, context, true);
        e61Var.setRoundRadius(24);
        e61Var.e();
        e61Var.setColor(eve.q1(0.1f, eve.u0(i2, aveVar)));
        if (e61Var.getBackground() != null) {
            Drawable background = e61Var.getBackground();
            bwe K = fwe.K(0.1f, i2);
            e61Var.setBackground(background);
            str = null;
            fwe.j(e61Var, background, K, null, aveVar);
        } else {
            str = null;
        }
        e61Var.setText(md6.M0(2131752532, str));
        linearLayout.addView(e61Var, f2i.q(0, 48, 119.0f, 1, 0, 0, 5, 0));
        e61 g2 = dja.g(24, aveVar, context, true);
        g2.setText(md6.M0(2131751664, null));
        linearLayout.addView(g2, f2i.q(0, 48, 119.0f, 1, 5, 0, 0, 0));
        g.U0 = false;
        g.R0 = true;
        g.n = true;
        g.q0(eve.U6);
        g.D();
        new WeakReference(g);
        boolean[] zArr = new boolean[1];
        boolean[] zArr2 = new boolean[1];
        String[] strArr = new String[1];
        int[] iArr = {-1};
        int[] iArr2 = {-1};
        int[] iArr3 = new int[1];
        Runnable[] runnableArr2 = new Runnable[1];
        int[] iArr4 = {4};
        wz2 wz2Var = new wz2((Object) g, i, (byte) 0);
        String b = b(treeSet);
        if (TextUtils.isEmpty(b)) {
            R2 = md6.M0(2131751649, null);
            runnableArr = runnableArr2;
        } else {
            runnableArr = runnableArr2;
            R2 = pm.R2(md6.a0(null, null, 2131751643, b), i3, aveVar, wz2Var, false);
        }
        qu2 qu2Var = new qu2(mseVar2, R2, aveVar, (byte) 2);
        er6 er6Var = new er6(iArr3, runnableArr, iArr2, i, (byte) 19);
        mu2 mu2Var = new mu2(qu3Var2, treeSet, (byte) 9);
        xz2 xz2Var = new xz2(zArr2, iArr, er6Var, strArr, g2, qu3Var2, treeSet, qu2Var, mseVar2, aveVar, iArr3, runnableArr, iArr2, i, wz2Var, g);
        qu2Var.run();
        yz2 yz2Var = new yz2(zArr2, iArr, qu3Var2, treeSet, strArr, xz2Var, qu3Var, iArr4, er6Var, g2, z, i, w8dVar, zArr, xjfVar, g, wz2Var, aveVar, mseVar2, context);
        qu3Var2.d.addTextChangedListener(new l00(mu2Var, xz2Var, false, (byte) 5));
        mu2Var.run();
        if (!TextUtils.isEmpty(str4)) {
            xz2Var.run();
        }
        qu3Var2.d.setOnEditorActionListener(new u6(yz2Var, (byte) 12));
        e61Var.setOnClickListener(new ni(g, (byte) 4));
        g2.setEnabled(false);
        g2.setOnClickListener(new x71(yz2Var, (byte) 24));
        g.setOnDismissListener(new vz2(zArr2, er6Var, zArr, xjfVar, iArr, i));
        g.show();
    }
}
