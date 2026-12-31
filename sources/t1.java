// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class t1 extends LinearLayout {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 12:
                super(context);
                setWillNotDraw(false);
                break;
            default:
                setOrientation(1);
                setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
                TextView k = dd8.k(context, 1, 14.0f);
                int i = ave.A6;
                bwe.X(k, i, null);
                k.setTypeface(pm.o());
                k.setText(rf6.M0(2131754940, null));
                addView(k);
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                bwe.X(textView, i, null);
                textView.setText(pm.X2(rf6.M0(2131754942, null)));
                addView(textView, g2i.q(-1, -2, 0.0f, 0, 0, 0, 0, 0));
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 14.0f);
                bwe.X(textView2, i, null);
                textView2.setText(pm.X2(rf6.M0(2131754941, null)));
                addView(textView2, g2i.q(-1, -2, 0.0f, 0, 0, 24, 0, 0));
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 12:
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 12:
                super.onLayout(z, i, i2, i3, i4);
                if (getParent() instanceof l2a) {
                    ((l2a) getParent()).invalidate();
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
                break;
            case 2:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
                break;
            case 3:
            case 7:
            case 8:
            case 9:
            case 11:
            case 12:
            default:
                super.onMeasure(i, i2);
                break;
            case 4:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
                break;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
                break;
            case 6:
                super.onMeasure(i, 0);
                break;
            case 10:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(220.0f), View.MeasureSpec.getSize(i)), View.MeasureSpec.getMode(i)), i2);
                break;
            case 13:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(400.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
                break;
            case 14:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), pm.M(600.0f)), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i2), pm.M(800.0f)), TLObject.FLAG_30));
                break;
            case 15:
                super.onMeasure(i, i2);
                setPivotY(0.0f);
                setPivotX(0.0f);
                break;
            case 16:
                super.onMeasure(i, i2);
                setPivotY(0.0f);
                setPivotX(getMeasuredWidth());
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t1(byte b, Context context, boolean z) {
        super(context);
        this.a = b;
    }
}
