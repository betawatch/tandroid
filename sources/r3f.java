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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class r3f extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final bqd a;
    public final nr9 b;
    public final RectF c;
    public final RectF d;
    private final Path e;

    public r3f(Context context, bqd bqdVar) {
        super(context);
        nr9 nr9Var = new nr9(this);
        this.b = nr9Var;
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Path();
        setWillNotDraw(false);
        this.a = bqdVar;
        int u0 = fqd.u0(fqd.Rl, bqdVar);
        nr9Var.B = u0;
        nr9Var.A = u0;
        nr9Var.z = u0;
        nr9Var.x = fqd.q1(0.1f, u0);
        nr9Var.j = false;
        nr9Var.i = false;
        nr9Var.k();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.c;
        rectF.set(0.0f, 0.0f, width, height);
        nr9 nr9Var = this.b;
        float[] fArr = nr9Var.e;
        float M = an.M(10.0f);
        fArr[7] = M;
        fArr[6] = M;
        fArr[1] = M;
        fArr[0] = M;
        float[] fArr2 = nr9Var.e;
        float M2 = an.M(10.0f);
        fArr2[5] = M2;
        fArr2[4] = M2;
        fArr2[3] = M2;
        fArr2[2] = M2;
        this.e.rewind();
        this.e.addRoundRect(rectF, fArr2, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.e);
        this.b.e(canvas, rectF, 1.0f, false, false);
        float M3 = an.M(3.0f);
        float height2 = getHeight();
        RectF rectF2 = this.d;
        rectF2.set(0.0f, 0.0f, M3, height2);
        nr9Var.f(canvas, rectF2, 1.0f);
        canvas.restore();
    }

    public void setWebPage(TLRPC.WebPage webPage) {
        removeAllViews();
        boolean z = webPage.photo != null;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        String str = webPage.site_name;
        bqd bqdVar = this.a;
        if (str != null) {
            TextView textView = new TextView(getContext());
            textView.setTypeface(an.o());
            textView.setText(webPage.site_name);
            textView.setTextSize(1, 14.0f);
            hrd.X(textView, fqd.Rl, bqdVar);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView, hyg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.title != null) {
            TextView textView2 = new TextView(getContext());
            textView2.setTypeface(an.o());
            textView2.setText(webPage.title);
            textView2.setTextSize(1, 14.0f);
            hrd.X(textView2, fqd.d5, bqdVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView2, hyg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.description != null) {
            TextView textView3 = new TextView(getContext());
            textView3.setText(webPage.description);
            textView3.setTextSize(1, 13.0f);
            hrd.X(textView3, fqd.d5, bqdVar);
            textView3.setMaxLines(4);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView3, hyg.o(-1, -2));
        }
        addView(linearLayout, hyg.d(-1, -2.0f, 51, 0.0f, 0.0f, z ? 56.0f : 0.0f, 0.0f));
        if (z) {
            vg0 vg0Var = new vg0(getContext());
            vg0Var.setRoundRadius(an.M(6.0f));
            int M = an.M(6.0f);
            int i = fqd.d5;
            ShapeDrawable Z = fqd.Z(M, fqd.q1(0.08f, fqd.u0(i, bqdVar)));
            drd K = hrd.K(0.08f, i);
            vg0Var.setBackground(Z);
            hrd.j(vg0Var, Z, K, null, bqdVar);
            addView(vg0Var, hyg.d(48, 48.0f, 53, 0.0f, 5.0f, 0.0f, 1.0f));
            TLRPC.PhotoSize y = gk4.y(webPage.photo.sizes, 40, false, null, false);
            vg0Var.h(1, 0L, mz5.f(gk4.y(webPage.photo.sizes, an.M(36.0f), false, y, true), webPage.photo), mz5.f(y, webPage.photo), webPage, "48_48", "48_48_b", null);
        }
        setPadding(an.M(10.0f), an.M(2.0f), an.M(7.0f), an.M(6.0f));
    }
}
