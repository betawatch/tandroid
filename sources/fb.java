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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fb extends FrameLayout implements xue {
    public final ave a;
    public final vf0 b;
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

    public fb(Context context, ave aveVar) {
        super(context);
        this.w = new Paint(1);
        this.a = aveVar;
        bai.b(this, 0.03f, 1.25f);
        vf0 vf0Var = new vf0(context);
        this.b = vf0Var;
        vf0Var.setRoundRadius(pm.M(6.0f));
        addView(vf0Var, f2i.d(32, 32.0f, 19, 10.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        textView.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, f2i.r(-1, -2, 51));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setMaxLines(1);
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, f2i.t(-1, -2, 51, 0, 3, 0, 0));
        FrameLayout.LayoutParams d = f2i.d(-1, -2.0f, 19, 64.0f, 0.0f, 70.0f, 0.0f);
        this.d = d;
        addView(linearLayout, d);
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setMaxLines(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(5);
        textView3.setTextAlignment(6);
        addView(textView3, f2i.d(-2, -2.0f, 21, 64.0f, -10.0f, 12.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        addView(imageView, f2i.d(32, 32.0f, 21, 8.0f, 8.0f, 8.0f, 8.0f));
        cb cbVar = new cb(this, getContext(), aveVar, (byte) 0);
        this.r = cbVar;
        cbVar.b(-1, eve.X5, eve.e7);
        cbVar.setDrawUnchecked(false);
        cbVar.setDrawBackgroundAsArc(3);
        addView(cbVar, f2i.d(24, 24.0f, 19, 26.0f, 12.0f, 0.0f, 0.0f));
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.X5));
        hashSet.add(Integer.valueOf(eve.A6));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.x) {
            canvas.drawRect(pm.M(59.0f), getHeight() - Math.max(pm.M(0.66f), 1), getWidth(), getHeight(), this.w);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), TLObject.FLAG_30));
    }

    public void setChecked(boolean z) {
        this.r.a(z, true);
    }

    @Override // xue
    public final void updateColors() {
        int i = eve.X5;
        ave aveVar = this.a;
        int u0 = eve.u0(i, aveVar);
        int u02 = eve.u0(eve.A6, aveVar);
        this.s = u02;
        this.e.setTextColor(u02);
        this.f.setTextColor(eve.s(u0, eve.q1(0.55f, u02)));
        this.h.setTextColor(eve.q1(0.55f, u02));
        this.n.setColorFilter(new PorterDuffColorFilter(eve.q1(0.6f, u02), PorterDuff.Mode.SRC_IN));
        this.w.setColor(eve.q1(0.1f, u02));
        this.b.invalidate();
    }
}
