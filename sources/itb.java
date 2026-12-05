// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class itb extends FrameLayout {
    public final ImageView a;
    public final gta b;
    public final hvb c;
    public boolean d;

    public itb(Context context, hvb hvbVar) {
        super(context);
        this.c = hvbVar;
        gta gtaVar = new gta(context);
        this.b = gtaVar;
        jwb.W(gtaVar, lvb.j5, hvbVar);
        gtaVar.setTextSize(16);
        gtaVar.setGravity(19);
        addView(gtaVar, j0f.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        jwb.s(imageView, lvb.C6, hvbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, j0f.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = lvb.h5;
        int i2 = dvb.a;
        int w0 = lvb.w0(null, i, false);
        setBackground(dvb.d(w0, dvb.b(w0), new float[0]));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            hvb hvbVar = this.c;
            Paint e = hvbVar != null ? hvbVar.e("paintDivider") : null;
            if (e == null) {
                e = lvb.j0;
            }
            canvas.drawLine(pl.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, e);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
