// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class be2 extends View implements bwb {
    public final lic a;
    public final ewb b;
    public int c;
    public int d;
    public nd2 e;
    public float f;
    public int h;

    public be2(Context context, ewb ewbVar) {
        super(context);
        this.b = ewbVar;
        lic licVar = new lic();
        this.a = licVar;
        licVar.setCallback(this);
        licVar.n = jh6.M0(2131743401, null);
        licVar.o = jh6.M0(2131743402, null);
        licVar.p = jh6.M0(2131743400, null);
        licVar.j = new jp1(this, (byte) 29);
    }

    public final void a(Canvas canvas) {
        ewb ewbVar = this.b;
        if (ewbVar != null) {
            ewbVar.c(0.0f, this.f, getMeasuredWidth(), this.h);
        } else {
            jwb.q(0.0f, this.f, getMeasuredWidth(), this.h);
        }
        float M = am.M(18.0f);
        float M2 = am.M(6.0f);
        float M3 = am.M(18.0f) + this.c;
        float M4 = am.M(6.0f) + this.d;
        float M5 = am.M(18.0f);
        float M6 = am.M(18.0f);
        Paint e = ewbVar != null ? ewbVar.e("paintChatActionBackground") : null;
        if (e == null) {
            e = jwb.U0("paintChatActionBackground");
        }
        canvas.drawRoundRect(M, M2, M3, M4, M5, M6, e);
        if (ewbVar != null ? ewbVar.h() : jwb.d1()) {
            canvas.drawRoundRect(am.M(18.0f), am.M(6.0f), am.M(18.0f) + this.c, am.M(6.0f) + this.d, am.M(18.0f), am.M(18.0f), jwb.h2);
        }
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int M = am.M(18.0f);
        int M2 = am.M(6.0f);
        int M3 = am.M(18.0f) + this.c;
        int M4 = am.M(6.0f) + this.d;
        lic licVar = this.a;
        licVar.setBounds(M, M2, M3, M4);
        licVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - am.M(36.0f);
        this.c = M;
        int a = this.a.a(M);
        this.d = a;
        setMeasuredDimension(size, am.M(12.0f) + a);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.i.a(this, motionEvent);
    }

    public void setDelegate(nd2 nd2Var) {
        this.e = nd2Var;
    }

    @Override // bwb
    public final void updateColors() {
        this.a.b();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
