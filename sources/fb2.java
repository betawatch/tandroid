// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fb2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tb2 b;

    public /* synthetic */ fb2(tb2 tb2Var, byte b) {
        this.a = b;
        this.b = tb2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final tb2 tb2Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    bm.g3(new gb2(tb2Var, (byte) 3));
                    break;
                }
                break;
            case 1:
                final byte b2 = 0;
                bm.g3(new Runnable() { // from class: ib2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        tb2 tb2Var2 = tb2Var;
                        byte b4 = 0;
                        switch (b3) {
                            case 0:
                                ArrayList arrayList = tb2Var2.g0;
                                tb2Var2.e0 = false;
                                if (tLObject2 != null && tb2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        tb2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                                    for (int i2 = 0; i2 < tL_messages_chats.chats.size(); i2++) {
                                        nb nbVar = new nb(tb2Var2.getParentActivity(), new jb2(tb2Var2, b4), false, 0);
                                        TLRPC.Chat chat = tL_messages_chats.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != tL_messages_chats.chats.size() - 1) {
                                            z = false;
                                        }
                                        nbVar.a(chat, z);
                                        arrayList.add(nbVar);
                                        tb2Var2.y.addView(nbVar, n6f.o(-1, 72));
                                    }
                                    tb2Var2.i0();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    for (int i3 = 0; i3 < tb2Var2.Y.usernames.size(); i3++) {
                                        TLRPC.TL_username tL_username = tb2Var2.Y.usernames.get(i3);
                                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                                            tL_username.active = false;
                                        }
                                    }
                                }
                                tb2Var2.u0 = false;
                                bm.g3(new gb2(tb2Var2, (byte) 4));
                                break;
                        }
                    }
                });
                break;
            case 2:
                final byte b3 = 1;
                bm.g3(new Runnable() { // from class: ib2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        tb2 tb2Var2 = tb2Var;
                        byte b4 = 0;
                        switch (b32) {
                            case 0:
                                ArrayList arrayList = tb2Var2.g0;
                                tb2Var2.e0 = false;
                                if (tLObject2 != null && tb2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        tb2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                                    for (int i2 = 0; i2 < tL_messages_chats.chats.size(); i2++) {
                                        nb nbVar = new nb(tb2Var2.getParentActivity(), new jb2(tb2Var2, b4), false, 0);
                                        TLRPC.Chat chat = tL_messages_chats.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != tL_messages_chats.chats.size() - 1) {
                                            z = false;
                                        }
                                        nbVar.a(chat, z);
                                        arrayList.add(nbVar);
                                        tb2Var2.y.addView(nbVar, n6f.o(-1, 72));
                                    }
                                    tb2Var2.i0();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    for (int i3 = 0; i3 < tb2Var2.Y.usernames.size(); i3++) {
                                        TLRPC.TL_username tL_username = tb2Var2.Y.usernames.get(i3);
                                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                                            tL_username.active = false;
                                        }
                                    }
                                }
                                tb2Var2.u0 = false;
                                bm.g3(new gb2(tb2Var2, (byte) 4));
                                break;
                        }
                    }
                });
                break;
            default:
                bm.g3(new dz1(tb2Var, tL_error, (byte) 24));
                break;
        }
    }
}
