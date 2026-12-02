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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class syc extends sec implements kr7 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout i0(Activity activity, atb atbVar, int i, String str) {
        LinearLayout l = nf4.l(activity, 0);
        l.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = etb.G6;
        cub.s(imageView, i2, atbVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        l.addView(imageView, vxe.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        cub.X(textView, i2, atbVar);
        textView.setText(gl.T2(str));
        l.addView(textView, vxe.p(-1, -2, 1.0f, 16));
        return l;
    }

    public static LinearLayout j0(int i, int i2, atb atbVar, Context context, ArrayList arrayList) {
        LinearLayout i3 = nm9.i(context, 1);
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
            cub.X(textView, etb.z6, atbVar);
            StringBuilder sb = new StringBuilder();
            int i5 = i4 + 1;
            sb.append(i5);
            sb.append(".");
            textView.setText(sb.toString());
            TextView m = zo8.m(linearLayout, textView, vxe.t(26, -2, 8388613, 0, 0, 6, 0), context);
            m.setTextSize(1, 15.0f);
            m.setTypeface(gl.o());
            m.setIncludeFontPadding(false);
            m.setLineSpacing(0.0f, 1.0f);
            cub.X(m, etb.G6, atbVar);
            m.setText((CharSequence) arrayList.get(i4));
            linearLayout.addView(m, vxe.o(-2, -2));
            i3.addView(linearLayout, vxe.t(-2, -2, 8388611, 0, i4 != i ? 10 : 0, 0, 0));
            i4 = i5;
        }
        return i3;
    }

    public static void k0(Activity activity, ArrayList arrayList, atb atbVar, olc olcVar) {
        yx0 yx0Var;
        yx0 i = zo8.i(activity, false, 1, atbVar);
        LinearLayout l = nf4.l(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, gl.M(24.0f), 0, 0);
        ne0 ne0Var = new ne0(activity);
        ne0Var.setAspectFit(true);
        ne0Var.getImageReceiver().d = gl.u0();
        nv6.d0(gl.u0()).f2(ne0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(ne0Var, vxe.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(1);
        zo8.x(textView, etb.G6, atbVar, null, 2131742500);
        linearLayout.addView(textView, vxe.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        zo8.x(textView2, etb.z6, atbVar, null, 2131742655);
        textView2.setMaxWidth(gl.M(330.0f));
        textView2.setPadding(gl.M(12.0f), gl.M(4.0f), gl.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, vxe.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout j0 = j0(0, size, atbVar, activity, arrayList);
        LinearLayout j02 = j0(size, arrayList.size(), atbVar, activity, arrayList);
        linearLayout3.addView(j0, vxe.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), vxe.o(10, 0));
        linearLayout3.addView(j02, vxe.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, vxe.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, vxe.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        l.addView(linearLayout, vxe.o(-1, -2));
        o51 o51Var = new o51(atbVar, activity, true);
        o51Var.setRoundRadius(24);
        l.addView(o51Var, vxe.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        i.N = l;
        i.G();
        if (olcVar != null) {
            int i2 = etb.q7;
            o51Var.setColor(etb.v0(i2, atbVar));
            if (o51Var.getBackground() != null) {
                Drawable background = o51Var.getBackground();
                ytb M = cub.M(i2);
                o51Var.setBackground(background);
                cub.j(o51Var, background, M, null, atbVar);
            }
            o51Var.setText(ue6.M0(2131742780, null));
            yx0Var = i;
            o51Var.setOnClickListener(new bg((Object) activity, (Object) atbVar, (Object) olcVar, (Object) yx0Var, (byte) 18));
        } else {
            yx0Var = i;
            o51Var.setText(ue6.M0(2131742766, null));
            o51Var.setOnClickListener(new qg(yx0Var, (byte) 8));
        }
        yx0Var.show();
    }

    public static void l0(Activity activity, atb atbVar, vhc vhcVar) {
        yx0 i = zo8.i(activity, false, 1, atbVar);
        LinearLayout l = nf4.l(activity, 1);
        l.setPadding(0, 0, 0, gl.M(8.0f));
        LinearLayout l2 = nf4.l(activity, 1);
        l2.setPadding(gl.M(36.0f), 0, gl.M(36.0f), 0);
        w2c w2cVar = new w2c(activity, atbVar);
        w2cVar.setPadding(gl.M(0.0f), gl.M(24.0f), gl.M(0.0f), gl.M(4.0f));
        w2cVar.setEmojiSize(100);
        ne0 ne0Var = w2cVar.b;
        ne0Var.getImageReceiver().d = gl.u0();
        nv6.d0(gl.u0()).f2(ne0Var, "RestrictedEmoji", "📝", "100_100");
        l2.addView(w2cVar, vxe.r(-1, -2, 7));
        String M0 = ue6.M0(2131742652, null);
        t96 t96Var = w2cVar.c;
        CharSequence m = yw3.m(M0, t96Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = ue6.M0(2131742653, null);
        t96 t96Var2 = w2cVar.d;
        w2cVar.a(m, yw3.m(M02, t96Var2.getPaint().getFontMetricsInt(), false, null, 0));
        cub.X(t96Var, etb.G6, atbVar);
        cub.X(t96Var2, etb.z6, atbVar);
        or7.i(t96Var);
        or7.i(t96Var2);
        l2.addView(i0(activity, atbVar, R.drawable.wallet_learn_hidden, ue6.M0(2131742651, null)));
        l2.addView(i0(activity, atbVar, R.drawable.wallet_learn_warn, ue6.M0(2131742656, null)));
        l2.addView(i0(activity, atbVar, R.drawable.wallet_learn_protected, ue6.M0(2131742650, null)));
        l.addView(l2, vxe.o(-1, -2));
        o51 o51Var = new o51(atbVar, activity, true);
        o51Var.setRoundRadius(24);
        o51Var.i(ue6.M0(2131742654, null), false, true);
        l.addView(o51Var, vxe.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        i.N = l;
        i.G();
        o51Var.setOnClickListener(new bg((Object) o51Var, (Object) vhcVar, (Object) i, (Object) atbVar, (byte) 19));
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
    @Override // sec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(ArrayList arrayList, qec qecVar) {
        List<q55> list;
        c D = c.D(this.currentAccount);
        TL_wallet.WalletState walletState = D.e;
        boolean z = true;
        if (walletState instanceof TL_wallet.TL_walletState) {
            TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
            if (!tL_walletState.can_export_phrase) {
                i65 i65Var = D.c;
                if (i65Var != null) {
                }
            }
            arrayList.add(hdc.v(ue6.M0(2131742652, null)));
            hdc e = hdc.e(1, ue6.M0(2131742654, null));
            e.r = true;
            arrayList.add(e);
            arrayList.add(hdc.D(ue6.M0(2131742649, null)));
            TL_wallet.WalletState walletState2 = D.e;
            if (!(!(walletState2 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState2).backup_enabled)) {
                if (walletState2 instanceof TL_wallet.TL_walletState) {
                    TL_wallet.TL_walletState tL_walletState2 = (TL_wallet.TL_walletState) walletState2;
                    if (tL_walletState2.can_enable_backup) {
                        i65 i65Var2 = D.c;
                        if (i65Var2 != null) {
                        }
                    }
                }
                hdc e2 = hdc.e(4, ue6.M0(2131742778, null));
                e2.s = true;
                arrayList.add(e2);
                list = D.K;
                if (list.isEmpty()) {
                    for (q55 q55Var : list) {
                        if (q55Var.e) {
                            boolean z2 = r11.a;
                        } else {
                            if (z) {
                                arrayList.add(hdc.D(null));
                                arrayList.add(hdc.v(ue6.M0(2131742667, null)));
                                z = false;
                            }
                            String str = q55Var.a;
                            long j = q55Var.c;
                            int i = q55Var.b;
                            boolean z3 = q55Var.e;
                            int i2 = qyc.b;
                            hdc L = hdc.L(qyc.class);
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
                    arrayList.add(hdc.D(ue6.M0(2131742666, null)));
                    return;
                }
                return;
            }
            pp1.o(2131742764, null, arrayList);
            TL_wallet.WalletState walletState3 = D.e;
            if (!(walletState3 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState3).backup_enabled) {
                hdc e3 = hdc.e(3, ue6.M0(2131742773, null));
                e3.s = true;
                arrayList.add(e3);
                arrayList.add(hdc.D(ue6.M0(2131742825, null)));
            } else {
                hdc e4 = hdc.e(2, ue6.M0(2131742765, null));
                e4.r = true;
                arrayList.add(e4);
                arrayList.add(hdc.D(ue6.M0(2131742828, null)));
            }
            hdc e22 = hdc.e(4, ue6.M0(2131742778, null));
            e22.s = true;
            arrayList.add(e22);
            list = D.K;
            if (list.isEmpty()) {
            }
        }
    }

    @Override // sec
    public final CharSequence a0() {
        return ue6.M0(2131742717, null);
    }

    @Override // sec
    public final void b0(hdc hdcVar, View view) {
        int i = hdcVar.d;
        byte b = 1;
        if (i == 1) {
            c D = c.D(this.currentAccount);
            if (!D.f()) {
                l0(getParentActivity(), getResourceProvider(), new nyc(this, (byte) 0));
                return;
            }
            myc mycVar = new myc();
            mycVar.s = D.E();
            presentFragment(mycVar);
            return;
        }
        if (i == 3) {
            c D2 = c.D(this.currentAccount);
            hd hdVar = new hd(3, null, getParentActivity());
            hdVar.q(500L);
            p pVar = new p((Object) this, (Object) hdVar, (Object) D2, (byte) 29);
            c.S("emulate disable backup: when ready");
            nh4 nh4Var = new nh4(D2, pVar, (byte) 15);
            if (!D2.P() || D2.f == null) {
                D2.x.add(new WeakReference(nh4Var));
                return;
            } else {
                nh4Var.run();
                return;
            }
        }
        byte b2 = 2;
        if (i == 2) {
            c D3 = c.D(this.currentAccount);
            nyc nycVar = new nyc(this, b);
            c.S("enable backup: when ready...");
            D3.D0(new nh4(D3, nycVar, (byte) 13));
            return;
        }
        if (i != 4) {
            if (hdcVar.I(qyc.class)) {
                String charSequence = hdcVar.m.toString();
                l0(getParentActivity(), getResourceProvider(), new wu0((Object) this, (Object) c.D(this.currentAccount), (Object) charSequence, (Object) new i65(this.currentAccount, getParentActivity(), charSequence), (byte) 23));
                return;
            }
            return;
        }
        Activity parentActivity = getParentActivity();
        String M0 = ue6.M0(2131742776, null);
        String M02 = ue6.M0(2131742777, null);
        boolean z = r11.a;
        hd f0 = ij.f0(parentActivity, M0, M02, null, ue6.M0(2131742779, null), new nyc(this, b2), getResourceProvider(), false);
        TextView textView = (TextView) f0.c(-1);
        if (textView != null) {
            cub.X(textView, etb.q7, f0.j1);
        }
    }

    @Override // sec
    public final boolean c0(hdc hdcVar, View view) {
        return false;
    }

    @Override // sec, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.x1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    public final void d0() {
        dwc.O0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        va vaVar;
        if (i != or7.c4 || (vaVar = this.a) == null) {
            return;
        }
        vaVar.g3.O(true);
    }

    public final void e0(Boolean bool) {
        c D = c.D(this.currentAccount);
        if (bool.booleanValue()) {
            boolean z = r11.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.S = ue6.M0(2131742648, null);
        alertDialog$Builder.j(ue6.M0(2131742789, null), new y88((Object) this, (Object) bool, (Object) D, (byte) 22));
        alertDialog$Builder.g(ue6.M0(2131742729, null), new u1a(this, bool, (byte) 24));
        alertDialog$Builder.o();
    }

    public final void f0(vhc vhcVar, i65 i65Var, r55 r55Var) {
        if (r55Var == null) {
            vhcVar.a("STORAGE_FAILED");
            return;
        }
        vhcVar.a(null);
        ArrayList f = r55Var.f();
        Activity parentActivity = getParentActivity();
        atb atbVar = this.resourceProvider;
        boolean z = r11.a;
        k0(parentActivity, f, atbVar, new olc(this, i65Var, (byte) 28));
    }

    public final void g0(vhc vhcVar, r55 r55Var, String str) {
        if (str != null) {
            vhcVar.a(str);
        } else if (r55Var == null) {
            vhcVar.a("WORDS_NULL");
        } else {
            vhcVar.a(null);
            k0(getParentActivity(), r55Var.f(), this.resourceProvider, null);
        }
    }

    public final void h0(vhc vhcVar) {
        c.D(this.currentAccount).F(true, false, false, new td7(this, vhcVar, (byte) 19));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, or7.c4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, or7.c4);
        this.f = true;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((o55) obj).close();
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
