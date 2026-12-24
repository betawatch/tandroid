// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class o72 {
    public long i;
    public k72 k;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public dxb u;
    public long v;
    public final eb7 x;
    public final db7 y;
    public final /* synthetic */ p72 z;
    public float a = 0.0f;
    public int b = 0;
    public long c = 0;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public final ArrayList h = new ArrayList();
    public final a73 j = a73.j;
    public final int l = bm.M(4.0f);
    public final int m = bm.M(2.0f) / 2;
    public final RectF t = new RectF();
    public final Paint w = new Paint(1);

    public o72(p72 p72Var) {
        this.z = p72Var;
        k0c k0cVar = p72Var.Q.J;
        Drawable drawable = k0cVar != null ? k0cVar.getDrawable("drawableMsgOutMedia") : null;
        this.x = (eb7) (drawable == null ? p0c.Q0("drawableMsgOutMedia") : drawable);
        this.y = new db7();
    }

    public final float a() {
        float groupHeightUnit;
        q72 q72Var = this.z.Q;
        groupHeightUnit = q72Var.getGroupHeightUnit();
        return q72Var.getPreviewScale() * bm.V1(this.g, this.e, this.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - this.c) / 200.0f))) * groupHeightUnit;
    }

    public final void b(k72 k72Var, boolean z) {
        ArrayList arrayList;
        this.k = k72Var;
        if (k72Var == null) {
            return;
        }
        HashMap hashMap = (HashMap) k72Var.g;
        k72Var.a();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.c;
        long j2 = 200;
        if (j < 200) {
            float f = j / 200.0f;
            this.g = bm.V1(this.g, this.e, f);
            this.f = bm.V1(this.f, this.d, f);
        } else {
            this.g = this.e;
            this.f = this.d;
        }
        this.d = k72Var.b / 1000.0f;
        this.e = k72Var.a;
        this.c = z ? elapsedRealtime : 0L;
        this.i = 0L;
        ArrayList arrayList2 = new ArrayList(hashMap.keySet());
        int size = arrayList2.size();
        int i = 0;
        while (true) {
            n72 n72Var = null;
            arrayList = this.h;
            if (i >= size) {
                break;
            }
            xv6 xv6Var = (xv6) arrayList2.get(i);
            xb7 xb7Var = (xb7) hashMap.get(xv6Var);
            long j3 = j2;
            int i2 = i;
            this.i = Math.max(this.i, xv6Var.N);
            int size2 = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    break;
                }
                n72 n72Var2 = (n72) arrayList.get(i3);
                if (n72Var2.b == xv6Var) {
                    n72Var = n72Var2;
                    break;
                }
                i3++;
            }
            if (n72Var == null) {
                n72 n72Var3 = new n72(this);
                n72Var3.f(xv6Var);
                n72Var3.d(k72Var, xb7Var, z);
                arrayList.add(n72Var3);
            } else {
                n72Var.d(k72Var, xb7Var, z);
            }
            i = i2 + 1;
            j2 = j3;
        }
        long j4 = j2;
        int size3 = arrayList.size();
        int i4 = 0;
        while (i4 < size3) {
            n72 n72Var4 = (n72) arrayList.get(i4);
            if (!hashMap.containsKey(n72Var4.b)) {
                if (n72Var4.k > 0.0f || n72Var4.h + j4 > elapsedRealtime) {
                    n72Var4.d(null, null, z);
                } else {
                    c1b c1bVar = n72Var4.s;
                    if (c1bVar != null) {
                        c1bVar.b(n72Var4.O.z);
                        n72Var4.s = null;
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
