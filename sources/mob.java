// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mob extends FrameLayout {
    public final ImageView a;
    public final qoa b;
    public final kqb c;
    public boolean d;

    public mob(Context context, kqb kqbVar) {
        super(context);
        this.c = kqbVar;
        qoa qoaVar = new qoa(context);
        this.b = qoaVar;
        nrb.W(qoaVar, pqb.j5, kqbVar);
        qoaVar.setTextSize(16);
        qoaVar.setGravity(19);
        addView(qoaVar, que.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        nrb.s(imageView, pqb.C6, kqbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, que.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = pqb.h5;
        int i2 = gqb.a;
        int w0 = pqb.w0(null, i, false);
        setBackground(gqb.d(w0, gqb.b(w0), new float[0]));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            kqb kqbVar = this.c;
            Paint d = kqbVar != null ? kqbVar.d("paintDivider") : null;
            if (d == null) {
                d = pqb.j0;
            }
            canvas.drawLine(gl.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, d);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
