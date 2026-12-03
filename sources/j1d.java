// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class j1d extends FrameLayout {
    public final TextView a;
    public final ImageView b;
    public fyc c;
    public float d;
    public float e;
    public boolean f;

    public j1d(Context context) {
        super(context);
        setClipChildren(false);
        setClipToPadding(false);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setSingleLine(true);
        textView.setIncludeFontPadding(false);
        textView.setGravity(21);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pl.p1("fonts/rmedium.ttf"));
        addView(textView);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImportantForAccessibility(2);
        addView(imageView, sye.c(16.0f, 16));
    }

    public final void a() {
        float height = (((getHeight() * 0.5f) - pl.M(19.0f)) * this.d) + pl.M(19.0f);
        float width = getWidth() - (c() * 0.5f);
        TextView textView = this.a;
        textView.setPivotX(textView.getWidth());
        textView.setPivotY(textView.getHeight() * 0.5f);
        textView.setScaleX((this.d * 0.42857146f) + 1.0f);
        textView.setScaleY((this.d * 0.42857146f) + 1.0f);
        textView.setTranslationX(((getWidth() - c()) - b()) - textView.getWidth());
        textView.setTranslationY(height - (textView.getHeight() * 0.5f));
        ImageView imageView = this.b;
        imageView.setTranslationX(width - pl.M(8.0f));
        imageView.setTranslationY(height - pl.M(8.0f));
        imageView.setAlpha(1.0f - this.d);
        fyc fycVar = this.c;
        if (fycVar != null) {
            fycVar.setTranslationX(width - pl.M(20.0f));
            this.c.setTranslationY(height - pl.M(20.0f));
            this.c.setPivotX(pl.M(20.0f));
            this.c.setPivotY(pl.M(20.0f));
            this.c.setScaleX(((this.d * 0.4f) + 0.6f) * ((this.e * 0.12f) + 1.0f));
            this.c.setScaleY(((this.d * 0.4f) + 0.6f) * (1.0f - (this.e * 0.18f)));
            this.c.setAlpha(this.f ? 0.0f : this.d);
        }
    }

    public final float b() {
        return ((pl.M(7.0f) - pl.M(2.0f)) * this.d) + pl.M(2.0f);
    }

    public final float c() {
        return ((pl.M(23.0f) - pl.M(16.0f)) * this.d) + pl.M(16.0f);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        TextView textView = this.a;
        textView.layout(0, 0, textView.getMeasuredWidth(), textView.getMeasuredHeight());
        this.b.layout(0, 0, pl.M(16.0f), pl.M(16.0f));
        fyc fycVar = this.c;
        if (fycVar != null) {
            fycVar.layout(0, 0, pl.M(40.0f), pl.M(40.0f));
        }
        a();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) (Math.max(0, View.MeasureSpec.getSize(i) - Math.round(b() + c())) / ((this.d * 0.42857146f) + 1.0f)), TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(pl.M(16.0f), TLObject.FLAG_30);
        this.a.measure(makeMeasureSpec, makeMeasureSpec2);
        this.b.measure(View.MeasureSpec.makeMeasureSpec(pl.M(16.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(16.0f), TLObject.FLAG_30));
        fyc fycVar = this.c;
        if (fycVar != null) {
            fycVar.measure(View.MeasureSpec.makeMeasureSpec(pl.M(40.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(40.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(View.resolveSize((int) Math.ceil(c() + b() + zzb.f(this.d, 0.42857146f, 1.0f, r6.getMeasuredWidth())), i), View.resolveSize(pl.M(40.0f), i2));
    }
}
