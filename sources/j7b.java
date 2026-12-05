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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class j7b extends View implements evb {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final um h;
    public float n;
    public i7b r;
    public fkc s;
    public final /* synthetic */ k7b w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j7b(k7b k7bVar, Context context, boolean z) {
        super(context);
        this.w = k7bVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new um(this, 0L, 320L, j63.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(pl.M(3.0f));
        paint.setColor(lvb.v0(lvb.h5, k7bVar.h1));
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
            ((i7b) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((i7b) arrayList.get(i2)).a(canvas);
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
            ((i7b) arrayList.get(i)).k.I();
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
            ((i7b) arrayList.get(i)).k.K();
            i++;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        i7b i7bVar;
        fkc fkcVar;
        if (motionEvent.getAction() == 0) {
            i7b i7bVar2 = this.r;
            if (i7bVar2 != null) {
                i7bVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                }
                if (((i7b) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (i7b) arrayList.get(i);
                    break;
                }
                i++;
            }
            i7b i7bVar3 = this.r;
            if (i7bVar3 != null) {
                i7bVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (i7bVar = this.r) != null && !i7bVar.p && i7bVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (fkcVar = this.s) != null) {
                fkcVar.a(Long.valueOf(this.r.j));
            }
            i7b i7bVar4 = this.r;
            if (i7bVar4 != null) {
                i7bVar4.q.c(false);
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
            i7b i7bVar = (i7b) arrayList.get(i);
            if (i7bVar.i) {
                i7bVar.b(j);
                return;
            }
            i++;
        }
    }

    public void setOnSenderClickListener(fkc fkcVar) {
        this.s = fkcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [um] */
    /* JADX WARN: Type inference failed for: r11v4, types: [um] */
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
    /* JADX WARN: Type inference failed for: r9v5, types: [i7b] */
    /* JADX WARN: Type inference failed for: r9v6, types: [i7b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7, types: [i7b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v9, types: [i7b] */
    public void setSenders(ArrayList<f7b> arrayList) {
        ArrayList arrayList2;
        no2[] no2VarArr;
        ?? r7;
        ?? r8;
        ?? r9;
        ?? r2;
        String s;
        ArrayList<f7b> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            no2VarArr = null;
            f7b f7bVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            i7b i7bVar = (i7b) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                f7b f7bVar2 = arrayList3.get(i2);
                boolean z = f7bVar2.b;
                if ((z && i7bVar.i) || (!i7bVar.i && !z && f7bVar2.c == i7bVar.j)) {
                    f7bVar = arrayList3.get(i2);
                    break;
                }
            }
            if (f7bVar == null) {
                i7bVar.k.K();
                arrayList2.remove(i);
                i--;
                i7bVar.a = -1;
                r7.add(i7bVar);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            f7b f7bVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                i7b i7bVar2 = (i7b) arrayList2.get(i4);
                if (!i7bVar2.i) {
                    if (!f7bVar3.b && i7bVar2.j == f7bVar3.c) {
                        r9 = (i7b) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (f7bVar3.b) {
                        r9 = (i7b) arrayList2.get(i4);
                        break;
                    }
                }
            }
            r9 = no2VarArr;
            if (r9 == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    i7b i7bVar3 = (i7b) r7.get(i5);
                    if (!i7bVar3.i) {
                        if (!f7bVar3.b && i7bVar3.j == f7bVar3.c) {
                            r9 = (i7b) r7.get(i5);
                            break;
                        }
                    } else {
                        if (f7bVar3.b) {
                            r9 = (i7b) r7.get(i5);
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
                r9 = new i7b(this, f7bVar3.b, f7bVar3.c);
                r9.d.e(r8, 0.0f);
                arrayList2.add(r9);
                r9.c.e(r8, (arrayList3.size() - r8) - i3);
            }
            j7b j7bVar = r9.w;
            k7b k7bVar = j7bVar.w;
            r9.a = (arrayList3.size() - r8) - i3;
            long j = f7bVar3.d;
            Paint paint = r9.h;
            r9.o = new asb(t6b.U0("⭐️".concat(ag6.E(j, ',')), 0.85f, no2VarArr), 12.0f, pl.p1("fonts/num.otf"));
            boolean z2 = j7bVar.c;
            int i6 = k7bVar.i1;
            if (z2) {
                int i7 = (int) j;
                r9.f = new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(16.0f), new int[]{hk5.b(i6, i7, 4), hk5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                r9.r = mo2.f(0.5f, hk5.b(i6, i7, 4), hk5.b(i6, i7, 3));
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
                r9.u = new asb(String.valueOf(i8), 10.0f, pl.p1("fonts/num.otf"));
                if (i8 > 0 && r9.s == null) {
                    Drawable mutate = j7bVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown).mutate();
                    r9.s = mutate;
                    int i9 = r9.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = j7bVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown_outline).mutate();
                    r9.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(lvb.v0(lvb.h5, k7bVar.h1), mode));
                }
            }
            if (f7bVar3.b) {
                r9.b(this.w.u1);
            } else {
                boolean z3 = f7bVar3.a;
                if (!r9.i && r9.p != z3) {
                    r9.p = z3;
                    if (z3) {
                        r2 = null;
                        s = ag6.M0(2131744646, null);
                    } else {
                        r2 = null;
                        s = uh3.s(r9.j);
                    }
                    r9.n = new asb(s, 12.0f, r2);
                    j7bVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    no2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            no2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override // evb
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int v0 = lvb.v0(lvb.h5, this.w.h1);
            this.f.setColor(v0);
            if (this.a == null || v0 != this.b) {
                this.b = v0;
                this.a = new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                i7b i7bVar = (i7b) arrayList.get(i);
                if (i7bVar != null && (drawable = i7bVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        i7bVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
