// default package

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dv0 implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qw0 b;
    public final /* synthetic */ ow0 c;
    public final /* synthetic */ String d;

    public /* synthetic */ dv0(qw0 qw0Var, ow0 ow0Var, String str, byte b) {
        this.a = b;
        this.b = qw0Var;
        this.c = ow0Var;
        this.d = str;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        int i;
        uk7 uk7Var;
        byte b = this.a;
        String str = this.d;
        ow0 ow0Var = this.c;
        qw0 qw0Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) ekb.a((TL_keyboard.KeyboardButton) obj, TL_keyboard.TL_buttonTypeRequestPeer.class);
                qw0 qw0Var2 = this.b;
                ow0 ow0Var2 = this.c;
                String str2 = this.d;
                if (tL_buttonTypeRequestPeer == null) {
                    wqb wqbVar = qw0Var2.e;
                    if (tL_error == null) {
                        new d41(qw0Var2, wqbVar).f0("UNKNOWN_BUTTON", false);
                        qw0Var2.u(ow0Var2, "requested_chat_failed", qw0.x(str2, "req_id"));
                        break;
                    } else {
                        new d41(qw0Var2, wqbVar).g0(tL_error, false);
                        qw0Var2.u(ow0Var2, "requested_chat_failed", qw0.x(str2, "req_id"));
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
                            lv0 lv0Var = new lv0(qw0Var2, zArr, str2, tL_buttonTypeRequestPeer, ow0Var2);
                            uk7 uk7Var2 = uk7.p2;
                            e Q = LaunchActivity.Q();
                            if (Q == null) {
                                uk7Var = null;
                            } else {
                                uk7Var = uk7.p2;
                                if (uk7Var == null) {
                                    uk7 uk7Var3 = new uk7(Q, i, bool, bool2, lv0Var);
                                    uk7Var3.show();
                                    uk7.p2 = uk7Var3;
                                    uk7Var = uk7Var3;
                                }
                            }
                            if (uk7Var != null) {
                                uk7Var.setOnDismissListener(new mv0(qw0Var2, zArr, ow0Var2, str2));
                                break;
                            }
                        } else {
                            Bundle j = te4.j(15, "onlySelect", "dialogsType", true);
                            j.putLong("requestPeerBotId", qw0Var2.V.id);
                            try {
                                SerializedData serializedData = new SerializedData(tL_buttonTypeRequestPeer.peer_type.getObjectSize());
                                tL_buttonTypeRequestPeer.peer_type.serializeToStream(serializedData);
                                j.putByteArray("requestPeerType", serializedData.toByteArray());
                                serializedData.cleanup();
                            } catch (Exception e) {
                                fd4.g(e, true);
                            }
                            boolean[] zArr2 = new boolean[1];
                            sv0 sv0Var = new sv0(qw0Var2, j, zArr2, ow0Var2);
                            sv0Var.E2 = new lv0(qw0Var2, zArr2, str2, tL_buttonTypeRequestPeer, ow0Var2);
                            e S = LaunchActivity.S();
                            if (S != null) {
                                ch0 ch0Var = new ch0();
                                ch0Var.a = true;
                                S.showAsSheet(sv0Var, ch0Var);
                                break;
                            }
                        }
                    } else {
                        Context context = qw0Var2.getContext();
                        int i2 = qw0Var2.N;
                        TLRPC.User user = qw0Var2.V;
                        kv0 kv0Var = new kv0((Object) qw0Var2, (Object) ow0Var2, (Object) str2, (Object) tL_buttonTypeRequestPeer, (byte) 0);
                        wqb wqbVar2 = qw0Var2.e;
                        y13.e(context, i2, user, (TLRPC.TL_requestPeerTypeCreateBot) requestPeerType, false, kv0Var, wqbVar2, new d41(qw0Var2, wqbVar2));
                        break;
                    }
                }
                break;
            case 1:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates == null) {
                    wqb wqbVar3 = qw0Var.e;
                    if (tL_error2 == null) {
                        new d41(qw0Var, wqbVar3).f0("UNKNOWN_BUTTON", false);
                        qw0Var.u(ow0Var, "requested_chat_failed", qw0.x(str, "req_id"));
                        break;
                    } else {
                        new d41(qw0Var, wqbVar3).g0(tL_error2, false);
                        qw0Var.u(ow0Var, "requested_chat_failed", qw0.x(str, "req_id"));
                        break;
                    }
                } else {
                    ye7.t1(qw0Var.N).Z3(updates, false);
                    qw0Var.u(ow0Var, "requested_chat_sent", qw0.x(str, "req_id"));
                    break;
                }
            default:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates2 == null) {
                    wqb wqbVar4 = qw0Var.e;
                    if (tL_error3 == null) {
                        new d41(qw0Var, wqbVar4).f0("UNKNOWN_BUTTON", false);
                        qw0Var.u(ow0Var, "requested_chat_failed", qw0.x(str, "req_id"));
                        break;
                    } else {
                        new d41(qw0Var, wqbVar4).g0(tL_error3, false);
                        qw0Var.u(ow0Var, "requested_chat_failed", qw0.x(str, "req_id"));
                        break;
                    }
                } else {
                    ye7.t1(qw0Var.N).Z3(updates2, false);
                    qw0Var.u(ow0Var, "requested_chat_sent", qw0.x(str, "req_id"));
                    break;
                }
        }
    }
}
