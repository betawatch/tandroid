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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class iq8 extends e implements uv7, yua {
    public int A0;
    public int B0;
    public final bv6 C0;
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
    public enb U;
    public t54 V;
    public n46 W;
    public boolean X;
    public boolean Y;
    public int Z;
    public r7 a;
    public int a0;
    public gq8 b;
    public int b0;
    public qje c;
    public boolean c0;
    public tb6 d;
    public int d0;
    public zz0 e;
    public boolean e0;
    public final yv1 f;
    public lq8 f0;
    public final boolean g0;
    public zm5 h;
    public final boolean h0;
    public hq8 i0;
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

    public iq8(yv1 yv1Var) {
        super(null);
        this.H = 1;
        this.K = true;
        this.L = false;
        this.N = true;
        this.S = nm.M(3.0f);
        this.k0 = -1;
        this.C0 = new bv6(this, (byte) 13);
        this.h0 = true;
        int f = getMessagesController().r4.N3.f();
        this.n = f;
        this.w = new CharSequence[f];
        this.x = new boolean[f];
        this.f = yv1Var;
        this.g0 = b6f.h(j5.a(this.currentAccount).a).p();
        this.P = false;
        this.R = (byte) 2;
    }

    public final void A0(TLRPC.MessageMedia messageMedia, boolean z, int i) {
        int i2;
        osc oscVar;
        this.D0 = messageMedia;
        this.M = z;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(nm.M(16.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_messageMediaToDo.todo.title.text);
            this.I = spannableStringBuilder;
            CharSequence m = nz3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
            this.I = m;
            Spannable P5 = xa7.P5(m, tL_messageMediaToDo.todo.title.entities, textPaint.getFontMetricsInt(), false);
            this.I = P5;
            xa7.b(P5, tL_messageMediaToDo.todo.title.entities, false, false, false, false, 0);
            int size = tL_messageMediaToDo.todo.list.size();
            this.H = size;
            this.y = size;
            this.s = 0;
            this.r = new int[size];
            int i3 = 0;
            while (true) {
                i2 = this.H;
                oscVar = tL_messageMediaToDo.todo;
                if (i3 >= i2) {
                    break;
                }
                TLRPC.TL_textWithEntities tL_textWithEntities = oscVar.list.get(i3).title;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                CharSequence[] charSequenceArr = this.w;
                charSequenceArr[i3] = spannableStringBuilder2;
                CharSequence m2 = nz3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0);
                charSequenceArr[i3] = m2;
                Spannable P52 = xa7.P5(m2, tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                charSequenceArr[i3] = P52;
                xa7.b(P52, tL_textWithEntities.entities, false, false, false, false, 0);
                this.r[i3] = tL_messageMediaToDo.todo.list.get(i3).id;
                this.s = Math.max(this.s, this.r[i3]);
                i3++;
            }
            this.N = oscVar.others_can_complete;
            this.L = oscVar.others_can_append;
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
        if (view instanceof lq8) {
            lq8 lq8Var = (lq8) view;
            int i3 = this.m0;
            boolean z = this.h0;
            if (i == i3) {
                i2 = z ? getMessagesController().r4.X2.f() : yv7.d4;
                CharSequence charSequence = this.I;
                length = i2 - (charSequence != null ? charSequence.length() : 0);
            } else if (i == this.n0) {
                Editable editable = this.J;
                int length2 = editable != null ? editable.length() : 0;
                i2 = yv7.d3;
                length = 200 - length2;
            } else {
                int i4 = this.r0;
                if (i < i4 || i >= this.H + i4) {
                    return;
                }
                int i5 = i - i4;
                int f = z ? getMessagesController().r4.Y2.f() : 100;
                CharSequence charSequence2 = this.w[i5];
                length = f - (charSequence2 != null ? charSequence2.length() : 0);
                i2 = f;
            }
            float f2 = i2;
            if (length > f2 - (0.7f * f2)) {
                lq8Var.setText2("");
                return;
            }
            lq8Var.setText2(String.format("%d", Integer.valueOf(length)));
            hua textView2 = lq8Var.getTextView2();
            int i6 = length < 0 ? aje.j7 : aje.u6;
            cke.W(textView2, i6, null);
            textView2.setTag(Integer.valueOf(i6));
        }
    }

    public final void C0(int i) {
        lq8 lq8Var;
        if (this.g0) {
            byte b = 0;
            byte b2 = 1;
            if (i != 1) {
                m02 emojiButton = this.f0.getEmojiButton();
                if (emojiButton != null) {
                    emojiButton.j(k02.e, true);
                }
                t54 t54Var = this.V;
                if (t54Var != null) {
                    this.T = false;
                    this.F0 = false;
                    if (nm.D || nm.E) {
                        t54Var.setVisibility(8);
                    }
                }
                if (i == 0) {
                    this.Z = 0;
                }
                this.W.a();
                this.e.requestLayout();
                return;
            }
            t54 t54Var2 = this.V;
            boolean z = t54Var2 != null && t54Var2.getVisibility() == 0;
            t54 t54Var3 = this.V;
            if (t54Var3 != null && t54Var3.g1 != b6f.w0) {
                this.e.removeView(t54Var3);
                t54Var3 = null;
                this.V = null;
            }
            if (t54Var3 == null) {
                t54 t54Var4 = new t54(null, true, false, false, getParentActivity(), true, null, null, true, this.resourceProvider, false, false);
                this.V = t54Var4;
                t54Var4.z2 = false;
                t54Var4.Y0 = false;
                t54Var4.setVisibility(8);
                if (nm.S1()) {
                    this.V.setForseMultiwindowLayout(true);
                }
                this.V.setDelegate(new cq8(this));
                this.e.addView(this.V);
            }
            this.V.setVisibility(0);
            this.T = true;
            t54 t54Var5 = this.V;
            if (this.a0 <= 0) {
                if (nm.S1()) {
                    this.a0 = nm.M(150.0f);
                } else {
                    this.a0 = gj7.f1().getInt("kbd_height", nm.M(200.0f));
                }
            }
            int i2 = this.b0;
            if (i2 <= 0) {
                if (nm.S1()) {
                    i2 = nm.M(150.0f);
                    this.b0 = i2;
                } else {
                    i2 = gj7.f1().getInt("kbd_height_land3", nm.M(200.0f));
                    this.b0 = i2;
                }
            }
            Point point = nm.q;
            if (point.x <= point.y) {
                i2 = this.a0;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t54Var5.getLayoutParams();
            layoutParams.height = i2;
            t54Var5.setLayoutParams(layoutParams);
            if (!nm.E && !nm.S1() && (lq8Var = this.f0) != null) {
                nm.x1(lq8Var.getEditField());
            }
            this.Z = i2;
            this.W.a();
            this.e.requestLayout();
            m02 emojiButton2 = this.f0.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(k02.d, true);
            }
            if (z || this.c0) {
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Z, 0.0f);
            ofFloat.addUpdateListener(new zp8(this, b));
            ofFloat.addListener(new bq8(this, b2));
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
        tub tubVar = this.f.e;
        if (!pe2.T(tubVar) || tubVar.megagroup) {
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

    @Override // yua
    public final void R(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (this.g0) {
            if (i > nm.M(50.0f) && this.c0 && !nm.E && !nm.S1()) {
                if (z) {
                    this.b0 = i;
                    gj7.f1().edit().putInt("kbd_height_land3", this.b0).commit();
                } else {
                    this.a0 = i;
                    gj7.f1().edit().putInt("kbd_height", this.a0).commit();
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
            lq8 lq8Var = this.f0;
            if (lq8Var != null) {
                z2 = lq8Var.getEditField().isFocused() && this.W.c() && i > 0;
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
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.Ei));
        hashSet.add(Integer.valueOf(aje.B6));
        hashSet.add(Integer.valueOf(aje.u6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        String upperCase;
        cke.h(aje.X5, getResourceProvider(), this.actionBar);
        a aVar = this.actionBar;
        int i = aje.A6;
        cke.l(aVar, 1, i, getResourceProvider());
        cke.b(this.actionBar, i, getResourceProvider(), true);
        cke.l(this.actionBar, 3, aje.t8, getResourceProvider());
        byte b = 5;
        cke.l(this.actionBar, 5, i, getResourceProvider());
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        wie wieVar = null;
        boolean z = this.h0;
        if (z) {
            this.actionBar.setTitle(ki6.M0(this.M ? 2131743553 : 2131743521, null));
        } else {
            a aVar2 = this.actionBar;
            if (this.R == 1) {
                aVar2.setTitle(ki6.M0(2131747898, null));
            } else {
                aVar2.setTitle(ki6.M0(2131747899, null));
            }
        }
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && ((ActionBarLayout) jr5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new aq8(this));
        r6 y = this.actionBar.y();
        if (z) {
            upperCase = ki6.M0(this.M ? 2131743554 : 2131743522, null);
        } else {
            upperCase = ki6.M0(2131751676, null).toUpperCase();
        }
        this.a = y.d(1, upperCase);
        this.b = new gq8(this, context);
        zz0 zz0Var = new zz0(this, context, (byte) 4);
        this.e = zz0Var;
        zz0Var.setDelegate(this);
        zz0 zz0Var2 = this.e;
        this.fragmentView = zz0Var2;
        cke.h(aje.U6, null, zz0Var2);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        this.c = new qje(context, wieVar, (byte) 10);
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(h63.h);
        qe3Var.n(350L);
        this.c.setItemAnimator(qe3Var);
        this.c.setVerticalScrollBarEnabled(false);
        ((qe3) this.c.getItemAnimator()).C = false;
        tb6 tb6Var = new tb6(1, false);
        this.d = tb6Var;
        this.c.setLayoutManager(tb6Var);
        new m16(new t30(this, b)).h(this.c);
        frameLayout.addView(this.c, nqh.e(-1, -1, 51));
        this.c.setAdapter(this.b);
        this.c.setOnItemClickListener(new dl4(this, (byte) 22));
        this.c.setOnScrollListener(new rc7(this, (byte) 6));
        zm5 zm5Var = new zm5(context, 4);
        this.h = zm5Var;
        zm5Var.setText(ki6.M0(2131746719, null));
        this.h.setAlpha(0.0f);
        this.h.setVisibility(4);
        frameLayout.addView(this.h, nqh.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        if (this.g0) {
            yv7.e().b(this, yv7.r4);
            enb enbVar = new enb(context, this.currentAccount, null, this.resourceProvider);
            this.U = enbVar;
            enbVar.H = true;
            enbVar.I = true;
            enbVar.setHorizontalPadding(nm.M(24.0f));
            frameLayout.addView(this.U, nqh.e(-2, yv7.p2, 51));
        }
        this.W = new n46(this.e, false, null);
        s0();
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.r4) {
            t54 t54Var = this.V;
            if (t54Var != null) {
                t54Var.T.n1();
            }
            lq8 lq8Var = this.f0;
            if (lq8Var != null) {
                int currentTextColor = lq8Var.getEditField().getCurrentTextColor();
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
            int v0 = aje.v0(null, aje.X5, false);
            if (this.actionBar.D()) {
                v0 = aje.v0(null, aje.q8, false);
            }
            if (ro2.h(v0) > 0.699999988079071d) {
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
        if (view instanceof lq8) {
            nm.i3(new k(((lq8) view).getTextView(), (byte) 5), 300L);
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
            yv7.e().n(this, yv7.r4);
            t54 t54Var = this.V;
            if (t54Var != null) {
                this.e.removeView(t54Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.g0) {
            u0(false);
            enb enbVar = this.U;
            if (enbVar != null) {
                enbVar.f();
            }
            lq8 lq8Var = this.f0;
            if (lq8Var != null) {
                lq8Var.setEmojiButtonVisibility(false);
                this.f0.getTextView().clearFocus();
                nm.x1(this.f0.getEditField());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        gq8 gq8Var = this.b;
        if (gq8Var != null) {
            gq8Var.f();
        }
        nm.a3(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int i;
        p00 p00Var;
        super.onThemeColorsChanged();
        try {
            qje qjeVar = this.c;
            if (qjeVar != null) {
                for (int i2 = 0; i2 < qjeVar.getChildCount(); i2++) {
                    View childAt = qjeVar.getChildAt(i2);
                    kg9 W = qjeVar.W(childAt);
                    if (W != null && (((i = W.f) == 4 || i == 5) && (childAt instanceof lq8) && (p00Var = ((lq8) childAt).d) != null)) {
                        p00Var.setTextColor(aje.q1(p00Var.isEnabled() ? 1.0f : 0.6f, getThemedColor(aje.A6)));
                    }
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void p0() {
        int i;
        enb enbVar = this.U;
        if (enbVar != null) {
            enbVar.setDelegate(null);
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
        ofFloat.addUpdateListener(new ao1(this, f, (byte) 7));
        ofFloat.addListener(new bq8(this, (byte) 0));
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
            osc oscVar = ((TLRPC.TL_messageMediaToDo) messageMedia).todo;
            int i = 0;
            for (int i2 = 0; i2 < Math.min(this.H, charSequenceArr.length); i2++) {
                if (!TextUtils.isEmpty(charSequenceArr[i2])) {
                    i++;
                }
            }
            boolean z4 = (this.M || TextUtils.equals(oscVar.title.text, o82.n0(this.I))) && i == oscVar.list.size();
            if (z4) {
                for (int i3 = 0; i3 < i; i3++) {
                    if (!TextUtils.equals(charSequenceArr[i3].toString(), oscVar.list.get(i3).title.text)) {
                        break;
                    }
                }
            }
            z3 = z4;
        } else {
            boolean isEmpty = TextUtils.isEmpty(o82.n0(this.I));
            if (isEmpty) {
                for (int i4 = 0; i4 < this.H && (isEmpty = TextUtils.isEmpty(o82.n0(charSequenceArr[i4]))); i4++) {
                }
            }
            z3 = isEmpty;
        }
        if (z && !z3) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            boolean z5 = this.h0;
            String M0 = ki6.M0(z5 ? 2131752510 : 2131752516, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(z5 ? 2131752511 : 2131752517, null);
            alertDialog$Builder.j(ki6.M0(2131747145, null), new e58(this, (byte) 13));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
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
                if (!TextUtils.isEmpty(o82.n0(charSequenceArr[i4])) && zArr[i4]) {
                    i++;
                }
                i4++;
            }
        } else {
            i = 0;
        }
        boolean z3 = this.h0;
        if (z3) {
            i2 = getMessagesController().r4.X2.f();
            i3 = getMessagesController().r4.Y2.f();
        } else {
            i2 = yv7.d4;
            i3 = 100;
        }
        if ((TextUtils.isEmpty(o82.n0(this.J)) || this.J.length() <= 200) && !TextUtils.isEmpty(o82.n0(this.I)) && this.I.length() <= i2) {
            int i5 = 0;
            int i6 = 0;
            while (true) {
                if (i5 >= charSequenceArr.length) {
                    break;
                }
                if (!TextUtils.isEmpty(o82.n0(charSequenceArr[i5]))) {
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
                t54 t54Var = this.V;
                t54Var.T.I0();
                t54Var.M.scrollTo(0, 0);
                t54Var.C(1);
                t54Var.U.g1(0, 0);
                this.V.r(false);
                if (z) {
                    this.V.y();
                }
                this.F0 = false;
                C0(0);
            }
            if (z) {
                t54 t54Var2 = this.V;
                if (t54Var2 == null || t54Var2.getVisibility() != 0) {
                    v0();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.V.getMeasuredHeight());
                ofFloat.addUpdateListener(new zp8(this, b));
                ofFloat.addListener(new bq8(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(ib.w);
                ofFloat.start();
            }
        }
    }

    public final void v0() {
        t54 t54Var;
        m02 emojiButton;
        if (!this.T && (t54Var = this.V) != null && t54Var.getVisibility() != 8) {
            lq8 lq8Var = this.f0;
            if (lq8Var != null && (emojiButton = lq8Var.getEmojiButton()) != null) {
                emojiButton.j(k02.e, false);
            }
            this.V.setVisibility(8);
        }
        int i = this.Z;
        this.Z = 0;
        if (i != 0) {
            this.W.a();
        }
    }

    public final void w0(lq8 lq8Var, boolean z) {
        if (this.g0 && z) {
            if (this.f0 == lq8Var && this.T && this.F0) {
                t0();
                this.T = false;
            }
            lq8 lq8Var2 = this.f0;
            this.f0 = lq8Var;
            lq8Var.setEmojiButtonVisibility(true);
            m02 emojiButton = lq8Var.getEmojiButton();
            k02 k02Var = k02.e;
            emojiButton.j(k02Var, false);
            qje qjeVar = this.c;
            View I = qjeVar.I(lq8Var);
            kg9 W = I == null ? null : qjeVar.W(I);
            enb enbVar = this.U;
            if (enbVar != null) {
                enbVar.f();
                enb enbVar2 = this.U;
                if (enbVar2 != null && W != null) {
                    View view = W.a;
                    if ((view instanceof lq8) && enbVar2.getDelegate() != view) {
                        this.U.setDelegate((lq8) view);
                    }
                }
            }
            if (lq8Var2 == null || lq8Var2 == lq8Var) {
                return;
            }
            if (this.T) {
                t0();
                u0(false);
                y0();
            }
            lq8Var2.setEmojiButtonVisibility(false);
            lq8Var2.getEmojiButton().j(k02Var, false);
        }
    }

    public final void x0(lq8 lq8Var) {
        this.f0 = lq8Var;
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
        bv6 bv6Var = this.C0;
        nm.r(bv6Var);
        nm.i3(bv6Var, 100L);
    }

    public final void z0(TLRPC.MessageMedia messageMedia, boolean z) {
        A0(messageMedia, z, -1);
    }
}
