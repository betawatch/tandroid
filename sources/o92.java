// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o92 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ca2 b;

    public /* synthetic */ o92(ca2 ca2Var, byte b) {
        this.a = b;
        this.b = ca2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ca2 ca2Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    hl.d3(new p92(ca2Var, (byte) 3));
                    break;
                }
                break;
            case 1:
                final byte b2 = 0;
                hl.d3(new Runnable() { // from class: r92
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        ca2 ca2Var2 = ca2Var;
                        byte b4 = 0;
                        switch (b3) {
                            case 0:
                                ArrayList arrayList = ca2Var2.g0;
                                ca2Var2.e0 = false;
                                if (tLObject2 != null && ca2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        ca2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                                    for (int i2 = 0; i2 < tL_messages_chats.chats.size(); i2++) {
                                        kb kbVar = new kb(ca2Var2.getParentActivity(), new s92(ca2Var2, b4), false, 0);
                                        TLRPC.Chat chat = tL_messages_chats.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != tL_messages_chats.chats.size() - 1) {
                                            z = false;
                                        }
                                        kbVar.a(chat, z);
                                        arrayList.add(kbVar);
                                        ca2Var2.y.addView(kbVar, rwe.o(-1, 72));
                                    }
                                    ca2Var2.g0();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    for (int i3 = 0; i3 < ca2Var2.Y.usernames.size(); i3++) {
                                        TLRPC.TL_username tL_username = ca2Var2.Y.usernames.get(i3);
                                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                                            tL_username.active = false;
                                        }
                                    }
                                }
                                ca2Var2.t0 = false;
                                hl.d3(new p92(ca2Var2, (byte) 4));
                                break;
                        }
                    }
                });
                break;
            case 2:
                final byte b3 = 1;
                hl.d3(new Runnable() { // from class: r92
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        ca2 ca2Var2 = ca2Var;
                        byte b4 = 0;
                        switch (b32) {
                            case 0:
                                ArrayList arrayList = ca2Var2.g0;
                                ca2Var2.e0 = false;
                                if (tLObject2 != null && ca2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        ca2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                                    for (int i2 = 0; i2 < tL_messages_chats.chats.size(); i2++) {
                                        kb kbVar = new kb(ca2Var2.getParentActivity(), new s92(ca2Var2, b4), false, 0);
                                        TLRPC.Chat chat = tL_messages_chats.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != tL_messages_chats.chats.size() - 1) {
                                            z = false;
                                        }
                                        kbVar.a(chat, z);
                                        arrayList.add(kbVar);
                                        ca2Var2.y.addView(kbVar, rwe.o(-1, 72));
                                    }
                                    ca2Var2.g0();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    for (int i3 = 0; i3 < ca2Var2.Y.usernames.size(); i3++) {
                                        TLRPC.TL_username tL_username = ca2Var2.Y.usernames.get(i3);
                                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                                            tL_username.active = false;
                                        }
                                    }
                                }
                                ca2Var2.t0 = false;
                                hl.d3(new p92(ca2Var2, (byte) 4));
                                break;
                        }
                    }
                });
                break;
            default:
                hl.d3(new gy1(ca2Var, tL_error, (byte) 26));
                break;
        }
    }
}
