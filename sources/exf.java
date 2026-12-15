// default package

import android.text.TextUtils;
import com.google.android.gms.cast.CastDevice;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class exf {
    public static final cl6 n = new cl6("SessionFlowSummary", null);
    public static final String o = "21.4.0";
    public static long p = System.currentTimeMillis();
    public final jz2 a;
    public final List b;
    public final List c;
    public final List d;
    public final Map e;
    public final zle f;
    public final String g;
    public final long h;
    public final long i;
    public af1 j;
    public String k;
    public String l;
    public String m;

    public exf(zle zleVar, String str) {
        aff affVar = aff.F;
        jz2 jz2Var = new jz2((byte) 2);
        jz2Var.c = affVar;
        this.a = jz2Var;
        this.b = DesugarCollections.synchronizedList(new ArrayList());
        this.c = DesugarCollections.synchronizedList(new ArrayList());
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.e = DesugarCollections.synchronizedMap(new HashMap());
        this.f = zleVar;
        this.g = str;
        this.h = System.currentTimeMillis();
        long j = p;
        p = 1 + j;
        this.i = j;
    }

    public final void a(af1 af1Var) {
        if (af1Var == null) {
            b(2);
            return;
        }
        l7f.e("Must be called from the main thread.");
        CastDevice castDevice = af1Var.k;
        if (castDevice == null) {
            b(3);
            return;
        }
        this.j = af1Var;
        String str = this.l;
        String str2 = castDevice.x;
        if (str == null) {
            this.l = str2;
            this.m = castDevice.e;
            af1Var.e();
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
        vld vldVar = (vld) map.get(valueOf);
        if (vldVar != null) {
            vldVar.d.incrementAndGet();
            vldVar.b = System.currentTimeMillis();
        } else {
            vld vldVar2 = new vld(new l10(i));
            vldVar2.c = this.h;
            map.put(valueOf, vldVar2);
        }
    }
}
