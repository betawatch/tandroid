// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rx4 extends FrameLayout implements zf4, ypd {
    public ShapeDrawable a;
    public final bqd b;
    public final glb c;
    public final TextView d;
    public final bp0 e;

    public rx4(Context context, bqd bqdVar) {
        super(context);
        this.e = new bp0(0, this, c93.h, 380L, false);
        this.b = bqdVar;
        glb glbVar = new glb(bqdVar, context, false);
        this.c = glbVar;
        addView(glbVar, hyg.d(45, 45.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        addView(textView, hyg.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 5.0f));
        updateColors();
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            shapeDrawable.setAlpha((int) (f * 255.0f));
        }
        invalidate();
    }

    public final void a(boolean z, boolean z2) {
        if (z && this.a == null) {
            this.a = fqd.Z(an.M(10.0f), fr2.p(fqd.u0(fqd.Fl, this.b), 25));
        }
        bp0 bp0Var = this.e;
        if (bp0Var.f != z || z2) {
            bp0Var.a(z, z2);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.Fl));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            bp0 bp0Var = this.e;
            if (bp0Var.e > 0.0f) {
                shapeDrawable.setBounds(0, 0, getWidth(), getHeight());
                rx3.b(canvas, this.a, an.V1(0.9f, 1.0f, bp0Var.e));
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

    @Override // ypd
    public final void updateColors() {
        ShapeDrawable shapeDrawable = this.a;
        bqd bqdVar = this.b;
        if (shapeDrawable != null) {
            fqd.B1(fr2.p(fqd.u0(fqd.Fl, bqdVar), 25), shapeDrawable);
            this.a.setAlpha((int) (this.e.e * 255.0f));
            invalidate();
        }
        this.d.setTextColor(fr2.p(fqd.u0(fqd.Fl, bqdVar), q28.F3));
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
