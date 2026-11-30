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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class f68 extends FrameLayout {
    public int E;
    public int F;
    public o58 G;
    public jl0 H;
    public jl0 I;
    public boolean J;
    private Path K;
    public int L;
    public final fu a;
    public final a66 b;
    public final jr c;
    public int d;
    public final lm e;
    public final ArrayList f;
    public r58 h;
    public final RectF n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public final Paint x;
    public int y;

    public f68(Context context, kqb kqbVar) {
        super(context);
        this.f = new ArrayList();
        this.n = new RectF();
        this.r = new RectF();
        this.s = new RectF();
        this.w = new Paint(1);
        this.x = new Paint(1);
        this.K = new Path();
        this.L = TLObject.FLAG_31;
        fu fuVar = new fu(this, context, kqbVar, (byte) 27);
        this.a = fuVar;
        fuVar.setClipToPadding(false);
        fuVar.setClipChildren(false);
        fuVar.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        fuVar.setOverScrollMode(2);
        fuVar.setHorizontalScrollBarEnabled(false);
        fuVar.setItemAnimator(null);
        a66 a66Var = new a66(0, false);
        this.b = a66Var;
        fuVar.setLayoutManager(a66Var);
        jr jrVar = new jr(this, (byte) 6);
        this.c = jrVar;
        fuVar.setAdapter(jrVar);
        fuVar.setOnItemClickListener(new wh4(this, (byte) 17));
        addView(fuVar, que.e(-1, -1, ep7.D1));
        setHorizontalScrollBarEnabled(false);
        setClipToPadding(false);
        setClipChildren(false);
        this.e = new lm(fuVar, 0L, 320L, t43.h);
    }

    public final void a(int i, boolean z) {
        int i2 = this.d;
        this.d = i;
        if (!z) {
            this.e.e(true, i);
        }
        b(i2);
        if (i != i2) {
            b(i);
        }
        ArrayList arrayList = this.f;
        boolean isEmpty = arrayList.isEmpty();
        fu fuVar = this.a;
        if (!isEmpty) {
            int j = Utilities.j(i, arrayList.size() - 1, 0);
            if (z) {
                fuVar.B0(j);
            } else {
                fuVar.y0(j);
            }
        }
        fuVar.invalidate();
    }

    public final void b(int i) {
        View m = this.b.m(i);
        if (m instanceof TextView) {
            ((TextView) m).setTextColor(i == this.d ? this.F : this.E);
            m.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        lr3.g(this.H, 0, 0, getWidth(), getHeight());
        lr3.g(this.I, 0, 0, getWidth(), getHeight());
        (this.J ? this.I : this.H).draw(canvas);
        canvas.save();
        canvas.clipPath(this.K);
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
        int M = gl.M(3.0f);
        this.K.rewind();
        float f = M;
        this.K.addRoundRect(f, f, i - M, i2 - M, gl.M(18.0f) - M, gl.M(18.0f) - M, Path.Direction.CW);
    }
}
