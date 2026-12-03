// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class sr4 extends FrameLayout implements sa4, otb {
    public ShapeDrawable a;
    public final rtb b;
    public final q8b c;
    public final TextView d;
    public final cn0 e;

    public sr4(Context context, rtb rtbVar) {
        super(context);
        this.e = new cn0(0, this, j63.h, 380L, false);
        this.b = rtbVar;
        q8b q8bVar = new q8b(rtbVar, context, false);
        this.c = q8bVar;
        addView(q8bVar, sye.d(45, 45.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        addView(textView, sye.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 5.0f));
        updateColors();
    }

    @Override // sa4
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            shapeDrawable.setAlpha((int) (f * 255.0f));
        }
        invalidate();
    }

    public final void a(boolean z, boolean z2) {
        if (z && this.a == null) {
            this.a = wtb.b0(ol.M(10.0f), lo2.o(wtb.v0(wtb.Nl, this.b), 25));
        }
        cn0 cn0Var = this.e;
        if (cn0Var.f != z || z2) {
            cn0Var.a(z, z2);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Nl));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            cn0 cn0Var = this.e;
            if (cn0Var.e > 0.0f) {
                shapeDrawable.setBounds(0, 0, getWidth(), getHeight());
                ct3.b(canvas, this.a, ol.S1(0.9f, 1.0f, cn0Var.e));
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final boolean isSelected() {
        return this.e.f;
    }

    public void setPack(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.d.setText(tL_messages_stickerSet.set.short_name);
        this.c.d(!tL_messages_stickerSet.documents.isEmpty() ? tL_messages_stickerSet.documents.get(0) : null, null, null, null, false, false);
    }

    @Override // otb
    public final void updateColors() {
        ShapeDrawable shapeDrawable = this.a;
        rtb rtbVar = this.b;
        if (shapeDrawable != null) {
            wtb.A1(lo2.o(wtb.v0(wtb.Nl, rtbVar), 25), shapeDrawable);
            this.a.setAlpha((int) (this.e.e * 255.0f));
            invalidate();
        }
        this.d.setTextColor(lo2.o(wtb.v0(wtb.Nl, rtbVar), 229));
    }

    @Override // sa4
    public final void G(float f, int i) {
    }
}
