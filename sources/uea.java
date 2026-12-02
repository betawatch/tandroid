// default package

import android.util.Log;
import java.util.Map;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class uea extends blb implements gu4 {
    public mt5 a;
    public wea b;
    public tea c;
    public ik4 d;
    public qea e;
    public zfa f;
    public byte h;
    public final /* synthetic */ wea n;
    public final /* synthetic */ qea r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uea(wea weaVar, qea qeaVar, dy2 dy2Var) {
        super(2, dy2Var);
        this.n = weaVar;
        this.r = qeaVar;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        return new uea(this.n, this.r, dy2Var);
    }

    @Override // gu4
    public final Object invoke(Object obj, Object obj2) {
        return ((uea) create((yy2) obj, (dy2) obj2)).invokeSuspend(lec.a);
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
    @Override // ag0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object a;
        Object C;
        mt5 mt5Var;
        tea teaVar;
        ik4 ik4Var;
        zfa zfaVar;
        Object b;
        qea qeaVar;
        xz2 xz2Var;
        String str;
        y73 y73Var;
        xz2 xz2Var2;
        byte b2 = this.h;
        wea weaVar = this.n;
        zy2 zy2Var = zy2.a;
        if (b2 == 0) {
            m3f.b(obj);
            this.h = (byte) 1;
            int i = wea.g;
            a = weaVar.a(this);
        } else {
            if (b2 != 1) {
                if (b2 == 2) {
                    m3f.b(obj);
                    C = obj;
                    mt5Var = (mt5) C;
                    teaVar = tea.a;
                    ik4Var = weaVar.a;
                    zfaVar = weaVar.c;
                    ml4 ml4Var = ml4.a;
                    this.a = mt5Var;
                    this.b = weaVar;
                    this.c = teaVar;
                    this.d = ik4Var;
                    qea qeaVar2 = this.r;
                    this.e = qeaVar2;
                    this.f = zfaVar;
                    this.h = (byte) 3;
                    b = ml4Var.b(this);
                    if (b != zy2Var) {
                        qeaVar = qeaVar2;
                        Map map = (Map) b;
                        String str2 = mt5Var.a;
                        String str3 = mt5Var.b;
                        teaVar.getClass();
                        ik4Var.getClass();
                        qeaVar.getClass();
                        zfaVar.getClass();
                        map.getClass();
                        str3.getClass();
                        String str4 = qeaVar.a;
                        String str5 = qeaVar.b;
                        int i2 = qeaVar.c;
                        long j = qeaVar.d;
                        xz2Var = (xz2) map.get(gfa.b);
                        y73 y73Var2 = y73.d;
                        y73 y73Var3 = y73.c;
                        y73 y73Var4 = y73.b;
                        if (xz2Var != null) {
                        }
                        xz2Var2 = (xz2) map.get(gfa.a);
                        if (xz2Var2 != null) {
                        }
                        sea seaVar = new sea(new yea(str4, str5, i2, j, new z73(y73Var, y73Var2, zfaVar.a()), str2, str), tea.a(ik4Var));
                        int i3 = wea.g;
                        weaVar.getClass();
                        weaVar.d.a(seaVar);
                        Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                        return lec.a;
                    }
                    return zy2Var;
                }
                if (b2 != 3) {
                    rmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                zfa zfaVar2 = this.f;
                qeaVar = this.e;
                ik4Var = this.d;
                teaVar = this.c;
                weaVar = this.b;
                mt5 mt5Var2 = this.a;
                m3f.b(obj);
                zfaVar = zfaVar2;
                mt5Var = mt5Var2;
                b = obj;
                Map map2 = (Map) b;
                String str22 = mt5Var.a;
                String str32 = mt5Var.b;
                teaVar.getClass();
                ik4Var.getClass();
                qeaVar.getClass();
                zfaVar.getClass();
                map2.getClass();
                str32.getClass();
                String str42 = qeaVar.a;
                String str52 = qeaVar.b;
                int i22 = qeaVar.c;
                long j2 = qeaVar.d;
                xz2Var = (xz2) map2.get(gfa.b);
                y73 y73Var22 = y73.d;
                y73 y73Var32 = y73.c;
                y73 y73Var42 = y73.b;
                if (xz2Var != null) {
                    str = str32;
                    y73Var = y73Var42;
                } else {
                    str = str32;
                    y73Var = xz2Var.a.a() ? y73Var32 : y73Var22;
                }
                xz2Var2 = (xz2) map2.get(gfa.a);
                if (xz2Var2 != null) {
                    y73Var22 = y73Var42;
                } else if (xz2Var2.a.a()) {
                    y73Var22 = y73Var32;
                }
                sea seaVar2 = new sea(new yea(str42, str52, i22, j2, new z73(y73Var, y73Var22, zfaVar.a()), str22, str), tea.a(ik4Var));
                int i32 = wea.g;
                weaVar.getClass();
                try {
                    weaVar.d.a(seaVar2);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                } catch (RuntimeException e) {
                    Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e);
                }
                return lec.a;
            }
            m3f.b(obj);
            a = obj;
        }
        if (((Boolean) a).booleanValue()) {
            rk4 rk4Var = weaVar.b;
            this.h = (byte) 2;
            C = mt5.c.C(rk4Var, this);
        }
        return lec.a;
    }
}
