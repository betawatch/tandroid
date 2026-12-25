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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class pfd extends ltc implements r28 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout p0(Activity activity, z6c z6cVar, int i, String str) {
        LinearLayout m = pl4.m(activity, 0);
        m.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = d7c.A6;
        f8c.s(imageView, i2, z6cVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        m.addView(imageView, eff.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        f8c.X(textView, i2, z6cVar);
        textView.setText(cn.W2(str));
        m.addView(textView, eff.p(-1, -2, 1.0f, 16));
        return m;
    }

    public static LinearLayout q0(int i, int i2, z6c z6cVar, Context context, ArrayList arrayList) {
        LinearLayout j = hd9.j(context, 1);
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
            f8c.X(textView, d7c.t6, z6cVar);
            StringBuilder sb = new StringBuilder();
            int i4 = i3 + 1;
            sb.append(i4);
            sb.append(".");
            textView.setText(sb.toString());
            TextView l = hd9.l(linearLayout, textView, eff.t(26, -2, 8388613, 0, 0, 6, 0), context);
            l.setTextSize(1, 15.0f);
            l.setTypeface(cn.o());
            l.setIncludeFontPadding(false);
            l.setLineSpacing(0.0f, 1.0f);
            f8c.X(l, d7c.A6, z6cVar);
            l.setText((CharSequence) arrayList.get(i3));
            linearLayout.addView(l, eff.o(-2, -2));
            j.addView(linearLayout, eff.t(-2, -2, 8388611, 0, i3 != i ? 10 : 0, 0, 0));
            i3 = i4;
        }
        return j;
    }

    public static void r0(Activity activity, ArrayList arrayList, z6c z6cVar, l9d l9dVar) {
        h01 h01Var;
        h01 j = k09.j(activity, false, 1, z6cVar);
        LinearLayout m = pl4.m(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, cn.M(24.0f), 0, 0);
        yg0 yg0Var = new yg0(activity);
        yg0Var.setAspectFit(true);
        yg0Var.getImageReceiver().d = cn.u0();
        i57.e0(cn.u0()).g2(yg0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(yg0Var, eff.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(1);
        k09.y(textView, d7c.A6, z6cVar, null, 2131742301);
        linearLayout.addView(textView, eff.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        k09.y(textView2, d7c.t6, z6cVar, null, 2131742459);
        textView2.setMaxWidth(cn.M(330.0f));
        textView2.setPadding(cn.M(12.0f), cn.M(4.0f), cn.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, eff.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout q0 = q0(0, size, z6cVar, activity, arrayList);
        LinearLayout q02 = q0(size, arrayList.size(), z6cVar, activity, arrayList);
        linearLayout3.addView(q0, eff.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), eff.o(10, 0));
        linearLayout3.addView(q02, eff.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, eff.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, eff.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        m.addView(linearLayout, eff.o(-1, -2));
        d81 d81Var = new d81(z6cVar, activity, true);
        d81Var.setRoundRadius(24);
        m.addView(d81Var, eff.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        j.Q = m;
        j.E();
        if (l9dVar != null) {
            int i = d7c.k7;
            d81Var.setColor(d7c.u0(i, z6cVar));
            if (d81Var.getBackground() != null) {
                Drawable background = d81Var.getBackground();
                b8c M = f8c.M(i);
                d81Var.setBackground(background);
                f8c.j(d81Var, background, M, null, z6cVar);
            }
            d81Var.setText(uo6.M0(2131742585, null));
            h01Var = j;
            d81Var.setOnClickListener(new xh((Object) activity, (Object) z6cVar, (Object) l9dVar, (Object) h01Var, (byte) 19));
        } else {
            h01Var = j;
            d81Var.setText(uo6.M0(2131742571, null));
            d81Var.setOnClickListener(new mi(h01Var, (byte) 8));
        }
        h01Var.show();
    }

    public static void s0(Activity activity, z6c z6cVar, cxc cxcVar) {
        h01 j = k09.j(activity, false, 1, z6cVar);
        LinearLayout m = pl4.m(activity, 1);
        m.setPadding(0, 0, 0, cn.M(8.0f));
        LinearLayout m2 = pl4.m(activity, 1);
        m2.setPadding(cn.M(36.0f), 0, cn.M(36.0f), 0);
        fhc fhcVar = new fhc(activity, z6cVar);
        fhcVar.setPadding(cn.M(0.0f), cn.M(24.0f), cn.M(0.0f), cn.M(4.0f));
        fhcVar.setEmojiSize(100);
        yg0 yg0Var = fhcVar.b;
        yg0Var.getImageReceiver().d = cn.u0();
        i57.e0(cn.u0()).g2(yg0Var, "RestrictedEmoji", "📝", "100_100");
        m2.addView(fhcVar, eff.r(-1, -2, 7));
        String M0 = uo6.M0(2131742456, null);
        tj6 tj6Var = fhcVar.c;
        CharSequence m3 = s24.m(M0, tj6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = uo6.M0(2131742457, null);
        tj6 tj6Var2 = fhcVar.d;
        fhcVar.a(m3, s24.m(M02, tj6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        f8c.X(tj6Var, d7c.A6, z6cVar);
        f8c.X(tj6Var2, d7c.t6, z6cVar);
        v28.i(tj6Var);
        v28.i(tj6Var2);
        m2.addView(p0(activity, z6cVar, R.drawable.wallet_learn_hidden, uo6.M0(2131742455, null)));
        m2.addView(p0(activity, z6cVar, R.drawable.wallet_learn_warn, uo6.M0(2131742460, null)));
        m2.addView(p0(activity, z6cVar, R.drawable.wallet_learn_protected, uo6.M0(2131742454, null)));
        m.addView(m2, eff.o(-1, -2));
        d81 d81Var = new d81(z6cVar, activity, true);
        d81Var.setRoundRadius(24);
        d81Var.i(uo6.M0(2131742458, null), false, true);
        m.addView(d81Var, eff.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        j.Q = m;
        j.E();
        d81Var.setOnClickListener(new xh((Object) d81Var, (Object) cxcVar, (Object) j, (Object) z6cVar, (byte) 20));
        j.show();
    }

    @Override // ltc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.z1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i != v28.i4 || (zaVar = this.a) == null) {
            return;
        }
        zaVar.j3.O(true);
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
    @Override // ltc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g0(ArrayList arrayList, jtc jtcVar) {
        List<te5> list;
        c F = c.F(this.currentAccount);
        TL_wallet.WalletState walletState = F.e;
        boolean z = true;
        if (walletState instanceof TL_wallet.TL_walletState) {
            TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
            if (!tL_walletState.can_export_phrase) {
                lf5 lf5Var = F.c;
                if (lf5Var != null) {
                }
            }
            arrayList.add(yrc.v(uo6.M0(2131742456, null)));
            yrc e = yrc.e(1, uo6.M0(2131742458, null));
            e.r = true;
            arrayList.add(e);
            arrayList.add(yrc.E(uo6.M0(2131742453, null)));
            TL_wallet.WalletState walletState2 = F.e;
            if (!(!(walletState2 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState2).backup_enabled)) {
                if (walletState2 instanceof TL_wallet.TL_walletState) {
                    TL_wallet.TL_walletState tL_walletState2 = (TL_wallet.TL_walletState) walletState2;
                    if (tL_walletState2.can_enable_backup) {
                        lf5 lf5Var2 = F.c;
                        if (lf5Var2 != null) {
                        }
                    }
                }
                yrc e2 = yrc.e(4, uo6.M0(2131742583, null));
                e2.s = true;
                arrayList.add(e2);
                list = F.L;
                if (list.isEmpty()) {
                    for (te5 te5Var : list) {
                        if (te5Var.e) {
                            boolean z2 = e41.a;
                        } else {
                            if (z) {
                                arrayList.add(yrc.E(null));
                                arrayList.add(yrc.v(uo6.M0(2131742472, null)));
                                z = false;
                            }
                            String str = te5Var.a;
                            long j = te5Var.c;
                            int i = te5Var.b;
                            boolean z3 = te5Var.e;
                            int i2 = nfd.b;
                            yrc M = yrc.M(nfd.class);
                            M.m = str;
                            M.C = j;
                            M.A = i;
                            M.r = z3;
                            arrayList.add(M);
                        }
                    }
                    if (z) {
                        return;
                    }
                    arrayList.add(yrc.E(uo6.M0(2131742471, null)));
                    return;
                }
                return;
            }
            arrayList.add(yrc.v(uo6.M0(2131742569, null)));
            TL_wallet.WalletState walletState3 = F.e;
            if (!(walletState3 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState3).backup_enabled) {
                yrc e3 = yrc.e(3, uo6.M0(2131742578, null));
                e3.s = true;
                arrayList.add(e3);
                arrayList.add(yrc.E(uo6.M0(2131742631, null)));
            } else {
                yrc e4 = yrc.e(2, uo6.M0(2131742570, null));
                e4.r = true;
                arrayList.add(e4);
                arrayList.add(yrc.E(uo6.M0(2131742634, null)));
            }
            yrc e22 = yrc.e(4, uo6.M0(2131742583, null));
            e22.s = true;
            arrayList.add(e22);
            list = F.L;
            if (list.isEmpty()) {
            }
        }
    }

    @Override // ltc
    public final CharSequence h0() {
        return uo6.M0(2131742522, null);
    }

    @Override // ltc
    public final void i0(yrc yrcVar, View view) {
        int i = yrcVar.d;
        byte b = 1;
        if (i == 1) {
            c F = c.F(this.currentAccount);
            if (!F.f()) {
                s0(getParentActivity(), getResourceProvider(), new ifd(this, (byte) 0));
                return;
            }
            hfd hfdVar = new hfd();
            hfdVar.s = F.G();
            presentFragment(hfdVar);
            return;
        }
        if (i == 3) {
            c F2 = c.F(this.currentAccount);
            ef efVar = new ef(3, null, getParentActivity());
            efVar.r(500L);
            lfd lfdVar = new lfd(this, efVar, F2);
            c.V("emulate disable backup: when ready");
            jn4 jn4Var = new jn4(F2, lfdVar, (byte) 28);
            if (!F2.R() || F2.f == null) {
                F2.y.add(new WeakReference(jn4Var));
                return;
            } else {
                jn4Var.run();
                return;
            }
        }
        byte b2 = 2;
        if (i == 2) {
            c F3 = c.F(this.currentAccount);
            ifd ifdVar = new ifd(this, b);
            c.V("enable backup: when ready...");
            F3.H0(new jn4(F3, ifdVar, (byte) 26));
            return;
        }
        if (i != 4) {
            if (yrcVar.J(nfd.class)) {
                String charSequence = yrcVar.m.toString();
                s0(getParentActivity(), getResourceProvider(), new fx0((Object) this, (Object) c.F(this.currentAccount), (Object) charSequence, (Object) new lf5(this.currentAccount, getParentActivity(), charSequence), (byte) 26));
                return;
            }
            return;
        }
        Activity parentActivity = getParentActivity();
        String M0 = uo6.M0(2131742581, null);
        String M02 = uo6.M0(2131742582, null);
        boolean z = e41.a;
        ef f0 = el.f0(parentActivity, M0, M02, null, uo6.M0(2131742584, null), new ifd(this, b2), getResourceProvider(), false);
        TextView textView = (TextView) f0.d(-1);
        if (textView != null) {
            f8c.X(textView, d7c.k7, f0.m1);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // ltc
    public final boolean j0(yrc yrcVar, View view) {
        return false;
    }

    public final void k0() {
        ycd.Y0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void l0(Boolean bool) {
        c F = c.F(this.currentAccount);
        if (bool.booleanValue()) {
            boolean z = e41.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.V = uo6.M0(2131742452, null);
        alertDialog$Builder.j(uo6.M0(2131742594, null), new jk8((Object) this, (Object) bool, (Object) F, (byte) 22));
        alertDialog$Builder.g(uo6.M0(2131742534, null), new jfd(this, bool, (byte) 0));
        alertDialog$Builder.o();
    }

    public final void m0(cxc cxcVar, lf5 lf5Var, ue5 ue5Var) {
        if (ue5Var == null) {
            cxcVar.a("STORAGE_FAILED");
            return;
        }
        cxcVar.a(null);
        ArrayList i = ue5Var.i();
        Activity parentActivity = getParentActivity();
        z6c z6cVar = this.resourceProvider;
        boolean z = e41.a;
        r0(parentActivity, i, z6cVar, new l9d(this, lf5Var, (byte) 20));
    }

    public final void n0(cxc cxcVar, ue5 ue5Var, String str) {
        if (str != null) {
            cxcVar.a(str);
        } else if (ue5Var == null) {
            cxcVar.a("WORDS_NULL");
        } else {
            cxcVar.a(null);
            r0(getParentActivity(), ue5Var.i(), this.resourceProvider, null);
        }
    }

    public final void o0(cxc cxcVar) {
        c.F(this.currentAccount).H(true, false, false, new ym7(this, cxcVar, (byte) 21));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v28.i4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v28.i4);
        this.f = true;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((re5) obj).close();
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
