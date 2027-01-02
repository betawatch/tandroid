// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ng5 extends FrameLayout {
    public final int a;
    public final ave b;
    public ArrayList c;
    public final FrameLayout d;
    public final ogf e;
    public final jgf f;
    public xjf h;

    public ng5(int i, ave aveVar, Activity activity) {
        super(activity);
        this.a = i;
        this.b = aveVar;
        ogf ogfVar = new ogf(activity, i, 0, false, new zu4((Object) this, (byte) 11), new mg5(this), new mg5(this), aveVar);
        this.e = ogfVar;
        ogfVar.setClipToPadding(false);
        jgf jgfVar = (jgf) ogfVar.getAdapter();
        this.f = jgfVar;
        jgfVar.r = false;
        addView(ogfVar, -1, -1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        ImageView imageView = new ImageView(activity);
        int i2 = eve.g6;
        fwe.s(imageView, i2, aveVar, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.large_hashtags);
        frameLayout.addView(imageView, f2i.e(56, 56, 49));
        TextView textView = new TextView(activity);
        fwe.X(textView, i2, aveVar);
        textView.setText(md6.M0(2131748995, null));
        textView.setGravity(17);
        frameLayout.addView(textView, f2i.d(-2, -2.0f, 81, 0.0f, 56.0f, 0.0f, 0.0f));
        addView(frameLayout, f2i.e(jq7.n3, -2, 17));
        ogfVar.setEmptyView(frameLayout);
    }

    public void setOnHashtagClickListener(xjf xjfVar) {
        this.h = xjfVar;
    }

    public void setOnScrollListener(p89 p89Var) {
        this.e.l(p89Var);
    }
}
