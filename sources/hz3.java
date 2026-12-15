// default package

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hz3 extends iz3 implements kv7 {
    public final cv b;
    public final fz3 c;
    public final rz3 d;
    public final gz3 e;
    public final ez3 f;
    public final ArrayList h;
    public final ArrayList n;
    public final /* synthetic */ yz3 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hz3(yz3 yz3Var, Context context) {
        super(context);
        this.r = yz3Var;
        this.f = new ez3();
        this.h = new ArrayList();
        this.n = new ArrayList();
        cv cvVar = new cv((byte) 16, context, (Object) this);
        this.b = cvVar;
        fz3 fz3Var = new fz3(this);
        this.c = fz3Var;
        cvVar.setAdapter(fz3Var);
        gz3 gz3Var = new gz3(this);
        this.e = gz3Var;
        cvVar.setLayoutManager(gz3Var);
        byte b = 3;
        cvVar.i(new ks(this, b));
        cvVar.setClipToPadding(true);
        cvVar.setVerticalScrollBarEnabled(false);
        byte b2 = 22;
        u uVar = new u(this, b2);
        cvVar.setOnTouchListener(new h8(this, uVar, b));
        cvVar.setOnItemClickListener(uVar);
        cvVar.setOnScrollListener(new br2(this, (byte) 7));
        addView(cvVar, x2f.d(-1, -1.0f, ov7.D1, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = yz3.y1;
        rz3 rz3Var = new rz3(context, yz3Var.H0);
        this.d = rz3Var;
        rz3Var.x = new la2(this, b2);
        rz3Var.a(2, false);
        addView(rz3Var, x2f.e(-1, -2, 48));
    }

    @Override // iz3
    public final void a(int i) {
        fz3 fz3Var = this.c;
        fz3Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.h1)) {
            fz3Var.F();
        }
        fz3Var.G(null);
    }

    @Override // iz3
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

    @Override // iz3
    public final void c() {
        this.d.setTranslationY(bm.M(10.0f) + Math.max(0.0f, b()));
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.Z0) {
            this.c.H(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = yz3.y1;
        ov7.f(this.r.a).b(this, ov7.Z0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = yz3.y1;
        ov7.f(this.r.a).n(this, ov7.Z0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = yz3.y1;
        int i4 = this.r.s0;
        setPadding(i4, 0, i4, bm.n);
        super.onMeasure(i, i2);
    }
}
