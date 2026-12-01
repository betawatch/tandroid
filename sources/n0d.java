// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class n0d extends FrameLayout {
    public final TextView a;
    public final ImageView b;
    public ixc c;
    public float d;
    public float e;
    public boolean f;

    public n0d(Context context) {
        super(context);
        setClipChildren(false);
        setClipToPadding(false);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setSingleLine(true);
        textView.setIncludeFontPadding(false);
        textView.setGravity(21);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o1("fonts/rmedium.ttf"));
        addView(textView);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImportantForAccessibility(2);
        addView(imageView, uxe.c(16.0f, 16));
    }

    public final void a() {
        float height = (((getHeight() * 0.5f) - gl.M(19.0f)) * this.d) + gl.M(19.0f);
        float width = getWidth() - (c() * 0.5f);
        TextView textView = this.a;
        textView.setPivotX(textView.getWidth());
        textView.setPivotY(textView.getHeight() * 0.5f);
        textView.setScaleX((this.d * 0.42857146f) + 1.0f);
        textView.setScaleY((this.d * 0.42857146f) + 1.0f);
        textView.setTranslationX(((getWidth() - c()) - b()) - textView.getWidth());
        textView.setTranslationY(height - (textView.getHeight() * 0.5f));
        ImageView imageView = this.b;
        imageView.setTranslationX(width - gl.M(8.0f));
        imageView.setTranslationY(height - gl.M(8.0f));
        imageView.setAlpha(1.0f - this.d);
        ixc ixcVar = this.c;
        if (ixcVar != null) {
            ixcVar.setTranslationX(width - gl.M(20.0f));
            this.c.setTranslationY(height - gl.M(20.0f));
            this.c.setPivotX(gl.M(20.0f));
            this.c.setPivotY(gl.M(20.0f));
            this.c.setScaleX(((this.d * 0.4f) + 0.6f) * ((this.e * 0.12f) + 1.0f));
            this.c.setScaleY(((this.d * 0.4f) + 0.6f) * (1.0f - (this.e * 0.18f)));
            this.c.setAlpha(this.f ? 0.0f : this.d);
        }
    }

    public final float b() {
        return ((gl.M(7.0f) - gl.M(2.0f)) * this.d) + gl.M(2.0f);
    }

    public final float c() {
        return ((gl.M(23.0f) - gl.M(16.0f)) * this.d) + gl.M(16.0f);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        TextView textView = this.a;
        textView.layout(0, 0, textView.getMeasuredWidth(), textView.getMeasuredHeight());
        this.b.layout(0, 0, gl.M(16.0f), gl.M(16.0f));
        ixc ixcVar = this.c;
        if (ixcVar != null) {
            ixcVar.layout(0, 0, gl.M(40.0f), gl.M(40.0f));
        }
        a();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) (Math.max(0, View.MeasureSpec.getSize(i) - Math.round(b() + c())) / ((this.d * 0.42857146f) + 1.0f)), TLObject.FLAG_31);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(gl.M(16.0f), TLObject.FLAG_30);
        this.a.measure(makeMeasureSpec, makeMeasureSpec2);
        this.b.measure(View.MeasureSpec.makeMeasureSpec(gl.M(16.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(16.0f), TLObject.FLAG_30));
        ixc ixcVar = this.c;
        if (ixcVar != null) {
            ixcVar.measure(View.MeasureSpec.makeMeasureSpec(gl.M(40.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(40.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(View.resolveSize((int) Math.ceil(c() + b() + nsb.A(this.d, 0.42857146f, 1.0f, r6.getMeasuredWidth())), i), View.resolveSize(gl.M(40.0f), i2));
    }
}
