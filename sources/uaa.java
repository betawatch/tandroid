// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uaa extends LinearLayout implements xue {
    public final ave a;
    public final g67 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public boolean n;
    public boolean r;

    public uaa(Context context, ave aveVar) {
        super(context);
        this.n = true;
        this.a = aveVar;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        g67 g67Var = new g67((byte) 1);
        this.b = g67Var;
        frameLayout.setBackground(g67Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, f2i.e(24, 24, 17));
        LinearLayout j = s98.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView i = dja.i(j, textView, f2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = i;
        i.setTextSize(1, 13.0f);
        TextView i2 = dja.i(j, i, f2i.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2), context);
        this.h = i2;
        i2.setTextSize(1, 16.0f);
        if (md6.a0) {
            addView(i2, f2i.t(-2, -2, 16, 20, 0, 0, 0));
            addView(j, f2i.q(0, -2, 1.0f, 23, 20, 0, 18, 0));
            addView(frameLayout, f2i.t(28, 28, 21, 0, 0, 18, 0));
        } else {
            addView(frameLayout, f2i.t(28, 28, 19, 18, 0, 0, 0));
            addView(j, f2i.q(0, -2, 1.0f, 23, 18, 0, 20, 0));
            addView(i2, f2i.t(-2, -2, 16, 0, 0, 20, 0));
        }
        updateColors();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.s6));
        hashSet.add(Integer.valueOf(eve.h6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(this.r ? 60.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.h;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // xue
    public final void updateColors() {
        int i = eve.A6;
        ave aveVar = this.a;
        this.e.setTextColor(eve.u0(i, aveVar));
        this.f.setTextColor(eve.u0(eve.s6, aveVar));
        this.h.setTextColor(eve.u0(eve.h6, aveVar));
        this.b.b = this.n && (aveVar == null ? eve.I.o() : aveVar.a());
    }
}
