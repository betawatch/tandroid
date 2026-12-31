// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fn8 extends e implements ss7, bqa {
    public int A0;
    public int B0;
    public final js6 C0;
    public mfc D0;
    public boolean E0;
    public boolean F0;
    public int H;
    public CharSequence I;
    public Editable J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public final byte R;
    public int S;
    public boolean T;
    public bib U;
    public w34 V;
    public d16 W;
    public boolean X;
    public boolean Y;
    public int Z;
    public t7 a;
    public int a0;
    public st b;
    public int b0;
    public pve c;
    public boolean c0;
    public l86 d;
    public int d0;
    public oz0 e;
    public boolean e0;
    public final wu1 f;
    public in8 f0;
    public final boolean g0;
    public xj5 h;
    public final boolean h0;
    public en8 i0;
    public boolean j0;
    public int k0;
    public int l0;
    public int m0;
    public final int n;
    public int n0;
    public int o0;
    public int p0;
    public int q0;
    public int[] r;
    public int r0;
    public int s;
    public int s0;
    public int t0;
    public int u0;
    public int v0;
    public final CharSequence[] w;
    public int w0;
    public final boolean[] x;
    public int x0;
    public int y;
    public int y0;
    public int z0;

    public fn8(wu1 wu1Var) {
        super(null);
        this.H = 1;
        this.K = true;
        this.L = false;
        this.N = true;
        this.S = pm.M(3.0f);
        this.k0 = -1;
        this.C0 = new js6(this, (byte) 13);
        this.h0 = true;
        int f = getMessagesController().r4.P3.f();
        this.n = f;
        this.w = new CharSequence[f];
        this.x = new boolean[f];
        this.f = wu1Var;
        this.g0 = zhf.h(l5.a(this.currentAccount).a).p();
        this.P = false;
        this.R = (byte) 2;
    }

    public final void A0(int i, View view) {
        int length;
        int i2;
        if (view instanceof in8) {
            in8 in8Var = (in8) view;
            int i3 = this.m0;
            boolean z = this.h0;
            if (i == i3) {
                i2 = z ? getMessagesController().r4.Z2.f() : ws7.d4;
                CharSequence charSequence = this.I;
                length = i2 - (charSequence != null ? charSequence.length() : 0);
            } else if (i == this.n0) {
                Editable editable = this.J;
                int length2 = editable != null ? editable.length() : 0;
                i2 = ws7.d3;
                length = 200 - length2;
            } else {
                int i4 = this.r0;
                if (i < i4 || i >= this.H + i4) {
                    return;
                }
                int i5 = i - i4;
                int f = z ? getMessagesController().r4.a3.f() : 100;
                CharSequence charSequence2 = this.w[i5];
                length = f - (charSequence2 != null ? charSequence2.length() : 0);
                i2 = f;
            }
            float f2 = i2;
            if (length > f2 - (0.7f * f2)) {
                in8Var.setText2("");
                return;
            }
            in8Var.setText2(String.format("%d", Integer.valueOf(length)));
            kpa textView2 = in8Var.getTextView2();
            int i6 = length < 0 ? ave.j7 : ave.u6;
            bwe.W(textView2, i6, null);
            textView2.setTag(Integer.valueOf(i6));
        }
    }

    public final void B0(int i) {
        in8 in8Var;
        if (this.g0) {
            byte b = 0;
            byte b2 = 1;
            if (i != 1) {
                jz1 emojiButton = this.f0.getEmojiButton();
                if (emojiButton != null) {
                    emojiButton.j(hz1.e, true);
                }
                w34 w34Var = this.V;
                if (w34Var != null) {
                    this.T = false;
                    this.F0 = false;
                    if (pm.D || pm.E) {
                        w34Var.setVisibility(8);
                    }
                }
                if (i == 0) {
                    this.Z = 0;
                }
                this.W.a();
                this.e.requestLayout();
                return;
            }
            w34 w34Var2 = this.V;
            boolean z = w34Var2 != null && w34Var2.getVisibility() == 0;
            w34 w34Var3 = this.V;
            if (w34Var3 != null && w34Var3.g1 != zhf.w0) {
                this.e.removeView(w34Var3);
                w34Var3 = null;
                this.V = null;
            }
            if (w34Var3 == null) {
                w34 w34Var4 = new w34(null, true, false, false, getParentActivity(), true, null, null, true, this.resourceProvider, false, false);
                this.V = w34Var4;
                w34Var4.z2 = false;
                w34Var4.Y0 = false;
                w34Var4.setVisibility(8);
                if (pm.S1()) {
                    this.V.setForseMultiwindowLayout(true);
                }
                this.V.setDelegate(new an8(this));
                this.e.addView(this.V);
            }
            this.V.setVisibility(0);
            this.T = true;
            w34 w34Var5 = this.V;
            if (this.a0 <= 0) {
                if (pm.S1()) {
                    this.a0 = pm.M(150.0f);
                } else {
                    this.a0 = gg7.f1().getInt("kbd_height", pm.M(200.0f));
                }
            }
            int i2 = this.b0;
            if (i2 <= 0) {
                if (pm.S1()) {
                    i2 = pm.M(150.0f);
                    this.b0 = i2;
                } else {
                    i2 = gg7.f1().getInt("kbd_height_land3", pm.M(200.0f));
                    this.b0 = i2;
                }
            }
            Point point = pm.q;
            if (point.x <= point.y) {
                i2 = this.a0;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) w34Var5.getLayoutParams();
            layoutParams.height = i2;
            w34Var5.setLayoutParams(layoutParams);
            if (!pm.E && !pm.S1() && (in8Var = this.f0) != null) {
                pm.x1(in8Var.getEditField());
            }
            this.Z = i2;
            this.W.a();
            this.e.requestLayout();
            jz1 emojiButton2 = this.f0.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(hz1.d, true);
            }
            if (z || this.c0) {
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Z, 0.0f);
            ofFloat.addUpdateListener(new xm8(this, b));
            ofFloat.addListener(new zm8(this, b2));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(kb.w);
            ofFloat.start();
        }
    }

    public final void C0() {
        this.l0 = -1;
        this.m0 = -1;
        this.p0 = -1;
        this.q0 = -1;
        this.n0 = -1;
        this.o0 = -1;
        this.r0 = -1;
        this.s0 = -1;
        this.v0 = -1;
        this.w0 = -1;
        this.y0 = -1;
        this.z0 = -1;
        this.x0 = -1;
        this.A0 = -1;
        this.u0 = -1;
        int i = 0;
        this.B0 = 0;
        boolean z = this.h0;
        if (!z || !this.M) {
            this.l0 = 0;
            this.m0 = 1;
            this.p0 = 2;
            this.B0 = 4;
            this.q0 = 3;
            i = 4;
        }
        int i2 = this.H;
        if (i2 != 0) {
            this.r0 = i;
            i += i2;
            this.B0 = i;
        }
        if (i2 != this.w.length) {
            int i3 = i + 1;
            this.B0 = i3;
            this.s0 = i;
            i = i3;
        }
        int i4 = i + 1;
        this.B0 = i4;
        this.t0 = i;
        if (z && this.M) {
            return;
        }
        int i5 = i + 2;
        this.B0 = i5;
        this.u0 = i4;
        if (z) {
            int i6 = i + 3;
            this.B0 = i6;
            this.z0 = i5;
            if (this.N) {
                this.B0 = i + 4;
                this.y0 = i6;
                return;
            }
            return;
        }
        iqb iqbVar = this.f.e;
        if (!gd2.T(iqbVar) || iqbVar.megagroup) {
            int i7 = this.B0;
            this.B0 = i7 + 1;
            this.v0 = i7;
        }
        byte b = this.R;
        if (b != 1) {
            int i8 = this.B0;
            this.B0 = i8 + 1;
            this.w0 = i8;
        }
        if (b == 0) {
            int i9 = this.B0;
            this.B0 = i9 + 1;
            this.x0 = i9;
        }
        int i10 = this.B0;
        int i11 = i10 + 1;
        this.B0 = i11;
        this.A0 = i10;
        if (this.P) {
            this.n0 = i11;
            this.B0 = i10 + 3;
            this.o0 = i10 + 2;
        }
    }

    @Override // bqa
    public final void P(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (this.g0) {
            if (i > pm.M(50.0f) && this.c0 && !pm.E && !pm.S1()) {
                if (z) {
                    this.b0 = i;
                    gg7.f1().edit().putInt("kbd_height_land3", this.b0).commit();
                } else {
                    this.a0 = i;
                    gg7.f1().edit().putInt("kbd_height", this.a0).commit();
                }
            }
            if (this.T) {
                int i2 = z ? this.b0 : this.a0;
                if (this.F0) {
                    i2 += pm.M(120.0f);
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
                int i3 = layoutParams.width;
                int i4 = pm.q.x;
                if (i3 != i4 || layoutParams.height != i2 || this.E0 != this.F0) {
                    layoutParams.width = i4;
                    layoutParams.height = i2;
                    this.V.setLayoutParams(layoutParams);
                    this.Z = layoutParams.height;
                    this.W.a();
                    this.e.requestLayout();
                    boolean z4 = this.E0;
                    if (z4 != this.F0) {
                        p0(z4 ? -pm.M(120.0f) : pm.M(120.0f));
                    }
                    this.E0 = this.F0;
                }
            }
            if (this.d0 == i && this.e0 == z) {
                return;
            }
            this.d0 = i;
            this.e0 = z;
            boolean z5 = this.c0;
            in8 in8Var = this.f0;
            if (in8Var != null) {
                z2 = in8Var.getEditField().isFocused() && this.W.c() && i > 0;
                this.c0 = z2;
            } else {
                this.c0 = false;
                z2 = false;
            }
            if (z2 && this.T) {
                B0(0);
            }
            if (this.Z != 0 && !(z3 = this.c0) && z3 != z5 && !this.T) {
                this.Z = 0;
                this.W.a();
                this.e.requestLayout();
            }
            if (this.c0 && this.X) {
                this.X = false;
                pm.r(this.C0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.Ei));
        hashSet.add(Integer.valueOf(ave.B6));
        hashSet.add(Integer.valueOf(ave.u6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        String upperCase;
        bwe.h(ave.X5, getResourceProvider(), this.actionBar);
        a aVar = this.actionBar;
        int i = ave.A6;
        bwe.l(aVar, 1, i, getResourceProvider());
        bwe.b(this.actionBar, i, getResourceProvider(), true);
        bwe.l(this.actionBar, 3, ave.t8, getResourceProvider());
        byte b = 5;
        bwe.l(this.actionBar, 5, i, getResourceProvider());
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        wue wueVar = null;
        boolean z = this.h0;
        if (z) {
            this.actionBar.setTitle(rf6.M0(this.M ? 2131743517 : 2131743485, null));
        } else {
            a aVar2 = this.actionBar;
            if (this.R == 1) {
                aVar2.setTitle(rf6.M0(2131747865, null));
            } else {
                aVar2.setTitle(rf6.M0(2131747866, null));
            }
        }
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new ym8(this));
        t6 y = this.actionBar.y();
        if (z) {
            upperCase = rf6.M0(this.M ? 2131743518 : 2131743486, null);
        } else {
            upperCase = rf6.M0(2131751676, null).toUpperCase();
        }
        this.a = y.d(1, upperCase);
        byte b2 = 22;
        this.b = new st(b2, context, this);
        oz0 oz0Var = new oz0(this, context, (byte) 4);
        this.e = oz0Var;
        oz0Var.setDelegate(this);
        oz0 oz0Var2 = this.e;
        this.fragmentView = oz0Var2;
        bwe.h(ave.U6, null, oz0Var2);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        this.c = new pve(context, wueVar, (byte) 10);
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43.h);
        ad3Var.n(350L);
        this.c.setItemAnimator(ad3Var);
        this.c.setVerticalScrollBarEnabled(false);
        ((ad3) this.c.getItemAnimator()).C = false;
        l86 l86Var = new l86(1, false);
        this.d = l86Var;
        this.c.setLayoutManager(l86Var);
        new cy5(new o30(this, b)).h(this.c);
        frameLayout.addView(this.c, g2i.e(-1, -1, 51));
        this.c.setAdapter(this.b);
        this.c.setOnItemClickListener(new si4(this, b2));
        this.c.setOnScrollListener(new q87(this, (byte) 7));
        xj5 xj5Var = new xj5(context, 4);
        this.h = xj5Var;
        xj5Var.setText(rf6.M0(2131746686, null));
        this.h.setAlpha(0.0f);
        this.h.setVisibility(4);
        frameLayout.addView(this.h, g2i.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        if (this.g0) {
            ws7.e().b(this, ws7.r4);
            bib bibVar = new bib(context, this.currentAccount, null, this.resourceProvider);
            this.U = bibVar;
            bibVar.H = true;
            bibVar.I = true;
            bibVar.setHorizontalPadding(pm.M(24.0f));
            frameLayout.addView(this.U, g2i.e(-2, ws7.p2, 51));
        }
        this.W = new d16(this.e, false, null);
        r0();
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.r4) {
            w34 w34Var = this.V;
            if (w34Var != null) {
                w34Var.T.n1();
            }
            in8 in8Var = this.f0;
            if (in8Var != null) {
                int currentTextColor = in8Var.getEditField().getCurrentTextColor();
                this.f0.getEditField().setTextColor(-1);
                this.f0.getEditField().setTextColor(currentTextColor);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hideKeyboardOnShow() {
        return this.k0 < 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        if (getLastStoryViewer() == null || getLastStoryViewer().K0) {
            int v0 = ave.v0(null, ave.X5, false);
            if (this.actionBar.D()) {
                v0 = ave.v0(null, ave.q8, false);
            }
            if (en2.h(v0) > 0.699999988079071d) {
                return true;
            }
        }
        return false;
    }

    public final void o0() {
        int i;
        bib bibVar = this.U;
        if (bibVar != null) {
            bibVar.setDelegate(null);
            this.U.f();
        }
        int i2 = this.H;
        this.x[i2] = false;
        int i3 = i2 + 1;
        this.H = i3;
        if (this.r != null) {
            int[] iArr = new int[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                int[] iArr2 = this.r;
                if (i4 < iArr2.length) {
                    i = iArr2[i4];
                } else {
                    i = this.s + 1;
                    this.s = i;
                }
                iArr[i4] = i;
            }
            this.r = iArr;
        }
        if (this.H == this.w.length) {
            this.b.s(this.s0);
        }
        this.b.i(this.s0);
        C0();
        this.j0 = false;
        this.k0 = (this.r0 + this.H) - 1;
        this.b.g(this.t0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.T) {
            return q0(z);
        }
        if (!z) {
            return false;
        }
        t0(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        View view;
        super.onBecomeFullyVisible();
        if (!this.j0 || this.k0 < 0) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= this.c.getChildCount()) {
                view = null;
                break;
            }
            view = this.c.getChildAt(i);
            this.c.getClass();
            if (RecyclerView.U(view) == this.k0) {
                break;
            } else {
                i++;
            }
        }
        if (view instanceof in8) {
            pm.i3(new k(((in8) view).getTextView(), (byte) 5), 300L);
            this.k0 = -1;
        }
        this.j0 = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        C0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.Y = true;
        if (this.g0) {
            ws7.e().n(this, ws7.r4);
            w34 w34Var = this.V;
            if (w34Var != null) {
                this.e.removeView(w34Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.g0) {
            t0(false);
            bib bibVar = this.U;
            if (bibVar != null) {
                bibVar.f();
            }
            in8 in8Var = this.f0;
            if (in8Var != null) {
                in8Var.setEmojiButtonVisibility(false);
                this.f0.getTextView().clearFocus();
                pm.x1(this.f0.getEditField());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        st stVar = this.b;
        if (stVar != null) {
            stVar.f();
        }
        pm.a3(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int i;
        l00 l00Var;
        super.onThemeColorsChanged();
        try {
            pve pveVar = this.c;
            if (pveVar != null) {
                for (int i2 = 0; i2 < pveVar.getChildCount(); i2++) {
                    View childAt = pveVar.getChildAt(i2);
                    rc9 W = pveVar.W(childAt);
                    if (W != null && (((i = W.f) == 4 || i == 5) && (childAt instanceof in8) && (l00Var = ((in8) childAt).d) != null)) {
                        l00Var.setTextColor(ave.q1(l00Var.isEnabled() ? 1.0f : 0.6f, getThemedColor(ave.A6)));
                    }
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void p0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new gn1(this, f, (byte) 7));
        ofFloat.addListener(new zm8(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(kb.w);
        ofFloat.start();
    }

    public final boolean q0(boolean z) {
        mfc mfcVar = this.D0;
        boolean z2 = mfcVar instanceof kgc;
        CharSequence[] charSequenceArr = this.w;
        boolean z3 = false;
        if (z2) {
            q1d q1dVar = ((kgc) mfcVar).todo;
            int i = 0;
            for (int i2 = 0; i2 < Math.min(this.H, charSequenceArr.length); i2++) {
                if (!TextUtils.isEmpty(charSequenceArr[i2])) {
                    i++;
                }
            }
            boolean z4 = (this.M || TextUtils.equals(q1dVar.title.text, i72.m0(this.I))) && i == q1dVar.list.size();
            if (z4) {
                for (int i3 = 0; i3 < i; i3++) {
                    if (!TextUtils.equals(charSequenceArr[i3].toString(), q1dVar.list.get(i3).title.text)) {
                        break;
                    }
                }
            }
            z3 = z4;
        } else {
            boolean isEmpty = TextUtils.isEmpty(i72.m0(this.I));
            if (isEmpty) {
                for (int i4 = 0; i4 < this.H && (isEmpty = TextUtils.isEmpty(i72.m0(charSequenceArr[i4]))); i4++) {
                }
            }
            z3 = isEmpty;
        }
        if (z && !z3) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            boolean z5 = this.h0;
            String M0 = rf6.M0(z5 ? 2131752510 : 2131752516, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(z5 ? 2131752511 : 2131752517, null);
            alertDialog$Builder.j(rf6.M0(2131747112, null), new kv7(this, (byte) 19));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            showDialog(bfVar);
        }
        return z3;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r0() {
        int i;
        int i2;
        int i3;
        boolean z;
        boolean z2 = this.P;
        CharSequence[] charSequenceArr = this.w;
        if (z2) {
            int i4 = 0;
            i = 0;
            while (true) {
                boolean[] zArr = this.x;
                if (i4 >= zArr.length) {
                    break;
                }
                if (!TextUtils.isEmpty(i72.m0(charSequenceArr[i4])) && zArr[i4]) {
                    i++;
                }
                i4++;
            }
        } else {
            i = 0;
        }
        boolean z3 = this.h0;
        if (z3) {
            i2 = getMessagesController().r4.Z2.f();
            i3 = getMessagesController().r4.a3.f();
        } else {
            i2 = ws7.d4;
            i3 = 100;
        }
        if ((TextUtils.isEmpty(i72.m0(this.J)) || this.J.length() <= 200) && !TextUtils.isEmpty(i72.m0(this.I)) && this.I.length() <= i2) {
            int i5 = 0;
            int i6 = 0;
            while (true) {
                if (i5 >= charSequenceArr.length) {
                    break;
                }
                if (!TextUtils.isEmpty(i72.m0(charSequenceArr[i5]))) {
                    if (charSequenceArr[i5].length() > i3) {
                        i6 = 0;
                        break;
                    }
                    i6++;
                }
                i5++;
            }
            if (i6 >= (z3 ? 1 : 2) && (!this.P || i >= 1)) {
                z = true;
                this.a.setEnabled((this.P && i == 0) || z);
                this.a.setAlpha(z ? 1.0f : 0.5f);
            }
        }
        z = false;
        if (this.P) {
            this.a.setEnabled((this.P && i == 0) || z);
            this.a.setAlpha(z ? 1.0f : 0.5f);
        }
        this.a.setEnabled((this.P && i == 0) || z);
        this.a.setAlpha(z ? 1.0f : 0.5f);
    }

    public final void s0() {
        if (this.F0) {
            this.V.r(false);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
            layoutParams.height -= pm.M(120.0f);
            this.V.setLayoutParams(layoutParams);
            this.Z = layoutParams.height;
            this.E0 = this.F0;
            this.F0 = false;
            p0(-pm.M(120.0f));
        }
    }

    public final void t0(boolean z) {
        if (this.g0) {
            byte b = 1;
            if (this.T) {
                w34 w34Var = this.V;
                w34Var.T.I0();
                w34Var.M.scrollTo(0, 0);
                w34Var.C(1);
                w34Var.U.g1(0, 0);
                this.V.r(false);
                if (z) {
                    this.V.y();
                }
                this.F0 = false;
                B0(0);
            }
            if (z) {
                w34 w34Var2 = this.V;
                if (w34Var2 == null || w34Var2.getVisibility() != 0) {
                    u0();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.V.getMeasuredHeight());
                ofFloat.addUpdateListener(new xm8(this, b));
                ofFloat.addListener(new zm8(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
            }
        }
    }

    public final void u0() {
        w34 w34Var;
        jz1 emojiButton;
        if (!this.T && (w34Var = this.V) != null && w34Var.getVisibility() != 8) {
            in8 in8Var = this.f0;
            if (in8Var != null && (emojiButton = in8Var.getEmojiButton()) != null) {
                emojiButton.j(hz1.e, false);
            }
            this.V.setVisibility(8);
        }
        int i = this.Z;
        this.Z = 0;
        if (i != 0) {
            this.W.a();
        }
    }

    public final void v0(in8 in8Var, boolean z) {
        if (this.g0 && z) {
            if (this.f0 == in8Var && this.T && this.F0) {
                s0();
                this.T = false;
            }
            in8 in8Var2 = this.f0;
            this.f0 = in8Var;
            in8Var.setEmojiButtonVisibility(true);
            jz1 emojiButton = in8Var.getEmojiButton();
            hz1 hz1Var = hz1.e;
            emojiButton.j(hz1Var, false);
            pve pveVar = this.c;
            View I = pveVar.I(in8Var);
            rc9 W = I == null ? null : pveVar.W(I);
            bib bibVar = this.U;
            if (bibVar != null) {
                bibVar.f();
                bib bibVar2 = this.U;
                if (bibVar2 != null && W != null) {
                    View view = W.a;
                    if ((view instanceof in8) && bibVar2.getDelegate() != view) {
                        this.U.setDelegate((in8) view);
                    }
                }
            }
            if (in8Var2 == null || in8Var2 == in8Var) {
                return;
            }
            if (this.T) {
                s0();
                t0(false);
                x0();
            }
            in8Var2.setEmojiButtonVisibility(false);
            in8Var2.getEmojiButton().j(hz1Var, false);
        }
    }

    public final void w0(in8 in8Var) {
        this.f0 = in8Var;
        if (!this.T) {
            B0(1);
        } else {
            s0();
            x0();
        }
    }

    public final void x0() {
        this.W.e = true;
        EditTextBoldCursor editField = this.f0.getEditField();
        editField.requestFocus();
        pm.J3(editField);
        B0(pm.D ? 0 : 2);
        if (pm.D || this.c0 || pm.E || pm.S1()) {
            return;
        }
        this.X = true;
        js6 js6Var = this.C0;
        pm.r(js6Var);
        pm.i3(js6Var, 100L);
    }

    public final void y0(mfc mfcVar, boolean z) {
        z0(mfcVar, z, -1);
    }

    public final void z0(mfc mfcVar, boolean z, int i) {
        int i2;
        q1d q1dVar;
        this.D0 = mfcVar;
        this.M = z;
        if (mfcVar instanceof kgc) {
            kgc kgcVar = (kgc) mfcVar;
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(pm.M(16.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kgcVar.todo.title.text);
            this.I = spannableStringBuilder;
            CharSequence m = wx3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
            this.I = m;
            Spannable Q5 = z77.Q5(m, kgcVar.todo.title.entities, textPaint.getFontMetricsInt(), false);
            this.I = Q5;
            z77.b(Q5, kgcVar.todo.title.entities, false, false, false, false, 0);
            int size = kgcVar.todo.list.size();
            this.H = size;
            this.y = size;
            this.s = 0;
            this.r = new int[size];
            int i3 = 0;
            while (true) {
                i2 = this.H;
                q1dVar = kgcVar.todo;
                if (i3 >= i2) {
                    break;
                }
                TLRPC.TL_textWithEntities tL_textWithEntities = q1dVar.list.get(i3).title;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                CharSequence[] charSequenceArr = this.w;
                charSequenceArr[i3] = spannableStringBuilder2;
                CharSequence m2 = wx3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0);
                charSequenceArr[i3] = m2;
                Spannable Q52 = z77.Q5(m2, tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                charSequenceArr[i3] = Q52;
                z77.b(Q52, tL_textWithEntities.entities, false, false, false, false, 0);
                this.r[i3] = kgcVar.todo.list.get(i3).id;
                this.s = Math.max(this.s, this.r[i3]);
                i3++;
            }
            this.N = q1dVar.others_can_complete;
            this.L = q1dVar.others_can_append;
            if (this.M) {
                this.H = i2 + 1;
                C0();
                this.j0 = true;
                this.k0 = this.r0 + (i < 0 ? this.H - 1 : i);
            }
        }
    }
}
