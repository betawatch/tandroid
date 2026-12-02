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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class nzc extends nfc implements as7 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout i0(Activity activity, stb stbVar, int i, String str) {
        LinearLayout m = wt2.m(activity, 0);
        m.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = xtb.G6;
        vub.s(imageView, i2, stbVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        m.addView(imageView, tye.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        vub.X(textView, i2, stbVar);
        textView.setText(ol.T2(str));
        m.addView(textView, tye.p(-1, -2, 1.0f, 16));
        return m;
    }

    public static LinearLayout j0(int i, int i2, stb stbVar, Context context, ArrayList arrayList) {
        LinearLayout j = dn9.j(context, 1);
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
            vub.X(textView, xtb.z6, stbVar);
            StringBuilder sb = new StringBuilder();
            int i4 = i3 + 1;
            sb.append(i4);
            sb.append(".");
            textView.setText(sb.toString());
            TextView m = op8.m(linearLayout, textView, tye.t(26, -2, 8388613, 0, 0, 6, 0), context);
            m.setTextSize(1, 15.0f);
            m.setTypeface(ol.o());
            m.setIncludeFontPadding(false);
            m.setLineSpacing(0.0f, 1.0f);
            vub.X(m, xtb.G6, stbVar);
            m.setText((CharSequence) arrayList.get(i3));
            linearLayout.addView(m, tye.o(-2, -2));
            j.addView(linearLayout, tye.t(-2, -2, 8388611, 0, i3 != i ? 10 : 0, 0, 0));
            i3 = i4;
        }
        return j;
    }

    public static void k0(Activity activity, ArrayList arrayList, stb stbVar, jmc jmcVar) {
        ky0 ky0Var;
        ky0 i = op8.i(activity, false, 1, stbVar);
        LinearLayout m = wt2.m(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, ol.M(24.0f), 0, 0);
        af0 af0Var = new af0(activity);
        af0Var.setAspectFit(true);
        af0Var.getImageReceiver().d = ol.u0();
        hw6.d0(ol.u0()).f2(af0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(af0Var, tye.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(ol.o());
        textView.setGravity(1);
        op8.x(textView, xtb.G6, stbVar, null, 2131742499);
        linearLayout.addView(textView, tye.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        op8.x(textView2, xtb.z6, stbVar, null, 2131742654);
        textView2.setMaxWidth(ol.M(330.0f));
        textView2.setPadding(ol.M(12.0f), ol.M(4.0f), ol.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, tye.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout j0 = j0(0, size, stbVar, activity, arrayList);
        LinearLayout j02 = j0(size, arrayList.size(), stbVar, activity, arrayList);
        linearLayout3.addView(j0, tye.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), tye.o(10, 0));
        linearLayout3.addView(j02, tye.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, tye.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, tye.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        m.addView(linearLayout, tye.o(-1, -2));
        a61 a61Var = new a61(stbVar, activity, true);
        a61Var.setRoundRadius(24);
        m.addView(a61Var, tye.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        i.N = m;
        i.F();
        if (jmcVar != null) {
            int i2 = xtb.q7;
            a61Var.setColor(xtb.v0(i2, stbVar));
            if (a61Var.getBackground() != null) {
                Drawable background = a61Var.getBackground();
                rub M = vub.M(i2);
                a61Var.setBackground(background);
                vub.j(a61Var, background, M, null, stbVar);
            }
            a61Var.setText(pf6.M0(2131742779, null));
            ky0Var = i;
            a61Var.setOnClickListener(new jg((Object) activity, (Object) stbVar, (Object) jmcVar, (Object) ky0Var, (byte) 18));
        } else {
            ky0Var = i;
            a61Var.setText(pf6.M0(2131742765, null));
            a61Var.setOnClickListener(new yg(ky0Var, (byte) 8));
        }
        ky0Var.show();
    }

    public static void l0(Activity activity, stb stbVar, qic qicVar) {
        ky0 i = op8.i(activity, false, 1, stbVar);
        LinearLayout m = wt2.m(activity, 1);
        m.setPadding(0, 0, 0, ol.M(8.0f));
        LinearLayout m2 = wt2.m(activity, 1);
        m2.setPadding(ol.M(36.0f), 0, ol.M(36.0f), 0);
        p3c p3cVar = new p3c(activity, stbVar);
        p3cVar.setPadding(ol.M(0.0f), ol.M(24.0f), ol.M(0.0f), ol.M(4.0f));
        p3cVar.setEmojiSize(100);
        af0 af0Var = p3cVar.b;
        af0Var.getImageReceiver().d = ol.u0();
        hw6.d0(ol.u0()).f2(af0Var, "RestrictedEmoji", "📝", "100_100");
        m2.addView(p3cVar, tye.r(-1, -2, 7));
        String M0 = pf6.M0(2131742651, null);
        na6 na6Var = p3cVar.c;
        CharSequence m3 = sx3.m(M0, na6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = pf6.M0(2131742652, null);
        na6 na6Var2 = p3cVar.d;
        p3cVar.a(m3, sx3.m(M02, na6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        vub.X(na6Var, xtb.G6, stbVar);
        vub.X(na6Var2, xtb.z6, stbVar);
        es7.i(na6Var);
        es7.i(na6Var2);
        m2.addView(i0(activity, stbVar, R.drawable.wallet_learn_hidden, pf6.M0(2131742650, null)));
        m2.addView(i0(activity, stbVar, R.drawable.wallet_learn_warn, pf6.M0(2131742655, null)));
        m2.addView(i0(activity, stbVar, R.drawable.wallet_learn_protected, pf6.M0(2131742649, null)));
        m.addView(m2, tye.o(-1, -2));
        a61 a61Var = new a61(stbVar, activity, true);
        a61Var.setRoundRadius(24);
        a61Var.i(pf6.M0(2131742653, null), false, true);
        m.addView(a61Var, tye.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        i.N = m;
        i.F();
        a61Var.setOnClickListener(new jg((Object) a61Var, (Object) qicVar, (Object) i, (Object) stbVar, (byte) 19));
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
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    @Override // nfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(ArrayList arrayList, lfc lfcVar) {
        List<l65> list;
        c D = c.D(this.currentAccount);
        TL_wallet.WalletState walletState = D.e;
        boolean z = true;
        if (walletState instanceof TL_wallet.TL_walletState) {
            TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
            if (!tL_walletState.can_export_phrase) {
                d75 d75Var = D.c;
                if (d75Var != null) {
                }
            }
            arrayList.add(cec.v(pf6.M0(2131742651, null)));
            cec e = cec.e(1, pf6.M0(2131742653, null));
            e.r = true;
            arrayList.add(e);
            arrayList.add(cec.D(pf6.M0(2131742648, null)));
            TL_wallet.WalletState walletState2 = D.e;
            if (!(!(walletState2 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState2).backup_enabled)) {
                if (walletState2 instanceof TL_wallet.TL_walletState) {
                    TL_wallet.TL_walletState tL_walletState2 = (TL_wallet.TL_walletState) walletState2;
                    if (tL_walletState2.can_enable_backup) {
                        d75 d75Var2 = D.c;
                        if (d75Var2 != null) {
                        }
                    }
                }
                cec e2 = cec.e(4, pf6.M0(2131742777, null));
                e2.s = true;
                arrayList.add(e2);
                list = D.K;
                if (list.isEmpty()) {
                    for (l65 l65Var : list) {
                        if (l65Var.e) {
                            boolean z2 = d21.a;
                        } else {
                            if (z) {
                                arrayList.add(cec.D(null));
                                arrayList.add(cec.v(pf6.M0(2131742666, null)));
                                z = false;
                            }
                            String str = l65Var.a;
                            long j = l65Var.c;
                            int i = l65Var.b;
                            boolean z3 = l65Var.e;
                            int i2 = lzc.b;
                            cec L = cec.L(lzc.class);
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
                    arrayList.add(cec.D(pf6.M0(2131742665, null)));
                    return;
                }
                return;
            }
            cq1.o(2131742763, null, arrayList);
            TL_wallet.WalletState walletState3 = D.e;
            if (!(walletState3 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState3).backup_enabled) {
                cec e3 = cec.e(3, pf6.M0(2131742772, null));
                e3.s = true;
                arrayList.add(e3);
                arrayList.add(cec.D(pf6.M0(2131742824, null)));
            } else {
                cec e4 = cec.e(2, pf6.M0(2131742764, null));
                e4.r = true;
                arrayList.add(e4);
                arrayList.add(cec.D(pf6.M0(2131742827, null)));
            }
            cec e22 = cec.e(4, pf6.M0(2131742777, null));
            e22.s = true;
            arrayList.add(e22);
            list = D.K;
            if (list.isEmpty()) {
            }
        }
    }

    @Override // nfc
    public final CharSequence a0() {
        return pf6.M0(2131742716, null);
    }

    @Override // nfc
    public final void b0(cec cecVar, View view) {
        int i = cecVar.d;
        byte b = 1;
        if (i == 1) {
            c D = c.D(this.currentAccount);
            if (!D.f()) {
                l0(getParentActivity(), getResourceProvider(), new izc(this, (byte) 0));
                return;
            }
            hzc hzcVar = new hzc();
            hzcVar.s = D.E();
            presentFragment(hzcVar);
            return;
        }
        if (i == 3) {
            c D2 = c.D(this.currentAccount);
            pd pdVar = new pd(3, null, getParentActivity());
            pdVar.q(500L);
            p pVar = new p((Object) this, (Object) pdVar, (Object) D2, (byte) 29);
            c.S("emulate disable backup: when ready");
            ji4 ji4Var = new ji4(D2, pVar, (byte) 15);
            if (!D2.P() || D2.f == null) {
                D2.x.add(new WeakReference(ji4Var));
                return;
            } else {
                ji4Var.run();
                return;
            }
        }
        byte b2 = 2;
        if (i == 2) {
            c D3 = c.D(this.currentAccount);
            izc izcVar = new izc(this, b);
            c.S("enable backup: when ready...");
            D3.D0(new ji4(D3, izcVar, (byte) 13));
            return;
        }
        if (i != 4) {
            if (cecVar.I(lzc.class)) {
                String charSequence = cecVar.m.toString();
                l0(getParentActivity(), getResourceProvider(), new iv0((Object) this, (Object) c.D(this.currentAccount), (Object) charSequence, (Object) new d75(this.currentAccount, getParentActivity(), charSequence), (byte) 23));
                return;
            }
            return;
        }
        Activity parentActivity = getParentActivity();
        String M0 = pf6.M0(2131742775, null);
        String M02 = pf6.M0(2131742776, null);
        boolean z = d21.a;
        pd f0 = qj.f0(parentActivity, M0, M02, null, pf6.M0(2131742778, null), new izc(this, b2), getResourceProvider(), false);
        TextView textView = (TextView) f0.c(-1);
        if (textView != null) {
            vub.X(textView, xtb.q7, f0.j1);
        }
    }

    @Override // nfc
    public final boolean c0(cec cecVar, View view) {
        return false;
    }

    @Override // nfc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.y1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    public final void d0() {
        ywc.O0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wa waVar;
        if (i != es7.c4 || (waVar = this.a) == null) {
            return;
        }
        waVar.g3.O(true);
    }

    public final void e0(Boolean bool) {
        c D = c.D(this.currentAccount);
        if (bool.booleanValue()) {
            boolean z = d21.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.S = pf6.M0(2131742647, null);
        alertDialog$Builder.j(pf6.M0(2131742788, null), new o98((Object) this, (Object) bool, (Object) D, (byte) 22));
        alertDialog$Builder.g(pf6.M0(2131742728, null), new k2a(this, bool, (byte) 24));
        alertDialog$Builder.o();
    }

    public final void f0(qic qicVar, d75 d75Var, m65 m65Var) {
        if (m65Var == null) {
            qicVar.a("STORAGE_FAILED");
            return;
        }
        qicVar.a(null);
        ArrayList f = m65Var.f();
        Activity parentActivity = getParentActivity();
        stb stbVar = this.resourceProvider;
        boolean z = d21.a;
        k0(parentActivity, f, stbVar, new jmc(this, d75Var, (byte) 28));
    }

    public final void g0(qic qicVar, m65 m65Var, String str) {
        if (str != null) {
            qicVar.a(str);
        } else if (m65Var == null) {
            qicVar.a("WORDS_NULL");
        } else {
            qicVar.a(null);
            k0(getParentActivity(), m65Var.f(), this.resourceProvider, null);
        }
    }

    public final void h0(qic qicVar) {
        c.D(this.currentAccount).F(true, false, false, new me7(this, qicVar, (byte) 19));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, es7.c4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, es7.c4);
        this.f = true;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((j65) obj).close();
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
