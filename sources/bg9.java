// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class bg9 extends View implements xue {
    public final ave a;
    public final Paint b;
    public em0 c;

    public bg9(Context context, ave aveVar) {
        super(context);
        this.b = new Paint();
        this.a = aveVar;
        updateColors();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.ol));
    }

    public em0 getRow() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, pm.M(6.0f), getMeasuredWidth(), pm.M(6.0f) + 1, this.b);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(6.0f) + 1);
    }

    @Override // xue
    public final void updateColors() {
        this.b.setColor(eve.u0(eve.ol, this.a));
    }
}
