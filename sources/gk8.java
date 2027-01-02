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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gk8 extends e implements fq7, fla {
    public int A0;
    public int B0;
    public final ci6 C0;
    public fec D0;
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
    public tcb U;
    public d24 V;
    public bz5 W;
    public boolean X;
    public boolean Y;
    public int Z;
    public t7 a;
    public int a0;
    public st b;
    public int b0;
    public tve c;
    public boolean c0;
    public h66 d;
    public int d0;
    public jz0 e;
    public boolean e0;
    public final ku1 f;
    public jk8 f0;
    public final boolean g0;
    public zh5 h;
    public final boolean h0;
    public fk8 i0;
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

    public gk8(ku1 ku1Var) {
        super(null);
        this.H = 1;
        this.K = true;
        this.L = false;
        this.N = true;
        this.S = pm.M(3.0f);
        this.k0 = -1;
        this.C0 = new ci6(this, (byte) 16);
        this.h0 = true;
        int f = getMessagesController().r4.P3.f();
        this.n = f;
        this.w = new CharSequence[f];
        this.x = new boolean[f];
        this.f = ku1Var;
        this.g0 = yhf.h(l5.a(this.currentAccount).a).p();
        this.P = false;
        this.R = (byte) 2;
    }

    public final void A0(fec fecVar, boolean z, int i) {
        int i2;
        u1d u1dVar;
        this.D0 = fecVar;
        this.M = z;
        if (fecVar instanceof efc) {
            efc efcVar = (efc) fecVar;
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(pm.M(16.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(efcVar.todo.title.text);
            this.I = spannableStringBuilder;
            CharSequence m = lw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
            this.I = m;
            Spannable Q5 = n57.Q5(m, efcVar.todo.title.entities, textPaint.getFontMetricsInt(), false);
            this.I = Q5;
            n57.b(Q5, efcVar.todo.title.entities, false, false, false, false, 0);
            int size = efcVar.todo.list.size();
            this.H = size;
            this.y = size;
            this.s = 0;
            this.r = new int[size];
            int i3 = 0;
            while (true) {
                i2 = this.H;
                u1dVar = efcVar.todo;
                if (i3 >= i2) {
                    break;
                }
                h1d h1dVar = u1dVar.list.get(i3).title;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(h1dVar.text);
                CharSequence[] charSequenceArr = this.w;
                charSequenceArr[i3] = spannableStringBuilder2;
                CharSequence m2 = lw3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0);
                charSequenceArr[i3] = m2;
                Spannable Q52 = n57.Q5(m2, h1dVar.entities, textPaint.getFontMetricsInt(), false);
                charSequenceArr[i3] = Q52;
                n57.b(Q52, h1dVar.entities, false, false, false, false, 0);
                this.r[i3] = efcVar.todo.list.get(i3).id;
                this.s = Math.max(this.s, this.r[i3]);
                i3++;
            }
            this.N = u1dVar.others_can_complete;
            this.L = u1dVar.others_can_append;
            if (this.M) {
                this.H = i2 + 1;
                D0();
                this.j0 = true;
                this.k0 = this.r0 + (i < 0 ? this.H - 1 : i);
            }
        }
    }

    public final void B0(int i, View view) {
        int length;
        int i2;
        if (view instanceof jk8) {
            jk8 jk8Var = (jk8) view;
            int i3 = this.m0;
            boolean z = this.h0;
            if (i == i3) {
                i2 = z ? getMessagesController().r4.Z2.f() : jq7.d4;
                CharSequence charSequence = this.I;
                length = i2 - (charSequence != null ? charSequence.length() : 0);
            } else if (i == this.n0) {
                Editable editable = this.J;
                int length2 = editable != null ? editable.length() : 0;
                i2 = jq7.d3;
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
                jk8Var.setText2("");
                return;
            }
            jk8Var.setText2(String.format("%d", Integer.valueOf(length)));
            nka textView2 = jk8Var.getTextView2();
            int i6 = length < 0 ? eve.j7 : eve.u6;
            fwe.W(textView2, i6, null);
            textView2.setTag(Integer.valueOf(i6));
        }
    }

    public final void C0(int i) {
        jk8 jk8Var;
        if (this.g0) {
            byte b = 0;
            byte b2 = 1;
            if (i != 1) {
                wy1 emojiButton = this.f0.getEmojiButton();
                if (emojiButton != null) {
                    emojiButton.j(uy1.e, true);
                }
                d24 d24Var = this.V;
                if (d24Var != null) {
                    this.T = false;
                    this.F0 = false;
                    if (pm.D || pm.E) {
                        d24Var.setVisibility(8);
                    }
                }
                if (i == 0) {
                    this.Z = 0;
                }
                this.W.a();
                this.e.requestLayout();
                return;
            }
            d24 d24Var2 = this.V;
            boolean z = d24Var2 != null && d24Var2.getVisibility() == 0;
            d24 d24Var3 = this.V;
            if (d24Var3 != null && d24Var3.g1 != yhf.w0) {
                this.e.removeView(d24Var3);
                d24Var3 = null;
                this.V = null;
            }
            if (d24Var3 == null) {
                d24 d24Var4 = new d24(null, true, false, false, getParentActivity(), true, null, null, true, this.resourceProvider, false, false);
                this.V = d24Var4;
                d24Var4.z2 = false;
                d24Var4.Y0 = false;
                d24Var4.setVisibility(8);
                if (pm.S1()) {
                    this.V.setForseMultiwindowLayout(true);
                }
                this.V.setDelegate(new dk8(this, b));
                this.e.addView(this.V);
            }
            this.V.setVisibility(0);
            this.T = true;
            d24 d24Var5 = this.V;
            if (this.a0 <= 0) {
                if (pm.S1()) {
                    this.a0 = pm.M(150.0f);
                } else {
                    this.a0 = rd7.f1().getInt("kbd_height", pm.M(200.0f));
                }
            }
            int i2 = this.b0;
            if (i2 <= 0) {
                if (pm.S1()) {
                    i2 = pm.M(150.0f);
                    this.b0 = i2;
                } else {
                    i2 = rd7.f1().getInt("kbd_height_land3", pm.M(200.0f));
                    this.b0 = i2;
                }
            }
            Point point = pm.q;
            if (point.x <= point.y) {
                i2 = this.a0;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d24Var5.getLayoutParams();
            layoutParams.height = i2;
            d24Var5.setLayoutParams(layoutParams);
            if (!pm.E && !pm.S1() && (jk8Var = this.f0) != null) {
                pm.x1(jk8Var.getEditField());
            }
            this.Z = i2;
            this.W.a();
            this.e.requestLayout();
            wy1 emojiButton2 = this.f0.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(uy1.d, true);
            }
            if (z || this.c0) {
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Z, 0.0f);
            ofFloat.addUpdateListener(new bk8(this, b));
            ofFloat.addListener(new ck8(this, b2));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(kb.w);
            ofFloat.start();
        }
    }

    public final void D0() {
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
        jlb jlbVar = this.f.e;
        if (!lc2.T(jlbVar) || jlbVar.megagroup) {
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

    @Override // fla
    public final void R(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (this.g0) {
            if (i > pm.M(50.0f) && this.c0 && !pm.E && !pm.S1()) {
                if (z) {
                    this.b0 = i;
                    rd7.f1().edit().putInt("kbd_height_land3", this.b0).commit();
                } else {
                    this.a0 = i;
                    rd7.f1().edit().putInt("kbd_height", this.a0).commit();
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
            jk8 jk8Var = this.f0;
            if (jk8Var != null) {
                z2 = jk8Var.getEditField().isFocused() && this.W.c() && i > 0;
                this.c0 = z2;
            } else {
                this.c0 = false;
                z2 = false;
            }
            if (z2 && this.T) {
                C0(0);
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
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.t6));
        hashSet.add(Integer.valueOf(eve.Ei));
        hashSet.add(Integer.valueOf(eve.B6));
        hashSet.add(Integer.valueOf(eve.u6));
        hashSet.add(Integer.valueOf(eve.F6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        String upperCase;
        fwe.h(eve.X5, getResourceProvider(), this.actionBar);
        a aVar = this.actionBar;
        int i = eve.A6;
        fwe.l(aVar, 1, i, getResourceProvider());
        fwe.b(this.actionBar, i, getResourceProvider(), true);
        fwe.l(this.actionBar, 3, eve.t8, getResourceProvider());
        byte b = 5;
        fwe.l(this.actionBar, 5, i, getResourceProvider());
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        ave aveVar = null;
        boolean z = this.h0;
        if (z) {
            this.actionBar.setTitle(md6.M0(this.M ? 2131743455 : 2131743423, null));
        } else {
            a aVar2 = this.actionBar;
            if (this.R == 1) {
                aVar2.setTitle(md6.M0(2131747865, null));
            } else {
                aVar2.setTitle(md6.M0(2131747866, null));
            }
        }
        hm5 hm5Var = this.parentLayout;
        if (hm5Var != null && ((ActionBarLayout) hm5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new kn5(this, (byte) 29));
        t6 y = this.actionBar.y();
        if (z) {
            upperCase = md6.M0(this.M ? 2131743456 : 2131743424, null);
        } else {
            upperCase = md6.M0(2131751676, null).toUpperCase();
        }
        this.a = y.d(1, upperCase);
        byte b2 = 22;
        this.b = new st(b2, context, this);
        jz0 jz0Var = new jz0(this, context, (byte) 4);
        this.e = jz0Var;
        jz0Var.setDelegate(this);
        jz0 jz0Var2 = this.e;
        this.fragmentView = jz0Var2;
        fwe.h(eve.U6, null, jz0Var2);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        this.c = new tve(context, aveVar, (byte) 10);
        wb3 wb3Var = new wb3();
        wb3Var.m = false;
        wb3Var.C = false;
        wb3Var.o(q33.h);
        wb3Var.n(350L);
        this.c.setItemAnimator(wb3Var);
        this.c.setVerticalScrollBarEnabled(false);
        ((wb3) this.c.getItemAnimator()).C = false;
        h66 h66Var = new h66(1, false);
        this.d = h66Var;
        this.c.setLayoutManager(h66Var);
        new zv5(new n30(this, b)).h(this.c);
        frameLayout.addView(this.c, f2i.e(-1, -1, 51));
        this.c.setAdapter(this.b);
        this.c.setOnItemClickListener(new ah4(this, b2));
        this.c.setOnScrollListener(new d67(this, (byte) 7));
        zh5 zh5Var = new zh5(context, 4);
        this.h = zh5Var;
        zh5Var.setText(md6.M0(2131746686, null));
        this.h.setAlpha(0.0f);
        this.h.setVisibility(4);
        frameLayout.addView(this.h, f2i.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        if (this.g0) {
            jq7.e().b(this, jq7.r4);
            tcb tcbVar = new tcb(context, this.currentAccount, null, this.resourceProvider);
            this.U = tcbVar;
            tcbVar.H = true;
            tcbVar.I = true;
            tcbVar.setHorizontalPadding(pm.M(24.0f));
            frameLayout.addView(this.U, f2i.e(-2, jq7.p2, 51));
        }
        this.W = new bz5(this.e, false, null);
        s0();
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.r4) {
            d24 d24Var = this.V;
            if (d24Var != null) {
                d24Var.T.n1();
            }
            jk8 jk8Var = this.f0;
            if (jk8Var != null) {
                int currentTextColor = jk8Var.getEditField().getCurrentTextColor();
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
            int v0 = eve.v0(null, eve.X5, false);
            if (this.actionBar.D()) {
                v0 = eve.v0(null, eve.q8, false);
            }
            if (im2.h(v0) > 0.699999988079071d) {
                return true;
            }
        }
        return false;
    }

    public final void n0() {
        int i;
        tcb tcbVar = this.U;
        if (tcbVar != null) {
            tcbVar.setDelegate(null);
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
        D0();
        this.j0 = false;
        this.k0 = (this.r0 + this.H) - 1;
        this.b.g(this.t0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.T) {
            return r0(z);
        }
        if (!z) {
            return false;
        }
        u0(true);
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
        if (view instanceof jk8) {
            pm.i3(new k(((jk8) view).getTextView(), (byte) 5), 300L);
            this.k0 = -1;
        }
        this.j0 = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        D0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.Y = true;
        if (this.g0) {
            jq7.e().n(this, jq7.r4);
            d24 d24Var = this.V;
            if (d24Var != null) {
                this.e.removeView(d24Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.g0) {
            u0(false);
            tcb tcbVar = this.U;
            if (tcbVar != null) {
                tcbVar.f();
            }
            jk8 jk8Var = this.f0;
            if (jk8Var != null) {
                jk8Var.setEmojiButtonVisibility(false);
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
        k00 k00Var;
        super.onThemeColorsChanged();
        try {
            tve tveVar = this.c;
            if (tveVar != null) {
                for (int i2 = 0; i2 < tveVar.getChildCount(); i2++) {
                    View childAt = tveVar.getChildAt(i2);
                    z89 W = tveVar.W(childAt);
                    if (W != null && (((i = W.f) == 4 || i == 5) && (childAt instanceof jk8) && (k00Var = ((jk8) childAt).d) != null)) {
                        k00Var.setTextColor(eve.q1(k00Var.isEnabled() ? 1.0f : 0.6f, getThemedColor(eve.A6)));
                    }
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void p0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new zm1(this, f, (byte) 7));
        ofFloat.addListener(new ck8(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(kb.w);
        ofFloat.start();
    }

    public final boolean r0(boolean z) {
        fec fecVar = this.D0;
        boolean z2 = fecVar instanceof efc;
        CharSequence[] charSequenceArr = this.w;
        boolean z3 = false;
        if (z2) {
            u1d u1dVar = ((efc) fecVar).todo;
            int i = 0;
            for (int i2 = 0; i2 < Math.min(this.H, charSequenceArr.length); i2++) {
                if (!TextUtils.isEmpty(charSequenceArr[i2])) {
                    i++;
                }
            }
            boolean z4 = (this.M || TextUtils.equals(u1dVar.title.text, s62.n0(this.I))) && i == u1dVar.list.size();
            if (z4) {
                for (int i3 = 0; i3 < i; i3++) {
                    if (!TextUtils.equals(charSequenceArr[i3].toString(), u1dVar.list.get(i3).title.text)) {
                        break;
                    }
                }
            }
            z3 = z4;
        } else {
            boolean isEmpty = TextUtils.isEmpty(s62.n0(this.I));
            if (isEmpty) {
                for (int i4 = 0; i4 < this.H && (isEmpty = TextUtils.isEmpty(s62.n0(charSequenceArr[i4]))); i4++) {
                }
            }
            z3 = isEmpty;
        }
        if (z && !z3) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            boolean z5 = this.h0;
            String M0 = md6.M0(z5 ? 2131752510 : 2131752516, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.M0(z5 ? 2131752511 : 2131752517, null);
            alertDialog$Builder.j(md6.M0(2131747112, null), new ws7(this, (byte) 19));
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
            showDialog(bfVar);
        }
        return z3;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s0() {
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
                if (!TextUtils.isEmpty(s62.n0(charSequenceArr[i4])) && zArr[i4]) {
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
            i2 = jq7.d4;
            i3 = 100;
        }
        if ((TextUtils.isEmpty(s62.n0(this.J)) || this.J.length() <= 200) && !TextUtils.isEmpty(s62.n0(this.I)) && this.I.length() <= i2) {
            int i5 = 0;
            int i6 = 0;
            while (true) {
                if (i5 >= charSequenceArr.length) {
                    break;
                }
                if (!TextUtils.isEmpty(s62.n0(charSequenceArr[i5]))) {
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

    public final void t0() {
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

    public final void u0(boolean z) {
        if (this.g0) {
            byte b = 1;
            if (this.T) {
                d24 d24Var = this.V;
                d24Var.T.I0();
                d24Var.M.scrollTo(0, 0);
                d24Var.C(1);
                d24Var.U.g1(0, 0);
                this.V.r(false);
                if (z) {
                    this.V.y();
                }
                this.F0 = false;
                C0(0);
            }
            if (z) {
                d24 d24Var2 = this.V;
                if (d24Var2 == null || d24Var2.getVisibility() != 0) {
                    v0();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.V.getMeasuredHeight());
                ofFloat.addUpdateListener(new bk8(this, b));
                ofFloat.addListener(new ck8(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
            }
        }
    }

    public final void v0() {
        d24 d24Var;
        wy1 emojiButton;
        if (!this.T && (d24Var = this.V) != null && d24Var.getVisibility() != 8) {
            jk8 jk8Var = this.f0;
            if (jk8Var != null && (emojiButton = jk8Var.getEmojiButton()) != null) {
                emojiButton.j(uy1.e, false);
            }
            this.V.setVisibility(8);
        }
        int i = this.Z;
        this.Z = 0;
        if (i != 0) {
            this.W.a();
        }
    }

    public final void w0(jk8 jk8Var, boolean z) {
        if (this.g0 && z) {
            if (this.f0 == jk8Var && this.T && this.F0) {
                t0();
                this.T = false;
            }
            jk8 jk8Var2 = this.f0;
            this.f0 = jk8Var;
            jk8Var.setEmojiButtonVisibility(true);
            wy1 emojiButton = jk8Var.getEmojiButton();
            uy1 uy1Var = uy1.e;
            emojiButton.j(uy1Var, false);
            tve tveVar = this.c;
            View I = tveVar.I(jk8Var);
            z89 W = I == null ? null : tveVar.W(I);
            tcb tcbVar = this.U;
            if (tcbVar != null) {
                tcbVar.f();
                tcb tcbVar2 = this.U;
                if (tcbVar2 != null && W != null) {
                    View view = W.a;
                    if ((view instanceof jk8) && tcbVar2.getDelegate() != view) {
                        this.U.setDelegate((jk8) view);
                    }
                }
            }
            if (jk8Var2 == null || jk8Var2 == jk8Var) {
                return;
            }
            if (this.T) {
                t0();
                u0(false);
                y0();
            }
            jk8Var2.setEmojiButtonVisibility(false);
            jk8Var2.getEmojiButton().j(uy1Var, false);
        }
    }

    public final void x0(jk8 jk8Var) {
        this.f0 = jk8Var;
        if (!this.T) {
            C0(1);
        } else {
            t0();
            y0();
        }
    }

    public final void y0() {
        this.W.e = true;
        EditTextBoldCursor editField = this.f0.getEditField();
        editField.requestFocus();
        pm.J3(editField);
        C0(pm.D ? 0 : 2);
        if (pm.D || this.c0 || pm.E || pm.S1()) {
            return;
        }
        this.X = true;
        ci6 ci6Var = this.C0;
        pm.r(ci6Var);
        pm.i3(ci6Var, 100L);
    }

    public final void z0(fec fecVar, boolean z) {
        A0(fecVar, z, -1);
    }
}
