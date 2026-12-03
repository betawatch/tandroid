// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class d97 extends FrameLayout implements ptb {
    public final stb a;
    public final un b;
    public final un c;

    public d97(Context context, stb stbVar) {
        super(context);
        this.a = stbVar;
        un unVar = new un(true, true, true);
        this.b = unVar;
        k63 k63Var = k63.h;
        unVar.n(0.3f, 430L, k63Var);
        unVar.x(pl.o());
        unVar.u(wtb.v0(wtb.A8, stbVar));
        unVar.w(pl.M(18.0f));
        unVar.q(!qf6.a0);
        unVar.setCallback(this);
        Point point = pl.q;
        unVar.N = point.x;
        un unVar2 = new un(true, true, true);
        this.c = unVar2;
        unVar2.n(0.3f, 430L, k63Var);
        unVar2.u(wtb.v0(wtb.B8, stbVar));
        unVar2.w(pl.M(14.0f));
        unVar2.q(!qf6.a0);
        unVar2.setCallback(this);
        unVar2.N = point.x;
    }

    public final void a(CharSequence charSequence, boolean z) {
        this.c.t(charSequence, z && !qf6.a0, true);
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.B8));
    }

    public final void b(CharSequence charSequence, boolean z) {
        this.b.t(charSequence, z && !qf6.a0, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = pl.M(29.0f);
        int M2 = pl.M(18.83f);
        un unVar = this.c;
        float W1 = pl.W1(unVar.i(), M, M2);
        int paddingLeft = getPaddingLeft();
        int i = (int) W1;
        int M3 = i - pl.M(32.0f);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int M4 = pl.M(32.0f) + i;
        un unVar2 = this.b;
        unVar2.setBounds(paddingLeft, M3, measuredWidth, M4);
        unVar2.draw(canvas);
        unVar.setBounds(getPaddingLeft(), r0 - pl.M(32.0f), getMeasuredWidth() - getPaddingRight(), pl.M(32.0f) + r0);
        unVar.draw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(56.0f), TLObject.FLAG_30));
        setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
    }

    @Override // ptb
    public final void updateColors() {
        try {
            un unVar = this.b;
            stb stbVar = this.a;
            if (unVar != null) {
                unVar.u(wtb.v0(wtb.A8, stbVar));
            }
            un unVar2 = this.c;
            if (unVar2 != null) {
                unVar2.u(wtb.v0(wtb.B8, stbVar));
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b == drawable || this.c == drawable || super.verifyDrawable(drawable);
    }
}
