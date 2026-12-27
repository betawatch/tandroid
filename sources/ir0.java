// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class ir0 extends View {
    public final hqa a;
    public final jr0 b;
    public final s0e c;
    public int d;
    public float e;

    public ir0(int i, bqd bqdVar, Context context) {
        super(context);
        hqa hqaVar = new hqa(bqdVar);
        this.a = hqaVar;
        this.b = new jr0(context, i, bqdVar, hqaVar);
        s0e s0eVar = new s0e(i, this, bqdVar, hqaVar, true);
        this.c = s0eVar;
        s0eVar.f = new vmd("", 14.0f, an.o());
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
        jr0 jr0Var = this.b;
        int i = ((measuredWidth - jr0Var.i) + sideMenuWidth) / 2;
        int M = an.M(34.0f);
        float f = sideMenuWidth;
        this.a.c(getMeasuredWidth(), this.d, f / 2.0f, this.e);
        this.c.c(canvas, getWidth(), f, 0.0f, 1.0f, 1.0f, false);
        jr0Var.setBounds(i, M, jr0Var.i + i, jr0Var.j + M);
        jr0Var.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(40.0f) + this.b.j, TLObject.FLAG_30));
    }

    public void setDialogId(long j) {
        jr0 jr0Var = this.b;
        vmd vmdVar = jr0Var.e;
        TLRPC.User b2 = wp7.w1(jr0Var.b).b2(Long.valueOf(j));
        vmd vmdVar2 = jr0Var.f;
        vmdVar2.l(1);
        vmdVar2.o(9999.0f);
        vmdVar2.p(oo6.a0(null, null, 2131753025, nee.r(b2)));
        float b = (vmdVar2.b() / 2.0f) * 1.2f;
        vmdVar2.l(4);
        float f = (int) (an.q.x * 0.95f);
        vmdVar2.o(Math.min(f, b));
        if (vmdVar2.b.getLineCount() > 2) {
            vmdVar2.o(Math.min(f, b * 1.2f));
        }
        float min = Math.min(Math.max(Math.max(0.0f, vmdVar2.b()), vmdVar.b()) + an.M(32.0f), f);
        float h = vmdVar2.h() + vmdVar.h() + an.M(17.0f) + 0.0f + an.M(70.0f) + an.M(14.0f) + an.M(4.0f) + an.M(2.0f) + an.M(20.0f) + an.M(5.0f);
        jr0Var.i = (int) min;
        jr0Var.j = (int) h;
    }
}
