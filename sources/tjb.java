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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class tjb extends View implements e8c {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final io h;
    public float n;
    public sjb r;
    public kyc s;
    public final /* synthetic */ ujb w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tjb(ujb ujbVar, Context context, boolean z) {
        super(context);
        this.w = ujbVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new io(this, 0L, 320L, m93.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(cn.M(3.0f));
        paint.setColor(l8c.u0(l8c.b5, ujbVar.k1));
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
            ((sjb) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((sjb) arrayList.get(i2)).a(canvas);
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
            ((sjb) arrayList.get(i)).k.H();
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
            ((sjb) arrayList.get(i)).k.J();
            i++;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        sjb sjbVar;
        kyc kycVar;
        if (motionEvent.getAction() == 0) {
            sjb sjbVar2 = this.r;
            if (sjbVar2 != null) {
                sjbVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                }
                if (((sjb) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (sjb) arrayList.get(i);
                    break;
                }
                i++;
            }
            sjb sjbVar3 = this.r;
            if (sjbVar3 != null) {
                sjbVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (sjbVar = this.r) != null && !sjbVar.p && sjbVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (kycVar = this.s) != null) {
                kycVar.a(Long.valueOf(this.r.j));
            }
            sjb sjbVar4 = this.r;
            if (sjbVar4 != null) {
                sjbVar4.q.c(false);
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
            sjb sjbVar = (sjb) arrayList.get(i);
            if (sjbVar.i) {
                sjbVar.b(j);
                return;
            }
            i++;
        }
    }

    public void setOnSenderClickListener(kyc kycVar) {
        this.s = kycVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [io] */
    /* JADX WARN: Type inference failed for: r11v4, types: [io] */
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
    /* JADX WARN: Type inference failed for: r9v5, types: [sjb] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object, sjb] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object, sjb] */
    /* JADX WARN: Type inference failed for: r9v9, types: [sjb] */
    public void setSenders(ArrayList<pjb> arrayList) {
        ArrayList arrayList2;
        pr2[] pr2VarArr;
        ?? r7;
        ?? r8;
        ?? r9;
        ?? r2;
        String s;
        ArrayList<pjb> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            pr2VarArr = null;
            pjb pjbVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            sjb sjbVar = (sjb) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                pjb pjbVar2 = arrayList3.get(i2);
                boolean z = pjbVar2.b;
                if ((z && sjbVar.i) || (!sjbVar.i && !z && pjbVar2.c == sjbVar.j)) {
                    pjbVar = arrayList3.get(i2);
                    break;
                }
            }
            if (pjbVar == null) {
                sjbVar.k.J();
                arrayList2.remove(i);
                i--;
                sjbVar.a = -1;
                r7.add(sjbVar);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            pjb pjbVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                sjb sjbVar2 = (sjb) arrayList2.get(i4);
                if (!sjbVar2.i) {
                    if (!pjbVar3.b && sjbVar2.j == pjbVar3.c) {
                        r9 = (sjb) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (pjbVar3.b) {
                        r9 = (sjb) arrayList2.get(i4);
                        break;
                    }
                }
            }
            r9 = pr2VarArr;
            if (r9 == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    sjb sjbVar3 = (sjb) r7.get(i5);
                    if (!sjbVar3.i) {
                        if (!pjbVar3.b && sjbVar3.j == pjbVar3.c) {
                            r9 = (sjb) r7.get(i5);
                            break;
                        }
                    } else {
                        if (pjbVar3.b) {
                            r9 = (sjb) r7.get(i5);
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
                r9 = new sjb(this, pjbVar3.b, pjbVar3.c);
                r9.d.f(r8, 0.0f);
                arrayList2.add(r9);
                r9.c.f(r8, (arrayList3.size() - r8) - i3);
            }
            tjb tjbVar = r9.w;
            ujb ujbVar = tjbVar.w;
            r9.a = (arrayList3.size() - r8) - i3;
            long j = pjbVar3.d;
            Paint paint = r9.h;
            r9.o = new z4c(djb.c1("⭐️".concat(xo6.E(j, ',')), 0.85f, pr2VarArr), 12.0f, cn.r1("fonts/num.otf"));
            boolean z2 = tjbVar.c;
            int i6 = ujbVar.l1;
            if (z2) {
                int i7 = (int) j;
                r9.f = new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(16.0f), new int[]{ps5.b(i6, i7, 4), ps5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                r9.r = or2.f(0.5f, ps5.b(i6, i7, 4), ps5.b(i6, i7, 3));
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
                r9.u = new z4c(String.valueOf(i8), 10.0f, cn.r1("fonts/num.otf"));
                if (i8 > 0 && r9.s == null) {
                    Drawable mutate = tjbVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown).mutate();
                    r9.s = mutate;
                    int i9 = r9.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = tjbVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown_outline).mutate();
                    r9.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(l8c.u0(l8c.b5, ujbVar.k1), mode));
                }
            }
            if (pjbVar3.b) {
                r9.b(this.w.x1);
            } else {
                boolean z3 = pjbVar3.a;
                if (!r9.i && r9.p != z3) {
                    r9.p = z3;
                    if (z3) {
                        r2 = null;
                        s = xo6.M0(2131744498, null);
                    } else {
                        r2 = null;
                        s = km3.s(r9.j);
                    }
                    r9.n = new z4c(s, 12.0f, r2);
                    tjbVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    pr2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            pr2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override // e8c
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int u0 = l8c.u0(l8c.b5, this.w.k1);
            this.f.setColor(u0);
            if (this.a == null || u0 != this.b) {
                this.b = u0;
                this.a = new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                sjb sjbVar = (sjb) arrayList.get(i);
                if (sjbVar != null && (drawable = sjbVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        sjbVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
