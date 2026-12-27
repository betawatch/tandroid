// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class sx4 extends FrameLayout implements ag4, hrd {
    public ShapeDrawable a;
    public final krd b;
    public final fmb c;
    public final TextView d;
    public final bp0 e;

    public sx4(Context context, krd krdVar) {
        super(context);
        this.e = new bp0(0, this, d93.h, 380L, false);
        this.b = krdVar;
        fmb fmbVar = new fmb(krdVar, context, false);
        this.c = fmbVar;
        addView(fmbVar, tzg.d(45, 45.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        addView(textView, tzg.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 5.0f));
        updateColors();
    }

    @Override // ag4
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            shapeDrawable.setAlpha((int) (f * 255.0f));
        }
        invalidate();
    }

    public final void a(boolean z, boolean z2) {
        if (z && this.a == null) {
            this.a = ord.Z(an.M(10.0f), gr2.p(ord.u0(ord.Fl, this.b), 25));
        }
        bp0 bp0Var = this.e;
        if (bp0Var.f != z || z2) {
            bp0Var.a(z, z2);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.Fl));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            bp0 bp0Var = this.e;
            if (bp0Var.e > 0.0f) {
                shapeDrawable.setBounds(0, 0, getWidth(), getHeight());
                sx3.b(canvas, this.a, an.V1(0.9f, 1.0f, bp0Var.e));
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

    @Override // hrd
    public final void updateColors() {
        ShapeDrawable shapeDrawable = this.a;
        krd krdVar = this.b;
        if (shapeDrawable != null) {
            ord.B1(gr2.p(ord.u0(ord.Fl, krdVar), 25), shapeDrawable);
            this.a.setAlpha((int) (this.e.e * 255.0f));
            invalidate();
        }
        this.d.setTextColor(gr2.p(ord.u0(ord.Fl, krdVar), e38.F3));
    }

    @Override // ag4
    public final void e0(float f, int i) {
    }
}
