// default package

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class rx3 extends sx3 implements kr7 {
    public final eu b;
    public final px3 c;
    public final by3 d;
    public final qx3 e;
    public final ox3 f;
    public final ArrayList h;
    public final ArrayList n;
    public final /* synthetic */ iy3 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rx3(iy3 iy3Var, Context context) {
        super(context);
        this.r = iy3Var;
        this.f = new ox3();
        this.h = new ArrayList();
        this.n = new ArrayList();
        eu euVar = new eu((byte) 15, context, (Object) this);
        this.b = euVar;
        px3 px3Var = new px3(this);
        this.c = px3Var;
        euVar.setAdapter(px3Var);
        qx3 qx3Var = new qx3(this);
        this.e = qx3Var;
        euVar.setLayoutManager(qx3Var);
        byte b = 3;
        euVar.i(new jr(this, b));
        euVar.setClipToPadding(true);
        euVar.setVerticalScrollBarEnabled(false);
        byte b2 = 22;
        u uVar = new u(this, b2);
        euVar.setOnTouchListener(new f8(this, uVar, b));
        euVar.setOnItemClickListener(uVar);
        euVar.setOnScrollListener(new tp2(this, (byte) 7));
        addView(euVar, vxe.d(-1, -1.0f, or7.D1, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = iy3.y1;
        by3 by3Var = new by3(context, iy3Var.H0);
        this.d = by3Var;
        by3Var.x = new o92(this, b2);
        by3Var.a(2, false);
        addView(by3Var, vxe.e(-1, -2, 48));
    }

    @Override // sx3
    public final void a(int i) {
        px3 px3Var = this.c;
        px3Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.h1)) {
            px3Var.F();
        }
        px3Var.G(null);
    }

    @Override // sx3
    public final float b() {
        int i = 0;
        while (true) {
            eu euVar = this.b;
            if (i >= euVar.getChildCount()) {
                return 0.0f;
            }
            Object tag = euVar.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return Math.max(0, r2.getBottom());
            }
            i++;
        }
    }

    @Override // sx3
    public final void c() {
        this.d.setTranslationY(gl.M(10.0f) + Math.max(0.0f, b()));
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.X0) {
            this.c.H(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = iy3.y1;
        or7.f(this.r.a).b(this, or7.X0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = iy3.y1;
        or7.f(this.r.a).n(this, or7.X0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = iy3.y1;
        int i4 = this.r.s0;
        setPadding(i4, 0, i4, gl.n);
        super.onMeasure(i, i2);
    }
}
