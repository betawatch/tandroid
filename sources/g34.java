// default package

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g34 extends h34 implements m28 {
    public final cw b;
    public final e34 c;
    public final q34 d;
    public final f34 e;
    public final c34 f;
    public final ArrayList h;
    public final ArrayList n;
    public final /* synthetic */ x34 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g34(x34 x34Var, Context context) {
        super(context);
        this.r = x34Var;
        this.f = new c34();
        this.h = new ArrayList();
        this.n = new ArrayList();
        cw cwVar = new cw((byte) 15, context, (Object) this);
        this.b = cwVar;
        e34 e34Var = new e34(this);
        this.c = e34Var;
        cwVar.setAdapter(e34Var);
        f34 f34Var = new f34(this);
        this.e = f34Var;
        cwVar.setLayoutManager(f34Var);
        cwVar.i(new kt(this, (byte) 5));
        cwVar.setClipToPadding(true);
        cwVar.setVerticalScrollBarEnabled(false);
        t tVar = new t(this, (byte) 23);
        cwVar.setOnTouchListener(new h8(this, tVar, (byte) 3));
        cwVar.setOnItemClickListener(tVar);
        cwVar.setOnScrollListener(new ss2(this, (byte) 8));
        addView(cwVar, hyg.d(-1, -1.0f, q28.D1, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = x34.B1;
        q34 q34Var = new q34(context, x34Var.K0);
        this.d = q34Var;
        q34Var.x = new gc2(this, (byte) 22);
        q34Var.a(2, false);
        addView(q34Var, hyg.e(-1, -2, 48));
    }

    @Override // h34
    public final void a(int i) {
        e34 e34Var = this.c;
        e34Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.k1)) {
            e34Var.F();
        }
        e34Var.G(null);
    }

    @Override // h34
    public final float b() {
        int i = 0;
        while (true) {
            cw cwVar = this.b;
            if (i >= cwVar.getChildCount()) {
                return 0.0f;
            }
            Object tag = cwVar.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return Math.max(0, r2.getBottom());
            }
            i++;
        }
    }

    @Override // h34
    public final void c() {
        this.d.setTranslationY(an.M(10.0f) + Math.max(0.0f, b()));
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.Z0) {
            this.c.H(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = x34.B1;
        q28.f(this.r.a).b(this, q28.Z0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = x34.B1;
        q28.f(this.r.a).n(this, q28.Z0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = x34.B1;
        int i4 = this.r.v0;
        setPadding(i4, 0, i4, an.n);
        super.onMeasure(i, i2);
    }
}
