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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class q4d extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final stb a;
    public final kg9 b;
    public final RectF c;
    public final RectF d;
    private final Path e;

    public q4d(Context context, stb stbVar) {
        super(context);
        kg9 kg9Var = new kg9(this);
        this.b = kg9Var;
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Path();
        setWillNotDraw(false);
        this.a = stbVar;
        int v0 = wtb.v0(wtb.Zl, stbVar);
        kg9Var.B = v0;
        kg9Var.A = v0;
        kg9Var.z = v0;
        kg9Var.x = wtb.p1(0.1f, v0);
        kg9Var.j = false;
        kg9Var.i = false;
        kg9Var.k();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.c;
        rectF.set(0.0f, 0.0f, width, height);
        kg9 kg9Var = this.b;
        float[] fArr = kg9Var.e;
        float M = pl.M(10.0f);
        fArr[7] = M;
        fArr[6] = M;
        fArr[1] = M;
        fArr[0] = M;
        float[] fArr2 = kg9Var.e;
        float M2 = pl.M(10.0f);
        fArr2[5] = M2;
        fArr2[4] = M2;
        fArr2[3] = M2;
        fArr2[2] = M2;
        this.e.rewind();
        this.e.addRoundRect(rectF, fArr2, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.e);
        this.b.e(canvas, rectF, 1.0f, false, false);
        float M3 = pl.M(3.0f);
        float height2 = getHeight();
        RectF rectF2 = this.d;
        rectF2.set(0.0f, 0.0f, M3, height2);
        kg9Var.f(canvas, rectF2, 1.0f);
        canvas.restore();
    }

    public void setWebPage(TLRPC.WebPage webPage) {
        removeAllViews();
        boolean z = webPage.photo != null;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        String str = webPage.site_name;
        stb stbVar = this.a;
        if (str != null) {
            TextView textView = new TextView(getContext());
            textView.setTypeface(pl.o());
            textView.setText(webPage.site_name);
            textView.setTextSize(1, 14.0f);
            uub.X(textView, wtb.Zl, stbVar);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.title != null) {
            TextView textView2 = new TextView(getContext());
            textView2.setTypeface(pl.o());
            textView2.setText(webPage.title);
            textView2.setTextSize(1, 14.0f);
            uub.X(textView2, wtb.j5, stbVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView2, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.description != null) {
            TextView textView3 = new TextView(getContext());
            textView3.setText(webPage.description);
            textView3.setTextSize(1, 13.0f);
            uub.X(textView3, wtb.j5, stbVar);
            textView3.setMaxLines(4);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView3, sye.o(-1, -2));
        }
        addView(linearLayout, sye.d(-1, -2.0f, 51, 0.0f, 0.0f, z ? 56.0f : 0.0f, 0.0f));
        if (z) {
            bf0 bf0Var = new bf0(getContext());
            bf0Var.setRoundRadius(pl.M(6.0f));
            int M = pl.M(6.0f);
            int i = wtb.j5;
            ShapeDrawable b0 = wtb.b0(M, wtb.p1(0.08f, wtb.v0(i, stbVar)));
            qub K = uub.K(0.08f, i);
            bf0Var.setBackground(b0);
            uub.j(bf0Var, b0, K, null, stbVar);
            addView(bf0Var, sye.d(48, 48.0f, 53, 0.0f, 5.0f, 0.0f, 1.0f));
            TLRPC.PhotoSize x = qe4.x(webPage.photo.sizes, 40, false, null, false);
            bf0Var.i(1, 0L, er5.f(qe4.x(webPage.photo.sizes, pl.M(36.0f), false, x, true), webPage.photo), er5.f(x, webPage.photo), webPage, "48_48", "48_48_b", null);
        }
        setPadding(pl.M(10.0f), pl.M(2.0f), pl.M(7.0f), pl.M(6.0f));
    }
}
