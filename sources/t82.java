// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class t82 extends j22 implements tie, uv7, kc4 {
    public final fo0 M;
    public final FrameLayout N;
    public final ov O;
    public final x32 P;
    public final HashSet Q;
    public final q82 R;
    public final r82 S;
    public final g64 T;
    public final n22 U;
    public final t22 V;

    public t82(v22 v22Var, wie wieVar, Context context) {
        super(v22Var, wieVar, context);
        this.M = new fo0(0, this, h63.h, 380L, false);
        this.Q = new HashSet();
        this.S = new r82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        n22 n22Var = new n22(this.d, wieVar, context);
        this.U = n22Var;
        t22 t22Var = new t22(context, this.d, new ld1((Object) n22Var, (byte) 21));
        this.V = t22Var;
        n22Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        u uVar = new u(this, (byte) 12);
        l7 l7Var = n22Var.r;
        l7Var.addTextChangedListener(uVar);
        l7Var.setHint(ki6.M0(2131752599, null));
        frameLayout.addView(t22Var, nqh.g());
        FrameLayout.LayoutParams d = nqh.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout.addView(n22Var, d);
        g64 g64Var = new g64(context, wieVar);
        this.T = g64Var;
        g64Var.c();
        addView(g64Var, nqh.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        ov ovVar = new ov(this, context, wieVar, (byte) 11);
        this.O = ovVar;
        ovVar.z1();
        setBlur3Capture(ovVar);
        this.r = true;
        this.n = true;
        yv7.e().h(ovVar, yv7.r4, new mg2(this, (byte) 19));
        ovVar.setClipToPadding(false);
        getContext();
        x32 x32Var = new x32(this, nm.M(9.0f), ovVar, (byte) 4);
        this.P = x32Var;
        ovVar.setLayoutManager(x32Var);
        x32Var.P = false;
        ovVar.setHorizontalScrollBarEnabled(false);
        ovVar.setVerticalScrollBarEnabled(false);
        ovVar.setClipToPadding(false);
        addView(ovVar, nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        q82 q82Var = new q82(this, context);
        this.R = q82Var;
        ovVar.setAdapter(q82Var);
        cke.l(ovVar, 21, aje.u5, wieVar);
        ovVar.setOnItemClickListener(new t(this, (byte) 10));
        ovVar.setOnScrollListener(new x(this, (byte) 24));
        FrameLayout.LayoutParams e = nqh.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.W.c;
        addView(frameLayout, e);
        e0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentTop() {
        ov ovVar = this.O;
        if (ovVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = ovVar.getChildAt(0);
        ue9 ue9Var = (ue9) ovVar.J(childAt);
        if (ue9Var == null) {
            return -1000;
        }
        int paddingTop = ovVar.getPaddingTop();
        if (ue9Var.b() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        if (i == 0) {
            this.V.setFadeAlpha(f);
        }
    }

    @Override // j22
    public final void M(int i, int i2) {
        int i3;
        v22 v22Var = this.d;
        if (v22Var.B2.J() > nm.M(20.0f)) {
            i3 = nm.M(8.0f);
            v22Var.M = false;
        } else {
            i3 = v22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            v22Var.M = true;
        }
        this.O.y1(0, i3 + v22Var.W.c, 0, this.f);
    }

    @Override // j22
    public final void T(j22 j22Var) {
        this.P.g1(0, 0);
    }

    @Override // j22
    public final void V() {
        this.O.E0(0);
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.k5));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
    }

    public final void e0() {
        this.T.setVisibility(this.O.getAdapter().b() == 2 ? 0 : 8);
        f0();
    }

    public final void f0() {
        View childAt;
        g64 g64Var = this.T;
        if (g64Var.getVisibility() != 0 || (childAt = this.O.getChildAt(0)) == null) {
            return;
        }
        g64Var.setTranslationY((childAt.getTop() + (g64Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override // j22
    public int getCurrentItemTop() {
        ov ovVar = this.O;
        if (ovVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = ovVar.getChildAt(0);
        ue9 ue9Var = (ue9) ovVar.J(childAt);
        int top = (childAt.getTop() - this.d.W.c) - nm.M(8.0f);
        int i = (top <= 0 || ue9Var == null || ue9Var.b() != 0) ? 0 : top;
        fo0 fo0Var = this.M;
        if (top < 0 || ue9Var == null || ue9Var.b() != 0) {
            fo0Var.a(true, true);
            top = i;
        } else {
            fo0Var.a(false, true);
        }
        this.N.setTranslationY(top);
        return nm.M(12.0f) + top;
    }

    @Override // j22
    public int getFirstOffset() {
        return nm.M(4.0f) + getListTopPadding();
    }

    @Override // j22
    public int getListTopPadding() {
        return this.O.getPaddingTop();
    }

    @Override // j22
    public int getSelectedItemsCount() {
        return 0;
    }

    @Override // j22
    public ArrayList<eke> getThemeDescriptions() {
        ArrayList<eke> arrayList = new ArrayList<>();
        arrayList.add(new eke(this.T, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.W6));
        arrayList.add(new eke(this.T, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.b6));
        int i = aje.k5;
        arrayList.add(new eke(this.O, 0, new Class[]{s82.class}, new String[]{"nameTextView"}, (Drawable[]) null, (dke) null, i));
        return arrayList;
    }

    @Override // j22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.T);
        super.j(arrayList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        f0();
    }

    @Override // j22
    public final boolean s() {
        return this.U.h();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(kn0 kn0Var) {
        n22 n22Var = this.U;
        if (n22Var != null) {
            n22Var.setupBlurredBackground(kn0Var.c(n22Var, ksg.a(this.c), false));
        }
    }

    @Override // tie
    public final void updateColors() {
    }

    @Override // j22
    public final void w() {
    }

    @Override // kc4
    public final void a0(float f, int i) {
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
