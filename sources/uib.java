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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class uib extends View implements w6c {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final io h;
    public float n;
    public tib r;
    public cxc s;
    public final /* synthetic */ vib w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uib(vib vibVar, Context context, boolean z) {
        super(context);
        this.w = vibVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new io(this, 0L, 320L, k93.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(cn.M(3.0f));
        paint.setColor(d7c.u0(d7c.b5, vibVar.k1));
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
            ((tib) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((tib) arrayList.get(i2)).a(canvas);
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
            ((tib) arrayList.get(i)).k.H();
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
            ((tib) arrayList.get(i)).k.J();
            i++;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        tib tibVar;
        cxc cxcVar;
        if (motionEvent.getAction() == 0) {
            tib tibVar2 = this.r;
            if (tibVar2 != null) {
                tibVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                }
                if (((tib) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (tib) arrayList.get(i);
                    break;
                }
                i++;
            }
            tib tibVar3 = this.r;
            if (tibVar3 != null) {
                tibVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (tibVar = this.r) != null && !tibVar.p && tibVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (cxcVar = this.s) != null) {
                cxcVar.a(Long.valueOf(this.r.j));
            }
            tib tibVar4 = this.r;
            if (tibVar4 != null) {
                tibVar4.q.c(false);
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
            tib tibVar = (tib) arrayList.get(i);
            if (tibVar.i) {
                tibVar.b(j);
                return;
            }
            i++;
        }
    }

    public void setOnSenderClickListener(cxc cxcVar) {
        this.s = cxcVar;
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
    /* JADX WARN: Type inference failed for: r9v5, types: [tib] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object, tib] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object, tib] */
    /* JADX WARN: Type inference failed for: r9v9, types: [tib] */
    public void setSenders(ArrayList<qib> arrayList) {
        ArrayList arrayList2;
        nr2[] nr2VarArr;
        ?? r7;
        ?? r8;
        ?? r9;
        ?? r2;
        String s;
        ArrayList<qib> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            nr2VarArr = null;
            qib qibVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            tib tibVar = (tib) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                qib qibVar2 = arrayList3.get(i2);
                boolean z = qibVar2.b;
                if ((z && tibVar.i) || (!tibVar.i && !z && qibVar2.c == tibVar.j)) {
                    qibVar = arrayList3.get(i2);
                    break;
                }
            }
            if (qibVar == null) {
                tibVar.k.J();
                arrayList2.remove(i);
                i--;
                tibVar.a = -1;
                r7.add(tibVar);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            qib qibVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                tib tibVar2 = (tib) arrayList2.get(i4);
                if (!tibVar2.i) {
                    if (!qibVar3.b && tibVar2.j == qibVar3.c) {
                        r9 = (tib) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (qibVar3.b) {
                        r9 = (tib) arrayList2.get(i4);
                        break;
                    }
                }
            }
            r9 = nr2VarArr;
            if (r9 == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    tib tibVar3 = (tib) r7.get(i5);
                    if (!tibVar3.i) {
                        if (!qibVar3.b && tibVar3.j == qibVar3.c) {
                            r9 = (tib) r7.get(i5);
                            break;
                        }
                    } else {
                        if (qibVar3.b) {
                            r9 = (tib) r7.get(i5);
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
                r9 = new tib(this, qibVar3.b, qibVar3.c);
                r9.d.f(r8, 0.0f);
                arrayList2.add(r9);
                r9.c.f(r8, (arrayList3.size() - r8) - i3);
            }
            uib uibVar = r9.w;
            vib vibVar = uibVar.w;
            r9.a = (arrayList3.size() - r8) - i3;
            long j = qibVar3.d;
            Paint paint = r9.h;
            r9.o = new t3c(eib.c1("⭐️".concat(uo6.E(j, ',')), 0.85f, nr2VarArr), 12.0f, cn.r1("fonts/num.otf"));
            boolean z2 = uibVar.c;
            int i6 = vibVar.l1;
            if (z2) {
                int i7 = (int) j;
                r9.f = new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(16.0f), new int[]{ls5.b(i6, i7, 4), ls5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                r9.r = mr2.f(0.5f, ls5.b(i6, i7, 4), ls5.b(i6, i7, 3));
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
                r9.u = new t3c(String.valueOf(i8), 10.0f, cn.r1("fonts/num.otf"));
                if (i8 > 0 && r9.s == null) {
                    Drawable mutate = uibVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown).mutate();
                    r9.s = mutate;
                    int i9 = r9.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = uibVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown_outline).mutate();
                    r9.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(d7c.u0(d7c.b5, vibVar.k1), mode));
                }
            }
            if (qibVar3.b) {
                r9.b(this.w.x1);
            } else {
                boolean z3 = qibVar3.a;
                if (!r9.i && r9.p != z3) {
                    r9.p = z3;
                    if (z3) {
                        r2 = null;
                        s = uo6.M0(2131744501, null);
                    } else {
                        r2 = null;
                        s = im3.s(r9.j);
                    }
                    r9.n = new t3c(s, 12.0f, r2);
                    uibVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    nr2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            nr2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override // w6c
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int u0 = d7c.u0(d7c.b5, this.w.k1);
            this.f.setColor(u0);
            if (this.a == null || u0 != this.b) {
                this.b = u0;
                this.a = new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                tib tibVar = (tib) arrayList.get(i);
                if (tibVar != null && (drawable = tibVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        tibVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
