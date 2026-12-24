// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class nf2 extends FrameLayout implements h0c {
    public final k0c a;
    public final ImageView b;
    public final xxa c;
    public final xxa d;
    public final xxa e;
    public final mf2 f;
    public boolean h;
    public boolean n;

    public nf2(Context context, k0c k0cVar) {
        super(context);
        this.a = k0cVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, n6f.e(52, 46, 51));
        xxa xxaVar = new xxa(context);
        this.c = xxaVar;
        xxaVar.setTextSize(14);
        xxaVar.setTypeface(bm.o());
        addView(xxaVar, n6f.d(-1, 18.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        xxa xxaVar2 = new xxa(context);
        this.d = xxaVar2;
        xxaVar2.setTextSize(14);
        xw7.i(xxaVar2);
        addView(xxaVar2, n6f.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        xxa xxaVar3 = new xxa(context);
        this.e = xxaVar3;
        xxaVar3.setTextSize(14);
        xxaVar3.l(wi6.M0(2131743749, null), false);
        xxaVar3.setAlpha(0.0f);
        addView(xxaVar3, n6f.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        mf2 mf2Var = new mf2(this, context, new d1b());
        this.f = mf2Var;
        mf2Var.setRoundRadius(bm.M(6.0f));
        addView(mf2Var, n6f.d(34, 34.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        updateColors();
    }

    private int getObjectTextColor() {
        k0c k0cVar = this.a;
        if (!p0c.g1(k0cVar) || (k0cVar == null ? !p0c.I.o() : !k0cVar.a())) {
            return p0c.u0(p0c.Gl, k0cVar);
        }
        int u0 = p0c.u0(p0c.A6, k0cVar);
        int u02 = p0c.u0(p0c.Ge, k0cVar);
        int p = fp2.p(p0c.u0(p0c.De, k0cVar), xw7.d4);
        double h = fp2.h(p);
        double h2 = fp2.h(u0) - h;
        return p0c.p1(Math.min(1.0f, Math.max(h2 > 0.01d ? (float) Math.max(0.0d, Math.min(1.0d, (fp2.h(fp2.l(u02, p)) - h) / h2)) : 0.4f, 0.3f) * 1.4f), u0);
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.ef));
        hashSet.add(Integer.valueOf(p0c.gf));
        hashSet.add(Integer.valueOf(p0c.Gl));
        hashSet.add(Integer.valueOf(p0c.Rc));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.n) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // h0c
    public final void updateColors() {
        k0c k0cVar = this.a;
        boolean g1 = p0c.g1(k0cVar);
        xxa xxaVar = this.c;
        ImageView imageView = this.b;
        if (!g1 || (k0cVar == null ? !p0c.I.o() : !k0cVar.a())) {
            imageView.setColorFilter(new PorterDuffColorFilter(p0c.u0(p0c.ef, k0cVar), PorterDuff.Mode.MULTIPLY));
            xxaVar.setTextColor(p0c.u0(p0c.gf, k0cVar));
        } else {
            int u0 = p0c.u0(p0c.Je, k0cVar) | (-16777216);
            imageView.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            xxaVar.setTextColor(fp2.f(0.28f, u0, -1));
        }
        int objectTextColor = getObjectTextColor();
        xxa xxaVar2 = this.d;
        xxaVar2.setTextColor(objectTextColor);
        xxaVar2.setLinkTextColor(p0c.u0(p0c.Rc, k0cVar));
        this.e.setTextColor(objectTextColor);
    }
}
