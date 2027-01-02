// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class if1 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ if1(kf1 kf1Var, String str, int i, boolean z, wad wadVar, boolean z2) {
        this.f = kf1Var;
        this.d = str;
        this.b = i;
        this.c = z;
        this.g = wadVar;
        this.e = z2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                pm.h3(new jf1((kf1) obj2, this.d, tLObject, this.b, this.c, bvbVar, (wad) obj, this.e));
                break;
            default:
                pm.h3(new in7((eo7) obj2, tLObject, (ao7) obj, this.b, this.c, this.d, this.e));
                break;
        }
    }

    public /* synthetic */ if1(eo7 eo7Var, ao7 ao7Var, int i, boolean z, String str, boolean z2) {
        this.f = eo7Var;
        this.g = ao7Var;
        this.b = i;
        this.c = z;
        this.d = str;
        this.e = z2;
    }
}
