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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class c5b extends View implements xsb {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final lm h;
    public float n;
    public b5b r;
    public vhc s;
    public final /* synthetic */ d5b w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5b(d5b d5bVar, Context context, boolean z) {
        super(context);
        this.w = d5bVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new lm(this, 0L, 320L, q53.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(gl.M(3.0f));
        paint.setColor(etb.v0(etb.h5, d5bVar.h1));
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
            ((b5b) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((b5b) arrayList.get(i2)).a(canvas);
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
            ((b5b) arrayList.get(i)).k.I();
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
            ((b5b) arrayList.get(i)).k.K();
            i++;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        b5b b5bVar;
        vhc vhcVar;
        if (motionEvent.getAction() == 0) {
            b5b b5bVar2 = this.r;
            if (b5bVar2 != null) {
                b5bVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                }
                if (((b5b) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (b5b) arrayList.get(i);
                    break;
                }
                i++;
            }
            b5b b5bVar3 = this.r;
            if (b5bVar3 != null) {
                b5bVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (b5bVar = this.r) != null && !b5bVar.p && b5bVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (vhcVar = this.s) != null) {
                vhcVar.a(Long.valueOf(this.r.j));
            }
            b5b b5bVar4 = this.r;
            if (b5bVar4 != null) {
                b5bVar4.q.c(false);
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
            b5b b5bVar = (b5b) arrayList.get(i);
            if (b5bVar.i) {
                b5bVar.b(j);
                return;
            }
            i++;
        }
    }

    public void setOnSenderClickListener(vhc vhcVar) {
        this.s = vhcVar;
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
    /* JADX WARN: Type inference failed for: r9v5, types: [b5b] */
    /* JADX WARN: Type inference failed for: r9v6, types: [b5b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7, types: [b5b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v9, types: [b5b] */
    public void setSenders(ArrayList<y4b> arrayList) {
        ArrayList arrayList2;
        zn2[] zn2VarArr;
        ?? r7;
        ?? r8;
        ?? r9;
        ?? r2;
        String s;
        ArrayList<y4b> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            zn2VarArr = null;
            y4b y4bVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            b5b b5bVar = (b5b) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                y4b y4bVar2 = arrayList3.get(i2);
                boolean z = y4bVar2.b;
                if ((z && b5bVar.i) || (!b5bVar.i && !z && y4bVar2.c == b5bVar.j)) {
                    y4bVar = arrayList3.get(i2);
                    break;
                }
            }
            if (y4bVar == null) {
                b5bVar.k.K();
                arrayList2.remove(i);
                i--;
                b5bVar.a = -1;
                r7.add(b5bVar);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            y4b y4bVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                b5b b5bVar2 = (b5b) arrayList2.get(i4);
                if (!b5bVar2.i) {
                    if (!y4bVar3.b && b5bVar2.j == y4bVar3.c) {
                        r9 = (b5b) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (y4bVar3.b) {
                        r9 = (b5b) arrayList2.get(i4);
                        break;
                    }
                }
            }
            r9 = zn2VarArr;
            if (r9 == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    b5b b5bVar3 = (b5b) r7.get(i5);
                    if (!b5bVar3.i) {
                        if (!y4bVar3.b && b5bVar3.j == y4bVar3.c) {
                            r9 = (b5b) r7.get(i5);
                            break;
                        }
                    } else {
                        if (y4bVar3.b) {
                            r9 = (b5b) r7.get(i5);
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
                r9 = new b5b(this, y4bVar3.b, y4bVar3.c);
                r9.d.e(r8, 0.0f);
                arrayList2.add(r9);
                r9.c.e(r8, (arrayList3.size() - r8) - i3);
            }
            c5b c5bVar = r9.w;
            d5b d5bVar = c5bVar.w;
            r9.a = (arrayList3.size() - r8) - i3;
            long j = y4bVar3.d;
            Paint paint = r9.h;
            r9.o = new upb(m4b.U0("⭐️".concat(ue6.E(j, ',')), 0.85f, zn2VarArr), 12.0f, gl.o1("fonts/num.otf"));
            boolean z2 = c5bVar.c;
            int i6 = d5bVar.i1;
            if (z2) {
                int i7 = (int) j;
                r9.f = new LinearGradient(0.0f, 0.0f, 0.0f, gl.M(16.0f), new int[]{dj5.b(i6, i7, 4), dj5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                r9.r = yn2.f(0.5f, dj5.b(i6, i7, 4), dj5.b(i6, i7, 3));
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
                r9.u = new upb(String.valueOf(i8), 10.0f, gl.o1("fonts/num.otf"));
                if (i8 > 0 && r9.s == null) {
                    Drawable mutate = c5bVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown).mutate();
                    r9.s = mutate;
                    int i9 = r9.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = c5bVar.getContext().getResources().getDrawable(R.drawable.filled_stream_crown_outline).mutate();
                    r9.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(etb.v0(etb.h5, d5bVar.h1), mode));
                }
            }
            if (y4bVar3.b) {
                r9.b(this.w.u1);
            } else {
                boolean z3 = y4bVar3.a;
                if (!r9.i && r9.p != z3) {
                    r9.p = z3;
                    if (z3) {
                        r2 = null;
                        s = ue6.M0(2131744695, null);
                    } else {
                        r2 = null;
                        s = bh3.s(r9.j);
                    }
                    r9.n = new upb(s, 12.0f, r2);
                    c5bVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    zn2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            zn2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override // xsb
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int v0 = etb.v0(etb.h5, this.w.h1);
            this.f.setColor(v0);
            if (this.a == null || v0 != this.b) {
                this.b = v0;
                this.a = new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                b5b b5bVar = (b5b) arrayList.get(i);
                if (b5bVar != null && (drawable = b5bVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        b5bVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
