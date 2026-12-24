// default package

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class jz3 extends kz3 implements tw7 {
    public final cv b;
    public final hz3 c;
    public final uz3 d;
    public final iz3 e;
    public final gz3 f;
    public final ArrayList h;
    public final ArrayList n;
    public final /* synthetic */ b04 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz3(b04 b04Var, Context context) {
        super(context);
        this.r = b04Var;
        this.f = new gz3();
        this.h = new ArrayList();
        this.n = new ArrayList();
        cv cvVar = new cv((byte) 15, context, (Object) this);
        this.b = cvVar;
        hz3 hz3Var = new hz3(this);
        this.c = hz3Var;
        cvVar.setAdapter(hz3Var);
        iz3 iz3Var = new iz3(this);
        this.e = iz3Var;
        cvVar.setLayoutManager(iz3Var);
        cvVar.i(new ks(this, (byte) 4));
        cvVar.setClipToPadding(true);
        cvVar.setVerticalScrollBarEnabled(false);
        byte b = 22;
        u uVar = new u(this, b);
        cvVar.setOnTouchListener(new h8(this, uVar, (byte) 3));
        cvVar.setOnItemClickListener(uVar);
        cvVar.setOnScrollListener(new zq2(this, (byte) 7));
        addView(cvVar, n6f.d(-1, -1.0f, xw7.D1, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = b04.y1;
        uz3 uz3Var = new uz3(context, b04Var.H0);
        this.d = uz3Var;
        uz3Var.x = new ka2(this, b);
        uz3Var.a(2, false);
        addView(uz3Var, n6f.e(-1, -2, 48));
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

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.Z0) {
            this.c.H(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = b04.y1;
        xw7.f(this.r.a).b(this, xw7.Z0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = b04.y1;
        xw7.f(this.r.a).n(this, xw7.Z0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = b04.y1;
        int i4 = this.r.s0;
        setPadding(i4, 0, i4, bm.n);
        super.onMeasure(i, i2);
    }
}
