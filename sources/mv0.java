// default package

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mv0 implements smc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw0 b;
    public final /* synthetic */ ww0 c;
    public final /* synthetic */ String d;

    public /* synthetic */ mv0(zw0 zw0Var, ww0 ww0Var, String str, byte b) {
        this.a = b;
        this.b = zw0Var;
        this.c = ww0Var;
        this.d = str;
    }

    @Override // smc
    public final void a(Object obj, Object obj2) {
        int i;
        cp7 cp7Var;
        byte b = this.a;
        String str = this.d;
        ww0 ww0Var = this.c;
        zw0 zw0Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) jrb.a((TL_keyboard.KeyboardButton) obj, TL_keyboard.TL_buttonTypeRequestPeer.class);
                zw0 zw0Var2 = this.b;
                ww0 ww0Var2 = this.c;
                String str2 = this.d;
                if (tL_buttonTypeRequestPeer == null) {
                    ayb aybVar = zw0Var2.e;
                    if (tL_error == null) {
                        new m41(zw0Var2, aybVar).f0("UNKNOWN_BUTTON", false);
                        zw0Var2.u(ww0Var2, "requested_chat_failed", zw0.x(str2, "req_id"));
                        break;
                    } else {
                        new m41(zw0Var2, aybVar).g0(tL_error, false);
                        zw0Var2.u(ww0Var2, "requested_chat_failed", zw0.x(str2, "req_id"));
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
                            uv0 uv0Var = new uv0(zw0Var2, zArr, str2, tL_buttonTypeRequestPeer, ww0Var2);
                            cp7 cp7Var2 = cp7.l2;
                            e Q = LaunchActivity.Q();
                            if (Q == null) {
                                cp7Var = null;
                            } else {
                                cp7Var = cp7.l2;
                                if (cp7Var == null) {
                                    cp7 cp7Var3 = new cp7(Q, i, bool, bool2, uv0Var);
                                    cp7Var3.show();
                                    cp7.l2 = cp7Var3;
                                    cp7Var = cp7Var3;
                                }
                            }
                            if (cp7Var != null) {
                                cp7Var.setOnDismissListener(new vv0(zw0Var2, zArr, ww0Var2, str2));
                                break;
                            }
                        } else {
                            Bundle j = jo4.j(15, "onlySelect", "dialogsType", true);
                            j.putLong("requestPeerBotId", zw0Var2.V.id);
                            try {
                                SerializedData serializedData = new SerializedData(tL_buttonTypeRequestPeer.peer_type.getObjectSize());
                                tL_buttonTypeRequestPeer.peer_type.serializeToStream(serializedData);
                                j.putByteArray("requestPeerType", serializedData.toByteArray());
                                serializedData.cleanup();
                            } catch (Exception e) {
                                cg4.g(e, true);
                            }
                            boolean[] zArr2 = new boolean[1];
                            bw0 bw0Var = new bw0(zw0Var2, j, zArr2, ww0Var2);
                            bw0Var.E2 = new uv0(zw0Var2, zArr2, str2, tL_buttonTypeRequestPeer, ww0Var2);
                            e S = LaunchActivity.S();
                            if (S != null) {
                                kh0 kh0Var = new kh0();
                                kh0Var.a = true;
                                S.showAsSheet(bw0Var, kh0Var);
                                break;
                            }
                        }
                    } else {
                        Context context = zw0Var2.getContext();
                        int i2 = zw0Var2.N;
                        TLRPC.User user = zw0Var2.V;
                        tv0 tv0Var = new tv0((Object) zw0Var2, (Object) ww0Var2, (Object) str2, (Object) tL_buttonTypeRequestPeer, (byte) 0);
                        ayb aybVar2 = zw0Var2.e;
                        l33.e(context, i2, user, (TLRPC.TL_requestPeerTypeCreateBot) requestPeerType, false, tv0Var, aybVar2, new m41(zw0Var2, aybVar2));
                        break;
                    }
                }
                break;
            case 1:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates == null) {
                    ayb aybVar3 = zw0Var.e;
                    if (tL_error2 == null) {
                        new m41(zw0Var, aybVar3).f0("UNKNOWN_BUTTON", false);
                        zw0Var.u(ww0Var, "requested_chat_failed", zw0.x(str, "req_id"));
                        break;
                    } else {
                        new m41(zw0Var, aybVar3).g0(tL_error2, false);
                        zw0Var.u(ww0Var, "requested_chat_failed", zw0.x(str, "req_id"));
                        break;
                    }
                } else {
                    mj7.s1(zw0Var.N).Z3(updates, false);
                    zw0Var.u(ww0Var, "requested_chat_sent", zw0.x(str, "req_id"));
                    break;
                }
            default:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates2 == null) {
                    ayb aybVar4 = zw0Var.e;
                    if (tL_error3 == null) {
                        new m41(zw0Var, aybVar4).f0("UNKNOWN_BUTTON", false);
                        zw0Var.u(ww0Var, "requested_chat_failed", zw0.x(str, "req_id"));
                        break;
                    } else {
                        new m41(zw0Var, aybVar4).g0(tL_error3, false);
                        zw0Var.u(ww0Var, "requested_chat_failed", zw0.x(str, "req_id"));
                        break;
                    }
                } else {
                    mj7.s1(zw0Var.N).Z3(updates2, false);
                    zw0Var.u(ww0Var, "requested_chat_sent", zw0.x(str, "req_id"));
                    break;
                }
        }
    }
}
