// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bte extends FrameLayout {
    public final ImageView a;
    public final nka b;
    public final ave c;
    public boolean d;

    public bte(Context context, ave aveVar) {
        super(context);
        this.c = aveVar;
        nka nkaVar = new nka(context);
        this.b = nkaVar;
        fwe.W(nkaVar, eve.d5, aveVar);
        nkaVar.setTextSize(16);
        nkaVar.setGravity(19);
        addView(nkaVar, f2i.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        fwe.s(imageView, eve.w6, aveVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, f2i.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = eve.b5;
        int i2 = wue.a;
        int v0 = eve.v0(null, i, false);
        setBackground(wue.d(v0, wue.b(v0), new float[0]));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            ave aveVar = this.c;
            Paint c = aveVar != null ? aveVar.c("paintDivider") : null;
            if (c == null) {
                c = eve.h0;
            }
            canvas.drawLine(pm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, c);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
