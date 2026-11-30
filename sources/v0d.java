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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class v0d extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final kqb a;
    public final id9 b;
    public final RectF c;
    public final RectF d;
    private final Path e;

    public v0d(Context context, kqb kqbVar) {
        super(context);
        id9 id9Var = new id9(this);
        this.b = id9Var;
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Path();
        setWillNotDraw(false);
        this.a = kqbVar;
        int v0 = pqb.v0(pqb.Zl, kqbVar);
        id9Var.B = v0;
        id9Var.A = v0;
        id9Var.z = v0;
        id9Var.x = pqb.p1(0.1f, v0);
        id9Var.j = false;
        id9Var.i = false;
        id9Var.k();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.c;
        rectF.set(0.0f, 0.0f, width, height);
        id9 id9Var = this.b;
        float[] fArr = id9Var.e;
        float M = gl.M(10.0f);
        fArr[7] = M;
        fArr[6] = M;
        fArr[1] = M;
        fArr[0] = M;
        float[] fArr2 = id9Var.e;
        float M2 = gl.M(10.0f);
        fArr2[5] = M2;
        fArr2[4] = M2;
        fArr2[3] = M2;
        fArr2[2] = M2;
        this.e.rewind();
        this.e.addRoundRect(rectF, fArr2, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.e);
        this.b.e(canvas, rectF, 1.0f, false, false);
        float M3 = gl.M(3.0f);
        float height2 = getHeight();
        RectF rectF2 = this.d;
        rectF2.set(0.0f, 0.0f, M3, height2);
        id9Var.f(canvas, rectF2, 1.0f);
        canvas.restore();
    }

    public void setWebPage(TLRPC.WebPage webPage) {
        removeAllViews();
        boolean z = webPage.photo != null;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        String str = webPage.site_name;
        kqb kqbVar = this.a;
        if (str != null) {
            TextView textView = new TextView(getContext());
            textView.setTypeface(gl.o());
            textView.setText(webPage.site_name);
            textView.setTextSize(1, 14.0f);
            nrb.X(textView, pqb.Zl, kqbVar);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView, que.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.title != null) {
            TextView textView2 = new TextView(getContext());
            textView2.setTypeface(gl.o());
            textView2.setText(webPage.title);
            textView2.setTextSize(1, 14.0f);
            nrb.X(textView2, pqb.j5, kqbVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView2, que.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (webPage.description != null) {
            TextView textView3 = new TextView(getContext());
            textView3.setText(webPage.description);
            textView3.setTextSize(1, 13.0f);
            nrb.X(textView3, pqb.j5, kqbVar);
            textView3.setMaxLines(4);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView3, que.o(-1, -2));
        }
        addView(linearLayout, que.d(-1, -2.0f, 51, 0.0f, 0.0f, z ? 56.0f : 0.0f, 0.0f));
        if (z) {
            de0 de0Var = new de0(getContext());
            de0Var.setRoundRadius(gl.M(6.0f));
            int M = gl.M(6.0f);
            int i = pqb.j5;
            ShapeDrawable b0 = pqb.b0(M, pqb.p1(0.08f, pqb.v0(i, kqbVar)));
            jrb K = nrb.K(0.08f, i);
            de0Var.setBackground(b0);
            nrb.j(de0Var, b0, K, null, kqbVar);
            addView(de0Var, que.d(48, 48.0f, 53, 0.0f, 5.0f, 0.0f, 1.0f));
            TLRPC.PhotoSize x = tc4.x(webPage.photo.sizes, 40, false, null, false);
            de0Var.h(1, 0L, io5.f(tc4.x(webPage.photo.sizes, gl.M(36.0f), false, x, true), webPage.photo), io5.f(x, webPage.photo), webPage, "48_48", "48_48_b", null);
        }
        setPadding(gl.M(10.0f), gl.M(2.0f), gl.M(7.0f), gl.M(6.0f));
    }
}
