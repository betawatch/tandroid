// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ihe extends TextView {
    public static final /* synthetic */ int d = 0;
    public final jhe a;
    public boolean b;
    public boolean c;

    public ihe(jhe jheVar, String str) {
        super(jheVar.getContext());
        this.a = jheVar;
        ule uleVar = jheVar.a;
        setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(12.66f), nm.M(9.33f));
        ane.X(this, yle.A6, uleVar);
        setTypeface(nm.o());
        setTextSize(1, 14.0f);
        setText(str);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Path path;
        Path path2;
        Path path3;
        Path path4;
        boolean z = this.b;
        jhe jheVar = this.a;
        if (z || this.c) {
            canvas2 = canvas;
            float M = nm.M(10.0f);
            float[] fArr = jheVar.c;
            float f = jheVar.h;
            float f2 = this.b ? M : 0.0f;
            fArr[1] = f2;
            fArr[0] = f2;
            fArr[3] = 0.0f;
            fArr[2] = 0.0f;
            fArr[5] = 0.0f;
            fArr[4] = 0.0f;
            if (!this.c) {
                M = 0.0f;
            }
            fArr[7] = M;
            fArr[6] = M;
            path = jheVar.b;
            path.rewind();
            RectF rectF = nm.P;
            rectF.set(f, f, getWidth() + f, ((this.c ? -1 : 1) * f) + getHeight());
            path2 = jheVar.b;
            path2.addRoundRect(rectF, jheVar.c, Path.Direction.CW);
            path3 = jheVar.b;
            canvas2.drawPath(path3, jheVar.d);
            path4 = jheVar.b;
            canvas2.drawPath(path4, jheVar.e);
        } else {
            float f3 = jheVar.h;
            float f4 = jheVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f3, f3, getWidth() + f4, getHeight() + f4, jheVar.d);
            float f5 = jheVar.h;
            canvas2.drawRect(f5, f5, getWidth() + f4, getHeight() + f4, jheVar.e);
        }
        super.onDraw(canvas2);
    }
}
