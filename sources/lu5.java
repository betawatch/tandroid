// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lu5 extends FrameLayout implements xue {
    public final ImageView a;
    public final TextView b;
    public final TextView c;
    public int d;
    public int e;
    public final /* synthetic */ ou5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu5(ou5 ou5Var, Context context) {
        super(context);
        this.f = ou5Var;
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setBackground(eve.J(46, eve.v0(null, eve.L7, false), eve.v0(null, eve.S7, false)));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.large_income);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, f2i.d(46, 46.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        sr2.s(textView, 1, 16.0f);
        fwe.X(textView, eve.A6, null);
        addView(textView, f2i.d(-1, -2.0f, 51, 72.0f, 9.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        fwe.X(textView2, eve.s6, null);
        addView(textView2, f2i.d(-1, -2.0f, 51, 72.0f, 32.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(58.0f), TLObject.FLAG_30));
    }

    @Override // xue
    public final void updateColors() {
        int v0 = eve.v0(null, eve.L7, false);
        int v02 = eve.v0(null, eve.S7, false);
        ImageView imageView = this.a;
        if (imageView != null) {
            if (v0 == this.d && v02 == this.e) {
                return;
            }
            this.d = v0;
            this.e = v02;
            imageView.setBackground(eve.J(46, v0, v02));
            invalidate();
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
