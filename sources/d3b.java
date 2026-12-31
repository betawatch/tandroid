// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class d3b extends View implements tue {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final un h;
    public float n;
    public c3b r;
    public yjf s;
    public final /* synthetic */ e3b w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3b(e3b e3bVar, Context context, boolean z) {
        super(context);
        this.w = e3bVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new un(this, 0L, 320L, t43.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(pm.M(3.0f));
        paint.setColor(ave.u0(ave.b5, e3bVar.k1));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList = this.d;
        this.n = this.h.f(false, arrayList.size());
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i >= arrayList2.size()) {
                break;
            }
            ((c3b) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((c3b) arrayList.get(i2)).a(canvas);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                return;
            }
            ((c3b) arrayList.get(i)).k.H();
            i++;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                return;
            }
            ((c3b) arrayList.get(i)).k.J();
            i++;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        c3b c3bVar;
        yjf yjfVar;
        if (motionEvent.getAction() == 0) {
            c3b c3bVar2 = this.r;
            if (c3bVar2 != null) {
                c3bVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                }
                if (((c3b) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (c3b) arrayList.get(i);
                    break;
                }
                i++;
            }
            c3b c3bVar3 = this.r;
            if (c3bVar3 != null) {
                c3bVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (c3bVar = this.r) != null && !c3bVar.p && c3bVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (yjfVar = this.s) != null) {
                yjfVar.a(Long.valueOf(this.r.j));
            }
            c3b c3bVar4 = this.r;
            if (c3bVar4 != null) {
                c3bVar4.q.c(false);
            }
            this.r = null;
        }
        return this.r != null;
    }

    public void setMyPrivacy(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                return;
            }
            c3b c3bVar = (c3b) arrayList.get(i);
            if (c3bVar.i) {
                c3bVar.b(j);
                return;
            }
            i++;
        }
    }

    public void setOnSenderClickListener(yjf yjfVar) {
        this.s = yjfVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [un] */
    /* JADX WARN: Type inference failed for: r11v4, types: [un] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.graphics.Typeface] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [c3b] */
    /* JADX WARN: Type inference failed for: r9v6, types: [c3b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7, types: [c3b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v9, types: [c3b] */
    public void setSenders(ArrayList<z2b> arrayList) {
        ArrayList arrayList2;
        fn2[] fn2VarArr;
        ?? r7;
        ?? r8;
        ?? r9;
        ?? r2;
        String s;
        ArrayList<z2b> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            fn2VarArr = null;
            z2b z2bVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            c3b c3bVar = (c3b) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                z2b z2bVar2 = arrayList3.get(i2);
                boolean z = z2bVar2.b;
                if ((z && c3bVar.i) || (!c3bVar.i && !z && z2bVar2.c == c3bVar.j)) {
                    z2bVar = arrayList3.get(i2);
                    break;
                }
            }
            if (z2bVar == null) {
                c3bVar.k.J();
                arrayList2.remove(i);
                i--;
                c3bVar.a = -1;
                r7.add(c3bVar);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            z2b z2bVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                c3b c3bVar2 = (c3b) arrayList2.get(i4);
                if (!c3bVar2.i) {
                    if (!z2bVar3.b && c3bVar2.j == z2bVar3.c) {
                        r9 = (c3b) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (z2bVar3.b) {
                        r9 = (c3b) arrayList2.get(i4);
                        break;
                    }
                }
            }
            r9 = fn2VarArr;
            if (r9 == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    c3b c3bVar3 = (c3b) r7.get(i5);
                    if (!c3bVar3.i) {
                        if (!z2bVar3.b && c3bVar3.j == z2bVar3.c) {
                            r9 = (c3b) r7.get(i5);
                            break;
                        }
                    } else {
                        if (z2bVar3.b) {
                            r9 = (c3b) r7.get(i5);
                            break;
                        }
                    }
                }
                if (r9 != null) {
                    r7.remove(r9);
                    r9.k.H();
                    arrayList2.add(r9);
                }
            }
            if (r9 == null) {
                r9 = new c3b(this, z2bVar3.b, z2bVar3.c);
                r9.d.f(r8, 0.0f);
                arrayList2.add(r9);
                r9.c.f(r8, (arrayList3.size() - r8) - i3);
            }
            d3b d3bVar = r9.w;
            e3b e3bVar = d3bVar.w;
            r9.a = (arrayList3.size() - r8) - i3;
            long j = z2bVar3.d;
            Paint paint = r9.h;
            r9.o = new ore(n2b.d1("⭐️".concat(rf6.E(j, ',')), 0.85f, fn2VarArr), 12.0f, pm.r1("fonts/num.otf"));
            boolean z2 = d3bVar.c;
            int i6 = e3bVar.l1;
            if (z2) {
                int i7 = (int) j;
                r9.f = new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(16.0f), new int[]{pj5.b(i6, i7, 4), pj5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                r9.r = en2.f(0.5f, pj5.b(i6, i7, 4), pj5.b(i6, i7, 3));
                paint.setShader(r9.f);
            } else {
                paint.setShader(null);
                r9.r = -1002750;
                paint.setColor(-1002750);
            }
            Drawable drawable = r9.s;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(r9.r, PorterDuff.Mode.SRC_IN));
            }
            if (this.c) {
                int i8 = i3 + 1;
                r9.v = i8;
                r9.u = new ore(String.valueOf(i8), 10.0f, pm.r1("fonts/num.otf"));
                if (i8 > 0 && r9.s == null) {
                    Drawable mutate = d3bVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown).mutate();
                    r9.s = mutate;
                    int i9 = r9.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = d3bVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown_outline).mutate();
                    r9.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(ave.u0(ave.b5, e3bVar.k1), mode));
                }
            }
            if (z2bVar3.b) {
                r9.b(this.w.x1);
            } else {
                boolean z3 = z2bVar3.a;
                if (!r9.i && r9.p != z3) {
                    r9.p = z3;
                    if (z3) {
                        r2 = null;
                        s = rf6.M0(2131744466, null);
                    } else {
                        r2 = null;
                        s = nth.s(r9.j);
                    }
                    r9.n = new ore(s, 12.0f, r2);
                    d3bVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    fn2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            fn2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override // tue
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int u0 = ave.u0(ave.b5, this.w.k1);
            this.f.setColor(u0);
            if (this.a == null || u0 != this.b) {
                this.b = u0;
                this.a = new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                c3b c3bVar = (c3b) arrayList.get(i);
                if (c3bVar != null && (drawable = c3bVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        c3bVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
