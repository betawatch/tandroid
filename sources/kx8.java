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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class kx8 extends e implements r18, k4b {
    public int A0;
    public int B0;
    public final zi7 C0;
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
    public gxb U;
    public i84 V;
    public k96 W;
    public boolean X;
    public boolean Y;
    public int Z;
    public t7 a;
    public int a0;
    public ix8 b;
    public int b0;
    public a7c c;
    public boolean c0;
    public ug6 d;
    public int d0;
    public f01 e;
    public boolean e0;
    public final zw1 f;
    public nx8 f0;
    public final boolean g0;
    public qr5 h;
    public final boolean h0;
    public jx8 i0;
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

    public kx8(zw1 zw1Var) {
        super(null);
        this.H = 1;
        this.K = true;
        this.L = false;
        this.N = true;
        this.S = cm.M(3.0f);
        this.k0 = -1;
        this.C0 = new zi7(this, (byte) 9);
        this.h0 = true;
        int f = getMessagesController().q4.H3.f();
        this.n = f;
        this.w = new CharSequence[f];
        this.x = new boolean[f];
        this.f = zw1Var;
        this.g0 = ztc.h(k5.a(this.currentAccount).a).p();
        this.P = false;
        this.R = (byte) 2;
    }

    public final void A0(TLRPC.MessageMedia messageMedia, boolean z, int i) {
        int i2;
        TLRPC.TodoList todoList;
        this.D0 = messageMedia;
        this.M = z;
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(cm.M(16.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_messageMediaToDo.todo.title.text);
            this.I = spannableStringBuilder;
            CharSequence m = m14.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
            this.I = m;
            Spannable H5 = ug7.H5(m, tL_messageMediaToDo.todo.title.entities, textPaint.getFontMetricsInt(), false);
            this.I = H5;
            ug7.b(H5, tL_messageMediaToDo.todo.title.entities, false, false, false, false, 0);
            int size = tL_messageMediaToDo.todo.list.size();
            this.H = size;
            this.y = size;
            this.s = 0;
            this.r = new int[size];
            int i3 = 0;
            while (true) {
                i2 = this.H;
                todoList = tL_messageMediaToDo.todo;
                if (i3 >= i2) {
                    break;
                }
                TLRPC.TL_textWithEntities tL_textWithEntities = todoList.list.get(i3).title;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                CharSequence[] charSequenceArr = this.w;
                charSequenceArr[i3] = spannableStringBuilder2;
                CharSequence m2 = m14.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0);
                charSequenceArr[i3] = m2;
                Spannable H52 = ug7.H5(m2, tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                charSequenceArr[i3] = H52;
                ug7.b(H52, tL_textWithEntities.entities, false, false, false, false, 0);
                this.r[i3] = tL_messageMediaToDo.todo.list.get(i3).id;
                this.s = Math.max(this.s, this.r[i3]);
                i3++;
            }
            this.N = todoList.others_can_complete;
            this.L = todoList.others_can_append;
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
        if (view instanceof nx8) {
            nx8 nx8Var = (nx8) view;
            int i3 = this.m0;
            boolean z = this.h0;
            if (i == i3) {
                i2 = z ? getMessagesController().q4.R2.f() : v18.d4;
                CharSequence charSequence = this.I;
                length = i2 - (charSequence != null ? charSequence.length() : 0);
            } else if (i == this.n0) {
                Editable editable = this.J;
                int length2 = editable != null ? editable.length() : 0;
                i2 = v18.d3;
                length = 200 - length2;
            } else {
                int i4 = this.r0;
                if (i < i4 || i >= this.H + i4) {
                    return;
                }
                int i5 = i - i4;
                int f = z ? getMessagesController().q4.S2.f() : 100;
                CharSequence charSequence2 = this.w[i5];
                length = f - (charSequence2 != null ? charSequence2.length() : 0);
                i2 = f;
            }
            float f2 = i2;
            if (length > f2 - (0.7f * f2)) {
                nx8Var.setText2("");
                return;
            }
            nx8Var.setText2(String.format("%d", Integer.valueOf(length)));
            t3b textView2 = nx8Var.getTextView2();
            int i6 = length < 0 ? j6c.j7 : j6c.u6;
            m7c.W(textView2, i6, null);
            textView2.setTag(Integer.valueOf(i6));
        }
    }

    public final void C0(int i) {
        nx8 nx8Var;
        if (this.g0) {
            byte b = 0;
            byte b2 = 1;
            if (i != 1) {
                r12 emojiButton = this.f0.getEmojiButton();
                if (emojiButton != null) {
                    emojiButton.j(p12.e, true);
                }
                i84 i84Var = this.V;
                if (i84Var != null) {
                    this.T = false;
                    this.F0 = false;
                    if (cm.D || cm.E) {
                        i84Var.setVisibility(8);
                    }
                }
                if (i == 0) {
                    this.Z = 0;
                }
                this.W.a();
                this.e.requestLayout();
                return;
            }
            i84 i84Var2 = this.V;
            boolean z = i84Var2 != null && i84Var2.getVisibility() == 0;
            i84 i84Var3 = this.V;
            if (i84Var3 != null && i84Var3.g1 != ztc.w0) {
                this.e.removeView(i84Var3);
                i84Var3 = null;
                this.V = null;
            }
            if (i84Var3 == null) {
                i84 i84Var4 = new i84(null, true, false, false, getParentActivity(), true, null, null, true, this.resourceProvider, false, false);
                this.V = i84Var4;
                i84Var4.z2 = false;
                i84Var4.Y0 = false;
                i84Var4.setVisibility(8);
                if (cm.R1()) {
                    this.V.setForseMultiwindowLayout(true);
                }
                this.V.setDelegate(new ex8(this));
                this.e.addView(this.V);
            }
            this.V.setVisibility(0);
            this.T = true;
            i84 i84Var5 = this.V;
            if (this.a0 <= 0) {
                if (cm.R1()) {
                    this.a0 = cm.M(150.0f);
                } else {
                    this.a0 = ep7.d1().getInt("kbd_height", cm.M(200.0f));
                }
            }
            int i2 = this.b0;
            if (i2 <= 0) {
                if (cm.R1()) {
                    i2 = cm.M(150.0f);
                    this.b0 = i2;
                } else {
                    i2 = ep7.d1().getInt("kbd_height_land3", cm.M(200.0f));
                    this.b0 = i2;
                }
            }
            Point point = cm.q;
            if (point.x <= point.y) {
                i2 = this.a0;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) i84Var5.getLayoutParams();
            layoutParams.height = i2;
            i84Var5.setLayoutParams(layoutParams);
            if (!cm.E && !cm.R1() && (nx8Var = this.f0) != null) {
                cm.w1(nx8Var.getEditField());
            }
            this.Z = i2;
            this.W.a();
            this.e.requestLayout();
            r12 emojiButton2 = this.f0.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(p12.d, true);
            }
            if (z || this.c0) {
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Z, 0.0f);
            ofFloat.addUpdateListener(new bx8(this, b));
            ofFloat.addListener(new dx8(this, b2));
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
        if (!dg2.T(chat) || chat.megagroup) {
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

    @Override // k4b
    public final void Q(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (this.g0) {
            if (i > cm.M(50.0f) && this.c0 && !cm.E && !cm.R1()) {
                if (z) {
                    this.b0 = i;
                    ep7.d1().edit().putInt("kbd_height_land3", this.b0).commit();
                } else {
                    this.a0 = i;
                    ep7.d1().edit().putInt("kbd_height", this.a0).commit();
                }
            }
            if (this.T) {
                int i2 = z ? this.b0 : this.a0;
                if (this.F0) {
                    i2 += cm.M(120.0f);
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
                int i3 = layoutParams.width;
                int i4 = cm.q.x;
                if (i3 != i4 || layoutParams.height != i2 || this.E0 != this.F0) {
                    layoutParams.width = i4;
                    layoutParams.height = i2;
                    this.V.setLayoutParams(layoutParams);
                    this.Z = layoutParams.height;
                    this.W.a();
                    this.e.requestLayout();
                    boolean z4 = this.E0;
                    if (z4 != this.F0) {
                        p0(z4 ? -cm.M(120.0f) : cm.M(120.0f));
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
            nx8 nx8Var = this.f0;
            if (nx8Var != null) {
                z2 = nx8Var.getEditField().isFocused() && this.W.c() && i > 0;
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
                cm.r(this.C0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.Ei));
        hashSet.add(Integer.valueOf(j6c.B6));
        hashSet.add(Integer.valueOf(j6c.u6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        String upperCase;
        m7c.h(j6c.X5, getResourceProvider(), this.actionBar);
        a aVar = this.actionBar;
        int i = j6c.A6;
        m7c.l(aVar, 1, i, getResourceProvider());
        m7c.b(this.actionBar, i, getResourceProvider(), true);
        m7c.l(this.actionBar, 3, j6c.t8, getResourceProvider());
        byte b = 5;
        m7c.l(this.actionBar, 5, i, getResourceProvider());
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        f6c f6cVar = null;
        boolean z = this.h0;
        if (z) {
            this.actionBar.setTitle(on6.M0(this.M ? 2131743626 : 2131743594, null));
        } else {
            a aVar2 = this.actionBar;
            if (this.R == 1) {
                aVar2.setTitle(on6.M0(2131747939, null));
            } else {
                aVar2.setTitle(on6.M0(2131747940, null));
            }
        }
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new cx8(this));
        s6 w = this.actionBar.w();
        if (z) {
            upperCase = on6.M0(this.M ? 2131743627 : 2131743595, null);
        } else {
            upperCase = on6.M0(2131751712, null).toUpperCase();
        }
        this.a = w.d(1, upperCase);
        this.b = new ix8(this, context);
        byte b2 = 4;
        f01 f01Var = new f01(this, context, b2);
        this.e = f01Var;
        f01Var.setDelegate(this);
        f01 f01Var2 = this.e;
        this.fragmentView = f01Var2;
        m7c.h(j6c.U6, null, f01Var2);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        this.c = new a7c(context, f6cVar, (byte) 10);
        pg3 pg3Var = new pg3();
        pg3Var.m = false;
        pg3Var.C = false;
        pg3Var.o(i83.h);
        pg3Var.n(350L);
        this.c.setItemAnimator(pg3Var);
        this.c.setVerticalScrollBarEnabled(false);
        ((pg3) this.c.getItemAnimator()).C = false;
        ug6 ug6Var = new ug6(1, false);
        this.d = ug6Var;
        this.c.setLayoutManager(ug6Var);
        new e66(new j30(this, b)).h(this.c);
        frameLayout.addView(this.c, zdf.e(-1, -1, 51));
        this.c.setAdapter(this.b);
        this.c.setOnItemClickListener(new qo4(this, (byte) 21));
        this.c.setOnScrollListener(new xu7(this, b2));
        qr5 qr5Var = new qr5(context, 4);
        this.h = qr5Var;
        qr5Var.setText(on6.M0(2131746761, null));
        this.h.setAlpha(0.0f);
        this.h.setVisibility(4);
        frameLayout.addView(this.h, zdf.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        if (this.g0) {
            v18.e().b(this, v18.n4);
            gxb gxbVar = new gxb(context, this.currentAccount, null, this.resourceProvider);
            this.U = gxbVar;
            gxbVar.H = true;
            gxbVar.I = true;
            gxbVar.setHorizontalPadding(cm.M(24.0f));
            frameLayout.addView(this.U, zdf.e(-2, v18.p2, 51));
        }
        this.W = new k96(this.e, false, null);
        r0();
        return this.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.n4) {
            i84 i84Var = this.V;
            if (i84Var != null) {
                i84Var.T.m1();
            }
            nx8 nx8Var = this.f0;
            if (nx8Var != null) {
                int currentTextColor = nx8Var.getEditField().getCurrentTextColor();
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
            int v0 = j6c.v0(null, j6c.X5, false);
            if (this.actionBar.B()) {
                v0 = j6c.v0(null, j6c.q8, false);
            }
            if (lq2.h(v0) > 0.699999988079071d) {
                return true;
            }
        }
        return false;
    }

    public final void o0() {
        int i;
        gxb gxbVar = this.U;
        if (gxbVar != null) {
            gxbVar.setDelegate(null);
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
        if (view instanceof nx8) {
            cm.g3(new k(((nx8) view).getTextView(), (byte) 5), 300L);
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
            v18.e().n(this, v18.n4);
            i84 i84Var = this.V;
            if (i84Var != null) {
                this.e.removeView(i84Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.g0) {
            t0(false);
            gxb gxbVar = this.U;
            if (gxbVar != null) {
                gxbVar.f();
            }
            nx8 nx8Var = this.f0;
            if (nx8Var != null) {
                nx8Var.setEmojiButtonVisibility(false);
                this.f0.getTextView().clearFocus();
                cm.w1(this.f0.getEditField());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ix8 ix8Var = this.b;
        if (ix8Var != null) {
            ix8Var.f();
        }
        cm.Y2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int i;
        g00 g00Var;
        super.onThemeColorsChanged();
        try {
            a7c a7cVar = this.c;
            if (a7cVar != null) {
                for (int i2 = 0; i2 < a7cVar.getChildCount(); i2++) {
                    View childAt = a7cVar.getChildAt(i2);
                    co9 W = a7cVar.W(childAt);
                    if (W != null && (((i = W.f) == 4 || i == 5) && (childAt instanceof nx8) && (g00Var = ((nx8) childAt).d) != null)) {
                        g00Var.setTextColor(j6c.p1(g00Var.isEnabled() ? 1.0f : 0.6f, getThemedColor(j6c.A6)));
                    }
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void p0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new to1(this, f, (byte) 7));
        ofFloat.addListener(new dx8(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(kb.w);
        ofFloat.start();
    }

    public final boolean q0(boolean z) {
        TLRPC.MessageMedia messageMedia = this.D0;
        boolean z2 = messageMedia instanceof TLRPC.TL_messageMediaToDo;
        CharSequence[] charSequenceArr = this.w;
        boolean z3 = false;
        if (z2) {
            TLRPC.TodoList todoList = ((TLRPC.TL_messageMediaToDo) messageMedia).todo;
            int i = 0;
            for (int i2 = 0; i2 < Math.min(this.H, charSequenceArr.length); i2++) {
                if (!TextUtils.isEmpty(charSequenceArr[i2])) {
                    i++;
                }
            }
            boolean z4 = (this.M || TextUtils.equals(todoList.title.text, y92.m0(this.I))) && i == todoList.list.size();
            if (z4) {
                for (int i3 = 0; i3 < i; i3++) {
                    if (!TextUtils.equals(charSequenceArr[i3].toString(), todoList.list.get(i3).title.text)) {
                        break;
                    }
                }
            }
            z3 = z4;
        } else {
            boolean isEmpty = TextUtils.isEmpty(y92.m0(this.I));
            if (isEmpty) {
                for (int i4 = 0; i4 < this.H && (isEmpty = TextUtils.isEmpty(y92.m0(charSequenceArr[i4]))); i4++) {
                }
            }
            z3 = isEmpty;
        }
        if (z && !z3) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            boolean z5 = this.h0;
            String M0 = on6.M0(z5 ? 2131752542 : 2131752548, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(z5 ? 2131752543 : 2131752549, null);
            alertDialog$Builder.j(on6.M0(2131747186, null), new td8(this, (byte) 11));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            showDialog(eeVar);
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
                if (!TextUtils.isEmpty(y92.m0(charSequenceArr[i4])) && zArr[i4]) {
                    i++;
                }
                i4++;
            }
        } else {
            i = 0;
        }
        boolean z3 = this.h0;
        if (z3) {
            i2 = getMessagesController().q4.R2.f();
            i3 = getMessagesController().q4.S2.f();
        } else {
            i2 = v18.d4;
            i3 = 100;
        }
        if ((TextUtils.isEmpty(y92.m0(this.J)) || this.J.length() <= 200) && !TextUtils.isEmpty(y92.m0(this.I)) && this.I.length() <= i2) {
            int i5 = 0;
            int i6 = 0;
            while (true) {
                if (i5 >= charSequenceArr.length) {
                    break;
                }
                if (!TextUtils.isEmpty(y92.m0(charSequenceArr[i5]))) {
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
            layoutParams.height -= cm.M(120.0f);
            this.V.setLayoutParams(layoutParams);
            this.Z = layoutParams.height;
            this.E0 = this.F0;
            this.F0 = false;
            p0(-cm.M(120.0f));
        }
    }

    public final void t0(boolean z) {
        if (this.g0) {
            byte b = 1;
            if (this.T) {
                i84 i84Var = this.V;
                i84Var.T.I0();
                i84Var.M.scrollTo(0, 0);
                i84Var.C(1);
                i84Var.U.g1(0, 0);
                this.V.r(false);
                if (z) {
                    this.V.y();
                }
                this.F0 = false;
                C0(0);
            }
            if (z) {
                i84 i84Var2 = this.V;
                if (i84Var2 == null || i84Var2.getVisibility() != 0) {
                    u0();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.V.getMeasuredHeight());
                ofFloat.addUpdateListener(new bx8(this, b));
                ofFloat.addListener(new dx8(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
            }
        }
    }

    public final void u0() {
        i84 i84Var;
        r12 emojiButton;
        if (!this.T && (i84Var = this.V) != null && i84Var.getVisibility() != 8) {
            nx8 nx8Var = this.f0;
            if (nx8Var != null && (emojiButton = nx8Var.getEmojiButton()) != null) {
                emojiButton.j(p12.e, false);
            }
            this.V.setVisibility(8);
        }
        int i = this.Z;
        this.Z = 0;
        if (i != 0) {
            this.W.a();
        }
    }

    public final void v0(nx8 nx8Var, boolean z) {
        if (this.g0 && z) {
            if (this.f0 == nx8Var && this.T && this.F0) {
                s0();
                this.T = false;
            }
            nx8 nx8Var2 = this.f0;
            this.f0 = nx8Var;
            nx8Var.setEmojiButtonVisibility(true);
            r12 emojiButton = nx8Var.getEmojiButton();
            p12 p12Var = p12.e;
            emojiButton.j(p12Var, false);
            a7c a7cVar = this.c;
            View I = a7cVar.I(nx8Var);
            co9 W = I == null ? null : a7cVar.W(I);
            gxb gxbVar = this.U;
            if (gxbVar != null) {
                gxbVar.f();
                gxb gxbVar2 = this.U;
                if (gxbVar2 != null && W != null) {
                    View view = W.a;
                    if ((view instanceof nx8) && gxbVar2.getDelegate() != view) {
                        this.U.setDelegate((nx8) view);
                    }
                }
            }
            if (nx8Var2 == null || nx8Var2 == nx8Var) {
                return;
            }
            if (this.T) {
                s0();
                t0(false);
                x0();
            }
            nx8Var2.setEmojiButtonVisibility(false);
            nx8Var2.getEmojiButton().j(p12Var, false);
        }
    }

    public final void w0(nx8 nx8Var) {
        this.f0 = nx8Var;
        if (!this.T) {
            C0(1);
        } else {
            s0();
            x0();
        }
    }

    public final void x0() {
        this.W.e = true;
        EditTextBoldCursor editField = this.f0.getEditField();
        editField.requestFocus();
        cm.H3(editField);
        C0(cm.D ? 0 : 2);
        if (cm.D || this.c0 || cm.E || cm.R1()) {
            return;
        }
        this.X = true;
        zi7 zi7Var = this.C0;
        cm.r(zi7Var);
        cm.g3(zi7Var, 100L);
    }

    public final void y0(TLRPC.MessageMedia messageMedia, boolean z) {
        A0(messageMedia, z, -1);
    }
}
