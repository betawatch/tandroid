// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class laa extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ule e;
    public final /* synthetic */ Integer f;
    public final /* synthetic */ qba h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public laa(qba qbaVar, Context context, boolean z, boolean z2, ule uleVar, Integer num) {
        super(context);
        this.h = qbaVar;
        this.c = z;
        this.d = z2;
        this.e = uleVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        qba qbaVar = this.h;
        if (!qbaVar.U0) {
            super.dispatchDraw(canvas);
            return;
        }
        if (!this.c) {
            super.dispatchDraw(canvas);
            return;
        }
        canvas.save();
        boolean z = this.d;
        Paint paint = this.b;
        if (z) {
            yle.m(paint);
        }
        paint.setColor(yle.u0(yle.A8, this.e));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        float width = (this.f == null ? getWidth() / 2.0f : r1.intValue()) + nm.M(20.0f);
        float width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (qbaVar.l()) {
            rectF = nm.P;
            rectF.set((width - (qbaVar.e1 * width)) + getPaddingLeft(), sh4.z(1.0f, qbaVar.f1, height, getPaddingTop()), ((width2 - width) * qbaVar.e1) + getPaddingLeft() + width, getPaddingTop() + height);
        } else {
            rectF = nm.P;
            rectF.set((width - (qbaVar.e1 * width)) + getPaddingLeft(), getPaddingTop(), ((width2 - width) * qbaVar.e1) + getPaddingLeft() + width, (height * qbaVar.f1) + getPaddingTop());
        }
        this.a.rewind();
        this.a.addRoundRect(rectF, nm.M(12.0f), nm.M(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }
}
