// default package

import android.util.Log;
import java.util.Map;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class jfa extends ulb implements bv4 {
    public iu5 a;
    public lfa b;
    public ifa c;
    public cl4 d;
    public ffa e;
    public oga f;
    public byte h;
    public final /* synthetic */ lfa n;
    public final /* synthetic */ ffa r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jfa(lfa lfaVar, ffa ffaVar, xy2 xy2Var) {
        super(2, xy2Var);
        this.n = lfaVar;
        this.r = ffaVar;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        return new jfa(this.n, this.r, xy2Var);
    }

    @Override // bv4
    public final Object invoke(Object obj, Object obj2) {
        return ((jfa) create((sz2) obj, (xy2) obj2)).invokeSuspend(gfc.a);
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
        Object C;
        iu5 iu5Var;
        ifa ifaVar;
        cl4 cl4Var;
        oga ogaVar;
        Object b;
        ffa ffaVar;
        r03 r03Var;
        String str;
        s83 s83Var;
        r03 r03Var2;
        byte b2 = this.h;
        lfa lfaVar = this.n;
        tz2 tz2Var = tz2.a;
        if (b2 == 0) {
            j4f.b(obj);
            this.h = (byte) 1;
            int i = lfa.g;
            a = lfaVar.a(this);
        } else {
            if (b2 != 1) {
                if (b2 == 2) {
                    j4f.b(obj);
                    C = obj;
                    iu5Var = (iu5) C;
                    ifaVar = ifa.a;
                    cl4Var = lfaVar.a;
                    ogaVar = lfaVar.c;
                    hm4 hm4Var = hm4.a;
                    this.a = iu5Var;
                    this.b = lfaVar;
                    this.c = ifaVar;
                    this.d = cl4Var;
                    ffa ffaVar2 = this.r;
                    this.e = ffaVar2;
                    this.f = ogaVar;
                    this.h = (byte) 3;
                    b = hm4Var.b(this);
                    if (b != tz2Var) {
                        ffaVar = ffaVar2;
                        Map map = (Map) b;
                        String str2 = iu5Var.a;
                        String str3 = iu5Var.b;
                        ifaVar.getClass();
                        cl4Var.getClass();
                        ffaVar.getClass();
                        ogaVar.getClass();
                        map.getClass();
                        str3.getClass();
                        String str4 = ffaVar.a;
                        String str5 = ffaVar.b;
                        int i2 = ffaVar.c;
                        long j = ffaVar.d;
                        r03Var = (r03) map.get(vfa.b);
                        s83 s83Var2 = s83.d;
                        s83 s83Var3 = s83.c;
                        s83 s83Var4 = s83.b;
                        if (r03Var != null) {
                        }
                        r03Var2 = (r03) map.get(vfa.a);
                        if (r03Var2 != null) {
                        }
                        hfa hfaVar = new hfa(new nfa(str4, str5, i2, j, new t83(s83Var, s83Var2, ogaVar.a()), str2, str), ifa.a(cl4Var));
                        int i3 = lfa.g;
                        lfaVar.getClass();
                        lfaVar.d.a(hfaVar);
                        Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                        return gfc.a;
                    }
                    return tz2Var;
                }
                if (b2 != 3) {
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                oga ogaVar2 = this.f;
                ffaVar = this.e;
                cl4Var = this.d;
                ifaVar = this.c;
                lfaVar = this.b;
                iu5 iu5Var2 = this.a;
                j4f.b(obj);
                ogaVar = ogaVar2;
                iu5Var = iu5Var2;
                b = obj;
                Map map2 = (Map) b;
                String str22 = iu5Var.a;
                String str32 = iu5Var.b;
                ifaVar.getClass();
                cl4Var.getClass();
                ffaVar.getClass();
                ogaVar.getClass();
                map2.getClass();
                str32.getClass();
                String str42 = ffaVar.a;
                String str52 = ffaVar.b;
                int i22 = ffaVar.c;
                long j2 = ffaVar.d;
                r03Var = (r03) map2.get(vfa.b);
                s83 s83Var22 = s83.d;
                s83 s83Var32 = s83.c;
                s83 s83Var42 = s83.b;
                if (r03Var != null) {
                    str = str32;
                    s83Var = s83Var42;
                } else {
                    str = str32;
                    s83Var = r03Var.a.a() ? s83Var32 : s83Var22;
                }
                r03Var2 = (r03) map2.get(vfa.a);
                if (r03Var2 != null) {
                    s83Var22 = s83Var42;
                } else if (r03Var2.a.a()) {
                    s83Var22 = s83Var32;
                }
                hfa hfaVar2 = new hfa(new nfa(str42, str52, i22, j2, new t83(s83Var, s83Var22, ogaVar.a()), str22, str), ifa.a(cl4Var));
                int i32 = lfa.g;
                lfaVar.getClass();
                try {
                    lfaVar.d.a(hfaVar2);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                } catch (RuntimeException e) {
                    Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e);
                }
                return gfc.a;
            }
            j4f.b(obj);
            a = obj;
        }
        if (((Boolean) a).booleanValue()) {
            ll4 ll4Var = lfaVar.b;
            this.h = (byte) 2;
            C = iu5.c.C(ll4Var, this);
        }
        return gfc.a;
    }
}
