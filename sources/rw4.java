// default package

import org.telegram.tgnet.TLEnumObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class rw4 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rw4(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        k8d k8dVar = null;
        long j = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((ji) obj3).a(((xw4) obj4).b(j), (bvb) obj2);
                break;
            case 1:
                ux5 ux5Var = (ux5) obj4;
                zce zceVar = (zce) obj3;
                wld wldVar = (wld) obj;
                bvb bvbVar = (bvb) obj2;
                if (wldVar instanceof xld) {
                    k8dVar = ((xld) wldVar).updates;
                    rd7.w1(ux5Var.a).d4(k8dVar, false);
                } else if (wldVar instanceof yld) {
                    pm.h3(new qx5(ux5Var, (yld) wldVar, this.b, (byte) 0));
                }
                pm.h3(new x95((Object) ux5Var, (Object) bvbVar, (Object) k8dVar, (Object) zceVar, (byte) 7));
                break;
            case 2:
                rd7 rd7Var = (rd7) obj4;
                oo2 oo2Var = (oo2) obj3;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                bvb bvbVar2 = (bvb) obj2;
                if (tLEnumObject != null) {
                    rd7Var.h3(0, j, true);
                }
                oo2Var.a(tLEnumObject, bvbVar2);
                break;
            case 3:
                rd7 rd7Var2 = (rd7) obj4;
                oo2 oo2Var2 = (oo2) obj3;
                TLEnumObject tLEnumObject2 = (TLEnumObject) obj;
                bvb bvbVar3 = (bvb) obj2;
                if (tLEnumObject2 != null) {
                    rd7Var2.h3(0, j, true);
                }
                oo2Var2.a(tLEnumObject2, bvbVar3);
                break;
            case 4:
                ij6 ij6Var = (ij6) obj3;
                hgd hgdVar = (hgd) obj;
                bvb bvbVar4 = (bvb) obj2;
                ((bf) obj4).dismiss();
                if (bvbVar4 == null) {
                    ij6Var.a(Long.valueOf(j), hgdVar, null);
                    break;
                } else {
                    ij6Var.a(Long.valueOf(j), null, bvbVar4.text);
                    break;
                }
            case 5:
                yd9 yd9Var = (yd9) obj4;
                kxc kxcVar = (kxc) obj3;
                gsa gsaVar = (gsa) obj;
                o11 o11Var = (o11) obj2;
                o11Var.d();
                nva.u(yd9Var.a, gsaVar.a).f(gsaVar.b, kxcVar, this.b, null, true, new p((Object) yd9Var, (Object) o11Var, (Object) kxcVar, (byte) 27));
                break;
            default:
                ((zwa) obj4).U0((zef) obj3, this.b, (Boolean) obj, (String) obj2);
                break;
        }
    }

    public /* synthetic */ rw4(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
