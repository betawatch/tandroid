// default package

import android.graphics.RectF;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class cwb {
    public int a;
    public boolean b;
    public fwb c;
    public String d;
    public long e;
    public long f;
    public float g;
    public float h;
    public float i;
    public final RectF j = new RectF();
    public final mm k;
    public final /* synthetic */ hwb l;

    public cwb(hwb hwbVar) {
        this.l = hwbVar;
        this.k = new mm(360L, hwbVar, v43.h);
    }

    public final void a(boolean z) {
        hwb hwbVar = this.l;
        if (hwbVar.getMeasuredWidth() > 0) {
            fwb fwbVar = this.c;
            if (fwbVar != null) {
                if (!z) {
                    return;
                }
                fwbVar.a();
                this.c = null;
            }
            Long l = null;
            boolean z2 = this.b;
            String str = this.d;
            int i = hwbVar.w1;
            int i2 = hwbVar.z1;
            int i3 = (i - i2) - i2;
            int M = hl.M(38.0f);
            long j = this.e;
            if (j > 2) {
                l = Long.valueOf(j);
            }
            this.c = new fwb(hwbVar, z2, str, i3, M, l, hwbVar.getMaxScrollDuration(), hwbVar.a1, hwbVar.b1, new qbb(this, (byte) 27));
        }
    }

    public final void b() {
        hwb hwbVar = this.l;
        ArrayList arrayList = hwbVar.r;
        int i = this.a;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        awb awbVar = (awb) arrayList.get(this.a);
        if (hwbVar.getMeasuredWidth() <= 0 || awbVar != null) {
            return;
        }
        arrayList.set(this.a, new awb(hwbVar, this.d, (hwbVar.getMeasuredWidth() - hwbVar.getPaddingLeft()) - hwbVar.getPaddingRight()));
    }
}
