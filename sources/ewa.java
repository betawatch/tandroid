// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ewa extends k25 implements y94 {
    public static final /* synthetic */ int w = 0;
    public final z94 f;
    public final lm9 h;
    public final j25[] n;
    public final atb r;
    public int s;

    public ewa(Context context, atb atbVar, lm9 lm9Var) {
        super(context);
        this.f = new z94(0, this, q53.h, 1600L);
        this.h = lm9Var;
        this.r = atbVar;
        int i = etb.Nl;
        int p1 = etb.p1(0.09411765f, etb.v0(i, atbVar));
        etb.p1(0.1254902f, etb.v0(i, atbVar));
        this.e.setColor(p1);
        this.n = new j25[]{j25.c(context, atbVar, i25.I, 2131749406), j25.c(context, atbVar, i25.x, 2131749423), j25.c(context, atbVar, i25.L, 2131749404)};
        int i2 = 0;
        while (true) {
            j25[] j25VarArr = this.n;
            if (i2 >= j25VarArr.length) {
                j25VarArr[0].f(true, false);
                return;
            } else {
                this.a.addView(j25VarArr[i2], vxe.l(1.0f, 0, -1));
                this.n[i2].setOnClickListener(new w0(this, i2, (byte) 26));
                i2++;
            }
        }
    }

    public final void a(int i) {
        int i2 = this.s;
        if (i2 != i) {
            j25[] j25VarArr = this.n;
            j25VarArr[i2].f(false, true);
            j25VarArr[i].f(true, true);
            this.s = i;
            this.f.a(i);
            this.h.a(Integer.valueOf(i));
        }
    }

    public final void b() {
        float f = this.f.f;
        float V1 = gl.V1(f / 3.0f, gl.M(8.0f), getMeasuredWidth() - gl.M(8.0f));
        float V12 = gl.V1((f + 1.0f) / 3.0f, gl.M(8.0f), getMeasuredWidth() - gl.M(8.0f));
        int measuredHeight = getMeasuredHeight() - gl.M(8.0f);
        Rect rect = this.c;
        rect.set((int) V1, gl.M(8.0f), (int) V12, measuredHeight);
        int M = gl.M(this.b * 7.0f);
        Rect rect2 = this.d;
        rect2.set(rect);
        int i = -M;
        rect2.inset(i, i);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        b();
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        b();
        invalidate();
    }

    @Override // y94
    public final void D(float f, int i) {
    }
}
