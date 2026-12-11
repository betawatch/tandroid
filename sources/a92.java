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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class a92 extends p22 implements bwb, nu7, za4 {
    public final on0 J;
    public final FrameLayout K;
    public final bv L;
    public final d42 M;
    public final HashSet N;
    public final x82 O;
    public final y82 P;
    public final l54 Q;
    public final t22 R;
    public final z22 S;

    public a92(b32 b32Var, ewb ewbVar, Context context) {
        super(b32Var, ewbVar, context);
        this.J = new on0(0, this, r63.h, 380L, false);
        this.N = new HashSet();
        this.P = new y82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        t22 t22Var = new t22(this.d, ewbVar, context);
        this.R = t22Var;
        z22 z22Var = new z22(context, this.d, new bf1((Object) t22Var, (byte) 20));
        this.S = z22Var;
        t22Var.setPadding(am.M(4.0f), am.M(4.0f), am.M(4.0f), am.M(4.0f));
        d7 d7Var = new d7(this, (byte) 8);
        n7 n7Var = t22Var.r;
        n7Var.addTextChangedListener(d7Var);
        n7Var.setHint(jh6.M0(2131752631, null));
        frameLayout.addView(z22Var, b1f.g());
        FrameLayout.LayoutParams d = b1f.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout.addView(t22Var, d);
        l54 l54Var = new l54(context, ewbVar);
        this.Q = l54Var;
        l54Var.c();
        addView(l54Var, b1f.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        bv bvVar = new bv(this, context, ewbVar, (byte) 11);
        this.L = bvVar;
        bvVar.y1();
        setBlur3Capture(bvVar);
        this.r = true;
        this.n = true;
        ru7.e().h(bvVar, ru7.n4, new rg2(this, (byte) 19));
        bvVar.setClipToPadding(false);
        getContext();
        d42 d42Var = new d42(this, am.M(9.0f), bvVar, (byte) 4);
        this.M = d42Var;
        bvVar.setLayoutManager(d42Var);
        d42Var.P = false;
        bvVar.setHorizontalScrollBarEnabled(false);
        bvVar.setVerticalScrollBarEnabled(false);
        bvVar.setClipToPadding(false);
        addView(bvVar, b1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        x82 x82Var = new x82(this, context);
        this.O = x82Var;
        bvVar.setAdapter(x82Var);
        hxb.l(bvVar, 21, jwb.A5, ewbVar);
        bvVar.setOnItemClickListener(new u(this, (byte) 9));
        bvVar.setOnScrollListener(new y(this, (byte) 23));
        FrameLayout.LayoutParams e = b1f.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.T.c;
        addView(frameLayout, e);
        d0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentTop() {
        bv bvVar = this.L;
        if (bvVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = bvVar.getChildAt(0);
        ie9 ie9Var = (ie9) bvVar.H(childAt);
        if (ie9Var == null) {
            return -1000;
        }
        int paddingTop = bvVar.getPaddingTop();
        if (ie9Var.b() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    @Override // p22
    public final void N(int i, int i2) {
        int i3;
        b32 b32Var = this.d;
        if (b32Var.y2.J() > am.M(20.0f)) {
            i3 = am.M(8.0f);
            b32Var.J = false;
        } else {
            i3 = b32Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            b32Var.J = true;
        }
        this.L.x1(0, i3 + b32Var.T.c, 0, this.f);
    }

    @Override // p22
    public final void T(p22 p22Var) {
        this.M.g1(0, 0);
    }

    @Override // p22
    public final void V() {
        this.L.C0(0);
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.q5));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.i6));
    }

    public final void d0() {
        this.Q.setVisibility(this.L.getAdapter().b() == 2 ? 0 : 8);
        e0();
    }

    public final void e0() {
        View childAt;
        l54 l54Var = this.Q;
        if (l54Var.getVisibility() != 0 || (childAt = this.L.getChildAt(0)) == null) {
            return;
        }
        l54Var.setTranslationY((childAt.getTop() + (l54Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override // p22
    public int getCurrentItemTop() {
        bv bvVar = this.L;
        if (bvVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = bvVar.getChildAt(0);
        ie9 ie9Var = (ie9) bvVar.H(childAt);
        int top = (childAt.getTop() - this.d.T.c) - am.M(8.0f);
        int i = (top <= 0 || ie9Var == null || ie9Var.b() != 0) ? 0 : top;
        on0 on0Var = this.J;
        if (top < 0 || ie9Var == null || ie9Var.b() != 0) {
            on0Var.a(true, true);
            top = i;
        } else {
            on0Var.a(false, true);
        }
        this.K.setTranslationY(top);
        return am.M(12.0f) + top;
    }

    @Override // p22
    public int getFirstOffset() {
        return am.M(4.0f) + getListTopPadding();
    }

    @Override // p22
    public int getListTopPadding() {
        return this.L.getPaddingTop();
    }

    @Override // p22
    public int getSelectedItemsCount() {
        return 0;
    }

    @Override // p22
    public ArrayList<jxb> getThemeDescriptions() {
        ArrayList<jxb> arrayList = new ArrayList<>();
        arrayList.add(new jxb(this.Q, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.c7));
        arrayList.add(new jxb(this.Q, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.h6));
        int i = jwb.q5;
        arrayList.add(new jxb(this.L, 0, new Class[]{z82.class}, new String[]{"nameTextView"}, (Drawable[]) null, (ixb) null, i));
        return arrayList;
    }

    @Override // p22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.Q);
        super.j(arrayList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        e0();
    }

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        if (i == 0) {
            this.S.setFadeAlpha(f);
        }
    }

    @Override // p22
    public final boolean s() {
        return this.R.h();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(tm0 tm0Var) {
        t22 t22Var = this.R;
        if (t22Var != null) {
            t22Var.setupBlurredBackground(tm0Var.c(t22Var, o2e.a(this.c), false));
        }
    }

    @Override // bwb
    public final void updateColors() {
    }

    @Override // p22
    public final void w() {
    }

    @Override // za4
    public final void I(float f, int i) {
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
