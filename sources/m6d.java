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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class m6d extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final nvb a;
    public final ai9 b;
    public final RectF c;
    public final RectF d;
    private final Path e;

    public m6d(Context context, nvb nvbVar) {
        super(context);
        ai9 ai9Var = new ai9(this);
        this.b = ai9Var;
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Path();
        setWillNotDraw(false);
        this.a = nvbVar;
        int w0 = svb.w0(svb.Xl, nvbVar);
        ai9Var.B = w0;
        ai9Var.A = w0;
        ai9Var.z = w0;
        ai9Var.x = svb.r1(0.1f, w0);
        ai9Var.j = false;
        ai9Var.i = false;
        ai9Var.k();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.c;
        rectF.set(0.0f, 0.0f, width, height);
        ai9 ai9Var = this.b;
        float[] fArr = ai9Var.e;
        float M = ul.M(10.0f);
        fArr[7] = M;
        fArr[6] = M;
        fArr[1] = M;
        fArr[0] = M;
        float[] fArr2 = ai9Var.e;
        float M2 = ul.M(10.0f);
        fArr2[5] = M2;
        fArr2[4] = M2;
        fArr2[3] = M2;
        fArr2[2] = M2;
        this.e.rewind();
        this.e.addRoundRect(rectF, fArr2, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.e);
        this.b.e(canvas, rectF, 1.0f, false, false);
        float M3 = ul.M(3.0f);
        float height2 = getHeight();
        RectF rectF2 = this.d;
        rectF2.set(0.0f, 0.0f, M3, height2);
        ai9Var.f(canvas, rectF2, 1.0f);
        canvas.restore();
    }

    public void setWebPage(TLRPC.WebPage webPage) {
        removeAllViews();
        boolean z = webPage.photo != null;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        String str = webPage.site_name;
        nvb nvbVar = this.a;
        if (str != null) {
            TextView textView = new TextView(getContext());
            textView.setTypeface(ul.o());
            textView.setText(webPage.site_name);
            textView.setTextSize(1, 14.0f);
            qwb.X(textView, svb.Xl, nvbVar);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView, n0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.title != null) {
            TextView textView2 = new TextView(getContext());
            textView2.setTypeface(ul.o());
            textView2.setText(webPage.title);
            textView2.setTextSize(1, 14.0f);
            qwb.X(textView2, svb.j5, nvbVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView2, n0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.description != null) {
            TextView textView3 = new TextView(getContext());
            textView3.setText(webPage.description);
            textView3.setTextSize(1, 13.0f);
            qwb.X(textView3, svb.j5, nvbVar);
            textView3.setMaxLines(4);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView3, n0f.o(-1, -2));
        }
        addView(linearLayout, n0f.d(-1, -2.0f, 51, 0.0f, 0.0f, z ? 56.0f : 0.0f, 0.0f));
        if (z) {
            gf0 gf0Var = new gf0(getContext());
            gf0Var.setRoundRadius(ul.M(6.0f));
            int M = ul.M(6.0f);
            int i = svb.j5;
            ShapeDrawable b0 = svb.b0(M, svb.r1(0.08f, svb.w0(i, nvbVar)));
            mwb K = qwb.K(0.08f, i);
            gf0Var.setBackground(b0);
            qwb.j(gf0Var, b0, K, null, nvbVar);
            addView(gf0Var, n0f.d(48, 48.0f, 53, 0.0f, 5.0f, 0.0f, 1.0f));
            TLRPC.PhotoSize x = df4.x(webPage.photo.sizes, 40, false, null, false);
            gf0Var.i(1, 0L, sr5.f(df4.x(webPage.photo.sizes, ul.M(36.0f), false, x, true), webPage.photo), sr5.f(x, webPage.photo), webPage, "48_48", "48_48_b", null);
        }
        setPadding(ul.M(10.0f), ul.M(2.0f), ul.M(7.0f), ul.M(6.0f));
    }
}
