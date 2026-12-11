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
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class t1d extends thc implements nu7 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout j0(Activity activity, ewb ewbVar, int i, String str) {
        LinearLayout l = ku2.l(activity, 0);
        l.setPadding(0, am.M(8.0f), 0, am.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = jwb.G6;
        hxb.s(imageView, i2, ewbVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        l.addView(imageView, b1f.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        hxb.X(textView, i2, ewbVar);
        textView.setText(am.V2(str));
        l.addView(textView, b1f.p(-1, -2, 1.0f, 16));
        return l;
    }

    public static LinearLayout k0(int i, int i2, ewb ewbVar, Context context, ArrayList arrayList) {
        LinearLayout j = gp9.j(context, 1);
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
            hxb.X(textView, jwb.z6, ewbVar);
            StringBuilder sb = new StringBuilder();
            int i4 = i3 + 1;
            sb.append(i4);
            sb.append(".");
            textView.setText(sb.toString());
            TextView m = zr8.m(linearLayout, textView, b1f.t(26, -2, 8388613, 0, 0, 6, 0), context);
            m.setTextSize(1, 15.0f);
            m.setTypeface(am.o());
            m.setIncludeFontPadding(false);
            m.setLineSpacing(0.0f, 1.0f);
            hxb.X(m, jwb.G6, ewbVar);
            m.setText((CharSequence) arrayList.get(i3));
            linearLayout.addView(m, b1f.o(-2, -2));
            j.addView(linearLayout, b1f.t(-2, -2, 8388611, 0, i3 != i ? 10 : 0, 0, 0));
            i3 = i4;
        }
        return j;
    }

    public static void l0(Activity activity, ArrayList arrayList, ewb ewbVar, xvc xvcVar) {
        vy0 vy0Var;
        vy0 i = zr8.i(activity, false, 1, ewbVar);
        LinearLayout l = ku2.l(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, am.M(24.0f), 0, 0);
        lf0 lf0Var = new lf0(activity);
        lf0Var.setAspectFit(true);
        lf0Var.getImageReceiver().d = am.u0();
        rx6.d0(am.u0()).f2(lf0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(lf0Var, b1f.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(am.o());
        textView.setGravity(1);
        zr8.x(textView, jwb.G6, ewbVar, null, 2131742432);
        linearLayout.addView(textView, b1f.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        zr8.x(textView2, jwb.z6, ewbVar, null, 2131742587);
        textView2.setMaxWidth(am.M(330.0f));
        textView2.setPadding(am.M(12.0f), am.M(4.0f), am.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, b1f.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout k0 = k0(0, size, ewbVar, activity, arrayList);
        LinearLayout k02 = k0(size, arrayList.size(), ewbVar, activity, arrayList);
        linearLayout3.addView(k0, b1f.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), b1f.o(10, 0));
        linearLayout3.addView(k02, b1f.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, b1f.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, b1f.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        l.addView(linearLayout, b1f.o(-1, -2));
        l61 l61Var = new l61(ewbVar, activity, true);
        l61Var.setRoundRadius(24);
        l.addView(l61Var, b1f.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        i.N = l;
        i.F();
        if (xvcVar != null) {
            int i2 = jwb.q7;
            l61Var.setColor(jwb.w0(i2, ewbVar));
            if (l61Var.getBackground() != null) {
                Drawable background = l61Var.getBackground();
                dxb M = hxb.M(i2);
                l61Var.setBackground(background);
                hxb.j(l61Var, background, M, null, ewbVar);
            }
            l61Var.setText(jh6.M0(2131742712, null));
            vy0Var = i;
            l61Var.setOnClickListener(new vg((Object) activity, (Object) ewbVar, (Object) xvcVar, (Object) vy0Var, (byte) 19));
        } else {
            vy0Var = i;
            l61Var.setText(jh6.M0(2131742698, null));
            l61Var.setOnClickListener(new kh(vy0Var, (byte) 8));
        }
        vy0Var.show();
    }

    public static void m0(Activity activity, ewb ewbVar, xkc xkcVar) {
        vy0 i = zr8.i(activity, false, 1, ewbVar);
        LinearLayout l = ku2.l(activity, 1);
        l.setPadding(0, 0, 0, am.M(8.0f));
        LinearLayout l2 = ku2.l(activity, 1);
        l2.setPadding(am.M(36.0f), 0, am.M(36.0f), 0);
        y5c y5cVar = new y5c(activity, ewbVar);
        y5cVar.setPadding(am.M(0.0f), am.M(24.0f), am.M(0.0f), am.M(4.0f));
        y5cVar.setEmojiSize(100);
        lf0 lf0Var = y5cVar.b;
        lf0Var.getImageReceiver().d = am.u0();
        rx6.d0(am.u0()).f2(lf0Var, "RestrictedEmoji", "📝", "100_100");
        l2.addView(y5cVar, b1f.r(-1, -2, 7));
        String M0 = jh6.M0(2131742584, null);
        hc6 hc6Var = y5cVar.c;
        CharSequence m = ay3.m(M0, hc6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = jh6.M0(2131742585, null);
        hc6 hc6Var2 = y5cVar.d;
        y5cVar.a(m, ay3.m(M02, hc6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        hxb.X(hc6Var, jwb.G6, ewbVar);
        hxb.X(hc6Var2, jwb.z6, ewbVar);
        ru7.i(hc6Var);
        ru7.i(hc6Var2);
        l2.addView(j0(activity, ewbVar, R.drawable.wallet_learn_hidden, jh6.M0(2131742583, null)));
        l2.addView(j0(activity, ewbVar, R.drawable.wallet_learn_warn, jh6.M0(2131742588, null)));
        l2.addView(j0(activity, ewbVar, R.drawable.wallet_learn_protected, jh6.M0(2131742582, null)));
        l.addView(l2, b1f.o(-1, -2));
        l61 l61Var = new l61(ewbVar, activity, true);
        l61Var.setRoundRadius(24);
        l61Var.i(jh6.M0(2131742586, null), false, true);
        l.addView(l61Var, b1f.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        i.N = l;
        i.F();
        l61Var.setOnClickListener(new vg((Object) l61Var, (Object) xkcVar, (Object) i, (Object) ewbVar, (byte) 20));
        i.show();
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0076, code lost:
    
        if (r0.f(r10.public_key) != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0024, code lost:
    
        if (r8.f() != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (r0.f(r10.public_key) == false) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    @Override // thc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a0(ArrayList arrayList, rhc rhcVar) {
        List<f85> list;
        c D = c.D(this.currentAccount);
        TL_wallet.WalletState walletState = D.e;
        boolean z = true;
        if (walletState instanceof TL_wallet.TL_walletState) {
            TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
            if (!tL_walletState.can_export_phrase) {
                w85 w85Var = D.c;
                if (w85Var != null) {
                }
            }
            arrayList.add(ggc.v(jh6.M0(2131742584, null)));
            ggc e = ggc.e(1, jh6.M0(2131742586, null));
            e.r = true;
            arrayList.add(e);
            arrayList.add(ggc.D(jh6.M0(2131742581, null)));
            TL_wallet.WalletState walletState2 = D.e;
            if (!(!(walletState2 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState2).backup_enabled)) {
                if (walletState2 instanceof TL_wallet.TL_walletState) {
                    TL_wallet.TL_walletState tL_walletState2 = (TL_wallet.TL_walletState) walletState2;
                    if (tL_walletState2.can_enable_backup) {
                        w85 w85Var2 = D.c;
                        if (w85Var2 != null) {
                        }
                    }
                }
                ggc e2 = ggc.e(4, jh6.M0(2131742710, null));
                e2.s = true;
                arrayList.add(e2);
                list = D.K;
                if (list.isEmpty()) {
                    for (f85 f85Var : list) {
                        if (f85Var.e) {
                            boolean z2 = o21.a;
                        } else {
                            if (z) {
                                arrayList.add(ggc.D(null));
                                arrayList.add(ggc.v(jh6.M0(2131742599, null)));
                                z = false;
                            }
                            String str = f85Var.a;
                            long j = f85Var.c;
                            int i = f85Var.b;
                            boolean z3 = f85Var.e;
                            int i2 = r1d.b;
                            ggc L = ggc.L(r1d.class);
                            L.m = str;
                            L.C = j;
                            L.A = i;
                            L.r = z3;
                            arrayList.add(L);
                        }
                    }
                    if (z) {
                        return;
                    }
                    arrayList.add(ggc.D(jh6.M0(2131742598, null)));
                    return;
                }
                return;
            }
            arrayList.add(ggc.v(jh6.M0(2131742696, null)));
            TL_wallet.WalletState walletState3 = D.e;
            if (!(walletState3 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState3).backup_enabled) {
                ggc e3 = ggc.e(3, jh6.M0(2131742705, null));
                e3.s = true;
                arrayList.add(e3);
                arrayList.add(ggc.D(jh6.M0(2131742757, null)));
            } else {
                ggc e4 = ggc.e(2, jh6.M0(2131742697, null));
                e4.r = true;
                arrayList.add(e4);
                arrayList.add(ggc.D(jh6.M0(2131742760, null)));
            }
            ggc e22 = ggc.e(4, jh6.M0(2131742710, null));
            e22.s = true;
            arrayList.add(e22);
            list = D.K;
            if (list.isEmpty()) {
            }
        }
    }

    @Override // thc
    public final CharSequence b0() {
        return jh6.M0(2131742649, null);
    }

    @Override // thc
    public final void c0(ggc ggcVar, View view) {
        int i = ggcVar.d;
        byte b = 1;
        if (i == 1) {
            c D = c.D(this.currentAccount);
            if (!D.f()) {
                m0(getParentActivity(), getResourceProvider(), new o1d(this, (byte) 0));
                return;
            }
            n1d n1dVar = new n1d();
            n1dVar.s = D.E();
            presentFragment(n1dVar);
            return;
        }
        if (i == 3) {
            c D2 = c.D(this.currentAccount);
            ce ceVar = new ce(3, null, getParentActivity());
            ceVar.r(500L);
            p pVar = new p((Object) this, (Object) ceVar, (Object) D2, (byte) 29);
            c.S("emulate disable backup: when ready");
            ci4 ci4Var = new ci4(D2, pVar, (byte) 20);
            if (!D2.P() || D2.f == null) {
                D2.x.add(new WeakReference(ci4Var));
                return;
            } else {
                ci4Var.run();
                return;
            }
        }
        byte b2 = 2;
        if (i == 2) {
            c D3 = c.D(this.currentAccount);
            o1d o1dVar = new o1d(this, b);
            c.S("enable backup: when ready...");
            D3.D0(new ci4(D3, o1dVar, (byte) 18));
            return;
        }
        if (i != 4) {
            if (ggcVar.I(r1d.class)) {
                String charSequence = ggcVar.m.toString();
                m0(getParentActivity(), getResourceProvider(), new tv0((Object) this, (Object) c.D(this.currentAccount), (Object) charSequence, (Object) new w85(this.currentAccount, getParentActivity(), charSequence), (byte) 24));
                return;
            }
            return;
        }
        Activity parentActivity = getParentActivity();
        String M0 = jh6.M0(2131742708, null);
        String M02 = jh6.M0(2131742709, null);
        boolean z = o21.a;
        ce f0 = ck.f0(parentActivity, M0, M02, null, jh6.M0(2131742711, null), new o1d(this, b2), getResourceProvider(), false);
        TextView textView = (TextView) f0.d(-1);
        if (textView != null) {
            hxb.X(textView, jwb.q7, f0.j1);
        }
    }

    @Override // thc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.y1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    @Override // thc
    public final boolean d0(ggc ggcVar, View view) {
        return false;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ya yaVar;
        if (i != ru7.e4 || (yaVar = this.a) == null) {
            return;
        }
        yaVar.h3.O(true);
    }

    public final void e0() {
        hzc.P0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void f0(Boolean bool) {
        c D = c.D(this.currentAccount);
        if (bool.booleanValue()) {
            boolean z = o21.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.S = jh6.M0(2131742580, null);
        alertDialog$Builder.j(jh6.M0(2131742721, null), new zb8((Object) this, (Object) bool, (Object) D, (byte) 22));
        alertDialog$Builder.g(jh6.M0(2131742661, null), new n4a(this, bool, (byte) 25));
        alertDialog$Builder.o();
    }

    public final void g0(xkc xkcVar, w85 w85Var, g85 g85Var) {
        if (g85Var == null) {
            xkcVar.a("STORAGE_FAILED");
            return;
        }
        xkcVar.a(null);
        ArrayList f = g85Var.f();
        Activity parentActivity = getParentActivity();
        ewb ewbVar = this.resourceProvider;
        boolean z = o21.a;
        l0(parentActivity, f, ewbVar, new xvc(this, w85Var, (byte) 19));
    }

    public final void h0(xkc xkcVar, g85 g85Var, String str) {
        if (str != null) {
            xkcVar.a(str);
        } else if (g85Var == null) {
            xkcVar.a("WORDS_NULL");
        } else {
            xkcVar.a(null);
            l0(getParentActivity(), g85Var.f(), this.resourceProvider, null);
        }
    }

    public final void i0(xkc xkcVar) {
        c.D(this.currentAccount).F(true, false, false, new yf7(this, xkcVar, (byte) 19));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ru7.e4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ru7.e4);
        this.f = true;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((d85) obj).close();
        }
        arrayList.clear();
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }
}
