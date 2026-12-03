// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ji extends LinearLayout {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public final View c;
    public final View d;

    public ji(Context context, rtb rtbVar) {
        super(context);
        TextView textView = new TextView(context);
        this.c = textView;
        View imageView = new ImageView(context);
        this.d = imageView;
        setOrientation(1);
        setGravity(17);
        addView(imageView, sye.o(-2, -2));
        uub.X(textView, wtb.z6, rtbVar);
        textView.setGravity(17);
        textView.setTextSize(1, 17.0f);
        textView.setPadding(ol.M(40.0f), 0, ol.M(40.0f), ol.M(128.0f));
        addView(textView, sye.t(-2, -2, 17, 0, 24, 0, 0));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                ii iiVar = (ii) this.d;
                gi giVar = (gi) this.c;
                this.b = true;
                Point point = ol.q;
                int i3 = point.x <= point.y ? 5 : 3;
                giVar.setItemCount(i3);
                iiVar.setItemCount(i3);
                giVar.getLayoutParams().height = ol.M(42.0f) * i3;
                iiVar.getLayoutParams().height = ol.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                this.b = true;
                if (ol.P1()) {
                    ((TextView) this.c).setPadding(ol.M(40.0f), 0, ol.M(40.0f), ol.M(128.0f));
                } else if (rotation == 3 || rotation == 1) {
                    ((TextView) this.c).setPadding(ol.M(40.0f), 0, ol.M(40.0f), 0);
                } else {
                    ((TextView) this.c).setPadding(ol.M(40.0f), 0, ol.M(40.0f), ol.M(128.0f));
                }
                this.b = false;
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.a) {
            case 0:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji(Activity activity, gi giVar, ii iiVar) {
        super(activity);
        this.c = giVar;
        this.d = iiVar;
        this.b = false;
    }
}
