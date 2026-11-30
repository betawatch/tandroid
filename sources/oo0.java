// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class oo0 extends View {
    public final trb a;
    public final po0 b;
    public final a2c c;
    public int d;
    public float e;

    public oo0(int i, trb trbVar, Context context) {
        super(context);
        this.a = trbVar;
        this.b = new po0(i, trbVar, context);
        a2c a2cVar = new a2c(i, this, trbVar, true);
        this.c = a2cVar;
        a2cVar.e = new mob("", 14.0f, hl.o());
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
        po0 po0Var = this.b;
        int i = ((measuredWidth - po0Var.h) + sideMenuWidth) / 2;
        int M = hl.M(34.0f);
        int measuredWidth2 = getMeasuredWidth();
        float f = sideMenuWidth;
        float f2 = f / 2.0f;
        int i2 = this.d;
        float f3 = this.e;
        trb trbVar = this.a;
        if (trbVar != null) {
            trbVar.b(f2, f3, measuredWidth2, i2);
        } else {
            xrb.q(f2, f3, measuredWidth2, i2);
        }
        this.c.c(canvas, getWidth(), f, 0.0f, 1.0f, 1.0f, false);
        po0Var.setBounds(i, M, po0Var.h + i, po0Var.i + M);
        po0Var.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), tn8.E(40.0f, this.b.i, TLObject.FLAG_30));
    }

    public void setDialogId(long j) {
        po0 po0Var = this.b;
        mob mobVar = po0Var.d;
        TLRPC.User X1 = ef7.s1(po0Var.b).X1(Long.valueOf(j));
        mob mobVar2 = po0Var.e;
        mobVar2.l(1);
        mobVar2.o(9999.0f);
        mobVar2.p(xd6.a0(null, null, 2131753055, jfc.r(X1)));
        float b = (mobVar2.b() / 2.0f) * 1.2f;
        mobVar2.l(4);
        float f = (int) (hl.q.x * 0.95f);
        mobVar2.o(Math.min(f, b));
        if (mobVar2.b.getLineCount() > 2) {
            mobVar2.o(Math.min(f, b * 1.2f));
        }
        float min = Math.min(Math.max(Math.max(0.0f, mobVar2.b()), mobVar.b()) + hl.M(32.0f), f);
        float h = mobVar2.h() + mobVar.h() + hl.M(17.0f) + 0.0f + hl.M(70.0f) + hl.M(14.0f) + hl.M(4.0f) + hl.M(2.0f) + hl.M(20.0f) + hl.M(5.0f);
        po0Var.h = (int) min;
        po0Var.i = (int) h;
    }
}
