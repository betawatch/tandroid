// default package

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class hv0 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uw0 b;
    public final /* synthetic */ sw0 c;
    public final /* synthetic */ String d;

    public /* synthetic */ hv0(uw0 uw0Var, sw0 sw0Var, String str, byte b) {
        this.a = b;
        this.b = uw0Var;
        this.c = sw0Var;
        this.d = str;
    }

    @Override // fkc
    public final void a(Object obj, Object obj2) {
        int i;
        in7 in7Var;
        byte b = this.a;
        String str = this.d;
        sw0 sw0Var = this.c;
        uw0 uw0Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) vob.a((TL_keyboard.KeyboardButton) obj, TL_keyboard.TL_buttonTypeRequestPeer.class);
                uw0 uw0Var2 = this.b;
                sw0 sw0Var2 = this.c;
                String str2 = this.d;
                if (tL_buttonTypeRequestPeer == null) {
                    nvb nvbVar = uw0Var2.e;
                    if (tL_error == null) {
                        new h41(uw0Var2, nvbVar).f0("UNKNOWN_BUTTON", false);
                        uw0Var2.u(sw0Var2, "requested_chat_failed", uw0.x(str2, "req_id"));
                        break;
                    } else {
                        new h41(uw0Var2, nvbVar).g0(tL_error, false);
                        uw0Var2.u(sw0Var2, "requested_chat_failed", uw0.x(str2, "req_id"));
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
                            pv0 pv0Var = new pv0(uw0Var2, zArr, str2, tL_buttonTypeRequestPeer, sw0Var2);
                            in7 in7Var2 = in7.l2;
                            e Q = LaunchActivity.Q();
                            if (Q == null) {
                                in7Var = null;
                            } else {
                                in7Var = in7.l2;
                                if (in7Var == null) {
                                    in7 in7Var3 = new in7(Q, i, bool, bool2, pv0Var);
                                    in7Var3.show();
                                    in7.l2 = in7Var3;
                                    in7Var = in7Var3;
                                }
                            }
                            if (in7Var != null) {
                                in7Var.setOnDismissListener(new qv0(uw0Var2, zArr, sw0Var2, str2));
                                break;
                            }
                        } else {
                            Bundle j = xg4.j(15, "onlySelect", "dialogsType", true);
                            j.putLong("requestPeerBotId", uw0Var2.V.id);
                            try {
                                SerializedData serializedData = new SerializedData(tL_buttonTypeRequestPeer.peer_type.getObjectSize());
                                tL_buttonTypeRequestPeer.peer_type.serializeToStream(serializedData);
                                j.putByteArray("requestPeerType", serializedData.toByteArray());
                                serializedData.cleanup();
                            } catch (Exception e) {
                                if4.g(e, true);
                            }
                            boolean[] zArr2 = new boolean[1];
                            wv0 wv0Var = new wv0(uw0Var2, j, zArr2, sw0Var2);
                            wv0Var.E2 = new pv0(uw0Var2, zArr2, str2, tL_buttonTypeRequestPeer, sw0Var2);
                            e S = LaunchActivity.S();
                            if (S != null) {
                                eh0 eh0Var = new eh0();
                                eh0Var.a = true;
                                S.showAsSheet(wv0Var, eh0Var);
                                break;
                            }
                        }
                    } else {
                        Context context = uw0Var2.getContext();
                        int i2 = uw0Var2.N;
                        TLRPC.User user = uw0Var2.V;
                        ov0 ov0Var = new ov0((Object) uw0Var2, (Object) sw0Var2, (Object) str2, (Object) tL_buttonTypeRequestPeer, (byte) 0);
                        nvb nvbVar2 = uw0Var2.e;
                        u23.e(context, i2, user, (TLRPC.TL_requestPeerTypeCreateBot) requestPeerType, false, ov0Var, nvbVar2, new h41(uw0Var2, nvbVar2));
                        break;
                    }
                }
                break;
            case 1:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates == null) {
                    nvb nvbVar3 = uw0Var.e;
                    if (tL_error2 == null) {
                        new h41(uw0Var, nvbVar3).f0("UNKNOWN_BUTTON", false);
                        uw0Var.u(sw0Var, "requested_chat_failed", uw0.x(str, "req_id"));
                        break;
                    } else {
                        new h41(uw0Var, nvbVar3).g0(tL_error2, false);
                        uw0Var.u(sw0Var, "requested_chat_failed", uw0.x(str, "req_id"));
                        break;
                    }
                } else {
                    qh7.s1(uw0Var.N).Z3(updates, false);
                    uw0Var.u(sw0Var, "requested_chat_sent", uw0.x(str, "req_id"));
                    break;
                }
            default:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates2 == null) {
                    nvb nvbVar4 = uw0Var.e;
                    if (tL_error3 == null) {
                        new h41(uw0Var, nvbVar4).f0("UNKNOWN_BUTTON", false);
                        uw0Var.u(sw0Var, "requested_chat_failed", uw0.x(str, "req_id"));
                        break;
                    } else {
                        new h41(uw0Var, nvbVar4).g0(tL_error3, false);
                        uw0Var.u(sw0Var, "requested_chat_failed", uw0.x(str, "req_id"));
                        break;
                    }
                } else {
                    qh7.s1(uw0Var.N).Z3(updates2, false);
                    uw0Var.u(sw0Var, "requested_chat_sent", uw0.x(str, "req_id"));
                    break;
                }
        }
    }
}
