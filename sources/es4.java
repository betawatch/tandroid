// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class es4 extends FrameLayout implements wa4, kvb {
    public ShapeDrawable a;
    public final nvb b;
    public final nab c;
    public final TextView d;
    public final in0 e;

    public es4(Context context, nvb nvbVar) {
        super(context);
        this.e = new in0(0, this, n63.h, 380L, false);
        this.b = nvbVar;
        nab nabVar = new nab(nvbVar, context, false);
        this.c = nabVar;
        addView(nabVar, n0f.d(45, 45.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        addView(textView, n0f.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 5.0f));
        updateColors();
    }

    public final void a(boolean z, boolean z2) {
        if (z && this.a == null) {
            this.a = svb.b0(ul.M(10.0f), qo2.o(svb.w0(svb.Ll, this.b), 25));
        }
        in0 in0Var = this.e;
        if (in0Var.f != z || z2) {
            in0Var.a(z, z2);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.Ll));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            in0 in0Var = this.e;
            if (in0Var.e > 0.0f) {
                shapeDrawable.setBounds(0, 0, getWidth(), getHeight());
                it3.b(canvas, this.a, ul.T1(0.9f, 1.0f, in0Var.e));
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final boolean isSelected() {
        return this.e.f;
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            shapeDrawable.setAlpha((int) (f * 255.0f));
        }
        invalidate();
    }

    public void setPack(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.d.setText(tL_messages_stickerSet.set.short_name);
        this.c.d(!tL_messages_stickerSet.documents.isEmpty() ? tL_messages_stickerSet.documents.get(0) : null, null, null, null, false, false);
    }

    @Override // kvb
    public final void updateColors() {
        ShapeDrawable shapeDrawable = this.a;
        nvb nvbVar = this.b;
        if (shapeDrawable != null) {
            svb.C1(qo2.o(svb.w0(svb.Ll, nvbVar), 25), shapeDrawable);
            this.a.setAlpha((int) (this.e.e * 255.0f));
            invalidate();
        }
        this.d.setTextColor(qo2.o(svb.w0(svb.Ll, nvbVar), yt7.F3));
    }

    @Override // wa4
    public final void J(float f, int i) {
    }
}
