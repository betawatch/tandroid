// default package

import android.text.TextUtils;
import com.google.android.gms.cast.CastDevice;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qrh {
    public static final jr6 n = new jr6("SessionFlowSummary", null);
    public static final String o = "21.4.0";
    public static long p = System.currentTimeMillis();
    public final h13 a;
    public final List b;
    public final List c;
    public final List d;
    public final Map e;
    public final mgg f;
    public final String g;
    public final long h;
    public final long i;
    public kg1 j;
    public String k;
    public String l;
    public String m;

    public qrh(mgg mggVar, String str) {
        tfh tfhVar = tfh.I;
        h13 h13Var = new h13((byte) 2);
        h13Var.c = tfhVar;
        this.a = h13Var;
        this.b = DesugarCollections.synchronizedList(new ArrayList());
        this.c = DesugarCollections.synchronizedList(new ArrayList());
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.e = DesugarCollections.synchronizedMap(new HashMap());
        this.f = mggVar;
        this.g = str;
        this.h = System.currentTimeMillis();
        long j = p;
        p = 1 + j;
        this.i = j;
    }

    public final void a(kg1 kg1Var) {
        if (kg1Var == null) {
            b(2);
            return;
        }
        t2h.e("Must be called from the main thread.");
        CastDevice castDevice = kg1Var.k;
        if (castDevice == null) {
            b(3);
            return;
        }
        this.j = kg1Var;
        String str = this.l;
        String str2 = castDevice.x;
        if (str == null) {
            this.l = str2;
            this.m = castDevice.e;
            kg1Var.e();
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
        pgf pgfVar = (pgf) map.get(valueOf);
        if (pgfVar != null) {
            pgfVar.d.incrementAndGet();
            pgfVar.b = System.currentTimeMillis();
        } else {
            pgf pgfVar2 = new pgf(new o20(i));
            pgfVar2.c = this.h;
            map.put(valueOf, pgfVar2);
        }
    }
}
