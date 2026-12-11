// default package

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ty3 extends uy3 implements nu7 {
    public final bv b;
    public final ry3 c;
    public final dz3 d;
    public final sy3 e;
    public final qy3 f;
    public final ArrayList h;
    public final ArrayList n;
    public final /* synthetic */ kz3 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ty3(kz3 kz3Var, Context context) {
        super(context);
        this.r = kz3Var;
        this.f = new qy3();
        this.h = new ArrayList();
        this.n = new ArrayList();
        bv bvVar = new bv((byte) 15, context, (Object) this);
        this.b = bvVar;
        ry3 ry3Var = new ry3(this);
        this.c = ry3Var;
        bvVar.setAdapter(ry3Var);
        sy3 sy3Var = new sy3(this);
        this.e = sy3Var;
        bvVar.setLayoutManager(sy3Var);
        byte b = 3;
        bvVar.i(new js(this, b));
        bvVar.setClipToPadding(true);
        bvVar.setVerticalScrollBarEnabled(false);
        byte b2 = 22;
        u uVar = new u(this, b2);
        bvVar.setOnTouchListener(new h8(this, uVar, b));
        bvVar.setOnItemClickListener(uVar);
        bvVar.setOnScrollListener(new pq2(this, (byte) 7));
        addView(bvVar, b1f.d(-1, -1.0f, ru7.D1, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = kz3.y1;
        dz3 dz3Var = new dz3(context, kz3Var.H0);
        this.d = dz3Var;
        dz3Var.x = new ia2(this, b2);
        dz3Var.a(2, false);
        addView(dz3Var, b1f.e(-1, -2, 48));
    }

    @Override // uy3
    public final void a(int i) {
        ry3 ry3Var = this.c;
        ry3Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.h1)) {
            ry3Var.F();
        }
        ry3Var.G(null);
    }

    @Override // uy3
    public final float b() {
        int i = 0;
        while (true) {
            bv bvVar = this.b;
            if (i >= bvVar.getChildCount()) {
                return 0.0f;
            }
            Object tag = bvVar.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return Math.max(0, r2.getBottom());
            }
            i++;
        }
    }

    @Override // uy3
    public final void c() {
        this.d.setTranslationY(am.M(10.0f) + Math.max(0.0f, b()));
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.Z0) {
            this.c.H(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = kz3.y1;
        ru7.f(this.r.a).b(this, ru7.Z0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = kz3.y1;
        ru7.f(this.r.a).n(this, ru7.Z0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = kz3.y1;
        int i4 = this.r.s0;
        setPadding(i4, 0, i4, am.n);
        super.onMeasure(i, i2);
    }
}
