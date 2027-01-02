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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class eya extends View implements xue {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final un h;
    public float n;
    public dya r;
    public xjf s;
    public final /* synthetic */ fya w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eya(fya fyaVar, Context context, boolean z) {
        super(context);
        this.w = fyaVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new un(this, 0L, 320L, q33.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(pm.M(3.0f));
        paint.setColor(eve.u0(eve.b5, fyaVar.k1));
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
            ((dya) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((dya) arrayList.get(i2)).a(canvas);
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
            ((dya) arrayList.get(i)).k.H();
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
            ((dya) arrayList.get(i)).k.J();
            i++;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        dya dyaVar;
        xjf xjfVar;
        if (motionEvent.getAction() == 0) {
            dya dyaVar2 = this.r;
            if (dyaVar2 != null) {
                dyaVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                }
                if (((dya) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (dya) arrayList.get(i);
                    break;
                }
                i++;
            }
            dya dyaVar3 = this.r;
            if (dyaVar3 != null) {
                dyaVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (dyaVar = this.r) != null && !dyaVar.p && dyaVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (xjfVar = this.s) != null) {
                xjfVar.a(Long.valueOf(this.r.j));
            }
            dya dyaVar4 = this.r;
            if (dyaVar4 != null) {
                dyaVar4.q.c(false);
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
            dya dyaVar = (dya) arrayList.get(i);
            if (dyaVar.i) {
                dyaVar.b(j);
                return;
            }
            i++;
        }
    }

    public void setOnSenderClickListener(xjf xjfVar) {
        this.s = xjfVar;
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
    /* JADX WARN: Type inference failed for: r9v5, types: [dya] */
    /* JADX WARN: Type inference failed for: r9v6, types: [dya, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7, types: [dya, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v9, types: [dya] */
    public void setSenders(ArrayList<aya> arrayList) {
        ArrayList arrayList2;
        jm2[] jm2VarArr;
        ?? r7;
        ?? r8;
        ?? r9;
        ?? r2;
        String s;
        ArrayList<aya> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            jm2VarArr = null;
            aya ayaVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            dya dyaVar = (dya) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                aya ayaVar2 = arrayList3.get(i2);
                boolean z = ayaVar2.b;
                if ((z && dyaVar.i) || (!dyaVar.i && !z && ayaVar2.c == dyaVar.j)) {
                    ayaVar = arrayList3.get(i2);
                    break;
                }
            }
            if (ayaVar == null) {
                dyaVar.k.J();
                arrayList2.remove(i);
                i--;
                dyaVar.a = -1;
                r7.add(dyaVar);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            aya ayaVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                dya dyaVar2 = (dya) arrayList2.get(i4);
                if (!dyaVar2.i) {
                    if (!ayaVar3.b && dyaVar2.j == ayaVar3.c) {
                        r9 = (dya) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (ayaVar3.b) {
                        r9 = (dya) arrayList2.get(i4);
                        break;
                    }
                }
            }
            r9 = jm2VarArr;
            if (r9 == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    dya dyaVar3 = (dya) r7.get(i5);
                    if (!dyaVar3.i) {
                        if (!ayaVar3.b && dyaVar3.j == ayaVar3.c) {
                            r9 = (dya) r7.get(i5);
                            break;
                        }
                    } else {
                        if (ayaVar3.b) {
                            r9 = (dya) r7.get(i5);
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
                r9 = new dya(this, ayaVar3.b, ayaVar3.c);
                r9.d.f(r8, 0.0f);
                arrayList2.add(r9);
                r9.c.f(r8, (arrayList3.size() - r8) - i3);
            }
            eya eyaVar = r9.w;
            fya fyaVar = eyaVar.w;
            r9.a = (arrayList3.size() - r8) - i3;
            long j = ayaVar3.d;
            Paint paint = r9.h;
            r9.o = new tre(oxa.d1("⭐️".concat(md6.E(j, ',')), 0.85f, jm2VarArr), 12.0f, pm.r1("fonts/num.otf"));
            boolean z2 = eyaVar.c;
            int i6 = fyaVar.l1;
            if (z2) {
                int i7 = (int) j;
                r9.f = new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(16.0f), new int[]{czh.b(i6, i7, 4), czh.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                r9.r = im2.f(0.5f, czh.b(i6, i7, 4), czh.b(i6, i7, 3));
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
                r9.u = new tre(String.valueOf(i8), 10.0f, pm.r1("fonts/num.otf"));
                if (i8 > 0 && r9.s == null) {
                    Drawable mutate = eyaVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown).mutate();
                    r9.s = mutate;
                    int i9 = r9.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = eyaVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown_outline).mutate();
                    r9.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(eve.u0(eve.b5, fyaVar.k1), mode));
                }
            }
            if (ayaVar3.b) {
                r9.b(this.w.x1);
            } else {
                boolean z3 = ayaVar3.a;
                if (!r9.i && r9.p != z3) {
                    r9.p = z3;
                    if (z3) {
                        r2 = null;
                        s = md6.M0(2131744462, null);
                    } else {
                        r2 = null;
                        s = pth.s(r9.j);
                    }
                    r9.n = new tre(s, 12.0f, r2);
                    eyaVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    jm2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            jm2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override // xue
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int u0 = eve.u0(eve.b5, this.w.k1);
            this.f.setColor(u0);
            if (this.a == null || u0 != this.b) {
                this.b = u0;
                this.a = new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                dya dyaVar = (dya) arrayList.get(i);
                if (dyaVar != null && (drawable = dyaVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        dyaVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
