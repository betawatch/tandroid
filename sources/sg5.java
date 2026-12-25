// default package

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class sg5 implements vwc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ sg5(bh5 bh5Var, byte[] bArr, xg5 xg5Var, fe5 fe5Var, boolean z, ue5 ue5Var) {
        this.c = bh5Var;
        this.d = bArr;
        this.e = xg5Var;
        this.f = fe5Var;
        this.b = z;
        this.g = ue5Var;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        switch (this.a) {
            case 0:
                bh5 bh5Var = (bh5) this.c;
                byte[] bArr = (byte[]) this.d;
                xg5 xg5Var = (xg5) this.e;
                fe5 fe5Var = (fe5) this.f;
                boolean z = this.b;
                ue5 ue5Var = (ue5) this.g;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                if (tL_error == null) {
                    if (bool instanceof TLRPC.TL_boolTrue) {
                        xg5Var.o = true;
                        if (!z && xg5Var.l < 0) {
                            if (!"disconnect".equals(xg5Var.e)) {
                                if (!"signData".equals(xg5Var.e)) {
                                    if (!"signMessage".equals(xg5Var.e)) {
                                        bh5Var.B(xg5Var, ue5Var, fe5Var);
                                        break;
                                    } else {
                                        WalletEngine2 walletEngine2 = bh5Var.b.b;
                                        if (walletEngine2 != null && bh5Var.A(xg5Var) && !bh5Var.i(xg5Var)) {
                                            walletEngine2.signMessage(ue5Var, xg5Var.f, "ton-connect:" + xg5Var.a.id + ":" + xg5Var.b, new ix0((Object) bh5Var, (Object) xg5Var, (Object) ue5Var, (Object) fe5Var, (byte) 8));
                                            break;
                                        } else {
                                            bh5Var.y(xg5Var, ue5Var, null, 0, "Wallet unavailable or request expired", fe5Var);
                                            break;
                                        }
                                    }
                                } else if (bh5Var.A(xg5Var) && !bh5Var.i(xg5Var)) {
                                    Utilities.e.b(new br1(bh5Var, ue5Var, xg5Var, fe5Var, (byte) 24));
                                    break;
                                } else {
                                    bh5Var.y(xg5Var, ue5Var, null, 0, "Request expired or wallet changed", fe5Var);
                                    break;
                                }
                            } else {
                                bh5Var.y(xg5Var, ue5Var, new JSONObject(), -1, null, fe5Var);
                                break;
                            }
                        } else {
                            if (z) {
                                i = v28.W4;
                                str = "User declined the request";
                            } else {
                                i = xg5Var.l;
                                str = xg5Var.j;
                            }
                            bh5Var.y(xg5Var, ue5Var, null, i, str, fe5Var);
                            break;
                        }
                    }
                } else if ("TONCONNECT_REQUEST_ALREADY_CLAIMED".equals(tL_error.text) || "TONCONNECT_REQUEST_EXPIRED".equals(tL_error.text) || "TONCONNECT_REQUEST_NOT_FOUND".equals(tL_error.text)) {
                    xg5Var.n = true;
                }
                fe5Var.a(bh5.z(tL_error, "claimRequest"));
                break;
            default:
                boolean[] zArr = (boolean[]) this.c;
                ef efVar = (ef) this.d;
                boolean z2 = this.b;
                dwc dwcVar = (dwc) this.e;
                String str2 = dwcVar.d;
                int i2 = dwcVar.b;
                TLObject tLObject = (TLObject) this.f;
                String str3 = (String) this.g;
                TLObject tLObject2 = (TLObject) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (!zArr[0]) {
                    efVar.dismiss();
                    if (!z2 || !(tLObject2 instanceof TL_fragment.TL_assignUsernameResultWallet)) {
                        if (!(tLObject2 instanceof TL_fragment.TL_assignUsernameResultAssigned)) {
                            fwc.j(fwc.k(), tL_error2 != null ? tL_error2.text : null);
                            break;
                        } else {
                            if (z2) {
                                gwc.a(i2, str2);
                            } else if (gwc.c(i2, str2)) {
                                gwc.h(i2, str2, 0L);
                            }
                            fwc.i(dwcVar.b, dwcVar.c, dwcVar.d, tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : -((TLRPC.Chat) tLObject).id, uo6.a0(null, null, 2131750428, str3, fwc.e(tLObject)));
                            break;
                        }
                    } else {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        TL_fragment.TL_assignUsernameResultWallet tL_assignUsernameResultWallet = (TL_fragment.TL_assignUsernameResultWallet) tLObject2;
                        if (!gwc.c(i2, str2)) {
                            if (!c.F(i2).R()) {
                                fwc.j(fwc.k(), "WALLET_UNAVAILABLE");
                                break;
                            } else {
                                Activity activity = dwcVar.a;
                                int i3 = dwcVar.b;
                                String str4 = dwcVar.d;
                                z6c z6cVar = dwcVar.f;
                                String i4 = y50.i("@", str4);
                                String r = lvc.r(user);
                                se5 se5Var = new se5(tL_assignUsernameResultWallet.nft_address, tL_assignUsernameResultWallet.amount, tL_assignUsernameResultWallet.payload, null, 3);
                                boolean[] zArr2 = new boolean[1];
                                WeakReference weakReference = gwc.c;
                                a88 a88Var = weakReference == null ? null : (a88) weakReference.get();
                                if (a88Var == null || !a88Var.isShowing()) {
                                    a88 a88Var2 = new a88(activity, i3, null, z6cVar);
                                    l2c l2cVar = a88Var2.X1;
                                    gwc.c = new WeakReference(a88Var2);
                                    a88Var2.c1(cn.W2(uo6.a0(null, null, 2131750420, i4)), uo6.M0(2131750419, null));
                                    l2cVar.g(uo6.M0(2131750418, null), i4, null, null);
                                    l2cVar.g(uo6.M0(2131750421, null), r, null, null);
                                    l2cVar.g(uo6.M0(2131749396, null), b98.l(tL_assignUsernameResultWallet.amount), null, null);
                                    a88Var2.Z0(uo6.M0(2131750426, null));
                                    a88Var2.o2 = 2131750424;
                                    a88Var2.a1(se5Var);
                                    a88Var2.w2 = new qt2(i3, str4, a88Var2, se5Var, (byte) 10);
                                    a88Var2.p2 = new vcc(i3, (Object) str4, (Object) user, (byte) 3);
                                    a88Var2.s2 = new qwa((Object) zArr2, i3, str4, (Object) user, (byte) 18);
                                    a88Var2.Y0(new yvc(i4, r), new fm7(i3, str4, zArr2, se5Var, user, i4), new qt2(i3, str4, user, a88Var2, (byte) 11));
                                    a88Var2.show();
                                    break;
                                }
                            }
                        } else {
                            gwc.h(i2, str2, user.id);
                            y50.w(uo6.a0(null, null, 2131750417, "@".concat(str2), fwc.e(user)), fwc.k(), R.raw.contact_check, 36);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ sg5(boolean[] zArr, ef efVar, boolean z, dwc dwcVar, TLObject tLObject, String str) {
        this.c = zArr;
        this.d = efVar;
        this.b = z;
        this.e = dwcVar;
        this.f = tLObject;
        this.g = str;
    }
}
