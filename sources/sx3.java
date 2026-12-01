// default package

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class sx3 extends tx3 implements jr7 {
    public final eu b;
    public final qx3 c;
    public final cy3 d;
    public final rx3 e;
    public final ox3 f;
    public final ArrayList h;
    public final ArrayList n;
    public final /* synthetic */ jy3 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sx3(jy3 jy3Var, Context context) {
        super(context);
        this.r = jy3Var;
        this.f = new ox3();
        this.h = new ArrayList();
        this.n = new ArrayList();
        eu euVar = new eu((byte) 15, context, (Object) this);
        this.b = euVar;
        qx3 qx3Var = new qx3(this);
        this.c = qx3Var;
        euVar.setAdapter(qx3Var);
        rx3 rx3Var = new rx3(this);
        this.e = rx3Var;
        euVar.setLayoutManager(rx3Var);
        byte b = 3;
        euVar.i(new jr(this, b));
        euVar.setClipToPadding(true);
        euVar.setVerticalScrollBarEnabled(false);
        byte b2 = 22;
        u uVar = new u(this, b2);
        euVar.setOnTouchListener(new f8(this, uVar, b));
        euVar.setOnItemClickListener(uVar);
        euVar.setOnScrollListener(new tp2(this, (byte) 7));
        addView(euVar, uxe.d(-1, -1.0f, nr7.D1, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = jy3.y1;
        cy3 cy3Var = new cy3(context, jy3Var.H0);
        this.d = cy3Var;
        cy3Var.x = new o92(this, b2);
        cy3Var.a(2, false);
        addView(cy3Var, uxe.e(-1, -2, 48));
    }

    @Override // tx3
    public final void a(int i) {
        qx3 qx3Var = this.c;
        qx3Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.h1)) {
            qx3Var.F();
        }
        qx3Var.G(null);
    }

    @Override // tx3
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

    @Override // tx3
    public final void c() {
        this.d.setTranslationY(gl.M(10.0f) + Math.max(0.0f, b()));
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.X0) {
            this.c.H(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = jy3.y1;
        nr7.f(this.r.a).b(this, nr7.X0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = jy3.y1;
        nr7.f(this.r.a).n(this, nr7.X0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = jy3.y1;
        int i4 = this.r.s0;
        setPadding(i4, 0, i4, gl.n);
        super.onMeasure(i, i2);
    }
}
