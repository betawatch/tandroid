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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nj extends LinearLayout {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public final View c;
    public final View d;

    public nj(Context context, ule uleVar) {
        super(context);
        TextView textView = new TextView(context);
        this.c = textView;
        View imageView = new ImageView(context);
        this.d = imageView;
        setOrientation(1);
        setGravity(17);
        addView(imageView, euh.o(-2, -2));
        ane.X(textView, yle.t6, uleVar);
        textView.setGravity(17);
        textView.setTextSize(1, 17.0f);
        textView.setPadding(nm.M(40.0f), 0, nm.M(40.0f), nm.M(128.0f));
        addView(textView, euh.t(-2, -2, 17, 0, 24, 0, 0));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                mj mjVar = (mj) this.d;
                kj kjVar = (kj) this.c;
                this.b = true;
                Point point = nm.q;
                int i3 = point.x <= point.y ? 5 : 3;
                kjVar.setItemCount(i3);
                mjVar.setItemCount(i3);
                kjVar.getLayoutParams().height = nm.M(42.0f) * i3;
                mjVar.getLayoutParams().height = nm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                this.b = true;
                if (nm.S1()) {
                    ((TextView) this.c).setPadding(nm.M(40.0f), 0, nm.M(40.0f), nm.M(128.0f));
                } else if (rotation == 3 || rotation == 1) {
                    ((TextView) this.c).setPadding(nm.M(40.0f), 0, nm.M(40.0f), 0);
                } else {
                    ((TextView) this.c).setPadding(nm.M(40.0f), 0, nm.M(40.0f), nm.M(128.0f));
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
    public nj(Activity activity, kj kjVar, mj mjVar) {
        super(activity);
        this.c = kjVar;
        this.d = mjVar;
        this.b = false;
    }
}
