// default package

import android.text.TextUtils;
import com.google.android.gms.cast.CastDevice;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kui {
    public static final dg6 n = new dg6("SessionFlowSummary", null);
    public static final String o = "21.4.0";
    public static long p = System.currentTimeMillis();
    public final bw2 a;
    public final List b;
    public final List c;
    public final List d;
    public final Map e;
    public final kjh f;
    public final String g;
    public final long h;
    public final long i;
    public ie1 j;
    public String k;
    public String l;
    public String m;

    public kui(kjh kjhVar, String str) {
        qii qiiVar = qii.I;
        bw2 bw2Var = new bw2((byte) 2);
        bw2Var.c = qiiVar;
        this.a = bw2Var;
        this.b = DesugarCollections.synchronizedList(new ArrayList());
        this.c = DesugarCollections.synchronizedList(new ArrayList());
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.e = DesugarCollections.synchronizedMap(new HashMap());
        this.f = kjhVar;
        this.g = str;
        this.h = System.currentTimeMillis();
        long j = p;
        p = 1 + j;
        this.i = j;
    }

    public final void a(ie1 ie1Var) {
        if (ie1Var == null) {
            b(2);
            return;
        }
        c7i.e("Must be called from the main thread.");
        CastDevice castDevice = ie1Var.k;
        if (castDevice == null) {
            b(3);
            return;
        }
        this.j = ie1Var;
        String str = this.l;
        String str2 = castDevice.x;
        if (str == null) {
            this.l = str2;
            this.m = castDevice.e;
            ie1Var.e();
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
        ojg ojgVar = (ojg) map.get(valueOf);
        if (ojgVar != null) {
            ojgVar.d.incrementAndGet();
            ojgVar.b = System.currentTimeMillis();
        } else {
            ojg ojgVar2 = new ojg(new t10(i));
            ojgVar2.c = this.h;
            map.put(valueOf, ojgVar2);
        }
    }
}
