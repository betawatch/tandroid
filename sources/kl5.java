// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kl5 extends FrameLayout {
    public final int a;
    public final wie b;
    public ArrayList c;
    public final FrameLayout d;
    public final t4f e;
    public final o4f f;
    public d8f h;

    public kl5(int i, wie wieVar, Activity activity) {
        super(activity);
        this.a = i;
        this.b = wieVar;
        t4f t4fVar = new t4f(activity, i, 0, false, new iz4((Object) this, (byte) 11), new jl5(this), new jl5(this), wieVar);
        this.e = t4fVar;
        t4fVar.setClipToPadding(false);
        o4f o4fVar = (o4f) t4fVar.getAdapter();
        this.f = o4fVar;
        o4fVar.r = false;
        addView(t4fVar, -1, -1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        ImageView imageView = new ImageView(activity);
        int i2 = aje.g6;
        cke.s(imageView, i2, wieVar, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.large_hashtags);
        frameLayout.addView(imageView, nqh.e(56, 56, 49));
        TextView textView = new TextView(activity);
        cke.X(textView, i2, wieVar);
        textView.setText(ki6.M0(2131748995, null));
        textView.setGravity(17);
        frameLayout.addView(textView, nqh.d(-2, -2.0f, 81, 0.0f, 56.0f, 0.0f, 0.0f));
        addView(frameLayout, nqh.e(yv7.n3, -2, 17));
        t4fVar.setEmptyView(frameLayout);
    }

    public void setOnHashtagClickListener(d8f d8fVar) {
        this.h = d8fVar;
    }

    public void setOnScrollListener(ag9 ag9Var) {
        this.e.l(ag9Var);
    }
}
