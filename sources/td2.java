// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class td2 extends View implements evb {
    public final uhc a;
    public final hvb b;
    public int c;
    public int d;
    public fd2 e;
    public float f;
    public int h;

    public td2(Context context, hvb hvbVar) {
        super(context);
        this.b = hvbVar;
        uhc uhcVar = new uhc();
        this.a = uhcVar;
        uhcVar.setCallback(this);
        uhcVar.n = ag6.M0(2131743423, null);
        uhcVar.o = ag6.M0(2131743424, null);
        uhcVar.p = ag6.M0(2131743422, null);
        uhcVar.j = new bp1(this, (byte) 29);
    }

    public final void a(Canvas canvas) {
        hvb hvbVar = this.b;
        if (hvbVar != null) {
            hvbVar.c(0.0f, this.f, getMeasuredWidth(), this.h);
        } else {
            lvb.q(0.0f, this.f, getMeasuredWidth(), this.h);
        }
        float M = pl.M(18.0f);
        float M2 = pl.M(6.0f);
        float M3 = pl.M(18.0f) + this.c;
        float M4 = pl.M(6.0f) + this.d;
        float M5 = pl.M(18.0f);
        float M6 = pl.M(18.0f);
        Paint e = hvbVar != null ? hvbVar.e("paintChatActionBackground") : null;
        if (e == null) {
            e = lvb.T0("paintChatActionBackground");
        }
        canvas.drawRoundRect(M, M2, M3, M4, M5, M6, e);
        if (hvbVar != null ? hvbVar.h() : lvb.b1()) {
            canvas.drawRoundRect(pl.M(18.0f), pl.M(6.0f), pl.M(18.0f) + this.c, pl.M(6.0f) + this.d, pl.M(18.0f), pl.M(18.0f), lvb.h2);
        }
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int M = pl.M(18.0f);
        int M2 = pl.M(6.0f);
        int M3 = pl.M(18.0f) + this.c;
        int M4 = pl.M(6.0f) + this.d;
        uhc uhcVar = this.a;
        uhcVar.setBounds(M, M2, M3, M4);
        uhcVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - pl.M(36.0f);
        this.c = M;
        int a = this.a.a(M);
        this.d = a;
        setMeasuredDimension(size, pl.M(12.0f) + a);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.i.a(this, motionEvent);
    }

    public void setDelegate(fd2 fd2Var) {
        this.e = fd2Var;
    }

    @Override // evb
    public final void updateColors() {
        this.a.b();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
