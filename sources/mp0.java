// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class mp0 extends View {
    public final hvb a;
    public final np0 b;
    public final p5c c;
    public int d;
    public float e;

    public mp0(int i, hvb hvbVar, Context context) {
        super(context);
        this.a = hvbVar;
        this.b = new np0(i, hvbVar, context);
        p5c p5cVar = new p5c(i, this, hvbVar, true);
        this.c = p5cVar;
        p5cVar.e = new asb("", 14.0f, pl.o());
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
        np0 np0Var = this.b;
        int i = ((measuredWidth - np0Var.h) + sideMenuWidth) / 2;
        int M = pl.M(34.0f);
        int measuredWidth2 = getMeasuredWidth();
        float f = sideMenuWidth;
        float f2 = f / 2.0f;
        int i2 = this.d;
        float f3 = this.e;
        hvb hvbVar = this.a;
        if (hvbVar != null) {
            hvbVar.c(f2, f3, measuredWidth2, i2);
        } else {
            lvb.q(f2, f3, measuredWidth2, i2);
        }
        this.c.c(canvas, getWidth(), f, 0.0f, 1.0f, 1.0f, false);
        np0Var.setBounds(i, M, np0Var.h + i, np0Var.i + M);
        np0Var.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), xq8.E(40.0f, this.b.i, TLObject.FLAG_30));
    }

    public void setDialogId(long j) {
        np0 np0Var = this.b;
        asb asbVar = np0Var.d;
        TLRPC.User X1 = kh7.s1(np0Var.b).X1(Long.valueOf(j));
        asb asbVar2 = np0Var.e;
        asbVar2.l(1);
        asbVar2.o(9999.0f);
        asbVar2.p(ag6.a0(null, null, 2131753055, bjc.r(X1)));
        float b = (asbVar2.b() / 2.0f) * 1.2f;
        asbVar2.l(4);
        float f = (int) (pl.q.x * 0.95f);
        asbVar2.o(Math.min(f, b));
        if (asbVar2.b.getLineCount() > 2) {
            asbVar2.o(Math.min(f, b * 1.2f));
        }
        float min = Math.min(Math.max(Math.max(0.0f, asbVar2.b()), asbVar.b()) + pl.M(32.0f), f);
        float h = asbVar2.h() + asbVar.h() + pl.M(17.0f) + 0.0f + pl.M(70.0f) + pl.M(14.0f) + pl.M(4.0f) + pl.M(2.0f) + pl.M(20.0f) + pl.M(5.0f);
        np0Var.h = (int) min;
        np0Var.i = (int) h;
    }
}
