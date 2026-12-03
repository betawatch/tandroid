// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class du0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ju0 b;

    public /* synthetic */ du0(ju0 ju0Var, byte b) {
        this.a = b;
        this.b = ju0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ju0 ju0Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                pl.e3(new Runnable() { // from class: bu0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        ju0 ju0Var2 = ju0Var;
                        switch (b3) {
                            case 0:
                                ju0Var2.j = new ArrayList();
                                ju0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        ju0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    ah7.s1(ju0Var2.a).k4(ju0Var2.j, false);
                                    break;
                                }
                                break;
                            default:
                                int i2 = ju0Var2.a;
                                ju0Var2.l = new ArrayList();
                                ju0Var2.k = false;
                                if (tLObject2 instanceof TLRPC.messages_Chats) {
                                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                                    ah7.s1(i2).d4(messages_chats.chats, false);
                                    ju0Var2.l.addAll(messages_chats.chats);
                                }
                                es7.f(i2).k(es7.O3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                pl.e3(new Runnable() { // from class: bu0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        ju0 ju0Var2 = ju0Var;
                        switch (b32) {
                            case 0:
                                ju0Var2.j = new ArrayList();
                                ju0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        ju0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    ah7.s1(ju0Var2.a).k4(ju0Var2.j, false);
                                    break;
                                }
                                break;
                            default:
                                int i2 = ju0Var2.a;
                                ju0Var2.l = new ArrayList();
                                ju0Var2.k = false;
                                if (tLObject2 instanceof TLRPC.messages_Chats) {
                                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                                    ah7.s1(i2).d4(messages_chats.chats, false);
                                    ju0Var2.l.addAll(messages_chats.chats);
                                }
                                es7.f(i2).k(es7.O3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
