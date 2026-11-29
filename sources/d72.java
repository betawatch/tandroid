// default package

import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class d72 {
    public long i;
    public z62 k;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public qnb u;
    public long v;
    public final s57 x;
    public final r57 y;
    public final /* synthetic */ e72 z;
    public float a = 0.0f;
    public int b = 0;
    public long c = 0;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public final ArrayList h = new ArrayList();
    public final r53 j = r53.j;
    public final int l = hm.L(4.0f);
    public final int m = hm.L(2.0f) / 2;
    public final RectF t = new RectF();
    public final Paint w = new Paint(1);

    public d72(e72 e72Var) {
        this.z = e72Var;
        wqb wqbVar = e72Var.Q.n;
        Drawable drawable = wqbVar != null ? wqbVar.getDrawable("drawableMsgOutMedia") : null;
        this.x = (s57) (drawable == null ? brb.P0("drawableMsgOutMedia") : drawable);
        this.y = new r57();
    }

    public final float a() {
        Point point = hm.q;
        return this.z.Q.getPreviewScale() * hm.R1(this.g, this.e, this.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - this.c) / 200.0f))) * Math.max(point.x, point.y) * 0.5f;
    }

    public final void b(z62 z62Var, boolean z) {
        ArrayList arrayList;
        this.k = z62Var;
        if (z62Var == null) {
            return;
        }
        HashMap hashMap = (HashMap) z62Var.g;
        z62Var.a();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.c;
        long j2 = 200;
        if (j < 200) {
            float f = j / 200.0f;
            this.g = hm.R1(this.g, this.e, f);
            this.f = hm.R1(this.f, this.d, f);
        } else {
            this.g = this.e;
            this.f = this.d;
        }
        this.d = z62Var.b / 1000.0f;
        this.e = z62Var.a;
        this.c = z ? elapsedRealtime : 0L;
        this.i = 0L;
        ArrayList arrayList2 = new ArrayList(hashMap.keySet());
        int size = arrayList2.size();
        int i = 0;
        while (true) {
            c72 c72Var = null;
            arrayList = this.h;
            if (i >= size) {
                break;
            }
            lq6 lq6Var = (lq6) arrayList2.get(i);
            k67 k67Var = (k67) hashMap.get(lq6Var);
            long j3 = j2;
            int i2 = i;
            this.i = Math.max(this.i, lq6Var.N);
            int size2 = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    break;
                }
                c72 c72Var2 = (c72) arrayList.get(i3);
                if (c72Var2.b == lq6Var) {
                    c72Var = c72Var2;
                    break;
                }
                i3++;
            }
            if (c72Var == null) {
                c72 c72Var3 = new c72(this);
                c72Var3.f(lq6Var);
                c72Var3.d(z62Var, k67Var, z);
                arrayList.add(c72Var3);
            } else {
                c72Var.d(z62Var, k67Var, z);
            }
            i = i2 + 1;
            j2 = j3;
        }
        long j4 = j2;
        int size3 = arrayList.size();
        int i4 = 0;
        while (i4 < size3) {
            c72 c72Var4 = (c72) arrayList.get(i4);
            if (!hashMap.containsKey(c72Var4.b)) {
                if (c72Var4.k > 0.0f || c72Var4.h + j4 > elapsedRealtime) {
                    c72Var4.d(null, null, z);
                } else {
                    hsa hsaVar = c72Var4.s;
                    if (hsaVar != null) {
                        hsaVar.b(c72Var4.O.z);
                        c72Var4.s = null;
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
