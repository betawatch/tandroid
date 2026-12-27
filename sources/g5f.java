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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class g5f extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final krd a;
    public final ms9 b;
    public final RectF c;
    public final RectF d;
    private final Path e;

    public g5f(Context context, krd krdVar) {
        super(context);
        ms9 ms9Var = new ms9(this);
        this.b = ms9Var;
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Path();
        setWillNotDraw(false);
        this.a = krdVar;
        int u0 = ord.u0(ord.Rl, krdVar);
        ms9Var.B = u0;
        ms9Var.A = u0;
        ms9Var.z = u0;
        ms9Var.x = ord.q1(0.1f, u0);
        ms9Var.j = false;
        ms9Var.i = false;
        ms9Var.k();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.c;
        rectF.set(0.0f, 0.0f, width, height);
        ms9 ms9Var = this.b;
        float[] fArr = ms9Var.e;
        float M = an.M(10.0f);
        fArr[7] = M;
        fArr[6] = M;
        fArr[1] = M;
        fArr[0] = M;
        float[] fArr2 = ms9Var.e;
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
        ms9Var.f(canvas, rectF2, 1.0f);
        canvas.restore();
    }

    public void setWebPage(TLRPC.WebPage webPage) {
        removeAllViews();
        boolean z = webPage.photo != null;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        String str = webPage.site_name;
        krd krdVar = this.a;
        if (str != null) {
            TextView textView = new TextView(getContext());
            textView.setTypeface(an.o());
            textView.setText(webPage.site_name);
            textView.setTextSize(1, 14.0f);
            qsd.X(textView, ord.Rl, krdVar);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView, tzg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.title != null) {
            TextView textView2 = new TextView(getContext());
            textView2.setTypeface(an.o());
            textView2.setText(webPage.title);
            textView2.setTextSize(1, 14.0f);
            qsd.X(textView2, ord.d5, krdVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView2, tzg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.description != null) {
            TextView textView3 = new TextView(getContext());
            textView3.setText(webPage.description);
            textView3.setTextSize(1, 13.0f);
            qsd.X(textView3, ord.d5, krdVar);
            textView3.setMaxLines(4);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView3, tzg.o(-1, -2));
        }
        addView(linearLayout, tzg.d(-1, -2.0f, 51, 0.0f, 0.0f, z ? 56.0f : 0.0f, 0.0f));
        if (z) {
            vg0 vg0Var = new vg0(getContext());
            vg0Var.setRoundRadius(an.M(6.0f));
            int M = an.M(6.0f);
            int i = ord.d5;
            ShapeDrawable Z = ord.Z(M, ord.q1(0.08f, ord.u0(i, krdVar)));
            msd K = qsd.K(0.08f, i);
            vg0Var.setBackground(Z);
            qsd.j(vg0Var, Z, K, null, krdVar);
            addView(vg0Var, tzg.d(48, 48.0f, 53, 0.0f, 5.0f, 0.0f, 1.0f));
            TLRPC.PhotoSize y = hk4.y(webPage.photo.sizes, 40, false, null, false);
            vg0Var.h(1, 0L, oz5.f(hk4.y(webPage.photo.sizes, an.M(36.0f), false, y, true), webPage.photo), oz5.f(y, webPage.photo), webPage, "48_48", "48_48_b", null);
        }
        setPadding(an.M(10.0f), an.M(2.0f), an.M(7.0f), an.M(6.0f));
    }
}
