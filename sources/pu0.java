// default package

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pu0 implements ohc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw0 b;
    public final /* synthetic */ aw0 c;
    public final /* synthetic */ String d;

    public /* synthetic */ pu0(cw0 cw0Var, aw0 aw0Var, String str, byte b) {
        this.a = b;
        this.b = cw0Var;
        this.c = aw0Var;
        this.d = str;
    }

    @Override // ohc
    public final void a(Object obj, Object obj2) {
        int i;
        bm7 bm7Var;
        byte b = this.a;
        String str = this.d;
        aw0 aw0Var = this.c;
        cw0 cw0Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) hmb.a((TL_keyboard.KeyboardButton) obj, TL_keyboard.TL_buttonTypeRequestPeer.class);
                cw0 cw0Var2 = this.b;
                aw0 aw0Var2 = this.c;
                String str2 = this.d;
                if (tL_buttonTypeRequestPeer == null) {
                    atb atbVar = cw0Var2.e;
                    if (tL_error == null) {
                        new p31(cw0Var2, atbVar).f0("UNKNOWN_BUTTON", false);
                        cw0Var2.u(aw0Var2, "requested_chat_failed", cw0.x(str2, "req_id"));
                        break;
                    } else {
                        new p31(cw0Var2, atbVar).g0(tL_error, false);
                        cw0Var2.u(aw0Var2, "requested_chat_failed", cw0.x(str2, "req_id"));
                        break;
                    }
                } else {
                    TLRPC.RequestPeerType requestPeerType = tL_buttonTypeRequestPeer.peer_type;
                    if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeCreateBot)) {
                        if ((requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) && (i = tL_buttonTypeRequestPeer.max_quantity) > 1) {
                            TLRPC.TL_requestPeerTypeUser tL_requestPeerTypeUser = (TLRPC.TL_requestPeerTypeUser) requestPeerType;
                            boolean[] zArr = new boolean[1];
                            Boolean bool = tL_requestPeerTypeUser.bot;
                            Boolean bool2 = tL_requestPeerTypeUser.premium;
                            xu0 xu0Var = new xu0(cw0Var2, zArr, str2, tL_buttonTypeRequestPeer, aw0Var2);
                            bm7 bm7Var2 = bm7.l2;
                            e Q = LaunchActivity.Q();
                            if (Q == null) {
                                bm7Var = null;
                            } else {
                                bm7Var = bm7.l2;
                                if (bm7Var == null) {
                                    bm7 bm7Var3 = new bm7(Q, i, bool, bool2, xu0Var);
                                    bm7Var3.show();
                                    bm7.l2 = bm7Var3;
                                    bm7Var = bm7Var3;
                                }
                            }
                            if (bm7Var != null) {
                                bm7Var.setOnDismissListener(new yu0(cw0Var2, zArr, aw0Var2, str2));
                                break;
                            }
                        } else {
                            Bundle j = nf4.j(15, "onlySelect", "dialogsType", true);
                            j.putLong("requestPeerBotId", cw0Var2.V.id);
                            try {
                                SerializedData serializedData = new SerializedData(tL_buttonTypeRequestPeer.peer_type.getObjectSize());
                                tL_buttonTypeRequestPeer.peer_type.serializeToStream(serializedData);
                                j.putByteArray("requestPeerType", serializedData.toByteArray());
                                serializedData.cleanup();
                            } catch (Exception e) {
                                zd4.g(e, true);
                            }
                            boolean[] zArr2 = new boolean[1];
                            ev0 ev0Var = new ev0(cw0Var2, j, zArr2, aw0Var2);
                            ev0Var.E2 = new xu0(cw0Var2, zArr2, str2, tL_buttonTypeRequestPeer, aw0Var2);
                            e S = LaunchActivity.S();
                            if (S != null) {
                                lg0 lg0Var = new lg0();
                                lg0Var.a = true;
                                S.showAsSheet(ev0Var, lg0Var);
                                break;
                            }
                        }
                    } else {
                        Context context = cw0Var2.getContext();
                        int i2 = cw0Var2.N;
                        TLRPC.User user = cw0Var2.V;
                        wu0 wu0Var = new wu0((Object) cw0Var2, (Object) aw0Var2, (Object) str2, (Object) tL_buttonTypeRequestPeer, (byte) 0);
                        atb atbVar2 = cw0Var2.e;
                        w13.e(context, i2, user, (TLRPC.TL_requestPeerTypeCreateBot) requestPeerType, false, wu0Var, atbVar2, new p31(cw0Var2, atbVar2));
                        break;
                    }
                }
                break;
            case 1:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates == null) {
                    atb atbVar3 = cw0Var.e;
                    if (tL_error2 == null) {
                        new p31(cw0Var, atbVar3).f0("UNKNOWN_BUTTON", false);
                        cw0Var.u(aw0Var, "requested_chat_failed", cw0.x(str, "req_id"));
                        break;
                    } else {
                        new p31(cw0Var, atbVar3).g0(tL_error2, false);
                        cw0Var.u(aw0Var, "requested_chat_failed", cw0.x(str, "req_id"));
                        break;
                    }
                } else {
                    fg7.s1(cw0Var.N).Y3(updates, false);
                    cw0Var.u(aw0Var, "requested_chat_sent", cw0.x(str, "req_id"));
                    break;
                }
            default:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates2 == null) {
                    atb atbVar4 = cw0Var.e;
                    if (tL_error3 == null) {
                        new p31(cw0Var, atbVar4).f0("UNKNOWN_BUTTON", false);
                        cw0Var.u(aw0Var, "requested_chat_failed", cw0.x(str, "req_id"));
                        break;
                    } else {
                        new p31(cw0Var, atbVar4).g0(tL_error3, false);
                        cw0Var.u(aw0Var, "requested_chat_failed", cw0.x(str, "req_id"));
                        break;
                    }
                } else {
                    fg7.s1(cw0Var.N).Y3(updates2, false);
                    cw0Var.u(aw0Var, "requested_chat_sent", cw0.x(str, "req_id"));
                    break;
                }
        }
    }
}
