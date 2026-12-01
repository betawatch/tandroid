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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class ryc extends qec implements jr7 {
    public final ArrayList e = new ArrayList();
    public boolean f;

    public static LinearLayout h0(Activity activity, ysb ysbVar, int i, String str) {
        LinearLayout l = of4.l(activity, 0);
        l.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i2 = ctb.G6;
        aub.s(imageView, i2, ysbVar, PorterDuff.Mode.SRC_IN);
        imageView.setImageResource(i);
        l.addView(imageView, uxe.t(28, 28, 16, 0, 0, 14, 0));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 14.0f);
        aub.X(textView, i2, ysbVar);
        textView.setText(gl.T2(str));
        l.addView(textView, uxe.p(-1, -2, 1.0f, 16));
        return l;
    }

    public static LinearLayout i0(int i, int i2, ysb ysbVar, Context context, ArrayList arrayList) {
        LinearLayout i3 = mm9.i(context, 1);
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
            aub.X(textView, ctb.z6, ysbVar);
            StringBuilder sb = new StringBuilder();
            int i5 = i4 + 1;
            sb.append(i5);
            sb.append(".");
            textView.setText(sb.toString());
            TextView m = yo8.m(linearLayout, textView, uxe.t(26, -2, 8388613, 0, 0, 6, 0), context);
            m.setTextSize(1, 15.0f);
            m.setTypeface(gl.o());
            m.setIncludeFontPadding(false);
            m.setLineSpacing(0.0f, 1.0f);
            aub.X(m, ctb.G6, ysbVar);
            m.setText((CharSequence) arrayList.get(i4));
            linearLayout.addView(m, uxe.o(-2, -2));
            i3.addView(linearLayout, uxe.t(-2, -2, 8388611, 0, i4 != i ? 10 : 0, 0, 0));
            i4 = i5;
        }
        return i3;
    }

    public static void j0(Activity activity, ArrayList arrayList, ysb ysbVar, roc rocVar) {
        yx0 yx0Var;
        yx0 i = yo8.i(activity, false, 1, ysbVar);
        LinearLayout l = of4.l(activity, 1);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, gl.M(24.0f), 0, 0);
        ne0 ne0Var = new ne0(activity);
        ne0Var.setAspectFit(true);
        ne0Var.getImageReceiver().d = gl.u0();
        ov6.d0(gl.u0()).f2(ne0Var, "RestrictedEmoji", "📝", "100_100");
        linearLayout.addView(ne0Var, uxe.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(1);
        yo8.x(textView, ctb.G6, ysbVar, null, 2131742505);
        linearLayout.addView(textView, uxe.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        yo8.x(textView2, ctb.z6, ysbVar, null, 2131742660);
        textView2.setMaxWidth(gl.M(330.0f));
        textView2.setPadding(gl.M(12.0f), gl.M(4.0f), gl.M(12.0f), 0);
        textView2.setGravity(1);
        linearLayout.addView(textView2, uxe.r(-2, -2, 1));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(1);
        int size = (arrayList.size() + 1) / 2;
        LinearLayout i0 = i0(0, size, ysbVar, activity, arrayList);
        LinearLayout i02 = i0(size, arrayList.size(), ysbVar, activity, arrayList);
        linearLayout3.addView(i0, uxe.p(0, -2, 1.0f, 48));
        linearLayout3.addView(new View(activity), uxe.o(10, 0));
        linearLayout3.addView(i02, uxe.p(0, -2, 1.0f, 48));
        linearLayout2.addView(linearLayout3, uxe.r(-1, -2, 1));
        linearLayout.addView(linearLayout2, uxe.k(40.0f, 32.0f, 40.0f, 28.0f, -1, -2));
        l.addView(linearLayout, uxe.o(-1, -2));
        o51 o51Var = new o51(ysbVar, activity, true);
        o51Var.setRoundRadius(24);
        l.addView(o51Var, uxe.d(-1, 48.0f, 1, 14.0f, 14.0f, 14.0f, 14.0f));
        i.N = l;
        i.G();
        if (rocVar != null) {
            int i2 = ctb.q7;
            o51Var.setColor(ctb.v0(i2, ysbVar));
            if (o51Var.getBackground() != null) {
                Drawable background = o51Var.getBackground();
                wtb M = aub.M(i2);
                o51Var.setBackground(background);
                aub.j(o51Var, background, M, null, ysbVar);
            }
            o51Var.setText(ve6.M0(2131742785, null));
            yx0Var = i;
            o51Var.setOnClickListener(new bg((Object) activity, (Object) ysbVar, (Object) rocVar, (Object) yx0Var, (byte) 18));
        } else {
            yx0Var = i;
            o51Var.setText(ve6.M0(2131742771, null));
            o51Var.setOnClickListener(new qg(yx0Var, (byte) 8));
        }
        yx0Var.show();
    }

    public static void k0(Activity activity, ysb ysbVar, shc shcVar) {
        yx0 i = yo8.i(activity, false, 1, ysbVar);
        LinearLayout l = of4.l(activity, 1);
        l.setPadding(0, 0, 0, gl.M(8.0f));
        LinearLayout l2 = of4.l(activity, 1);
        l2.setPadding(gl.M(36.0f), 0, gl.M(36.0f), 0);
        u2c u2cVar = new u2c(activity, ysbVar);
        u2cVar.setPadding(gl.M(0.0f), gl.M(24.0f), gl.M(0.0f), gl.M(4.0f));
        u2cVar.setEmojiSize(100);
        ne0 ne0Var = u2cVar.b;
        ne0Var.getImageReceiver().d = gl.u0();
        ov6.d0(gl.u0()).f2(ne0Var, "RestrictedEmoji", "📝", "100_100");
        l2.addView(u2cVar, uxe.r(-1, -2, 7));
        String M0 = ve6.M0(2131742657, null);
        t96 t96Var = u2cVar.c;
        CharSequence m = zw3.m(M0, t96Var.getPaint().getFontMetricsInt(), false, null, 0);
        String M02 = ve6.M0(2131742658, null);
        t96 t96Var2 = u2cVar.d;
        u2cVar.a(m, zw3.m(M02, t96Var2.getPaint().getFontMetricsInt(), false, null, 0));
        aub.X(t96Var, ctb.G6, ysbVar);
        aub.X(t96Var2, ctb.z6, ysbVar);
        nr7.i(t96Var);
        nr7.i(t96Var2);
        l2.addView(h0(activity, ysbVar, R.drawable.wallet_learn_hidden, ve6.M0(2131742656, null)));
        l2.addView(h0(activity, ysbVar, R.drawable.wallet_learn_warn, ve6.M0(2131742661, null)));
        l2.addView(h0(activity, ysbVar, R.drawable.wallet_learn_protected, ve6.M0(2131742655, null)));
        l.addView(l2, uxe.o(-1, -2));
        o51 o51Var = new o51(ysbVar, activity, true);
        o51Var.setRoundRadius(24);
        o51Var.i(ve6.M0(2131742659, null), false, true);
        l.addView(o51Var, uxe.d(-1, 48.0f, 7, 14.0f, 14.0f, 14.0f, 0.0f));
        i.N = l;
        i.G();
        o51Var.setOnClickListener(new bg((Object) o51Var, (Object) shcVar, (Object) i, (Object) ysbVar, (byte) 19));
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
    @Override // qec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y(ArrayList arrayList, oec oecVar) {
        List<r55> list;
        c D = c.D(this.currentAccount);
        TL_wallet.WalletState walletState = D.e;
        boolean z = true;
        if (walletState instanceof TL_wallet.TL_walletState) {
            TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
            if (!tL_walletState.can_export_phrase) {
                j65 j65Var = D.c;
                if (j65Var != null) {
                }
            }
            arrayList.add(fdc.v(ve6.M0(2131742657, null)));
            fdc e = fdc.e(1, ve6.M0(2131742659, null));
            e.r = true;
            arrayList.add(e);
            arrayList.add(fdc.D(ve6.M0(2131742654, null)));
            TL_wallet.WalletState walletState2 = D.e;
            if (!(!(walletState2 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState2).backup_enabled)) {
                if (walletState2 instanceof TL_wallet.TL_walletState) {
                    TL_wallet.TL_walletState tL_walletState2 = (TL_wallet.TL_walletState) walletState2;
                    if (tL_walletState2.can_enable_backup) {
                        j65 j65Var2 = D.c;
                        if (j65Var2 != null) {
                        }
                    }
                }
                fdc e2 = fdc.e(4, ve6.M0(2131742783, null));
                e2.s = true;
                arrayList.add(e2);
                list = D.K;
                if (list.isEmpty()) {
                    for (r55 r55Var : list) {
                        if (r55Var.e) {
                            boolean z2 = r11.a;
                        } else {
                            if (z) {
                                arrayList.add(fdc.D(null));
                                arrayList.add(fdc.v(ve6.M0(2131742672, null)));
                                z = false;
                            }
                            String str = r55Var.a;
                            long j = r55Var.c;
                            int i = r55Var.b;
                            boolean z3 = r55Var.e;
                            int i2 = pyc.b;
                            fdc L = fdc.L(pyc.class);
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
                    arrayList.add(fdc.D(ve6.M0(2131742671, null)));
                    return;
                }
                return;
            }
            pp1.o(2131742769, null, arrayList);
            TL_wallet.WalletState walletState3 = D.e;
            if (!(walletState3 instanceof TL_wallet.TL_walletState) ? false : ((TL_wallet.TL_walletState) walletState3).backup_enabled) {
                fdc e3 = fdc.e(3, ve6.M0(2131742778, null));
                e3.s = true;
                arrayList.add(e3);
                arrayList.add(fdc.D(ve6.M0(2131742830, null)));
            } else {
                fdc e4 = fdc.e(2, ve6.M0(2131742770, null));
                e4.r = true;
                arrayList.add(e4);
                arrayList.add(fdc.D(ve6.M0(2131742833, null)));
            }
            fdc e22 = fdc.e(4, ve6.M0(2131742783, null));
            e22.s = true;
            arrayList.add(e22);
            list = D.K;
            if (list.isEmpty()) {
            }
        }
    }

    @Override // qec
    public final CharSequence Z() {
        return ve6.M0(2131742722, null);
    }

    @Override // qec
    public final void a0(fdc fdcVar, View view) {
        int i = fdcVar.d;
        byte b = 1;
        if (i == 1) {
            c D = c.D(this.currentAccount);
            if (!D.f()) {
                k0(getParentActivity(), getResourceProvider(), new myc(this, (byte) 0));
                return;
            }
            lyc lycVar = new lyc();
            lycVar.s = D.E();
            presentFragment(lycVar);
            return;
        }
        if (i == 3) {
            c D2 = c.D(this.currentAccount);
            hd hdVar = new hd(3, null, getParentActivity());
            hdVar.q(500L);
            p pVar = new p((Object) this, (Object) hdVar, (Object) D2, (byte) 29);
            c.S("emulate disable backup: when ready");
            oh4 oh4Var = new oh4(D2, pVar, (byte) 15);
            if (!D2.P() || D2.f == null) {
                D2.x.add(new WeakReference(oh4Var));
                return;
            } else {
                oh4Var.run();
                return;
            }
        }
        byte b2 = 2;
        if (i == 2) {
            c D3 = c.D(this.currentAccount);
            myc mycVar = new myc(this, b);
            c.S("enable backup: when ready...");
            D3.D0(new oh4(D3, mycVar, (byte) 13));
            return;
        }
        if (i != 4) {
            if (fdcVar.I(pyc.class)) {
                String charSequence = fdcVar.m.toString();
                k0(getParentActivity(), getResourceProvider(), new wu0((Object) this, (Object) c.D(this.currentAccount), (Object) charSequence, (Object) new j65(this.currentAccount, getParentActivity(), charSequence), (byte) 23));
                return;
            }
            return;
        }
        Activity parentActivity = getParentActivity();
        String M0 = ve6.M0(2131742781, null);
        String M02 = ve6.M0(2131742782, null);
        boolean z = r11.a;
        hd f0 = ij.f0(parentActivity, M0, M02, null, ve6.M0(2131742784, null), new myc(this, b2), getResourceProvider(), false);
        TextView textView = (TextView) f0.c(-1);
        if (textView != null) {
            aub.X(textView, ctb.q7, f0.j1);
        }
    }

    @Override // qec
    public final boolean b0(fdc fdcVar, View view) {
        return false;
    }

    public final void c0() {
        cwc.N0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    @Override // qec, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.x1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    public final void d0(Boolean bool) {
        c D = c.D(this.currentAccount);
        if (bool.booleanValue()) {
            boolean z = r11.a;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        alertDialog$Builder.a.S = ve6.M0(2131742653, null);
        alertDialog$Builder.j(ve6.M0(2131742794, null), new x88((Object) this, (Object) bool, (Object) D, (byte) 22));
        alertDialog$Builder.g(ve6.M0(2131742734, null), new t1a(this, bool, (byte) 24));
        alertDialog$Builder.o();
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        va vaVar;
        if (i != nr7.c4 || (vaVar = this.a) == null) {
            return;
        }
        vaVar.g3.O(true);
    }

    public final void e0(shc shcVar, j65 j65Var, s55 s55Var) {
        if (s55Var == null) {
            shcVar.a("STORAGE_FAILED");
            return;
        }
        shcVar.a(null);
        ArrayList f = s55Var.f();
        Activity parentActivity = getParentActivity();
        ysb ysbVar = this.resourceProvider;
        boolean z = r11.a;
        j0(parentActivity, f, ysbVar, new roc(this, j65Var, (byte) 27));
    }

    public final void f0(shc shcVar, s55 s55Var, String str) {
        if (str != null) {
            shcVar.a(str);
        } else if (s55Var == null) {
            shcVar.a("WORDS_NULL");
        } else {
            shcVar.a(null);
            j0(getParentActivity(), s55Var.f(), this.resourceProvider, null);
        }
    }

    public final void g0(shc shcVar) {
        c.D(this.currentAccount).F(true, false, false, new td7(this, shcVar, (byte) 19));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, nr7.c4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, nr7.c4);
        this.f = true;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((p55) obj).close();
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
