// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class hu0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nu0 b;

    public /* synthetic */ hu0(nu0 nu0Var, byte b) {
        this.a = b;
        this.b = nu0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        final nu0 nu0Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                pm.h3(new Runnable() { // from class: fu0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        nu0 nu0Var2 = nu0Var;
                        switch (b3) {
                            case 0:
                                nu0Var2.j = new ArrayList();
                                nu0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        nu0Var2.j.add((w8d) vector.objects.get(i));
                                    }
                                    rd7.w1(nu0Var2.a).o4(nu0Var2.j, false);
                                    break;
                                }
                                break;
                            default:
                                int i2 = nu0Var2.a;
                                nu0Var2.l = new ArrayList();
                                nu0Var2.k = false;
                                if (tLObject2 instanceof zld) {
                                    zld zldVar = (zld) tLObject2;
                                    rd7.w1(i2).h4(zldVar.chats, false);
                                    nu0Var2.l.addAll(zldVar.chats);
                                }
                                jq7.f(i2).k(jq7.T3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                pm.h3(new Runnable() { // from class: fu0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        nu0 nu0Var2 = nu0Var;
                        switch (b32) {
                            case 0:
                                nu0Var2.j = new ArrayList();
                                nu0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        nu0Var2.j.add((w8d) vector.objects.get(i));
                                    }
                                    rd7.w1(nu0Var2.a).o4(nu0Var2.j, false);
                                    break;
                                }
                                break;
                            default:
                                int i2 = nu0Var2.a;
                                nu0Var2.l = new ArrayList();
                                nu0Var2.k = false;
                                if (tLObject2 instanceof zld) {
                                    zld zldVar = (zld) tLObject2;
                                    rd7.w1(i2).h4(zldVar.chats, false);
                                    nu0Var2.l.addAll(zldVar.chats);
                                }
                                jq7.f(i2).k(jq7.T3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
