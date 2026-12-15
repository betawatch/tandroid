// default package

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jz3 extends kz3 implements nv7 {
    public final cv b;
    public final hz3 c;
    public final tz3 d;
    public final iz3 e;
    public final gz3 f;
    public final ArrayList h;
    public final ArrayList n;
    public final /* synthetic */ a04 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz3(a04 a04Var, Context context) {
        super(context);
        this.r = a04Var;
        this.f = new gz3();
        this.h = new ArrayList();
        this.n = new ArrayList();
        cv cvVar = new cv((byte) 16, context, (Object) this);
        this.b = cvVar;
        hz3 hz3Var = new hz3(this);
        this.c = hz3Var;
        cvVar.setAdapter(hz3Var);
        iz3 iz3Var = new iz3(this);
        this.e = iz3Var;
        cvVar.setLayoutManager(iz3Var);
        byte b = 3;
        cvVar.i(new ks(this, b));
        cvVar.setClipToPadding(true);
        cvVar.setVerticalScrollBarEnabled(false);
        byte b2 = 22;
        u uVar = new u(this, b2);
        cvVar.setOnTouchListener(new h8(this, uVar, b));
        cvVar.setOnItemClickListener(uVar);
        cvVar.setOnScrollListener(new br2(this, (byte) 7));
        addView(cvVar, h3f.d(-1, -1.0f, rv7.D1, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = a04.y1;
        tz3 tz3Var = new tz3(context, a04Var.H0);
        this.d = tz3Var;
        tz3Var.x = new la2(this, b2);
        tz3Var.a(2, false);
        addView(tz3Var, h3f.e(-1, -2, 48));
    }

    @Override // kz3
    public final void a(int i) {
        hz3 hz3Var = this.c;
        hz3Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.h1)) {
            hz3Var.F();
        }
        hz3Var.G(null);
    }

    @Override // kz3
    public final float b() {
        int i = 0;
        while (true) {
            cv cvVar = this.b;
            if (i >= cvVar.getChildCount()) {
                return 0.0f;
            }
            Object tag = cvVar.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return Math.max(0, r2.getBottom());
            }
            i++;
        }
    }

    @Override // kz3
    public final void c() {
        this.d.setTranslationY(bm.M(10.0f) + Math.max(0.0f, b()));
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.Z0) {
            this.c.H(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = a04.y1;
        rv7.f(this.r.a).b(this, rv7.Z0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = a04.y1;
        rv7.f(this.r.a).n(this, rv7.Z0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = a04.y1;
        int i4 = this.r.s0;
        setPadding(i4, 0, i4, bm.n);
        super.onMeasure(i, i2);
    }
}
