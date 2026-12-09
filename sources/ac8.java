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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ac8 extends FrameLayout {
    public int E;
    public int F;
    public jb8 G;
    public qm0 H;
    public qm0 I;
    public boolean J;
    private Path K;
    public int L;
    public final cv a;
    public final ra6 b;
    public final is c;
    public int d;
    public final gn e;
    public final ArrayList f;
    public mb8 h;
    public final RectF n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public final Paint x;
    public int y;

    public ac8(Context context, iwb iwbVar) {
        super(context);
        this.f = new ArrayList();
        this.n = new RectF();
        this.r = new RectF();
        this.s = new RectF();
        this.w = new Paint(1);
        this.x = new Paint(1);
        this.K = new Path();
        this.L = TLObject.FLAG_31;
        cv cvVar = new cv(this, context, iwbVar, (byte) 28);
        this.a = cvVar;
        cvVar.setClipToPadding(false);
        cvVar.setClipChildren(false);
        cvVar.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        cvVar.setOverScrollMode(2);
        cvVar.setHorizontalScrollBarEnabled(false);
        cvVar.setItemAnimator(null);
        ra6 ra6Var = new ra6(0, false);
        this.b = ra6Var;
        cvVar.setLayoutManager(ra6Var);
        is isVar = new is(this, (byte) 6);
        this.c = isVar;
        cvVar.setAdapter(isVar);
        cvVar.setOnItemClickListener(new lk4(this, (byte) 18));
        addView(cvVar, k1f.e(-1, -1, dv7.D1));
        setHorizontalScrollBarEnabled(false);
        setClipToPadding(false);
        setClipChildren(false);
        this.e = new gn(cvVar, 0L, 320L, t63.h);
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
        cv cvVar = this.a;
        if (!isEmpty) {
            int j = Utilities.j(i, arrayList.size() - 1, 0);
            if (z) {
                cvVar.C0(j);
            } else {
                cvVar.z0(j);
            }
        }
        cvVar.invalidate();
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
        mt3.g(this.H, 0, 0, getWidth(), getHeight());
        mt3.g(this.I, 0, 0, getWidth(), getHeight());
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
        int M = bm.M(3.0f);
        this.K.rewind();
        float f = M;
        this.K.addRoundRect(f, f, i - M, i2 - M, bm.M(18.0f) - M, bm.M(18.0f) - M, Path.Direction.CW);
    }
}
