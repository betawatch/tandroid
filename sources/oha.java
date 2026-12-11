// default package

import android.util.Log;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class oha extends hob implements rv4 {
    public zv5 a;
    public qha b;
    public nha c;
    public sl4 d;
    public kha e;
    public uia f;
    public byte h;
    public final /* synthetic */ qha n;
    public final /* synthetic */ kha r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oha(qha qhaVar, kha khaVar, dz2 dz2Var) {
        super(2, dz2Var);
        this.n = qhaVar;
        this.r = khaVar;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        return new oha(this.n, this.r, dz2Var);
    }

    @Override // rv4
    public final Object invoke(Object obj, Object obj2) {
        return ((oha) create((yz2) obj, (dz2) obj2)).invokeSuspend(mhc.a);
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
        Object C;
        zv5 zv5Var;
        nha nhaVar;
        sl4 sl4Var;
        uia uiaVar;
        Object b;
        kha khaVar;
        x03 x03Var;
        String str;
        z83 z83Var;
        x03 x03Var2;
        byte b2 = this.h;
        qha qhaVar = this.n;
        zz2 zz2Var = zz2.a;
        if (b2 == 0) {
            w6f.b(obj);
            this.h = (byte) 1;
            int i = qha.g;
            a = qhaVar.a(this);
        } else {
            if (b2 != 1) {
                if (b2 == 2) {
                    w6f.b(obj);
                    C = obj;
                    zv5Var = (zv5) C;
                    nhaVar = nha.a;
                    sl4Var = qhaVar.a;
                    uiaVar = qhaVar.c;
                    vm4 vm4Var = vm4.a;
                    this.a = zv5Var;
                    this.b = qhaVar;
                    this.c = nhaVar;
                    this.d = sl4Var;
                    kha khaVar2 = this.r;
                    this.e = khaVar2;
                    this.f = uiaVar;
                    this.h = (byte) 3;
                    b = vm4Var.b(this);
                    if (b != zz2Var) {
                        khaVar = khaVar2;
                        Map map = (Map) b;
                        String str2 = zv5Var.a;
                        String str3 = zv5Var.b;
                        nhaVar.getClass();
                        sl4Var.getClass();
                        khaVar.getClass();
                        uiaVar.getClass();
                        map.getClass();
                        str3.getClass();
                        String str4 = khaVar.a;
                        String str5 = khaVar.b;
                        int i2 = khaVar.c;
                        long j = khaVar.d;
                        x03Var = (x03) map.get(aia.b);
                        z83 z83Var2 = z83.d;
                        z83 z83Var3 = z83.c;
                        z83 z83Var4 = z83.b;
                        if (x03Var != null) {
                        }
                        x03Var2 = (x03) map.get(aia.a);
                        if (x03Var2 != null) {
                        }
                        mha mhaVar = new mha(new sha(str4, str5, i2, j, new a93(z83Var, z83Var2, uiaVar.a()), str2, str), nha.a(sl4Var));
                        int i3 = qha.g;
                        qhaVar.getClass();
                        qhaVar.d.a(mhaVar);
                        Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                        return mhc.a;
                    }
                    return zz2Var;
                }
                if (b2 != 3) {
                    xpb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                uia uiaVar2 = this.f;
                khaVar = this.e;
                sl4Var = this.d;
                nhaVar = this.c;
                qhaVar = this.b;
                zv5 zv5Var2 = this.a;
                w6f.b(obj);
                uiaVar = uiaVar2;
                zv5Var = zv5Var2;
                b = obj;
                Map map2 = (Map) b;
                String str22 = zv5Var.a;
                String str32 = zv5Var.b;
                nhaVar.getClass();
                sl4Var.getClass();
                khaVar.getClass();
                uiaVar.getClass();
                map2.getClass();
                str32.getClass();
                String str42 = khaVar.a;
                String str52 = khaVar.b;
                int i22 = khaVar.c;
                long j2 = khaVar.d;
                x03Var = (x03) map2.get(aia.b);
                z83 z83Var22 = z83.d;
                z83 z83Var32 = z83.c;
                z83 z83Var42 = z83.b;
                if (x03Var != null) {
                    str = str32;
                    z83Var = z83Var42;
                } else {
                    str = str32;
                    z83Var = x03Var.a.a() ? z83Var32 : z83Var22;
                }
                x03Var2 = (x03) map2.get(aia.a);
                if (x03Var2 != null) {
                    z83Var22 = z83Var42;
                } else if (x03Var2.a.a()) {
                    z83Var22 = z83Var32;
                }
                mha mhaVar2 = new mha(new sha(str42, str52, i22, j2, new a93(z83Var, z83Var22, uiaVar.a()), str22, str), nha.a(sl4Var));
                int i32 = qha.g;
                qhaVar.getClass();
                try {
                    qhaVar.d.a(mhaVar2);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                } catch (RuntimeException e) {
                    Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e);
                }
                return mhc.a;
            }
            w6f.b(obj);
            a = obj;
        }
        if (((Boolean) a).booleanValue()) {
            bm4 bm4Var = qhaVar.b;
            this.h = (byte) 2;
            C = zv5.c.C(bm4Var, this);
        }
        return mhc.a;
    }
}
