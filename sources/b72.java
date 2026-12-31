// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class b72 extends View {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b72(Context context, byte b) {
        super(context);
        this.a = b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 15:
                canvas.drawLine(rf6.a0 ? 0.0f : pm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (rf6.a0 ? pm.M(20.0f) : 0), getMeasuredHeight() - 1, ave.h0);
                break;
            case 16:
                canvas.drawLine(rf6.a0 ? 0.0f : pm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (rf6.a0 ? pm.M(20.0f) : 0), getMeasuredHeight() - 1, ave.h0);
                break;
            case 17:
                canvas.drawLine(rf6.a0 ? 0.0f : pm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (rf6.a0 ? pm.M(20.0f) : 0), getMeasuredHeight() - 1, ave.h0);
                break;
            case 18:
                canvas.drawLine(rf6.a0 ? 0.0f : pm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (rf6.a0 ? pm.M(20.0f) : 0), getMeasuredHeight() - 1, ave.h0);
                break;
            case 28:
                super.onDraw(canvas);
                canvas.drawLine(0.0f, pm.M(14.0f), 2.0f, getMeasuredHeight() - pm.M(14.0f), ave.h0);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(6.0f), TLObject.FLAG_30));
                break;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (pm.q.y * 0.4f), TLObject.FLAG_30));
                break;
            case 3:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(300.0f), TLObject.FLAG_30));
                break;
            case 4:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(60.0f), TLObject.FLAG_30));
                break;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(52.0f), TLObject.FLAG_30));
                break;
            case 6:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(4.0f), TLObject.FLAG_30));
                break;
            case 7:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(81.0f), TLObject.FLAG_30));
                break;
            case 8:
                Point point = pm.q;
                int i3 = point.x;
                int i4 = point.y;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i4 * (i3 < i4 ? 0.56f : 0.3f)), TLObject.FLAG_30));
                break;
            case 9:
                setMeasuredDimension(View.MeasureSpec.getSize(i), a.getCurrentActionBarHeight());
                break;
            case 10:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(rd5.t5 ? 0.0f : 8.0f), TLObject.FLAG_30));
                break;
            case 11:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(5.0f), TLObject.FLAG_30));
                break;
            case 12:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(16.0f), TLObject.FLAG_30));
                break;
            case 13:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(52.0f), TLObject.FLAG_30));
                break;
            case 14:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(8.0f), TLObject.FLAG_30));
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 28:
            default:
                super.onMeasure(i, i2);
                break;
            case 19:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(12.0f), TLObject.FLAG_30));
                break;
            case 20:
                setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(36.0f));
                break;
            case 21:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(68.0f), TLObject.FLAG_30));
                break;
            case 22:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(7.33f), TLObject.FLAG_30));
                break;
            case 23:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(16.0f), TLObject.FLAG_30));
                break;
            case 24:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(52.0f), TLObject.FLAG_30));
                break;
            case 25:
                super.onMeasure(i, i2);
                setPivotX(getMeasuredWidth() / 2);
                setPivotY(getMeasuredHeight());
                break;
            case 26:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(52.0f), TLObject.FLAG_30));
                break;
            case 27:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), TLObject.FLAG_30));
                break;
            case 29:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(4.0f), TLObject.FLAG_30));
                break;
        }
    }
}
