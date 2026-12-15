// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nu0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tu0 b;

    public /* synthetic */ nu0(tu0 tu0Var, byte b) {
        this.a = b;
        this.b = tu0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final tu0 tu0Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                bm.f3(new Runnable() { // from class: lu0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        tu0 tu0Var2 = tu0Var;
                        switch (b3) {
                            case 0:
                                tu0Var2.j = new ArrayList();
                                tu0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        tu0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    lj7.s1(tu0Var2.a).k4(tu0Var2.j, false);
                                    break;
                                }
                                break;
                            default:
                                int i2 = tu0Var2.a;
                                tu0Var2.l = new ArrayList();
                                tu0Var2.k = false;
                                if (tLObject2 instanceof TLRPC.messages_Chats) {
                                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                                    lj7.s1(i2).d4(messages_chats.chats, false);
                                    tu0Var2.l.addAll(messages_chats.chats);
                                }
                                rv7.f(i2).k(rv7.Q3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                bm.f3(new Runnable() { // from class: lu0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        tu0 tu0Var2 = tu0Var;
                        switch (b32) {
                            case 0:
                                tu0Var2.j = new ArrayList();
                                tu0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        tu0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    lj7.s1(tu0Var2.a).k4(tu0Var2.j, false);
                                    break;
                                }
                                break;
                            default:
                                int i2 = tu0Var2.a;
                                tu0Var2.l = new ArrayList();
                                tu0Var2.k = false;
                                if (tLObject2 instanceof TLRPC.messages_Chats) {
                                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                                    lj7.s1(i2).d4(messages_chats.chats, false);
                                    tu0Var2.l.addAll(messages_chats.chats);
                                }
                                rv7.f(i2).k(rv7.Q3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
