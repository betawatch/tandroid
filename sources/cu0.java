// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cu0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iu0 b;

    public /* synthetic */ cu0(iu0 iu0Var, byte b) {
        this.a = b;
        this.b = iu0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final iu0 iu0Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                ol.d3(new Runnable() { // from class: au0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        iu0 iu0Var2 = iu0Var;
                        switch (b3) {
                            case 0:
                                iu0Var2.j = new ArrayList();
                                iu0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        iu0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    zg7.s1(iu0Var2.a).i4(iu0Var2.j, false);
                                    break;
                                }
                                break;
                            default:
                                int i2 = iu0Var2.a;
                                iu0Var2.l = new ArrayList();
                                iu0Var2.k = false;
                                if (tLObject2 instanceof TLRPC.messages_Chats) {
                                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                                    zg7.s1(i2).b4(messages_chats.chats, false);
                                    iu0Var2.l.addAll(messages_chats.chats);
                                }
                                es7.f(i2).k(es7.O3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                ol.d3(new Runnable() { // from class: au0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        iu0 iu0Var2 = iu0Var;
                        switch (b32) {
                            case 0:
                                iu0Var2.j = new ArrayList();
                                iu0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        iu0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    zg7.s1(iu0Var2.a).i4(iu0Var2.j, false);
                                    break;
                                }
                                break;
                            default:
                                int i2 = iu0Var2.a;
                                iu0Var2.l = new ArrayList();
                                iu0Var2.k = false;
                                if (tLObject2 instanceof TLRPC.messages_Chats) {
                                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                                    zg7.s1(i2).b4(messages_chats.chats, false);
                                    iu0Var2.l.addAll(messages_chats.chats);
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
