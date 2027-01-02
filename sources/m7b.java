// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class m7b extends i6b {
    public final a69 M;
    public final l7b N;
    public final x49 O;
    public final ImageReceiver P;
    public final un Q;
    public final wo R;
    public boolean S;

    public m7b(Context context, k6b k6bVar, w8c w8cVar, pw3 pw3Var) {
        super(context, k6bVar, w8cVar);
        tfb tfbVar;
        ArrayList arrayList;
        l7b l7bVar = new l7b(this);
        this.N = l7bVar;
        x49 x49Var = new x49(this);
        this.O = x49Var;
        this.P = new ImageReceiver(this);
        this.Q = new un(this);
        this.R = new wo(false, false, false);
        a69 e = a69.e(w8cVar.reaction);
        this.M = e;
        if (w8cVar.flipped) {
            l7bVar.b(true, false);
        }
        l7bVar.c(getScaleX());
        x49Var.e(e);
        pw3Var.getClass();
        String str = e.f;
        str = str == null ? n57.V(en.e(pw3Var.b, e.g)) : str;
        if (str != null && (arrayList = (ArrayList) pw3Var.e.get(str)) != null && !arrayList.isEmpty()) {
            int min = Math.min(1, arrayList.size());
            for (int i = 0; i < min; i++) {
                pw3Var.m((dsb) arrayList.get(i));
            }
        }
        if (this.M.f != null && (tfbVar = (tfb) ut6.e0(yhf.w0).r.get(this.M.f)) != null) {
            this.P.b0(vo5.b(tfbVar.center_icon), "40_40_lastreactframe", null, "webp", tfbVar, 1);
        }
        wo woVar = this.R;
        woVar.b = 17;
        woVar.x(pm.r1("fonts/rcondensedbold.ttf"));
        this.R.w(pm.M(18.0f));
        this.R.N = pm.q.x;
        if (w8cVar.dark) {
            this.N.a();
            this.R.u(-1);
        }
    }

    @Override // i6b
    public final void a(Canvas canvas) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        l7b l7bVar = this.N;
        l7bVar.setBounds(0, 0, measuredWidth, measuredHeight);
        l7bVar.draw(canvas);
        float measuredWidth2 = ((int) (getMeasuredWidth() * 0.61f)) / 2.0f;
        float centerX = l7bVar.getBounds().centerX() - measuredWidth2;
        float centerY = l7bVar.getBounds().centerY() - measuredWidth2;
        float centerX2 = l7bVar.getBounds().centerX() + measuredWidth2;
        float centerY2 = l7bVar.getBounds().centerY() + measuredWidth2;
        float height = (l7bVar.getBounds().height() * 0.427f) + l7bVar.getBounds().top;
        float f = height - measuredWidth2;
        float f2 = height + measuredWidth2;
        float f3 = this.Q.f(false, this.S ? 1.0f : 0.0f);
        Rect rect = pm.Q;
        rect.set((int) centerX, (int) pm.V1(centerY, f, f3), (int) centerX2, (int) pm.V1(centerY2, f2, f3));
        int i = l7bVar.a == 1 ? -1 : -16777216;
        x49 x49Var = this.O;
        x49Var.d(i);
        x49Var.c(rect);
        x49Var.a(canvas);
        float height2 = (l7bVar.getBounds().height() * 0.839f) + l7bVar.getBounds().top;
        wo woVar = this.R;
        woVar.setBounds(l7bVar.getBounds().left, (int) (height2 - pm.M(10.0f)), l7bVar.getBounds().right, (int) (pm.M(10.0f) + height2));
        canvas.save();
        canvas.scale(f3, f3, l7bVar.getBounds().centerX(), height2);
        woVar.draw(canvas);
        canvas.restore();
    }

    public final void c(c1d c1dVar, boolean z) {
        un unVar = this.Q;
        if (c1dVar != null) {
            for (int i = 0; i < c1dVar.reactions.size(); i++) {
                if (w7i.c(c1dVar.reactions.get(i).reaction, this.M)) {
                    boolean z2 = z && this.S;
                    this.S = c1dVar.reactions.get(i).count > 0;
                    this.R.t(pm.p0(c1dVar.reactions.get(i).count, 0), z2, true);
                    if (z) {
                        return;
                    }
                    unVar.f(true, this.S ? 1.0f : 0.0f);
                    return;
                }
            }
        }
        this.S = false;
        invalidate();
        if (z) {
            return;
        }
        unVar.f(true, this.S ? 1.0f : 0.0f);
    }

    public en getAnimatedEmojiDrawable() {
        return this.O.b;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.O.b(true);
        this.P.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.O.b(false);
        this.P.J();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.R.w(Math.min(pm.M(18.0f), getMeasuredHeight() * 0.156f));
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        if (getScaleX() != f) {
            this.N.c(f);
            super.setScaleX(f);
        }
    }
}
