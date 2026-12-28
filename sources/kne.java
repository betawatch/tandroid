// default package

import android.graphics.RectF;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class kne {
    public int a;
    public boolean b;
    public one c;
    public String d;
    public long e;
    public long f;
    public float g;
    public float h;
    public float i;
    public final RectF j = new RectF();
    public final sn k;
    public final /* synthetic */ qne l;

    public kne(qne qneVar) {
        this.l = qneVar;
        this.k = new sn(360L, qneVar, h63.h);
    }

    public final void a(boolean z) {
        qne qneVar = this.l;
        if (qneVar.getMeasuredWidth() > 0) {
            one oneVar = this.c;
            if (oneVar != null) {
                if (!z) {
                    return;
                }
                oneVar.a();
                this.c = null;
            }
            Long l = null;
            boolean z2 = this.b;
            String str = this.d;
            int i = qneVar.H1;
            int i2 = qneVar.K1;
            int i3 = (i - i2) - i2;
            int M = nm.M(38.0f);
            long j = this.e;
            if (j > 2) {
                l = Long.valueOf(j);
            }
            this.c = new one(qneVar, z2, str, i3, M, l, qneVar.getMaxScrollDuration(), qneVar.d1, qneVar.e1, new ghb(this, (byte) 25));
        }
    }

    public final void b() {
        qne qneVar = this.l;
        ArrayList arrayList = qneVar.r;
        int i = this.a;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        ine ineVar = (ine) arrayList.get(this.a);
        if (qneVar.getMeasuredWidth() <= 0 || ineVar != null) {
            return;
        }
        arrayList.set(this.a, new ine(qneVar, this.d, (qneVar.getMeasuredWidth() - qneVar.getPaddingLeft()) - qneVar.getPaddingRight()));
    }
}
