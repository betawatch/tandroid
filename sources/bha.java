// default package

import android.util.Log;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class bha extends pnb implements ov4 {
    public wu5 a;
    public dha b;
    public aha c;
    public ol4 d;
    public xga e;
    public gia f;
    public byte h;
    public final /* synthetic */ dha n;
    public final /* synthetic */ xga r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bha(dha dhaVar, xga xgaVar, bz2 bz2Var) {
        super(2, bz2Var);
        this.n = dhaVar;
        this.r = xgaVar;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        return new bha(this.n, this.r, bz2Var);
    }

    @Override // ov4
    public final Object invoke(Object obj, Object obj2) {
        return ((bha) create((wz2) obj, (bz2) obj2)).invokeSuspend(chc.a);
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
    @Override // tg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object a;
        Object C;
        wu5 wu5Var;
        aha ahaVar;
        ol4 ol4Var;
        gia giaVar;
        Object b;
        xga xgaVar;
        v03 v03Var;
        String str;
        w83 w83Var;
        v03 v03Var2;
        byte b2 = this.h;
        dha dhaVar = this.n;
        xz2 xz2Var = xz2.a;
        if (b2 == 0) {
            i6f.b(obj);
            this.h = (byte) 1;
            int i = dha.g;
            a = dhaVar.a(this);
        } else {
            if (b2 != 1) {
                if (b2 == 2) {
                    i6f.b(obj);
                    C = obj;
                    wu5Var = (wu5) C;
                    ahaVar = aha.a;
                    ol4Var = dhaVar.a;
                    giaVar = dhaVar.c;
                    sm4 sm4Var = sm4.a;
                    this.a = wu5Var;
                    this.b = dhaVar;
                    this.c = ahaVar;
                    this.d = ol4Var;
                    xga xgaVar2 = this.r;
                    this.e = xgaVar2;
                    this.f = giaVar;
                    this.h = (byte) 3;
                    b = sm4Var.b(this);
                    if (b != xz2Var) {
                        xgaVar = xgaVar2;
                        Map map = (Map) b;
                        String str2 = wu5Var.a;
                        String str3 = wu5Var.b;
                        ahaVar.getClass();
                        ol4Var.getClass();
                        xgaVar.getClass();
                        giaVar.getClass();
                        map.getClass();
                        str3.getClass();
                        String str4 = xgaVar.a;
                        String str5 = xgaVar.b;
                        int i2 = xgaVar.c;
                        long j = xgaVar.d;
                        v03Var = (v03) map.get(nha.b);
                        w83 w83Var2 = w83.d;
                        w83 w83Var3 = w83.c;
                        w83 w83Var4 = w83.b;
                        if (v03Var != null) {
                        }
                        v03Var2 = (v03) map.get(nha.a);
                        if (v03Var2 != null) {
                        }
                        zga zgaVar = new zga(new fha(str4, str5, i2, j, new x83(w83Var, w83Var2, giaVar.a()), str2, str), aha.a(ol4Var));
                        int i3 = dha.g;
                        dhaVar.getClass();
                        dhaVar.d.a(zgaVar);
                        Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                        return chc.a;
                    }
                    return xz2Var;
                }
                if (b2 != 3) {
                    fpb.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                gia giaVar2 = this.f;
                xgaVar = this.e;
                ol4Var = this.d;
                ahaVar = this.c;
                dhaVar = this.b;
                wu5 wu5Var2 = this.a;
                i6f.b(obj);
                giaVar = giaVar2;
                wu5Var = wu5Var2;
                b = obj;
                Map map2 = (Map) b;
                String str22 = wu5Var.a;
                String str32 = wu5Var.b;
                ahaVar.getClass();
                ol4Var.getClass();
                xgaVar.getClass();
                giaVar.getClass();
                map2.getClass();
                str32.getClass();
                String str42 = xgaVar.a;
                String str52 = xgaVar.b;
                int i22 = xgaVar.c;
                long j2 = xgaVar.d;
                v03Var = (v03) map2.get(nha.b);
                w83 w83Var22 = w83.d;
                w83 w83Var32 = w83.c;
                w83 w83Var42 = w83.b;
                if (v03Var != null) {
                    str = str32;
                    w83Var = w83Var42;
                } else {
                    str = str32;
                    w83Var = v03Var.a.a() ? w83Var32 : w83Var22;
                }
                v03Var2 = (v03) map2.get(nha.a);
                if (v03Var2 != null) {
                    w83Var22 = w83Var42;
                } else if (v03Var2.a.a()) {
                    w83Var22 = w83Var32;
                }
                zga zgaVar2 = new zga(new fha(str42, str52, i22, j2, new x83(w83Var, w83Var22, giaVar.a()), str22, str), aha.a(ol4Var));
                int i32 = dha.g;
                dhaVar.getClass();
                try {
                    dhaVar.d.a(zgaVar2);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                } catch (RuntimeException e) {
                    Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e);
                }
                return chc.a;
            }
            i6f.b(obj);
            a = obj;
        }
        if (((Boolean) a).booleanValue()) {
            xl4 xl4Var = dhaVar.b;
            this.h = (byte) 2;
            C = wu5.c.C(xl4Var, this);
        }
        return chc.a;
    }
}
