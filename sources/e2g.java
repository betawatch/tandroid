// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class e2g extends LinearLayout implements xue {
    public final ave a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;

    public e2g(Context context, ave aveVar) {
        super(context);
        setOrientation(0);
        this.a = aveVar;
        setPadding(pm.M(20.0f), 0, pm.M(13.0f), 0);
        LinearLayout j = s98.j(context, 1);
        j.setPadding(0, pm.M(10.0f), 0, pm.M(10.0f));
        addView(j, f2i.q(0, -2, 1.0f, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(pm.r1("fonts/rmono.ttf"));
        TextView i = dja.i(j, textView, f2i.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.c = i;
        i.setTextSize(1, 14.0f);
        j.addView(i, f2i.t(-1, -2, 55, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        addView(imageView, f2i.t(21, 21, 21, 9, 0, 0, 0));
        updateColors();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.t6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // xue
    public final void updateColors() {
        int i = eve.A6;
        ave aveVar = this.a;
        this.b.setTextColor(eve.u0(i, aveVar));
        int i2 = eve.t6;
        this.c.setTextColor(eve.u0(i2, aveVar));
        this.d.setColorFilter(new PorterDuffColorFilter(eve.u0(i2, aveVar), PorterDuff.Mode.SRC_IN));
    }
}
