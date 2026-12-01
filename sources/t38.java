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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class t38 extends FrameLayout implements vsb {
    public boolean a;
    public int b;
    public final int c;
    public final ysb d;
    public final FrameLayout e;
    public final ne0 f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;
    public String w;

    public t38(int i, ysb ysbVar, Context context) {
        super(context);
        this.c = i;
        this.d = ysbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, uxe.d(36, 36.0f, 19, 18.5f, 0.0f, 0.0f, 0.0f));
        ne0 ne0Var = new ne0(context);
        this.f = ne0Var;
        ne0Var.setImageResource(R.drawable.msg2_permissions);
        a();
        frameLayout.addView(ne0Var, uxe.e(36, 36, 17));
        TextView b = u5f.b(context, 15.0f, ctb.G6, true, null);
        this.h = b;
        b.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        b.setEllipsize(truncateAt);
        addView(b, uxe.d(-1, -2.0f, 55, 72.0f, 8.0f, 46.0f, 0.0f));
        int i2 = ctb.y6;
        TextView b2 = u5f.b(context, 13.0f, i2, false, null);
        this.n = b2;
        b2.setSingleLine();
        b2.setEllipsize(truncateAt);
        addView(b2, uxe.d(-1, -2.0f, 55, 72.0f, 31.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.r = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        aub.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        int i3 = ctb.i6;
        rf0 f0 = ctb.f0(ctb.v0(i3, ysbVar), 1, -1);
        wtb M = aub.M(i3);
        imageView.setBackground(f0);
        aub.j(imageView, f0, null, M, ysbVar);
        addView(imageView, uxe.d(32, 32.0f, 21, 0.0f, 0.0f, 13.0f, 0.0f));
    }

    public final void a() {
        this.b = ctb.p1(0.3f, ctb.v0(ctb.G6, this.d));
        this.a = true;
        this.f.setColorFilter(new PorterDuffColorFilter(this.b, PorterDuff.Mode.SRC_IN));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            Paint U0 = ctb.U0("paintDivider", this.d);
            if (U0 == null) {
                U0 = ctb.j0;
            }
            canvas.drawRect(gl.M(ve6.a0 ? 0.0f : 72.0f), getMeasuredHeight() - 1, getWidth() - gl.M(ve6.a0 ? 72.0f : 0.0f), getMeasuredHeight(), U0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), TLObject.FLAG_30));
    }

    @Override // vsb
    public final void updateColors() {
        ne0 ne0Var;
        int p1;
        try {
            if (!this.a || (ne0Var = this.f) == null || (p1 = ctb.p1(0.3f, ctb.v0(ctb.G6, this.d))) == this.b) {
                return;
            }
            this.b = p1;
            ne0Var.setColorFilter(new PorterDuffColorFilter(p1, PorterDuff.Mode.SRC_IN));
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
