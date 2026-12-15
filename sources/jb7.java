// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class jb7 extends FrameLayout implements xxb {
    public final ayb a;
    public final io b;
    public final io c;

    public jb7(Context context, ayb aybVar) {
        super(context);
        this.a = aybVar;
        io ioVar = new io(true, true, true);
        this.b = ioVar;
        f73 f73Var = f73.h;
        ioVar.n(0.3f, 430L, f73Var);
        ioVar.x(bm.o());
        ioVar.u(eyb.u0(eyb.u8, aybVar));
        ioVar.w(bm.M(18.0f));
        ioVar.q(!ii6.a0);
        ioVar.setCallback(this);
        Point point = bm.q;
        ioVar.N = point.x;
        io ioVar2 = new io(true, true, true);
        this.c = ioVar2;
        ioVar2.n(0.3f, 430L, f73Var);
        ioVar2.u(eyb.u0(eyb.v8, aybVar));
        ioVar2.w(bm.M(14.0f));
        ioVar2.q(!ii6.a0);
        ioVar2.setCallback(this);
        ioVar2.N = point.x;
    }

    public final void a(CharSequence charSequence, boolean z) {
        this.c.t(charSequence, z && !ii6.a0, true);
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.v8));
    }

    public final void b(CharSequence charSequence, boolean z) {
        this.b.t(charSequence, z && !ii6.a0, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = bm.M(29.0f);
        int M2 = bm.M(18.83f);
        io ioVar = this.c;
        float X1 = bm.X1(ioVar.i(), M, M2);
        int paddingLeft = getPaddingLeft();
        int i = (int) X1;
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

    @Override // xxb
    public final void updateColors() {
        try {
            io ioVar = this.b;
            ayb aybVar = this.a;
            if (ioVar != null) {
                ioVar.u(eyb.u0(eyb.u8, aybVar));
            }
            io ioVar2 = this.c;
            if (ioVar2 != null) {
                ioVar2.u(eyb.u0(eyb.v8, aybVar));
            }
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b == drawable || this.c == drawable || super.verifyDrawable(drawable);
    }
}
