// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g61 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i61 b;

    public /* synthetic */ g61(i61 i61Var, byte b) {
        this.a = b;
        this.b = i61Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final i61 i61Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                nm.h3(new Runnable() { // from class: f61
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        i61 i61Var2 = i61Var;
                        switch (b3) {
                            case 0:
                                int i = i61Var2.a;
                                if (tLObject2 instanceof wrb) {
                                    wrb wrbVar = (wrb) tLObject2;
                                    i61Var2.b.add(wrbVar);
                                    yv7.f(i).k(128, new Object[0]);
                                    yv7.f(i).k(yv7.M1, wrbVar);
                                    i61Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = i61Var2.b;
                                int i2 = i61Var2.a;
                                if (tLObject2 instanceof a3d) {
                                    a3d a3dVar = (a3d) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(a3dVar.links);
                                    gj7.w1(i2).q4(a3dVar.users, false);
                                    gj7.w1(i2).j4(a3dVar.chats, false);
                                    xl7.b0(i2).r1(a3dVar.users, a3dVar.chats, true, true);
                                    yv7.f(i2).k(128, new Object[0]);
                                    i61Var2.f();
                                } else {
                                    tg4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                i61Var2.c = false;
                                i61Var2.d = true;
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                nm.h3(new Runnable() { // from class: f61
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        i61 i61Var2 = i61Var;
                        switch (b32) {
                            case 0:
                                int i = i61Var2.a;
                                if (tLObject2 instanceof wrb) {
                                    wrb wrbVar = (wrb) tLObject2;
                                    i61Var2.b.add(wrbVar);
                                    yv7.f(i).k(128, new Object[0]);
                                    yv7.f(i).k(yv7.M1, wrbVar);
                                    i61Var2.f();
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList = i61Var2.b;
                                int i2 = i61Var2.a;
                                if (tLObject2 instanceof a3d) {
                                    a3d a3dVar = (a3d) tLObject2;
                                    arrayList.clear();
                                    arrayList.addAll(a3dVar.links);
                                    gj7.w1(i2).q4(a3dVar.users, false);
                                    gj7.w1(i2).j4(a3dVar.chats, false);
                                    xl7.b0(i2).r1(a3dVar.users, a3dVar.chats, true, true);
                                    yv7.f(i2).k(128, new Object[0]);
                                    i61Var2.f();
                                } else {
                                    tg4.g(new RuntimeException("Unexpected response from server!"), true);
                                }
                                i61Var2.c = false;
                                i61Var2.d = true;
                                break;
                        }
                    }
                });
                break;
        }
    }
}
