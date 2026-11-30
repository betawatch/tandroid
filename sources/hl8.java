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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class hl8 extends e implements hq7, qqa {
    public TLRPC.MessageMedia A0;
    public boolean B0;
    public boolean C0;
    public int E;
    public CharSequence F;
    public Editable G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public final byte O;
    public int P;
    public boolean Q;
    public xib R;
    public a34 S;
    public vz5 T;
    public boolean U;
    public boolean V;
    public int W;
    public int X;
    public int Y;
    public boolean Z;
    public r7 a;
    public int a0;
    public fl8 b;
    public boolean b0;
    public nsb c;
    public kl8 c0;
    public e76 d;
    public final boolean d0;
    public jy0 e;
    public final boolean e0;
    public final cv1 f;
    public gl8 f0;
    public boolean g0;
    public oi5 h;
    public int h0;
    public int i0;
    public int j0;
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
    public final wk7 z0;

    public hl8(cv1 cv1Var) {
        super(null);
        this.E = 1;
        this.H = true;
        this.I = false;
        this.K = true;
        this.P = hl.M(3.0f);
        this.h0 = -1;
        this.z0 = new wk7(this, (byte) 8);
        this.e0 = true;
        int f = getMessagesController().l4.G3.f();
        this.n = f;
        this.w = new CharSequence[f];
        this.x = new boolean[f];
        this.f = cv1Var;
        this.d0 = wec.h(k5.a(this.currentAccount).a).p();
        this.M = false;
        this.O = (byte) 2;
    }

    @Override // qqa
    public final void K(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (this.d0) {
            if (i > hl.M(50.0f) && this.Z && !hl.E && !hl.P1()) {
                if (z) {
                    this.Y = i;
                    ef7.d1().edit().putInt("kbd_height_land3", this.Y).commit();
                } else {
                    this.X = i;
                    ef7.d1().edit().putInt("kbd_height", this.X).commit();
                }
            }
            if (this.Q) {
                int i2 = z ? this.Y : this.X;
                if (this.C0) {
                    i2 += hl.M(120.0f);
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
                int i3 = layoutParams.width;
                int i4 = hl.q.x;
                if (i3 != i4 || layoutParams.height != i2 || this.B0 != this.C0) {
                    layoutParams.width = i4;
                    layoutParams.height = i2;
                    this.S.setLayoutParams(layoutParams);
                    this.W = layoutParams.height;
                    this.T.a();
                    this.e.requestLayout();
                    boolean z4 = this.B0;
                    if (z4 != this.C0) {
                        h0(z4 ? -hl.M(120.0f) : hl.M(120.0f));
                    }
                    this.B0 = this.C0;
                }
            }
            if (this.a0 == i && this.b0 == z) {
                return;
            }
            this.a0 = i;
            this.b0 = z;
            boolean z5 = this.Z;
            kl8 kl8Var = this.c0;
            if (kl8Var != null) {
                z2 = kl8Var.getEditField().isFocused() && this.T.c() && i > 0;
                this.Z = z2;
            } else {
                this.Z = false;
                z2 = false;
            }
            if (z2 && this.Q) {
                t0(0);
            }
            if (this.W != 0 && !(z3 = this.Z) && z3 != z5 && !this.Q) {
                this.W = 0;
                this.T.a();
                this.e.requestLayout();
            }
            if (this.Z && this.U) {
                this.U = false;
                hl.r(this.z0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.Mi));
        hashSet.add(Integer.valueOf(xrb.H6));
        hashSet.add(Integer.valueOf(xrb.A6));
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        String upperCase;
        vsb.h(xrb.d6, getResourceProvider(), this.actionBar);
        a aVar = this.actionBar;
        int i = xrb.G6;
        byte b = 1;
        vsb.l(aVar, 1, i, getResourceProvider());
        vsb.b(this.actionBar, i, getResourceProvider(), true);
        vsb.l(this.actionBar, 3, xrb.z8, getResourceProvider());
        byte b2 = 5;
        vsb.l(this.actionBar, 5, i, getResourceProvider());
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        trb trbVar = null;
        boolean z = this.e0;
        if (z) {
            this.actionBar.setTitle(xd6.M0(this.J ? 2131743751 : 2131743719, null));
        } else {
            a aVar2 = this.actionBar;
            if (this.O == 1) {
                aVar2.setTitle(xd6.M0(2131748010, null));
            } else {
                aVar2.setTitle(xd6.M0(2131748011, null));
            }
        }
        zm5 zm5Var = this.parentLayout;
        if (zm5Var != null && ((ActionBarLayout) zm5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new zk8(this));
        r6 t = this.actionBar.t();
        if (z) {
            upperCase = xd6.M0(this.J ? 2131743752 : 2131743720, null);
        } else {
            upperCase = xd6.M0(2131751710, null).toUpperCase();
        }
        this.a = t.e(1, upperCase);
        this.b = new fl8(this, context);
        jy0 jy0Var = new jy0(this, context, (byte) 4);
        this.e = jy0Var;
        jy0Var.setDelegate(this);
        jy0 jy0Var2 = this.e;
        this.fragmentView = jy0Var2;
        vsb.h(xrb.a7, null, jy0Var2);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        this.c = new nsb(context, trbVar, (byte) 10);
        lc3 lc3Var = new lc3();
        lc3Var.m = false;
        lc3Var.C = false;
        lc3Var.o(v43.h);
        lc3Var.n(350L);
        this.c.setItemAnimator(lc3Var);
        this.c.setVerticalScrollBarEnabled(false);
        ((lc3) this.c.getItemAnimator()).C = false;
        e76 e76Var = new e76(1, false);
        this.d = e76Var;
        this.c.setLayoutManager(e76Var);
        new pw5(new r10(this, b2)).h(this.c);
        frameLayout.addView(this.c, rwe.e(-1, -1, 51));
        this.c.setAdapter(this.b);
        this.c.setOnItemClickListener(new di4(this, (byte) 20));
        this.c.setOnScrollListener(new jc8(this, b));
        oi5 oi5Var = new oi5(context, 4);
        this.h = oi5Var;
        oi5Var.setText(xd6.M0(2131746874, null));
        this.h.setAlpha(0.0f);
        this.h.setVisibility(4);
        frameLayout.addView(this.h, rwe.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        if (this.d0) {
            lq7.e().b(this, lq7.l4);
            xib xibVar = new xib(context, this.currentAccount, null, this.resourceProvider);
            this.R = xibVar;
            xibVar.E = true;
            xibVar.F = true;
            xibVar.setHorizontalPadding(hl.M(24.0f));
            frameLayout.addView(this.R, rwe.e(-2, lq7.p2, 51));
        }
        this.T = new vz5(this.e, false, null);
        j0();
        return this.fragmentView;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.l4) {
            a34 a34Var = this.S;
            if (a34Var != null) {
                a34Var.Q.k1();
            }
            kl8 kl8Var = this.c0;
            if (kl8Var != null) {
                int currentTextColor = kl8Var.getEditField().getCurrentTextColor();
                this.c0.getEditField().setTextColor(-1);
                this.c0.getEditField().setTextColor(currentTextColor);
            }
        }
    }

    public final void g0() {
        int i;
        xib xibVar = this.R;
        if (xibVar != null) {
            xibVar.setDelegate(null);
            this.R.f();
        }
        int i2 = this.E;
        this.x[i2] = false;
        int i3 = i2 + 1;
        this.E = i3;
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
        if (this.E == this.w.length) {
            this.b.s(this.p0);
        }
        this.b.i(this.p0);
        u0();
        this.g0 = false;
        this.h0 = (this.o0 + this.E) - 1;
        this.b.g(this.q0);
    }

    public final void h0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new sm1(this, f, (byte) 6));
        ofFloat.addListener(new al8(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(hb.w);
        ofFloat.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hideKeyboardOnShow() {
        return this.h0 < 0;
    }

    public final boolean i0(boolean z) {
        TLRPC.MessageMedia messageMedia = this.A0;
        boolean z2 = messageMedia instanceof TLRPC.TL_messageMediaToDo;
        CharSequence[] charSequenceArr = this.w;
        boolean z3 = false;
        if (z2) {
            TLRPC.TodoList todoList = ((TLRPC.TL_messageMediaToDo) messageMedia).todo;
            int i = 0;
            for (int i2 = 0; i2 < Math.min(this.E, charSequenceArr.length); i2++) {
                if (!TextUtils.isEmpty(charSequenceArr[i2])) {
                    i++;
                }
            }
            boolean z4 = (this.J || TextUtils.equals(todoList.title.text, h72.Y(this.F))) && i == todoList.list.size();
            if (z4) {
                for (int i3 = 0; i3 < i; i3++) {
                    if (!TextUtils.equals(charSequenceArr[i3].toString(), todoList.list.get(i3).title.text)) {
                        break;
                    }
                }
            }
            z3 = z4;
        } else {
            boolean isEmpty = TextUtils.isEmpty(h72.Y(this.F));
            if (isEmpty) {
                for (int i4 = 0; i4 < this.E && (isEmpty = TextUtils.isEmpty(h72.Y(charSequenceArr[i4]))); i4++) {
                }
            }
            z3 = isEmpty;
        }
        if (z && !z3) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            boolean z5 = this.e0;
            String M0 = xd6.M0(z5 ? 2131752540 : 2131752546, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = xd6.M0(z5 ? 2131752541 : 2131752547, null);
            alertDialog$Builder.j(xd6.M0(2131747299, null), new o28((Object) this, (byte) 9));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            showDialog(idVar);
        }
        return z3;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            int w0 = xrb.w0(null, xrb.d6, false);
            if (this.actionBar.y()) {
                w0 = xrb.w0(null, xrb.w8, false);
            }
            if (fn2.h(w0) > 0.699999988079071d) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j0() {
        int i;
        int i2;
        int i3;
        boolean z;
        boolean z2 = this.M;
        CharSequence[] charSequenceArr = this.w;
        if (z2) {
            int i4 = 0;
            i = 0;
            while (true) {
                boolean[] zArr = this.x;
                if (i4 >= zArr.length) {
                    break;
                }
                if (!TextUtils.isEmpty(h72.Y(charSequenceArr[i4])) && zArr[i4]) {
                    i++;
                }
                i4++;
            }
        } else {
            i = 0;
        }
        boolean z3 = this.e0;
        if (z3) {
            i2 = getMessagesController().l4.Q2.f();
            i3 = getMessagesController().l4.R2.f();
        } else {
            i2 = lq7.d4;
            i3 = 100;
        }
        if ((TextUtils.isEmpty(h72.Y(this.G)) || this.G.length() <= 200) && !TextUtils.isEmpty(h72.Y(this.F)) && this.F.length() <= i2) {
            int i5 = 0;
            int i6 = 0;
            while (true) {
                if (i5 >= charSequenceArr.length) {
                    break;
                }
                if (!TextUtils.isEmpty(h72.Y(charSequenceArr[i5]))) {
                    if (charSequenceArr[i5].length() > i3) {
                        i6 = 0;
                        break;
                    }
                    i6++;
                }
                i5++;
            }
            if (i6 >= (z3 ? 1 : 2) && (!this.M || i >= 1)) {
                z = true;
                this.a.setEnabled((this.M && i == 0) || z);
                this.a.setAlpha(z ? 1.0f : 0.5f);
            }
        }
        z = false;
        if (this.M) {
            this.a.setEnabled((this.M && i == 0) || z);
            this.a.setAlpha(z ? 1.0f : 0.5f);
        }
        this.a.setEnabled((this.M && i == 0) || z);
        this.a.setAlpha(z ? 1.0f : 0.5f);
    }

    public final void k0() {
        if (this.C0) {
            this.S.r(false);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
            layoutParams.height -= hl.M(120.0f);
            this.S.setLayoutParams(layoutParams);
            this.W = layoutParams.height;
            this.B0 = this.C0;
            this.C0 = false;
            h0(-hl.M(120.0f));
        }
    }

    public final void l0(boolean z) {
        if (this.d0) {
            byte b = 1;
            if (this.Q) {
                a34 a34Var = this.S;
                a34Var.Q.F0();
                a34Var.J.scrollTo(0, 0);
                a34Var.D(1);
                a34Var.R.g1(0, 0);
                this.S.r(false);
                if (z) {
                    this.S.y();
                }
                this.C0 = false;
                t0(0);
            }
            if (z) {
                a34 a34Var2 = this.S;
                if (a34Var2 == null || a34Var2.getVisibility() != 0) {
                    m0();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.S.getMeasuredHeight());
                ofFloat.addUpdateListener(new yk8(this, b));
                ofFloat.addListener(new al8(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(hb.w);
                ofFloat.start();
            }
        }
    }

    public final void m0() {
        a34 a34Var;
        lz1 emojiButton;
        if (!this.Q && (a34Var = this.S) != null && a34Var.getVisibility() != 8) {
            kl8 kl8Var = this.c0;
            if (kl8Var != null && (emojiButton = kl8Var.getEmojiButton()) != null) {
                emojiButton.j(jz1.e, false);
            }
            this.S.setVisibility(8);
        }
        int i = this.W;
        this.W = 0;
        if (i != 0) {
            this.T.a();
        }
    }

    public final void n0(kl8 kl8Var, boolean z) {
        if (this.d0 && z) {
            if (this.c0 == kl8Var && this.Q && this.C0) {
                k0();
                this.Q = false;
            }
            kl8 kl8Var2 = this.c0;
            this.c0 = kl8Var;
            kl8Var.setEmojiButtonVisibility(true);
            lz1 emojiButton = kl8Var.getEmojiButton();
            jz1 jz1Var = jz1.e;
            emojiButton.j(jz1Var, false);
            nsb nsbVar = this.c;
            View G = nsbVar.G(kl8Var);
            ub9 U = G == null ? null : nsbVar.U(G);
            xib xibVar = this.R;
            if (xibVar != null) {
                xibVar.f();
                xib xibVar2 = this.R;
                if (xibVar2 != null && U != null) {
                    View view = U.a;
                    if ((view instanceof kl8) && xibVar2.getDelegate() != view) {
                        this.R.setDelegate((kl8) view);
                    }
                }
            }
            if (kl8Var2 == null || kl8Var2 == kl8Var) {
                return;
            }
            if (this.Q) {
                k0();
                l0(false);
                p0();
            }
            kl8Var2.setEmojiButtonVisibility(false);
            kl8Var2.getEmojiButton().j(jz1Var, false);
        }
    }

    public final void o0(kl8 kl8Var) {
        this.c0 = kl8Var;
        if (!this.Q) {
            t0(1);
        } else {
            k0();
            p0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.Q) {
            return i0(z);
        }
        if (!z) {
            return false;
        }
        l0(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        View view;
        super.onBecomeFullyVisible();
        if (!this.g0 || this.h0 < 0) {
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
            if (RecyclerView.S(view) == this.h0) {
                break;
            } else {
                i++;
            }
        }
        if (view instanceof kl8) {
            hl.e3(new l(((kl8) view).getTextView(), (byte) 5), 300L);
            this.h0 = -1;
        }
        this.g0 = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        u0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.V = true;
        if (this.d0) {
            lq7.e().n(this, lq7.l4);
            a34 a34Var = this.S;
            if (a34Var != null) {
                this.e.removeView(a34Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.d0) {
            l0(false);
            xib xibVar = this.R;
            if (xibVar != null) {
                xibVar.f();
            }
            kl8 kl8Var = this.c0;
            if (kl8Var != null) {
                kl8Var.setEmojiButtonVisibility(false);
                this.c0.getTextView().clearFocus();
                hl.u1(this.c0.getEditField());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        fl8 fl8Var = this.b;
        if (fl8Var != null) {
            fl8Var.f();
        }
        hl.W2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int i;
        py pyVar;
        super.onThemeColorsChanged();
        try {
            nsb nsbVar = this.c;
            if (nsbVar != null) {
                for (int i2 = 0; i2 < nsbVar.getChildCount(); i2++) {
                    View childAt = nsbVar.getChildAt(i2);
                    ub9 U = nsbVar.U(childAt);
                    if (U != null && (((i = U.f) == 4 || i == 5) && (childAt instanceof kl8) && (pyVar = ((kl8) childAt).d) != null)) {
                        pyVar.setTextColor(xrb.p1(pyVar.isEnabled() ? 1.0f : 0.6f, getThemedColor(xrb.G6)));
                    }
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void p0() {
        this.T.e = true;
        EditTextBoldCursor editField = this.c0.getEditField();
        editField.requestFocus();
        hl.F3(editField);
        t0(hl.D ? 0 : 2);
        if (hl.D || this.Z || hl.E || hl.P1()) {
            return;
        }
        this.U = true;
        wk7 wk7Var = this.z0;
        hl.r(wk7Var);
        hl.e3(wk7Var, 100L);
    }

    public final void q0(TLRPC.MessageMedia messageMedia, boolean z) {
        r0(messageMedia, z, -1);
    }

    public final void r0(TLRPC.MessageMedia messageMedia, boolean z, int i) {
        int i2;
        TLRPC.TodoList todoList;
        this.A0 = messageMedia;
        this.J = z;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(hl.M(16.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_messageMediaToDo.todo.title.text);
            this.F = spannableStringBuilder;
            CharSequence m = bw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
            this.F = m;
            Spannable A5 = a77.A5(m, tL_messageMediaToDo.todo.title.entities, textPaint.getFontMetricsInt(), false);
            this.F = A5;
            a77.b(A5, tL_messageMediaToDo.todo.title.entities, false, false, false, false, 0);
            int size = tL_messageMediaToDo.todo.list.size();
            this.E = size;
            this.y = size;
            this.s = 0;
            this.r = new int[size];
            int i3 = 0;
            while (true) {
                i2 = this.E;
                todoList = tL_messageMediaToDo.todo;
                if (i3 >= i2) {
                    break;
                }
                TLRPC.TL_textWithEntities tL_textWithEntities = todoList.list.get(i3).title;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                CharSequence[] charSequenceArr = this.w;
                charSequenceArr[i3] = spannableStringBuilder2;
                CharSequence m2 = bw3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0);
                charSequenceArr[i3] = m2;
                Spannable A52 = a77.A5(m2, tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                charSequenceArr[i3] = A52;
                a77.b(A52, tL_textWithEntities.entities, false, false, false, false, 0);
                this.r[i3] = tL_messageMediaToDo.todo.list.get(i3).id;
                this.s = Math.max(this.s, this.r[i3]);
                i3++;
            }
            this.K = todoList.others_can_complete;
            this.I = todoList.others_can_append;
            if (this.J) {
                this.E = i2 + 1;
                u0();
                this.g0 = true;
                this.h0 = this.o0 + (i < 0 ? this.E - 1 : i);
            }
        }
    }

    public final void s0(int i, View view) {
        int length;
        int i2;
        if (view instanceof kl8) {
            kl8 kl8Var = (kl8) view;
            int i3 = this.j0;
            boolean z = this.e0;
            if (i == i3) {
                i2 = z ? getMessagesController().l4.Q2.f() : lq7.d4;
                CharSequence charSequence = this.F;
                length = i2 - (charSequence != null ? charSequence.length() : 0);
            } else if (i == this.k0) {
                Editable editable = this.G;
                int length2 = editable != null ? editable.length() : 0;
                i2 = lq7.d3;
                length = 200 - length2;
            } else {
                int i4 = this.o0;
                if (i < i4 || i >= this.E + i4) {
                    return;
                }
                int i5 = i - i4;
                int f = z ? getMessagesController().l4.R2.f() : 100;
                CharSequence charSequence2 = this.w[i5];
                length = f - (charSequence2 != null ? charSequence2.length() : 0);
                i2 = f;
            }
            float f2 = i2;
            if (length > f2 - (0.7f * f2)) {
                kl8Var.setText2("");
                return;
            }
            kl8Var.setText2(String.format("%d", Integer.valueOf(length)));
            xpa textView2 = kl8Var.getTextView2();
            int i6 = length < 0 ? xrb.p7 : xrb.A6;
            vsb.W(textView2, i6, null);
            textView2.setTag(Integer.valueOf(i6));
        }
    }

    public final void t0(int i) {
        kl8 kl8Var;
        if (this.d0) {
            byte b = 0;
            byte b2 = 1;
            if (i != 1) {
                lz1 emojiButton = this.c0.getEmojiButton();
                if (emojiButton != null) {
                    emojiButton.j(jz1.e, true);
                }
                a34 a34Var = this.S;
                if (a34Var != null) {
                    this.Q = false;
                    this.C0 = false;
                    if (hl.D || hl.E) {
                        a34Var.setVisibility(8);
                    }
                }
                if (i == 0) {
                    this.W = 0;
                }
                this.T.a();
                this.e.requestLayout();
                return;
            }
            a34 a34Var2 = this.S;
            boolean z = a34Var2 != null && a34Var2.getVisibility() == 0;
            a34 a34Var3 = this.S;
            if (a34Var3 != null && a34Var3.d1 != wec.t0) {
                this.e.removeView(a34Var3);
                a34Var3 = null;
                this.S = null;
            }
            if (a34Var3 == null) {
                a34 a34Var4 = new a34(null, true, false, false, getParentActivity(), true, null, null, true, this.resourceProvider, false, false);
                this.S = a34Var4;
                a34Var4.x2 = false;
                a34Var4.V0 = false;
                a34Var4.setVisibility(8);
                if (hl.P1()) {
                    this.S.setForseMultiwindowLayout(true);
                }
                this.S.setDelegate(new bl8(this));
                this.e.addView(this.S);
            }
            this.S.setVisibility(0);
            this.Q = true;
            a34 a34Var5 = this.S;
            if (this.X <= 0) {
                if (hl.P1()) {
                    this.X = hl.M(150.0f);
                } else {
                    this.X = ef7.d1().getInt("kbd_height", hl.M(200.0f));
                }
            }
            int i2 = this.Y;
            if (i2 <= 0) {
                if (hl.P1()) {
                    i2 = hl.M(150.0f);
                    this.Y = i2;
                } else {
                    i2 = ef7.d1().getInt("kbd_height_land3", hl.M(200.0f));
                    this.Y = i2;
                }
            }
            Point point = hl.q;
            if (point.x <= point.y) {
                i2 = this.X;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) a34Var5.getLayoutParams();
            layoutParams.height = i2;
            a34Var5.setLayoutParams(layoutParams);
            if (!hl.E && !hl.P1() && (kl8Var = this.c0) != null) {
                hl.u1(kl8Var.getEditField());
            }
            this.W = i2;
            this.T.a();
            this.e.requestLayout();
            lz1 emojiButton2 = this.c0.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(jz1.d, true);
            }
            if (z || this.Z) {
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.W, 0.0f);
            ofFloat.addUpdateListener(new yk8(this, b));
            ofFloat.addListener(new al8(this, b2));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(hb.w);
            ofFloat.start();
        }
    }

    public final void u0() {
        this.i0 = -1;
        this.j0 = -1;
        this.m0 = -1;
        this.n0 = -1;
        this.k0 = -1;
        this.l0 = -1;
        this.o0 = -1;
        this.p0 = -1;
        this.s0 = -1;
        this.t0 = -1;
        this.v0 = -1;
        this.w0 = -1;
        this.u0 = -1;
        this.x0 = -1;
        this.r0 = -1;
        int i = 0;
        this.y0 = 0;
        boolean z = this.e0;
        if (!z || !this.J) {
            this.i0 = 0;
            this.j0 = 1;
            this.m0 = 2;
            this.y0 = 4;
            this.n0 = 3;
            i = 4;
        }
        int i2 = this.E;
        if (i2 != 0) {
            this.o0 = i;
            i += i2;
            this.y0 = i;
        }
        if (i2 != this.w.length) {
            int i3 = i + 1;
            this.y0 = i3;
            this.p0 = i;
            i = i3;
        }
        int i4 = i + 1;
        this.y0 = i4;
        this.q0 = i;
        if (z && this.J) {
            return;
        }
        int i5 = i + 2;
        this.y0 = i5;
        this.r0 = i4;
        if (z) {
            int i6 = i + 3;
            this.y0 = i6;
            this.w0 = i5;
            if (this.K) {
                this.y0 = i + 4;
                this.v0 = i6;
                return;
            }
            return;
        }
        TLRPC.Chat chat = this.f.e;
        if (!gd2.T(chat) || chat.megagroup) {
            int i7 = this.y0;
            this.y0 = i7 + 1;
            this.s0 = i7;
        }
        byte b = this.O;
        if (b != 1) {
            int i8 = this.y0;
            this.y0 = i8 + 1;
            this.t0 = i8;
        }
        if (b == 0) {
            int i9 = this.y0;
            this.y0 = i9 + 1;
            this.u0 = i9;
        }
        int i10 = this.y0;
        int i11 = i10 + 1;
        this.y0 = i11;
        this.x0 = i10;
        if (this.M) {
            this.k0 = i11;
            this.y0 = i10 + 3;
            this.l0 = i10 + 2;
        }
    }
}
