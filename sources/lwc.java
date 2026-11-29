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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class lwc extends LinearLayout implements tqb {
    public final wqb a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;

    public lwc(Context context, wqb wqbVar) {
        super(context);
        setOrientation(0);
        this.a = wqbVar;
        setPadding(hm.L(20.0f), 0, hm.L(13.0f), 0);
        LinearLayout j = mk9.j(context, 1);
        j.setPadding(0, hm.L(10.0f), 0, hm.L(10.0f));
        addView(j, dve.q(0, -2, 1.0f, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(hm.n1("fonts/rmono.ttf"));
        TextView m = um8.m(j, textView, dve.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        j.addView(m, dve.t(-1, -2, 55, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        addView(imageView, dve.t(21, 21, 21, 9, 0, 0, 0));
        updateColors();
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.z6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // tqb
    public final void updateColors() {
        int i = brb.G6;
        wqb wqbVar = this.a;
        this.b.setTextColor(brb.v0(i, wqbVar));
        int i2 = brb.z6;
        this.c.setTextColor(brb.v0(i2, wqbVar));
        this.d.setColorFilter(new PorterDuffColorFilter(brb.v0(i2, wqbVar), PorterDuff.Mode.SRC_IN));
    }
}
