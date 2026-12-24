// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ni7 extends FrameLayout implements e8c {
    public final h8c a;
    public final jp b;
    public final jp c;

    public ni7(Context context, h8c h8cVar) {
        super(context);
        this.a = h8cVar;
        jp jpVar = new jp(true, true, true);
        this.b = jpVar;
        m93 m93Var = m93.h;
        jpVar.n(0.3f, 430L, m93Var);
        jpVar.x(cn.o());
        jpVar.u(l8c.u0(l8c.u8, h8cVar));
        jpVar.w(cn.M(18.0f));
        jpVar.q(!xo6.a0);
        jpVar.setCallback(this);
        Point point = cn.q;
        jpVar.N = point.x;
        jp jpVar2 = new jp(true, true, true);
        this.c = jpVar2;
        jpVar2.n(0.3f, 430L, m93Var);
        jpVar2.u(l8c.u0(l8c.v8, h8cVar));
        jpVar2.w(cn.M(14.0f));
        jpVar2.q(!xo6.a0);
        jpVar2.setCallback(this);
        jpVar2.N = point.x;
    }

    public final void a(CharSequence charSequence, boolean z) {
        this.c.t(charSequence, z && !xo6.a0, true);
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.v8));
    }

    public final void b(CharSequence charSequence, boolean z) {
        this.b.t(charSequence, z && !xo6.a0, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = cn.M(29.0f);
        int M2 = cn.M(18.83f);
        jp jpVar = this.c;
        float Y1 = cn.Y1(jpVar.i(), M, M2);
        int paddingLeft = getPaddingLeft();
        int i = (int) Y1;
        int M3 = i - cn.M(32.0f);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int M4 = cn.M(32.0f) + i;
        jp jpVar2 = this.b;
        jpVar2.setBounds(paddingLeft, M3, measuredWidth, M4);
        jpVar2.draw(canvas);
        jpVar.setBounds(getPaddingLeft(), r0 - cn.M(32.0f), getMeasuredWidth() - getPaddingRight(), cn.M(32.0f) + r0);
        jpVar.draw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), TLObject.FLAG_30));
        setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
    }

    @Override // e8c
    public final void updateColors() {
        try {
            jp jpVar = this.b;
            h8c h8cVar = this.a;
            if (jpVar != null) {
                jpVar.u(l8c.u0(l8c.u8, h8cVar));
            }
            jp jpVar2 = this.c;
            if (jpVar2 != null) {
                jpVar2.u(l8c.u0(l8c.v8, h8cVar));
            }
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b == drawable || this.c == drawable || super.verifyDrawable(drawable);
    }
}
