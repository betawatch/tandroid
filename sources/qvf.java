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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qvf extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final wie a;
    public final ij9 b;
    public final RectF c;
    public final RectF d;
    private final Path e;

    public qvf(Context context, wie wieVar) {
        super(context);
        ij9 ij9Var = new ij9(this);
        this.b = ij9Var;
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Path();
        setWillNotDraw(false);
        this.a = wieVar;
        int u0 = aje.u0(aje.Rl, wieVar);
        ij9Var.B = u0;
        ij9Var.A = u0;
        ij9Var.z = u0;
        ij9Var.x = aje.q1(0.1f, u0);
        ij9Var.j = false;
        ij9Var.i = false;
        ij9Var.k();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.c;
        rectF.set(0.0f, 0.0f, width, height);
        ij9 ij9Var = this.b;
        float[] fArr = ij9Var.e;
        float M = nm.M(10.0f);
        fArr[7] = M;
        fArr[6] = M;
        fArr[1] = M;
        fArr[0] = M;
        float[] fArr2 = ij9Var.e;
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
        ij9Var.f(canvas, rectF2, 1.0f);
        canvas.restore();
    }

    public void setWebPage(j2d j2dVar) {
        removeAllViews();
        boolean z = j2dVar.photo != null;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        String str = j2dVar.site_name;
        wie wieVar = this.a;
        if (str != null) {
            TextView textView = new TextView(getContext());
            textView.setTypeface(nm.o());
            textView.setText(j2dVar.site_name);
            textView.setTextSize(1, 14.0f);
            cke.X(textView, aje.Rl, wieVar);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView, nqh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (j2dVar.title != null) {
            TextView textView2 = new TextView(getContext());
            textView2.setTypeface(nm.o());
            textView2.setText(j2dVar.title);
            textView2.setTextSize(1, 14.0f);
            cke.X(textView2, aje.d5, wieVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView2, nqh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (j2dVar.description != null) {
            TextView textView3 = new TextView(getContext());
            textView3.setText(j2dVar.description);
            textView3.setTextSize(1, 13.0f);
            cke.X(textView3, aje.d5, wieVar);
            textView3.setMaxLines(4);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView3, nqh.o(-1, -2));
        }
        addView(linearLayout, nqh.d(-1, -2.0f, 51, 0.0f, 0.0f, z ? 56.0f : 0.0f, 0.0f));
        if (z) {
            cg0 cg0Var = new cg0(getContext());
            cg0Var.setRoundRadius(nm.M(6.0f));
            int M = nm.M(6.0f);
            int i = aje.d5;
            ShapeDrawable Z = aje.Z(M, aje.q1(0.08f, aje.u0(i, wieVar)));
            yje K = cke.K(0.08f, i);
            cg0Var.setBackground(Z);
            cke.j(cg0Var, Z, K, null, wieVar);
            addView(cg0Var, nqh.d(48, 48.0f, 53, 0.0f, 5.0f, 0.0f, 1.0f));
            TLRPC.PhotoSize y = og4.y(j2dVar.photo.sizes, 40, false, null, false);
            cg0Var.h(1, 0L, yt5.f(og4.y(j2dVar.photo.sizes, nm.M(36.0f), false, y, true), j2dVar.photo), yt5.f(y, j2dVar.photo), j2dVar, "48_48", "48_48_b", null);
        }
        setPadding(nm.M(10.0f), nm.M(2.0f), nm.M(7.0f), nm.M(6.0f));
    }
}
