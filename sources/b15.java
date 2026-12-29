// default package

import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class b15 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ b15(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        y1d y1dVar = null;
        long j = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((fi) obj3).a(((h15) obj4).b(j), (TLRPC.TL_error) obj2);
                break;
            case 1:
                h36 h36Var = (h36) obj4;
                s3e s3eVar = (s3e) obj3;
                ldd lddVar = (ldd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (lddVar instanceof mdd) {
                    y1dVar = ((mdd) lddVar).updates;
                    mk7.w1(h36Var.a).d4(y1dVar, false);
                } else if (lddVar instanceof ndd) {
                    nm.h3(new c36(h36Var, (ndd) lddVar, this.b, (byte) 1));
                }
                nm.h3(new me5((Object) h36Var, (Object) tL_error, (Object) y1dVar, (Object) s3eVar, (byte) 7));
                break;
            case 2:
                mk7 mk7Var = (mk7) obj4;
                zq2 zq2Var = (zq2) obj3;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tLEnumObject != null) {
                    mk7Var.h3(0, j, true);
                }
                zq2Var.a(tLEnumObject, tL_error2);
                break;
            case 3:
                mk7 mk7Var2 = (mk7) obj4;
                zq2 zq2Var2 = (zq2) obj3;
                TLEnumObject tLEnumObject2 = (TLEnumObject) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (tLEnumObject2 != null) {
                    mk7Var2.h3(0, j, true);
                }
                zq2Var2.a(tLEnumObject2, tL_error3);
                break;
            case 4:
                dp6 dp6Var = (dp6) obj3;
                c8d c8dVar = (c8d) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((ze) obj4).dismiss();
                if (tL_error4 == null) {
                    dp6Var.a(Long.valueOf(j), c8dVar, null);
                    break;
                } else {
                    dp6Var.a(Long.valueOf(j), null, tL_error4.text);
                    break;
                }
            case 5:
                gn9 gn9Var = (gn9) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                y3b y3bVar = (y3b) obj;
                e21 e21Var = (e21) obj2;
                e21Var.d();
                h7b.u(gn9Var.a, y3bVar.a).f(y3bVar.b, tL_starGiftUnique, this.b, null, true, new p((Object) gn9Var, (Object) e21Var, (Object) tL_starGiftUnique, (byte) 27));
                break;
            default:
                ((w8b) obj4).U0((v6f) obj3, this.b, (Boolean) obj, (String) obj2);
                break;
        }
    }

    public /* synthetic */ b15(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
