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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class s98 extends FrameLayout implements h0c {
    public boolean a;
    public int b;
    public final int c;
    public final k0c d;
    public final FrameLayout e;
    public final mf0 f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;
    public String w;

    public s98(int i, k0c k0cVar, Context context) {
        super(context);
        this.c = i;
        this.d = k0cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, n6f.d(36, 36.0f, 19, 18.5f, 0.0f, 0.0f, 0.0f));
        mf0 mf0Var = new mf0(context);
        this.f = mf0Var;
        mf0Var.setImageResource(R.drawable.msg2_permissions);
        a();
        frameLayout.addView(mf0Var, n6f.e(36, 36, 17));
        TextView b = sef.b(context, 15.0f, p0c.A6, true, null);
        this.h = b;
        b.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        b.setEllipsize(truncateAt);
        addView(b, n6f.d(-1, -2.0f, 55, 72.0f, 8.0f, 46.0f, 0.0f));
        int i2 = p0c.s6;
        TextView b2 = sef.b(context, 13.0f, i2, false, null);
        this.n = b2;
        b2.setSingleLine();
        b2.setEllipsize(truncateAt);
        addView(b2, n6f.d(-1, -2.0f, 55, 72.0f, 31.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.r = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        r1c.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        int i3 = p0c.c6;
        tx9 d0 = p0c.d0(p0c.u0(i3, k0cVar), 1, -1);
        n1c M = r1c.M(i3);
        imageView.setBackground(d0);
        r1c.j(imageView, d0, null, M, k0cVar);
        addView(imageView, n6f.d(32, 32.0f, 21, 0.0f, 0.0f, 13.0f, 0.0f));
    }

    public final void a() {
        this.b = p0c.p1(0.3f, p0c.u0(p0c.A6, this.d));
        this.a = true;
        this.f.setColorFilter(new PorterDuffColorFilter(this.b, PorterDuff.Mode.SRC_IN));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            Paint U0 = p0c.U0(this.d);
            if (U0 == null) {
                U0 = p0c.h0;
            }
            canvas.drawRect(bm.M(wi6.a0 ? 0.0f : 72.0f), getMeasuredHeight() - 1, getWidth() - bm.M(wi6.a0 ? 72.0f : 0.0f), getMeasuredHeight(), U0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), TLObject.FLAG_30));
    }

    @Override // h0c
    public final void updateColors() {
        mf0 mf0Var;
        int p1;
        try {
            if (!this.a || (mf0Var = this.f) == null || (p1 = p0c.p1(0.3f, p0c.u0(p0c.A6, this.d))) == this.b) {
                return;
            }
            this.b = p1;
            mf0Var.setColorFilter(new PorterDuffColorFilter(p1, PorterDuff.Mode.SRC_IN));
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
