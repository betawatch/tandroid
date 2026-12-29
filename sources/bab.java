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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bab extends View implements rle {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final sn h;
    public float n;
    public aab r;
    public ubf s;
    public final /* synthetic */ cab w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bab(cab cabVar, Context context, boolean z) {
        super(context);
        this.w = cabVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new sn(this, 0L, 320L, i63.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(nm.M(3.0f));
        paint.setColor(yle.u0(yle.b5, cabVar.k1));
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
            ((aab) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((aab) arrayList.get(i2)).a(canvas);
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
            ((aab) arrayList.get(i)).k.H();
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
            ((aab) arrayList.get(i)).k.J();
            i++;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        aab aabVar;
        ubf ubfVar;
        if (motionEvent.getAction() == 0) {
            aab aabVar2 = this.r;
            if (aabVar2 != null) {
                aabVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                }
                if (((aab) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (aab) arrayList.get(i);
                    break;
                }
                i++;
            }
            aab aabVar3 = this.r;
            if (aabVar3 != null) {
                aabVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (aabVar = this.r) != null && !aabVar.p && aabVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (ubfVar = this.s) != null) {
                ubfVar.a(Long.valueOf(this.r.j));
            }
            aab aabVar4 = this.r;
            if (aabVar4 != null) {
                aabVar4.q.c(false);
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
            aab aabVar = (aab) arrayList.get(i);
            if (aabVar.i) {
                aabVar.b(j);
                return;
            }
            i++;
        }
    }

    public void setOnSenderClickListener(ubf ubfVar) {
        this.s = ubfVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [sn] */
    /* JADX WARN: Type inference failed for: r11v4, types: [sn] */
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
    /* JADX WARN: Type inference failed for: r9v5, types: [aab] */
    /* JADX WARN: Type inference failed for: r9v6, types: [aab, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7, types: [aab, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v9, types: [aab] */
    public void setSenders(ArrayList<x9b> arrayList) {
        ArrayList arrayList2;
        to2[] to2VarArr;
        ?? r7;
        ?? r8;
        ?? r9;
        ?? r2;
        String s;
        ArrayList<x9b> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            to2VarArr = null;
            x9b x9bVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            aab aabVar = (aab) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                x9b x9bVar2 = arrayList3.get(i2);
                boolean z = x9bVar2.b;
                if ((z && aabVar.i) || (!aabVar.i && !z && x9bVar2.c == aabVar.j)) {
                    x9bVar = arrayList3.get(i2);
                    break;
                }
            }
            if (x9bVar == null) {
                aabVar.k.J();
                arrayList2.remove(i);
                i--;
                aabVar.a = -1;
                r7.add(aabVar);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            x9b x9bVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                aab aabVar2 = (aab) arrayList2.get(i4);
                if (!aabVar2.i) {
                    if (!x9bVar3.b && aabVar2.j == x9bVar3.c) {
                        r9 = (aab) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (x9bVar3.b) {
                        r9 = (aab) arrayList2.get(i4);
                        break;
                    }
                }
            }
            r9 = to2VarArr;
            if (r9 == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    aab aabVar3 = (aab) r7.get(i5);
                    if (!aabVar3.i) {
                        if (!x9bVar3.b && aabVar3.j == x9bVar3.c) {
                            r9 = (aab) r7.get(i5);
                            break;
                        }
                    } else {
                        if (x9bVar3.b) {
                            r9 = (aab) r7.get(i5);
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
                r9 = new aab(this, x9bVar3.b, x9bVar3.c);
                r9.d.f(r8, 0.0f);
                arrayList2.add(r9);
                r9.c.f(r8, (arrayList3.size() - r8) - i3);
            }
            bab babVar = r9.w;
            cab cabVar = babVar.w;
            r9.a = (arrayList3.size() - r8) - i3;
            long j = x9bVar3.d;
            Paint paint = r9.h;
            r9.o = new mie(l9b.c1("⭐️".concat(fj6.E(j, ',')), 0.85f, to2VarArr), 12.0f, nm.r1("fonts/num.otf"));
            boolean z2 = babVar.c;
            int i6 = cabVar.l1;
            if (z2) {
                int i7 = (int) j;
                r9.f = new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(16.0f), new int[]{tm5.b(i6, i7, 4), tm5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                r9.r = so2.f(0.5f, tm5.b(i6, i7, 4), tm5.b(i6, i7, 3));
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
                r9.u = new mie(String.valueOf(i8), 10.0f, nm.r1("fonts/num.otf"));
                if (i8 > 0 && r9.s == null) {
                    Drawable mutate = babVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown).mutate();
                    r9.s = mutate;
                    int i9 = r9.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = babVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown_outline).mutate();
                    r9.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(yle.u0(yle.b5, cabVar.k1), mode));
                }
            }
            if (x9bVar3.b) {
                r9.b(this.w.x1);
            } else {
                boolean z3 = x9bVar3.a;
                if (!r9.i && r9.p != z3) {
                    r9.p = z3;
                    if (z3) {
                        r2 = null;
                        s = fj6.M0(2131744468, null);
                    } else {
                        r2 = null;
                        s = gj3.s(r9.j);
                    }
                    r9.n = new mie(s, 12.0f, r2);
                    babVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    to2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            to2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override // rle
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int u0 = yle.u0(yle.b5, this.w.k1);
            this.f.setColor(u0);
            if (this.a == null || u0 != this.b) {
                this.b = u0;
                this.a = new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                aab aabVar = (aab) arrayList.get(i);
                if (aabVar != null && (drawable = aabVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        aabVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
