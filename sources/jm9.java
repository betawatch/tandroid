// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class jm9 extends View implements evb {
    public final hvb a;
    public final Paint b;
    public kl0 c;

    public jm9(Context context, hvb hvbVar) {
        super(context);
        this.b = new Paint();
        this.a = hvbVar;
        updateColors();
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.wl));
    }

    public kl0 getRow() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, pl.M(6.0f), getMeasuredWidth(), pl.M(6.0f) + 1, this.b);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), pl.M(6.0f) + 1);
    }

    @Override // evb
    public final void updateColors() {
        this.b.setColor(lvb.v0(lvb.wl, this.a));
    }
}
