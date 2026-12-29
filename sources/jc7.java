// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jc7 extends FrameLayout implements rle {
    public final ule a;
    public final uo b;
    public final uo c;

    public jc7(Context context, ule uleVar) {
        super(context);
        this.a = uleVar;
        uo uoVar = new uo(true, true, true);
        this.b = uoVar;
        i63 i63Var = i63.h;
        uoVar.n(0.3f, 430L, i63Var);
        uoVar.x(nm.o());
        uoVar.u(yle.u0(yle.u8, uleVar));
        uoVar.w(nm.M(18.0f));
        uoVar.q(!fj6.a0);
        uoVar.setCallback(this);
        Point point = nm.q;
        uoVar.N = point.x;
        uo uoVar2 = new uo(true, true, true);
        this.c = uoVar2;
        uoVar2.n(0.3f, 430L, i63Var);
        uoVar2.u(yle.u0(yle.v8, uleVar));
        uoVar2.w(nm.M(14.0f));
        uoVar2.q(!fj6.a0);
        uoVar2.setCallback(this);
        uoVar2.N = point.x;
    }

    public final void a(CharSequence charSequence, boolean z) {
        this.c.t(charSequence, z && !fj6.a0, true);
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.v8));
    }

    public final void b(CharSequence charSequence, boolean z) {
        this.b.t(charSequence, z && !fj6.a0, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = nm.M(29.0f);
        int M2 = nm.M(18.83f);
        uo uoVar = this.c;
        float Y1 = nm.Y1(uoVar.i(), M, M2);
        int paddingLeft = getPaddingLeft();
        int i = (int) Y1;
        int M3 = i - nm.M(32.0f);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int M4 = nm.M(32.0f) + i;
        uo uoVar2 = this.b;
        uoVar2.setBounds(paddingLeft, M3, measuredWidth, M4);
        uoVar2.draw(canvas);
        uoVar.setBounds(getPaddingLeft(), r0 - nm.M(32.0f), getMeasuredWidth() - getPaddingRight(), nm.M(32.0f) + r0);
        uoVar.draw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(56.0f), TLObject.FLAG_30));
        setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
    }

    @Override // rle
    public final void updateColors() {
        try {
            uo uoVar = this.b;
            ule uleVar = this.a;
            if (uoVar != null) {
                uoVar.u(yle.u0(yle.u8, uleVar));
            }
            uo uoVar2 = this.c;
            if (uoVar2 != null) {
                uoVar2.u(yle.u0(yle.v8, uleVar));
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b == drawable || this.c == drawable || super.verifyDrawable(drawable);
    }
}
