// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class lub extends FrameLayout {
    public final ImageView a;
    public final qua b;
    public final iwb c;
    public boolean d;

    public lub(Context context, iwb iwbVar) {
        super(context);
        this.c = iwbVar;
        qua quaVar = new qua(context);
        this.b = quaVar;
        lxb.W(quaVar, nwb.j5, iwbVar);
        quaVar.setTextSize(16);
        quaVar.setGravity(19);
        addView(quaVar, k1f.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        lxb.s(imageView, nwb.C6, iwbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, k1f.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = nwb.h5;
        int i2 = ewb.a;
        int x0 = nwb.x0(null, i, false);
        setBackground(ewb.d(x0, ewb.b(x0), new float[0]));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            iwb iwbVar = this.c;
            Paint e = iwbVar != null ? iwbVar.e("paintDivider") : null;
            if (e == null) {
                e = nwb.j0;
            }
            canvas.drawLine(bm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, e);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
