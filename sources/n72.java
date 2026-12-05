// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
    public asb u;
    public long v;
    public final d87 x;
    public final c87 y;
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
    public final int l = pl.M(4.0f);
    public final int m = pl.M(2.0f) / 2;
    public final RectF t = new RectF();
    public final Paint w = new Paint(1);

    public n72(o72 o72Var) {
        this.z = o72Var;
        hvb hvbVar = o72Var.Q.J;
        Drawable drawable = hvbVar != null ? hvbVar.getDrawable("drawableMsgOutMedia") : null;
        this.x = (d87) (drawable == null ? lvb.P0("drawableMsgOutMedia") : drawable);
        this.y = new c87();
    }

    public final float a() {
        float groupHeightUnit;
        p72 p72Var = this.z.Q;
        groupHeightUnit = p72Var.getGroupHeightUnit();
        return p72Var.getPreviewScale() * pl.T1(this.g, this.e, this.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - this.c) / 200.0f))) * groupHeightUnit;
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
            this.g = pl.T1(this.g, this.e, f);
            this.f = pl.T1(this.f, this.d, f);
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
            ws6 ws6Var = (ws6) arrayList2.get(i);
            w87 w87Var = (w87) hashMap.get(ws6Var);
            long j3 = j2;
            int i2 = i;
            this.i = Math.max(this.i, ws6Var.N);
            int size2 = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    break;
                }
                m72 m72Var2 = (m72) arrayList.get(i3);
                if (m72Var2.b == ws6Var) {
                    m72Var = m72Var2;
                    break;
                }
                i3++;
            }
            if (m72Var == null) {
                m72 m72Var3 = new m72(this);
                m72Var3.f(ws6Var);
                m72Var3.d(j72Var, w87Var, z);
                arrayList.add(m72Var3);
            } else {
                m72Var.d(j72Var, w87Var, z);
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
                    rwa rwaVar = m72Var4.s;
                    if (rwaVar != null) {
                        rwaVar.b(m72Var4.O.z);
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
