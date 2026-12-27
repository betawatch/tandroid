// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class l92 {
    public long i;
    public h92 k;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public vmd u;
    public long v;
    public final hg7 x;
    public final gg7 y;
    public final /* synthetic */ m92 z;
    public float a = 0.0f;
    public int b = 0;
    public long c = 0;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public final ArrayList h = new ArrayList();
    public final c93 j = c93.j;
    public final int l = an.M(4.0f);
    public final int m = an.M(2.0f) / 2;
    public final RectF t = new RectF();
    public final Paint w = new Paint(1);

    public l92(m92 m92Var) {
        this.z = m92Var;
        bqd bqdVar = m92Var.T.M;
        Drawable drawable = bqdVar != null ? bqdVar.getDrawable("drawableMsgOutMedia") : null;
        this.x = (hg7) (drawable == null ? fqd.R0("drawableMsgOutMedia") : drawable);
        this.y = new gg7();
    }

    public final float a() {
        float groupHeightUnit;
        n92 n92Var = this.z.T;
        groupHeightUnit = n92Var.getGroupHeightUnit();
        return n92Var.getPreviewScale() * an.V1(this.g, this.e, this.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - this.c) / 200.0f))) * groupHeightUnit;
    }

    public final void b(h92 h92Var, boolean z) {
        ArrayList arrayList;
        this.k = h92Var;
        if (h92Var == null) {
            return;
        }
        HashMap hashMap = (HashMap) h92Var.g;
        h92Var.a();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.c;
        long j2 = 200;
        if (j < 200) {
            float f = j / 200.0f;
            this.g = an.V1(this.g, this.e, f);
            this.f = an.V1(this.f, this.d, f);
        } else {
            this.g = this.e;
            this.f = this.d;
        }
        this.d = h92Var.b / 1000.0f;
        this.e = h92Var.a;
        this.c = z ? elapsedRealtime : 0L;
        this.i = 0L;
        ArrayList arrayList2 = new ArrayList(hashMap.keySet());
        int size = arrayList2.size();
        int i = 0;
        while (true) {
            k92 k92Var = null;
            arrayList = this.h;
            if (i >= size) {
                break;
            }
            f17 f17Var = (f17) arrayList2.get(i);
            zg7 zg7Var = (zg7) hashMap.get(f17Var);
            long j3 = j2;
            int i2 = i;
            this.i = Math.max(this.i, f17Var.N);
            int size2 = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    break;
                }
                k92 k92Var2 = (k92) arrayList.get(i3);
                if (k92Var2.b == f17Var) {
                    k92Var = k92Var2;
                    break;
                }
                i3++;
            }
            if (k92Var == null) {
                k92 k92Var3 = new k92(this);
                k92Var3.f(f17Var);
                k92Var3.d(h92Var, zg7Var, z);
                arrayList.add(k92Var3);
            } else {
                k92Var.d(h92Var, zg7Var, z);
            }
            i = i2 + 1;
            j2 = j3;
        }
        long j4 = j2;
        int size3 = arrayList.size();
        int i4 = 0;
        while (i4 < size3) {
            k92 k92Var4 = (k92) arrayList.get(i4);
            if (!hashMap.containsKey(k92Var4.b)) {
                if (k92Var4.k > 0.0f || k92Var4.h + j4 > elapsedRealtime) {
                    k92Var4.d(null, null, z);
                } else {
                    r7b r7bVar = k92Var4.s;
                    if (r7bVar != null) {
                        r7bVar.b(k92Var4.O.z);
                        k92Var4.s = null;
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
