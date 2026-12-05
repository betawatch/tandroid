// default package

import android.util.Log;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qga extends hnb implements jv4 {
    public pu5 a;
    public sga b;
    public pga c;
    public ml4 d;
    public mga e;
    public vha f;
    public byte h;
    public final /* synthetic */ sga n;
    public final /* synthetic */ mga r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qga(sga sgaVar, mga mgaVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.n = sgaVar;
        this.r = mgaVar;
    }

    @Override // og0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new qga(this.n, this.r, wy2Var);
    }

    @Override // jv4
    public final Object invoke(Object obj, Object obj2) {
        return ((qga) create((rz2) obj, (wy2) obj2)).invokeSuspend(vgc.a);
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
    @Override // og0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object a;
        Object z;
        pu5 pu5Var;
        pga pgaVar;
        ml4 ml4Var;
        vha vhaVar;
        Object b;
        mga mgaVar;
        q03 q03Var;
        String str;
        r83 r83Var;
        q03 q03Var2;
        byte b2 = this.h;
        sga sgaVar = this.n;
        sz2 sz2Var = sz2.a;
        if (b2 == 0) {
            e6f.b(obj);
            this.h = (byte) 1;
            int i = sga.g;
            a = sgaVar.a(this);
        } else {
            if (b2 != 1) {
                if (b2 == 2) {
                    e6f.b(obj);
                    z = obj;
                    pu5Var = (pu5) z;
                    pgaVar = pga.a;
                    ml4Var = sgaVar.a;
                    vhaVar = sgaVar.c;
                    qm4 qm4Var = qm4.a;
                    this.a = pu5Var;
                    this.b = sgaVar;
                    this.c = pgaVar;
                    this.d = ml4Var;
                    mga mgaVar2 = this.r;
                    this.e = mgaVar2;
                    this.f = vhaVar;
                    this.h = (byte) 3;
                    b = qm4Var.b(this);
                    if (b != sz2Var) {
                        mgaVar = mgaVar2;
                        Map map = (Map) b;
                        String str2 = pu5Var.a;
                        String str3 = pu5Var.b;
                        pgaVar.getClass();
                        ml4Var.getClass();
                        mgaVar.getClass();
                        vhaVar.getClass();
                        map.getClass();
                        str3.getClass();
                        String str4 = mgaVar.a;
                        String str5 = mgaVar.b;
                        int i2 = mgaVar.c;
                        long j = mgaVar.d;
                        q03Var = (q03) map.get(cha.b);
                        r83 r83Var2 = r83.d;
                        r83 r83Var3 = r83.c;
                        r83 r83Var4 = r83.b;
                        if (q03Var != null) {
                        }
                        q03Var2 = (q03) map.get(cha.a);
                        if (q03Var2 != null) {
                        }
                        oga ogaVar = new oga(new uga(str4, str5, i2, j, new s83(r83Var, r83Var2, vhaVar.a()), str2, str), pga.a(ml4Var));
                        int i3 = sga.g;
                        sgaVar.getClass();
                        sgaVar.d.a(ogaVar);
                        Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                        return vgc.a;
                    }
                    return sz2Var;
                }
                if (b2 != 3) {
                    xob.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                vha vhaVar2 = this.f;
                mgaVar = this.e;
                ml4Var = this.d;
                pgaVar = this.c;
                sgaVar = this.b;
                pu5 pu5Var2 = this.a;
                e6f.b(obj);
                vhaVar = vhaVar2;
                pu5Var = pu5Var2;
                b = obj;
                Map map2 = (Map) b;
                String str22 = pu5Var.a;
                String str32 = pu5Var.b;
                pgaVar.getClass();
                ml4Var.getClass();
                mgaVar.getClass();
                vhaVar.getClass();
                map2.getClass();
                str32.getClass();
                String str42 = mgaVar.a;
                String str52 = mgaVar.b;
                int i22 = mgaVar.c;
                long j2 = mgaVar.d;
                q03Var = (q03) map2.get(cha.b);
                r83 r83Var22 = r83.d;
                r83 r83Var32 = r83.c;
                r83 r83Var42 = r83.b;
                if (q03Var != null) {
                    str = str32;
                    r83Var = r83Var42;
                } else {
                    str = str32;
                    r83Var = q03Var.a.a() ? r83Var32 : r83Var22;
                }
                q03Var2 = (q03) map2.get(cha.a);
                if (q03Var2 != null) {
                    r83Var22 = r83Var42;
                } else if (q03Var2.a.a()) {
                    r83Var22 = r83Var32;
                }
                oga ogaVar2 = new oga(new uga(str42, str52, i22, j2, new s83(r83Var, r83Var22, vhaVar.a()), str22, str), pga.a(ml4Var));
                int i32 = sga.g;
                sgaVar.getClass();
                try {
                    sgaVar.d.a(ogaVar2);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                } catch (RuntimeException e) {
                    Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e);
                }
                return vgc.a;
            }
            e6f.b(obj);
            a = obj;
        }
        if (((Boolean) a).booleanValue()) {
            vl4 vl4Var = sgaVar.b;
            this.h = (byte) 2;
            z = pu5.c.z(vl4Var, this);
        }
        return vgc.a;
    }
}
