// default package

import android.text.TextUtils;
import com.google.android.gms.cast.CastDevice;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class puf {
    public static final zi6 n = new zi6("SessionFlowSummary", null);
    public static final String o = "21.4.0";
    public static long p = System.currentTimeMillis();
    public final uy2 a;
    public final List b;
    public final List c;
    public final List d;
    public final Map e;
    public final jje f;
    public final String g;
    public final long h;
    public final long i;
    public se1 j;
    public String k;
    public String l;
    public String m;

    public puf(jje jjeVar, String str) {
        lcf lcfVar = lcf.F;
        uy2 uy2Var = new uy2((byte) 2);
        uy2Var.c = lcfVar;
        this.a = uy2Var;
        this.b = DesugarCollections.synchronizedList(new ArrayList());
        this.c = DesugarCollections.synchronizedList(new ArrayList());
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.e = DesugarCollections.synchronizedMap(new HashMap());
        this.f = jjeVar;
        this.g = str;
        this.h = System.currentTimeMillis();
        long j = p;
        p = 1 + j;
        this.i = j;
    }

    public final void a(se1 se1Var) {
        if (se1Var == null) {
            b(2);
            return;
        }
        r4f.e("Must be called from the main thread.");
        CastDevice castDevice = se1Var.k;
        if (castDevice == null) {
            b(3);
            return;
        }
        this.j = se1Var;
        String str = this.l;
        String str2 = castDevice.x;
        if (str == null) {
            this.l = str2;
            this.m = castDevice.e;
            se1Var.e();
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            b(5);
        }
    }

    public final void b(int i) {
        Integer valueOf = Integer.valueOf(i - 1);
        Map map = this.e;
        fjd fjdVar = (fjd) map.get(valueOf);
        if (fjdVar != null) {
            fjdVar.d.incrementAndGet();
            fjdVar.b = System.currentTimeMillis();
        } else {
            fjd fjdVar2 = new fjd(new h10(i));
            fjdVar2.c = this.h;
            map.put(valueOf, fjdVar2);
        }
    }
}
