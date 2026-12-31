// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ku0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qu0 b;

    public /* synthetic */ ku0(qu0 qu0Var, byte b) {
        this.a = b;
        this.b = qu0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        final qu0 qu0Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                pm.h3(new Runnable() { // from class: iu0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        qu0 qu0Var2 = qu0Var;
                        switch (b3) {
                            case 0:
                                qu0Var2.j = new ArrayList();
                                qu0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        qu0Var2.j.add((s8d) vector.objects.get(i));
                                    }
                                    gg7.w1(qu0Var2.a).o4(qu0Var2.j, false);
                                    break;
                                }
                                break;
                            default:
                                int i2 = qu0Var2.a;
                                qu0Var2.l = new ArrayList();
                                qu0Var2.k = false;
                                if (tLObject2 instanceof vld) {
                                    vld vldVar = (vld) tLObject2;
                                    gg7.w1(i2).h4(vldVar.chats, false);
                                    qu0Var2.l.addAll(vldVar.chats);
                                }
                                ws7.f(i2).k(ws7.T3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                pm.h3(new Runnable() { // from class: iu0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        qu0 qu0Var2 = qu0Var;
                        switch (b32) {
                            case 0:
                                qu0Var2.j = new ArrayList();
                                qu0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        qu0Var2.j.add((s8d) vector.objects.get(i));
                                    }
                                    gg7.w1(qu0Var2.a).o4(qu0Var2.j, false);
                                    break;
                                }
                                break;
                            default:
                                int i2 = qu0Var2.a;
                                qu0Var2.l = new ArrayList();
                                qu0Var2.k = false;
                                if (tLObject2 instanceof vld) {
                                    vld vldVar = (vld) tLObject2;
                                    gg7.w1(i2).h4(vldVar.chats, false);
                                    qu0Var2.l.addAll(vldVar.chats);
                                }
                                ws7.f(i2).k(ws7.T3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
