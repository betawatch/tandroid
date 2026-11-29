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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class o68 extends FrameLayout {
    public int E;
    public int F;
    public x58 G;
    public jm0 H;
    public jm0 I;
    public boolean J;
    private Path K;
    public int L;
    public final fv a;
    public final v66 b;
    public final js c;
    public int d;
    public final mn e;
    public final ArrayList f;
    public a68 h;
    public final RectF n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public final Paint x;
    public int y;

    public o68(Context context, wqb wqbVar) {
        super(context);
        this.f = new ArrayList();
        this.n = new RectF();
        this.r = new RectF();
        this.s = new RectF();
        this.w = new Paint(1);
        this.x = new Paint(1);
        this.K = new Path();
        this.L = TLObject.FLAG_31;
        fv fvVar = new fv(this, context, wqbVar, (byte) 27);
        this.a = fvVar;
        fvVar.setClipToPadding(false);
        fvVar.setClipChildren(false);
        fvVar.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
        fvVar.setOverScrollMode(2);
        fvVar.setHorizontalScrollBarEnabled(false);
        fvVar.setItemAnimator(null);
        v66 v66Var = new v66(0, false);
        this.b = v66Var;
        fvVar.setLayoutManager(v66Var);
        js jsVar = new js(this, (byte) 6);
        this.c = jsVar;
        fvVar.setAdapter(jsVar);
        fvVar.setOnItemClickListener(new mh4(this, (byte) 18));
        addView(fvVar, dve.e(-1, -1, op7.D1));
        setHorizontalScrollBarEnabled(false);
        setClipToPadding(false);
        setClipChildren(false);
        this.e = new mn(fvVar, 0L, 320L, r53.h);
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
        fv fvVar = this.a;
        if (!isEmpty) {
            int j = Utilities.j(i, arrayList.size() - 1, 0);
            if (z) {
                fvVar.A0(j);
            } else {
                fvVar.x0(j);
            }
        }
        fvVar.invalidate();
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
        int L = hm.L(3.0f);
        this.K.rewind();
        float f = L;
        this.K.addRoundRect(f, f, i - L, i2 - L, hm.L(18.0f) - L, hm.L(18.0f) - L, Path.Direction.CW);
    }
}
