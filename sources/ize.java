// default package

import android.graphics.RectF;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ize {
    public int a;
    public boolean b;
    public mze c;
    public String d;
    public long e;
    public long f;
    public float g;
    public float h;
    public float i;
    public final RectF j = new RectF();
    public final un k;
    public final /* synthetic */ oze l;

    public ize(oze ozeVar) {
        this.l = ozeVar;
        this.k = new un(360L, ozeVar, t43.h);
    }

    public final void a(boolean z) {
        oze ozeVar = this.l;
        if (ozeVar.getMeasuredWidth() > 0) {
            mze mzeVar = this.c;
            if (mzeVar != null) {
                if (!z) {
                    return;
                }
                mzeVar.a();
                this.c = null;
            }
            Long l = null;
            boolean z2 = this.b;
            String str = this.d;
            int i = ozeVar.H1;
            int i2 = ozeVar.K1;
            int i3 = (i - i2) - i2;
            int M = pm.M(38.0f);
            long j = this.e;
            if (j > 2) {
                l = Long.valueOf(j);
            }
            this.c = new mze(ozeVar, z2, str, i3, M, l, ozeVar.getMaxScrollDuration(), ozeVar.d1, ozeVar.e1, new ocb(this, (byte) 24));
        }
    }

    public final void b() {
        oze ozeVar = this.l;
        ArrayList arrayList = ozeVar.r;
        int i = this.a;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        gze gzeVar = (gze) arrayList.get(this.a);
        if (ozeVar.getMeasuredWidth() <= 0 || gzeVar != null) {
            return;
        }
        arrayList.set(this.a, new gze(ozeVar, this.d, (ozeVar.getMeasuredWidth() - ozeVar.getPaddingLeft()) - ozeVar.getPaddingRight()));
    }
}
