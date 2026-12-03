// default package

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cv0 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pw0 b;
    public final /* synthetic */ nw0 c;
    public final /* synthetic */ String d;

    public /* synthetic */ cv0(pw0 pw0Var, nw0 nw0Var, String str, byte b) {
        this.a = b;
        this.b = pw0Var;
        this.c = nw0Var;
        this.d = str;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        int i;
        rm7 rm7Var;
        byte b = this.a;
        String str = this.d;
        nw0 nw0Var = this.c;
        pw0 pw0Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) anb.a((TL_keyboard.KeyboardButton) obj, TL_keyboard.TL_buttonTypeRequestPeer.class);
                pw0 pw0Var2 = this.b;
                nw0 nw0Var2 = this.c;
                String str2 = this.d;
                if (tL_buttonTypeRequestPeer == null) {
                    stb stbVar = pw0Var2.e;
                    if (tL_error == null) {
                        new c41(pw0Var2, stbVar).f0("UNKNOWN_BUTTON", false);
                        pw0Var2.u(nw0Var2, "requested_chat_failed", pw0.x(str2, "req_id"));
                        break;
                    } else {
                        new c41(pw0Var2, stbVar).g0(tL_error, false);
                        pw0Var2.u(nw0Var2, "requested_chat_failed", pw0.x(str2, "req_id"));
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
                            kv0 kv0Var = new kv0(pw0Var2, zArr, str2, tL_buttonTypeRequestPeer, nw0Var2);
                            rm7 rm7Var2 = rm7.l2;
                            e Q = LaunchActivity.Q();
                            if (Q == null) {
                                rm7Var = null;
                            } else {
                                rm7Var = rm7.l2;
                                if (rm7Var == null) {
                                    rm7 rm7Var3 = new rm7(Q, i, bool, bool2, kv0Var);
                                    rm7Var3.show();
                                    rm7.l2 = rm7Var3;
                                    rm7Var = rm7Var3;
                                }
                            }
                            if (rm7Var != null) {
                                rm7Var.setOnDismissListener(new lv0(pw0Var2, zArr, nw0Var2, str2));
                                break;
                            }
                        } else {
                            Bundle j = en4.j(15, "onlySelect", "dialogsType", true);
                            j.putLong("requestPeerBotId", pw0Var2.V.id);
                            try {
                                SerializedData serializedData = new SerializedData(tL_buttonTypeRequestPeer.peer_type.getObjectSize());
                                tL_buttonTypeRequestPeer.peer_type.serializeToStream(serializedData);
                                j.putByteArray("requestPeerType", serializedData.toByteArray());
                                serializedData.cleanup();
                            } catch (Exception e) {
                                ve4.g(e, true);
                            }
                            boolean[] zArr2 = new boolean[1];
                            rv0 rv0Var = new rv0(pw0Var2, j, zArr2, nw0Var2);
                            rv0Var.E2 = new kv0(pw0Var2, zArr2, str2, tL_buttonTypeRequestPeer, nw0Var2);
                            e S = LaunchActivity.S();
                            if (S != null) {
                                zg0 zg0Var = new zg0();
                                zg0Var.a = true;
                                S.showAsSheet(rv0Var, zg0Var);
                                break;
                            }
                        }
                    } else {
                        Context context = pw0Var2.getContext();
                        int i2 = pw0Var2.N;
                        TLRPC.User user = pw0Var2.V;
                        jv0 jv0Var = new jv0((Object) pw0Var2, (Object) nw0Var2, (Object) str2, (Object) tL_buttonTypeRequestPeer, (byte) 0);
                        stb stbVar2 = pw0Var2.e;
                        q23.e(context, i2, user, (TLRPC.TL_requestPeerTypeCreateBot) requestPeerType, false, jv0Var, stbVar2, new c41(pw0Var2, stbVar2));
                        break;
                    }
                }
                break;
            case 1:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates == null) {
                    stb stbVar3 = pw0Var.e;
                    if (tL_error2 == null) {
                        new c41(pw0Var, stbVar3).f0("UNKNOWN_BUTTON", false);
                        pw0Var.u(nw0Var, "requested_chat_failed", pw0.x(str, "req_id"));
                        break;
                    } else {
                        new c41(pw0Var, stbVar3).g0(tL_error2, false);
                        pw0Var.u(nw0Var, "requested_chat_failed", pw0.x(str, "req_id"));
                        break;
                    }
                } else {
                    ah7.s1(pw0Var.N).Z3(updates, false);
                    pw0Var.u(nw0Var, "requested_chat_sent", pw0.x(str, "req_id"));
                    break;
                }
            default:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates2 == null) {
                    stb stbVar4 = pw0Var.e;
                    if (tL_error3 == null) {
                        new c41(pw0Var, stbVar4).f0("UNKNOWN_BUTTON", false);
                        pw0Var.u(nw0Var, "requested_chat_failed", pw0.x(str, "req_id"));
                        break;
                    } else {
                        new c41(pw0Var, stbVar4).g0(tL_error3, false);
                        pw0Var.u(nw0Var, "requested_chat_failed", pw0.x(str, "req_id"));
                        break;
                    }
                } else {
                    ah7.s1(pw0Var.N).Z3(updates2, false);
                    pw0Var.u(nw0Var, "requested_chat_sent", pw0.x(str, "req_id"));
                    break;
                }
        }
    }
}
