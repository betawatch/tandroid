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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class t82 extends k22 implements otb, zr7, sa4 {
    public final cn0 J;
    public final FrameLayout K;
    public final ru L;
    public final y32 M;
    public final HashSet N;
    public final q82 O;
    public final r82 P;
    public final e54 Q;
    public final o22 R;
    public final u22 S;

    public t82(w22 w22Var, rtb rtbVar, Context context) {
        super(w22Var, rtbVar, context);
        this.J = new cn0(0, this, j63.h, 380L, false);
        this.N = new HashSet();
        this.P = new r82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        o22 o22Var = new o22(this.d, rtbVar, context);
        this.R = o22Var;
        u22 u22Var = new u22(context, this.d, new re1((Object) o22Var, (byte) 20));
        this.S = u22Var;
        o22Var.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
        byte b = 9;
        b7 b7Var = new b7(this, b);
        l7 l7Var = o22Var.r;
        l7Var.addTextChangedListener(b7Var);
        l7Var.setHint(of6.M0(2131752629, null));
        frameLayout.addView(u22Var, sye.g());
        FrameLayout.LayoutParams d = sye.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout.addView(o22Var, d);
        e54 e54Var = new e54(context, rtbVar);
        this.Q = e54Var;
        e54Var.c();
        addView(e54Var, sye.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        ru ruVar = new ru(this, context, rtbVar, (byte) 11);
        this.L = ruVar;
        ruVar.y1();
        setBlur3Capture(ruVar);
        this.r = true;
        this.n = true;
        ds7.e().h(ruVar, ds7.l4, new jg2(this, (byte) 19));
        ruVar.setClipToPadding(false);
        getContext();
        y32 y32Var = new y32(this, ol.M(9.0f), ruVar, (byte) 4);
        this.M = y32Var;
        ruVar.setLayoutManager(y32Var);
        y32Var.P = false;
        ruVar.setHorizontalScrollBarEnabled(false);
        ruVar.setVerticalScrollBarEnabled(false);
        ruVar.setClipToPadding(false);
        addView(ruVar, sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        q82 q82Var = new q82(this, context);
        this.O = q82Var;
        ruVar.setAdapter(q82Var);
        uub.l(ruVar, 21, wtb.A5, rtbVar);
        ruVar.setOnItemClickListener(new u(this, b));
        ruVar.setOnScrollListener(new y(this, (byte) 23));
        FrameLayout.LayoutParams e = sye.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.T.c;
        addView(frameLayout, e);
        d0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentTop() {
        ru ruVar = this.L;
        if (ruVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = ruVar.getChildAt(0);
        vb9 vb9Var = (vb9) ruVar.H(childAt);
        if (vb9Var == null) {
            return -1000;
        }
        int paddingTop = ruVar.getPaddingTop();
        if (vb9Var.b() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    @Override // sa4
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        if (i == 0) {
            this.S.setFadeAlpha(f);
        }
    }

    @Override // k22
    public final void N(int i, int i2) {
        int i3;
        w22 w22Var = this.d;
        if (w22Var.y2.R() > ol.M(20.0f)) {
            i3 = ol.M(8.0f);
            w22Var.J = false;
        } else {
            i3 = w22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            w22Var.J = true;
        }
        this.L.x1(0, i3 + w22Var.T.c, 0, this.f);
    }

    @Override // k22
    public final void T(k22 k22Var) {
        this.M.g1(0, 0);
    }

    @Override // k22
    public final void V() {
        this.L.C0(0);
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.q5));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.i6));
    }

    public final void d0() {
        this.Q.setVisibility(this.L.getAdapter().b() == 2 ? 0 : 8);
        e0();
    }

    public final void e0() {
        View childAt;
        e54 e54Var = this.Q;
        if (e54Var.getVisibility() != 0 || (childAt = this.L.getChildAt(0)) == null) {
            return;
        }
        e54Var.setTranslationY((childAt.getTop() + (e54Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override // k22
    public int getCurrentItemTop() {
        ru ruVar = this.L;
        if (ruVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = ruVar.getChildAt(0);
        vb9 vb9Var = (vb9) ruVar.H(childAt);
        int top = (childAt.getTop() - this.d.T.c) - ol.M(8.0f);
        int i = (top <= 0 || vb9Var == null || vb9Var.b() != 0) ? 0 : top;
        cn0 cn0Var = this.J;
        if (top < 0 || vb9Var == null || vb9Var.b() != 0) {
            cn0Var.a(true, true);
            top = i;
        } else {
            cn0Var.a(false, true);
        }
        this.K.setTranslationY(top);
        return ol.M(12.0f) + top;
    }

    @Override // k22
    public int getFirstOffset() {
        return ol.M(4.0f) + getListTopPadding();
    }

    @Override // k22
    public int getListTopPadding() {
        return this.L.getPaddingTop();
    }

    @Override // k22
    public int getSelectedItemsCount() {
        return 0;
    }

    @Override // k22
    public ArrayList<wub> getThemeDescriptions() {
        ArrayList<wub> arrayList = new ArrayList<>();
        arrayList.add(new wub(this.Q, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.c7));
        arrayList.add(new wub(this.Q, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.h6));
        int i = wtb.q5;
        arrayList.add(new wub(this.L, 0, new Class[]{s82.class}, new String[]{"nameTextView"}, (Drawable[]) null, (vub) null, i));
        return arrayList;
    }

    @Override // k22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.Q);
        super.j(arrayList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        e0();
    }

    @Override // k22
    public final boolean r() {
        return this.R.h();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(im0 im0Var) {
        o22 o22Var = this.R;
        if (o22Var != null) {
            o22Var.setupBlurredBackground(im0Var.c(o22Var, h0e.a(this.c), false));
        }
    }

    @Override // otb
    public final void updateColors() {
    }

    @Override // k22
    public final void v() {
    }

    @Override // sa4
    public final void G(float f, int i) {
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
