// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b55 implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ b55(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        TLRPC.Updates updates = null;
        long j = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((hi) obj3).a(((h55) obj4).b(j), (TLRPC.TL_error) obj2);
                break;
            case 1:
                d96 d96Var = (d96) obj4;
                x8d x8dVar = (x8d) obj3;
                dlc dlcVar = (dlc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (dlcVar instanceof elc) {
                    updates = ((elc) dlcVar).updates;
                    kq7.w1(d96Var.a).f4(updates, false);
                } else if (dlcVar instanceof flc) {
                    an.h3(new y86(d96Var, (flc) dlcVar, this.b, (byte) 1));
                }
                an.h3(new oi5((Object) d96Var, (Object) tL_error, (Object) updates, (Object) x8dVar, (byte) 7));
                break;
            case 2:
                kq7 kq7Var = (kq7) obj4;
                nt2 nt2Var = (nt2) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (bool != null) {
                    kq7Var.j3(0, j, true);
                }
                nt2Var.a(bool, tL_error2);
                break;
            case 3:
                kq7 kq7Var2 = (kq7) obj4;
                nt2 nt2Var2 = (nt2) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (bool2 != null) {
                    kq7Var2.j3(0, j, true);
                }
                nt2Var2.a(bool2, tL_error3);
                break;
            case 4:
                qu6 qu6Var = (qu6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((df) obj4).dismiss();
                if (tL_error4 == null) {
                    qu6Var.a(Long.valueOf(j), auth_authorization, null);
                    break;
                } else {
                    qu6Var.a(Long.valueOf(j), null, tL_error4.text);
                    break;
                }
            case 5:
                tu9 tu9Var = (tu9) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                jdb jdbVar = (jdb) obj;
                f31 f31Var = (f31) obj2;
                f31Var.d();
                sgb.u(tu9Var.a, jdbVar.a).f(jdbVar.b, tL_starGiftUnique, this.b, null, true, new o((Object) tu9Var, (Object) f31Var, (Object) tL_starGiftUnique, (byte) 27));
                break;
            default:
                ((hib) obj4).U0((lce) obj3, this.b, (Boolean) obj, (String) obj2);
                break;
        }
    }

    public /* synthetic */ b55(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
