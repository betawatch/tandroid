// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class nr0 extends View {
    public final ora a;
    public final or0 b;
    public final bjc c;
    public int d;
    public float e;

    public nr0(int i, h8c h8cVar, Context context) {
        super(context);
        ora oraVar = new ora(h8cVar);
        this.a = oraVar;
        this.b = new or0(context, i, h8cVar, oraVar);
        bjc bjcVar = new bjc(i, this, h8cVar, oraVar, true);
        this.c = bjcVar;
        bjcVar.f = new z4c("", 14.0f, cn.o());
    }

    public final void a(float f, int i) {
        this.d = i;
        this.e = f;
    }

    public int getSideMenuWidth() {
        return 0;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int sideMenuWidth = getSideMenuWidth();
        int measuredWidth = getMeasuredWidth();
        or0 or0Var = this.b;
        int i = ((measuredWidth - or0Var.i) + sideMenuWidth) / 2;
        int M = cn.M(34.0f);
        float f = sideMenuWidth;
        this.a.c(getMeasuredWidth(), this.d, f / 2.0f, this.e);
        this.c.c(canvas, getWidth(), f, 0.0f, 1.0f, 1.0f, false);
        or0Var.setBounds(i, M, or0Var.i + i, or0Var.j + M);
        or0Var.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(40.0f) + this.b.j, TLObject.FLAG_30));
    }

    public void setDialogId(long j) {
        or0 or0Var = this.b;
        z4c z4cVar = or0Var.e;
        TLRPC.User a2 = pq7.v1(or0Var.b).a2(Long.valueOf(j));
        z4c z4cVar2 = or0Var.f;
        z4cVar2.l(1);
        z4cVar2.o(9999.0f);
        z4cVar2.p(xo6.a0(null, null, 2131753025, uwc.r(a2)));
        float b = (z4cVar2.b() / 2.0f) * 1.2f;
        z4cVar2.l(4);
        float f = (int) (cn.q.x * 0.95f);
        z4cVar2.o(Math.min(f, b));
        if (z4cVar2.b.getLineCount() > 2) {
            z4cVar2.o(Math.min(f, b * 1.2f));
        }
        float min = Math.min(Math.max(Math.max(0.0f, z4cVar2.b()), z4cVar.b()) + cn.M(32.0f), f);
        float h = z4cVar2.h() + z4cVar.h() + cn.M(17.0f) + 0.0f + cn.M(70.0f) + cn.M(14.0f) + cn.M(4.0f) + cn.M(2.0f) + cn.M(20.0f) + cn.M(5.0f);
        or0Var.i = (int) min;
        or0Var.j = (int) h;
    }
}
