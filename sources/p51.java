// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class p51 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r51 b;

    public /* synthetic */ p51(r51 r51Var, byte b) {
        this.a = b;
        this.b = r51Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        final r51 r51Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                pm.h3(new Runnable() { // from class: o51
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        r51 r51Var2 = r51Var;
                        switch (b3) {
                            case 0:
                                int i = r51Var2.a;
                                if (tLObject2 instanceof cib) {
                                    cib cibVar = (cib) tLObject2;
                                    r51Var2.b.add(cibVar);
                                    jq7.f(i).k(128, new Object[0]);
                                    jq7.f(i).k(jq7.M1, cibVar);
                                    r51Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = r51Var2.b;
                                int i2 = r51Var2.a;
                                if (tLObject2 instanceof zdd) {
                                    zdd zddVar = (zdd) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(zddVar.links);
                                    rd7.w1(i2).o4(zddVar.users, false);
                                    rd7.w1(i2).h4(zddVar.chats, false);
                                    hg7.c0(i2).s1(zddVar.users, zddVar.chats, true, true);
                                    jq7.f(i2).k(128, new Object[0]);
                                    r51Var2.f();
                                } else {
                                    xc4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                r51Var2.c = false;
                                r51Var2.d = true;
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                pm.h3(new Runnable() { // from class: o51
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        r51 r51Var2 = r51Var;
                        switch (b32) {
                            case 0:
                                int i = r51Var2.a;
                                if (tLObject2 instanceof cib) {
                                    cib cibVar = (cib) tLObject2;
                                    r51Var2.b.add(cibVar);
                                    jq7.f(i).k(128, new Object[0]);
                                    jq7.f(i).k(jq7.M1, cibVar);
                                    r51Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = r51Var2.b;
                                int i2 = r51Var2.a;
                                if (tLObject2 instanceof zdd) {
                                    zdd zddVar = (zdd) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(zddVar.links);
                                    rd7.w1(i2).o4(zddVar.users, false);
                                    rd7.w1(i2).h4(zddVar.chats, false);
                                    hg7.c0(i2).s1(zddVar.users, zddVar.chats, true, true);
                                    jq7.f(i2).k(128, new Object[0]);
                                    r51Var2.f();
                                } else {
                                    xc4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                r51Var2.c = false;
                                r51Var2.d = true;
                                break;
                        }
                    }
                });
                break;
        }
    }
}
