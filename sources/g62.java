// default package

import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class g62 {
    public long i;
    public c62 k;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public enb u;
    public long v;
    public final y47 x;
    public final x47 y;
    public final /* synthetic */ h62 z;
    public float a = 0.0f;
    public int b = 0;
    public long c = 0;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public final ArrayList h = new ArrayList();
    public final t43 j = t43.j;
    public final int l = gl.M(4.0f);
    public final int m = gl.M(2.0f) / 2;
    public final RectF t = new RectF();
    public final Paint w = new Paint(1);

    public g62(h62 h62Var) {
        this.z = h62Var;
        kqb kqbVar = h62Var.Q.n;
        Drawable drawable = kqbVar != null ? kqbVar.getDrawable("drawableMsgOutMedia") : null;
        this.x = (y47) (drawable == null ? pqb.P0("drawableMsgOutMedia") : drawable);
        this.y = new x47();
    }

    public final float a() {
        Point point = gl.q;
        return this.z.Q.getPreviewScale() * gl.S1(this.g, this.e, this.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - this.c) / 200.0f))) * Math.max(point.x, point.y) * 0.5f;
    }

    public final void b(c62 c62Var, boolean z) {
        ArrayList arrayList;
        this.k = c62Var;
        if (c62Var == null) {
            return;
        }
        HashMap hashMap = (HashMap) c62Var.g;
        c62Var.a();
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
        this.d = c62Var.b / 1000.0f;
        this.e = c62Var.a;
        this.c = z ? elapsedRealtime : 0L;
        this.i = 0L;
        ArrayList arrayList2 = new ArrayList(hashMap.keySet());
        int size = arrayList2.size();
        int i = 0;
        while (true) {
            f62 f62Var = null;
            arrayList = this.h;
            if (i >= size) {
                break;
            }
            rp6 rp6Var = (rp6) arrayList2.get(i);
            q57 q57Var = (q57) hashMap.get(rp6Var);
            long j3 = j2;
            int i2 = i;
            this.i = Math.max(this.i, rp6Var.N);
            int size2 = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    break;
                }
                f62 f62Var2 = (f62) arrayList.get(i3);
                if (f62Var2.b == rp6Var) {
                    f62Var = f62Var2;
                    break;
                }
                i3++;
            }
            if (f62Var == null) {
                f62 f62Var3 = new f62(this);
                f62Var3.f(rp6Var);
                f62Var3.d(c62Var, q57Var, z);
                arrayList.add(f62Var3);
            } else {
                f62Var.d(c62Var, q57Var, z);
            }
            i = i2 + 1;
            j2 = j3;
        }
        long j4 = j2;
        int size3 = arrayList.size();
        int i4 = 0;
        while (i4 < size3) {
            f62 f62Var4 = (f62) arrayList.get(i4);
            if (!hashMap.containsKey(f62Var4.b)) {
                if (f62Var4.k > 0.0f || f62Var4.h + j4 > elapsedRealtime) {
                    f62Var4.d(null, null, z);
                } else {
                    yra yraVar = f62Var4.s;
                    if (yraVar != null) {
                        yraVar.b(f62Var4.O.z);
                        f62Var4.s = null;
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
