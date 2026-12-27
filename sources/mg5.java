// default package

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mg5 implements xfe {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ mg5(ug5 ug5Var, byte[] bArr, rg5 rg5Var, de5 de5Var, boolean z, qe5 qe5Var) {
        this.c = ug5Var;
        this.d = bArr;
        this.e = rg5Var;
        this.f = de5Var;
        this.b = z;
        this.g = qe5Var;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        byte b = 0;
        switch (this.a) {
            case 0:
                ug5 ug5Var = (ug5) this.c;
                byte[] bArr = (byte[]) this.d;
                rg5 rg5Var = (rg5) this.e;
                de5 de5Var = (de5) this.f;
                boolean z = this.b;
                qe5 qe5Var = (qe5) this.g;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                if (tL_error == null) {
                    if (bool instanceof TLRPC.TL_boolTrue) {
                        rg5Var.o = true;
                        if (!z && rg5Var.l < 0) {
                            if (!"disconnect".equals(rg5Var.e)) {
                                if (!"signData".equals(rg5Var.e)) {
                                    if (!"signMessage".equals(rg5Var.e)) {
                                        ug5Var.B(rg5Var, qe5Var, de5Var);
                                        break;
                                    } else {
                                        WalletEngine2 walletEngine2 = ug5Var.b.b;
                                        if (walletEngine2 != null && ug5Var.A(rg5Var) && !ug5Var.i(rg5Var)) {
                                            walletEngine2.signMessage(qe5Var, rg5Var.f, "ton-connect:" + rg5Var.a.id + ":" + rg5Var.b, new ex0(ug5Var, rg5Var, qe5Var, de5Var, (byte) 8));
                                            break;
                                        } else {
                                            ug5Var.y(rg5Var, qe5Var, null, 0, "Wallet unavailable or request expired", de5Var);
                                            break;
                                        }
                                    }
                                } else if (ug5Var.A(rg5Var) && !ug5Var.i(rg5Var)) {
                                    Utilities.e.b(new wq1(ug5Var, qe5Var, rg5Var, de5Var, (byte) 25));
                                    break;
                                } else {
                                    ug5Var.y(rg5Var, qe5Var, null, 0, "Request expired or wallet changed", de5Var);
                                    break;
                                }
                            } else {
                                ug5Var.y(rg5Var, qe5Var, new JSONObject(), -1, null, de5Var);
                                break;
                            }
                        } else {
                            if (z) {
                                i = q28.W4;
                                str = "User declined the request";
                            } else {
                                i = rg5Var.l;
                                str = rg5Var.j;
                            }
                            ug5Var.y(rg5Var, qe5Var, null, i, str, de5Var);
                            break;
                        }
                    }
                } else if ("TONCONNECT_REQUEST_ALREADY_CLAIMED".equals(tL_error.text) || "TONCONNECT_REQUEST_EXPIRED".equals(tL_error.text) || "TONCONNECT_REQUEST_NOT_FOUND".equals(tL_error.text)) {
                    rg5Var.n = true;
                }
                de5Var.a(ug5.z(tL_error, "claimRequest"));
                break;
            default:
                boolean[] zArr = (boolean[]) this.c;
                df dfVar = (df) this.d;
                boolean z2 = this.b;
                efe efeVar = (efe) this.e;
                String str2 = efeVar.d;
                int i2 = efeVar.b;
                TLObject tLObject = (TLObject) this.f;
                String str3 = (String) this.g;
                TLObject tLObject2 = (TLObject) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (!zArr[0]) {
                    dfVar.dismiss();
                    if (!z2 || !(tLObject2 instanceof sic)) {
                        if (!(tLObject2 instanceof ric)) {
                            gfe.j(gfe.k(), tL_error2 != null ? tL_error2.text : null);
                            break;
                        } else {
                            if (z2) {
                                ife.a(i2, str2);
                            } else if (ife.c(i2, str2)) {
                                ife.h(i2, str2, 0L);
                            }
                            gfe.i(efeVar.b, efeVar.c, efeVar.d, tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : -((TLRPC.Chat) tLObject).id, oo6.a0(null, null, 2131750428, str3, gfe.e(tLObject)));
                            break;
                        }
                    } else {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        sic sicVar = (sic) tLObject2;
                        if (!ife.c(i2, str2)) {
                            if (!c.F(i2).R()) {
                                gfe.j(gfe.k(), "WALLET_UNAVAILABLE");
                                break;
                            } else {
                                Activity activity = efeVar.a;
                                int i3 = efeVar.b;
                                String str4 = efeVar.d;
                                bqd bqdVar = efeVar.f;
                                String i4 = w50.i("@", str4);
                                String r = nee.r(user);
                                oe5 oe5Var = new oe5(sicVar.nft_address, sicVar.amount, sicVar.payload, null, 3);
                                boolean[] zArr2 = new boolean[1];
                                WeakReference weakReference = ife.c;
                                v78 v78Var = weakReference == null ? null : (v78) weakReference.get();
                                if (v78Var == null || !v78Var.isShowing()) {
                                    v78 v78Var2 = new v78(activity, i3, null, bqdVar);
                                    nld nldVar = v78Var2.X1;
                                    ife.c = new WeakReference(v78Var2);
                                    v78Var2.c1(an.X2(oo6.a0(null, null, 2131750420, i4)), oo6.M0(2131750419, null));
                                    nldVar.g(oo6.M0(2131750418, null), i4, null, null);
                                    nldVar.g(oo6.M0(2131750421, null), r, null, null);
                                    nldVar.g(oo6.M0(2131749396, null), w88.l(sicVar.amount), null, null);
                                    v78Var2.Z0(oo6.M0(2131750426, null));
                                    v78Var2.o2 = 2131750424;
                                    v78Var2.a1(oe5Var);
                                    v78Var2.w2 = new jt2(i3, str4, v78Var2, oe5Var, (byte) 10);
                                    v78Var2.p2 = new ktd(i3, (Object) str4, (Object) user, (byte) 5);
                                    v78Var2.s2 = new iwa((Object) zArr2, i3, str4, (Object) user, (byte) 18);
                                    v78Var2.Y0(new hfe(i4, r, b), new xl7(i3, str4, zArr2, oe5Var, user, i4), new jt2(i3, str4, user, v78Var2, (byte) 11));
                                    v78Var2.show();
                                    break;
                                }
                            }
                        } else {
                            ife.h(i2, str2, user.id);
                            w50.w(oo6.a0(null, null, 2131750417, "@".concat(str2), gfe.e(user)), gfe.k(), R.raw.contact_check, 36);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ mg5(boolean[] zArr, df dfVar, boolean z, efe efeVar, TLObject tLObject, String str) {
        this.c = zArr;
        this.d = dfVar;
        this.b = z;
        this.e = efeVar;
        this.f = tLObject;
        this.g = str;
    }
}
