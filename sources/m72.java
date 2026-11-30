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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class m72 extends k12 implements qrb, hq7, d94 {
    public final k72 E;
    public final n34 F;
    public final o12 G;
    public final fm0 n;
    public final FrameLayout r;
    public final fu s;
    public final v22 w;
    public final HashSet x;
    public final j72 y;

    public m72(s12 s12Var, trb trbVar, Context context) {
        super(s12Var, trbVar, context);
        this.n = new fm0(0, this, v43.h, 380L, false);
        this.x = new HashSet();
        this.E = new k72(this, context);
        r12 r12Var = new r12(xrb.d6, trbVar, context);
        r12Var.setVisibility(4);
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        o12 o12Var = new o12(this.b, trbVar, context);
        this.G = o12Var;
        o12Var.setPadding(hl.M(4.0f), hl.M(4.0f), hl.M(4.0f), hl.M(4.0f));
        byte b = 9;
        b7 b7Var = new b7(this, b);
        l7 l7Var = o12Var.r;
        l7Var.addTextChangedListener(b7Var);
        l7Var.setHint(xd6.M0(2131752629, null));
        frameLayout.addView(r12Var, rwe.g());
        FrameLayout.LayoutParams d = rwe.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += hl.m;
        frameLayout.addView(o12Var, d);
        n34 n34Var = new n34(context, trbVar);
        this.F = n34Var;
        n34Var.c();
        addView(n34Var, rwe.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        fu fuVar = new fu(this, context, trbVar, (byte) 11);
        this.s = fuVar;
        fuVar.u1();
        setBlur3Capture(fuVar);
        this.d = fuVar;
        this.h = true;
        this.f = true;
        lq7.e().h(fuVar, lq7.l4, new df2(this, (byte) 19));
        fuVar.setClipToPadding(false);
        getContext();
        v22 v22Var = new v22(this, hl.M(9.0f), fuVar, (byte) 4);
        this.w = v22Var;
        fuVar.setLayoutManager(v22Var);
        v22Var.P = false;
        fuVar.setHorizontalScrollBarEnabled(false);
        fuVar.setVerticalScrollBarEnabled(false);
        fuVar.setClipToPadding(false);
        addView(fuVar, rwe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        j72 j72Var = new j72(this, context);
        this.y = j72Var;
        fuVar.setAdapter(j72Var);
        vsb.l(fuVar, 21, xrb.A5, trbVar);
        fuVar.setOnItemClickListener(new u(this, b));
        fuVar.setOnScrollListener(new y(this, (byte) 22));
        FrameLayout.LayoutParams e = rwe.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += hl.m;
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
        ba9 ba9Var = (ba9) fuVar.H(childAt);
        if (ba9Var == null) {
            return -1000;
        }
        int paddingTop = fuVar.getPaddingTop();
        if (ba9Var.b() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    @Override // k12
    public final void C(int i, int i2) {
        int i3;
        s12 s12Var = this.b;
        if (s12Var.o3.Q() > hl.M(20.0f)) {
            i3 = hl.M(8.0f);
            s12Var.r0 = false;
        } else {
            if (!hl.P1()) {
                Point point = hl.q;
                if (point.x > point.y) {
                    i3 = (int) (i2 / 3.5f);
                    s12Var.r0 = true;
                }
            }
            i3 = (i2 / 5) << 1;
            s12Var.r0 = true;
        }
        this.s.t1(0, i3 + hl.m, 0, this.e);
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
        n34 n34Var = this.F;
        if (n34Var.getVisibility() != 0 || (childAt = this.s.getChildAt(0)) == null) {
            return;
        }
        n34Var.setTranslationY((childAt.getTop() + (n34Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.q5));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.i6));
    }

    @Override // k12
    public int getCurrentItemTop() {
        fu fuVar = this.s;
        if (fuVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = fuVar.getChildAt(0);
        ba9 ba9Var = (ba9) fuVar.H(childAt);
        int top = (childAt.getTop() - hl.m) - hl.M(8.0f);
        int i = (top <= 0 || ba9Var == null || ba9Var.b() != 0) ? 0 : top;
        fm0 fm0Var = this.n;
        if (top < 0 || ba9Var == null || ba9Var.b() != 0) {
            fm0Var.a(true, true);
            top = i;
        } else {
            fm0Var.a(false, true);
        }
        this.r.setTranslationY(top);
        return hl.M(12.0f) + top;
    }

    @Override // k12
    public int getFirstOffset() {
        return hl.M(4.0f) + getListTopPadding();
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
    public ArrayList<xsb> getThemeDescriptions() {
        ArrayList<xsb> arrayList = new ArrayList<>();
        arrayList.add(new xsb(this.F, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.c7));
        arrayList.add(new xsb(this.F, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.h6));
        int i = xrb.q5;
        arrayList.add(new xsb(this.s, 0, new Class[]{l72.class}, new String[]{"nameTextView"}, (Drawable[]) null, (wsb) null, i));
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
            o12Var.setupBlurredBackground(ll0Var.c(o12Var, cyd.a(this.a), false));
        }
    }

    @Override // k12
    public final void p() {
    }

    @Override // qrb
    public final void updateColors() {
    }

    @Override // d94
    public final void X(float f, int i) {
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
    }
}
