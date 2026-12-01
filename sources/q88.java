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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class q88 extends FrameLayout {
    public int E;
    public int F;
    public z78 G;
    public ul0 H;
    public ul0 I;
    public boolean J;
    private Path K;
    public int L;
    public final eu a;
    public final a86 b;
    public final ir c;
    public int d;
    public final lm e;
    public final ArrayList f;
    public c88 h;
    public final RectF n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public final Paint x;
    public int y;

    public q88(Context context, atb atbVar) {
        super(context);
        this.f = new ArrayList();
        this.n = new RectF();
        this.r = new RectF();
        this.s = new RectF();
        this.w = new Paint(1);
        this.x = new Paint(1);
        this.K = new Path();
        this.L = TLObject.FLAG_31;
        eu euVar = new eu(this, context, atbVar, (byte) 27);
        this.a = euVar;
        euVar.setClipToPadding(false);
        euVar.setClipChildren(false);
        euVar.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        euVar.setOverScrollMode(2);
        euVar.setHorizontalScrollBarEnabled(false);
        euVar.setItemAnimator(null);
        a86 a86Var = new a86(0, false);
        this.b = a86Var;
        euVar.setLayoutManager(a86Var);
        ir irVar = new ir(this, (byte) 6);
        this.c = irVar;
        euVar.setAdapter(irVar);
        euVar.setOnItemClickListener(new aj4(this, (byte) 17));
        addView(euVar, vxe.e(-1, -1, or7.D1));
        setHorizontalScrollBarEnabled(false);
        setClipToPadding(false);
        setClipChildren(false);
        this.e = new lm(euVar, 0L, 320L, q53.h);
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
        eu euVar = this.a;
        if (!isEmpty) {
            int j = Utilities.j(i, arrayList.size() - 1, 0);
            if (z) {
                euVar.C0(j);
            } else {
                euVar.z0(j);
            }
        }
        euVar.invalidate();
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
        is3.g(this.H, 0, 0, getWidth(), getHeight());
        is3.g(this.I, 0, 0, getWidth(), getHeight());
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
