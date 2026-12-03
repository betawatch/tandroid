// default package

import android.util.Log;
import java.util.Map;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class jfa extends ulb implements av4 {
    public hu5 a;
    public lfa b;
    public ifa c;
    public cl4 d;
    public ffa e;
    public oga f;
    public byte h;
    public final /* synthetic */ lfa n;
    public final /* synthetic */ ffa r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jfa(lfa lfaVar, ffa ffaVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.n = lfaVar;
        this.r = ffaVar;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new jfa(this.n, this.r, wy2Var);
    }

    @Override // av4
    public final Object invoke(Object obj, Object obj2) {
        return ((jfa) create((rz2) obj, (wy2) obj2)).invokeSuspend(gfc.a);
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
    @Override // ng0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object a;
        Object C;
        hu5 hu5Var;
        ifa ifaVar;
        cl4 cl4Var;
        oga ogaVar;
        Object b;
        ffa ffaVar;
        q03 q03Var;
        String str;
        r83 r83Var;
        q03 q03Var2;
        byte b2 = this.h;
        lfa lfaVar = this.n;
        sz2 sz2Var = sz2.a;
        if (b2 == 0) {
            k4f.b(obj);
            this.h = (byte) 1;
            int i = lfa.g;
            a = lfaVar.a(this);
        } else {
            if (b2 != 1) {
                if (b2 == 2) {
                    k4f.b(obj);
                    C = obj;
                    hu5Var = (hu5) C;
                    ifaVar = ifa.a;
                    cl4Var = lfaVar.a;
                    ogaVar = lfaVar.c;
                    hm4 hm4Var = hm4.a;
                    this.a = hu5Var;
                    this.b = lfaVar;
                    this.c = ifaVar;
                    this.d = cl4Var;
                    ffa ffaVar2 = this.r;
                    this.e = ffaVar2;
                    this.f = ogaVar;
                    this.h = (byte) 3;
                    b = hm4Var.b(this);
                    if (b != sz2Var) {
                        ffaVar = ffaVar2;
                        Map map = (Map) b;
                        String str2 = hu5Var.a;
                        String str3 = hu5Var.b;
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
                        q03Var = (q03) map.get(vfa.b);
                        r83 r83Var2 = r83.d;
                        r83 r83Var3 = r83.c;
                        r83 r83Var4 = r83.b;
                        if (q03Var != null) {
                        }
                        q03Var2 = (q03) map.get(vfa.a);
                        if (q03Var2 != null) {
                        }
                        hfa hfaVar = new hfa(new nfa(str4, str5, i2, j, new s83(r83Var, r83Var2, ogaVar.a()), str2, str), ifa.a(cl4Var));
                        int i3 = lfa.g;
                        lfaVar.getClass();
                        lfaVar.d.a(hfaVar);
                        Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                        return gfc.a;
                    }
                    return sz2Var;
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
                hu5 hu5Var2 = this.a;
                k4f.b(obj);
                ogaVar = ogaVar2;
                hu5Var = hu5Var2;
                b = obj;
                Map map2 = (Map) b;
                String str22 = hu5Var.a;
                String str32 = hu5Var.b;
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
                q03Var = (q03) map2.get(vfa.b);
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
                q03Var2 = (q03) map2.get(vfa.a);
                if (q03Var2 != null) {
                    r83Var22 = r83Var42;
                } else if (q03Var2.a.a()) {
                    r83Var22 = r83Var32;
                }
                hfa hfaVar2 = new hfa(new nfa(str42, str52, i22, j2, new s83(r83Var, r83Var22, ogaVar.a()), str22, str), ifa.a(cl4Var));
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
            k4f.b(obj);
            a = obj;
        }
        if (((Boolean) a).booleanValue()) {
            ll4 ll4Var = lfaVar.b;
            this.h = (byte) 2;
            C = hu5.c.C(ll4Var, this);
        }
        return gfc.a;
    }
}
