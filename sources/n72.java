// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class n72 {
    public long i;
    public j72 k;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public mqb u;
    public long v;
    public final r77 x;
    public final q77 y;
    public final /* synthetic */ o72 z;
    public float a = 0.0f;
    public int b = 0;
    public long c = 0;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public final ArrayList h = new ArrayList();
    public final j63 j = j63.j;
    public final int l = ol.M(4.0f);
    public final int m = ol.M(2.0f) / 2;
    public final RectF t = new RectF();
    public final Paint w = new Paint(1);

    public n72(o72 o72Var) {
        this.z = o72Var;
        rtb rtbVar = o72Var.Q.J;
        Drawable drawable = rtbVar != null ? rtbVar.getDrawable("drawableMsgOutMedia") : null;
        this.x = (r77) (drawable == null ? wtb.P0("drawableMsgOutMedia") : drawable);
        this.y = new q77();
    }

    public final float a() {
        float groupHeightUnit;
        p72 p72Var = this.z.Q;
        groupHeightUnit = p72Var.getGroupHeightUnit();
        return p72Var.getPreviewScale() * ol.S1(this.g, this.e, this.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - this.c) / 200.0f))) * groupHeightUnit;
    }

    public final void b(j72 j72Var, boolean z) {
        ArrayList arrayList;
        this.k = j72Var;
        if (j72Var == null) {
            return;
        }
        HashMap hashMap = (HashMap) j72Var.g;
        j72Var.a();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.c;
        long j2 = 200;
        if (j < 200) {
            float f = j / 200.0f;
            this.g = ol.S1(this.g, this.e, f);
            this.f = ol.S1(this.f, this.d, f);
        } else {
            this.g = this.e;
            this.f = this.d;
        }
        this.d = j72Var.b / 1000.0f;
        this.e = j72Var.a;
        this.c = z ? elapsedRealtime : 0L;
        this.i = 0L;
        ArrayList arrayList2 = new ArrayList(hashMap.keySet());
        int size = arrayList2.size();
        int i = 0;
        while (true) {
            m72 m72Var = null;
            arrayList = this.h;
            if (i >= size) {
                break;
            }
            ks6 ks6Var = (ks6) arrayList2.get(i);
            k87 k87Var = (k87) hashMap.get(ks6Var);
            long j3 = j2;
            int i2 = i;
            this.i = Math.max(this.i, ks6Var.N);
            int size2 = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    break;
                }
                m72 m72Var2 = (m72) arrayList.get(i3);
                if (m72Var2.b == ks6Var) {
                    m72Var = m72Var2;
                    break;
                }
                i3++;
            }
            if (m72Var == null) {
                m72 m72Var3 = new m72(this);
                m72Var3.f(ks6Var);
                m72Var3.d(j72Var, k87Var, z);
                arrayList.add(m72Var3);
            } else {
                m72Var.d(j72Var, k87Var, z);
            }
            i = i2 + 1;
            j2 = j3;
        }
        long j4 = j2;
        int size3 = arrayList.size();
        int i4 = 0;
        while (i4 < size3) {
            m72 m72Var4 = (m72) arrayList.get(i4);
            if (!hashMap.containsKey(m72Var4.b)) {
                if (m72Var4.k > 0.0f || m72Var4.h + j4 > elapsedRealtime) {
                    m72Var4.d(null, null, z);
                } else {
                    dva dvaVar = m72Var4.s;
                    if (dvaVar != null) {
                        dvaVar.b(m72Var4.O.z);
                        m72Var4.s = null;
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
