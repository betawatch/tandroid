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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sx8 extends e implements m28, b5b {
    public int A0;
    public int B0;
    public final mj7 C0;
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
    public vxb U;
    public i94 V;
    public ia6 W;
    public boolean X;
    public boolean Y;
    public int Z;
    public t7 a;
    public int a0;
    public qx8 b;
    public int b0;
    public vqd c;
    public boolean c0;
    public vh6 d;
    public int d0;
    public z01 e;
    public boolean e0;
    public final qx1 f;
    public vx8 f0;
    public final boolean g0;
    public ms5 h;
    public final boolean h0;
    public rx8 i0;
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

    public sx8(qx1 qx1Var) {
        super(null);
        this.H = 1;
        this.K = true;
        this.L = false;
        this.N = true;
        this.S = an.M(3.0f);
        this.k0 = -1;
        this.C0 = new mj7(this, (byte) 9);
        this.h0 = true;
        int f = getMessagesController().r4.N3.f();
        this.n = f;
        this.w = new CharSequence[f];
        this.x = new boolean[f];
        this.f = qx1Var;
        this.g0 = aee.h(k5.a(this.currentAccount).a).p();
        this.P = false;
        this.R = (byte) 2;
    }

    public final void A0(TLRPC.MessageMedia messageMedia, boolean z, int i) {
        int i2;
        j8c j8cVar;
        this.D0 = messageMedia;
        this.M = z;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(an.M(16.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_messageMediaToDo.todo.title.text);
            this.I = spannableStringBuilder;
            CharSequence m = o24.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
            this.I = m;
            Spannable O5 = hh7.O5(m, tL_messageMediaToDo.todo.title.entities, textPaint.getFontMetricsInt(), false);
            this.I = O5;
            hh7.b(O5, tL_messageMediaToDo.todo.title.entities, false, false, false, false, 0);
            int size = tL_messageMediaToDo.todo.list.size();
            this.H = size;
            this.y = size;
            this.s = 0;
            this.r = new int[size];
            int i3 = 0;
            while (true) {
                i2 = this.H;
                j8cVar = tL_messageMediaToDo.todo;
                if (i3 >= i2) {
                    break;
                }
                TLRPC.TL_textWithEntities tL_textWithEntities = j8cVar.list.get(i3).title;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                CharSequence[] charSequenceArr = this.w;
                charSequenceArr[i3] = spannableStringBuilder2;
                CharSequence m2 = o24.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0);
                charSequenceArr[i3] = m2;
                Spannable O52 = hh7.O5(m2, tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                charSequenceArr[i3] = O52;
                hh7.b(O52, tL_textWithEntities.entities, false, false, false, false, 0);
                this.r[i3] = tL_messageMediaToDo.todo.list.get(i3).id;
                this.s = Math.max(this.s, this.r[i3]);
                i3++;
            }
            this.N = j8cVar.others_can_complete;
            this.L = j8cVar.others_can_append;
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
        if (view instanceof vx8) {
            vx8 vx8Var = (vx8) view;
            int i3 = this.m0;
            boolean z = this.h0;
            if (i == i3) {
                i2 = z ? getMessagesController().r4.X2.f() : q28.d4;
                CharSequence charSequence = this.I;
                length = i2 - (charSequence != null ? charSequence.length() : 0);
            } else if (i == this.n0) {
                Editable editable = this.J;
                int length2 = editable != null ? editable.length() : 0;
                i2 = q28.d3;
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
                vx8Var.setText2("");
                return;
            }
            vx8Var.setText2(String.format("%d", Integer.valueOf(length)));
            j4b textView2 = vx8Var.getTextView2();
            int i6 = length < 0 ? fqd.j7 : fqd.u6;
            hrd.W(textView2, i6, null);
            textView2.setTag(Integer.valueOf(i6));
        }
    }

    public final void C0(int i) {
        vx8 vx8Var;
        if (this.g0) {
            byte b = 0;
            byte b2 = 1;
            if (i != 1) {
                g22 emojiButton = this.f0.getEmojiButton();
                if (emojiButton != null) {
                    emojiButton.j(e22.e, true);
                }
                i94 i94Var = this.V;
                if (i94Var != null) {
                    this.T = false;
                    this.F0 = false;
                    if (an.D || an.E) {
                        i94Var.setVisibility(8);
                    }
                }
                if (i == 0) {
                    this.Z = 0;
                }
                this.W.a();
                this.e.requestLayout();
                return;
            }
            i94 i94Var2 = this.V;
            boolean z = i94Var2 != null && i94Var2.getVisibility() == 0;
            i94 i94Var3 = this.V;
            if (i94Var3 != null && i94Var3.g1 != aee.w0) {
                this.e.removeView(i94Var3);
                i94Var3 = null;
                this.V = null;
            }
            if (i94Var3 == null) {
                i94 i94Var4 = new i94(null, true, false, false, getParentActivity(), true, null, null, true, this.resourceProvider, false, false);
                this.V = i94Var4;
                i94Var4.z2 = false;
                i94Var4.Y0 = false;
                i94Var4.setVisibility(8);
                if (an.S1()) {
                    this.V.setForseMultiwindowLayout(true);
                }
                this.V.setDelegate(new mx8(this));
                this.e.addView(this.V);
            }
            this.V.setVisibility(0);
            this.T = true;
            i94 i94Var5 = this.V;
            if (this.a0 <= 0) {
                if (an.S1()) {
                    this.a0 = an.M(150.0f);
                } else {
                    this.a0 = wp7.f1().getInt("kbd_height", an.M(200.0f));
                }
            }
            int i2 = this.b0;
            if (i2 <= 0) {
                if (an.S1()) {
                    i2 = an.M(150.0f);
                    this.b0 = i2;
                } else {
                    i2 = wp7.f1().getInt("kbd_height_land3", an.M(200.0f));
                    this.b0 = i2;
                }
            }
            Point point = an.q;
            if (point.x <= point.y) {
                i2 = this.a0;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) i94Var5.getLayoutParams();
            layoutParams.height = i2;
            i94Var5.setLayoutParams(layoutParams);
            if (!an.E && !an.S1() && (vx8Var = this.f0) != null) {
                an.x1(vx8Var.getEditField());
            }
            this.Z = i2;
            this.W.a();
            this.e.requestLayout();
            g22 emojiButton2 = this.f0.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(e22.d, true);
            }
            if (z || this.c0) {
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Z, 0.0f);
            ofFloat.addUpdateListener(new jx8(this, b));
            ofFloat.addListener(new lx8(this, b2));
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
        TLRPC.Chat chat = this.f.e;
        if (!xg2.T(chat) || chat.megagroup) {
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

    @Override // b5b
    public final void Q(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (this.g0) {
            if (i > an.M(50.0f) && this.c0 && !an.E && !an.S1()) {
                if (z) {
                    this.b0 = i;
                    wp7.f1().edit().putInt("kbd_height_land3", this.b0).commit();
                } else {
                    this.a0 = i;
                    wp7.f1().edit().putInt("kbd_height", this.a0).commit();
                }
            }
            if (this.T) {
                int i2 = z ? this.b0 : this.a0;
                if (this.F0) {
                    i2 += an.M(120.0f);
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
                int i3 = layoutParams.width;
                int i4 = an.q.x;
                if (i3 != i4 || layoutParams.height != i2 || this.E0 != this.F0) {
                    layoutParams.width = i4;
                    layoutParams.height = i2;
                    this.V.setLayoutParams(layoutParams);
                    this.Z = layoutParams.height;
                    this.W.a();
                    this.e.requestLayout();
                    boolean z4 = this.E0;
                    if (z4 != this.F0) {
                        q0(z4 ? -an.M(120.0f) : an.M(120.0f));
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
            vx8 vx8Var = this.f0;
            if (vx8Var != null) {
                z2 = vx8Var.getEditField().isFocused() && this.W.c() && i > 0;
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
                an.r(this.C0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.c6));
        hashSet.add(Integer.valueOf(fqd.t6));
        hashSet.add(Integer.valueOf(fqd.Ei));
        hashSet.add(Integer.valueOf(fqd.B6));
        hashSet.add(Integer.valueOf(fqd.u6));
        hashSet.add(Integer.valueOf(fqd.F6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        String upperCase;
        hrd.h(fqd.X5, getResourceProvider(), this.actionBar);
        a aVar = this.actionBar;
        int i = fqd.A6;
        hrd.l(aVar, 1, i, getResourceProvider());
        hrd.b(this.actionBar, i, getResourceProvider(), true);
        hrd.l(this.actionBar, 3, fqd.t8, getResourceProvider());
        byte b = 5;
        hrd.l(this.actionBar, 5, i, getResourceProvider());
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        bqd bqdVar = null;
        boolean z = this.h0;
        if (z) {
            this.actionBar.setTitle(oo6.M0(this.M ? 2131743553 : 2131743521, null));
        } else {
            a aVar2 = this.actionBar;
            if (this.R == 1) {
                aVar2.setTitle(oo6.M0(2131747898, null));
            } else {
                aVar2.setTitle(oo6.M0(2131747899, null));
            }
        }
        ww5 ww5Var = this.parentLayout;
        if (ww5Var != null && ((ActionBarLayout) ww5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new kx8(this));
        s6 y = this.actionBar.y();
        if (z) {
            upperCase = oo6.M0(this.M ? 2131743554 : 2131743522, null);
        } else {
            upperCase = oo6.M0(2131751676, null).toUpperCase();
        }
        this.a = y.d(1, upperCase);
        this.b = new qx8(this, context);
        z01 z01Var = new z01(this, context, (byte) 4);
        this.e = z01Var;
        z01Var.setDelegate(this);
        z01 z01Var2 = this.e;
        this.fragmentView = z01Var2;
        hrd.h(fqd.U6, null, z01Var2);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        this.c = new vqd(context, bqdVar, (byte) 10);
        kh3 kh3Var = new kh3();
        kh3Var.m = false;
        kh3Var.C = false;
        kh3Var.o(c93.h);
        kh3Var.n(350L);
        this.c.setItemAnimator(kh3Var);
        this.c.setVerticalScrollBarEnabled(false);
        ((kh3) this.c.getItemAnimator()).C = false;
        vh6 vh6Var = new vh6(1, false);
        this.d = vh6Var;
        this.c.setLayoutManager(vh6Var);
        new c76(new i40(this, b)).h(this.c);
        frameLayout.addView(this.c, hyg.e(-1, -1, 51));
        this.c.setAdapter(this.b);
        this.c.setOnItemClickListener(new to4(this, (byte) 22));
        this.c.setOnScrollListener(new nj7(this, b));
        ms5 ms5Var = new ms5(context, 4);
        this.h = ms5Var;
        ms5Var.setText(oo6.M0(2131746719, null));
        this.h.setAlpha(0.0f);
        this.h.setVisibility(4);
        frameLayout.addView(this.h, hyg.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        if (this.g0) {
            q28.e().b(this, q28.r4);
            vxb vxbVar = new vxb(context, this.currentAccount, null, this.resourceProvider);
            this.U = vxbVar;
            vxbVar.H = true;
            vxbVar.I = true;
            vxbVar.setHorizontalPadding(an.M(24.0f));
            frameLayout.addView(this.U, hyg.e(-2, q28.p2, 51));
        }
        this.W = new ia6(this.e, false, null);
        s0();
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.r4) {
            i94 i94Var = this.V;
            if (i94Var != null) {
                i94Var.T.n1();
            }
            vx8 vx8Var = this.f0;
            if (vx8Var != null) {
                int currentTextColor = vx8Var.getEditField().getCurrentTextColor();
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
            int v0 = fqd.v0(null, fqd.X5, false);
            if (this.actionBar.D()) {
                v0 = fqd.v0(null, fqd.q8, false);
            }
            if (fr2.h(v0) > 0.699999988079071d) {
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
        if (view instanceof vx8) {
            an.i3(new k(((vx8) view).getTextView(), (byte) 5), 300L);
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
            q28.e().n(this, q28.r4);
            i94 i94Var = this.V;
            if (i94Var != null) {
                this.e.removeView(i94Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.g0) {
            u0(false);
            vxb vxbVar = this.U;
            if (vxbVar != null) {
                vxbVar.f();
            }
            vx8 vx8Var = this.f0;
            if (vx8Var != null) {
                vx8Var.setEmojiButtonVisibility(false);
                this.f0.getTextView().clearFocus();
                an.x1(this.f0.getEditField());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        qx8 qx8Var = this.b;
        if (qx8Var != null) {
            qx8Var.f();
        }
        an.a3(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int i;
        e10 e10Var;
        super.onThemeColorsChanged();
        try {
            vqd vqdVar = this.c;
            if (vqdVar != null) {
                for (int i2 = 0; i2 < vqdVar.getChildCount(); i2++) {
                    View childAt = vqdVar.getChildAt(i2);
                    qo9 W = vqdVar.W(childAt);
                    if (W != null && (((i = W.f) == 4 || i == 5) && (childAt instanceof vx8) && (e10Var = ((vx8) childAt).d) != null)) {
                        e10Var.setTextColor(fqd.q1(e10Var.isEnabled() ? 1.0f : 0.6f, getThemedColor(fqd.A6)));
                    }
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void p0() {
        int i;
        vxb vxbVar = this.U;
        if (vxbVar != null) {
            vxbVar.setDelegate(null);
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
        ofFloat.addUpdateListener(new kp1(this, f, (byte) 7));
        ofFloat.addListener(new lx8(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(kb.w);
        ofFloat.start();
    }

    public final boolean r0(boolean z) {
        TLRPC.MessageMedia messageMedia = this.D0;
        boolean z2 = messageMedia instanceof TLRPC.TL_messageMediaToDo;
        CharSequence[] charSequenceArr = this.w;
        boolean z3 = false;
        if (z2) {
            j8c j8cVar = ((TLRPC.TL_messageMediaToDo) messageMedia).todo;
            int i = 0;
            for (int i2 = 0; i2 < Math.min(this.H, charSequenceArr.length); i2++) {
                if (!TextUtils.isEmpty(charSequenceArr[i2])) {
                    i++;
                }
            }
            boolean z4 = (this.M || TextUtils.equals(j8cVar.title.text, na2.n0(this.I))) && i == j8cVar.list.size();
            if (z4) {
                for (int i3 = 0; i3 < i; i3++) {
                    if (!TextUtils.equals(charSequenceArr[i3].toString(), j8cVar.list.get(i3).title.text)) {
                        break;
                    }
                }
            }
            z3 = z4;
        } else {
            boolean isEmpty = TextUtils.isEmpty(na2.n0(this.I));
            if (isEmpty) {
                for (int i4 = 0; i4 < this.H && (isEmpty = TextUtils.isEmpty(na2.n0(charSequenceArr[i4]))); i4++) {
                }
            }
            z3 = isEmpty;
        }
        if (z && !z3) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            boolean z5 = this.h0;
            String M0 = oo6.M0(z5 ? 2131752510 : 2131752516, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = oo6.M0(z5 ? 2131752511 : 2131752517, null);
            alertDialog$Builder.j(oo6.M0(2131747145, null), new yb8(this, (byte) 13));
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
            showDialog(dfVar);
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
                if (!TextUtils.isEmpty(na2.n0(charSequenceArr[i4])) && zArr[i4]) {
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
            i2 = q28.d4;
            i3 = 100;
        }
        if ((TextUtils.isEmpty(na2.n0(this.J)) || this.J.length() <= 200) && !TextUtils.isEmpty(na2.n0(this.I)) && this.I.length() <= i2) {
            int i5 = 0;
            int i6 = 0;
            while (true) {
                if (i5 >= charSequenceArr.length) {
                    break;
                }
                if (!TextUtils.isEmpty(na2.n0(charSequenceArr[i5]))) {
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
            layoutParams.height -= an.M(120.0f);
            this.V.setLayoutParams(layoutParams);
            this.Z = layoutParams.height;
            this.E0 = this.F0;
            this.F0 = false;
            q0(-an.M(120.0f));
        }
    }

    public final void u0(boolean z) {
        if (this.g0) {
            byte b = 1;
            if (this.T) {
                i94 i94Var = this.V;
                i94Var.T.I0();
                i94Var.M.scrollTo(0, 0);
                i94Var.C(1);
                i94Var.U.g1(0, 0);
                this.V.r(false);
                if (z) {
                    this.V.y();
                }
                this.F0 = false;
                C0(0);
            }
            if (z) {
                i94 i94Var2 = this.V;
                if (i94Var2 == null || i94Var2.getVisibility() != 0) {
                    v0();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.V.getMeasuredHeight());
                ofFloat.addUpdateListener(new jx8(this, b));
                ofFloat.addListener(new lx8(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
            }
        }
    }

    public final void v0() {
        i94 i94Var;
        g22 emojiButton;
        if (!this.T && (i94Var = this.V) != null && i94Var.getVisibility() != 8) {
            vx8 vx8Var = this.f0;
            if (vx8Var != null && (emojiButton = vx8Var.getEmojiButton()) != null) {
                emojiButton.j(e22.e, false);
            }
            this.V.setVisibility(8);
        }
        int i = this.Z;
        this.Z = 0;
        if (i != 0) {
            this.W.a();
        }
    }

    public final void w0(vx8 vx8Var, boolean z) {
        if (this.g0 && z) {
            if (this.f0 == vx8Var && this.T && this.F0) {
                t0();
                this.T = false;
            }
            vx8 vx8Var2 = this.f0;
            this.f0 = vx8Var;
            vx8Var.setEmojiButtonVisibility(true);
            g22 emojiButton = vx8Var.getEmojiButton();
            e22 e22Var = e22.e;
            emojiButton.j(e22Var, false);
            vqd vqdVar = this.c;
            View I = vqdVar.I(vx8Var);
            qo9 W = I == null ? null : vqdVar.W(I);
            vxb vxbVar = this.U;
            if (vxbVar != null) {
                vxbVar.f();
                vxb vxbVar2 = this.U;
                if (vxbVar2 != null && W != null) {
                    View view = W.a;
                    if ((view instanceof vx8) && vxbVar2.getDelegate() != view) {
                        this.U.setDelegate((vx8) view);
                    }
                }
            }
            if (vx8Var2 == null || vx8Var2 == vx8Var) {
                return;
            }
            if (this.T) {
                t0();
                u0(false);
                y0();
            }
            vx8Var2.setEmojiButtonVisibility(false);
            vx8Var2.getEmojiButton().j(e22Var, false);
        }
    }

    public final void x0(vx8 vx8Var) {
        this.f0 = vx8Var;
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
        an.J3(editField);
        C0(an.D ? 0 : 2);
        if (an.D || this.c0 || an.E || an.S1()) {
            return;
        }
        this.X = true;
        mj7 mj7Var = this.C0;
        an.r(mj7Var);
        an.i3(mj7Var, 100L);
    }

    public final void z0(TLRPC.MessageMedia messageMedia, boolean z) {
        A0(messageMedia, z, -1);
    }
}
