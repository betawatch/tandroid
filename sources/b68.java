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
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class b68 extends FrameLayout implements kvb {
    public boolean a;
    public int b;
    public final int c;
    public final nvb d;
    public final FrameLayout e;
    public final gf0 f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;
    public String w;

    public b68(int i, nvb nvbVar, Context context) {
        super(context);
        this.c = i;
        this.d = nvbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, n0f.d(36, 36.0f, 19, 18.5f, 0.0f, 0.0f, 0.0f));
        gf0 gf0Var = new gf0(context);
        this.f = gf0Var;
        gf0Var.setImageResource(R.drawable.msg2_permissions);
        a();
        frameLayout.addView(gf0Var, n0f.e(36, 36, 17));
        TextView b = s8f.b(context, 15.0f, svb.G6, true, null);
        this.h = b;
        b.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        b.setEllipsize(truncateAt);
        addView(b, n0f.d(-1, -2.0f, 55, 72.0f, 8.0f, 46.0f, 0.0f));
        int i2 = svb.y6;
        TextView b2 = s8f.b(context, 13.0f, i2, false, null);
        this.n = b2;
        b2.setSingleLine();
        b2.setEllipsize(truncateAt);
        addView(b2, n0f.d(-1, -2.0f, 55, 72.0f, 31.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.r = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        qwb.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        int i3 = svb.i6;
        kg0 f0 = svb.f0(svb.w0(i3, nvbVar), 1, -1);
        mwb M = qwb.M(i3);
        imageView.setBackground(f0);
        qwb.j(imageView, f0, null, M, nvbVar);
        addView(imageView, n0f.d(32, 32.0f, 21, 0.0f, 0.0f, 13.0f, 0.0f));
    }

    public final void a() {
        this.b = svb.r1(0.3f, svb.w0(svb.G6, this.d));
        this.a = true;
        this.f.setColorFilter(new PorterDuffColorFilter(this.b, PorterDuff.Mode.SRC_IN));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            Paint V0 = svb.V0("paintDivider", this.d);
            if (V0 == null) {
                V0 = svb.j0;
            }
            canvas.drawRect(ul.M(fg6.a0 ? 0.0f : 72.0f), getMeasuredHeight() - 1, getWidth() - ul.M(fg6.a0 ? 72.0f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(56.0f), TLObject.FLAG_30));
    }

    @Override // kvb
    public final void updateColors() {
        gf0 gf0Var;
        int r1;
        try {
            if (!this.a || (gf0Var = this.f) == null || (r1 = svb.r1(0.3f, svb.w0(svb.G6, this.d))) == this.b) {
                return;
            }
            this.b = r1;
            gf0Var.setColorFilter(new PorterDuffColorFilter(r1, PorterDuff.Mode.SRC_IN));
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
