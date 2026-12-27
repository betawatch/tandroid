// default package

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uw0 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hy0 b;
    public final /* synthetic */ ey0 c;
    public final /* synthetic */ String d;

    public /* synthetic */ uw0(hy0 hy0Var, ey0 ey0Var, String str, byte b) {
        this.a = b;
        this.b = hy0Var;
        this.c = ey0Var;
        this.d = str;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        int i;
        sv7 sv7Var;
        byte b = this.a;
        String str = this.d;
        ey0 ey0Var = this.c;
        hy0 hy0Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer = (TL_keyboard.TL_buttonTypeRequestPeer) wpc.a((TL_keyboard.KeyboardButton) obj, TL_keyboard.TL_buttonTypeRequestPeer.class);
                hy0 hy0Var2 = this.b;
                ey0 ey0Var2 = this.c;
                String str2 = this.d;
                if (tL_buttonTypeRequestPeer == null) {
                    bqd bqdVar = hy0Var2.e;
                    if (tL_error == null) {
                        new w51(hy0Var2, bqdVar).f0("UNKNOWN_BUTTON", false);
                        hy0Var2.u(ey0Var2, "requested_chat_failed", hy0.x(str2, "req_id"));
                        break;
                    } else {
                        new w51(hy0Var2, bqdVar).g0(tL_error, false);
                        hy0Var2.u(ey0Var2, "requested_chat_failed", hy0.x(str2, "req_id"));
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
                            cx0 cx0Var = new cx0(hy0Var2, zArr, str2, tL_buttonTypeRequestPeer, ey0Var2);
                            sv7 sv7Var2 = sv7.o2;
                            e R = LaunchActivity.R();
                            if (R == null) {
                                sv7Var = null;
                            } else {
                                sv7Var = sv7.o2;
                                if (sv7Var == null) {
                                    sv7 sv7Var3 = new sv7(R, i, bool, bool2, cx0Var);
                                    sv7Var3.show();
                                    sv7.o2 = sv7Var3;
                                    sv7Var = sv7Var3;
                                }
                            }
                            if (sv7Var != null) {
                                sv7Var.setOnDismissListener(new dx0(hy0Var2, zArr, ey0Var2, str2));
                                break;
                            }
                        } else {
                            Bundle k = jl4.k(15, "onlySelect", "dialogsType", true);
                            k.putLong("requestPeerBotId", hy0Var2.b0.id);
                            try {
                                SerializedData serializedData = new SerializedData(tL_buttonTypeRequestPeer.peer_type.getObjectSize());
                                tL_buttonTypeRequestPeer.peer_type.serializeToStream(serializedData);
                                k.putByteArray("requestPeerType", serializedData.toByteArray());
                                serializedData.cleanup();
                            } catch (Exception e) {
                                lk4.g(e, true);
                            }
                            boolean[] zArr2 = new boolean[1];
                            jx0 jx0Var = new jx0(hy0Var2, k, zArr2, ey0Var2);
                            jx0Var.H2 = new cx0(hy0Var2, zArr2, str2, tL_buttonTypeRequestPeer, ey0Var2);
                            e T = LaunchActivity.T();
                            if (T != null) {
                                ti0 ti0Var = new ti0();
                                ti0Var.a = true;
                                T.showAsSheet(jx0Var, ti0Var);
                                break;
                            }
                        }
                    } else {
                        Context context = hy0Var2.getContext();
                        int i2 = hy0Var2.Q;
                        TLRPC.User user = hy0Var2.b0;
                        bx0 bx0Var = new bx0((Object) hy0Var2, (Object) ey0Var2, (Object) str2, (Object) tL_buttonTypeRequestPeer, (byte) 0);
                        bqd bqdVar2 = hy0Var2.e;
                        j53.e(context, i2, user, (TLRPC.TL_requestPeerTypeCreateBot) requestPeerType, false, bx0Var, bqdVar2, new w51(hy0Var2, bqdVar2));
                        break;
                    }
                }
                break;
            case 1:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates == null) {
                    bqd bqdVar3 = hy0Var.e;
                    if (tL_error2 == null) {
                        new w51(hy0Var, bqdVar3).f0("UNKNOWN_BUTTON", false);
                        hy0Var.u(ey0Var, "requested_chat_failed", hy0.x(str, "req_id"));
                        break;
                    } else {
                        new w51(hy0Var, bqdVar3).g0(tL_error2, false);
                        hy0Var.u(ey0Var, "requested_chat_failed", hy0.x(str, "req_id"));
                        break;
                    }
                } else {
                    wp7.w1(hy0Var.Q).f4(updates, false);
                    hy0Var.u(ey0Var, "requested_chat_sent", hy0.x(str, "req_id"));
                    break;
                }
            default:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates2 == null) {
                    bqd bqdVar4 = hy0Var.e;
                    if (tL_error3 == null) {
                        new w51(hy0Var, bqdVar4).f0("UNKNOWN_BUTTON", false);
                        hy0Var.u(ey0Var, "requested_chat_failed", hy0.x(str, "req_id"));
                        break;
                    } else {
                        new w51(hy0Var, bqdVar4).g0(tL_error3, false);
                        hy0Var.u(ey0Var, "requested_chat_failed", hy0.x(str, "req_id"));
                        break;
                    }
                } else {
                    wp7.w1(hy0Var.Q).f4(updates2, false);
                    hy0Var.u(ey0Var, "requested_chat_sent", hy0.x(str, "req_id"));
                    break;
                }
        }
    }
}
