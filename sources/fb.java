// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class fb extends FrameLayout implements ypd {
    public final bqd a;
    public final vg0 b;
    public final LinearLayout c;
    public final FrameLayout.LayoutParams d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final ImageView n;
    public final cb r;
    public int s;
    public final Paint w;
    public boolean x;

    public fb(Context context, bqd bqdVar) {
        super(context);
        this.w = new Paint(1);
        this.a = bqdVar;
        y4h.b(this, 0.03f, 1.25f);
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        vg0Var.setRoundRadius(an.M(6.0f));
        addView(vg0Var, hyg.d(32, 32.0f, 19, 10.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        textView.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, hyg.r(-1, -2, 51));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setMaxLines(1);
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, hyg.t(-1, -2, 51, 0, 3, 0, 0));
        FrameLayout.LayoutParams d = hyg.d(-1, -2.0f, 19, 64.0f, 0.0f, 70.0f, 0.0f);
        this.d = d;
        addView(linearLayout, d);
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setMaxLines(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(5);
        textView3.setTextAlignment(6);
        addView(textView3, hyg.d(-2, -2.0f, 21, 64.0f, -10.0f, 12.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        addView(imageView, hyg.d(32, 32.0f, 21, 8.0f, 8.0f, 8.0f, 8.0f));
        cb cbVar = new cb(this, getContext(), bqdVar, (byte) 0);
        this.r = cbVar;
        cbVar.b(-1, fqd.X5, fqd.e7);
        cbVar.setDrawUnchecked(false);
        cbVar.setDrawBackgroundAsArc(3);
        addView(cbVar, hyg.d(24, 24.0f, 19, 26.0f, 12.0f, 0.0f, 0.0f));
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.X5));
        hashSet.add(Integer.valueOf(fqd.A6));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.x) {
            canvas.drawRect(an.M(59.0f), getHeight() - Math.max(an.M(0.66f), 1), getWidth(), getHeight(), this.w);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(56.0f), TLObject.FLAG_30));
    }

    public void setChecked(boolean z) {
        this.r.a(z, true);
    }

    @Override // ypd
    public final void updateColors() {
        int i = fqd.X5;
        bqd bqdVar = this.a;
        int u0 = fqd.u0(i, bqdVar);
        int u02 = fqd.u0(fqd.A6, bqdVar);
        this.s = u02;
        this.e.setTextColor(u02);
        this.f.setTextColor(fqd.s(u0, fqd.q1(0.55f, u02)));
        this.h.setTextColor(fqd.q1(0.55f, u02));
        this.n.setColorFilter(new PorterDuffColorFilter(fqd.q1(0.6f, u02), PorterDuff.Mode.SRC_IN));
        this.w.setColor(fqd.q1(0.1f, u02));
        this.b.invalidate();
    }
}
