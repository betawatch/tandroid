// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class dr5 extends FrameLayout {
    public final int a;
    public final z6c b;
    public ArrayList c;
    public final FrameLayout d;
    public final ptc e;
    public final jtc f;
    public cxc h;

    public dr5(int i, z6c z6cVar, Activity activity) {
        super(activity);
        this.a = i;
        this.b = z6cVar;
        ptc ptcVar = new ptc(activity, i, 0, false, new m35((Object) this, (byte) 11), new cr5(this), new cr5(this), z6cVar);
        this.e = ptcVar;
        ptcVar.setClipToPadding(false);
        jtc jtcVar = (jtc) ptcVar.getAdapter();
        this.f = jtcVar;
        jtcVar.r = false;
        addView(ptcVar, -1, -1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        ImageView imageView = new ImageView(activity);
        int i2 = d7c.g6;
        f8c.s(imageView, i2, z6cVar, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.large_hashtags);
        frameLayout.addView(imageView, eff.e(56, 56, 49));
        TextView textView = new TextView(activity);
        f8c.X(textView, i2, z6cVar);
        textView.setText(uo6.M0(2131748995, null));
        textView.setGravity(17);
        frameLayout.addView(textView, eff.d(-2, -2.0f, 81, 0.0f, 56.0f, 0.0f, 0.0f));
        addView(frameLayout, eff.e(v28.n3, -2, 17));
        ptcVar.setEmptyView(frameLayout);
    }

    public void setOnHashtagClickListener(cxc cxcVar) {
        this.h = cxcVar;
    }

    public void setOnScrollListener(lo9 lo9Var) {
        this.e.l(lo9Var);
    }
}
