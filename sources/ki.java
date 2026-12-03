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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ki extends LinearLayout {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public final View c;
    public final View d;

    public ki(Context context, stb stbVar) {
        super(context);
        TextView textView = new TextView(context);
        this.c = textView;
        View imageView = new ImageView(context);
        this.d = imageView;
        setOrientation(1);
        setGravity(17);
        addView(imageView, sye.o(-2, -2));
        uub.X(textView, wtb.z6, stbVar);
        textView.setGravity(17);
        textView.setTextSize(1, 17.0f);
        textView.setPadding(pl.M(40.0f), 0, pl.M(40.0f), pl.M(128.0f));
        addView(textView, sye.t(-2, -2, 17, 0, 24, 0, 0));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                ji jiVar = (ji) this.d;
                hi hiVar = (hi) this.c;
                this.b = true;
                Point point = pl.q;
                int i3 = point.x <= point.y ? 5 : 3;
                hiVar.setItemCount(i3);
                jiVar.setItemCount(i3);
                hiVar.getLayoutParams().height = pl.M(42.0f) * i3;
                jiVar.getLayoutParams().height = pl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                this.b = true;
                if (pl.Q1()) {
                    ((TextView) this.c).setPadding(pl.M(40.0f), 0, pl.M(40.0f), pl.M(128.0f));
                } else if (rotation == 3 || rotation == 1) {
                    ((TextView) this.c).setPadding(pl.M(40.0f), 0, pl.M(40.0f), 0);
                } else {
                    ((TextView) this.c).setPadding(pl.M(40.0f), 0, pl.M(40.0f), pl.M(128.0f));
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
    public ki(Activity activity, hi hiVar, ji jiVar) {
        super(activity);
        this.c = hiVar;
        this.d = jiVar;
        this.b = false;
    }
}
