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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class cab extends View implements zxb {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final gn h;
    public float n;
    public bab r;
    public cnc s;
    public final /* synthetic */ dab w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cab(dab dabVar, Context context, boolean z) {
        super(context);
        this.w = dabVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new gn(this, 0L, 320L, f73.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(bm.M(3.0f));
        paint.setColor(gyb.u0(gyb.b5, dabVar.h1));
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
            ((bab) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((bab) arrayList.get(i2)).a(canvas);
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
            ((bab) arrayList.get(i)).k.I();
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
            ((bab) arrayList.get(i)).k.K();
            i++;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        bab babVar;
        cnc cncVar;
        if (motionEvent.getAction() == 0) {
            bab babVar2 = this.r;
            if (babVar2 != null) {
                babVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                }
                if (((bab) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (bab) arrayList.get(i);
                    break;
                }
                i++;
            }
            bab babVar3 = this.r;
            if (babVar3 != null) {
                babVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (babVar = this.r) != null && !babVar.p && babVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (cncVar = this.s) != null) {
                cncVar.a(Long.valueOf(this.r.j));
            }
            bab babVar4 = this.r;
            if (babVar4 != null) {
                babVar4.q.c(false);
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
            bab babVar = (bab) arrayList.get(i);
            if (babVar.i) {
                babVar.b(j);
                return;
            }
            i++;
        }
    }

    public void setOnSenderClickListener(cnc cncVar) {
        this.s = cncVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [gn] */
    /* JADX WARN: Type inference failed for: r11v4, types: [gn] */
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
    /* JADX WARN: Type inference failed for: r9v5, types: [bab] */
    /* JADX WARN: Type inference failed for: r9v6, types: [bab, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7, types: [bab, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v9, types: [bab] */
    public void setSenders(ArrayList<y9b> arrayList) {
        ArrayList arrayList2;
        ip2[] ip2VarArr;
        ?? r7;
        ?? r8;
        ?? r9;
        ?? r2;
        String s;
        ArrayList<y9b> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            ip2VarArr = null;
            y9b y9bVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            bab babVar = (bab) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                y9b y9bVar2 = arrayList3.get(i2);
                boolean z = y9bVar2.b;
                if ((z && babVar.i) || (!babVar.i && !z && y9bVar2.c == babVar.j)) {
                    y9bVar = arrayList3.get(i2);
                    break;
                }
            }
            if (y9bVar == null) {
                babVar.k.K();
                arrayList2.remove(i);
                i--;
                babVar.a = -1;
                r7.add(babVar);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            y9b y9bVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                bab babVar2 = (bab) arrayList2.get(i4);
                if (!babVar2.i) {
                    if (!y9bVar3.b && babVar2.j == y9bVar3.c) {
                        r9 = (bab) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (y9bVar3.b) {
                        r9 = (bab) arrayList2.get(i4);
                        break;
                    }
                }
            }
            r9 = ip2VarArr;
            if (r9 == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    bab babVar3 = (bab) r7.get(i5);
                    if (!babVar3.i) {
                        if (!y9bVar3.b && babVar3.j == y9bVar3.c) {
                            r9 = (bab) r7.get(i5);
                            break;
                        }
                    } else {
                        if (y9bVar3.b) {
                            r9 = (bab) r7.get(i5);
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
                r9 = new bab(this, y9bVar3.b, y9bVar3.c);
                r9.d.e(r8, 0.0f);
                arrayList2.add(r9);
                r9.c.e(r8, (arrayList3.size() - r8) - i3);
            }
            cab cabVar = r9.w;
            dab dabVar = cabVar.w;
            r9.a = (arrayList3.size() - r8) - i3;
            long j = y9bVar3.d;
            Paint paint = r9.h;
            r9.o = new xub(m9b.V0("⭐️".concat(ki6.E(j, ',')), 0.85f, ip2VarArr), 12.0f, bm.q1("fonts/num.otf"));
            boolean z2 = cabVar.c;
            int i6 = dabVar.i1;
            if (z2) {
                int i7 = (int) j;
                r9.f = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(16.0f), new int[]{qm5.b(i6, i7, 4), qm5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                r9.r = hp2.f(0.5f, qm5.b(i6, i7, 4), qm5.b(i6, i7, 3));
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
                r9.u = new xub(String.valueOf(i8), 10.0f, bm.q1("fonts/num.otf"));
                if (i8 > 0 && r9.s == null) {
                    Drawable mutate = cabVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown).mutate();
                    r9.s = mutate;
                    int i9 = r9.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = cabVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown_outline).mutate();
                    r9.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(gyb.u0(gyb.b5, dabVar.h1), mode));
                }
            }
            if (y9bVar3.b) {
                r9.b(this.w.u1);
            } else {
                boolean z3 = y9bVar3.a;
                if (!r9.i && r9.p != z3) {
                    r9.p = z3;
                    if (z3) {
                        r2 = null;
                        s = ki6.M0(2131744608, null);
                    } else {
                        r2 = null;
                        s = si3.s(r9.j);
                    }
                    r9.n = new xub(s, 12.0f, r2);
                    cabVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    ip2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            ip2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override // zxb
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int u0 = gyb.u0(gyb.b5, this.w.h1);
            this.f.setColor(u0);
            if (this.a == null || u0 != this.b) {
                this.b = u0;
                this.a = new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                bab babVar = (bab) arrayList.get(i);
                if (babVar != null && (drawable = babVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        babVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
