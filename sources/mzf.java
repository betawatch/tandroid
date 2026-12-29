// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class mzf extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final ule a;
    public final al9 b;
    public final RectF c;
    public final RectF d;
    private final Path e;

    public mzf(Context context, ule uleVar) {
        super(context);
        al9 al9Var = new al9(this);
        this.b = al9Var;
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Path();
        setWillNotDraw(false);
        this.a = uleVar;
        int u0 = yle.u0(yle.Rl, uleVar);
        al9Var.B = u0;
        al9Var.A = u0;
        al9Var.z = u0;
        al9Var.x = yle.q1(0.1f, u0);
        al9Var.j = false;
        al9Var.i = false;
        al9Var.k();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.c;
        rectF.set(0.0f, 0.0f, width, height);
        al9 al9Var = this.b;
        float[] fArr = al9Var.e;
        float M = nm.M(10.0f);
        fArr[7] = M;
        fArr[6] = M;
        fArr[1] = M;
        fArr[0] = M;
        float[] fArr2 = al9Var.e;
        float M2 = nm.M(10.0f);
        fArr2[5] = M2;
        fArr2[4] = M2;
        fArr2[3] = M2;
        fArr2[2] = M2;
        this.e.rewind();
        this.e.addRoundRect(rectF, fArr2, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.e);
        this.b.e(canvas, rectF, 1.0f, false, false);
        float M3 = nm.M(3.0f);
        float height2 = getHeight();
        RectF rectF2 = this.d;
        rectF2.set(0.0f, 0.0f, M3, height2);
        al9Var.f(canvas, rectF2, 1.0f);
        canvas.restore();
    }

    public void setWebPage(d5d d5dVar) {
        removeAllViews();
        boolean z = d5dVar.photo != null;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        String str = d5dVar.site_name;
        ule uleVar = this.a;
        if (str != null) {
            TextView textView = new TextView(getContext());
            textView.setTypeface(nm.o());
            textView.setText(d5dVar.site_name);
            textView.setTextSize(1, 14.0f);
            ane.X(textView, yle.Rl, uleVar);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView, euh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (d5dVar.title != null) {
            TextView textView2 = new TextView(getContext());
            textView2.setTypeface(nm.o());
            textView2.setText(d5dVar.title);
            textView2.setTextSize(1, 14.0f);
            ane.X(textView2, yle.d5, uleVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView2, euh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (d5dVar.description != null) {
            TextView textView3 = new TextView(getContext());
            textView3.setText(d5dVar.description);
            textView3.setTextSize(1, 13.0f);
            ane.X(textView3, yle.d5, uleVar);
            textView3.setMaxLines(4);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView3, euh.o(-1, -2));
        }
        addView(linearLayout, euh.d(-1, -2.0f, 51, 0.0f, 0.0f, z ? 56.0f : 0.0f, 0.0f));
        if (z) {
            cg0 cg0Var = new cg0(getContext());
            cg0Var.setRoundRadius(nm.M(6.0f));
            int M = nm.M(6.0f);
            int i = yle.d5;
            ShapeDrawable Z = yle.Z(M, yle.q1(0.08f, yle.u0(i, uleVar)));
            wme K = ane.K(0.08f, i);
            cg0Var.setBackground(Z);
            ane.j(cg0Var, Z, K, null, uleVar);
            addView(cg0Var, euh.d(48, 48.0f, 53, 0.0f, 5.0f, 0.0f, 1.0f));
            TLRPC.PhotoSize y = pg4.y(d5dVar.photo.sizes, 40, false, null, false);
            cg0Var.h(1, 0L, au5.f(pg4.y(d5dVar.photo.sizes, nm.M(36.0f), false, y, true), d5dVar.photo), au5.f(y, d5dVar.photo), d5dVar, "48_48", "48_48_b", null);
        }
        setPadding(nm.M(10.0f), nm.M(2.0f), nm.M(7.0f), nm.M(6.0f));
    }
}
