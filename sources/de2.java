// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class de2 extends View implements fwb {
    public final vic a;
    public final iwb b;
    public int c;
    public int d;
    public pd2 e;
    public float f;
    public int h;

    public de2(Context context, iwb iwbVar) {
        super(context);
        this.b = iwbVar;
        vic vicVar = new vic();
        this.a = vicVar;
        vicVar.setCallback(this);
        vicVar.n = kh6.M0(2131743415, null);
        vicVar.o = kh6.M0(2131743416, null);
        vicVar.p = kh6.M0(2131743414, null);
        vicVar.j = new ab2(this, (byte) 1);
    }

    public final void a(Canvas canvas) {
        iwb iwbVar = this.b;
        if (iwbVar != null) {
            iwbVar.c(0.0f, this.f, getMeasuredWidth(), this.h);
        } else {
            nwb.q(0.0f, this.f, getMeasuredWidth(), this.h);
        }
        float M = bm.M(18.0f);
        float M2 = bm.M(6.0f);
        float M3 = bm.M(18.0f) + this.c;
        float M4 = bm.M(6.0f) + this.d;
        float M5 = bm.M(18.0f);
        float M6 = bm.M(18.0f);
        Paint e = iwbVar != null ? iwbVar.e("paintChatActionBackground") : null;
        if (e == null) {
            e = nwb.U0("paintChatActionBackground");
        }
        canvas.drawRoundRect(M, M2, M3, M4, M5, M6, e);
        if (iwbVar != null ? iwbVar.h() : nwb.d1()) {
            canvas.drawRoundRect(bm.M(18.0f), bm.M(6.0f), bm.M(18.0f) + this.c, bm.M(6.0f) + this.d, bm.M(18.0f), bm.M(18.0f), nwb.h2);
        }
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int M = bm.M(18.0f);
        int M2 = bm.M(6.0f);
        int M3 = bm.M(18.0f) + this.c;
        int M4 = bm.M(6.0f) + this.d;
        vic vicVar = this.a;
        vicVar.setBounds(M, M2, M3, M4);
        vicVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - bm.M(36.0f);
        this.c = M;
        int a = this.a.a(M);
        this.d = a;
        setMeasuredDimension(size, bm.M(12.0f) + a);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.i.a(this, motionEvent);
    }

    public void setDelegate(pd2 pd2Var) {
        this.e = pd2Var;
    }

    @Override // fwb
    public final void updateColors() {
        this.a.b();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
