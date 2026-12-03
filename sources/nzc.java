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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class nzc extends nfc implements as7 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout i0(Activity activity, stb stbVar, int i, String str) {
        LinearLayout l = zt2.l(activity, 0);
        l.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = wtb.G6;
        uub.s(imageView, i2, stbVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        l.addView(imageView, sye.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        uub.X(textView, i2, stbVar);
        textView.setText(pl.U2(str));
        l.addView(textView, sye.p(-1, -2, 1.0f, 16));
        return l;
    }

    public static LinearLayout j0(int i, int i2, stb stbVar, Context context, ArrayList arrayList) {
        LinearLayout i3 = ep9.i(context, 1);
        int i4 = i;
        while (i4 < i2) {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            TextView textView = new TextView(context);
            textView.setTextSize(1, 15.0f);
            textView.setGravity(8388613);
            textView.setIncludeFontPadding(false);
            textView.setLineSpacing(0.0f, 1.0f);
            uub.X(textView, wtb.z6, stbVar);
            StringBuilder sb = new StringBuilder();
            int i5 = i4 + 1;
            sb.append(i5);
            sb.append(".");
            textView.setText(sb.toString());
            TextView m = op8.m(linearLayout, textView, sye.t(26, -2, 8388613, 0, 0, 6, 0), context);
            m.setTextSize(1, 15.0f);
            m.setTypeface(pl.o());
            m.setIncludeFontPadding(false);
            m.setLineSpacing(0.0f, 1.0f);
            uub.X(m, wtb.G6, stbVar);
            m.setText((CharSequence) arrayList.get(i4));
            linearLayout.addView(m, sye.o(-2, -2));
            i3.addView(linearLayout, sye.t(-2, -2, 8388611, 0, i4 != i ? 10 : 0, 0, 0));
            i4 = i5;
        }
        return i3;
    }

    public static void k0(Activity activity, ArrayList arrayList, stb stbVar, jmc jmcVar) {
        ly0 ly0Var;
        ly0 i = op8.i(activity, false, 1, stbVar);
        LinearLayout l = zt2.l(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, pl.M(24.0f), 0, 0);
        bf0 bf0Var = new bf0(activity);
        bf0Var.setAspectFit(true);
        bf0Var.getImageReceiver().d = pl.u0();
        iw6.d0(pl.u0()).f2(bf0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(bf0Var, sye.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(pl.o());
        textView.setGravity(1);
        op8.x(textView, wtb.G6, stbVar, null, 2131742497);
        linearLayout.addView(textView, sye.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        op8.x(textView2, wtb.z6, stbVar, null, 2131742652);
        textView2.setMaxWidth(pl.M(330.0f));
        textView2.setPadding(pl.M(12.0f), pl.M(4.0f), pl.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, sye.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout j0 = j0(0, size, stbVar, activity, arrayList);
        LinearLayout j02 = j0(size, arrayList.size(), stbVar, activity, arrayList);
        linearLayout3.addView(j0, sye.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), sye.o(10, 0));
        linearLayout3.addView(j02, sye.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, sye.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, sye.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        l.addView(linearLayout, sye.o(-1, -2));
        b61 b61Var = new b61(stbVar, activity, true);
        b61Var.setRoundRadius(24);
        l.addView(b61Var, sye.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        i.N = l;
        i.F();
        if (jmcVar != null) {
            int i2 = wtb.q7;
            b61Var.setColor(wtb.v0(i2, stbVar));
            if (b61Var.getBackground() != null) {
                Drawable background = b61Var.getBackground();
                qub M = uub.M(i2);
                b61Var.setBackground(background);
                uub.j(b61Var, background, M, null, stbVar);
            }
            b61Var.setText(qf6.M0(2131742777, null));
            ly0Var = i;
            b61Var.setOnClickListener(new kg((Object) activity, (Object) stbVar, (Object) jmcVar, (Object) ly0Var, (byte) 18));
        } else {
            ly0Var = i;
            b61Var.setText(qf6.M0(2131742763, null));
            b61Var.setOnClickListener(new zg(ly0Var, (byte) 8));
        }
        ly0Var.show();
    }

    public static void l0(Activity activity, stb stbVar, qic qicVar) {
        ly0 i = op8.i(activity, false, 1, stbVar);
        LinearLayout l = zt2.l(activity, 1);
        l.setPadding(0, 0, 0, pl.M(8.0f));
        LinearLayout l2 = zt2.l(activity, 1);
        l2.setPadding(pl.M(36.0f), 0, pl.M(36.0f), 0);
        p3c p3cVar = new p3c(activity, stbVar);
        p3cVar.setPadding(pl.M(0.0f), pl.M(24.0f), pl.M(0.0f), pl.M(4.0f));
        p3cVar.setEmojiSize(100);
        bf0 bf0Var = p3cVar.b;
        bf0Var.getImageReceiver().d = pl.u0();
        iw6.d0(pl.u0()).f2(bf0Var, "RestrictedEmoji", "📝", "100_100");
        l2.addView(p3cVar, sye.r(-1, -2, 7));
        String M0 = qf6.M0(2131742649, null);
        oa6 oa6Var = p3cVar.c;
        CharSequence m = tx3.m(M0, oa6Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = qf6.M0(2131742650, null);
        oa6 oa6Var2 = p3cVar.d;
        p3cVar.a(m, tx3.m(M02, oa6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        uub.X(oa6Var, wtb.G6, stbVar);
        uub.X(oa6Var2, wtb.z6, stbVar);
        es7.i(oa6Var);
        es7.i(oa6Var2);
        l2.addView(i0(activity, stbVar, R.drawable.wallet_learn_hidden, qf6.M0(2131742648, null)));
        l2.addView(i0(activity, stbVar, R.drawable.wallet_learn_warn, qf6.M0(2131742653, null)));
        l2.addView(i0(activity, stbVar, R.drawable.wallet_learn_protected, qf6.M0(2131742647, null)));
        l.addView(l2, sye.o(-1, -2));
        b61 b61Var = new b61(stbVar, activity, true);
        b61Var.setRoundRadius(24);
        b61Var.i(qf6.M0(2131742651, null), false, true);
        l.addView(b61Var, sye.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        i.N = l;
        i.F();
        b61Var.setOnClickListener(new kg((Object) b61Var, (Object) qicVar, (Object) i, (Object) stbVar, (byte) 19));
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
    @Override // nfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(ArrayList arrayList, lfc lfcVar) {
        List<m65> list;
        c D = c.D(this.currentAccount);
        TL_wallet.WalletState walletState = D.e;
        boolean z = true;
        if (walletState instanceof TL_wallet.TL_walletState) {
            TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
            if (!tL_walletState.can_export_phrase) {
                e75 e75Var = D.c;
                if (e75Var != null) {
                }
            }
            arrayList.add(cec.v(qf6.M0(2131742649, null)));
            cec e = cec.e(1, qf6.M0(2131742651, null));
            e.r = true;
            arrayList.add(e);
            arrayList.add(cec.D(qf6.M0(2131742646, null)));
            TL_wallet.WalletState walletState2 = D.e;
            if (!(!(walletState2 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState2).backup_enabled)) {
                if (walletState2 instanceof TL_wallet.TL_walletState) {
                    TL_wallet.TL_walletState tL_walletState2 = (TL_wallet.TL_walletState) walletState2;
                    if (tL_walletState2.can_enable_backup) {
                        e75 e75Var2 = D.c;
                        if (e75Var2 != null) {
                        }
                    }
                }
                cec e2 = cec.e(4, qf6.M0(2131742775, null));
                e2.s = true;
                arrayList.add(e2);
                list = D.K;
                if (list.isEmpty()) {
                    for (m65 m65Var : list) {
                        if (m65Var.e) {
                            boolean z2 = e21.a;
                        } else {
                            if (z) {
                                arrayList.add(cec.D(null));
                                arrayList.add(cec.v(qf6.M0(2131742664, null)));
                                z = false;
                            }
                            String str = m65Var.a;
                            long j = m65Var.c;
                            int i = m65Var.b;
                            boolean z3 = m65Var.e;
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
                    arrayList.add(cec.D(qf6.M0(2131742663, null)));
                    return;
                }
                return;
            }
            arrayList.add(cec.v(qf6.M0(2131742761, null)));
            TL_wallet.WalletState walletState3 = D.e;
            if (!(walletState3 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState3).backup_enabled) {
                cec e3 = cec.e(3, qf6.M0(2131742770, null));
                e3.s = true;
                arrayList.add(e3);
                arrayList.add(cec.D(qf6.M0(2131742822, null)));
            } else {
                cec e4 = cec.e(2, qf6.M0(2131742762, null));
                e4.r = true;
                arrayList.add(e4);
                arrayList.add(cec.D(qf6.M0(2131742825, null)));
            }
            cec e22 = cec.e(4, qf6.M0(2131742775, null));
            e22.s = true;
            arrayList.add(e22);
            list = D.K;
            if (list.isEmpty()) {
            }
        }
    }

    @Override // nfc
    public final CharSequence a0() {
        return qf6.M0(2131742714, null);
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
            qd qdVar = new qd(3, null, getParentActivity());
            qdVar.q(500L);
            p pVar = new p((Object) this, (Object) qdVar, (Object) D2, (byte) 29);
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
                l0(getParentActivity(), getResourceProvider(), new jv0((Object) this, (Object) c.D(this.currentAccount), (Object) charSequence, (Object) new e75(this.currentAccount, getParentActivity(), charSequence), (byte) 23));
                return;
            }
            return;
        }
        Activity parentActivity = getParentActivity();
        String M0 = qf6.M0(2131742773, null);
        String M02 = qf6.M0(2131742774, null);
        boolean z = e21.a;
        qd f0 = rj.f0(parentActivity, M0, M02, null, qf6.M0(2131742776, null), new izc(this, b2), getResourceProvider(), false);
        TextView textView = (TextView) f0.c(-1);
        if (textView != null) {
            uub.X(textView, wtb.q7, f0.j1);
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
            boolean z = e21.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.S = qf6.M0(2131742645, null);
        alertDialog$Builder.j(qf6.M0(2131742786, null), new o98((Object) this, (Object) bool, (Object) D, (byte) 22));
        alertDialog$Builder.g(qf6.M0(2131742726, null), new k2a(this, bool, (byte) 24));
        alertDialog$Builder.o();
    }

    public final void f0(qic qicVar, e75 e75Var, n65 n65Var) {
        if (n65Var == null) {
            qicVar.a("STORAGE_FAILED");
            return;
        }
        qicVar.a(null);
        ArrayList f = n65Var.f();
        Activity parentActivity = getParentActivity();
        stb stbVar = this.resourceProvider;
        boolean z = e21.a;
        k0(parentActivity, f, stbVar, new jmc(this, e75Var, (byte) 28));
    }

    public final void g0(qic qicVar, n65 n65Var, String str) {
        if (str != null) {
            qicVar.a(str);
        } else if (n65Var == null) {
            qicVar.a("WORDS_NULL");
        } else {
            qicVar.a(null);
            k0(getParentActivity(), n65Var.f(), this.resourceProvider, null);
        }
    }

    public final void h0(qic qicVar) {
        c.D(this.currentAccount).F(true, false, false, new ne7(this, qicVar, (byte) 19));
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
            ((k65) obj).close();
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
