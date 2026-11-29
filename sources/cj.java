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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class cj extends LinearLayout {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public final View c;
    public final View d;

    public cj(Context context, wqb wqbVar) {
        super(context);
        TextView textView = new TextView(context);
        this.c = textView;
        View imageView = new ImageView(context);
        this.d = imageView;
        setOrientation(1);
        setGravity(17);
        addView(imageView, dve.o(-2, -2));
        asb.X(textView, brb.z6, wqbVar);
        textView.setGravity(17);
        textView.setTextSize(1, 17.0f);
        textView.setPadding(hm.L(40.0f), 0, hm.L(40.0f), hm.L(128.0f));
        addView(textView, dve.t(-2, -2, 17, 0, 24, 0, 0));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                bj bjVar = (bj) this.d;
                zi ziVar = (zi) this.c;
                this.b = true;
                Point point = hm.q;
                int i3 = point.x <= point.y ? 5 : 3;
                ziVar.setItemCount(i3);
                bjVar.setItemCount(i3);
                ziVar.getLayoutParams().height = hm.L(42.0f) * i3;
                bjVar.getLayoutParams().height = hm.L(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                this.b = true;
                if (hm.O1()) {
                    ((TextView) this.c).setPadding(hm.L(40.0f), 0, hm.L(40.0f), hm.L(128.0f));
                } else if (rotation == 3 || rotation == 1) {
                    ((TextView) this.c).setPadding(hm.L(40.0f), 0, hm.L(40.0f), 0);
                } else {
                    ((TextView) this.c).setPadding(hm.L(40.0f), 0, hm.L(40.0f), hm.L(128.0f));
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
    public cj(Activity activity, zi ziVar, bj bjVar) {
        super(activity);
        this.c = ziVar;
        this.d = bjVar;
        this.b = false;
    }
}
