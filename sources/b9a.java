// default package

import android.util.Log;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class b9a extends sdb implements bt4 {
    public yr5 a;
    public d9a b;
    public a9a c;
    public xi4 d;
    public x8a e;
    public faa f;
    public byte h;
    public final /* synthetic */ d9a n;
    public final /* synthetic */ x8a r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9a(d9a d9aVar, x8a x8aVar, iw2 iw2Var) {
        super(2, iw2Var);
        this.n = d9aVar;
        this.r = x8aVar;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        return new b9a(this.n, this.r, iw2Var);
    }

    @Override // bt4
    public final Object invoke(Object obj, Object obj2) {
        return ((b9a) create((cx2) obj, (iw2) obj2)).invokeSuspend(egf.a);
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
    @Override // hh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object a;
        Object f;
        yr5 yr5Var;
        a9a a9aVar;
        xi4 xi4Var;
        faa faaVar;
        Object b;
        x8a x8aVar;
        by2 by2Var;
        String str;
        a63 a63Var;
        by2 by2Var2;
        byte b2 = this.h;
        d9a d9aVar = this.n;
        dx2 dx2Var = dx2.a;
        if (b2 == 0) {
            d8i.b(obj);
            this.h = (byte) 1;
            int i = d9a.g;
            a = d9aVar.a(this);
        } else {
            if (b2 != 1) {
                if (b2 == 2) {
                    d8i.b(obj);
                    f = obj;
                    yr5Var = (yr5) f;
                    a9aVar = a9a.a;
                    xi4Var = d9aVar.a;
                    faaVar = d9aVar.c;
                    bk4 bk4Var = bk4.a;
                    this.a = yr5Var;
                    this.b = d9aVar;
                    this.c = a9aVar;
                    this.d = xi4Var;
                    x8a x8aVar2 = this.r;
                    this.e = x8aVar2;
                    this.f = faaVar;
                    this.h = (byte) 3;
                    b = bk4Var.b(this);
                    if (b != dx2Var) {
                        x8aVar = x8aVar2;
                        Map map = (Map) b;
                        String str2 = yr5Var.a;
                        String str3 = yr5Var.b;
                        a9aVar.getClass();
                        xi4Var.getClass();
                        x8aVar.getClass();
                        faaVar.getClass();
                        map.getClass();
                        str3.getClass();
                        String str4 = x8aVar.a;
                        String str5 = x8aVar.b;
                        int i2 = x8aVar.c;
                        long j = x8aVar.d;
                        by2Var = (by2) map.get(n9a.b);
                        a63 a63Var2 = a63.d;
                        a63 a63Var3 = a63.c;
                        a63 a63Var4 = a63.b;
                        if (by2Var != null) {
                        }
                        by2Var2 = (by2) map.get(n9a.a);
                        if (by2Var2 != null) {
                        }
                        z8a z8aVar = new z8a(new f9a(str4, str5, i2, j, new b63(a63Var, a63Var2, faaVar.a()), str2, str), a9a.a(xi4Var));
                        int i3 = d9a.g;
                        d9aVar.getClass();
                        d9aVar.d.a(z8aVar);
                        Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                        return egf.a;
                    }
                    return dx2Var;
                }
                if (b2 != 3) {
                    fce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                faa faaVar2 = this.f;
                x8aVar = this.e;
                xi4Var = this.d;
                a9aVar = this.c;
                d9aVar = this.b;
                yr5 yr5Var2 = this.a;
                d8i.b(obj);
                faaVar = faaVar2;
                yr5Var = yr5Var2;
                b = obj;
                Map map2 = (Map) b;
                String str22 = yr5Var.a;
                String str32 = yr5Var.b;
                a9aVar.getClass();
                xi4Var.getClass();
                x8aVar.getClass();
                faaVar.getClass();
                map2.getClass();
                str32.getClass();
                String str42 = x8aVar.a;
                String str52 = x8aVar.b;
                int i22 = x8aVar.c;
                long j2 = x8aVar.d;
                by2Var = (by2) map2.get(n9a.b);
                a63 a63Var22 = a63.d;
                a63 a63Var32 = a63.c;
                a63 a63Var42 = a63.b;
                if (by2Var != null) {
                    str = str32;
                    a63Var = a63Var42;
                } else {
                    str = str32;
                    a63Var = by2Var.a.a() ? a63Var32 : a63Var22;
                }
                by2Var2 = (by2) map2.get(n9a.a);
                if (by2Var2 != null) {
                    a63Var22 = a63Var42;
                } else if (by2Var2.a.a()) {
                    a63Var22 = a63Var32;
                }
                z8a z8aVar2 = new z8a(new f9a(str42, str52, i22, j2, new b63(a63Var, a63Var22, faaVar.a()), str22, str), a9a.a(xi4Var));
                int i32 = d9a.g;
                d9aVar.getClass();
                try {
                    d9aVar.d.a(z8aVar2);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                } catch (RuntimeException e) {
                    Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e);
                }
                return egf.a;
            }
            d8i.b(obj);
            a = obj;
        }
        if (((Boolean) a).booleanValue()) {
            gj4 gj4Var = d9aVar.b;
            this.h = (byte) 2;
            f = yr5.c.f(gj4Var, this);
        }
        return egf.a;
    }
}
