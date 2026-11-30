// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class l72 extends k12 implements hqb, ap7, b94 {
    public final j72 E;
    public final k34 F;
    public final o12 G;
    public final fm0 n;
    public final FrameLayout r;
    public final fu s;
    public final v22 w;
    public final HashSet x;
    public final i72 y;

    public l72(s12 s12Var, kqb kqbVar, Context context) {
        super(s12Var, kqbVar, context);
        this.n = new fm0(0, this, t43.h, 380L, false);
        this.x = new HashSet();
        this.E = new j72(this, context);
        r12 r12Var = new r12(pqb.d6, kqbVar, context);
        r12Var.setVisibility(4);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        o12 o12Var = new o12(this.b, kqbVar, context);
        this.G = o12Var;
        o12Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        byte b = 9;
        b7 b7Var = new b7(this, b);
        l7 l7Var = o12Var.r;
        l7Var.addTextChangedListener(b7Var);
        l7Var.setHint(sc6.M0(2131752629, null));
        frameLayout.addView(r12Var, que.g());
        FrameLayout.LayoutParams d = que.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += gl.m;
        frameLayout.addView(o12Var, d);
        k34 k34Var = new k34(context, kqbVar);
        this.F = k34Var;
        k34Var.c();
        addView(k34Var, que.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        fu fuVar = new fu(this, context, kqbVar, (byte) 11);
        this.s = fuVar;
        fuVar.u1();
        setBlur3Capture(fuVar);
        this.d = fuVar;
        this.h = true;
        this.f = true;
        ep7.e().h(fuVar, ep7.l4, new cf2(this, (byte) 19));
        fuVar.setClipToPadding(false);
        getContext();
        v22 v22Var = new v22(this, gl.M(9.0f), fuVar, (byte) 4);
        this.w = v22Var;
        fuVar.setLayoutManager(v22Var);
        v22Var.P = false;
        fuVar.setHorizontalScrollBarEnabled(false);
        fuVar.setVerticalScrollBarEnabled(false);
        fuVar.setClipToPadding(false);
        addView(fuVar, que.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        i72 i72Var = new i72(this, context);
        this.y = i72Var;
        fuVar.setAdapter(i72Var);
        nrb.l(fuVar, 21, pqb.A5, kqbVar);
        fuVar.setOnItemClickListener(new u(this, b));
        fuVar.setOnScrollListener(new y(this, (byte) 22));
        FrameLayout.LayoutParams e = que.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += gl.m;
        addView(frameLayout, e);
        P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentTop() {
        fu fuVar = this.s;
        if (fuVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = fuVar.getChildAt(0);
        v89 v89Var = (v89) fuVar.H(childAt);
        if (v89Var == null) {
            return -1000;
        }
        int paddingTop = fuVar.getPaddingTop();
        if (v89Var.b() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    @Override // k12
    public final void C(int i, int i2) {
        int i3;
        s12 s12Var = this.b;
        if (s12Var.o3.Q() > gl.M(20.0f)) {
            i3 = gl.M(8.0f);
            s12Var.r0 = false;
        } else {
            if (!gl.P1()) {
                Point point = gl.q;
                if (point.x > point.y) {
                    i3 = (int) (i2 / 3.5f);
                    s12Var.r0 = true;
                }
            }
            i3 = (i2 / 5) << 1;
            s12Var.r0 = true;
        }
        this.s.t1(0, i3 + gl.m, 0, this.e);
    }

    @Override // k12
    public final void H(k12 k12Var) {
        this.w.g1(0, 0);
    }

    @Override // k12
    public final void J() {
        this.s.B0(0);
    }

    public final void P() {
        this.F.setVisibility(this.s.getAdapter().b() == 2 ? 0 : 8);
        Q();
    }

    public final void Q() {
        View childAt;
        k34 k34Var = this.F;
        if (k34Var.getVisibility() != 0 || (childAt = this.s.getChildAt(0)) == null) {
            return;
        }
        k34Var.setTranslationY((childAt.getTop() + (k34Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.q5));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
    }

    @Override // k12
    public int getCurrentItemTop() {
        fu fuVar = this.s;
        if (fuVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = fuVar.getChildAt(0);
        v89 v89Var = (v89) fuVar.H(childAt);
        int top = (childAt.getTop() - gl.m) - gl.M(8.0f);
        int i = (top <= 0 || v89Var == null || v89Var.b() != 0) ? 0 : top;
        fm0 fm0Var = this.n;
        if (top < 0 || v89Var == null || v89Var.b() != 0) {
            fm0Var.a(true, true);
            top = i;
        } else {
            fm0Var.a(false, true);
        }
        this.r.setTranslationY(top);
        return gl.M(12.0f) + top;
    }

    @Override // k12
    public int getFirstOffset() {
        return gl.M(4.0f) + getListTopPadding();
    }

    @Override // k12
    public int getListTopPadding() {
        return this.s.getPaddingTop();
    }

    @Override // k12
    public int getSelectedItemsCount() {
        return 0;
    }

    @Override // k12
    public ArrayList<prb> getThemeDescriptions() {
        ArrayList<prb> arrayList = new ArrayList<>();
        arrayList.add(new prb(this.F, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.c7));
        arrayList.add(new prb(this.F, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.h6));
        int i = pqb.q5;
        arrayList.add(new prb(this.s, 0, new Class[]{k72.class}, new String[]{"nameTextView"}, (Drawable[]) null, (orb) null, i));
        return arrayList;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Q();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
    }

    public void setupBlurredSearchField(ll0 ll0Var) {
        o12 o12Var = this.G;
        if (o12Var != null) {
            o12Var.setupBlurredBackground(ll0Var.c(o12Var, awd.a(this.a), false));
        }
    }

    @Override // k12
    public final void p() {
    }

    @Override // hqb
    public final void updateColors() {
    }

    @Override // b94
    public final void v0(float f, int i) {
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }

    @Override // b94
    public final void t(int i, float f, float f2, c94 c94Var) {
    }
}
