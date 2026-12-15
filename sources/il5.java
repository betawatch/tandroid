// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class il5 extends FrameLayout {
    public final int a;
    public final cyb b;
    public ArrayList c;
    public final FrameLayout d;
    public final akc e;
    public final vjc f;
    public cnc h;

    public il5(int i, cyb cybVar, Activity activity) {
        super(activity);
        this.a = i;
        this.b = cybVar;
        akc akcVar = new akc(activity, i, 0, false, new jy4((Object) this, (byte) 11), new hl5(this), new hl5(this), cybVar);
        this.e = akcVar;
        akcVar.setClipToPadding(false);
        vjc vjcVar = (vjc) akcVar.getAdapter();
        this.f = vjcVar;
        vjcVar.r = false;
        addView(akcVar, -1, -1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        ImageView imageView = new ImageView(activity);
        int i2 = gyb.g6;
        izb.s(imageView, i2, cybVar, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.large_hashtags);
        frameLayout.addView(imageView, l3f.e(56, 56, 49));
        TextView textView = new TextView(activity);
        izb.X(textView, i2, cybVar);
        textView.setText(ki6.M0(2131749074, null));
        textView.setGravity(17);
        frameLayout.addView(textView, l3f.d(-2, -2.0f, 81, 0.0f, 56.0f, 0.0f, 0.0f));
        addView(frameLayout, l3f.e(uv7.n3, -2, 17));
        akcVar.setEmptyView(frameLayout);
    }

    public void setOnHashtagClickListener(cnc cncVar) {
        this.h = cncVar;
    }

    public void setOnScrollListener(xg9 xg9Var) {
        this.e.k(xg9Var);
    }
}
