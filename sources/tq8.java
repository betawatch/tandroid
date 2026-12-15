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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class tq8 extends e implements qv7, owa {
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
    public hpb R;
    public p54 S;
    public g46 T;
    public boolean U;
    public boolean V;
    public int W;
    public int X;
    public int Y;
    public boolean Z;
    public t7 a;
    public int a0;
    public rq8 b;
    public boolean b0;
    public wyb c;
    public wq8 c0;
    public qb6 d;
    public final boolean d0;
    public rz0 e;
    public final boolean e0;
    public final gw1 f;
    public sq8 f0;
    public boolean g0;
    public ym5 h;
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
    public final jd7 z0;

    public tq8(gw1 gw1Var) {
        super(null);
        this.E = 1;
        this.H = true;
        this.I = false;
        this.K = true;
        this.P = bm.M(3.0f);
        this.h0 = -1;
        this.z0 = new jd7(this, (byte) 9);
        this.e0 = true;
        int f = getMessagesController().n4.G3.f();
        this.n = f;
        this.w = new CharSequence[f];
        this.x = new boolean[f];
        this.f = gw1Var;
        this.d0 = ilc.h(k5.a(this.currentAccount).a).p();
        this.M = false;
        this.O = (byte) 2;
    }

    @Override // owa
    public final void M(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (this.d0) {
            if (i > bm.M(50.0f) && this.Z && !bm.E && !bm.R1()) {
                if (z) {
                    this.Y = i;
                    oj7.d1().edit().putInt("kbd_height_land3", this.Y).commit();
                } else {
                    this.X = i;
                    oj7.d1().edit().putInt("kbd_height", this.X).commit();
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
                        j0(z4 ? -bm.M(120.0f) : bm.M(120.0f));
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
            wq8 wq8Var = this.c0;
            if (wq8Var != null) {
                z2 = wq8Var.getEditField().isFocused() && this.T.c() && i > 0;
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
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.c6));
        hashSet.add(Integer.valueOf(gyb.t6));
        hashSet.add(Integer.valueOf(gyb.Ei));
        hashSet.add(Integer.valueOf(gyb.B6));
        hashSet.add(Integer.valueOf(gyb.u6));
        hashSet.add(Integer.valueOf(gyb.F6));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        String upperCase;
        izb.h(gyb.X5, getResourceProvider(), this.actionBar);
        a aVar = this.actionBar;
        int i = gyb.A6;
        izb.l(aVar, 1, i, getResourceProvider());
        izb.b(this.actionBar, i, getResourceProvider(), true);
        izb.l(this.actionBar, 3, gyb.t8, getResourceProvider());
        byte b = 5;
        izb.l(this.actionBar, 5, i, getResourceProvider());
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        cyb cybVar = null;
        boolean z = this.e0;
        if (z) {
            this.actionBar.setTitle(ki6.M0(this.J ? 2131743662 : 2131743630, null));
        } else {
            a aVar2 = this.actionBar;
            if (this.O == 1) {
                aVar2.setTitle(ki6.M0(2131747975, null));
            } else {
                aVar2.setTitle(ki6.M0(2131747976, null));
            }
        }
        ir5 ir5Var = this.parentLayout;
        if (ir5Var != null && ((ActionBarLayout) ir5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new lq8(this));
        s6 x = this.actionBar.x();
        if (z) {
            upperCase = ki6.M0(this.J ? 2131743663 : 2131743631, null);
        } else {
            upperCase = ki6.M0(2131751712, null).toUpperCase();
        }
        this.a = x.d(1, upperCase);
        this.b = new rq8(this, context);
        byte b2 = 4;
        rz0 rz0Var = new rz0(this, context, b2);
        this.e = rz0Var;
        rz0Var.setDelegate(this);
        rz0 rz0Var2 = this.e;
        this.fragmentView = rz0Var2;
        izb.h(gyb.U6, null, rz0Var2);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        this.c = new wyb(context, cybVar, (byte) 10);
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.c.setItemAnimator(ve3Var);
        this.c.setVerticalScrollBarEnabled(false);
        ((ve3) this.c.getItemAnimator()).C = false;
        qb6 qb6Var = new qb6(1, false);
        this.d = qb6Var;
        this.c.setLayoutManager(qb6Var);
        new b16(new z20(this, b)).h(this.c);
        frameLayout.addView(this.c, l3f.e(-1, -1, 51));
        this.c.setAdapter(this.b);
        this.c.setOnItemClickListener(new al4(this, (byte) 21));
        this.c.setOnScrollListener(new cp7(this, b2));
        ym5 ym5Var = new ym5(context, 4);
        this.h = ym5Var;
        ym5Var.setText(ki6.M0(2131746797, null));
        this.h.setAlpha(0.0f);
        this.h.setVisibility(4);
        frameLayout.addView(this.h, l3f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        if (this.d0) {
            uv7.e().b(this, uv7.n4);
            hpb hpbVar = new hpb(context, this.currentAccount, null, this.resourceProvider);
            this.R = hpbVar;
            hpbVar.E = true;
            hpbVar.F = true;
            hpbVar.setHorizontalPadding(bm.M(24.0f));
            frameLayout.addView(this.R, l3f.e(-2, uv7.p2, 51));
        }
        this.T = new g46(this.e, false, null);
        l0();
        return this.fragmentView;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.n4) {
            p54 p54Var = this.S;
            if (p54Var != null) {
                p54Var.Q.m1();
            }
            wq8 wq8Var = this.c0;
            if (wq8Var != null) {
                int currentTextColor = wq8Var.getEditField().getCurrentTextColor();
                this.c0.getEditField().setTextColor(-1);
                this.c0.getEditField().setTextColor(currentTextColor);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hideKeyboardOnShow() {
        return this.h0 < 0;
    }

    public final void i0() {
        int i;
        hpb hpbVar = this.R;
        if (hpbVar != null) {
            hpbVar.setDelegate(null);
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
    public final boolean isLightStatusBar() {
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            int v0 = gyb.v0(null, gyb.X5, false);
            if (this.actionBar.C()) {
                v0 = gyb.v0(null, gyb.q8, false);
            }
            if (hp2.h(v0) > 0.699999988079071d) {
                return true;
            }
        }
        return false;
    }

    public final void j0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new yn1(this, f, (byte) 6));
        ofFloat.addListener(new mq8(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(kb.w);
        ofFloat.start();
    }

    public final boolean k0(boolean z) {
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
            boolean z4 = (this.J || TextUtils.equals(todoList.title.text, v82.n0(this.F))) && i == todoList.list.size();
            if (z4) {
                for (int i3 = 0; i3 < i; i3++) {
                    if (!TextUtils.equals(charSequenceArr[i3].toString(), todoList.list.get(i3).title.text)) {
                        break;
                    }
                }
            }
            z3 = z4;
        } else {
            boolean isEmpty = TextUtils.isEmpty(v82.n0(this.F));
            if (isEmpty) {
                for (int i4 = 0; i4 < this.E && (isEmpty = TextUtils.isEmpty(v82.n0(charSequenceArr[i4]))); i4++) {
                }
            }
            z3 = isEmpty;
        }
        if (z && !z3) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            boolean z5 = this.e0;
            String M0 = ki6.M0(z5 ? 2131752542 : 2131752548, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = ki6.M0(z5 ? 2131752543 : 2131752549, null);
            alertDialog$Builder.j(ki6.M0(2131747222, null), new a88((Object) this, (byte) 9));
            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
            showDialog(deVar);
        }
        return z3;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l0() {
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
                if (!TextUtils.isEmpty(v82.n0(charSequenceArr[i4])) && zArr[i4]) {
                    i++;
                }
                i4++;
            }
        } else {
            i = 0;
        }
        boolean z3 = this.e0;
        if (z3) {
            i2 = getMessagesController().n4.Q2.f();
            i3 = getMessagesController().n4.R2.f();
        } else {
            i2 = uv7.d4;
            i3 = 100;
        }
        if ((TextUtils.isEmpty(v82.n0(this.G)) || this.G.length() <= 200) && !TextUtils.isEmpty(v82.n0(this.F)) && this.F.length() <= i2) {
            int i5 = 0;
            int i6 = 0;
            while (true) {
                if (i5 >= charSequenceArr.length) {
                    break;
                }
                if (!TextUtils.isEmpty(v82.n0(charSequenceArr[i5]))) {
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

    public final void m0() {
        if (this.C0) {
            this.S.r(false);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
            layoutParams.height -= bm.M(120.0f);
            this.S.setLayoutParams(layoutParams);
            this.W = layoutParams.height;
            this.B0 = this.C0;
            this.C0 = false;
            j0(-bm.M(120.0f));
        }
    }

    public final void n0(boolean z) {
        if (this.d0) {
            byte b = 1;
            if (this.Q) {
                p54 p54Var = this.S;
                p54Var.Q.H0();
                p54Var.J.scrollTo(0, 0);
                p54Var.D(1);
                p54Var.R.g1(0, 0);
                this.S.r(false);
                if (z) {
                    this.S.z();
                }
                this.C0 = false;
                v0(0);
            }
            if (z) {
                p54 p54Var2 = this.S;
                if (p54Var2 == null || p54Var2.getVisibility() != 0) {
                    o0();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.S.getMeasuredHeight());
                ofFloat.addUpdateListener(new kq8(this, b));
                ofFloat.addListener(new mq8(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
            }
        }
    }

    public final void o0() {
        p54 p54Var;
        p02 emojiButton;
        if (!this.Q && (p54Var = this.S) != null && p54Var.getVisibility() != 8) {
            wq8 wq8Var = this.c0;
            if (wq8Var != null && (emojiButton = wq8Var.getEmojiButton()) != null) {
                emojiButton.j(n02.e, false);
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
            return k0(z);
        }
        if (!z) {
            return false;
        }
        n0(true);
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
            if (RecyclerView.T(view) == this.h0) {
                break;
            } else {
                i++;
            }
        }
        if (view instanceof wq8) {
            bm.g3(new l(((wq8) view).getTextView(), (byte) 5), 300L);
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
            uv7.e().n(this, uv7.n4);
            p54 p54Var = this.S;
            if (p54Var != null) {
                this.e.removeView(p54Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.d0) {
            n0(false);
            hpb hpbVar = this.R;
            if (hpbVar != null) {
                hpbVar.f();
            }
            wq8 wq8Var = this.c0;
            if (wq8Var != null) {
                wq8Var.setEmojiButtonVisibility(false);
                this.c0.getTextView().clearFocus();
                bm.w1(this.c0.getEditField());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        rq8 rq8Var = this.b;
        if (rq8Var != null) {
            rq8Var.f();
        }
        bm.Y2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int i;
        a00 a00Var;
        super.onThemeColorsChanged();
        try {
            wyb wybVar = this.c;
            if (wybVar != null) {
                for (int i2 = 0; i2 < wybVar.getChildCount(); i2++) {
                    View childAt = wybVar.getChildAt(i2);
                    hh9 V = wybVar.V(childAt);
                    if (V != null && (((i = V.f) == 4 || i == 5) && (childAt instanceof wq8) && (a00Var = ((wq8) childAt).d) != null)) {
                        a00Var.setTextColor(gyb.p1(a00Var.isEnabled() ? 1.0f : 0.6f, getThemedColor(gyb.A6)));
                    }
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void p0(wq8 wq8Var, boolean z) {
        if (this.d0 && z) {
            if (this.c0 == wq8Var && this.Q && this.C0) {
                m0();
                this.Q = false;
            }
            wq8 wq8Var2 = this.c0;
            this.c0 = wq8Var;
            wq8Var.setEmojiButtonVisibility(true);
            p02 emojiButton = wq8Var.getEmojiButton();
            n02 n02Var = n02.e;
            emojiButton.j(n02Var, false);
            wyb wybVar = this.c;
            View H = wybVar.H(wq8Var);
            hh9 V = H == null ? null : wybVar.V(H);
            hpb hpbVar = this.R;
            if (hpbVar != null) {
                hpbVar.f();
                hpb hpbVar2 = this.R;
                if (hpbVar2 != null && V != null) {
                    View view = V.a;
                    if ((view instanceof wq8) && hpbVar2.getDelegate() != view) {
                        this.R.setDelegate((wq8) view);
                    }
                }
            }
            if (wq8Var2 == null || wq8Var2 == wq8Var) {
                return;
            }
            if (this.Q) {
                m0();
                n0(false);
                r0();
            }
            wq8Var2.setEmojiButtonVisibility(false);
            wq8Var2.getEmojiButton().j(n02Var, false);
        }
    }

    public final void q0(wq8 wq8Var) {
        this.c0 = wq8Var;
        if (!this.Q) {
            v0(1);
        } else {
            m0();
            r0();
        }
    }

    public final void r0() {
        this.T.e = true;
        EditTextBoldCursor editField = this.c0.getEditField();
        editField.requestFocus();
        bm.H3(editField);
        v0(bm.D ? 0 : 2);
        if (bm.D || this.Z || bm.E || bm.R1()) {
            return;
        }
        this.U = true;
        jd7 jd7Var = this.z0;
        bm.r(jd7Var);
        bm.g3(jd7Var, 100L);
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
            CharSequence m = ry3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
            this.F = m;
            Spannable E5 = db7.E5(m, tL_messageMediaToDo.todo.title.entities, textPaint.getFontMetricsInt(), false);
            this.F = E5;
            db7.b(E5, tL_messageMediaToDo.todo.title.entities, false, false, false, false, 0);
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
                CharSequence m2 = ry3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0);
                charSequenceArr[i3] = m2;
                Spannable E52 = db7.E5(m2, tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                charSequenceArr[i3] = E52;
                db7.b(E52, tL_textWithEntities.entities, false, false, false, false, 0);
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
        if (view instanceof wq8) {
            wq8 wq8Var = (wq8) view;
            int i3 = this.j0;
            boolean z = this.e0;
            if (i == i3) {
                i2 = z ? getMessagesController().n4.Q2.f() : uv7.d4;
                CharSequence charSequence = this.F;
                length = i2 - (charSequence != null ? charSequence.length() : 0);
            } else if (i == this.k0) {
                Editable editable = this.G;
                int length2 = editable != null ? editable.length() : 0;
                i2 = uv7.d3;
                length = 200 - length2;
            } else {
                int i4 = this.o0;
                if (i < i4 || i >= this.E + i4) {
                    return;
                }
                int i5 = i - i4;
                int f = z ? getMessagesController().n4.R2.f() : 100;
                CharSequence charSequence2 = this.w[i5];
                length = f - (charSequence2 != null ? charSequence2.length() : 0);
                i2 = f;
            }
            float f2 = i2;
            if (length > f2 - (0.7f * f2)) {
                wq8Var.setText2("");
                return;
            }
            wq8Var.setText2(String.format("%d", Integer.valueOf(length)));
            yva textView2 = wq8Var.getTextView2();
            int i6 = length < 0 ? gyb.j7 : gyb.u6;
            izb.W(textView2, i6, null);
            textView2.setTag(Integer.valueOf(i6));
        }
    }

    public final void v0(int i) {
        wq8 wq8Var;
        if (this.d0) {
            byte b = 0;
            byte b2 = 1;
            if (i != 1) {
                p02 emojiButton = this.c0.getEmojiButton();
                if (emojiButton != null) {
                    emojiButton.j(n02.e, true);
                }
                p54 p54Var = this.S;
                if (p54Var != null) {
                    this.Q = false;
                    this.C0 = false;
                    if (bm.D || bm.E) {
                        p54Var.setVisibility(8);
                    }
                }
                if (i == 0) {
                    this.W = 0;
                }
                this.T.a();
                this.e.requestLayout();
                return;
            }
            p54 p54Var2 = this.S;
            boolean z = p54Var2 != null && p54Var2.getVisibility() == 0;
            p54 p54Var3 = this.S;
            if (p54Var3 != null && p54Var3.d1 != ilc.t0) {
                this.e.removeView(p54Var3);
                p54Var3 = null;
                this.S = null;
            }
            if (p54Var3 == null) {
                p54 p54Var4 = new p54(null, true, false, false, getParentActivity(), true, null, null, true, this.resourceProvider, false, false);
                this.S = p54Var4;
                p54Var4.x2 = false;
                p54Var4.V0 = false;
                p54Var4.setVisibility(8);
                if (bm.R1()) {
                    this.S.setForseMultiwindowLayout(true);
                }
                this.S.setDelegate(new nq8(this));
                this.e.addView(this.S);
            }
            this.S.setVisibility(0);
            this.Q = true;
            p54 p54Var5 = this.S;
            if (this.X <= 0) {
                if (bm.R1()) {
                    this.X = bm.M(150.0f);
                } else {
                    this.X = oj7.d1().getInt("kbd_height", bm.M(200.0f));
                }
            }
            int i2 = this.Y;
            if (i2 <= 0) {
                if (bm.R1()) {
                    i2 = bm.M(150.0f);
                    this.Y = i2;
                } else {
                    i2 = oj7.d1().getInt("kbd_height_land3", bm.M(200.0f));
                    this.Y = i2;
                }
            }
            Point point = bm.q;
            if (point.x <= point.y) {
                i2 = this.X;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) p54Var5.getLayoutParams();
            layoutParams.height = i2;
            p54Var5.setLayoutParams(layoutParams);
            if (!bm.E && !bm.R1() && (wq8Var = this.c0) != null) {
                bm.w1(wq8Var.getEditField());
            }
            this.W = i2;
            this.T.a();
            this.e.requestLayout();
            p02 emojiButton2 = this.c0.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(n02.d, true);
            }
            if (z || this.Z) {
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.W, 0.0f);
            ofFloat.addUpdateListener(new kq8(this, b));
            ofFloat.addListener(new mq8(this, b2));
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
