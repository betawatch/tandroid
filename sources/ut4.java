// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ut4 extends FrameLayout implements lc4, rle {
    public ShapeDrawable a;
    public final ule b;
    public final qcb c;
    public final TextView d;
    public final fo0 e;

    public ut4(Context context, ule uleVar) {
        super(context);
        this.e = new fo0(0, this, i63.h, 380L, false);
        this.b = uleVar;
        qcb qcbVar = new qcb(uleVar, context, false);
        this.c = qcbVar;
        addView(qcbVar, euh.d(45, 45.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        addView(textView, euh.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 5.0f));
        updateColors();
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            shapeDrawable.setAlpha((int) (f * 255.0f));
        }
        invalidate();
    }

    public final void a(boolean z, boolean z2) {
        if (z && this.a == null) {
            this.a = yle.Z(nm.M(10.0f), so2.p(yle.u0(yle.Fl, this.b), 25));
        }
        fo0 fo0Var = this.e;
        if (fo0Var.f != z || z2) {
            fo0Var.a(z, z2);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.Fl));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            fo0 fo0Var = this.e;
            if (fo0Var.e > 0.0f) {
                shapeDrawable.setBounds(0, 0, getWidth(), getHeight());
                su3.b(canvas, this.a, nm.V1(0.9f, 1.0f, fo0Var.e));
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

    @Override // rle
    public final void updateColors() {
        ShapeDrawable shapeDrawable = this.a;
        ule uleVar = this.b;
        if (shapeDrawable != null) {
            yle.B1(so2.p(yle.u0(yle.Fl, uleVar), 25), shapeDrawable);
            this.a.setAlpha((int) (this.e.e * 255.0f));
            invalidate();
        }
        this.d.setTextColor(so2.p(yle.u0(yle.Fl, uleVar), ex7.F3));
    }

    @Override // lc4
    public final void V(float f, int i) {
    }
}
