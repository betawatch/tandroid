// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class mr0 extends View {
    public final oqa a;
    public final nr0 b;
    public final rhc c;
    public int d;
    public float e;

    public mr0(int i, z6c z6cVar, Context context) {
        super(context);
        oqa oqaVar = new oqa(z6cVar);
        this.a = oqaVar;
        this.b = new nr0(context, i, z6cVar, oqaVar);
        rhc rhcVar = new rhc(i, this, z6cVar, oqaVar, true);
        this.c = rhcVar;
        rhcVar.f = new t3c("", 14.0f, cn.o());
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
        nr0 nr0Var = this.b;
        int i = ((measuredWidth - nr0Var.i) + sideMenuWidth) / 2;
        int M = cn.M(34.0f);
        float f = sideMenuWidth;
        this.a.c(getMeasuredWidth(), this.d, f / 2.0f, this.e);
        this.c.c(canvas, getWidth(), f, 0.0f, 1.0f, 1.0f, false);
        nr0Var.setBounds(i, M, nr0Var.i + i, nr0Var.j + M);
        nr0Var.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(40.0f) + this.b.j, TLObject.FLAG_30));
    }

    public void setDialogId(long j) {
        nr0 nr0Var = this.b;
        t3c t3cVar = nr0Var.e;
        TLRPC.User b2 = cq7.w1(nr0Var.b).b2(Long.valueOf(j));
        t3c t3cVar2 = nr0Var.f;
        t3cVar2.l(1);
        t3cVar2.o(9999.0f);
        t3cVar2.p(uo6.a0(null, null, 2131753025, lvc.r(b2)));
        float b = (t3cVar2.b() / 2.0f) * 1.2f;
        t3cVar2.l(4);
        float f = (int) (cn.q.x * 0.95f);
        t3cVar2.o(Math.min(f, b));
        if (t3cVar2.b.getLineCount() > 2) {
            t3cVar2.o(Math.min(f, b * 1.2f));
        }
        float min = Math.min(Math.max(Math.max(0.0f, t3cVar2.b()), t3cVar.b()) + cn.M(32.0f), f);
        float h = t3cVar2.h() + t3cVar.h() + cn.M(17.0f) + 0.0f + cn.M(70.0f) + cn.M(14.0f) + cn.M(4.0f) + cn.M(2.0f) + cn.M(20.0f) + cn.M(5.0f);
        nr0Var.i = (int) min;
        nr0Var.j = (int) h;
    }
}
