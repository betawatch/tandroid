// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class u57 implements c67 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d67 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ u57(d67 d67Var, Object obj, byte b) {
        this.a = b;
        this.b = d67Var;
        this.c = obj;
    }

    @Override // c67
    public final void a(j47 j47Var) {
        byte b = this.a;
        Object obj = this.c;
        d67 d67Var = this.b;
        switch (b) {
            case 0:
                l57 l57Var = d67Var.j;
                l57Var.t();
                ((yo2) obj).e(l57Var.t);
                break;
            default:
                String str = ((c07) obj).a;
                if (TextUtils.isEmpty(str)) {
                    tgg.g("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    break;
                } else {
                    l57 l57Var2 = d67Var.j;
                    l57Var2.t();
                    sq8 sq8Var = l57Var2.t;
                    if (sq8Var.m0(17)) {
                        dqe y0 = sq8Var.y0();
                        cqe cqeVar = new cqe();
                        for (int i = 0; i < y0.o(); i++) {
                            if (TextUtils.equals(y0.m(i, cqeVar, 0L).b.a, str)) {
                                sq8Var.O(i);
                                break;
                            }
                        }
                        break;
                    } else {
                        tgg.g("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                        break;
                    }
                }
        }
    }
}
