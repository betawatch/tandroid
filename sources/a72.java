// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class a72 {
    public long i;
    public w62 k;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public upb u;
    public long v;
    public final y67 x;
    public final x67 y;
    public final /* synthetic */ b72 z;
    public float a = 0.0f;
    public int b = 0;
    public long c = 0;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public final ArrayList h = new ArrayList();
    public final q53 j = q53.j;
    public final int l = gl.M(4.0f);
    public final int m = gl.M(2.0f) / 2;
    public final RectF t = new RectF();
    public final Paint w = new Paint(1);

    public a72(b72 b72Var) {
        this.z = b72Var;
        atb atbVar = b72Var.Q.J;
        Drawable drawable = atbVar != null ? atbVar.getDrawable("drawableMsgOutMedia") : null;
        this.x = (y67) (drawable == null ? etb.P0("drawableMsgOutMedia") : drawable);
        this.y = new x67();
    }

    public final float a() {
        float groupHeightUnit;
        c72 c72Var = this.z.Q;
        groupHeightUnit = c72Var.getGroupHeightUnit();
        return c72Var.getPreviewScale() * gl.S1(this.g, this.e, this.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - this.c) / 200.0f))) * groupHeightUnit;
    }

    public final void b(w62 w62Var, boolean z) {
        ArrayList arrayList;
        this.k = w62Var;
        if (w62Var == null) {
            return;
        }
        HashMap hashMap = (HashMap) w62Var.g;
        w62Var.a();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.c;
        long j2 = 200;
        if (j < 200) {
            float f = j / 200.0f;
            this.g = gl.S1(this.g, this.e, f);
            this.f = gl.S1(this.f, this.d, f);
        } else {
            this.g = this.e;
            this.f = this.d;
        }
        this.d = w62Var.b / 1000.0f;
        this.e = w62Var.a;
        this.c = z ? elapsedRealtime : 0L;
        this.i = 0L;
        ArrayList arrayList2 = new ArrayList(hashMap.keySet());
        int size = arrayList2.size();
        int i = 0;
        while (true) {
            z62 z62Var = null;
            arrayList = this.h;
            if (i >= size) {
                break;
            }
            rr6 rr6Var = (rr6) arrayList2.get(i);
            r77 r77Var = (r77) hashMap.get(rr6Var);
            long j3 = j2;
            int i2 = i;
            this.i = Math.max(this.i, rr6Var.N);
            int size2 = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    break;
                }
                z62 z62Var2 = (z62) arrayList.get(i3);
                if (z62Var2.b == rr6Var) {
                    z62Var = z62Var2;
                    break;
                }
                i3++;
            }
            if (z62Var == null) {
                z62 z62Var3 = new z62(this);
                z62Var3.f(rr6Var);
                z62Var3.d(w62Var, r77Var, z);
                arrayList.add(z62Var3);
            } else {
                z62Var.d(w62Var, r77Var, z);
            }
            i = i2 + 1;
            j2 = j3;
        }
        long j4 = j2;
        int size3 = arrayList.size();
        int i4 = 0;
        while (i4 < size3) {
            z62 z62Var4 = (z62) arrayList.get(i4);
            if (!hashMap.containsKey(z62Var4.b)) {
                if (z62Var4.k > 0.0f || z62Var4.h + j4 > elapsedRealtime) {
                    z62Var4.d(null, null, z);
                } else {
                    lua luaVar = z62Var4.s;
                    if (luaVar != null) {
                        luaVar.b(z62Var4.O.z);
                        z62Var4.s = null;
                    }
                    arrayList.remove(i4);
                    i4--;
                    size3--;
                }
            }
            i4++;
        }
        this.z.invalidate();
    }
}
