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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class m58 extends FrameLayout implements tue {
    public boolean a;
    public int b;
    public final int c;
    public final wue d;
    public final FrameLayout e;
    public final wf0 f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;
    public String w;

    public m58(int i, wue wueVar, Context context) {
        super(context);
        this.c = i;
        this.d = wueVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, g2i.d(36, 36.0f, 19, 18.5f, 0.0f, 0.0f, 0.0f));
        wf0 wf0Var = new wf0(context);
        this.f = wf0Var;
        wf0Var.setImageResource(R.drawable.msg2_permissions);
        a();
        frameLayout.addView(wf0Var, g2i.e(36, 36, 17));
        TextView b = nci.b(context, 15.0f, ave.A6, true, null);
        this.h = b;
        b.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        b.setEllipsize(truncateAt);
        addView(b, g2i.d(-1, -2.0f, 55, 72.0f, 8.0f, 46.0f, 0.0f));
        int i2 = ave.s6;
        TextView b2 = nci.b(context, 13.0f, i2, false, null);
        this.n = b2;
        b2.setSingleLine();
        b2.setEllipsize(truncateAt);
        addView(b2, g2i.d(-1, -2.0f, 55, 72.0f, 31.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.r = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        bwe.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        int i3 = ave.c6;
        rq9 d0 = ave.d0(ave.u0(i3, wueVar), 1, -1);
        xve M = bwe.M(i3);
        imageView.setBackground(d0);
        bwe.j(imageView, d0, null, M, wueVar);
        addView(imageView, g2i.d(32, 32.0f, 21, 0.0f, 0.0f, 13.0f, 0.0f));
    }

    public final void a() {
        this.b = ave.q1(0.3f, ave.u0(ave.A6, this.d));
        this.a = true;
        this.f.setColorFilter(new PorterDuffColorFilter(this.b, PorterDuff.Mode.SRC_IN));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            Paint V0 = ave.V0(this.d);
            if (V0 == null) {
                V0 = ave.h0;
            }
            canvas.drawRect(pm.M(rf6.a0 ? 0.0f : 72.0f), getMeasuredHeight() - 1, getWidth() - pm.M(rf6.a0 ? 72.0f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), TLObject.FLAG_30));
    }

    @Override // tue
    public final void updateColors() {
        wf0 wf0Var;
        int q1;
        try {
            if (!this.a || (wf0Var = this.f) == null || (q1 = ave.q1(0.3f, ave.u0(ave.A6, this.d))) == this.b) {
                return;
            }
            this.b = q1;
            wf0Var.setColorFilter(new PorterDuffColorFilter(q1, PorterDuff.Mode.SRC_IN));
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
