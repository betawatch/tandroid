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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class r2b extends View implements hqb {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final lm h;
    public float n;
    public q2b r;
    public gfc s;
    public final /* synthetic */ s2b w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2b(s2b s2bVar, Context context, boolean z) {
        super(context);
        this.w = s2bVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new lm(this, 0L, 320L, t43.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(gl.M(3.0f));
        paint.setColor(pqb.v0(pqb.h5, s2bVar.l1));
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
            ((q2b) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((q2b) arrayList.get(i2)).a(canvas);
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
            ((q2b) arrayList.get(i)).k.I();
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
            ((q2b) arrayList.get(i)).k.K();
            i++;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        q2b q2bVar;
        gfc gfcVar;
        if (motionEvent.getAction() == 0) {
            q2b q2bVar2 = this.r;
            if (q2bVar2 != null) {
                q2bVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                }
                if (((q2b) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (q2b) arrayList.get(i);
                    break;
                }
                i++;
            }
            q2b q2bVar3 = this.r;
            if (q2bVar3 != null) {
                q2bVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (q2bVar = this.r) != null && !q2bVar.p && q2bVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (gfcVar = this.s) != null) {
                gfcVar.a(Long.valueOf(this.r.j));
            }
            q2b q2bVar4 = this.r;
            if (q2bVar4 != null) {
                q2bVar4.q.c(false);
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
            q2b q2bVar = (q2b) arrayList.get(i);
            if (q2bVar.i) {
                q2bVar.b(j);
                return;
            }
            i++;
        }
    }

    public void setOnSenderClickListener(gfc gfcVar) {
        this.s = gfcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [lm] */
    /* JADX WARN: Type inference failed for: r11v4, types: [lm] */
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
    /* JADX WARN: Type inference failed for: r9v5, types: [q2b] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object, q2b] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object, q2b] */
    /* JADX WARN: Type inference failed for: r9v9, types: [q2b] */
    public void setSenders(ArrayList<n2b> arrayList) {
        ArrayList arrayList2;
        fn2[] fn2VarArr;
        ?? r7;
        ?? r8;
        ?? r9;
        ?? r2;
        String s;
        ArrayList<n2b> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            fn2VarArr = null;
            n2b n2bVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            q2b q2bVar = (q2b) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                n2b n2bVar2 = arrayList3.get(i2);
                boolean z = n2bVar2.b;
                if ((z && q2bVar.i) || (!q2bVar.i && !z && n2bVar2.c == q2bVar.j)) {
                    n2bVar = arrayList3.get(i2);
                    break;
                }
            }
            if (n2bVar == null) {
                q2bVar.k.K();
                arrayList2.remove(i);
                i--;
                q2bVar.a = -1;
                r7.add(q2bVar);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            n2b n2bVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                q2b q2bVar2 = (q2b) arrayList2.get(i4);
                if (!q2bVar2.i) {
                    if (!n2bVar3.b && q2bVar2.j == n2bVar3.c) {
                        r9 = (q2b) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (n2bVar3.b) {
                        r9 = (q2b) arrayList2.get(i4);
                        break;
                    }
                }
            }
            r9 = fn2VarArr;
            if (r9 == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    q2b q2bVar3 = (q2b) r7.get(i5);
                    if (!q2bVar3.i) {
                        if (!n2bVar3.b && q2bVar3.j == n2bVar3.c) {
                            r9 = (q2b) r7.get(i5);
                            break;
                        }
                    } else {
                        if (n2bVar3.b) {
                            r9 = (q2b) r7.get(i5);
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
                r9 = new q2b(this, n2bVar3.b, n2bVar3.c);
                r9.d.e(r8, 0.0f);
                arrayList2.add(r9);
                r9.c.e(r8, (arrayList3.size() - r8) - i3);
            }
            r2b r2bVar = r9.w;
            s2b s2bVar = r2bVar.w;
            r9.a = (arrayList3.size() - r8) - i3;
            long j = n2bVar3.d;
            Paint paint = r9.h;
            r9.o = new enb(b2b.T0("⭐️".concat(sc6.E(j, ',')), 0.85f, fn2VarArr), 12.0f, gl.o1("fonts/num.otf"));
            boolean z2 = r2bVar.c;
            int i6 = s2bVar.m1;
            if (z2) {
                int i7 = (int) j;
                r9.f = new LinearGradient(0.0f, 0.0f, 0.0f, gl.M(16.0f), new int[]{ch5.b(i6, i7, 4), ch5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                r9.r = en2.f(0.5f, ch5.b(i6, i7, 4), ch5.b(i6, i7, 3));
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
                r9.u = new enb(String.valueOf(i8), 10.0f, gl.o1("fonts/num.otf"));
                if (i8 > 0 && r9.s == null) {
                    Drawable mutate = r2bVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown).mutate();
                    r9.s = mutate;
                    int i9 = r9.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = r2bVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown_outline).mutate();
                    r9.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(pqb.v0(pqb.h5, s2bVar.l1), mode));
                }
            }
            if (n2bVar3.b) {
                r9.b(this.w.y1);
            } else {
                boolean z3 = n2bVar3.a;
                if (!r9.i && r9.p != z3) {
                    r9.p = z3;
                    if (z3) {
                        r2 = null;
                        s = sc6.M0(2131744697, null);
                    } else {
                        r2 = null;
                        s = fg3.s(r9.j);
                    }
                    r9.n = new enb(s, 12.0f, r2);
                    r2bVar.invalidate();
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

    @Override // hqb
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int v0 = pqb.v0(pqb.h5, this.w.l1);
            this.f.setColor(v0);
            if (this.a == null || v0 != this.b) {
                this.b = v0;
                this.a = new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                q2b q2bVar = (q2b) arrayList.get(i);
                if (q2bVar != null && (drawable = q2bVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        q2bVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
