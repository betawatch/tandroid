// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class s72 {
    public long i;
    public o72 k;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public hsb u;
    public long v;
    public final j87 x;
    public final i87 y;
    public final /* synthetic */ t72 z;
    public float a = 0.0f;
    public int b = 0;
    public long c = 0;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public final ArrayList h = new ArrayList();
    public final n63 j = n63.j;
    public final int l = ul.M(4.0f);
    public final int m = ul.M(2.0f) / 2;
    public final RectF t = new RectF();
    public final Paint w = new Paint(1);

    public s72(t72 t72Var) {
        this.z = t72Var;
        nvb nvbVar = t72Var.Q.J;
        Drawable drawable = nvbVar != null ? nvbVar.getDrawable("drawableMsgOutMedia") : null;
        this.x = (j87) (drawable == null ? svb.Q0("drawableMsgOutMedia") : drawable);
        this.y = new i87();
    }

    public final float a() {
        float groupHeightUnit;
        u72 u72Var = this.z.Q;
        groupHeightUnit = u72Var.getGroupHeightUnit();
        return u72Var.getPreviewScale() * ul.T1(this.g, this.e, this.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - this.c) / 200.0f))) * groupHeightUnit;
    }

    public final void b(o72 o72Var, boolean z) {
        ArrayList arrayList;
        this.k = o72Var;
        if (o72Var == null) {
            return;
        }
        HashMap hashMap = (HashMap) o72Var.g;
        o72Var.a();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.c;
        long j2 = 200;
        if (j < 200) {
            float f = j / 200.0f;
            this.g = ul.T1(this.g, this.e, f);
            this.f = ul.T1(this.f, this.d, f);
        } else {
            this.g = this.e;
            this.f = this.d;
        }
        this.d = o72Var.b / 1000.0f;
        this.e = o72Var.a;
        this.c = z ? elapsedRealtime : 0L;
        this.i = 0L;
        ArrayList arrayList2 = new ArrayList(hashMap.keySet());
        int size = arrayList2.size();
        int i = 0;
        while (true) {
            r72 r72Var = null;
            arrayList = this.h;
            if (i >= size) {
                break;
            }
            ct6 ct6Var = (ct6) arrayList2.get(i);
            c97 c97Var = (c97) hashMap.get(ct6Var);
            long j3 = j2;
            int i2 = i;
            this.i = Math.max(this.i, ct6Var.N);
            int size2 = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    break;
                }
                r72 r72Var2 = (r72) arrayList.get(i3);
                if (r72Var2.b == ct6Var) {
                    r72Var = r72Var2;
                    break;
                }
                i3++;
            }
            if (r72Var == null) {
                r72 r72Var3 = new r72(this);
                r72Var3.f(ct6Var);
                r72Var3.d(o72Var, c97Var, z);
                arrayList.add(r72Var3);
            } else {
                r72Var.d(o72Var, c97Var, z);
            }
            i = i2 + 1;
            j2 = j3;
        }
        long j4 = j2;
        int size3 = arrayList.size();
        int i4 = 0;
        while (i4 < size3) {
            r72 r72Var4 = (r72) arrayList.get(i4);
            if (!hashMap.containsKey(r72Var4.b)) {
                if (r72Var4.k > 0.0f || r72Var4.h + j4 > elapsedRealtime) {
                    r72Var4.d(null, null, z);
                } else {
                    zwa zwaVar = r72Var4.s;
                    if (zwaVar != null) {
                        zwaVar.b(r72Var4.O.z);
                        r72Var4.s = null;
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
