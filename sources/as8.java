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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class as8 extends e implements ax7, twa {
    public int A0;
    public int B0;
    public final hw6 C0;
    public TLRPC.MessageMedia D0;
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
    public mpb U;
    public u54 V;
    public o46 W;
    public boolean X;
    public boolean Y;
    public int Z;
    public r7 a;
    public int a0;
    public yr8 b;
    public int b0;
    public ome c;
    public boolean c0;
    public xb6 d;
    public int d0;
    public zz0 e;
    public boolean e0;
    public final yv1 f;
    public ds8 f0;
    public final boolean g0;
    public bn5 h;
    public final boolean h0;
    public zr8 i0;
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

    public as8(yv1 yv1Var) {
        super(null);
        this.H = 1;
        this.K = true;
        this.L = false;
        this.N = true;
        this.S = nm.M(3.0f);
        this.k0 = -1;
        this.C0 = new hw6(this, (byte) 13);
        this.h0 = true;
        int f = getMessagesController().r4.P3.f();
        this.n = f;
        this.w = new CharSequence[f];
        this.x = new boolean[f];
        this.f = yv1Var;
        this.g0 = t9f.h(j5.a(this.currentAccount).a).p();
        this.P = false;
        this.R = (byte) 2;
    }

    public final void A0(TLRPC.MessageMedia messageMedia, boolean z, int i) {
        int i2;
        hvc hvcVar;
        this.D0 = messageMedia;
        this.M = z;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(nm.M(16.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_messageMediaToDo.todo.title.text);
            this.I = spannableStringBuilder;
            CharSequence m = oz3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
            this.I = m;
            Spannable Q5 = dc7.Q5(m, tL_messageMediaToDo.todo.title.entities, textPaint.getFontMetricsInt(), false);
            this.I = Q5;
            dc7.b(Q5, tL_messageMediaToDo.todo.title.entities, false, false, false, false, 0);
            int size = tL_messageMediaToDo.todo.list.size();
            this.H = size;
            this.y = size;
            this.s = 0;
            this.r = new int[size];
            int i3 = 0;
            while (true) {
                i2 = this.H;
                hvcVar = tL_messageMediaToDo.todo;
                if (i3 >= i2) {
                    break;
                }
                TLRPC.TL_textWithEntities tL_textWithEntities = hvcVar.list.get(i3).title;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                CharSequence[] charSequenceArr = this.w;
                charSequenceArr[i3] = spannableStringBuilder2;
                CharSequence m2 = oz3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0);
                charSequenceArr[i3] = m2;
                Spannable Q52 = dc7.Q5(m2, tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                charSequenceArr[i3] = Q52;
                dc7.b(Q52, tL_textWithEntities.entities, false, false, false, false, 0);
                this.r[i3] = tL_messageMediaToDo.todo.list.get(i3).id;
                this.s = Math.max(this.s, this.r[i3]);
                i3++;
            }
            this.N = hvcVar.others_can_complete;
            this.L = hvcVar.others_can_append;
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
        if (view instanceof ds8) {
            ds8 ds8Var = (ds8) view;
            int i3 = this.m0;
            boolean z = this.h0;
            if (i == i3) {
                i2 = z ? getMessagesController().r4.Z2.f() : ex7.d4;
                CharSequence charSequence = this.I;
                length = i2 - (charSequence != null ? charSequence.length() : 0);
            } else if (i == this.n0) {
                Editable editable = this.J;
                int length2 = editable != null ? editable.length() : 0;
                i2 = ex7.d3;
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
                ds8Var.setText2("");
                return;
            }
            ds8Var.setText2(String.format("%d", Integer.valueOf(length)));
            bwa textView2 = ds8Var.getTextView2();
            int i6 = length < 0 ? yle.j7 : yle.u6;
            ane.W(textView2, i6, null);
            textView2.setTag(Integer.valueOf(i6));
        }
    }

    public final void C0(int i) {
        ds8 ds8Var;
        if (this.g0) {
            byte b = 0;
            byte b2 = 1;
            if (i != 1) {
                n02 emojiButton = this.f0.getEmojiButton();
                if (emojiButton != null) {
                    emojiButton.j(l02.e, true);
                }
                u54 u54Var = this.V;
                if (u54Var != null) {
                    this.T = false;
                    this.F0 = false;
                    if (nm.D || nm.E) {
                        u54Var.setVisibility(8);
                    }
                }
                if (i == 0) {
                    this.Z = 0;
                }
                this.W.a();
                this.e.requestLayout();
                return;
            }
            u54 u54Var2 = this.V;
            boolean z = u54Var2 != null && u54Var2.getVisibility() == 0;
            u54 u54Var3 = this.V;
            if (u54Var3 != null && u54Var3.g1 != t9f.w0) {
                this.e.removeView(u54Var3);
                u54Var3 = null;
                this.V = null;
            }
            if (u54Var3 == null) {
                u54 u54Var4 = new u54(null, true, false, false, getParentActivity(), true, null, null, true, this.resourceProvider, false, false);
                this.V = u54Var4;
                u54Var4.z2 = false;
                u54Var4.Y0 = false;
                u54Var4.setVisibility(8);
                if (nm.S1()) {
                    this.V.setForseMultiwindowLayout(true);
                }
                this.V.setDelegate(new ur8(this));
                this.e.addView(this.V);
            }
            this.V.setVisibility(0);
            this.T = true;
            u54 u54Var5 = this.V;
            if (this.a0 <= 0) {
                if (nm.S1()) {
                    this.a0 = nm.M(150.0f);
                } else {
                    this.a0 = mk7.f1().getInt("kbd_height", nm.M(200.0f));
                }
            }
            int i2 = this.b0;
            if (i2 <= 0) {
                if (nm.S1()) {
                    i2 = nm.M(150.0f);
                    this.b0 = i2;
                } else {
                    i2 = mk7.f1().getInt("kbd_height_land3", nm.M(200.0f));
                    this.b0 = i2;
                }
            }
            Point point = nm.q;
            if (point.x <= point.y) {
                i2 = this.a0;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) u54Var5.getLayoutParams();
            layoutParams.height = i2;
            u54Var5.setLayoutParams(layoutParams);
            if (!nm.E && !nm.S1() && (ds8Var = this.f0) != null) {
                nm.x1(ds8Var.getEditField());
            }
            this.Z = i2;
            this.W.a();
            this.e.requestLayout();
            n02 emojiButton2 = this.f0.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(l02.d, true);
            }
            if (z || this.c0) {
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Z, 0.0f);
            ofFloat.addUpdateListener(new rr8(this, b));
            ofFloat.addListener(new tr8(this, b2));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(ib.w);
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
        bxb bxbVar = this.f.e;
        if (!qe2.T(bxbVar) || bxbVar.megagroup) {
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

    @Override // twa
    public final void R(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (this.g0) {
            if (i > nm.M(50.0f) && this.c0 && !nm.E && !nm.S1()) {
                if (z) {
                    this.b0 = i;
                    mk7.f1().edit().putInt("kbd_height_land3", this.b0).commit();
                } else {
                    this.a0 = i;
                    mk7.f1().edit().putInt("kbd_height", this.a0).commit();
                }
            }
            if (this.T) {
                int i2 = z ? this.b0 : this.a0;
                if (this.F0) {
                    i2 += nm.M(120.0f);
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
                int i3 = layoutParams.width;
                int i4 = nm.q.x;
                if (i3 != i4 || layoutParams.height != i2 || this.E0 != this.F0) {
                    layoutParams.width = i4;
                    layoutParams.height = i2;
                    this.V.setLayoutParams(layoutParams);
                    this.Z = layoutParams.height;
                    this.W.a();
                    this.e.requestLayout();
                    boolean z4 = this.E0;
                    if (z4 != this.F0) {
                        q0(z4 ? -nm.M(120.0f) : nm.M(120.0f));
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
            ds8 ds8Var = this.f0;
            if (ds8Var != null) {
                z2 = ds8Var.getEditField().isFocused() && this.W.c() && i > 0;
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
                nm.r(this.C0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.Ei));
        hashSet.add(Integer.valueOf(yle.B6));
        hashSet.add(Integer.valueOf(yle.u6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        String upperCase;
        ane.h(yle.X5, getResourceProvider(), this.actionBar);
        a aVar = this.actionBar;
        int i = yle.A6;
        ane.l(aVar, 1, i, getResourceProvider());
        ane.b(this.actionBar, i, getResourceProvider(), true);
        ane.l(this.actionBar, 3, yle.t8, getResourceProvider());
        byte b = 5;
        ane.l(this.actionBar, 5, i, getResourceProvider());
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        ule uleVar = null;
        boolean z = this.h0;
        if (z) {
            this.actionBar.setTitle(fj6.M0(this.M ? 2131743519 : 2131743487, null));
        } else {
            a aVar2 = this.actionBar;
            if (this.R == 1) {
                aVar2.setTitle(fj6.M0(2131747865, null));
            } else {
                aVar2.setTitle(fj6.M0(2131747866, null));
            }
        }
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new sr8(this));
        r6 y = this.actionBar.y();
        if (z) {
            upperCase = fj6.M0(this.M ? 2131743520 : 2131743488, null);
        } else {
            upperCase = fj6.M0(2131751676, null).toUpperCase();
        }
        this.a = y.d(1, upperCase);
        this.b = new yr8(this, context);
        zz0 zz0Var = new zz0(this, context, (byte) 4);
        this.e = zz0Var;
        zz0Var.setDelegate(this);
        zz0 zz0Var2 = this.e;
        this.fragmentView = zz0Var2;
        ane.h(yle.U6, null, zz0Var2);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        this.c = new ome(context, uleVar, (byte) 10);
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63.h);
        re3Var.n(350L);
        this.c.setItemAnimator(re3Var);
        this.c.setVerticalScrollBarEnabled(false);
        ((re3) this.c.getItemAnimator()).C = false;
        xb6 xb6Var = new xb6(1, false);
        this.d = xb6Var;
        this.c.setLayoutManager(xb6Var);
        new n16(new t30(this, b)).h(this.c);
        frameLayout.addView(this.c, euh.e(-1, -1, 51));
        this.c.setAdapter(this.b);
        this.c.setOnItemClickListener(new el4(this, (byte) 22));
        this.c.setOnScrollListener(new xd7(this, (byte) 6));
        bn5 bn5Var = new bn5(context, 4);
        this.h = bn5Var;
        bn5Var.setText(fj6.M0(2131746686, null));
        this.h.setAlpha(0.0f);
        this.h.setVisibility(4);
        frameLayout.addView(this.h, euh.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        if (this.g0) {
            ex7.e().b(this, ex7.r4);
            mpb mpbVar = new mpb(context, this.currentAccount, null, this.resourceProvider);
            this.U = mpbVar;
            mpbVar.H = true;
            mpbVar.I = true;
            mpbVar.setHorizontalPadding(nm.M(24.0f));
            frameLayout.addView(this.U, euh.e(-2, ex7.p2, 51));
        }
        this.W = new o46(this.e, false, null);
        s0();
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.r4) {
            u54 u54Var = this.V;
            if (u54Var != null) {
                u54Var.T.n1();
            }
            ds8 ds8Var = this.f0;
            if (ds8Var != null) {
                int currentTextColor = ds8Var.getEditField().getCurrentTextColor();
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
            int v0 = yle.v0(null, yle.X5, false);
            if (this.actionBar.D()) {
                v0 = yle.v0(null, yle.q8, false);
            }
            if (so2.h(v0) > 0.699999988079071d) {
                return true;
            }
        }
        return false;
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
        if (view instanceof ds8) {
            nm.i3(new k(((ds8) view).getTextView(), (byte) 5), 300L);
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
            ex7.e().n(this, ex7.r4);
            u54 u54Var = this.V;
            if (u54Var != null) {
                this.e.removeView(u54Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.g0) {
            u0(false);
            mpb mpbVar = this.U;
            if (mpbVar != null) {
                mpbVar.f();
            }
            ds8 ds8Var = this.f0;
            if (ds8Var != null) {
                ds8Var.setEmojiButtonVisibility(false);
                this.f0.getTextView().clearFocus();
                nm.x1(this.f0.getEditField());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        yr8 yr8Var = this.b;
        if (yr8Var != null) {
            yr8Var.f();
        }
        nm.a3(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int i;
        p00 p00Var;
        super.onThemeColorsChanged();
        try {
            ome omeVar = this.c;
            if (omeVar != null) {
                for (int i2 = 0; i2 < omeVar.getChildCount(); i2++) {
                    View childAt = omeVar.getChildAt(i2);
                    ci9 W = omeVar.W(childAt);
                    if (W != null && (((i = W.f) == 4 || i == 5) && (childAt instanceof ds8) && (p00Var = ((ds8) childAt).d) != null)) {
                        p00Var.setTextColor(yle.q1(p00Var.isEnabled() ? 1.0f : 0.6f, getThemedColor(yle.A6)));
                    }
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void p0() {
        int i;
        mpb mpbVar = this.U;
        if (mpbVar != null) {
            mpbVar.setDelegate(null);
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

    public final void q0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new bo1(this, f, (byte) 7));
        ofFloat.addListener(new tr8(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(ib.w);
        ofFloat.start();
    }

    public final boolean r0(boolean z) {
        TLRPC.MessageMedia messageMedia = this.D0;
        boolean z2 = messageMedia instanceof TLRPC.TL_messageMediaToDo;
        CharSequence[] charSequenceArr = this.w;
        boolean z3 = false;
        if (z2) {
            hvc hvcVar = ((TLRPC.TL_messageMediaToDo) messageMedia).todo;
            int i = 0;
            for (int i2 = 0; i2 < Math.min(this.H, charSequenceArr.length); i2++) {
                if (!TextUtils.isEmpty(charSequenceArr[i2])) {
                    i++;
                }
            }
            boolean z4 = (this.M || TextUtils.equals(hvcVar.title.text, p82.n0(this.I))) && i == hvcVar.list.size();
            if (z4) {
                for (int i3 = 0; i3 < i; i3++) {
                    if (!TextUtils.equals(charSequenceArr[i3].toString(), hvcVar.list.get(i3).title.text)) {
                        break;
                    }
                }
            }
            z3 = z4;
        } else {
            boolean isEmpty = TextUtils.isEmpty(p82.n0(this.I));
            if (isEmpty) {
                for (int i4 = 0; i4 < this.H && (isEmpty = TextUtils.isEmpty(p82.n0(charSequenceArr[i4]))); i4++) {
                }
            }
            z3 = isEmpty;
        }
        if (z && !z3) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            boolean z5 = this.h0;
            String M0 = fj6.M0(z5 ? 2131752510 : 2131752516, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(z5 ? 2131752511 : 2131752517, null);
            alertDialog$Builder.j(fj6.M0(2131747112, null), new c18(this, (byte) 17));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            showDialog(zeVar);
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
                if (!TextUtils.isEmpty(p82.n0(charSequenceArr[i4])) && zArr[i4]) {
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
            i2 = ex7.d4;
            i3 = 100;
        }
        if ((TextUtils.isEmpty(p82.n0(this.J)) || this.J.length() <= 200) && !TextUtils.isEmpty(p82.n0(this.I)) && this.I.length() <= i2) {
            int i5 = 0;
            int i6 = 0;
            while (true) {
                if (i5 >= charSequenceArr.length) {
                    break;
                }
                if (!TextUtils.isEmpty(p82.n0(charSequenceArr[i5]))) {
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
            layoutParams.height -= nm.M(120.0f);
            this.V.setLayoutParams(layoutParams);
            this.Z = layoutParams.height;
            this.E0 = this.F0;
            this.F0 = false;
            q0(-nm.M(120.0f));
        }
    }

    public final void u0(boolean z) {
        if (this.g0) {
            byte b = 1;
            if (this.T) {
                u54 u54Var = this.V;
                u54Var.T.I0();
                u54Var.M.scrollTo(0, 0);
                u54Var.C(1);
                u54Var.U.g1(0, 0);
                this.V.r(false);
                if (z) {
                    this.V.y();
                }
                this.F0 = false;
                C0(0);
            }
            if (z) {
                u54 u54Var2 = this.V;
                if (u54Var2 == null || u54Var2.getVisibility() != 0) {
                    v0();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.V.getMeasuredHeight());
                ofFloat.addUpdateListener(new rr8(this, b));
                ofFloat.addListener(new tr8(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(ib.w);
                ofFloat.start();
            }
        }
    }

    public final void v0() {
        u54 u54Var;
        n02 emojiButton;
        if (!this.T && (u54Var = this.V) != null && u54Var.getVisibility() != 8) {
            ds8 ds8Var = this.f0;
            if (ds8Var != null && (emojiButton = ds8Var.getEmojiButton()) != null) {
                emojiButton.j(l02.e, false);
            }
            this.V.setVisibility(8);
        }
        int i = this.Z;
        this.Z = 0;
        if (i != 0) {
            this.W.a();
        }
    }

    public final void w0(ds8 ds8Var, boolean z) {
        if (this.g0 && z) {
            if (this.f0 == ds8Var && this.T && this.F0) {
                t0();
                this.T = false;
            }
            ds8 ds8Var2 = this.f0;
            this.f0 = ds8Var;
            ds8Var.setEmojiButtonVisibility(true);
            n02 emojiButton = ds8Var.getEmojiButton();
            l02 l02Var = l02.e;
            emojiButton.j(l02Var, false);
            ome omeVar = this.c;
            View I = omeVar.I(ds8Var);
            ci9 W = I == null ? null : omeVar.W(I);
            mpb mpbVar = this.U;
            if (mpbVar != null) {
                mpbVar.f();
                mpb mpbVar2 = this.U;
                if (mpbVar2 != null && W != null) {
                    View view = W.a;
                    if ((view instanceof ds8) && mpbVar2.getDelegate() != view) {
                        this.U.setDelegate((ds8) view);
                    }
                }
            }
            if (ds8Var2 == null || ds8Var2 == ds8Var) {
                return;
            }
            if (this.T) {
                t0();
                u0(false);
                y0();
            }
            ds8Var2.setEmojiButtonVisibility(false);
            ds8Var2.getEmojiButton().j(l02Var, false);
        }
    }

    public final void x0(ds8 ds8Var) {
        this.f0 = ds8Var;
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
        nm.J3(editField);
        C0(nm.D ? 0 : 2);
        if (nm.D || this.c0 || nm.E || nm.S1()) {
            return;
        }
        this.X = true;
        hw6 hw6Var = this.C0;
        nm.r(hw6Var);
        nm.i3(hw6Var, 100L);
    }

    public final void z0(TLRPC.MessageMedia messageMedia, boolean z) {
        A0(messageMedia, z, -1);
    }
}
