// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class nc7 extends FrameLayout implements h0c {
    public final k0c a;
    public final io b;
    public final io c;

    public nc7(Context context, k0c k0cVar) {
        super(context);
        this.a = k0cVar;
        io ioVar = new io(true, true, true);
        this.b = ioVar;
        a73 a73Var = a73.h;
        ioVar.n(0.3f, 430L, a73Var);
        ioVar.x(bm.o());
        ioVar.u(p0c.u0(p0c.u8, k0cVar));
        ioVar.w(bm.M(18.0f));
        ioVar.q(!wi6.a0);
        ioVar.setCallback(this);
        Point point = bm.q;
        ioVar.N = point.x;
        io ioVar2 = new io(true, true, true);
        this.c = ioVar2;
        ioVar2.n(0.3f, 430L, a73Var);
        ioVar2.u(p0c.u0(p0c.v8, k0cVar));
        ioVar2.w(bm.M(14.0f));
        ioVar2.q(!wi6.a0);
        ioVar2.setCallback(this);
        ioVar2.N = point.x;
    }

    public final void a(CharSequence charSequence, boolean z) {
        this.c.t(charSequence, z && !wi6.a0, true);
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.v8));
    }

    public final void b(CharSequence charSequence, boolean z) {
        this.b.t(charSequence, z && !wi6.a0, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = bm.M(29.0f);
        int M2 = bm.M(18.83f);
        io ioVar = this.c;
        float Y1 = bm.Y1(ioVar.i(), M, M2);
        int paddingLeft = getPaddingLeft();
        int i = (int) Y1;
        int M3 = i - bm.M(32.0f);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int M4 = bm.M(32.0f) + i;
        io ioVar2 = this.b;
        ioVar2.setBounds(paddingLeft, M3, measuredWidth, M4);
        ioVar2.draw(canvas);
        ioVar.setBounds(getPaddingLeft(), r0 - bm.M(32.0f), getMeasuredWidth() - getPaddingRight(), bm.M(32.0f) + r0);
        ioVar.draw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), TLObject.FLAG_30));
        setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
    }

    @Override // h0c
    public final void updateColors() {
        try {
            io ioVar = this.b;
            k0c k0cVar = this.a;
            if (ioVar != null) {
                ioVar.u(p0c.u0(p0c.u8, k0cVar));
            }
            io ioVar2 = this.c;
            if (ioVar2 != null) {
                ioVar2.u(p0c.u0(p0c.v8, k0cVar));
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b == drawable || this.c == drawable || super.verifyDrawable(drawable);
    }
}
