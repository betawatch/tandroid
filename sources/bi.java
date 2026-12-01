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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class bi extends LinearLayout {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public final View c;
    public final View d;

    public bi(Context context, atb atbVar) {
        super(context);
        TextView textView = new TextView(context);
        this.c = textView;
        View imageView = new ImageView(context);
        this.d = imageView;
        setOrientation(1);
        setGravity(17);
        addView(imageView, vxe.o(-2, -2));
        cub.X(textView, etb.z6, atbVar);
        textView.setGravity(17);
        textView.setTextSize(1, 17.0f);
        textView.setPadding(gl.M(40.0f), 0, gl.M(40.0f), gl.M(128.0f));
        addView(textView, vxe.t(-2, -2, 17, 0, 24, 0, 0));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                ai aiVar = (ai) this.d;
                yh yhVar = (yh) this.c;
                this.b = true;
                Point point = gl.q;
                int i3 = point.x <= point.y ? 5 : 3;
                yhVar.setItemCount(i3);
                aiVar.setItemCount(i3);
                yhVar.getLayoutParams().height = gl.M(42.0f) * i3;
                aiVar.getLayoutParams().height = gl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                this.b = true;
                if (gl.P1()) {
                    ((TextView) this.c).setPadding(gl.M(40.0f), 0, gl.M(40.0f), gl.M(128.0f));
                } else if (rotation == 3 || rotation == 1) {
                    ((TextView) this.c).setPadding(gl.M(40.0f), 0, gl.M(40.0f), 0);
                } else {
                    ((TextView) this.c).setPadding(gl.M(40.0f), 0, gl.M(40.0f), gl.M(128.0f));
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
    public bi(Activity activity, yh yhVar, ai aiVar) {
        super(activity);
        this.c = yhVar;
        this.d = aiVar;
        this.b = false;
    }
}
