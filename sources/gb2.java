// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gb2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ub2 b;

    public /* synthetic */ gb2(ub2 ub2Var, byte b) {
        this.a = b;
        this.b = ub2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ub2 ub2Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    bm.f3(new hb2(ub2Var, (byte) 3));
                    break;
                }
                break;
            case 1:
                final byte b2 = 0;
                bm.f3(new Runnable() { // from class: jb2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        ub2 ub2Var2 = ub2Var;
                        byte b4 = 0;
                        switch (b3) {
                            case 0:
                                ArrayList arrayList = ub2Var2.g0;
                                ub2Var2.e0 = false;
                                if (tLObject2 != null && ub2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        ub2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                                    for (int i2 = 0; i2 < tL_messages_chats.chats.size(); i2++) {
                                        nb nbVar = new nb(ub2Var2.getParentActivity(), new kb2(ub2Var2, b4), false, 0);
                                        TLRPC.Chat chat = tL_messages_chats.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != tL_messages_chats.chats.size() - 1) {
                                            z = false;
                                        }
                                        nbVar.a(chat, z);
                                        arrayList.add(nbVar);
                                        ub2Var2.y.addView(nbVar, h3f.o(-1, 72));
                                    }
                                    ub2Var2.i0();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    for (int i3 = 0; i3 < ub2Var2.Y.usernames.size(); i3++) {
                                        TLRPC.TL_username tL_username = ub2Var2.Y.usernames.get(i3);
                                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                                            tL_username.active = false;
                                        }
                                    }
                                }
                                ub2Var2.t0 = false;
                                bm.f3(new hb2(ub2Var2, (byte) 4));
                                break;
                        }
                    }
                });
                break;
            case 2:
                final byte b3 = 1;
                bm.f3(new Runnable() { // from class: jb2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        ub2 ub2Var2 = ub2Var;
                        byte b4 = 0;
                        switch (b32) {
                            case 0:
                                ArrayList arrayList = ub2Var2.g0;
                                ub2Var2.e0 = false;
                                if (tLObject2 != null && ub2Var2.getParentActivity() != null) {
                                    for (int i = 0; i < arrayList.size(); i++) {
                                        ub2Var2.n.removeView((View) arrayList.get(i));
                                    }
                                    arrayList.clear();
                                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                                    for (int i2 = 0; i2 < tL_messages_chats.chats.size(); i2++) {
                                        nb nbVar = new nb(ub2Var2.getParentActivity(), new kb2(ub2Var2, b4), false, 0);
                                        TLRPC.Chat chat = tL_messages_chats.chats.get(i2);
                                        boolean z = true;
                                        if (i2 != tL_messages_chats.chats.size() - 1) {
                                            z = false;
                                        }
                                        nbVar.a(chat, z);
                                        arrayList.add(nbVar);
                                        ub2Var2.y.addView(nbVar, h3f.o(-1, 72));
                                    }
                                    ub2Var2.i0();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    for (int i3 = 0; i3 < ub2Var2.Y.usernames.size(); i3++) {
                                        TLRPC.TL_username tL_username = ub2Var2.Y.usernames.get(i3);
                                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                                            tL_username.active = false;
                                        }
                                    }
                                }
                                ub2Var2.t0 = false;
                                bm.f3(new hb2(ub2Var2, (byte) 4));
                                break;
                        }
                    }
                });
                break;
            default:
                bm.f3(new kz1(ub2Var, tL_error, (byte) 24));
                break;
        }
    }
}
