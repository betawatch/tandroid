// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c78 extends FrameLayout {
    public int H;
    public int I;
    public p68 J;
    public zm0 K;
    public zm0 L;
    public boolean M;
    private Path N;
    public int O;
    public final b78 a;
    public final h66 b;
    public final xs c;
    public int d;
    public final un e;
    public final ArrayList f;
    public q68 h;
    public final RectF n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public final Paint x;
    public int y;

    public c78(Context context, ave aveVar) {
        super(context);
        this.f = new ArrayList();
        this.n = new RectF();
        this.r = new RectF();
        this.s = new RectF();
        this.w = new Paint(1);
        this.x = new Paint(1);
        this.N = new Path();
        this.O = TLObject.FLAG_31;
        b78 b78Var = new b78(this, context, aveVar, (byte) 0);
        this.a = b78Var;
        b78Var.setClipToPadding(false);
        b78Var.setClipChildren(false);
        b78Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        b78Var.setOverScrollMode(2);
        b78Var.setHorizontalScrollBarEnabled(false);
        b78Var.setItemAnimator(null);
        h66 h66Var = new h66(0, false);
        this.b = h66Var;
        b78Var.setLayoutManager(h66Var);
        xs xsVar = new xs(this, (byte) 7);
        this.c = xsVar;
        b78Var.setAdapter(xsVar);
        b78Var.setOnItemClickListener(new ah4(this, (byte) 19));
        addView(b78Var, f2i.e(-1, -1, jq7.D1));
        setHorizontalScrollBarEnabled(false);
        setClipToPadding(false);
        setClipChildren(false);
        this.e = new un(b78Var, 0L, 320L, q33.h);
    }

    public final void a(int i, boolean z) {
        int i2 = this.d;
        this.d = i;
        if (!z) {
            this.e.f(true, i);
        }
        b(i2);
        if (i != i2) {
            b(i);
        }
        ArrayList arrayList = this.f;
        boolean isEmpty = arrayList.isEmpty();
        b78 b78Var = this.a;
        if (!isEmpty) {
            int j = Utilities.j(i, arrayList.size() - 1, 0);
            if (z) {
                b78Var.E0(j);
            } else {
                b78Var.B0(j);
            }
        }
        b78Var.invalidate();
    }

    public final void b(int i) {
        View m = this.b.m(i);
        if (m instanceof TextView) {
            ((TextView) m).setTextColor(i == this.d ? this.I : this.H);
            m.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        sr3.g(this.K, 0, 0, getWidth(), getHeight());
        sr3.g(this.L, 0, 0, getWidth(), getHeight());
        (this.M ? this.L : this.K).draw(canvas);
        canvas.save();
        canvas.clipPath(this.N);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int M = pm.M(3.0f);
        this.N.rewind();
        float f = M;
        this.N.addRoundRect(f, f, i - M, i2 - M, pm.M(18.0f) - M, pm.M(18.0f) - M, Path.Direction.CW);
    }
}
