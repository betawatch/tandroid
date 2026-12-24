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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class js8 extends e implements tw7, nya {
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
    public nrb R;
    public n54 S;
    public r46 T;
    public boolean U;
    public boolean V;
    public int W;
    public int X;
    public int Y;
    public boolean Z;
    public t7 a;
    public int a0;
    public hs8 b;
    public boolean b0;
    public f1c c;
    public ms8 c0;
    public cc6 d;
    public final boolean d0;
    public nz0 e;
    public final boolean e0;
    public final zv1 f;
    public is8 f0;
    public boolean g0;
    public jn5 h;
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
    public final ke7 z0;

    public js8(zv1 zv1Var) {
        super(null);
        this.E = 1;
        this.H = true;
        this.I = false;
        this.K = true;
        this.P = bm.M(3.0f);
        this.h0 = -1;
        this.z0 = new ke7(this, (byte) 9);
        this.e0 = true;
        int f = getMessagesController().n4.M3.f();
        this.n = f;
        this.w = new CharSequence[f];
        this.x = new boolean[f];
        this.f = zv1Var;
        this.d0 = znc.h(k5.a(this.currentAccount).a).p();
        this.M = false;
        this.O = (byte) 2;
    }

    @Override // nya
    public final void L(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (this.d0) {
            if (i > bm.M(50.0f) && this.Z && !bm.E && !bm.S1()) {
                if (z) {
                    this.Y = i;
                    pk7.d1().edit().putInt("kbd_height_land3", this.Y).commit();
                } else {
                    this.X = i;
                    pk7.d1().edit().putInt("kbd_height", this.X).commit();
                }
            }
            if (this.Q) {
                int i2 = z ? this.Y : this.X;
                if (this.C0) {
                    i2 += bm.M(120.0f);
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
                int i3 = layoutParams.width;
                int i4 = bm.q.x;
                if (i3 != i4 || layoutParams.height != i2 || this.B0 != this.C0) {
                    layoutParams.width = i4;
                    layoutParams.height = i2;
                    this.S.setLayoutParams(layoutParams);
                    this.W = layoutParams.height;
                    this.T.a();
                    this.e.requestLayout();
                    boolean z4 = this.B0;
                    if (z4 != this.C0) {
                        i0(z4 ? -bm.M(120.0f) : bm.M(120.0f));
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
            ms8 ms8Var = this.c0;
            if (ms8Var != null) {
                z2 = ms8Var.getEditField().isFocused() && this.T.c() && i > 0;
                this.Z = z2;
            } else {
                this.Z = false;
                z2 = false;
            }
            if (z2 && this.Q) {
                v0(0);
            }
            if (this.W != 0 && !(z3 = this.Z) && z3 != z5 && !this.Q) {
                this.W = 0;
                this.T.a();
                this.e.requestLayout();
            }
            if (this.Z && this.U) {
                this.U = false;
                bm.r(this.z0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.Ei));
        hashSet.add(Integer.valueOf(p0c.B6));
        hashSet.add(Integer.valueOf(p0c.u6));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        String upperCase;
        r1c.h(p0c.X5, getResourceProvider(), this.actionBar);
        a aVar = this.actionBar;
        int i = p0c.A6;
        r1c.l(aVar, 1, i, getResourceProvider());
        r1c.b(this.actionBar, i, getResourceProvider(), true);
        r1c.l(this.actionBar, 3, p0c.t8, getResourceProvider());
        byte b = 5;
        r1c.l(this.actionBar, 5, i, getResourceProvider());
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        k0c k0cVar = null;
        boolean z = this.e0;
        if (z) {
            this.actionBar.setTitle(wi6.M0(this.J ? 2131743581 : 2131743549, null));
        } else {
            a aVar2 = this.actionBar;
            if (this.O == 1) {
                aVar2.setTitle(wi6.M0(2131747926, null));
            } else {
                aVar2.setTitle(wi6.M0(2131747927, null));
            }
        }
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && ((ActionBarLayout) tr5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new bs8(this));
        s6 w = this.actionBar.w();
        if (z) {
            upperCase = wi6.M0(this.J ? 2131743582 : 2131743550, null);
        } else {
            upperCase = wi6.M0(2131751709, null).toUpperCase();
        }
        this.a = w.d(1, upperCase);
        this.b = new hs8(this, context);
        byte b2 = 4;
        nz0 nz0Var = new nz0(this, context, b2);
        this.e = nz0Var;
        nz0Var.setDelegate(this);
        nz0 nz0Var2 = this.e;
        this.fragmentView = nz0Var2;
        r1c.h(p0c.U6, null, nz0Var2);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        this.c = new f1c(context, k0cVar, (byte) 10);
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(a73.h);
        qe3Var.n(350L);
        this.c.setItemAnimator(qe3Var);
        this.c.setVerticalScrollBarEnabled(false);
        ((qe3) this.c.getItemAnimator()).C = false;
        cc6 cc6Var = new cc6(1, false);
        this.d = cc6Var;
        this.c.setLayoutManager(cc6Var);
        new m16(new z20(this, b)).h(this.c);
        frameLayout.addView(this.c, o6f.e(-1, -1, 51));
        this.c.setAdapter(this.b);
        this.c.setOnItemClickListener(new wk4(this, (byte) 21));
        this.c.setOnScrollListener(new eq7(this, b2));
        jn5 jn5Var = new jn5(context, 4);
        this.h = jn5Var;
        jn5Var.setText(wi6.M0(2131746747, null));
        this.h.setAlpha(0.0f);
        this.h.setVisibility(4);
        frameLayout.addView(this.h, o6f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        if (this.d0) {
            xw7.e().b(this, xw7.q4);
            nrb nrbVar = new nrb(context, this.currentAccount, null, this.resourceProvider);
            this.R = nrbVar;
            nrbVar.E = true;
            nrbVar.F = true;
            nrbVar.setHorizontalPadding(bm.M(24.0f));
            frameLayout.addView(this.R, o6f.e(-2, xw7.p2, 51));
        }
        this.T = new r46(this.e, false, null);
        k0();
        return this.fragmentView;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.q4) {
            n54 n54Var = this.S;
            if (n54Var != null) {
                n54Var.Q.n1();
            }
            ms8 ms8Var = this.c0;
            if (ms8Var != null) {
                int currentTextColor = ms8Var.getEditField().getCurrentTextColor();
                this.c0.getEditField().setTextColor(-1);
                this.c0.getEditField().setTextColor(currentTextColor);
            }
        }
    }

    public final void h0() {
        int i;
        nrb nrbVar = this.R;
        if (nrbVar != null) {
            nrbVar.setDelegate(null);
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
        w0();
        this.g0 = false;
        this.h0 = (this.o0 + this.E) - 1;
        this.b.g(this.q0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hideKeyboardOnShow() {
        return this.h0 < 0;
    }

    public final void i0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new un1(this, f, (byte) 6));
        ofFloat.addListener(new cs8(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(kb.w);
        ofFloat.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            int v0 = p0c.v0(null, p0c.X5, false);
            if (this.actionBar.C()) {
                v0 = p0c.v0(null, p0c.q8, false);
            }
            if (fp2.h(v0) > 0.699999988079071d) {
                return true;
            }
        }
        return false;
    }

    public final boolean j0(boolean z) {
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
            boolean z4 = (this.J || TextUtils.equals(todoList.title.text, q82.m0(this.F))) && i == todoList.list.size();
            if (z4) {
                for (int i3 = 0; i3 < i; i3++) {
                    if (!TextUtils.equals(charSequenceArr[i3].toString(), todoList.list.get(i3).title.text)) {
                        break;
                    }
                }
            }
            z3 = z4;
        } else {
            boolean isEmpty = TextUtils.isEmpty(q82.m0(this.F));
            if (isEmpty) {
                for (int i4 = 0; i4 < this.E && (isEmpty = TextUtils.isEmpty(q82.m0(charSequenceArr[i4]))); i4++) {
                }
            }
            z3 = isEmpty;
        }
        if (z && !z3) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            boolean z5 = this.e0;
            String M0 = wi6.M0(z5 ? 2131752542 : 2131752548, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = wi6.M0(z5 ? 2131752543 : 2131752549, null);
            alertDialog$Builder.j(wi6.M0(2131747173, null), new e78(this, (byte) 12));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            showDialog(deVar);
        }
        return z3;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k0() {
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
                if (!TextUtils.isEmpty(q82.m0(charSequenceArr[i4])) && zArr[i4]) {
                    i++;
                }
                i4++;
            }
        } else {
            i = 0;
        }
        boolean z3 = this.e0;
        if (z3) {
            i2 = getMessagesController().n4.W2.f();
            i3 = getMessagesController().n4.X2.f();
        } else {
            i2 = xw7.d4;
            i3 = 100;
        }
        if ((TextUtils.isEmpty(q82.m0(this.G)) || this.G.length() <= 200) && !TextUtils.isEmpty(q82.m0(this.F)) && this.F.length() <= i2) {
            int i5 = 0;
            int i6 = 0;
            while (true) {
                if (i5 >= charSequenceArr.length) {
                    break;
                }
                if (!TextUtils.isEmpty(q82.m0(charSequenceArr[i5]))) {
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

    public final void l0() {
        if (this.C0) {
            this.S.r(false);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
            layoutParams.height -= bm.M(120.0f);
            this.S.setLayoutParams(layoutParams);
            this.W = layoutParams.height;
            this.B0 = this.C0;
            this.C0 = false;
            i0(-bm.M(120.0f));
        }
    }

    public final void m0(boolean z) {
        if (this.d0) {
            byte b = 1;
            if (this.Q) {
                n54 n54Var = this.S;
                n54Var.Q.I0();
                n54Var.J.scrollTo(0, 0);
                n54Var.D(1);
                n54Var.R.g1(0, 0);
                this.S.r(false);
                if (z) {
                    this.S.z();
                }
                this.C0 = false;
                v0(0);
            }
            if (z) {
                n54 n54Var2 = this.S;
                if (n54Var2 == null || n54Var2.getVisibility() != 0) {
                    n0();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.S.getMeasuredHeight());
                ofFloat.addUpdateListener(new as8(this, b));
                ofFloat.addListener(new cs8(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
            }
        }
    }

    public final void n0() {
        n54 n54Var;
        i02 emojiButton;
        if (!this.Q && (n54Var = this.S) != null && n54Var.getVisibility() != 8) {
            ms8 ms8Var = this.c0;
            if (ms8Var != null && (emojiButton = ms8Var.getEmojiButton()) != null) {
                emojiButton.j(g02.e, false);
            }
            this.S.setVisibility(8);
        }
        int i = this.W;
        this.W = 0;
        if (i != 0) {
            this.T.a();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.Q) {
            return j0(z);
        }
        if (!z) {
            return false;
        }
        m0(true);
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
            if (RecyclerView.U(view) == this.h0) {
                break;
            } else {
                i++;
            }
        }
        if (view instanceof ms8) {
            bm.h3(new l(((ms8) view).getTextView(), (byte) 5), 300L);
            this.h0 = -1;
        }
        this.g0 = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        w0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.V = true;
        if (this.d0) {
            xw7.e().n(this, xw7.q4);
            n54 n54Var = this.S;
            if (n54Var != null) {
                this.e.removeView(n54Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.d0) {
            m0(false);
            nrb nrbVar = this.R;
            if (nrbVar != null) {
                nrbVar.f();
            }
            ms8 ms8Var = this.c0;
            if (ms8Var != null) {
                ms8Var.setEmojiButtonVisibility(false);
                this.c0.getTextView().clearFocus();
                bm.x1(this.c0.getEditField());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        hs8 hs8Var = this.b;
        if (hs8Var != null) {
            hs8Var.f();
        }
        bm.Z2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int i;
        b00 b00Var;
        super.onThemeColorsChanged();
        try {
            f1c f1cVar = this.c;
            if (f1cVar != null) {
                for (int i2 = 0; i2 < f1cVar.getChildCount(); i2++) {
                    View childAt = f1cVar.getChildAt(i2);
                    cj9 W = f1cVar.W(childAt);
                    if (W != null && (((i = W.f) == 4 || i == 5) && (childAt instanceof ms8) && (b00Var = ((ms8) childAt).d) != null)) {
                        b00Var.setTextColor(p0c.p1(b00Var.isEnabled() ? 1.0f : 0.6f, getThemedColor(p0c.A6)));
                    }
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void p0(ms8 ms8Var, boolean z) {
        if (this.d0 && z) {
            if (this.c0 == ms8Var && this.Q && this.C0) {
                l0();
                this.Q = false;
            }
            ms8 ms8Var2 = this.c0;
            this.c0 = ms8Var;
            ms8Var.setEmojiButtonVisibility(true);
            i02 emojiButton = ms8Var.getEmojiButton();
            g02 g02Var = g02.e;
            emojiButton.j(g02Var, false);
            f1c f1cVar = this.c;
            View I = f1cVar.I(ms8Var);
            cj9 W = I == null ? null : f1cVar.W(I);
            nrb nrbVar = this.R;
            if (nrbVar != null) {
                nrbVar.f();
                nrb nrbVar2 = this.R;
                if (nrbVar2 != null && W != null) {
                    View view = W.a;
                    if ((view instanceof ms8) && nrbVar2.getDelegate() != view) {
                        this.R.setDelegate((ms8) view);
                    }
                }
            }
            if (ms8Var2 == null || ms8Var2 == ms8Var) {
                return;
            }
            if (this.Q) {
                l0();
                m0(false);
                r0();
            }
            ms8Var2.setEmojiButtonVisibility(false);
            ms8Var2.getEmojiButton().j(g02Var, false);
        }
    }

    public final void q0(ms8 ms8Var) {
        this.c0 = ms8Var;
        if (!this.Q) {
            v0(1);
        } else {
            l0();
            r0();
        }
    }

    public final void r0() {
        this.T.e = true;
        EditTextBoldCursor editField = this.c0.getEditField();
        editField.requestFocus();
        bm.I3(editField);
        v0(bm.D ? 0 : 2);
        if (bm.D || this.Z || bm.E || bm.S1()) {
            return;
        }
        this.U = true;
        ke7 ke7Var = this.z0;
        bm.r(ke7Var);
        bm.h3(ke7Var, 100L);
    }

    public final void s0(TLRPC.MessageMedia messageMedia, boolean z) {
        t0(messageMedia, z, -1);
    }

    public final void t0(TLRPC.MessageMedia messageMedia, boolean z, int i) {
        int i2;
        TLRPC.TodoList todoList;
        this.A0 = messageMedia;
        this.J = z;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(bm.M(16.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_messageMediaToDo.todo.title.text);
            this.F = spannableStringBuilder;
            CharSequence m = sy3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
            this.F = m;
            Spannable M5 = fc7.M5(m, tL_messageMediaToDo.todo.title.entities, textPaint.getFontMetricsInt(), false);
            this.F = M5;
            fc7.b(M5, tL_messageMediaToDo.todo.title.entities, false, false, false, false, 0);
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
                CharSequence m2 = sy3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0);
                charSequenceArr[i3] = m2;
                Spannable M52 = fc7.M5(m2, tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                charSequenceArr[i3] = M52;
                fc7.b(M52, tL_textWithEntities.entities, false, false, false, false, 0);
                this.r[i3] = tL_messageMediaToDo.todo.list.get(i3).id;
                this.s = Math.max(this.s, this.r[i3]);
                i3++;
            }
            this.K = todoList.others_can_complete;
            this.I = todoList.others_can_append;
            if (this.J) {
                this.E = i2 + 1;
                w0();
                this.g0 = true;
                this.h0 = this.o0 + (i < 0 ? this.E - 1 : i);
            }
        }
    }

    public final void u0(int i, View view) {
        int length;
        int i2;
        if (view instanceof ms8) {
            ms8 ms8Var = (ms8) view;
            int i3 = this.j0;
            boolean z = this.e0;
            if (i == i3) {
                i2 = z ? getMessagesController().n4.W2.f() : xw7.d4;
                CharSequence charSequence = this.F;
                length = i2 - (charSequence != null ? charSequence.length() : 0);
            } else if (i == this.k0) {
                Editable editable = this.G;
                int length2 = editable != null ? editable.length() : 0;
                i2 = xw7.d3;
                length = 200 - length2;
            } else {
                int i4 = this.o0;
                if (i < i4 || i >= this.E + i4) {
                    return;
                }
                int i5 = i - i4;
                int f = z ? getMessagesController().n4.X2.f() : 100;
                CharSequence charSequence2 = this.w[i5];
                length = f - (charSequence2 != null ? charSequence2.length() : 0);
                i2 = f;
            }
            float f2 = i2;
            if (length > f2 - (0.7f * f2)) {
                ms8Var.setText2("");
                return;
            }
            ms8Var.setText2(String.format("%d", Integer.valueOf(length)));
            xxa textView2 = ms8Var.getTextView2();
            int i6 = length < 0 ? p0c.j7 : p0c.u6;
            r1c.W(textView2, i6, null);
            textView2.setTag(Integer.valueOf(i6));
        }
    }

    public final void v0(int i) {
        ms8 ms8Var;
        if (this.d0) {
            byte b = 0;
            byte b2 = 1;
            if (i != 1) {
                i02 emojiButton = this.c0.getEmojiButton();
                if (emojiButton != null) {
                    emojiButton.j(g02.e, true);
                }
                n54 n54Var = this.S;
                if (n54Var != null) {
                    this.Q = false;
                    this.C0 = false;
                    if (bm.D || bm.E) {
                        n54Var.setVisibility(8);
                    }
                }
                if (i == 0) {
                    this.W = 0;
                }
                this.T.a();
                this.e.requestLayout();
                return;
            }
            n54 n54Var2 = this.S;
            boolean z = n54Var2 != null && n54Var2.getVisibility() == 0;
            n54 n54Var3 = this.S;
            if (n54Var3 != null && n54Var3.d1 != znc.t0) {
                this.e.removeView(n54Var3);
                n54Var3 = null;
                this.S = null;
            }
            if (n54Var3 == null) {
                n54 n54Var4 = new n54(null, true, false, false, getParentActivity(), true, null, null, true, this.resourceProvider, false, false);
                this.S = n54Var4;
                n54Var4.w2 = false;
                n54Var4.V0 = false;
                n54Var4.setVisibility(8);
                if (bm.S1()) {
                    this.S.setForseMultiwindowLayout(true);
                }
                this.S.setDelegate(new ds8(this));
                this.e.addView(this.S);
            }
            this.S.setVisibility(0);
            this.Q = true;
            n54 n54Var5 = this.S;
            if (this.X <= 0) {
                if (bm.S1()) {
                    this.X = bm.M(150.0f);
                } else {
                    this.X = pk7.d1().getInt("kbd_height", bm.M(200.0f));
                }
            }
            int i2 = this.Y;
            if (i2 <= 0) {
                if (bm.S1()) {
                    i2 = bm.M(150.0f);
                    this.Y = i2;
                } else {
                    i2 = pk7.d1().getInt("kbd_height_land3", bm.M(200.0f));
                    this.Y = i2;
                }
            }
            Point point = bm.q;
            if (point.x <= point.y) {
                i2 = this.X;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) n54Var5.getLayoutParams();
            layoutParams.height = i2;
            n54Var5.setLayoutParams(layoutParams);
            if (!bm.E && !bm.S1() && (ms8Var = this.c0) != null) {
                bm.x1(ms8Var.getEditField());
            }
            this.W = i2;
            this.T.a();
            this.e.requestLayout();
            i02 emojiButton2 = this.c0.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(g02.d, true);
            }
            if (z || this.Z) {
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.W, 0.0f);
            ofFloat.addUpdateListener(new as8(this, b));
            ofFloat.addListener(new cs8(this, b2));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(kb.w);
            ofFloat.start();
        }
    }

    public final void w0() {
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
        if (!bf2.T(chat) || chat.megagroup) {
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
