// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class t72 {
    public long i;
    public p72 k;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public ysb u;
    public long v;
    public final b97 x;
    public final a97 y;
    public final /* synthetic */ u72 z;
    public float a = 0.0f;
    public int b = 0;
    public long c = 0;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public final ArrayList h = new ArrayList();
    public final r63 j = r63.j;
    public final int l = am.M(4.0f);
    public final int m = am.M(2.0f) / 2;
    public final RectF t = new RectF();
    public final Paint w = new Paint(1);

    public t72(u72 u72Var) {
        this.z = u72Var;
        ewb ewbVar = u72Var.Q.J;
        Drawable drawable = ewbVar != null ? ewbVar.getDrawable("drawableMsgOutMedia") : null;
        this.x = (b97) (drawable == null ? jwb.Q0("drawableMsgOutMedia") : drawable);
        this.y = new a97();
    }

    public final float a() {
        float groupHeightUnit;
        v72 v72Var = this.z.Q;
        groupHeightUnit = v72Var.getGroupHeightUnit();
        return v72Var.getPreviewScale() * am.U1(this.g, this.e, this.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - this.c) / 200.0f))) * groupHeightUnit;
    }

    public final void b(p72 p72Var, boolean z) {
        ArrayList arrayList;
        this.k = p72Var;
        if (p72Var == null) {
            return;
        }
        HashMap hashMap = (HashMap) p72Var.g;
        p72Var.a();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.c;
        long j2 = 200;
        if (j < 200) {
            float f = j / 200.0f;
            this.g = am.U1(this.g, this.e, f);
            this.f = am.U1(this.f, this.d, f);
        } else {
            this.g = this.e;
            this.f = this.d;
        }
        this.d = p72Var.b / 1000.0f;
        this.e = p72Var.a;
        this.c = z ? elapsedRealtime : 0L;
        this.i = 0L;
        ArrayList arrayList2 = new ArrayList(hashMap.keySet());
        int size = arrayList2.size();
        int i = 0;
        while (true) {
            s72 s72Var = null;
            arrayList = this.h;
            if (i >= size) {
                break;
            }
            vt6 vt6Var = (vt6) arrayList2.get(i);
            u97 u97Var = (u97) hashMap.get(vt6Var);
            long j3 = j2;
            int i2 = i;
            this.i = Math.max(this.i, vt6Var.N);
            int size2 = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    break;
                }
                s72 s72Var2 = (s72) arrayList.get(i3);
                if (s72Var2.b == vt6Var) {
                    s72Var = s72Var2;
                    break;
                }
                i3++;
            }
            if (s72Var == null) {
                s72 s72Var3 = new s72(this);
                s72Var3.f(vt6Var);
                s72Var3.d(p72Var, u97Var, z);
                arrayList.add(s72Var3);
            } else {
                s72Var.d(p72Var, u97Var, z);
            }
            i = i2 + 1;
            j2 = j3;
        }
        long j4 = j2;
        int size3 = arrayList.size();
        int i4 = 0;
        while (i4 < size3) {
            s72 s72Var4 = (s72) arrayList.get(i4);
            if (!hashMap.containsKey(s72Var4.b)) {
                if (s72Var4.k > 0.0f || s72Var4.h + j4 > elapsedRealtime) {
                    s72Var4.d(null, null, z);
                } else {
                    pxa pxaVar = s72Var4.s;
                    if (pxaVar != null) {
                        pxaVar.b(s72Var4.O.z);
                        s72Var4.s = null;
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
