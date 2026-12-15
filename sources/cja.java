// default package

import android.util.Log;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class cja extends dqb implements hw4 {
    public xw5 a;
    public eja b;
    public bja c;
    public jm4 d;
    public yia e;
    public ika f;
    public byte h;
    public final /* synthetic */ eja n;
    public final /* synthetic */ yia r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cja(eja ejaVar, yia yiaVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.n = ejaVar;
        this.r = yiaVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new cja(this.n, this.r, qz2Var);
    }

    @Override // hw4
    public final Object invoke(Object obj, Object obj2) {
        return ((cja) create((l03) obj, (qz2) obj2)).invokeSuspend(ojc.a);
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
        xw5 xw5Var;
        bja bjaVar;
        jm4 jm4Var;
        ika ikaVar;
        Object b;
        yia yiaVar;
        k13 k13Var;
        String str;
        n93 n93Var;
        k13 k13Var2;
        byte b2 = this.h;
        eja ejaVar = this.n;
        m03 m03Var = m03.a;
        if (b2 == 0) {
            c9f.b(obj);
            this.h = (byte) 1;
            int i = eja.g;
            a = ejaVar.a(this);
        } else {
            if (b2 != 1) {
                if (b2 == 2) {
                    c9f.b(obj);
                    B = obj;
                    xw5Var = (xw5) B;
                    bjaVar = bja.a;
                    jm4Var = ejaVar.a;
                    ikaVar = ejaVar.c;
                    mn4 mn4Var = mn4.a;
                    this.a = xw5Var;
                    this.b = ejaVar;
                    this.c = bjaVar;
                    this.d = jm4Var;
                    yia yiaVar2 = this.r;
                    this.e = yiaVar2;
                    this.f = ikaVar;
                    this.h = (byte) 3;
                    b = mn4Var.b(this);
                    if (b != m03Var) {
                        yiaVar = yiaVar2;
                        Map map = (Map) b;
                        String str2 = xw5Var.a;
                        String str3 = xw5Var.b;
                        bjaVar.getClass();
                        jm4Var.getClass();
                        yiaVar.getClass();
                        ikaVar.getClass();
                        map.getClass();
                        str3.getClass();
                        String str4 = yiaVar.a;
                        String str5 = yiaVar.b;
                        int i2 = yiaVar.c;
                        long j = yiaVar.d;
                        k13Var = (k13) map.get(pja.b);
                        n93 n93Var2 = n93.d;
                        n93 n93Var3 = n93.c;
                        n93 n93Var4 = n93.b;
                        if (k13Var != null) {
                        }
                        k13Var2 = (k13) map.get(pja.a);
                        if (k13Var2 != null) {
                        }
                        aja ajaVar = new aja(new gja(str4, str5, i2, j, new o93(n93Var, n93Var2, ikaVar.a()), str2, str), bja.a(jm4Var));
                        int i3 = eja.g;
                        ejaVar.getClass();
                        ejaVar.d.a(ajaVar);
                        Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                        return ojc.a;
                    }
                    return m03Var;
                }
                if (b2 != 3) {
                    trb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ika ikaVar2 = this.f;
                yiaVar = this.e;
                jm4Var = this.d;
                bjaVar = this.c;
                ejaVar = this.b;
                xw5 xw5Var2 = this.a;
                c9f.b(obj);
                ikaVar = ikaVar2;
                xw5Var = xw5Var2;
                b = obj;
                Map map2 = (Map) b;
                String str22 = xw5Var.a;
                String str32 = xw5Var.b;
                bjaVar.getClass();
                jm4Var.getClass();
                yiaVar.getClass();
                ikaVar.getClass();
                map2.getClass();
                str32.getClass();
                String str42 = yiaVar.a;
                String str52 = yiaVar.b;
                int i22 = yiaVar.c;
                long j2 = yiaVar.d;
                k13Var = (k13) map2.get(pja.b);
                n93 n93Var22 = n93.d;
                n93 n93Var32 = n93.c;
                n93 n93Var42 = n93.b;
                if (k13Var != null) {
                    str = str32;
                    n93Var = n93Var42;
                } else {
                    str = str32;
                    n93Var = k13Var.a.a() ? n93Var32 : n93Var22;
                }
                k13Var2 = (k13) map2.get(pja.a);
                if (k13Var2 != null) {
                    n93Var22 = n93Var42;
                } else if (k13Var2.a.a()) {
                    n93Var22 = n93Var32;
                }
                aja ajaVar2 = new aja(new gja(str42, str52, i22, j2, new o93(n93Var, n93Var22, ikaVar.a()), str22, str), bja.a(jm4Var));
                int i32 = eja.g;
                ejaVar.getClass();
                try {
                    ejaVar.d.a(ajaVar2);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                } catch (RuntimeException e) {
                    Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e);
                }
                return ojc.a;
            }
            c9f.b(obj);
            a = obj;
        }
        if (((Boolean) a).booleanValue()) {
            sm4 sm4Var = ejaVar.b;
            this.h = (byte) 2;
            B = xw5.c.B(sm4Var, this);
        }
        return ojc.a;
    }
}
