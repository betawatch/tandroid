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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ik8 extends e implements kp7, qpa {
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
    public aib R;
    public t34 S;
    public nz5 T;
    public boolean U;
    public boolean V;
    public int W;
    public int X;
    public int Y;
    public boolean Z;
    public r7 a;
    public int a0;
    public gk8 b;
    public boolean b0;
    public srb c;
    public lk8 c0;
    public v66 d;
    public final boolean d0;
    public iz0 e;
    public final boolean e0;
    public final zv1 f;
    public hk8 f0;
    public boolean g0;
    public fi5 h;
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
    public final pk7 z0;

    public ik8(zv1 zv1Var) {
        super(null);
        this.E = 1;
        this.H = true;
        this.I = false;
        this.K = true;
        this.P = hm.L(3.0f);
        this.h0 = -1;
        this.z0 = new pk7(this, (byte) 8);
        this.e0 = true;
        int f = getMessagesController().m4.F3.f();
        this.n = f;
        this.w = new CharSequence[f];
        this.x = new boolean[f];
        this.f = zv1Var;
        this.d0 = aec.h(k5.a(this.currentAccount).a).p();
        this.M = false;
        this.O = (byte) 2;
    }

    @Override // qpa
    public final void L(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (this.d0) {
            if (i > hm.L(50.0f) && this.Z && !hm.E && !hm.O1()) {
                if (z) {
                    this.Y = i;
                    ye7.e1().edit().putInt("kbd_height_land3", this.Y).commit();
                } else {
                    this.X = i;
                    ye7.e1().edit().putInt("kbd_height", this.X).commit();
                }
            }
            if (this.Q) {
                int i2 = z ? this.Y : this.X;
                if (this.C0) {
                    i2 += hm.L(120.0f);
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
                int i3 = layoutParams.width;
                int i4 = hm.q.x;
                if (i3 != i4 || layoutParams.height != i2 || this.B0 != this.C0) {
                    layoutParams.width = i4;
                    layoutParams.height = i2;
                    this.S.setLayoutParams(layoutParams);
                    this.W = layoutParams.height;
                    this.T.a();
                    this.e.requestLayout();
                    boolean z4 = this.B0;
                    if (z4 != this.C0) {
                        i0(z4 ? -hm.L(120.0f) : hm.L(120.0f));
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
            lk8 lk8Var = this.c0;
            if (lk8Var != null) {
                z2 = lk8Var.getEditField().isFocused() && this.T.c() && i > 0;
                this.Z = z2;
            } else {
                this.Z = false;
                z2 = false;
            }
            if (z2 && this.Q) {
                u0(0);
            }
            if (this.W != 0 && !(z3 = this.Z) && z3 != z5 && !this.Q) {
                this.W = 0;
                this.T.a();
                this.e.requestLayout();
            }
            if (this.Z && this.U) {
                this.U = false;
                hm.r(this.z0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.Mi));
        hashSet.add(Integer.valueOf(brb.H6));
        hashSet.add(Integer.valueOf(brb.A6));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        String upperCase;
        asb.h(brb.d6, getResourceProvider(), this.actionBar);
        a aVar = this.actionBar;
        int i = brb.G6;
        asb.l(aVar, 1, i, getResourceProvider());
        asb.b(this.actionBar, i, getResourceProvider(), true);
        asb.l(this.actionBar, 3, brb.z8, getResourceProvider());
        byte b = 5;
        asb.l(this.actionBar, 5, i, getResourceProvider());
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        wqb wqbVar = null;
        boolean z = this.e0;
        if (z) {
            this.actionBar.setTitle(nd6.M0(this.J ? 2131743727 : 2131743695, null));
        } else {
            a aVar2 = this.actionBar;
            if (this.O == 1) {
                aVar2.setTitle(nd6.M0(2131747986, null));
            } else {
                aVar2.setTitle(nd6.M0(2131747987, null));
            }
        }
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && ((ActionBarLayout) qm5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new ak8(this));
        r6 u = this.actionBar.u();
        if (z) {
            upperCase = nd6.M0(this.J ? 2131743728 : 2131743696, null);
        } else {
            upperCase = nd6.M0(2131751686, null).toUpperCase();
        }
        this.a = u.e(1, upperCase);
        this.b = new gk8(this, context);
        iz0 iz0Var = new iz0(this, context, (byte) 4);
        this.e = iz0Var;
        iz0Var.setDelegate(this);
        iz0 iz0Var2 = this.e;
        this.fragmentView = iz0Var2;
        asb.h(brb.a7, null, iz0Var2);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        this.c = new srb(context, wqbVar, (byte) 10);
        hd3 hd3Var = new hd3();
        hd3Var.m = false;
        hd3Var.C = false;
        hd3Var.o(r53.h);
        hd3Var.n(350L);
        this.c.setItemAnimator(hd3Var);
        this.c.setVerticalScrollBarEnabled(false);
        ((hd3) this.c.getItemAnimator()).C = false;
        v66 v66Var = new v66(1, false);
        this.d = v66Var;
        this.c.setLayoutManager(v66Var);
        new hw5(new r20(this, b)).h(this.c);
        frameLayout.addView(this.c, dve.e(-1, -1, 51));
        this.c.setAdapter(this.b);
        this.c.setOnItemClickListener(new mh4(this, (byte) 21));
        this.c.setOnScrollListener(new ur7(this, (byte) 2));
        fi5 fi5Var = new fi5(context, 4);
        this.h = fi5Var;
        fi5Var.setText(nd6.M0(2131746850, null));
        this.h.setAlpha(0.0f);
        this.h.setVisibility(4);
        frameLayout.addView(this.h, dve.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        if (this.d0) {
            op7.e().b(this, op7.l4);
            aib aibVar = new aib(context, this.currentAccount, null, this.resourceProvider);
            this.R = aibVar;
            aibVar.E = true;
            aibVar.F = true;
            aibVar.setHorizontalPadding(hm.L(24.0f));
            frameLayout.addView(this.R, dve.e(-2, op7.p2, 51));
        }
        this.T = new nz5(this.e, false, null);
        k0();
        return this.fragmentView;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.l4) {
            t34 t34Var = this.S;
            if (t34Var != null) {
                t34Var.Q.j1();
            }
            lk8 lk8Var = this.c0;
            if (lk8Var != null) {
                int currentTextColor = lk8Var.getEditField().getCurrentTextColor();
                this.c0.getEditField().setTextColor(-1);
                this.c0.getEditField().setTextColor(currentTextColor);
            }
        }
    }

    public final void h0() {
        int i;
        aib aibVar = this.R;
        if (aibVar != null) {
            aibVar.setDelegate(null);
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
        v0();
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
        ofFloat.addUpdateListener(new qn1(this, f, (byte) 6));
        ofFloat.addListener(new bk8(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(hb.w);
        ofFloat.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            int w0 = brb.w0(null, brb.d6, false);
            if (this.actionBar.z()) {
                w0 = brb.w0(null, brb.w8, false);
            }
            if (co2.h(w0) > 0.699999988079071d) {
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
            boolean z4 = (this.J || TextUtils.equals(todoList.title.text, d82.Y(this.F))) && i == todoList.list.size();
            if (z4) {
                for (int i3 = 0; i3 < i; i3++) {
                    if (!TextUtils.equals(charSequenceArr[i3].toString(), todoList.list.get(i3).title.text)) {
                        break;
                    }
                }
            }
            z3 = z4;
        } else {
            boolean isEmpty = TextUtils.isEmpty(d82.Y(this.F));
            if (isEmpty) {
                for (int i4 = 0; i4 < this.E && (isEmpty = TextUtils.isEmpty(d82.Y(charSequenceArr[i4]))); i4++) {
                }
            }
            z3 = isEmpty;
        }
        if (z && !z3) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            boolean z5 = this.e0;
            String M0 = nd6.M0(z5 ? 2131752516 : 2131752522, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.M0(z5 ? 2131752517 : 2131752523, null);
            alertDialog$Builder.j(nd6.M0(2131747275, null), new ez7(this, (byte) 12));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            showDialog(ieVar);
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
                if (!TextUtils.isEmpty(d82.Y(charSequenceArr[i4])) && zArr[i4]) {
                    i++;
                }
                i4++;
            }
        } else {
            i = 0;
        }
        boolean z3 = this.e0;
        if (z3) {
            i2 = getMessagesController().m4.P2.f();
            i3 = getMessagesController().m4.Q2.f();
        } else {
            i2 = op7.d4;
            i3 = 100;
        }
        if ((TextUtils.isEmpty(d82.Y(this.G)) || this.G.length() <= 200) && !TextUtils.isEmpty(d82.Y(this.F)) && this.F.length() <= i2) {
            int i5 = 0;
            int i6 = 0;
            while (true) {
                if (i5 >= charSequenceArr.length) {
                    break;
                }
                if (!TextUtils.isEmpty(d82.Y(charSequenceArr[i5]))) {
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
            layoutParams.height -= hm.L(120.0f);
            this.S.setLayoutParams(layoutParams);
            this.W = layoutParams.height;
            this.B0 = this.C0;
            this.C0 = false;
            i0(-hm.L(120.0f));
        }
    }

    public final void m0(boolean z) {
        if (this.d0) {
            byte b = 1;
            if (this.Q) {
                t34 t34Var = this.S;
                t34Var.Q.E0();
                t34Var.J.scrollTo(0, 0);
                t34Var.D(1);
                t34Var.R.g1(0, 0);
                this.S.r(false);
                if (z) {
                    this.S.y();
                }
                this.C0 = false;
                u0(0);
            }
            if (z) {
                t34 t34Var2 = this.S;
                if (t34Var2 == null || t34Var2.getVisibility() != 0) {
                    n0();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.S.getMeasuredHeight());
                ofFloat.addUpdateListener(new zj8(this, b));
                ofFloat.addListener(new bk8(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(hb.w);
                ofFloat.start();
            }
        }
    }

    public final void n0() {
        t34 t34Var;
        h02 emojiButton;
        if (!this.Q && (t34Var = this.S) != null && t34Var.getVisibility() != 8) {
            lk8 lk8Var = this.c0;
            if (lk8Var != null && (emojiButton = lk8Var.getEmojiButton()) != null) {
                emojiButton.j(f02.e, false);
            }
            this.S.setVisibility(8);
        }
        int i = this.W;
        this.W = 0;
        if (i != 0) {
            this.T.a();
        }
    }

    public final void o0(lk8 lk8Var, boolean z) {
        if (this.d0 && z) {
            if (this.c0 == lk8Var && this.Q && this.C0) {
                l0();
                this.Q = false;
            }
            lk8 lk8Var2 = this.c0;
            this.c0 = lk8Var;
            lk8Var.setEmojiButtonVisibility(true);
            h02 emojiButton = lk8Var.getEmojiButton();
            f02 f02Var = f02.e;
            emojiButton.j(f02Var, false);
            srb srbVar = this.c;
            View G = srbVar.G(lk8Var);
            xa9 U = G == null ? null : srbVar.U(G);
            aib aibVar = this.R;
            if (aibVar != null) {
                aibVar.f();
                aib aibVar2 = this.R;
                if (aibVar2 != null && U != null) {
                    View view = U.a;
                    if ((view instanceof lk8) && aibVar2.getDelegate() != view) {
                        this.R.setDelegate((lk8) view);
                    }
                }
            }
            if (lk8Var2 == null || lk8Var2 == lk8Var) {
                return;
            }
            if (this.Q) {
                l0();
                m0(false);
                q0();
            }
            lk8Var2.setEmojiButtonVisibility(false);
            lk8Var2.getEmojiButton().j(f02Var, false);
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
            if (RecyclerView.S(view) == this.h0) {
                break;
            } else {
                i++;
            }
        }
        if (view instanceof lk8) {
            hm.d3(new l(((lk8) view).getTextView(), (byte) 5), 300L);
            this.h0 = -1;
        }
        this.g0 = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        v0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.V = true;
        if (this.d0) {
            op7.e().n(this, op7.l4);
            t34 t34Var = this.S;
            if (t34Var != null) {
                this.e.removeView(t34Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.d0) {
            m0(false);
            aib aibVar = this.R;
            if (aibVar != null) {
                aibVar.f();
            }
            lk8 lk8Var = this.c0;
            if (lk8Var != null) {
                lk8Var.setEmojiButtonVisibility(false);
                this.c0.getTextView().clearFocus();
                hm.t1(this.c0.getEditField());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        gk8 gk8Var = this.b;
        if (gk8Var != null) {
            gk8Var.f();
        }
        hm.V2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int i;
        pz pzVar;
        super.onThemeColorsChanged();
        try {
            srb srbVar = this.c;
            if (srbVar != null) {
                for (int i2 = 0; i2 < srbVar.getChildCount(); i2++) {
                    View childAt = srbVar.getChildAt(i2);
                    xa9 U = srbVar.U(childAt);
                    if (U != null && (((i = U.f) == 4 || i == 5) && (childAt instanceof lk8) && (pzVar = ((lk8) childAt).d) != null)) {
                        pzVar.setTextColor(brb.p1(pzVar.isEnabled() ? 1.0f : 0.6f, getThemedColor(brb.G6)));
                    }
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void p0(lk8 lk8Var) {
        this.c0 = lk8Var;
        if (!this.Q) {
            u0(1);
        } else {
            l0();
            q0();
        }
    }

    public final void q0() {
        this.T.e = true;
        EditTextBoldCursor editField = this.c0.getEditField();
        editField.requestFocus();
        hm.E3(editField);
        u0(hm.D ? 0 : 2);
        if (hm.D || this.Z || hm.E || hm.O1()) {
            return;
        }
        this.U = true;
        pk7 pk7Var = this.z0;
        hm.r(pk7Var);
        hm.d3(pk7Var, 100L);
    }

    public final void r0(TLRPC.MessageMedia messageMedia, boolean z) {
        s0(messageMedia, z, -1);
    }

    public final void s0(TLRPC.MessageMedia messageMedia, boolean z, int i) {
        int i2;
        TLRPC.TodoList todoList;
        this.A0 = messageMedia;
        this.J = z;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(hm.L(16.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_messageMediaToDo.todo.title.text);
            this.F = spannableStringBuilder;
            CharSequence m = uw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
            this.F = m;
            Spannable A5 = s67.A5(m, tL_messageMediaToDo.todo.title.entities, textPaint.getFontMetricsInt(), false);
            this.F = A5;
            s67.b(A5, tL_messageMediaToDo.todo.title.entities, false, false, false, false, 0);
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
                CharSequence m2 = uw3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0);
                charSequenceArr[i3] = m2;
                Spannable A52 = s67.A5(m2, tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                charSequenceArr[i3] = A52;
                s67.b(A52, tL_textWithEntities.entities, false, false, false, false, 0);
                this.r[i3] = tL_messageMediaToDo.todo.list.get(i3).id;
                this.s = Math.max(this.s, this.r[i3]);
                i3++;
            }
            this.K = todoList.others_can_complete;
            this.I = todoList.others_can_append;
            if (this.J) {
                this.E = i2 + 1;
                v0();
                this.g0 = true;
                this.h0 = this.o0 + (i < 0 ? this.E - 1 : i);
            }
        }
    }

    public final void t0(int i, View view) {
        int length;
        int i2;
        if (view instanceof lk8) {
            lk8 lk8Var = (lk8) view;
            int i3 = this.j0;
            boolean z = this.e0;
            if (i == i3) {
                i2 = z ? getMessagesController().m4.P2.f() : op7.d4;
                CharSequence charSequence = this.F;
                length = i2 - (charSequence != null ? charSequence.length() : 0);
            } else if (i == this.k0) {
                Editable editable = this.G;
                int length2 = editable != null ? editable.length() : 0;
                i2 = op7.d3;
                length = 200 - length2;
            } else {
                int i4 = this.o0;
                if (i < i4 || i >= this.E + i4) {
                    return;
                }
                int i5 = i - i4;
                int f = z ? getMessagesController().m4.Q2.f() : 100;
                CharSequence charSequence2 = this.w[i5];
                length = f - (charSequence2 != null ? charSequence2.length() : 0);
                i2 = f;
            }
            float f2 = i2;
            if (length > f2 - (0.7f * f2)) {
                lk8Var.setText2("");
                return;
            }
            lk8Var.setText2(String.format("%d", Integer.valueOf(length)));
            yoa textView2 = lk8Var.getTextView2();
            int i6 = length < 0 ? brb.p7 : brb.A6;
            asb.W(textView2, i6, null);
            textView2.setTag(Integer.valueOf(i6));
        }
    }

    public final void u0(int i) {
        lk8 lk8Var;
        if (this.d0) {
            byte b = 0;
            byte b2 = 1;
            if (i != 1) {
                h02 emojiButton = this.c0.getEmojiButton();
                if (emojiButton != null) {
                    emojiButton.j(f02.e, true);
                }
                t34 t34Var = this.S;
                if (t34Var != null) {
                    this.Q = false;
                    this.C0 = false;
                    if (hm.D || hm.E) {
                        t34Var.setVisibility(8);
                    }
                }
                if (i == 0) {
                    this.W = 0;
                }
                this.T.a();
                this.e.requestLayout();
                return;
            }
            t34 t34Var2 = this.S;
            boolean z = t34Var2 != null && t34Var2.getVisibility() == 0;
            t34 t34Var3 = this.S;
            if (t34Var3 != null && t34Var3.d1 != aec.t0) {
                this.e.removeView(t34Var3);
                t34Var3 = null;
                this.S = null;
            }
            if (t34Var3 == null) {
                t34 t34Var4 = new t34(null, true, false, false, getParentActivity(), true, null, null, true, this.resourceProvider, false, false);
                this.S = t34Var4;
                t34Var4.x2 = false;
                t34Var4.V0 = false;
                t34Var4.setVisibility(8);
                if (hm.O1()) {
                    this.S.setForseMultiwindowLayout(true);
                }
                this.S.setDelegate(new ck8(this));
                this.e.addView(this.S);
            }
            this.S.setVisibility(0);
            this.Q = true;
            t34 t34Var5 = this.S;
            if (this.X <= 0) {
                if (hm.O1()) {
                    this.X = hm.L(150.0f);
                } else {
                    this.X = ye7.e1().getInt("kbd_height", hm.L(200.0f));
                }
            }
            int i2 = this.Y;
            if (i2 <= 0) {
                if (hm.O1()) {
                    i2 = hm.L(150.0f);
                    this.Y = i2;
                } else {
                    i2 = ye7.e1().getInt("kbd_height_land3", hm.L(200.0f));
                    this.Y = i2;
                }
            }
            Point point = hm.q;
            if (point.x <= point.y) {
                i2 = this.X;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t34Var5.getLayoutParams();
            layoutParams.height = i2;
            t34Var5.setLayoutParams(layoutParams);
            if (!hm.E && !hm.O1() && (lk8Var = this.c0) != null) {
                hm.t1(lk8Var.getEditField());
            }
            this.W = i2;
            this.T.a();
            this.e.requestLayout();
            h02 emojiButton2 = this.c0.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(f02.d, true);
            }
            if (z || this.Z) {
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.W, 0.0f);
            ofFloat.addUpdateListener(new zj8(this, b));
            ofFloat.addListener(new bk8(this, b2));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(hb.w);
            ofFloat.start();
        }
    }

    public final void v0() {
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
        if (!de2.T(chat) || chat.megagroup) {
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
