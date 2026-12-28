// default package

import android.util.Log;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cia extends dob implements kx4 {
    public fx5 a;
    public eia b;
    public bia c;
    public dn4 d;
    public yha e;
    public hja f;
    public byte h;
    public final /* synthetic */ eia n;
    public final /* synthetic */ yha r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cia(eia eiaVar, yha yhaVar, uy2 uy2Var) {
        super(2, uy2Var);
        this.n = eiaVar;
        this.r = yhaVar;
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        return new cia(this.n, this.r, uy2Var);
    }

    @Override // kx4
    public final Object invoke(Object obj, Object obj2) {
        return ((cia) create((pz2) obj, (uy2) obj2)).invokeSuspend(j4f.a);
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
    @Override // oh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object a;
        Object d;
        fx5 fx5Var;
        bia biaVar;
        dn4 dn4Var;
        hja hjaVar;
        Object b;
        yha yhaVar;
        o03 o03Var;
        String str;
        s83 s83Var;
        o03 o03Var2;
        byte b2 = this.h;
        eia eiaVar = this.n;
        qz2 qz2Var = qz2.a;
        if (b2 == 0) {
            gwh.b(obj);
            this.h = (byte) 1;
            int i = eia.g;
            a = eiaVar.a(this);
        } else {
            if (b2 != 1) {
                if (b2 == 2) {
                    gwh.b(obj);
                    d = obj;
                    fx5Var = (fx5) d;
                    biaVar = bia.a;
                    dn4Var = eiaVar.a;
                    hjaVar = eiaVar.c;
                    go4 go4Var = go4.a;
                    this.a = fx5Var;
                    this.b = eiaVar;
                    this.c = biaVar;
                    this.d = dn4Var;
                    yha yhaVar2 = this.r;
                    this.e = yhaVar2;
                    this.f = hjaVar;
                    this.h = (byte) 3;
                    b = go4Var.b(this);
                    if (b != qz2Var) {
                        yhaVar = yhaVar2;
                        Map map = (Map) b;
                        String str2 = fx5Var.a;
                        String str3 = fx5Var.b;
                        biaVar.getClass();
                        dn4Var.getClass();
                        yhaVar.getClass();
                        hjaVar.getClass();
                        map.getClass();
                        str3.getClass();
                        String str4 = yhaVar.a;
                        String str5 = yhaVar.b;
                        int i2 = yhaVar.c;
                        long j = yhaVar.d;
                        o03Var = (o03) map.get(oia.b);
                        s83 s83Var2 = s83.d;
                        s83 s83Var3 = s83.c;
                        s83 s83Var4 = s83.b;
                        if (o03Var != null) {
                        }
                        o03Var2 = (o03) map.get(oia.a);
                        if (o03Var2 != null) {
                        }
                        aia aiaVar = new aia(new gia(str4, str5, i2, j, new t83(s83Var, s83Var2, hjaVar.a()), str2, str), bia.a(dn4Var));
                        int i3 = eia.g;
                        eiaVar.getClass();
                        eiaVar.d.a(aiaVar);
                        Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                        return j4f.a;
                    }
                    return qz2Var;
                }
                if (b2 != 3) {
                    vce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hja hjaVar2 = this.f;
                yhaVar = this.e;
                dn4Var = this.d;
                biaVar = this.c;
                eiaVar = this.b;
                fx5 fx5Var2 = this.a;
                gwh.b(obj);
                hjaVar = hjaVar2;
                fx5Var = fx5Var2;
                b = obj;
                Map map2 = (Map) b;
                String str22 = fx5Var.a;
                String str32 = fx5Var.b;
                biaVar.getClass();
                dn4Var.getClass();
                yhaVar.getClass();
                hjaVar.getClass();
                map2.getClass();
                str32.getClass();
                String str42 = yhaVar.a;
                String str52 = yhaVar.b;
                int i22 = yhaVar.c;
                long j2 = yhaVar.d;
                o03Var = (o03) map2.get(oia.b);
                s83 s83Var22 = s83.d;
                s83 s83Var32 = s83.c;
                s83 s83Var42 = s83.b;
                if (o03Var != null) {
                    str = str32;
                    s83Var = s83Var42;
                } else {
                    str = str32;
                    s83Var = o03Var.a.a() ? s83Var32 : s83Var22;
                }
                o03Var2 = (o03) map2.get(oia.a);
                if (o03Var2 != null) {
                    s83Var22 = s83Var42;
                } else if (o03Var2.a.a()) {
                    s83Var22 = s83Var32;
                }
                aia aiaVar2 = new aia(new gia(str42, str52, i22, j2, new t83(s83Var, s83Var22, hjaVar.a()), str22, str), bia.a(dn4Var));
                int i32 = eia.g;
                eiaVar.getClass();
                try {
                    eiaVar.d.a(aiaVar2);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                } catch (RuntimeException e) {
                    Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e);
                }
                return j4f.a;
            }
            gwh.b(obj);
            a = obj;
        }
        if (((Boolean) a).booleanValue()) {
            mn4 mn4Var = eiaVar.b;
            this.h = (byte) 2;
            d = fx5.c.d(mn4Var, this);
        }
        return j4f.a;
    }
}
