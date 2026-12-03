// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class pi5 extends FrameLayout {
    public final int a;
    public final rtb b;
    public ArrayList c;
    public final FrameLayout d;
    public final pfc e;
    public final kfc f;
    public pic h;

    public pi5(int i, rtb rtbVar, Activity activity) {
        super(activity);
        this.a = i;
        this.b = rtbVar;
        pfc pfcVar = new pfc(activity, i, 0, false, new yw4((Object) this, (byte) 11), new oi5(this), new oi5(this), rtbVar);
        this.e = pfcVar;
        pfcVar.setClipToPadding(false);
        kfc kfcVar = (kfc) pfcVar.getAdapter();
        this.f = kfcVar;
        kfcVar.r = false;
        addView(pfcVar, -1, -1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        ImageView imageView = new ImageView(activity);
        int i2 = wtb.m6;
        uub.s(imageView, i2, rtbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.large_hashtags);
        frameLayout.addView(imageView, sye.e(56, 56, 49));
        TextView textView = new TextView(activity);
        uub.X(textView, i2, rtbVar);
        textView.setText(of6.M0(2131749099, null));
        textView.setGravity(17);
        frameLayout.addView(textView, sye.d(-2, -2.0f, 81, 0.0f, 56.0f, 0.0f, 0.0f));
        addView(frameLayout, sye.e(210, -2, 17));
        pfcVar.setEmptyView(frameLayout);
    }

    public void setOnHashtagClickListener(pic picVar) {
        this.h = picVar;
    }

    public void setOnScrollListener(ed9 ed9Var) {
        this.e.j(ed9Var);
    }
}
