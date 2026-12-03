// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ri5 extends FrameLayout {
    public final int a;
    public final stb b;
    public ArrayList c;
    public final FrameLayout d;
    public final qfc e;
    public final lfc f;
    public qic h;

    public ri5(int i, stb stbVar, Activity activity) {
        super(activity);
        this.a = i;
        this.b = stbVar;
        qfc qfcVar = new qfc(activity, i, 0, false, new ax4((Object) this, (byte) 11), new qi5(this), new qi5(this), stbVar);
        this.e = qfcVar;
        qfcVar.setClipToPadding(false);
        lfc lfcVar = (lfc) qfcVar.getAdapter();
        this.f = lfcVar;
        lfcVar.r = false;
        addView(qfcVar, -1, -1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        ImageView imageView = new ImageView(activity);
        int i2 = wtb.m6;
        uub.s(imageView, i2, stbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.large_hashtags);
        frameLayout.addView(imageView, sye.e(56, 56, 49));
        TextView textView = new TextView(activity);
        uub.X(textView, i2, stbVar);
        textView.setText(qf6.M0(2131749099, null));
        textView.setGravity(17);
        frameLayout.addView(textView, sye.d(-2, -2.0f, 81, 0.0f, 56.0f, 0.0f, 0.0f));
        addView(frameLayout, sye.e(210, -2, 17));
        qfcVar.setEmptyView(frameLayout);
    }

    public void setOnHashtagClickListener(qic qicVar) {
        this.h = qicVar;
    }

    public void setOnScrollListener(fd9 fd9Var) {
        this.e.j(fd9Var);
    }
}
