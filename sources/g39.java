// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class g39 extends LinearLayout implements tie {
    public final wie a;
    public final qh6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public g39(Context context, wie wieVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = wieVar;
        setOrientation(1);
        qh6 qh6Var = new qh6();
        this.b = qh6Var;
        int i = aje.A6;
        int u0 = aje.u0(i, wieVar);
        qh6Var.h(aje.q1(0.05f, u0), aje.q1(0.15f, u0), aje.q1(0.1f, u0), aje.q1(0.3f, u0));
        qh6Var.k(4.0f);
        qh6Var.x.setStrokeWidth(nm.M(1.0f));
        imageReceiver.o0(nm.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setGravity(ki6.a0 ? 5 : 3);
        cke.X(textView, i, wieVar);
        textView.setTextSize(1, 16.0f);
        boolean z = ki6.a0;
        addView(textView, nqh.t(-1, -2, 55, z ? 70 : 18, 10, z ? 18 : 70, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(ki6.a0 ? 5 : 3);
        vs8.y(textView2, aje.t6, wieVar, null, 2131752632);
        textView2.setTextSize(1, 13.0f);
        boolean z2 = ki6.a0;
        addView(textView2, nqh.t(-1, -2, 55, z2 ? 70 : 18, 0, z2 ? 18 : 70, 8));
        setWillNotDraw(false);
    }

    public final void a(zrb zrbVar, boolean z) {
        if (zrbVar != null) {
            this.d.setText(zrbVar.address);
            t0c t0cVar = zrbVar.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (t0cVar != null) {
                imageReceiver.a0(yt5.p(zuf.b(zrbVar.geo_point, nm.M(44.0f), nm.M(44.0f), 15, Math.min(2, (int) Math.ceil(nm.p)))), "44_44", this.b, 0L, null, null, 0);
            } else {
                imageReceiver.e0(null);
            }
        }
        this.e = z;
        setPadding(0, 0, 0, z ? 1 : 0);
        invalidate();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        float M = ki6.a0 ? nm.M(16.0f) : getWidth() - nm.M(60.0f);
        float M2 = nm.M(8.0f);
        float M3 = nm.M(44.0f);
        float M4 = nm.M(44.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.g0(M, M2, M3, M4);
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = aje.V0(this.a);
            if (V0 == null) {
                V0 = aje.h0;
            }
            canvas.drawRect(nm.M(ki6.a0 ? 0.0f : 21.33f), getMeasuredHeight() - 1, getWidth() - nm.M(ki6.a0 ? 21.33f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // tie
    public final void updateColors() {
        qh6 qh6Var = this.b;
        if (qh6Var != null) {
            try {
                int u0 = aje.u0(aje.A6, this.a);
                qh6Var.h(aje.q1(0.05f, u0), aje.q1(0.15f, u0), aje.q1(0.1f, u0), aje.q1(0.3f, u0));
                invalidate();
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b || super.verifyDrawable(drawable);
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
