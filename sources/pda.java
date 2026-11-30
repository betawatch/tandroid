// default package

import android.util.Log;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class pda extends vjb implements kt4 {
    public qs5 a;
    public rda b;
    public oda c;
    public mj4 d;
    public lda e;
    public uea f;
    public byte h;
    public final /* synthetic */ rda n;
    public final /* synthetic */ lda r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pda(rda rdaVar, lda ldaVar, kx2 kx2Var) {
        super(2, kx2Var);
        this.n = rdaVar;
        this.r = ldaVar;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        return new pda(this.n, this.r, kx2Var);
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        return ((pda) create((fy2) obj, (kx2) obj2)).invokeSuspend(edc.a);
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
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object a;
        Object y;
        qs5 qs5Var;
        oda odaVar;
        mj4 mj4Var;
        uea ueaVar;
        Object b;
        lda ldaVar;
        ez2 ez2Var;
        String str;
        e73 e73Var;
        ez2 ez2Var2;
        byte b2 = this.h;
        rda rdaVar = this.n;
        gy2 gy2Var = gy2.a;
        if (b2 == 0) {
            e2f.b(obj);
            this.h = (byte) 1;
            int i = rda.g;
            a = rdaVar.a(this);
        } else {
            if (b2 != 1) {
                if (b2 == 2) {
                    e2f.b(obj);
                    y = obj;
                    qs5Var = (qs5) y;
                    odaVar = oda.a;
                    mj4Var = rdaVar.a;
                    ueaVar = rdaVar.c;
                    pk4 pk4Var = pk4.a;
                    this.a = qs5Var;
                    this.b = rdaVar;
                    this.c = odaVar;
                    this.d = mj4Var;
                    lda ldaVar2 = this.r;
                    this.e = ldaVar2;
                    this.f = ueaVar;
                    this.h = (byte) 3;
                    b = pk4Var.b(this);
                    if (b != gy2Var) {
                        ldaVar = ldaVar2;
                        Map map = (Map) b;
                        String str2 = qs5Var.a;
                        String str3 = qs5Var.b;
                        odaVar.getClass();
                        mj4Var.getClass();
                        ldaVar.getClass();
                        ueaVar.getClass();
                        map.getClass();
                        str3.getClass();
                        String str4 = ldaVar.a;
                        String str5 = ldaVar.b;
                        int i2 = ldaVar.c;
                        long j = ldaVar.d;
                        ez2Var = (ez2) map.get(bea.b);
                        e73 e73Var2 = e73.d;
                        e73 e73Var3 = e73.c;
                        e73 e73Var4 = e73.b;
                        if (ez2Var != null) {
                        }
                        ez2Var2 = (ez2) map.get(bea.a);
                        if (ez2Var2 != null) {
                        }
                        nda ndaVar = new nda(new tda(str4, str5, i2, j, new f73(e73Var, e73Var2, ueaVar.a()), str2, str), oda.a(mj4Var));
                        int i3 = rda.g;
                        rdaVar.getClass();
                        rdaVar.d.a(ndaVar);
                        Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                        return edc.a;
                    }
                    return gy2Var;
                }
                if (b2 != 3) {
                    llb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                uea ueaVar2 = this.f;
                ldaVar = this.e;
                mj4Var = this.d;
                odaVar = this.c;
                rdaVar = this.b;
                qs5 qs5Var2 = this.a;
                e2f.b(obj);
                ueaVar = ueaVar2;
                qs5Var = qs5Var2;
                b = obj;
                Map map2 = (Map) b;
                String str22 = qs5Var.a;
                String str32 = qs5Var.b;
                odaVar.getClass();
                mj4Var.getClass();
                ldaVar.getClass();
                ueaVar.getClass();
                map2.getClass();
                str32.getClass();
                String str42 = ldaVar.a;
                String str52 = ldaVar.b;
                int i22 = ldaVar.c;
                long j2 = ldaVar.d;
                ez2Var = (ez2) map2.get(bea.b);
                e73 e73Var22 = e73.d;
                e73 e73Var32 = e73.c;
                e73 e73Var42 = e73.b;
                if (ez2Var != null) {
                    str = str32;
                    e73Var = e73Var42;
                } else {
                    str = str32;
                    e73Var = ez2Var.a.a() ? e73Var32 : e73Var22;
                }
                ez2Var2 = (ez2) map2.get(bea.a);
                if (ez2Var2 != null) {
                    e73Var22 = e73Var42;
                } else if (ez2Var2.a.a()) {
                    e73Var22 = e73Var32;
                }
                nda ndaVar2 = new nda(new tda(str42, str52, i22, j2, new f73(e73Var, e73Var22, ueaVar.a()), str22, str), oda.a(mj4Var));
                int i32 = rda.g;
                rdaVar.getClass();
                try {
                    rdaVar.d.a(ndaVar2);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                } catch (RuntimeException e) {
                    Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e);
                }
                return edc.a;
            }
            e2f.b(obj);
            a = obj;
        }
        if (((Boolean) a).booleanValue()) {
            vj4 vj4Var = rdaVar.b;
            this.h = (byte) 2;
            y = qs5.c.y(vj4Var, this);
        }
        return edc.a;
    }
}
