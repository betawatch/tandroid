// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a55 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ a55(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        TLRPC.Updates updates = null;
        long j = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((hi) obj3).a(((g55) obj4).b(j), (TLRPC.TL_error) obj2);
                break;
            case 1:
                b96 b96Var = (b96) obj4;
                n7d n7dVar = (n7d) obj3;
                vjc vjcVar = (vjc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (vjcVar instanceof wjc) {
                    updates = ((wjc) vjcVar).updates;
                    wp7.w1(b96Var.a).f4(updates, false);
                } else if (vjcVar instanceof xjc) {
                    an.h3(new w86(b96Var, (xjc) vjcVar, this.b, (byte) 1));
                }
                an.h3(new mi5((Object) b96Var, (Object) tL_error, (Object) updates, (Object) n7dVar, (byte) 7));
                break;
            case 2:
                wp7 wp7Var = (wp7) obj4;
                mt2 mt2Var = (mt2) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (bool != null) {
                    wp7Var.j3(0, j, true);
                }
                mt2Var.a(bool, tL_error2);
                break;
            case 3:
                wp7 wp7Var2 = (wp7) obj4;
                mt2 mt2Var2 = (mt2) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (bool2 != null) {
                    wp7Var2.j3(0, j, true);
                }
                mt2Var2.a(bool2, tL_error3);
                break;
            case 4:
                ou6 ou6Var = (ou6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((df) obj4).dismiss();
                if (tL_error4 == null) {
                    ou6Var.a(Long.valueOf(j), auth_authorization, null);
                    break;
                } else {
                    ou6Var.a(Long.valueOf(j), null, tL_error4.text);
                    break;
                }
            case 5:
                ut9 ut9Var = (ut9) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                kcb kcbVar = (kcb) obj;
                e31 e31Var = (e31) obj2;
                e31Var.d();
                tfb.u(ut9Var.a, kcbVar.a).f(kcbVar.b, tL_starGiftUnique, this.b, null, true, new o((Object) ut9Var, (Object) e31Var, (Object) tL_starGiftUnique, (byte) 27));
                break;
            default:
                ((ihb) obj4).U0((zae) obj3, this.b, (Boolean) obj, (String) obj2);
                break;
        }
    }

    public /* synthetic */ a55(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
