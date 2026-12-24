// default package

import android.util.Log;
import java.util.Map;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ala extends lsb implements ow4 {
    public jx5 a;
    public cla b;
    public zka c;
    public dm4 d;
    public wka e;
    public hma f;
    public byte h;
    public final /* synthetic */ cla n;
    public final /* synthetic */ wka r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ala(cla claVar, wka wkaVar, nz2 nz2Var) {
        super(2, nz2Var);
        this.n = claVar;
        this.r = wkaVar;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        return new ala(this.n, this.r, nz2Var);
    }

    @Override // ow4
    public final Object invoke(Object obj, Object obj2) {
        return ((ala) create((i03) obj, (nz2) obj2)).invokeSuspend(emc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0059, code lost:
    
        if (r1 != r6) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0045, code lost:
    
        if (r1 != r6) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00b3  */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object a;
        Object B;
        jx5 jx5Var;
        zka zkaVar;
        dm4 dm4Var;
        hma hmaVar;
        Object b;
        wka wkaVar;
        h13 h13Var;
        String str;
        i93 i93Var;
        h13 h13Var2;
        byte b2 = this.h;
        cla claVar = this.n;
        j03 j03Var = j03.a;
        if (b2 == 0) {
            jcf.b(obj);
            this.h = (byte) 1;
            int i = cla.g;
            a = claVar.a(this);
        } else {
            if (b2 != 1) {
                if (b2 == 2) {
                    jcf.b(obj);
                    B = obj;
                    jx5Var = (jx5) B;
                    zkaVar = zka.a;
                    dm4Var = claVar.a;
                    hmaVar = claVar.c;
                    in4 in4Var = in4.a;
                    this.a = jx5Var;
                    this.b = claVar;
                    this.c = zkaVar;
                    this.d = dm4Var;
                    wka wkaVar2 = this.r;
                    this.e = wkaVar2;
                    this.f = hmaVar;
                    this.h = (byte) 3;
                    b = in4Var.b(this);
                    if (b != j03Var) {
                        wkaVar = wkaVar2;
                        Map map = (Map) b;
                        String str2 = jx5Var.a;
                        String str3 = jx5Var.b;
                        zkaVar.getClass();
                        dm4Var.getClass();
                        wkaVar.getClass();
                        hmaVar.getClass();
                        map.getClass();
                        str3.getClass();
                        String str4 = wkaVar.a;
                        String str5 = wkaVar.b;
                        int i2 = wkaVar.c;
                        long j = wkaVar.d;
                        h13Var = (h13) map.get(ola.b);
                        i93 i93Var2 = i93.d;
                        i93 i93Var3 = i93.c;
                        i93 i93Var4 = i93.b;
                        if (h13Var != null) {
                        }
                        h13Var2 = (h13) map.get(ola.a);
                        if (h13Var2 != null) {
                        }
                        yka ykaVar = new yka(new ela(str4, str5, i2, j, new j93(i93Var, i93Var2, hmaVar.a()), str2, str), zka.a(dm4Var));
                        int i3 = cla.g;
                        claVar.getClass();
                        claVar.d.a(ykaVar);
                        Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                        return emc.a;
                    }
                    return j03Var;
                }
                if (b2 != 3) {
                    cub.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hma hmaVar2 = this.f;
                wkaVar = this.e;
                dm4Var = this.d;
                zkaVar = this.c;
                claVar = this.b;
                jx5 jx5Var2 = this.a;
                jcf.b(obj);
                hmaVar = hmaVar2;
                jx5Var = jx5Var2;
                b = obj;
                Map map2 = (Map) b;
                String str22 = jx5Var.a;
                String str32 = jx5Var.b;
                zkaVar.getClass();
                dm4Var.getClass();
                wkaVar.getClass();
                hmaVar.getClass();
                map2.getClass();
                str32.getClass();
                String str42 = wkaVar.a;
                String str52 = wkaVar.b;
                int i22 = wkaVar.c;
                long j2 = wkaVar.d;
                h13Var = (h13) map2.get(ola.b);
                i93 i93Var22 = i93.d;
                i93 i93Var32 = i93.c;
                i93 i93Var42 = i93.b;
                if (h13Var != null) {
                    str = str32;
                    i93Var = i93Var42;
                } else {
                    str = str32;
                    i93Var = h13Var.a.a() ? i93Var32 : i93Var22;
                }
                h13Var2 = (h13) map2.get(ola.a);
                if (h13Var2 != null) {
                    i93Var22 = i93Var42;
                } else if (h13Var2.a.a()) {
                    i93Var22 = i93Var32;
                }
                yka ykaVar2 = new yka(new ela(str42, str52, i22, j2, new j93(i93Var, i93Var22, hmaVar.a()), str22, str), zka.a(dm4Var));
                int i32 = cla.g;
                claVar.getClass();
                try {
                    claVar.d.a(ykaVar2);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                } catch (RuntimeException e) {
                    Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e);
                }
                return emc.a;
            }
            jcf.b(obj);
            a = obj;
        }
        if (((Boolean) a).booleanValue()) {
            lm4 lm4Var = claVar.b;
            this.h = (byte) 2;
            B = jx5.c.B(lm4Var, this);
        }
        return emc.a;
    }
}
