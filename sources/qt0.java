// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qt0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wt0 b;

    public /* synthetic */ qt0(wt0 wt0Var, byte b) {
        this.a = b;
        this.b = wt0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final wt0 wt0Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                gl.d3(new Runnable() { // from class: ot0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        wt0 wt0Var2 = wt0Var;
                        switch (b3) {
                            case 0:
                                wt0Var2.j = new ArrayList();
                                wt0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        wt0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    fg7.s1(wt0Var2.a).j4(wt0Var2.j, false);
                                    break;
                                }
                                break;
                            default:
                                int i2 = wt0Var2.a;
                                wt0Var2.l = new ArrayList();
                                wt0Var2.k = false;
                                if (tLObject2 instanceof TLRPC.messages_Chats) {
                                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                                    fg7.s1(i2).c4(messages_chats.chats, false);
                                    wt0Var2.l.addAll(messages_chats.chats);
                                }
                                or7.f(i2).k(or7.O3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                gl.d3(new Runnable() { // from class: ot0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        wt0 wt0Var2 = wt0Var;
                        switch (b32) {
                            case 0:
                                wt0Var2.j = new ArrayList();
                                wt0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        wt0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    fg7.s1(wt0Var2.a).j4(wt0Var2.j, false);
                                    break;
                                }
                                break;
                            default:
                                int i2 = wt0Var2.a;
                                wt0Var2.l = new ArrayList();
                                wt0Var2.k = false;
                                if (tLObject2 instanceof TLRPC.messages_Chats) {
                                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                                    fg7.s1(i2).c4(messages_chats.chats, false);
                                    wt0Var2.l.addAll(messages_chats.chats);
                                }
                                or7.f(i2).k(or7.O3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
