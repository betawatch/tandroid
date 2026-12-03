// default package

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bv0 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ow0 b;
    public final /* synthetic */ mw0 c;
    public final /* synthetic */ String d;

    public /* synthetic */ bv0(ow0 ow0Var, mw0 mw0Var, String str, byte b) {
        this.a = b;
        this.b = ow0Var;
        this.c = mw0Var;
        this.d = str;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        int i;
        rm7 rm7Var;
        byte b = this.a;
        String str = this.d;
        mw0 mw0Var = this.c;
        ow0 ow0Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) anb.a((TL_keyboard.KeyboardButton) obj, TL_keyboard.TL_buttonTypeRequestPeer.class);
                ow0 ow0Var2 = this.b;
                mw0 mw0Var2 = this.c;
                String str2 = this.d;
                if (tL_buttonTypeRequestPeer == null) {
                    stb stbVar = ow0Var2.e;
                    if (tL_error == null) {
                        new b41(ow0Var2, stbVar).f0("UNKNOWN_BUTTON", false);
                        ow0Var2.u(mw0Var2, "requested_chat_failed", ow0.x(str2, "req_id"));
                        break;
                    } else {
                        new b41(ow0Var2, stbVar).g0(tL_error, false);
                        ow0Var2.u(mw0Var2, "requested_chat_failed", ow0.x(str2, "req_id"));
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
                            jv0 jv0Var = new jv0(ow0Var2, zArr, str2, tL_buttonTypeRequestPeer, mw0Var2);
                            rm7 rm7Var2 = rm7.l2;
                            e Q = LaunchActivity.Q();
                            if (Q == null) {
                                rm7Var = null;
                            } else {
                                rm7Var = rm7.l2;
                                if (rm7Var == null) {
                                    rm7 rm7Var3 = new rm7(Q, i, bool, bool2, jv0Var);
                                    rm7Var3.show();
                                    rm7.l2 = rm7Var3;
                                    rm7Var = rm7Var3;
                                }
                            }
                            if (rm7Var != null) {
                                rm7Var.setOnDismissListener(new kv0(ow0Var2, zArr, mw0Var2, str2));
                                break;
                            }
                        } else {
                            Bundle j = jg4.j(15, "onlySelect", "dialogsType", true);
                            j.putLong("requestPeerBotId", ow0Var2.V.id);
                            try {
                                SerializedData serializedData = new SerializedData(tL_buttonTypeRequestPeer.peer_type.getObjectSize());
                                tL_buttonTypeRequestPeer.peer_type.serializeToStream(serializedData);
                                j.putByteArray("requestPeerType", serializedData.toByteArray());
                                serializedData.cleanup();
                            } catch (Exception e) {
                                ve4.g(e, true);
                            }
                            boolean[] zArr2 = new boolean[1];
                            qv0 qv0Var = new qv0(ow0Var2, j, zArr2, mw0Var2);
                            qv0Var.E2 = new jv0(ow0Var2, zArr2, str2, tL_buttonTypeRequestPeer, mw0Var2);
                            e S = LaunchActivity.S();
                            if (S != null) {
                                yg0 yg0Var = new yg0();
                                yg0Var.a = true;
                                S.showAsSheet(qv0Var, yg0Var);
                                break;
                            }
                        }
                    } else {
                        Context context = ow0Var2.getContext();
                        int i2 = ow0Var2.N;
                        TLRPC.User user = ow0Var2.V;
                        iv0 iv0Var = new iv0((Object) ow0Var2, (Object) mw0Var2, (Object) str2, (Object) tL_buttonTypeRequestPeer, (byte) 0);
                        stb stbVar2 = ow0Var2.e;
                        p23.e(context, i2, user, (TLRPC.TL_requestPeerTypeCreateBot) requestPeerType, false, iv0Var, stbVar2, new b41(ow0Var2, stbVar2));
                        break;
                    }
                }
                break;
            case 1:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates == null) {
                    stb stbVar3 = ow0Var.e;
                    if (tL_error2 == null) {
                        new b41(ow0Var, stbVar3).f0("UNKNOWN_BUTTON", false);
                        ow0Var.u(mw0Var, "requested_chat_failed", ow0.x(str, "req_id"));
                        break;
                    } else {
                        new b41(ow0Var, stbVar3).g0(tL_error2, false);
                        ow0Var.u(mw0Var, "requested_chat_failed", ow0.x(str, "req_id"));
                        break;
                    }
                } else {
                    zg7.s1(ow0Var.N).X3(updates, false);
                    ow0Var.u(mw0Var, "requested_chat_sent", ow0.x(str, "req_id"));
                    break;
                }
            default:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates2 == null) {
                    stb stbVar4 = ow0Var.e;
                    if (tL_error3 == null) {
                        new b41(ow0Var, stbVar4).f0("UNKNOWN_BUTTON", false);
                        ow0Var.u(mw0Var, "requested_chat_failed", ow0.x(str, "req_id"));
                        break;
                    } else {
                        new b41(ow0Var, stbVar4).g0(tL_error3, false);
                        ow0Var.u(mw0Var, "requested_chat_failed", ow0.x(str, "req_id"));
                        break;
                    }
                } else {
                    zg7.s1(ow0Var.N).X3(updates2, false);
                    ow0Var.u(mw0Var, "requested_chat_sent", ow0.x(str, "req_id"));
                    break;
                }
        }
    }
}
