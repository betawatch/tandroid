// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class rye extends mce implements m28 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout q0(Activity activity, bqd bqdVar, int i, String str) {
        LinearLayout m = jl4.m(activity, 0);
        m.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = fqd.A6;
        hrd.s(imageView, i2, bqdVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        m.addView(imageView, hyg.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        hrd.X(textView, i2, bqdVar);
        textView.setText(an.X2(str));
        m.addView(textView, hyg.p(-1, -2, 1.0f, 16));
        return m;
    }

    public static LinearLayout r0(int i, int i2, bqd bqdVar, Context context, ArrayList arrayList) {
        LinearLayout j = dd9.j(context, 1);
        int i3 = i;
        while (i3 < i2) {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            TextView textView = new TextView(context);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(8388613);
            textView.setIncludeFontPadding(false);
            textView.setLineSpacing(0.0f, 1.0f);
            hrd.X(textView, fqd.t6, bqdVar);
            StringBuilder sb = new StringBuilder();
            int i4 = i3 + 1;
            sb.append(i4);
            sb.append(".");
            textView.setText(sb.toString());
            TextView l = dd9.l(linearLayout, textView, hyg.t(26, -2, 8388613, 0, 0, 6, 0), context);
            l.setTextSize(1, 15.0f);
            l.setTypeface(an.o());
            l.setIncludeFontPadding(false);
            l.setLineSpacing(0.0f, 1.0f);
            hrd.X(l, fqd.A6, bqdVar);
            l.setText((CharSequence) arrayList.get(i3));
            linearLayout.addView(l, hyg.o(-2, -2));
            j.addView(linearLayout, hyg.t(-2, -2, 8388611, 0, i3 != i ? 10 : 0, 0, 0));
            i3 = i4;
        }
        return j;
    }

    public static void s0(Activity activity, ArrayList arrayList, bqd bqdVar, pse pseVar) {
        d01 d01Var;
        d01 j = g09.j(activity, false, 1, bqdVar);
        LinearLayout m = jl4.m(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, an.M(24.0f), 0, 0);
        vg0 vg0Var = new vg0(activity);
        vg0Var.setAspectFit(true);
        vg0Var.getImageReceiver().d = an.u0();
        c57.e0(an.u0()).g2(vg0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(vg0Var, hyg.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(an.o());
        textView.setGravity(1);
        g09.y(textView, fqd.A6, bqdVar, null, 2131742301);
        linearLayout.addView(textView, hyg.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        g09.y(textView2, fqd.t6, bqdVar, null, 2131742459);
        textView2.setMaxWidth(an.M(330.0f));
        textView2.setPadding(an.M(12.0f), an.M(4.0f), an.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, hyg.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout r0 = r0(0, size, bqdVar, activity, arrayList);
        LinearLayout r02 = r0(size, arrayList.size(), bqdVar, activity, arrayList);
        linearLayout3.addView(r0, hyg.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), hyg.o(10, 0));
        linearLayout3.addView(r02, hyg.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, hyg.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, hyg.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        m.addView(linearLayout, hyg.o(-1, -2));
        y71 y71Var = new y71(bqdVar, activity, true);
        y71Var.setRoundRadius(24);
        m.addView(y71Var, hyg.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        j.Q = m;
        j.D();
        if (pseVar != null) {
            int i = fqd.k7;
            y71Var.setColor(fqd.u0(i, bqdVar));
            if (y71Var.getBackground() != null) {
                Drawable background = y71Var.getBackground();
                drd M = hrd.M(i);
                y71Var.setBackground(background);
                hrd.j(y71Var, background, M, null, bqdVar);
            }
            y71Var.setText(oo6.M0(2131742585, null));
            d01Var = j;
            y71Var.setOnClickListener(new wh((Object) activity, (Object) bqdVar, (Object) pseVar, (Object) d01Var, (byte) 19));
        } else {
            d01Var = j;
            y71Var.setText(oo6.M0(2131742571, null));
            y71Var.setOnClickListener(new li(d01Var, (byte) 8));
        }
        d01Var.show();
    }

    public static void t0(Activity activity, bqd bqdVar, ege egeVar) {
        d01 j = g09.j(activity, false, 1, bqdVar);
        LinearLayout m = jl4.m(activity, 1);
        m.setPadding(0, 0, 0, an.M(8.0f));
        LinearLayout m2 = jl4.m(activity, 1);
        m2.setPadding(an.M(36.0f), 0, an.M(36.0f), 0);
        g0e g0eVar = new g0e(activity, bqdVar);
        g0eVar.setPadding(an.M(0.0f), an.M(24.0f), an.M(0.0f), an.M(4.0f));
        g0eVar.setEmojiSize(100);
        vg0 vg0Var = g0eVar.b;
        vg0Var.getImageReceiver().d = an.u0();
        c57.e0(an.u0()).g2(vg0Var, "RestrictedEmoji", "📝", "100_100");
        m2.addView(g0eVar, hyg.r(-1, -2, 7));
        String M0 = oo6.M0(2131742456, null);
        nj6 nj6Var = g0eVar.c;
        CharSequence m3 = o24.m(M0, nj6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = oo6.M0(2131742457, null);
        nj6 nj6Var2 = g0eVar.d;
        g0eVar.a(m3, o24.m(M02, nj6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        hrd.X(nj6Var, fqd.A6, bqdVar);
        hrd.X(nj6Var2, fqd.t6, bqdVar);
        q28.i(nj6Var);
        q28.i(nj6Var2);
        m2.addView(q0(activity, bqdVar, R.drawable.wallet_learn_hidden, oo6.M0(2131742455, null)));
        m2.addView(q0(activity, bqdVar, R.drawable.wallet_learn_warn, oo6.M0(2131742460, null)));
        m2.addView(q0(activity, bqdVar, R.drawable.wallet_learn_protected, oo6.M0(2131742454, null)));
        m.addView(m2, hyg.o(-1, -2));
        y71 y71Var = new y71(bqdVar, activity, true);
        y71Var.setRoundRadius(24);
        y71Var.i(oo6.M0(2131742458, null), false, true);
        m.addView(y71Var, hyg.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        j.Q = m;
        j.D();
        y71Var.setOnClickListener(new wh((Object) y71Var, (Object) egeVar, (Object) j, (Object) bqdVar, (byte) 20));
        j.show();
    }

    @Override // mce, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.z1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i != q28.i4 || (zaVar = this.a) == null) {
            return;
        }
        zaVar.j3.O(true);
    }

    @Override // mce
    public final CharSequence i0() {
        return oo6.M0(2131742522, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // mce
    public final void j0(zae zaeVar, View view) {
        int i = zaeVar.d;
        byte b = 1;
        if (i == 1) {
            c F = c.F(this.currentAccount);
            if (!F.f()) {
                t0(getParentActivity(), getResourceProvider(), new lye(this, (byte) 0));
                return;
            }
            kye kyeVar = new kye();
            kyeVar.s = F.G();
            presentFragment(kyeVar);
            return;
        }
        if (i == 3) {
            c F2 = c.F(this.currentAccount);
            df dfVar = new df(3, null, getParentActivity());
            dfVar.r(500L);
            nye nyeVar = new nye(this, dfVar, F2);
            c.V("emulate disable backup: when ready");
            dn4 dn4Var = new dn4(F2, nyeVar, (byte) 28);
            if (!F2.R() || F2.f == null) {
                F2.y.add(new WeakReference(dn4Var));
                return;
            } else {
                dn4Var.run();
                return;
            }
        }
        byte b2 = 2;
        if (i == 2) {
            c F3 = c.F(this.currentAccount);
            lye lyeVar = new lye(this, b);
            c.V("enable backup: when ready...");
            F3.H0(new dn4(F3, lyeVar, (byte) 26));
            return;
        }
        if (i != 4) {
            if (zaeVar.J(pye.class)) {
                String charSequence = zaeVar.m.toString();
                t0(getParentActivity(), getResourceProvider(), new bx0((Object) this, (Object) c.F(this.currentAccount), (Object) charSequence, (Object) new ff5(this.currentAccount, getParentActivity(), charSequence), (byte) 26));
                return;
            }
            return;
        }
        Activity parentActivity = getParentActivity();
        String M0 = oo6.M0(2131742581, null);
        String M02 = oo6.M0(2131742582, null);
        boolean z = z31.a;
        df f0 = dl.f0(parentActivity, M0, M02, null, oo6.M0(2131742584, null), new lye(this, b2), getResourceProvider(), false);
        TextView textView = (TextView) f0.d(-1);
        if (textView != null) {
            hrd.X(textView, fqd.k7, f0.m1);
        }
    }

    @Override // mce
    public final boolean k0(zae zaeVar, View view) {
        return false;
    }

    public final void l0() {
        bwe.Y0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void m0(Boolean bool) {
        c F = c.F(this.currentAccount);
        if (bool.booleanValue()) {
            boolean z = z31.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.V = oo6.M0(2131742452, null);
        alertDialog$Builder.j(oo6.M0(2131742594, null), new ek8((Object) this, (Object) bool, (Object) F, (byte) 22));
        alertDialog$Builder.g(oo6.M0(2131742534, null), new tpe(this, bool, (byte) 1));
        alertDialog$Builder.o();
    }

    public final void n0(ege egeVar, ff5 ff5Var, qe5 qe5Var) {
        if (qe5Var == null) {
            egeVar.a("STORAGE_FAILED");
            return;
        }
        egeVar.a(null);
        ArrayList i = qe5Var.i();
        Activity parentActivity = getParentActivity();
        bqd bqdVar = this.resourceProvider;
        boolean z = z31.a;
        s0(parentActivity, i, bqdVar, new pse(this, ff5Var, (byte) 19));
    }

    public final void o0(ege egeVar, qe5 qe5Var, String str) {
        if (str != null) {
            egeVar.a(str);
        } else if (qe5Var == null) {
            egeVar.a("WORDS_NULL");
        } else {
            egeVar.a(null);
            s0(getParentActivity(), qe5Var.i(), this.resourceProvider, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, q28.i4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, q28.i4);
        this.f = true;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ne5) obj).close();
        }
        arrayList.clear();
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }

    public final void p0(ege egeVar) {
        c.F(this.currentAccount).H(true, false, false, new pm7(this, egeVar, (byte) 21));
    }
}
