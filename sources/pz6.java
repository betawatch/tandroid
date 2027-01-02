// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class pz6 implements xz6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yz6 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pz6(yz6 yz6Var, Object obj, byte b) {
        this.a = b;
        this.b = yz6Var;
        this.c = obj;
    }

    @Override // xz6
    public final void a(ey6 ey6Var) {
        byte b = this.a;
        Object obj = this.c;
        yz6 yz6Var = this.b;
        switch (b) {
            case 0:
                gz6 gz6Var = yz6Var.j;
                gz6Var.t();
                ((om2) obj).e(gz6Var.t);
                break;
            default:
                String str = ((xt6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    dog.g("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    break;
                } else {
                    gz6 gz6Var2 = yz6Var.j;
                    gz6Var2.t();
                    ej8 ej8Var = gz6Var2.t;
                    if (ej8Var.m0(17)) {
                        dze y0 = ej8Var.y0();
                        cze czeVar = new cze();
                        for (int i = 0; i < y0.o(); i++) {
                            if (TextUtils.equals(y0.m(i, czeVar, 0L).b.a, str)) {
                                ej8Var.O(i);
                                break;
                            }
                        }
                        break;
                    } else {
                        dog.g("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                        break;
                    }
                }
        }
    }
}
