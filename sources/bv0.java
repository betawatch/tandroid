// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class bv0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hv0 b;

    public /* synthetic */ bv0(hv0 hv0Var, byte b) {
        this.a = b;
        this.b = hv0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final hv0 hv0Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                cm.f3(new Runnable() { // from class: zu0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        hv0 hv0Var2 = hv0Var;
                        switch (b3) {
                            case 0:
                                hv0Var2.j = new ArrayList();
                                hv0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        hv0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    ep7.s1(hv0Var2.a).k4(hv0Var2.j, false);
                                    break;
                                }
                                break;
                            default:
                                int i2 = hv0Var2.a;
                                hv0Var2.l = new ArrayList();
                                hv0Var2.k = false;
                                if (tLObject2 instanceof TLRPC.messages_Chats) {
                                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                                    ep7.s1(i2).d4(messages_chats.chats, false);
                                    hv0Var2.l.addAll(messages_chats.chats);
                                }
                                v18.f(i2).k(v18.Q3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                cm.f3(new Runnable() { // from class: zu0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        hv0 hv0Var2 = hv0Var;
                        switch (b32) {
                            case 0:
                                hv0Var2.j = new ArrayList();
                                hv0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        hv0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    ep7.s1(hv0Var2.a).k4(hv0Var2.j, false);
                                    break;
                                }
                                break;
                            default:
                                int i2 = hv0Var2.a;
                                hv0Var2.l = new ArrayList();
                                hv0Var2.k = false;
                                if (tLObject2 instanceof TLRPC.messages_Chats) {
                                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                                    ep7.s1(i2).d4(messages_chats.chats, false);
                                    hv0Var2.l.addAll(messages_chats.chats);
                                }
                                v18.f(i2).k(v18.Q3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
