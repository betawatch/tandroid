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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class nib extends View implements ypd {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final go h;
    public float n;
    public mib r;
    public ege s;
    public final /* synthetic */ oib w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nib(oib oibVar, Context context, boolean z) {
        super(context);
        this.w = oibVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new go(this, 0L, 320L, c93.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(an.M(3.0f));
        paint.setColor(fqd.u0(fqd.b5, oibVar.k1));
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
            ((mib) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((mib) arrayList.get(i2)).a(canvas);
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
            ((mib) arrayList.get(i)).k.H();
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
            ((mib) arrayList.get(i)).k.J();
            i++;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        mib mibVar;
        ege egeVar;
        if (motionEvent.getAction() == 0) {
            mib mibVar2 = this.r;
            if (mibVar2 != null) {
                mibVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                }
                if (((mib) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (mib) arrayList.get(i);
                    break;
                }
                i++;
            }
            mib mibVar3 = this.r;
            if (mibVar3 != null) {
                mibVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (mibVar = this.r) != null && !mibVar.p && mibVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (egeVar = this.s) != null) {
                egeVar.a(Long.valueOf(this.r.j));
            }
            mib mibVar4 = this.r;
            if (mibVar4 != null) {
                mibVar4.q.c(false);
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
            mib mibVar = (mib) arrayList.get(i);
            if (mibVar.i) {
                mibVar.b(j);
                return;
            }
            i++;
        }
    }

    public void setOnSenderClickListener(ege egeVar) {
        this.s = egeVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [go] */
    /* JADX WARN: Type inference failed for: r11v4, types: [go] */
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
    /* JADX WARN: Type inference failed for: r9v5, types: [mib] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object, mib] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object, mib] */
    /* JADX WARN: Type inference failed for: r9v9, types: [mib] */
    public void setSenders(ArrayList<jib> arrayList) {
        ArrayList arrayList2;
        gr2[] gr2VarArr;
        ?? r7;
        ?? r8;
        ?? r9;
        ?? r2;
        String s;
        ArrayList<jib> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            gr2VarArr = null;
            jib jibVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            mib mibVar = (mib) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                jib jibVar2 = arrayList3.get(i2);
                boolean z = jibVar2.b;
                if ((z && mibVar.i) || (!mibVar.i && !z && jibVar2.c == mibVar.j)) {
                    jibVar = arrayList3.get(i2);
                    break;
                }
            }
            if (jibVar == null) {
                mibVar.k.J();
                arrayList2.remove(i);
                i--;
                mibVar.a = -1;
                r7.add(mibVar);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            jib jibVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                mib mibVar2 = (mib) arrayList2.get(i4);
                if (!mibVar2.i) {
                    if (!jibVar3.b && mibVar2.j == jibVar3.c) {
                        r9 = (mib) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (jibVar3.b) {
                        r9 = (mib) arrayList2.get(i4);
                        break;
                    }
                }
            }
            r9 = gr2VarArr;
            if (r9 == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    mib mibVar3 = (mib) r7.get(i5);
                    if (!mibVar3.i) {
                        if (!jibVar3.b && mibVar3.j == jibVar3.c) {
                            r9 = (mib) r7.get(i5);
                            break;
                        }
                    } else {
                        if (jibVar3.b) {
                            r9 = (mib) r7.get(i5);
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
                r9 = new mib(this, jibVar3.b, jibVar3.c);
                r9.d.f(r8, 0.0f);
                arrayList2.add(r9);
                r9.c.f(r8, (arrayList3.size() - r8) - i3);
            }
            nib nibVar = r9.w;
            oib oibVar = nibVar.w;
            r9.a = (arrayList3.size() - r8) - i3;
            long j = jibVar3.d;
            Paint paint = r9.h;
            r9.o = new vmd(xhb.c1("⭐️".concat(oo6.E(j, ',')), 0.85f, gr2VarArr), 12.0f, an.r1("fonts/num.otf"));
            boolean z2 = nibVar.c;
            int i6 = oibVar.l1;
            if (z2) {
                int i7 = (int) j;
                r9.f = new LinearGradient(0.0f, 0.0f, 0.0f, an.M(16.0f), new int[]{es5.b(i6, i7, 4), es5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                r9.r = fr2.f(0.5f, es5.b(i6, i7, 4), es5.b(i6, i7, 3));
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
                r9.u = new vmd(String.valueOf(i8), 10.0f, an.r1("fonts/num.otf"));
                if (i8 > 0 && r9.s == null) {
                    Drawable mutate = nibVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown).mutate();
                    r9.s = mutate;
                    int i9 = r9.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = nibVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown_outline).mutate();
                    r9.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(fqd.u0(fqd.b5, oibVar.k1), mode));
                }
            }
            if (jibVar3.b) {
                r9.b(this.w.x1);
            } else {
                boolean z3 = jibVar3.a;
                if (!r9.i && r9.p != z3) {
                    r9.p = z3;
                    if (z3) {
                        r2 = null;
                        s = oo6.M0(2131744501, null);
                    } else {
                        r2 = null;
                        s = cm3.s(r9.j);
                    }
                    r9.n = new vmd(s, 12.0f, r2);
                    nibVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    gr2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            gr2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override // ypd
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int u0 = fqd.u0(fqd.b5, this.w.k1);
            this.f.setColor(u0);
            if (this.a == null || u0 != this.b) {
                this.b = u0;
                this.a = new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                mib mibVar = (mib) arrayList.get(i);
                if (mibVar != null && (drawable = mibVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        mibVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
