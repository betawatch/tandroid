// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class iu0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ou0 b;

    public /* synthetic */ iu0(ou0 ou0Var, byte b) {
        this.a = b;
        this.b = ou0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ou0 ou0Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                ul.e3(new Runnable() { // from class: gu0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        ou0 ou0Var2 = ou0Var;
                        switch (b3) {
                            case 0:
                                ou0Var2.j = new ArrayList();
                                ou0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        ou0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    qh7.s1(ou0Var2.a).k4(ou0Var2.j, false);
                                    break;
                                }
                                break;
                            default:
                                int i2 = ou0Var2.a;
                                ou0Var2.l = new ArrayList();
                                ou0Var2.k = false;
                                if (tLObject2 instanceof TLRPC.messages_Chats) {
                                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                                    qh7.s1(i2).d4(messages_chats.chats, false);
                                    ou0Var2.l.addAll(messages_chats.chats);
                                }
                                yt7.f(i2).k(yt7.Q3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                ul.e3(new Runnable() { // from class: gu0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        ou0 ou0Var2 = ou0Var;
                        switch (b32) {
                            case 0:
                                ou0Var2.j = new ArrayList();
                                ou0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        ou0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    qh7.s1(ou0Var2.a).k4(ou0Var2.j, false);
                                    break;
                                }
                                break;
                            default:
                                int i2 = ou0Var2.a;
                                ou0Var2.l = new ArrayList();
                                ou0Var2.k = false;
                                if (tLObject2 instanceof TLRPC.messages_Chats) {
                                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                                    qh7.s1(i2).d4(messages_chats.chats, false);
                                    ou0Var2.l.addAll(messages_chats.chats);
                                }
                                yt7.f(i2).k(yt7.Q3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
