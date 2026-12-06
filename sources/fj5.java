// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fj5 extends FrameLayout {
    public final int a;
    public final nvb b;
    public ArrayList c;
    public final FrameLayout d;
    public final mhc e;
    public final hhc f;
    public mkc h;

    public fj5(int i, nvb nvbVar, Activity activity) {
        super(activity);
        this.a = i;
        this.b = nvbVar;
        mhc mhcVar = new mhc(activity, i, 0, false, new ox4((Object) this, (byte) 11), new ej5(this), new ej5(this), nvbVar);
        this.e = mhcVar;
        mhcVar.setClipToPadding(false);
        hhc hhcVar = (hhc) mhcVar.getAdapter();
        this.f = hhcVar;
        hhcVar.r = false;
        addView(mhcVar, -1, -1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        ImageView imageView = new ImageView(activity);
        int i2 = svb.m6;
        qwb.s(imageView, i2, nvbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.large_hashtags);
        frameLayout.addView(imageView, n0f.e(56, 56, 49));
        TextView textView = new TextView(activity);
        qwb.X(textView, i2, nvbVar);
        textView.setText(fg6.M0(2131749100, null));
        textView.setGravity(17);
        frameLayout.addView(textView, n0f.d(-2, -2.0f, 81, 0.0f, 56.0f, 0.0f, 0.0f));
        addView(frameLayout, n0f.e(yt7.n3, -2, 17));
        mhcVar.setEmptyView(frameLayout);
    }

    public void setOnHashtagClickListener(mkc mkcVar) {
        this.h = mkcVar;
    }

    public void setOnScrollListener(ue9 ue9Var) {
        this.e.j(ue9Var);
    }
}
