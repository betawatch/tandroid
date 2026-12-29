// default package

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class lc5 implements nbf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ lc5(uc5 uc5Var, byte[] bArr, rc5 rc5Var, ca5 ca5Var, boolean z, pa5 pa5Var) {
        this.c = uc5Var;
        this.d = bArr;
        this.e = rc5Var;
        this.f = ca5Var;
        this.b = z;
        this.g = pa5Var;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        switch (this.a) {
            case 0:
                uc5 uc5Var = (uc5) this.c;
                byte[] bArr = (byte[]) this.d;
                rc5 rc5Var = (rc5) this.e;
                ca5 ca5Var = (ca5) this.f;
                boolean z = this.b;
                pa5 pa5Var = (pa5) this.g;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                if (tL_error == null) {
                    if (mob.d(psb.b, tLEnumObject)) {
                        rc5Var.o = true;
                        if (!z && rc5Var.l < 0) {
                            if (!"disconnect".equals(rc5Var.e)) {
                                if (!"signData".equals(rc5Var.e)) {
                                    if (!"signMessage".equals(rc5Var.e)) {
                                        uc5Var.B(rc5Var, pa5Var, ca5Var);
                                        break;
                                    } else {
                                        WalletEngine2 walletEngine2 = uc5Var.b.b;
                                        if (walletEngine2 != null && uc5Var.A(rc5Var) && !uc5Var.i(rc5Var)) {
                                            walletEngine2.signMessage(pa5Var, rc5Var.f, "ton-connect:" + rc5Var.a.id + ":" + rc5Var.b, new ew0(uc5Var, rc5Var, pa5Var, ca5Var, (byte) 8));
                                            break;
                                        } else {
                                            uc5Var.y(rc5Var, pa5Var, null, 0, "Wallet unavailable or request expired", ca5Var);
                                            break;
                                        }
                                    }
                                } else if (uc5Var.A(rc5Var) && !uc5Var.i(rc5Var)) {
                                    Utilities.e.b(new qp1(uc5Var, pa5Var, rc5Var, ca5Var, (byte) 25));
                                    break;
                                } else {
                                    uc5Var.y(rc5Var, pa5Var, null, 0, "Request expired or wallet changed", ca5Var);
                                    break;
                                }
                            } else {
                                uc5Var.y(rc5Var, pa5Var, new JSONObject(), -1, null, ca5Var);
                                break;
                            }
                        } else {
                            if (z) {
                                i = ex7.W4;
                                str = "User declined the request";
                            } else {
                                i = rc5Var.l;
                                str = rc5Var.j;
                            }
                            uc5Var.y(rc5Var, pa5Var, null, i, str, ca5Var);
                            break;
                        }
                    }
                } else if ("TONCONNECT_REQUEST_ALREADY_CLAIMED".equals(tL_error.text) || "TONCONNECT_REQUEST_EXPIRED".equals(tL_error.text) || "TONCONNECT_REQUEST_NOT_FOUND".equals(tL_error.text)) {
                    rc5Var.n = true;
                }
                ca5Var.a(uc5.z(tL_error, "claimRequest"));
                break;
            default:
                boolean[] zArr = (boolean[]) this.c;
                ze zeVar = (ze) this.d;
                boolean z2 = this.b;
                waf wafVar = (waf) this.e;
                String str2 = wafVar.d;
                int i2 = wafVar.b;
                TLObject tLObject = (TLObject) this.f;
                String str3 = (String) this.g;
                TLObject tLObject2 = (TLObject) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (!zArr[0]) {
                    zeVar.dismiss();
                    if (!z2 || !(tLObject2 instanceof cbd)) {
                        if (!(tLObject2 instanceof bbd)) {
                            yaf.j(yaf.k(), tL_error2 != null ? tL_error2.text : null);
                            break;
                        } else {
                            if (z2) {
                                zaf.a(i2, str2);
                            } else if (zaf.c(i2, str2)) {
                                zaf.h(i2, str2, 0L);
                            }
                            yaf.i(wafVar.b, wafVar.c, wafVar.d, tLObject instanceof k2d ? ((k2d) tLObject).id : -((bxb) tLObject).id, fj6.a0(null, null, 2131750428, str3, yaf.e(tLObject)));
                            break;
                        }
                    } else {
                        k2d k2dVar = (k2d) tLObject;
                        cbd cbdVar = (cbd) tLObject2;
                        if (!zaf.c(i2, str2)) {
                            if (!c.F(i2).R()) {
                                yaf.j(yaf.k(), "WALLET_UNAVAILABLE");
                                break;
                            } else {
                                Activity activity = wafVar.a;
                                int i3 = wafVar.b;
                                String str4 = wafVar.d;
                                ule uleVar = wafVar.f;
                                String i4 = h50.i("@", str4);
                                String r = faf.r(k2dVar);
                                na5 na5Var = new na5(cbdVar.nft_address, cbdVar.amount, cbdVar.payload, null, 3);
                                boolean[] zArr2 = new boolean[1];
                                WeakReference weakReference = zaf.c;
                                u28 u28Var = weakReference == null ? null : (u28) weakReference.get();
                                if (u28Var == null || !u28Var.isShowing()) {
                                    u28 u28Var2 = new u28(activity, i3, null, uleVar);
                                    jhe jheVar = u28Var2.X1;
                                    zaf.c = new WeakReference(u28Var2);
                                    u28Var2.c1(nm.X2(fj6.a0(null, null, 2131750420, i4)), fj6.M0(2131750419, null));
                                    jheVar.g(fj6.M0(2131750418, null), i4, null, null);
                                    jheVar.g(fj6.M0(2131750421, null), r, null, null);
                                    jheVar.g(fj6.M0(2131749396, null), v38.l(cbdVar.amount), null, null);
                                    u28Var2.Z0(fj6.M0(2131750426, null));
                                    u28Var2.o2 = 2131750424;
                                    u28Var2.a1(na5Var);
                                    u28Var2.w2 = new wq2(i3, str4, u28Var2, na5Var, (byte) 11);
                                    u28Var2.p2 = new mre(i3, str4, k2dVar, (byte) 4);
                                    u28Var2.s2 = new xma(zArr2, i3, str4, k2dVar, (byte) 21);
                                    u28Var2.Y0(new jaf(i4, r, (byte) 6), new dg7(i3, str4, zArr2, na5Var, k2dVar, i4), new wq2(i3, str4, k2dVar, u28Var2, (byte) 12));
                                    u28Var2.show();
                                    break;
                                }
                            }
                        } else {
                            zaf.h(i2, str2, k2dVar.id);
                            h50.w(fj6.a0(null, null, 2131750417, "@".concat(str2), yaf.e(k2dVar)), yaf.k(), R.raw.contact_check, 36);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ lc5(boolean[] zArr, ze zeVar, boolean z, waf wafVar, TLObject tLObject, String str) {
        this.c = zArr;
        this.d = zeVar;
        this.b = z;
        this.e = wafVar;
        this.f = tLObject;
        this.g = str;
    }
}
