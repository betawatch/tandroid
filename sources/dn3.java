// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class dn3 extends qb9 {
    public final Context c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final wue h;

    public dn3(int i, wue wueVar, Context context, boolean z, boolean z2) {
        this.e = z;
        this.c = context;
        this.d = i;
        this.f = z2;
        this.h = wueVar;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return true;
    }

    @Override // vb9
    public final int b() {
        return cw6.e0(this.d).m1.size();
    }

    @Override // vb9
    public void t(rc9 rc9Var, int i) {
        iqb iqbVar;
        qj5 qj5Var = (qj5) rc9Var.a;
        int i2 = this.d;
        v1d v1dVar = (v1d) cw6.e0(i2).m1.get(i);
        new evb();
        bnc bncVar = v1dVar.peer;
        long j = bncVar.user_id;
        s8d s8dVar = null;
        if (j != 0) {
            s8dVar = gg7.w1(i2).b2(Long.valueOf(v1dVar.peer.user_id));
            iqbVar = null;
        } else {
            long j2 = bncVar.channel_id;
            if (j2 != 0) {
                j = -j2;
                iqbVar = gg7.w1(i2).O0(Long.valueOf(v1dVar.peer.channel_id));
            } else {
                long j3 = bncVar.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    iqbVar = gg7.w1(i2).O0(Long.valueOf(v1dVar.peer.chat_id));
                } else {
                    j = 0;
                    iqbVar = null;
                }
            }
        }
        qj5Var.setTag(Long.valueOf(j));
        qj5Var.a(j, true, s8dVar != null ? iif.k(s8dVar, true) : iqbVar != null ? iqbVar.monoforum ? xq4.i(i2, iqbVar, false) : iqbVar.title : "");
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        qj5 qj5Var = new qj5(this.h, this.c, this.e);
        if (this.f && !qj5Var.y) {
            qj5Var.y = true;
            ws7.f(qj5Var.h).h(qj5Var, ws7.o3, new ol3(qj5Var, (byte) 18));
        }
        qj5Var.setLayoutParams(new dc9(pm.M(80.0f), pm.M(86.0f)));
        return new bb9(qj5Var);
    }
}
