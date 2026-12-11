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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class j8b extends View implements bwb {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final fn h;
    public float n;
    public i8b r;
    public xkc s;
    public final /* synthetic */ k8b w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j8b(k8b k8bVar, Context context, boolean z) {
        super(context);
        this.w = k8bVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new fn(this, 0L, 320L, r63.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(am.M(3.0f));
        paint.setColor(jwb.w0(jwb.h5, k8bVar.h1));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList = this.d;
        this.n = this.h.e(false, arrayList.size());
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i >= arrayList2.size()) {
                break;
            }
            ((i8b) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((i8b) arrayList.get(i2)).a(canvas);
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
            ((i8b) arrayList.get(i)).k.I();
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
            ((i8b) arrayList.get(i)).k.K();
            i++;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        i8b i8bVar;
        xkc xkcVar;
        if (motionEvent.getAction() == 0) {
            i8b i8bVar2 = this.r;
            if (i8bVar2 != null) {
                i8bVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                }
                if (((i8b) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (i8b) arrayList.get(i);
                    break;
                }
                i++;
            }
            i8b i8bVar3 = this.r;
            if (i8bVar3 != null) {
                i8bVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (i8bVar = this.r) != null && !i8bVar.p && i8bVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (xkcVar = this.s) != null) {
                xkcVar.a(Long.valueOf(this.r.j));
            }
            i8b i8bVar4 = this.r;
            if (i8bVar4 != null) {
                i8bVar4.q.c(false);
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
            i8b i8bVar = (i8b) arrayList.get(i);
            if (i8bVar.i) {
                i8bVar.b(j);
                return;
            }
            i++;
        }
    }

    public void setOnSenderClickListener(xkc xkcVar) {
        this.s = xkcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [fn] */
    /* JADX WARN: Type inference failed for: r11v4, types: [fn] */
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
    /* JADX WARN: Type inference failed for: r9v5, types: [i8b] */
    /* JADX WARN: Type inference failed for: r9v6, types: [i8b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7, types: [i8b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v9, types: [i8b] */
    public void setSenders(ArrayList<f8b> arrayList) {
        ArrayList arrayList2;
        wo2[] wo2VarArr;
        ?? r7;
        ?? r8;
        ?? r9;
        ?? r2;
        String s;
        ArrayList<f8b> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            wo2VarArr = null;
            f8b f8bVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            i8b i8bVar = (i8b) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                f8b f8bVar2 = arrayList3.get(i2);
                boolean z = f8bVar2.b;
                if ((z && i8bVar.i) || (!i8bVar.i && !z && f8bVar2.c == i8bVar.j)) {
                    f8bVar = arrayList3.get(i2);
                    break;
                }
            }
            if (f8bVar == null) {
                i8bVar.k.K();
                arrayList2.remove(i);
                i--;
                i8bVar.a = -1;
                r7.add(i8bVar);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            f8b f8bVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                i8b i8bVar2 = (i8b) arrayList2.get(i4);
                if (!i8bVar2.i) {
                    if (!f8bVar3.b && i8bVar2.j == f8bVar3.c) {
                        r9 = (i8b) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (f8bVar3.b) {
                        r9 = (i8b) arrayList2.get(i4);
                        break;
                    }
                }
            }
            r9 = wo2VarArr;
            if (r9 == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    i8b i8bVar3 = (i8b) r7.get(i5);
                    if (!i8bVar3.i) {
                        if (!f8bVar3.b && i8bVar3.j == f8bVar3.c) {
                            r9 = (i8b) r7.get(i5);
                            break;
                        }
                    } else {
                        if (f8bVar3.b) {
                            r9 = (i8b) r7.get(i5);
                            break;
                        }
                    }
                }
                if (r9 != null) {
                    r7.remove(r9);
                    r9.k.I();
                    arrayList2.add(r9);
                }
            }
            if (r9 == null) {
                r9 = new i8b(this, f8bVar3.b, f8bVar3.c);
                r9.d.e(r8, 0.0f);
                arrayList2.add(r9);
                r9.c.e(r8, (arrayList3.size() - r8) - i3);
            }
            j8b j8bVar = r9.w;
            k8b k8bVar = j8bVar.w;
            r9.a = (arrayList3.size() - r8) - i3;
            long j = f8bVar3.d;
            Paint paint = r9.h;
            r9.o = new ysb(t7b.V0("⭐️".concat(jh6.E(j, ',')), 0.85f, wo2VarArr), 12.0f, am.q1("fonts/num.otf"));
            boolean z2 = j8bVar.c;
            int i6 = k8bVar.i1;
            if (z2) {
                int i7 = (int) j;
                r9.f = new LinearGradient(0.0f, 0.0f, 0.0f, am.M(16.0f), new int[]{ql5.b(i6, i7, 4), ql5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                r9.r = vo2.f(0.5f, ql5.b(i6, i7, 4), ql5.b(i6, i7, 3));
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
                r9.u = new ysb(String.valueOf(i8), 10.0f, am.q1("fonts/num.otf"));
                if (i8 > 0 && r9.s == null) {
                    Drawable mutate = j8bVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown).mutate();
                    r9.s = mutate;
                    int i9 = r9.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = j8bVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown_outline).mutate();
                    r9.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(jwb.w0(jwb.h5, k8bVar.h1), mode));
                }
            }
            if (f8bVar3.b) {
                r9.b(this.w.u1);
            } else {
                boolean z3 = f8bVar3.a;
                if (!r9.i && r9.p != z3) {
                    r9.p = z3;
                    if (z3) {
                        r2 = null;
                        s = jh6.M0(2131744624, null);
                    } else {
                        r2 = null;
                        s = fi3.s(r9.j);
                    }
                    r9.n = new ysb(s, 12.0f, r2);
                    j8bVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    wo2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            wo2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override // bwb
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int w0 = jwb.w0(jwb.h5, this.w.h1);
            this.f.setColor(w0);
            if (this.a == null || w0 != this.b) {
                this.b = w0;
                this.a = new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                i8b i8bVar = (i8b) arrayList.get(i);
                if (i8bVar != null && (drawable = i8bVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        i8bVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
