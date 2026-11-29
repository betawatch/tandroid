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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gx8 extends LinearLayout implements tqb {
    public final wqb a;
    public final uc6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public gx8(Context context, wqb wqbVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = wqbVar;
        setOrientation(1);
        uc6 uc6Var = new uc6();
        this.b = uc6Var;
        int i = brb.G6;
        int v0 = brb.v0(i, wqbVar);
        uc6Var.g(brb.p1(0.05f, v0), brb.p1(0.15f, v0), brb.p1(0.1f, v0), brb.p1(0.3f, v0));
        uc6Var.j(4.0f);
        uc6Var.x.setStrokeWidth(hm.L(1.0f));
        imageReceiver.q0(hm.L(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setGravity(nd6.a0 ? 5 : 3);
        asb.X(textView, i, wqbVar);
        textView.setTextSize(1, 16.0f);
        boolean z = nd6.a0;
        addView(textView, dve.t(-1, -2, 55, z ? 70 : 18, 10, z ? 18 : 70, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(nd6.a0 ? 5 : 3);
        um8.x(textView2, brb.z6, wqbVar, null, 2131752638);
        textView2.setTextSize(1, 13.0f);
        boolean z2 = nd6.a0;
        addView(textView2, dve.t(-1, -2, 55, z2 ? 70 : 18, 0, z2 ? 18 : 70, 8));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_businessLocation tL_businessLocation, boolean z) {
        if (tL_businessLocation != null) {
            this.d.setText(tL_businessLocation.address);
            TLRPC.GeoPoint geoPoint = tL_businessLocation.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (geoPoint != null) {
                imageReceiver.c0(ep5.p(r0d.b(tL_businessLocation.geo_point, hm.L(44.0f), hm.L(44.0f), 15, Math.min(2, (int) Math.ceil(hm.p)))), "44_44", this.b, 0L, null, null, 0);
            } else {
                imageReceiver.g0(null);
            }
        }
        this.e = z;
        setPadding(0, 0, 0, z ? 1 : 0);
        invalidate();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        float L = nd6.a0 ? hm.L(16.0f) : getWidth() - hm.L(60.0f);
        float L2 = hm.L(8.0f);
        float L3 = hm.L(44.0f);
        float L4 = hm.L(44.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.i0(L, L2, L3, L4);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.e) {
            Paint U0 = brb.U0("paintDivider", this.a);
            if (U0 == null) {
                U0 = brb.j0;
            }
            canvas.drawRect(hm.L(nd6.a0 ? 0.0f : 21.33f), getMeasuredHeight() - 1, getWidth() - hm.L(nd6.a0 ? 21.33f : 0.0f), getMeasuredHeight(), U0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // tqb
    public final void updateColors() {
        uc6 uc6Var = this.b;
        if (uc6Var != null) {
            try {
                int v0 = brb.v0(brb.G6, this.a);
                uc6Var.g(brb.p1(0.05f, v0), brb.p1(0.15f, v0), brb.p1(0.1f, v0), brb.p1(0.3f, v0));
                invalidate();
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b || super.verifyDrawable(drawable);
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
