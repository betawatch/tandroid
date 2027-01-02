// default package

import android.graphics.RectF;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class mze {
    public int a;
    public boolean b;
    public qze c;
    public String d;
    public long e;
    public long f;
    public float g;
    public float h;
    public float i;
    public final RectF j = new RectF();
    public final un k;
    public final /* synthetic */ sze l;

    public mze(sze szeVar) {
        this.l = szeVar;
        this.k = new un(360L, szeVar, q33.h);
    }

    public final void a(boolean z) {
        sze szeVar = this.l;
        if (szeVar.getMeasuredWidth() > 0) {
            qze qzeVar = this.c;
            if (qzeVar != null) {
                if (!z) {
                    return;
                }
                qzeVar.a();
                this.c = null;
            }
            Long l = null;
            boolean z2 = this.b;
            String str = this.d;
            int i = szeVar.H1;
            int i2 = szeVar.K1;
            int i3 = (i - i2) - i2;
            int M = pm.M(38.0f);
            long j = this.e;
            if (j > 2) {
                l = Long.valueOf(j);
            }
            this.c = new qze(szeVar, z2, str, i3, M, l, szeVar.getMaxScrollDuration(), szeVar.d1, szeVar.e1, new x7b(this, (byte) 23));
        }
    }

    public final void b() {
        sze szeVar = this.l;
        ArrayList arrayList = szeVar.r;
        int i = this.a;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        kze kzeVar = (kze) arrayList.get(this.a);
        if (szeVar.getMeasuredWidth() <= 0 || kzeVar != null) {
            return;
        }
        arrayList.set(this.a, new kze(szeVar, this.d, (szeVar.getMeasuredWidth() - szeVar.getPaddingLeft()) - szeVar.getPaddingRight()));
    }
}
