// default package

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uv0 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hx0 b;
    public final /* synthetic */ ex0 c;
    public final /* synthetic */ String d;

    public /* synthetic */ uv0(hx0 hx0Var, ex0 ex0Var, String str, byte b) {
        this.a = b;
        this.b = hx0Var;
        this.c = ex0Var;
        this.d = str;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        int i;
        cp7 cp7Var;
        byte b = this.a;
        String str = this.d;
        ex0 ex0Var = this.c;
        hx0 hx0Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) njd.a((TL_keyboard.KeyboardButton) obj, TL_keyboard.TL_buttonTypeRequestPeer.class);
                hx0 hx0Var2 = this.b;
                ex0 ex0Var2 = this.c;
                String str2 = this.d;
                if (tL_buttonTypeRequestPeer == null) {
                    wie wieVar = hx0Var2.e;
                    if (tL_error == null) {
                        new u41(hx0Var2, wieVar).f0("UNKNOWN_BUTTON", false);
                        hx0Var2.u(ex0Var2, "requested_chat_failed", hx0.x(str2, "req_id"));
                        break;
                    } else {
                        new u41(hx0Var2, wieVar).g0(tL_error, false);
                        hx0Var2.u(ex0Var2, "requested_chat_failed", hx0.x(str2, "req_id"));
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
                            cw0 cw0Var = new cw0(hx0Var2, zArr, str2, tL_buttonTypeRequestPeer, ex0Var2);
                            cp7 cp7Var2 = cp7.o2;
                            e R = LaunchActivity.R();
                            if (R == null) {
                                cp7Var = null;
                            } else {
                                cp7Var = cp7.o2;
                                if (cp7Var == null) {
                                    cp7 cp7Var3 = new cp7(R, i, bool, bool2, cw0Var);
                                    cp7Var3.show();
                                    cp7.o2 = cp7Var3;
                                    cp7Var = cp7Var3;
                                }
                            }
                            if (cp7Var != null) {
                                cp7Var.setOnDismissListener(new dw0(hx0Var2, zArr, ex0Var2, str2));
                                break;
                            }
                        } else {
                            Bundle k = rh4.k(15, "onlySelect", "dialogsType", true);
                            k.putLong("requestPeerBotId", hx0Var2.b0.id);
                            try {
                                SerializedData serializedData = new SerializedData(tL_buttonTypeRequestPeer.peer_type.getObjectSize());
                                tL_buttonTypeRequestPeer.peer_type.serializeToStream(serializedData);
                                k.putByteArray("requestPeerType", serializedData.toByteArray());
                                serializedData.cleanup();
                            } catch (Exception e) {
                                tg4.g(e, true);
                            }
                            boolean[] zArr2 = new boolean[1];
                            jw0 jw0Var = new jw0(hx0Var2, k, zArr2, ex0Var2);
                            jw0Var.H2 = new cw0(hx0Var2, zArr2, str2, tL_buttonTypeRequestPeer, ex0Var2);
                            e T = LaunchActivity.T();
                            if (T != null) {
                                ai0 ai0Var = new ai0();
                                ai0Var.a = true;
                                T.showAsSheet(jw0Var, ai0Var);
                                break;
                            }
                        }
                    } else {
                        Context context = hx0Var2.getContext();
                        int i2 = hx0Var2.Q;
                        qzc qzcVar = hx0Var2.b0;
                        bw0 bw0Var = new bw0((Object) hx0Var2, (Object) ex0Var2, (Object) str2, (Object) tL_buttonTypeRequestPeer, (byte) 0);
                        wie wieVar2 = hx0Var2.e;
                        p23.e(context, i2, qzcVar, (TLRPC.TL_requestPeerTypeCreateBot) requestPeerType, false, bw0Var, wieVar2, new u41(hx0Var2, wieVar2));
                        break;
                    }
                }
                break;
            case 1:
                ezc ezcVar = (ezc) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (ezcVar == null) {
                    wie wieVar3 = hx0Var.e;
                    if (tL_error2 == null) {
                        new u41(hx0Var, wieVar3).f0("UNKNOWN_BUTTON", false);
                        hx0Var.u(ex0Var, "requested_chat_failed", hx0.x(str, "req_id"));
                        break;
                    } else {
                        new u41(hx0Var, wieVar3).g0(tL_error2, false);
                        hx0Var.u(ex0Var, "requested_chat_failed", hx0.x(str, "req_id"));
                        break;
                    }
                } else {
                    gj7.w1(hx0Var.Q).f4(ezcVar, false);
                    hx0Var.u(ex0Var, "requested_chat_sent", hx0.x(str, "req_id"));
                    break;
                }
            default:
                ezc ezcVar2 = (ezc) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (ezcVar2 == null) {
                    wie wieVar4 = hx0Var.e;
                    if (tL_error3 == null) {
                        new u41(hx0Var, wieVar4).f0("UNKNOWN_BUTTON", false);
                        hx0Var.u(ex0Var, "requested_chat_failed", hx0.x(str, "req_id"));
                        break;
                    } else {
                        new u41(hx0Var, wieVar4).g0(tL_error3, false);
                        hx0Var.u(ex0Var, "requested_chat_failed", hx0.x(str, "req_id"));
                        break;
                    }
                } else {
                    gj7.w1(hx0Var.Q).f4(ezcVar2, false);
                    hx0Var.u(ex0Var, "requested_chat_sent", hx0.x(str, "req_id"));
                    break;
                }
        }
    }
}
