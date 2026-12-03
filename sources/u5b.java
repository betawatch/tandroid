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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class u5b extends View implements otb {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final tm h;
    public float n;
    public t5b r;
    public pic s;
    public final /* synthetic */ v5b w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5b(v5b v5bVar, Context context, boolean z) {
        super(context);
        this.w = v5bVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new tm(this, 0L, 320L, j63.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(ol.M(3.0f));
        paint.setColor(wtb.v0(wtb.h5, v5bVar.h1));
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
            ((t5b) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((t5b) arrayList.get(i2)).a(canvas);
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
            ((t5b) arrayList.get(i)).k.I();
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
            ((t5b) arrayList.get(i)).k.K();
            i++;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        t5b t5bVar;
        pic picVar;
        if (motionEvent.getAction() == 0) {
            t5b t5bVar2 = this.r;
            if (t5bVar2 != null) {
                t5bVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                }
                if (((t5b) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (t5b) arrayList.get(i);
                    break;
                }
                i++;
            }
            t5b t5bVar3 = this.r;
            if (t5bVar3 != null) {
                t5bVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (t5bVar = this.r) != null && !t5bVar.p && t5bVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (picVar = this.s) != null) {
                picVar.a(Long.valueOf(this.r.j));
            }
            t5b t5bVar4 = this.r;
            if (t5bVar4 != null) {
                t5bVar4.q.c(false);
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
            t5b t5bVar = (t5b) arrayList.get(i);
            if (t5bVar.i) {
                t5bVar.b(j);
                return;
            }
            i++;
        }
    }

    public void setOnSenderClickListener(pic picVar) {
        this.s = picVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [tm] */
    /* JADX WARN: Type inference failed for: r11v4, types: [tm] */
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
    /* JADX WARN: Type inference failed for: r9v5, types: [t5b] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object, t5b] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object, t5b] */
    /* JADX WARN: Type inference failed for: r9v9, types: [t5b] */
    public void setSenders(ArrayList<q5b> arrayList) {
        ArrayList arrayList2;
        mo2[] mo2VarArr;
        ?? r7;
        ?? r8;
        ?? r9;
        ?? r2;
        String s;
        ArrayList<q5b> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            mo2VarArr = null;
            q5b q5bVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            t5b t5bVar = (t5b) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                q5b q5bVar2 = arrayList3.get(i2);
                boolean z = q5bVar2.b;
                if ((z && t5bVar.i) || (!t5bVar.i && !z && q5bVar2.c == t5bVar.j)) {
                    q5bVar = arrayList3.get(i2);
                    break;
                }
            }
            if (q5bVar == null) {
                t5bVar.k.K();
                arrayList2.remove(i);
                i--;
                t5bVar.a = -1;
                r7.add(t5bVar);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            q5b q5bVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                t5b t5bVar2 = (t5b) arrayList2.get(i4);
                if (!t5bVar2.i) {
                    if (!q5bVar3.b && t5bVar2.j == q5bVar3.c) {
                        r9 = (t5b) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (q5bVar3.b) {
                        r9 = (t5b) arrayList2.get(i4);
                        break;
                    }
                }
            }
            r9 = mo2VarArr;
            if (r9 == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    t5b t5bVar3 = (t5b) r7.get(i5);
                    if (!t5bVar3.i) {
                        if (!q5bVar3.b && t5bVar3.j == q5bVar3.c) {
                            r9 = (t5b) r7.get(i5);
                            break;
                        }
                    } else {
                        if (q5bVar3.b) {
                            r9 = (t5b) r7.get(i5);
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
                r9 = new t5b(this, q5bVar3.b, q5bVar3.c);
                r9.d.e(r8, 0.0f);
                arrayList2.add(r9);
                r9.c.e(r8, (arrayList3.size() - r8) - i3);
            }
            u5b u5bVar = r9.w;
            v5b v5bVar = u5bVar.w;
            r9.a = (arrayList3.size() - r8) - i3;
            long j = q5bVar3.d;
            Paint paint = r9.h;
            r9.o = new mqb(e5b.U0("⭐️".concat(of6.E(j, ',')), 0.85f, mo2VarArr), 12.0f, ol.o1("fonts/num.otf"));
            boolean z2 = u5bVar.c;
            int i6 = v5bVar.i1;
            if (z2) {
                int i7 = (int) j;
                r9.f = new LinearGradient(0.0f, 0.0f, 0.0f, ol.M(16.0f), new int[]{xj5.b(i6, i7, 4), xj5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                r9.r = lo2.f(0.5f, xj5.b(i6, i7, 4), xj5.b(i6, i7, 3));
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
                r9.u = new mqb(String.valueOf(i8), 10.0f, ol.o1("fonts/num.otf"));
                if (i8 > 0 && r9.s == null) {
                    Drawable mutate = u5bVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown).mutate();
                    r9.s = mutate;
                    int i9 = r9.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = u5bVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown_outline).mutate();
                    r9.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(wtb.v0(wtb.h5, v5bVar.h1), mode));
                }
            }
            if (q5bVar3.b) {
                r9.b(this.w.u1);
            } else {
                boolean z3 = q5bVar3.a;
                if (!r9.i && r9.p != z3) {
                    r9.p = z3;
                    if (z3) {
                        r2 = null;
                        s = of6.M0(2131744691, null);
                    } else {
                        r2 = null;
                        s = uh3.s(r9.j);
                    }
                    r9.n = new mqb(s, 12.0f, r2);
                    u5bVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    mo2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            mo2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override // otb
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int v0 = wtb.v0(wtb.h5, this.w.h1);
            this.f.setColor(v0);
            if (this.a == null || v0 != this.b) {
                this.b = v0;
                this.a = new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                t5b t5bVar = (t5b) arrayList.get(i);
                if (t5bVar != null && (drawable = t5bVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        t5bVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
