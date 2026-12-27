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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sa2 extends g42 implements ypd, m28, zf4 {
    public final bp0 M;
    public final FrameLayout N;
    public final cw O;
    public final u52 P;
    public final HashSet Q;
    public final pa2 R;
    public final qa2 S;
    public final v94 T;
    public final k42 U;
    public final q42 V;

    public sa2(s42 s42Var, bqd bqdVar, Context context) {
        super(s42Var, bqdVar, context);
        this.M = new bp0(0, this, c93.h, 380L, false);
        this.Q = new HashSet();
        this.S = new qa2(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        k42 k42Var = new k42(this.d, bqdVar, context);
        this.U = k42Var;
        q42 q42Var = new q42(context, this.d, new te1((Object) k42Var, (byte) 21));
        this.V = q42Var;
        k42Var.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        d7 d7Var = new d7(this, (byte) 9);
        n7 n7Var = k42Var.r;
        n7Var.addTextChangedListener(d7Var);
        n7Var.setHint(oo6.M0(2131752599, null));
        frameLayout.addView(q42Var, hyg.g());
        FrameLayout.LayoutParams d = hyg.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout.addView(k42Var, d);
        v94 v94Var = new v94(context, bqdVar);
        this.T = v94Var;
        v94Var.c();
        addView(v94Var, hyg.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        cw cwVar = new cw(this, context, bqdVar, (byte) 11);
        this.O = cwVar;
        cwVar.z1();
        setBlur3Capture(cwVar);
        this.r = true;
        this.n = true;
        q28.e().h(cwVar, q28.r4, new xi2(this, (byte) 19));
        cwVar.setClipToPadding(false);
        getContext();
        u52 u52Var = new u52(this, an.M(9.0f), cwVar, (byte) 4);
        this.P = u52Var;
        cwVar.setLayoutManager(u52Var);
        u52Var.P = false;
        cwVar.setHorizontalScrollBarEnabled(false);
        cwVar.setVerticalScrollBarEnabled(false);
        cwVar.setClipToPadding(false);
        addView(cwVar, hyg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        pa2 pa2Var = new pa2(this, context);
        this.R = pa2Var;
        cwVar.setAdapter(pa2Var);
        hrd.l(cwVar, 21, fqd.u5, bqdVar);
        cwVar.setOnItemClickListener(new t(this, (byte) 10));
        cwVar.setOnScrollListener(new x(this, (byte) 24));
        FrameLayout.LayoutParams e = hyg.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.W.c;
        addView(frameLayout, e);
        d0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentTop() {
        cw cwVar = this.O;
        if (cwVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = cwVar.getChildAt(0);
        zm9 zm9Var = (zm9) cwVar.J(childAt);
        if (zm9Var == null) {
            return -1000;
        }
        int paddingTop = cwVar.getPaddingTop();
        if (zm9Var.b() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    @Override // g42
    public final void L(int i, int i2) {
        int i3;
        s42 s42Var = this.d;
        if (s42Var.B2.J() > an.M(20.0f)) {
            i3 = an.M(8.0f);
            s42Var.M = false;
        } else {
            i3 = s42Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            s42Var.M = true;
        }
        this.O.y1(0, i3 + s42Var.W.c, 0, this.f);
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        if (i == 0) {
            this.V.setFadeAlpha(f);
        }
    }

    @Override // g42
    public final void T(g42 g42Var) {
        this.P.g1(0, 0);
    }

    @Override // g42
    public final void V() {
        this.O.E0(0);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.O7));
        hashSet.add(Integer.valueOf(fqd.N7));
        hashSet.add(Integer.valueOf(fqd.M7));
        hashSet.add(Integer.valueOf(fqd.L7));
        hashSet.add(Integer.valueOf(fqd.K7));
        hashSet.add(Integer.valueOf(fqd.J7));
        hashSet.add(Integer.valueOf(fqd.I7));
        hashSet.add(Integer.valueOf(fqd.D7));
        hashSet.add(Integer.valueOf(fqd.k5));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.c6));
    }

    public final void d0() {
        this.T.setVisibility(this.O.getAdapter().b() == 2 ? 0 : 8);
        f0();
    }

    public final void f0() {
        View childAt;
        v94 v94Var = this.T;
        if (v94Var.getVisibility() != 0 || (childAt = this.O.getChildAt(0)) == null) {
            return;
        }
        v94Var.setTranslationY((childAt.getTop() + (v94Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override // g42
    public int getCurrentItemTop() {
        cw cwVar = this.O;
        if (cwVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = cwVar.getChildAt(0);
        zm9 zm9Var = (zm9) cwVar.J(childAt);
        int top = (childAt.getTop() - this.d.W.c) - an.M(8.0f);
        int i = (top <= 0 || zm9Var == null || zm9Var.b() != 0) ? 0 : top;
        bp0 bp0Var = this.M;
        if (top < 0 || zm9Var == null || zm9Var.b() != 0) {
            bp0Var.a(true, true);
            top = i;
        } else {
            bp0Var.a(false, true);
        }
        this.N.setTranslationY(top);
        return an.M(12.0f) + top;
    }

    @Override // g42
    public int getFirstOffset() {
        return an.M(4.0f) + getListTopPadding();
    }

    @Override // g42
    public int getListTopPadding() {
        return this.O.getPaddingTop();
    }

    @Override // g42
    public int getSelectedItemsCount() {
        return 0;
    }

    @Override // g42
    public ArrayList<jrd> getThemeDescriptions() {
        ArrayList<jrd> arrayList = new ArrayList<>();
        arrayList.add(new jrd(this.T, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.W6));
        arrayList.add(new jrd(this.T, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.b6));
        int i = fqd.k5;
        arrayList.add(new jrd(this.O, 0, new Class[]{ra2.class}, new String[]{"nameTextView"}, (Drawable[]) null, (ird) null, i));
        return arrayList;
    }

    @Override // g42
    public final void j(ArrayList arrayList) {
        arrayList.add(this.T);
        super.j(arrayList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        f0();
    }

    @Override // g42
    public final boolean s() {
        return this.U.h();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(go0 go0Var) {
        k42 k42Var = this.U;
        if (k42Var != null) {
            k42Var.setupBlurredBackground(go0Var.c(k42Var, d0g.a(this.c), false));
        }
    }

    @Override // ypd
    public final void updateColors() {
    }

    @Override // g42
    public final void w() {
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
