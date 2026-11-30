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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q28 extends FrameLayout implements qrb {
    public boolean a;
    public int b;
    public final int c;
    public final trb d;
    public final FrameLayout e;
    public final de0 f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;
    public String w;

    public q28(int i, trb trbVar, Context context) {
        super(context);
        this.c = i;
        this.d = trbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, rwe.d(36, 36.0f, 19, 18.5f, 0.0f, 0.0f, 0.0f));
        de0 de0Var = new de0(context);
        this.f = de0Var;
        de0Var.setImageResource(R.drawable.msg2_permissions);
        a();
        frameLayout.addView(de0Var, rwe.e(36, 36, 17));
        TextView b = r4f.b(context, 15.0f, xrb.G6, true, null);
        this.h = b;
        b.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        b.setEllipsize(truncateAt);
        addView(b, rwe.d(-1, -2.0f, 55, 72.0f, 8.0f, 46.0f, 0.0f));
        int i2 = xrb.y6;
        TextView b2 = r4f.b(context, 13.0f, i2, false, null);
        this.n = b2;
        b2.setSingleLine();
        b2.setEllipsize(truncateAt);
        addView(b2, rwe.d(-1, -2.0f, 55, 72.0f, 31.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.r = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        vsb.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        int i3 = xrb.i6;
        hf0 f0 = xrb.f0(xrb.v0(i3, trbVar), 1, -1);
        rsb M = vsb.M(i3);
        imageView.setBackground(f0);
        vsb.j(imageView, f0, null, M, trbVar);
        addView(imageView, rwe.d(32, 32.0f, 21, 0.0f, 0.0f, 13.0f, 0.0f));
    }

    public final void a() {
        this.b = xrb.p1(0.3f, xrb.v0(xrb.G6, this.d));
        this.a = true;
        this.f.setColorFilter(new PorterDuffColorFilter(this.b, PorterDuff.Mode.SRC_IN));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            Paint U0 = xrb.U0("paintDivider", this.d);
            if (U0 == null) {
                U0 = xrb.j0;
            }
            canvas.drawRect(hl.M(xd6.a0 ? 0.0f : 72.0f), getMeasuredHeight() - 1, getWidth() - hl.M(xd6.a0 ? 72.0f : 0.0f), getMeasuredHeight(), U0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(56.0f), TLObject.FLAG_30));
    }

    @Override // qrb
    public final void updateColors() {
        de0 de0Var;
        int p1;
        try {
            if (!this.a || (de0Var = this.f) == null || (p1 = xrb.p1(0.3f, xrb.v0(xrb.G6, this.d))) == this.b) {
                return;
            }
            this.b = p1;
            de0Var.setColorFilter(new PorterDuffColorFilter(p1, PorterDuff.Mode.SRC_IN));
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
