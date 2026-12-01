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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class g82 extends x12 implements vsb, jr7, z94 {
    public final qm0 J;
    public final FrameLayout K;
    public final eu L;
    public final l32 M;
    public final HashSet N;
    public final d82 O;
    public final e82 P;
    public final k44 Q;
    public final b22 R;
    public final h22 S;

    public g82(j22 j22Var, ysb ysbVar, Context context) {
        super(j22Var, ysbVar, context);
        this.J = new qm0(0, this, q53.h, 380L, false);
        this.N = new HashSet();
        this.P = new e82(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        b22 b22Var = new b22(this.d, ysbVar, context);
        this.R = b22Var;
        h22 h22Var = new h22(context, this.d, new fe1((Object) b22Var, (byte) 20));
        this.S = h22Var;
        b22Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        byte b = 9;
        b7 b7Var = new b7(this, b);
        l7 l7Var = b22Var.r;
        l7Var.addTextChangedListener(b7Var);
        l7Var.setHint(ve6.M0(2131752629, null));
        frameLayout.addView(h22Var, uxe.g());
        FrameLayout.LayoutParams d = uxe.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout.addView(b22Var, d);
        k44 k44Var = new k44(context, ysbVar);
        this.Q = k44Var;
        k44Var.c();
        addView(k44Var, uxe.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        eu euVar = new eu(this, context, ysbVar, (byte) 11);
        this.L = euVar;
        euVar.x1();
        setBlur3Capture(euVar);
        this.r = true;
        this.n = true;
        nr7.e().h(euVar, nr7.l4, new wf2(this, (byte) 19));
        euVar.setClipToPadding(false);
        getContext();
        l32 l32Var = new l32(this, gl.M(9.0f), euVar, (byte) 4);
        this.M = l32Var;
        euVar.setLayoutManager(l32Var);
        l32Var.P = false;
        euVar.setHorizontalScrollBarEnabled(false);
        euVar.setVerticalScrollBarEnabled(false);
        euVar.setClipToPadding(false);
        addView(euVar, uxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        d82 d82Var = new d82(this, context);
        this.O = d82Var;
        euVar.setAdapter(d82Var);
        aub.l(euVar, 21, ctb.A5, ysbVar);
        euVar.setOnItemClickListener(new u(this, b));
        euVar.setOnScrollListener(new y(this, (byte) 23));
        FrameLayout.LayoutParams e = uxe.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.T.c;
        addView(frameLayout, e);
        d0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentTop() {
        eu euVar = this.L;
        if (euVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = euVar.getChildAt(0);
        db9 db9Var = (db9) euVar.H(childAt);
        if (db9Var == null) {
            return -1000;
        }
        int paddingTop = euVar.getPaddingTop();
        if (db9Var.b() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    @Override // x12
    public final void N(int i, int i2) {
        int i3;
        j22 j22Var = this.d;
        if (j22Var.y2.Q() > gl.M(20.0f)) {
            i3 = gl.M(8.0f);
            j22Var.J = false;
        } else {
            i3 = j22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            j22Var.J = true;
        }
        this.L.w1(0, i3 + j22Var.T.c, 0, this.f);
    }

    @Override // x12
    public final void T(x12 x12Var) {
        this.M.g1(0, 0);
    }

    @Override // x12
    public final void V() {
        this.L.C0(0);
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.U7));
        hashSet.add(Integer.valueOf(ctb.T7));
        hashSet.add(Integer.valueOf(ctb.S7));
        hashSet.add(Integer.valueOf(ctb.R7));
        hashSet.add(Integer.valueOf(ctb.Q7));
        hashSet.add(Integer.valueOf(ctb.P7));
        hashSet.add(Integer.valueOf(ctb.O7));
        hashSet.add(Integer.valueOf(ctb.J7));
        hashSet.add(Integer.valueOf(ctb.q5));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.i6));
    }

    public final void d0() {
        this.Q.setVisibility(this.L.getAdapter().b() == 2 ? 0 : 8);
        e0();
    }

    public final void e0() {
        View childAt;
        k44 k44Var = this.Q;
        if (k44Var.getVisibility() != 0 || (childAt = this.L.getChildAt(0)) == null) {
            return;
        }
        k44Var.setTranslationY((childAt.getTop() + (k44Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override // x12
    public int getCurrentItemTop() {
        eu euVar = this.L;
        if (euVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = euVar.getChildAt(0);
        db9 db9Var = (db9) euVar.H(childAt);
        int top = (childAt.getTop() - this.d.T.c) - gl.M(8.0f);
        int i = (top <= 0 || db9Var == null || db9Var.b() != 0) ? 0 : top;
        qm0 qm0Var = this.J;
        if (top < 0 || db9Var == null || db9Var.b() != 0) {
            qm0Var.a(true, true);
            top = i;
        } else {
            qm0Var.a(false, true);
        }
        this.K.setTranslationY(top);
        return gl.M(12.0f) + top;
    }

    @Override // x12
    public int getFirstOffset() {
        return gl.M(4.0f) + getListTopPadding();
    }

    @Override // x12
    public int getListTopPadding() {
        return this.L.getPaddingTop();
    }

    @Override // x12
    public int getSelectedItemsCount() {
        return 0;
    }

    @Override // x12
    public ArrayList<cub> getThemeDescriptions() {
        ArrayList<cub> arrayList = new ArrayList<>();
        arrayList.add(new cub(this.Q, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.c7));
        arrayList.add(new cub(this.Q, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.h6));
        int i = ctb.q5;
        arrayList.add(new cub(this.L, 0, new Class[]{f82.class}, new String[]{"nameTextView"}, (Drawable[]) null, (bub) null, i));
        return arrayList;
    }

    @Override // x12
    public final void j(ArrayList arrayList) {
        arrayList.add(this.Q);
        super.j(arrayList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        e0();
    }

    @Override // x12
    public final boolean r() {
        return this.R.h();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(wl0 wl0Var) {
        b22 b22Var = this.R;
        if (b22Var != null) {
            b22Var.setupBlurredBackground(wl0Var.c(b22Var, hzd.a(this.c), false));
        }
    }

    @Override // z94
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        if (i == 0) {
            this.S.setFadeAlpha(f);
        }
    }

    @Override // vsb
    public final void updateColors() {
    }

    @Override // x12
    public final void w() {
    }

    @Override // z94
    public final void D(float f, int i) {
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
