// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jk5 extends FrameLayout {
    public final int a;
    public final iwb b;
    public ArrayList c;
    public final FrameLayout d;
    public final gic e;
    public final bic f;
    public glc h;

    public jk5(int i, iwb iwbVar, Activity activity) {
        super(activity);
        this.a = i;
        this.b = iwbVar;
        gic gicVar = new gic(activity, i, 0, false, new sx4((Object) this, (byte) 11), new ik5(this), new ik5(this), iwbVar);
        this.e = gicVar;
        gicVar.setClipToPadding(false);
        bic bicVar = (bic) gicVar.getAdapter();
        this.f = bicVar;
        bicVar.r = false;
        addView(gicVar, -1, -1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        ImageView imageView = new ImageView(activity);
        int i2 = nwb.m6;
        lxb.s(imageView, i2, iwbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.large_hashtags);
        frameLayout.addView(imageView, k1f.e(56, 56, 49));
        TextView textView = new TextView(activity);
        lxb.X(textView, i2, iwbVar);
        textView.setText(kh6.M0(2131749091, null));
        textView.setGravity(17);
        frameLayout.addView(textView, k1f.d(-2, -2.0f, 81, 0.0f, 56.0f, 0.0f, 0.0f));
        addView(frameLayout, k1f.e(dv7.n3, -2, 17));
        gicVar.setEmptyView(frameLayout);
    }

    public void setOnHashtagClickListener(glc glcVar) {
        this.h = glcVar;
    }

    public void setOnScrollListener(yf9 yf9Var) {
        this.e.j(yf9Var);
    }
}
