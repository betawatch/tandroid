// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pg5 extends FrameLayout {
    public final int a;
    public final wqb b;
    public ArrayList c;
    public final FrameLayout d;
    public final scc e;
    public final ncc f;
    public rfc h;

    public pg5(int i, wqb wqbVar, Activity activity) {
        super(activity);
        this.a = i;
        this.b = wqbVar;
        scc sccVar = new scc(activity, i, 0, false, new iv4((Object) this, (byte) 10), new og5(this), new og5(this), wqbVar);
        this.e = sccVar;
        sccVar.setClipToPadding(false);
        ncc nccVar = (ncc) sccVar.getAdapter();
        this.f = nccVar;
        nccVar.r = false;
        addView(sccVar, -1, -1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        ImageView imageView = new ImageView(activity);
        int i2 = brb.m6;
        asb.s(imageView, i2, wqbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.large_hashtags);
        frameLayout.addView(imageView, dve.e(56, 56, 49));
        TextView textView = new TextView(activity);
        asb.X(textView, i2, wqbVar);
        textView.setText(nd6.M0(2131749075, null));
        textView.setGravity(17);
        frameLayout.addView(textView, dve.d(-2, -2.0f, 81, 0.0f, 56.0f, 0.0f, 0.0f));
        addView(frameLayout, dve.e(210, -2, 17));
        sccVar.setEmptyView(frameLayout);
    }

    public void setOnHashtagClickListener(rfc rfcVar) {
        this.h = rfcVar;
    }

    public void setOnScrollListener(na9 na9Var) {
        this.e.j(na9Var);
    }
}
