// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jh2 extends FrameLayout implements ypd {
    public final bqd a;
    public final ImageView b;
    public final j4b c;
    public final j4b d;
    public final j4b e;
    public final ih2 f;
    public boolean h;
    public boolean n;

    public jh2(Context context, bqd bqdVar) {
        super(context);
        this.a = bqdVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, hyg.e(52, 46, 51));
        j4b j4bVar = new j4b(context);
        this.c = j4bVar;
        j4bVar.setTextSize(14);
        j4bVar.setTypeface(an.o());
        addView(j4bVar, hyg.d(-1, 18.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        j4b j4bVar2 = new j4b(context);
        this.d = j4bVar2;
        j4bVar2.setTextSize(14);
        q28.i(j4bVar2);
        addView(j4bVar2, hyg.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        j4b j4bVar3 = new j4b(context);
        this.e = j4bVar3;
        j4bVar3.setTextSize(14);
        j4bVar3.l(oo6.M0(2131743721, null), false);
        j4bVar3.setAlpha(0.0f);
        addView(j4bVar3, hyg.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        ih2 ih2Var = new ih2(this, context, new s7b());
        this.f = ih2Var;
        ih2Var.setRoundRadius(an.M(6.0f));
        addView(ih2Var, hyg.d(34, 34.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        updateColors();
    }

    private int getObjectTextColor() {
        bqd bqdVar = this.a;
        if (!fqd.h1(bqdVar) || (bqdVar == null ? !fqd.I.o() : !bqdVar.a())) {
            return fqd.u0(fqd.Gl, bqdVar);
        }
        int u0 = fqd.u0(fqd.A6, bqdVar);
        int u02 = fqd.u0(fqd.Ge, bqdVar);
        int p = fr2.p(fqd.u0(fqd.De, bqdVar), q28.d4);
        double h = fr2.h(p);
        double h2 = fr2.h(u0) - h;
        return fqd.q1(Math.min(1.0f, Math.max(h2 > 0.01d ? (float) Math.max(0.0d, Math.min(1.0d, (fr2.h(fr2.l(u02, p)) - h) / h2)) : 0.4f, 0.3f) * 1.4f), u0);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.ef));
        hashSet.add(Integer.valueOf(fqd.gf));
        hashSet.add(Integer.valueOf(fqd.Gl));
        hashSet.add(Integer.valueOf(fqd.Rc));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.n) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // ypd
    public final void updateColors() {
        bqd bqdVar = this.a;
        boolean h1 = fqd.h1(bqdVar);
        j4b j4bVar = this.c;
        ImageView imageView = this.b;
        if (!h1 || (bqdVar == null ? !fqd.I.o() : !bqdVar.a())) {
            imageView.setColorFilter(new PorterDuffColorFilter(fqd.u0(fqd.ef, bqdVar), PorterDuff.Mode.MULTIPLY));
            j4bVar.setTextColor(fqd.u0(fqd.gf, bqdVar));
        } else {
            int u0 = fqd.u0(fqd.Je, bqdVar) | (-16777216);
            imageView.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            j4bVar.setTextColor(fr2.f(0.28f, u0, -1));
        }
        int objectTextColor = getObjectTextColor();
        j4b j4bVar2 = this.d;
        j4bVar2.setTextColor(objectTextColor);
        j4bVar2.setLinkTextColor(fqd.u0(fqd.Rc, bqdVar));
        this.e.setTextColor(objectTextColor);
    }
}
