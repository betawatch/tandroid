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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class sy8 extends e implements a38, a6b {
    public int A0;
    public int B0;
    public final ak7 C0;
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
    public czb U;
    public j94 V;
    public ka6 W;
    public boolean X;
    public boolean Y;
    public int Z;
    public t7 a;
    public int a0;
    public qy8 b;
    public int b0;
    public esd c;
    public boolean c0;
    public xh6 d;
    public int d0;
    public z01 e;
    public boolean e0;
    public final rx1 f;
    public vy8 f0;
    public final boolean g0;
    public os5 h;
    public final boolean h0;
    public ry8 i0;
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

    public sy8(rx1 rx1Var) {
        super(null);
        this.H = 1;
        this.K = true;
        this.L = false;
        this.N = true;
        this.S = an.M(3.0f);
        this.k0 = -1;
        this.C0 = new ak7(this, (byte) 9);
        this.h0 = true;
        int f = getMessagesController().r4.O3.f();
        this.n = f;
        this.w = new CharSequence[f];
        this.x = new boolean[f];
        this.f = rx1Var;
        this.g0 = mfe.h(k5.a(this.currentAccount).a).p();
        this.P = false;
        this.R = (byte) 2;
    }

    public final void A0(TLRPC.MessageMedia messageMedia, boolean z, int i) {
        int i2;
        r9c r9cVar;
        this.D0 = messageMedia;
        this.M = z;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(an.M(16.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_messageMediaToDo.todo.title.text);
            this.I = spannableStringBuilder;
            CharSequence m = p24.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
            this.I = m;
            Spannable O5 = vh7.O5(m, tL_messageMediaToDo.todo.title.entities, textPaint.getFontMetricsInt(), false);
            this.I = O5;
            vh7.b(O5, tL_messageMediaToDo.todo.title.entities, false, false, false, false, 0);
            int size = tL_messageMediaToDo.todo.list.size();
            this.H = size;
            this.y = size;
            this.s = 0;
            this.r = new int[size];
            int i3 = 0;
            while (true) {
                i2 = this.H;
                r9cVar = tL_messageMediaToDo.todo;
                if (i3 >= i2) {
                    break;
                }
                TLRPC.TL_textWithEntities tL_textWithEntities = r9cVar.list.get(i3).title;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                CharSequence[] charSequenceArr = this.w;
                charSequenceArr[i3] = spannableStringBuilder2;
                CharSequence m2 = p24.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0);
                charSequenceArr[i3] = m2;
                Spannable O52 = vh7.O5(m2, tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                charSequenceArr[i3] = O52;
                vh7.b(O52, tL_textWithEntities.entities, false, false, false, false, 0);
                this.r[i3] = tL_messageMediaToDo.todo.list.get(i3).id;
                this.s = Math.max(this.s, this.r[i3]);
                i3++;
            }
            this.N = r9cVar.others_can_complete;
            this.L = r9cVar.others_can_append;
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
        if (view instanceof vy8) {
            vy8 vy8Var = (vy8) view;
            int i3 = this.m0;
            boolean z = this.h0;
            if (i == i3) {
                i2 = z ? getMessagesController().r4.Y2.f() : e38.d4;
                CharSequence charSequence = this.I;
                length = i2 - (charSequence != null ? charSequence.length() : 0);
            } else if (i == this.n0) {
                Editable editable = this.J;
                int length2 = editable != null ? editable.length() : 0;
                i2 = e38.d3;
                length = 200 - length2;
            } else {
                int i4 = this.r0;
                if (i < i4 || i >= this.H + i4) {
                    return;
                }
                int i5 = i - i4;
                int f = z ? getMessagesController().r4.Z2.f() : 100;
                CharSequence charSequence2 = this.w[i5];
                length = f - (charSequence2 != null ? charSequence2.length() : 0);
                i2 = f;
            }
            float f2 = i2;
            if (length > f2 - (0.7f * f2)) {
                vy8Var.setText2("");
                return;
            }
            vy8Var.setText2(String.format("%d", Integer.valueOf(length)));
            i5b textView2 = vy8Var.getTextView2();
            int i6 = length < 0 ? ord.j7 : ord.u6;
            qsd.W(textView2, i6, null);
            textView2.setTag(Integer.valueOf(i6));
        }
    }

    public final void C0(int i) {
        vy8 vy8Var;
        if (this.g0) {
            byte b = 0;
            byte b2 = 1;
            if (i != 1) {
                h22 emojiButton = this.f0.getEmojiButton();
                if (emojiButton != null) {
                    emojiButton.j(f22.e, true);
                }
                j94 j94Var = this.V;
                if (j94Var != null) {
                    this.T = false;
                    this.F0 = false;
                    if (an.D || an.E) {
                        j94Var.setVisibility(8);
                    }
                }
                if (i == 0) {
                    this.Z = 0;
                }
                this.W.a();
                this.e.requestLayout();
                return;
            }
            j94 j94Var2 = this.V;
            boolean z = j94Var2 != null && j94Var2.getVisibility() == 0;
            j94 j94Var3 = this.V;
            if (j94Var3 != null && j94Var3.g1 != mfe.w0) {
                this.e.removeView(j94Var3);
                j94Var3 = null;
                this.V = null;
            }
            if (j94Var3 == null) {
                j94 j94Var4 = new j94(null, true, false, false, getParentActivity(), true, null, null, true, this.resourceProvider, false, false);
                this.V = j94Var4;
                j94Var4.z2 = false;
                j94Var4.Y0 = false;
                j94Var4.setVisibility(8);
                if (an.S1()) {
                    this.V.setForseMultiwindowLayout(true);
                }
                this.V.setDelegate(new my8(this));
                this.e.addView(this.V);
            }
            this.V.setVisibility(0);
            this.T = true;
            j94 j94Var5 = this.V;
            if (this.a0 <= 0) {
                if (an.S1()) {
                    this.a0 = an.M(150.0f);
                } else {
                    this.a0 = kq7.f1().getInt("kbd_height", an.M(200.0f));
                }
            }
            int i2 = this.b0;
            if (i2 <= 0) {
                if (an.S1()) {
                    i2 = an.M(150.0f);
                    this.b0 = i2;
                } else {
                    i2 = kq7.f1().getInt("kbd_height_land3", an.M(200.0f));
                    this.b0 = i2;
                }
            }
            Point point = an.q;
            if (point.x <= point.y) {
                i2 = this.a0;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) j94Var5.getLayoutParams();
            layoutParams.height = i2;
            j94Var5.setLayoutParams(layoutParams);
            if (!an.E && !an.S1() && (vy8Var = this.f0) != null) {
                an.x1(vy8Var.getEditField());
            }
            this.Z = i2;
            this.W.a();
            this.e.requestLayout();
            h22 emojiButton2 = this.f0.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(f22.d, true);
            }
            if (z || this.c0) {
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Z, 0.0f);
            ofFloat.addUpdateListener(new jy8(this, b));
            ofFloat.addListener(new ly8(this, b2));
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
        if (!yg2.T(chat) || chat.megagroup) {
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

    @Override // a6b
    public final void Q(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (this.g0) {
            if (i > an.M(50.0f) && this.c0 && !an.E && !an.S1()) {
                if (z) {
                    this.b0 = i;
                    kq7.f1().edit().putInt("kbd_height_land3", this.b0).commit();
                } else {
                    this.a0 = i;
                    kq7.f1().edit().putInt("kbd_height", this.a0).commit();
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
            vy8 vy8Var = this.f0;
            if (vy8Var != null) {
                z2 = vy8Var.getEditField().isFocused() && this.W.c() && i > 0;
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
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.Ei));
        hashSet.add(Integer.valueOf(ord.B6));
        hashSet.add(Integer.valueOf(ord.u6));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        String upperCase;
        qsd.h(ord.X5, getResourceProvider(), this.actionBar);
        a aVar = this.actionBar;
        int i = ord.A6;
        qsd.l(aVar, 1, i, getResourceProvider());
        qsd.b(this.actionBar, i, getResourceProvider(), true);
        qsd.l(this.actionBar, 3, ord.t8, getResourceProvider());
        byte b = 5;
        qsd.l(this.actionBar, 5, i, getResourceProvider());
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        krd krdVar = null;
        boolean z = this.h0;
        if (z) {
            this.actionBar.setTitle(qo6.M0(this.M ? 2131743553 : 2131743521, null));
        } else {
            a aVar2 = this.actionBar;
            if (this.R == 1) {
                aVar2.setTitle(qo6.M0(2131747898, null));
            } else {
                aVar2.setTitle(qo6.M0(2131747899, null));
            }
        }
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && ((ActionBarLayout) yw5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new ky8(this));
        s6 y = this.actionBar.y();
        if (z) {
            upperCase = qo6.M0(this.M ? 2131743554 : 2131743522, null);
        } else {
            upperCase = qo6.M0(2131751676, null).toUpperCase();
        }
        this.a = y.d(1, upperCase);
        this.b = new qy8(this, context);
        z01 z01Var = new z01(this, context, (byte) 4);
        this.e = z01Var;
        z01Var.setDelegate(this);
        z01 z01Var2 = this.e;
        this.fragmentView = z01Var2;
        qsd.h(ord.U6, null, z01Var2);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        this.c = new esd(context, krdVar, (byte) 10);
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        lh3Var.o(d93.h);
        lh3Var.n(350L);
        this.c.setItemAnimator(lh3Var);
        this.c.setVerticalScrollBarEnabled(false);
        ((lh3) this.c.getItemAnimator()).C = false;
        xh6 xh6Var = new xh6(1, false);
        this.d = xh6Var;
        this.c.setLayoutManager(xh6Var);
        new e76(new i40(this, b)).h(this.c);
        frameLayout.addView(this.c, tzg.e(-1, -1, 51));
        this.c.setAdapter(this.b);
        this.c.setOnItemClickListener(new uo4(this, (byte) 22));
        this.c.setOnScrollListener(new bk7(this, b));
        os5 os5Var = new os5(context, 4);
        this.h = os5Var;
        os5Var.setText(qo6.M0(2131746719, null));
        this.h.setAlpha(0.0f);
        this.h.setVisibility(4);
        frameLayout.addView(this.h, tzg.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        if (this.g0) {
            e38.e().b(this, e38.r4);
            czb czbVar = new czb(context, this.currentAccount, null, this.resourceProvider);
            this.U = czbVar;
            czbVar.H = true;
            czbVar.I = true;
            czbVar.setHorizontalPadding(an.M(24.0f));
            frameLayout.addView(this.U, tzg.e(-2, e38.p2, 51));
        }
        this.W = new ka6(this.e, false, null);
        s0();
        return this.fragmentView;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.r4) {
            j94 j94Var = this.V;
            if (j94Var != null) {
                j94Var.T.n1();
            }
            vy8 vy8Var = this.f0;
            if (vy8Var != null) {
                int currentTextColor = vy8Var.getEditField().getCurrentTextColor();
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
            int v0 = ord.v0(null, ord.X5, false);
            if (this.actionBar.D()) {
                v0 = ord.v0(null, ord.q8, false);
            }
            if (gr2.h(v0) > 0.699999988079071d) {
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
        if (view instanceof vy8) {
            an.i3(new k(((vy8) view).getTextView(), (byte) 5), 300L);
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
            e38.e().n(this, e38.r4);
            j94 j94Var = this.V;
            if (j94Var != null) {
                this.e.removeView(j94Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.g0) {
            u0(false);
            czb czbVar = this.U;
            if (czbVar != null) {
                czbVar.f();
            }
            vy8 vy8Var = this.f0;
            if (vy8Var != null) {
                vy8Var.setEmojiButtonVisibility(false);
                this.f0.getTextView().clearFocus();
                an.x1(this.f0.getEditField());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        qy8 qy8Var = this.b;
        if (qy8Var != null) {
            qy8Var.f();
        }
        an.a3(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int i;
        e10 e10Var;
        super.onThemeColorsChanged();
        try {
            esd esdVar = this.c;
            if (esdVar != null) {
                for (int i2 = 0; i2 < esdVar.getChildCount(); i2++) {
                    View childAt = esdVar.getChildAt(i2);
                    pp9 W = esdVar.W(childAt);
                    if (W != null && (((i = W.f) == 4 || i == 5) && (childAt instanceof vy8) && (e10Var = ((vy8) childAt).d) != null)) {
                        e10Var.setTextColor(ord.q1(e10Var.isEnabled() ? 1.0f : 0.6f, getThemedColor(ord.A6)));
                    }
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void p0() {
        int i;
        czb czbVar = this.U;
        if (czbVar != null) {
            czbVar.setDelegate(null);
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
        ofFloat.addUpdateListener(new lp1(this, f, (byte) 7));
        ofFloat.addListener(new ly8(this, (byte) 0));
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
            r9c r9cVar = ((TLRPC.TL_messageMediaToDo) messageMedia).todo;
            int i = 0;
            for (int i2 = 0; i2 < Math.min(this.H, charSequenceArr.length); i2++) {
                if (!TextUtils.isEmpty(charSequenceArr[i2])) {
                    i++;
                }
            }
            boolean z4 = (this.M || TextUtils.equals(r9cVar.title.text, oa2.n0(this.I))) && i == r9cVar.list.size();
            if (z4) {
                for (int i3 = 0; i3 < i; i3++) {
                    if (!TextUtils.equals(charSequenceArr[i3].toString(), r9cVar.list.get(i3).title.text)) {
                        break;
                    }
                }
            }
            z3 = z4;
        } else {
            boolean isEmpty = TextUtils.isEmpty(oa2.n0(this.I));
            if (isEmpty) {
                for (int i4 = 0; i4 < this.H && (isEmpty = TextUtils.isEmpty(oa2.n0(charSequenceArr[i4]))); i4++) {
                }
            }
            z3 = isEmpty;
        }
        if (z && !z3) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            boolean z5 = this.h0;
            String M0 = qo6.M0(z5 ? 2131752510 : 2131752516, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.M0(z5 ? 2131752511 : 2131752517, null);
            alertDialog$Builder.j(qo6.M0(2131747145, null), new ha8(this, (byte) 15));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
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
                if (!TextUtils.isEmpty(oa2.n0(charSequenceArr[i4])) && zArr[i4]) {
                    i++;
                }
                i4++;
            }
        } else {
            i = 0;
        }
        boolean z3 = this.h0;
        if (z3) {
            i2 = getMessagesController().r4.Y2.f();
            i3 = getMessagesController().r4.Z2.f();
        } else {
            i2 = e38.d4;
            i3 = 100;
        }
        if ((TextUtils.isEmpty(oa2.n0(this.J)) || this.J.length() <= 200) && !TextUtils.isEmpty(oa2.n0(this.I)) && this.I.length() <= i2) {
            int i5 = 0;
            int i6 = 0;
            while (true) {
                if (i5 >= charSequenceArr.length) {
                    break;
                }
                if (!TextUtils.isEmpty(oa2.n0(charSequenceArr[i5]))) {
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
                j94 j94Var = this.V;
                j94Var.T.I0();
                j94Var.M.scrollTo(0, 0);
                j94Var.C(1);
                j94Var.U.g1(0, 0);
                this.V.r(false);
                if (z) {
                    this.V.y();
                }
                this.F0 = false;
                C0(0);
            }
            if (z) {
                j94 j94Var2 = this.V;
                if (j94Var2 == null || j94Var2.getVisibility() != 0) {
                    v0();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.V.getMeasuredHeight());
                ofFloat.addUpdateListener(new jy8(this, b));
                ofFloat.addListener(new ly8(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
            }
        }
    }

    public final void v0() {
        j94 j94Var;
        h22 emojiButton;
        if (!this.T && (j94Var = this.V) != null && j94Var.getVisibility() != 8) {
            vy8 vy8Var = this.f0;
            if (vy8Var != null && (emojiButton = vy8Var.getEmojiButton()) != null) {
                emojiButton.j(f22.e, false);
            }
            this.V.setVisibility(8);
        }
        int i = this.Z;
        this.Z = 0;
        if (i != 0) {
            this.W.a();
        }
    }

    public final void w0(vy8 vy8Var, boolean z) {
        if (this.g0 && z) {
            if (this.f0 == vy8Var && this.T && this.F0) {
                t0();
                this.T = false;
            }
            vy8 vy8Var2 = this.f0;
            this.f0 = vy8Var;
            vy8Var.setEmojiButtonVisibility(true);
            h22 emojiButton = vy8Var.getEmojiButton();
            f22 f22Var = f22.e;
            emojiButton.j(f22Var, false);
            esd esdVar = this.c;
            View I = esdVar.I(vy8Var);
            pp9 W = I == null ? null : esdVar.W(I);
            czb czbVar = this.U;
            if (czbVar != null) {
                czbVar.f();
                czb czbVar2 = this.U;
                if (czbVar2 != null && W != null) {
                    View view = W.a;
                    if ((view instanceof vy8) && czbVar2.getDelegate() != view) {
                        this.U.setDelegate((vy8) view);
                    }
                }
            }
            if (vy8Var2 == null || vy8Var2 == vy8Var) {
                return;
            }
            if (this.T) {
                t0();
                u0(false);
                y0();
            }
            vy8Var2.setEmojiButtonVisibility(false);
            vy8Var2.getEmojiButton().j(f22Var, false);
        }
    }

    public final void x0(vy8 vy8Var) {
        this.f0 = vy8Var;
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
        ak7 ak7Var = this.C0;
        an.r(ak7Var);
        an.i3(ak7Var, 100L);
    }

    public final void z0(TLRPC.MessageMedia messageMedia, boolean z) {
        A0(messageMedia, z, -1);
    }
}
