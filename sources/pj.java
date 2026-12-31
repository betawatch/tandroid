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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pj extends LinearLayout {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public final View c;
    public final View d;

    public pj(Context context, wue wueVar) {
        super(context);
        TextView textView = new TextView(context);
        this.c = textView;
        View imageView = new ImageView(context);
        this.d = imageView;
        setOrientation(1);
        setGravity(17);
        addView(imageView, g2i.o(-2, -2));
        bwe.X(textView, ave.t6, wueVar);
        textView.setGravity(17);
        textView.setTextSize(1, 17.0f);
        textView.setPadding(pm.M(40.0f), 0, pm.M(40.0f), pm.M(128.0f));
        addView(textView, g2i.t(-2, -2, 17, 0, 24, 0, 0));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                oj ojVar = (oj) this.d;
                mj mjVar = (mj) this.c;
                this.b = true;
                Point point = pm.q;
                int i3 = point.x <= point.y ? 5 : 3;
                mjVar.setItemCount(i3);
                ojVar.setItemCount(i3);
                mjVar.getLayoutParams().height = pm.M(42.0f) * i3;
                ojVar.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                this.b = true;
                if (pm.S1()) {
                    ((TextView) this.c).setPadding(pm.M(40.0f), 0, pm.M(40.0f), pm.M(128.0f));
                } else if (rotation == 3 || rotation == 1) {
                    ((TextView) this.c).setPadding(pm.M(40.0f), 0, pm.M(40.0f), 0);
                } else {
                    ((TextView) this.c).setPadding(pm.M(40.0f), 0, pm.M(40.0f), pm.M(128.0f));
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
    public pj(Activity activity, mj mjVar, oj ojVar) {
        super(activity);
        this.c = mjVar;
        this.d = ojVar;
        this.b = false;
    }
}
