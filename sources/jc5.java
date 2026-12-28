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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jc5 implements w7f {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ jc5(sc5 sc5Var, byte[] bArr, pc5 pc5Var, aa5 aa5Var, boolean z, oa5 oa5Var) {
        this.c = sc5Var;
        this.d = bArr;
        this.e = pc5Var;
        this.f = aa5Var;
        this.b = z;
        this.g = oa5Var;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        byte b = 0;
        switch (this.a) {
            case 0:
                sc5 sc5Var = (sc5) this.c;
                byte[] bArr = (byte[]) this.d;
                pc5 pc5Var = (pc5) this.e;
                aa5 aa5Var = (aa5) this.f;
                boolean z = this.b;
                oa5 oa5Var = (oa5) this.g;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                if (tL_error == null) {
                    if (emb.d(hqb.b, tLEnumObject)) {
                        pc5Var.o = true;
                        if (!z && pc5Var.l < 0) {
                            if (!"disconnect".equals(pc5Var.e)) {
                                if (!"signData".equals(pc5Var.e)) {
                                    if (!"signMessage".equals(pc5Var.e)) {
                                        sc5Var.B(pc5Var, oa5Var, aa5Var);
                                        break;
                                    } else {
                                        WalletEngine2 walletEngine2 = sc5Var.b.b;
                                        if (walletEngine2 != null && sc5Var.A(pc5Var) && !sc5Var.i(pc5Var)) {
                                            walletEngine2.signMessage(oa5Var, pc5Var.f, "ton-connect:" + pc5Var.a.id + ":" + pc5Var.b, new ew0(sc5Var, pc5Var, oa5Var, aa5Var, (byte) 8));
                                            break;
                                        } else {
                                            sc5Var.y(pc5Var, oa5Var, null, 0, "Wallet unavailable or request expired", aa5Var);
                                            break;
                                        }
                                    }
                                } else if (sc5Var.A(pc5Var) && !sc5Var.i(pc5Var)) {
                                    Utilities.e.b(new mp1(sc5Var, oa5Var, pc5Var, aa5Var, (byte) 25));
                                    break;
                                } else {
                                    sc5Var.y(pc5Var, oa5Var, null, 0, "Request expired or wallet changed", aa5Var);
                                    break;
                                }
                            } else {
                                sc5Var.y(pc5Var, oa5Var, new JSONObject(), -1, null, aa5Var);
                                break;
                            }
                        } else {
                            if (z) {
                                i = yv7.W4;
                                str = "User declined the request";
                            } else {
                                i = pc5Var.l;
                                str = pc5Var.j;
                            }
                            sc5Var.y(pc5Var, oa5Var, null, i, str, aa5Var);
                            break;
                        }
                    }
                } else if ("TONCONNECT_REQUEST_ALREADY_CLAIMED".equals(tL_error.text) || "TONCONNECT_REQUEST_EXPIRED".equals(tL_error.text) || "TONCONNECT_REQUEST_NOT_FOUND".equals(tL_error.text)) {
                    pc5Var.n = true;
                }
                aa5Var.a(sc5.z(tL_error, "claimRequest"));
                break;
            default:
                boolean[] zArr = (boolean[]) this.c;
                ze zeVar = (ze) this.d;
                boolean z2 = this.b;
                d7f d7fVar = (d7f) this.e;
                String str2 = d7fVar.d;
                int i2 = d7fVar.b;
                TLObject tLObject = (TLObject) this.f;
                String str3 = (String) this.g;
                TLObject tLObject2 = (TLObject) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (!zArr[0]) {
                    zeVar.dismiss();
                    if (!z2 || !(tLObject2 instanceof i8d)) {
                        if (!(tLObject2 instanceof h8d)) {
                            f7f.j(f7f.k(), tL_error2 != null ? tL_error2.text : null);
                            break;
                        } else {
                            if (z2) {
                                h7f.a(i2, str2);
                            } else if (h7f.c(i2, str2)) {
                                h7f.h(i2, str2, 0L);
                            }
                            f7f.i(d7fVar.b, d7fVar.c, d7fVar.d, tLObject instanceof qzc ? ((qzc) tLObject).id : -((tub) tLObject).id, ki6.a0(null, null, 2131750428, str3, f7f.e(tLObject)));
                            break;
                        }
                    } else {
                        qzc qzcVar = (qzc) tLObject;
                        i8d i8dVar = (i8d) tLObject2;
                        if (!h7f.c(i2, str2)) {
                            if (!c.F(i2).R()) {
                                f7f.j(f7f.k(), "WALLET_UNAVAILABLE");
                                break;
                            } else {
                                Activity activity = d7fVar.a;
                                int i3 = d7fVar.b;
                                String str4 = d7fVar.d;
                                wie wieVar = d7fVar.f;
                                String i4 = h50.i("@", str4);
                                String r = n6f.r(qzcVar);
                                ma5 ma5Var = new ma5(i8dVar.nft_address, i8dVar.amount, i8dVar.payload, null, 3);
                                boolean[] zArr2 = new boolean[1];
                                WeakReference weakReference = h7f.c;
                                c18 c18Var = weakReference == null ? null : (c18) weakReference.get();
                                if (c18Var == null || !c18Var.isShowing()) {
                                    c18 c18Var2 = new c18(activity, i3, null, wieVar);
                                    nee neeVar = c18Var2.X1;
                                    h7f.c = new WeakReference(c18Var2);
                                    c18Var2.c1(nm.X2(ki6.a0(null, null, 2131750420, i4)), ki6.M0(2131750419, null));
                                    neeVar.g(ki6.M0(2131750418, null), i4, null, null);
                                    neeVar.g(ki6.M0(2131750421, null), r, null, null);
                                    neeVar.g(ki6.M0(2131749396, null), d28.l(i8dVar.amount), null, null);
                                    c18Var2.Z0(ki6.M0(2131750426, null));
                                    c18Var2.o2 = 2131750424;
                                    c18Var2.a1(ma5Var);
                                    c18Var2.w2 = new vq2(i3, str4, c18Var2, ma5Var, (byte) 10);
                                    c18Var2.p2 = new ame(i3, str4, qzcVar, (byte) 5);
                                    c18Var2.s2 = new yma((Object) zArr2, i3, str4, (Object) qzcVar, (byte) 18);
                                    c18Var2.Y0(new g7f((Object) i4, (Object) r, b), new we7(i3, str4, zArr2, ma5Var, qzcVar, i4), new vq2(i3, str4, qzcVar, c18Var2, (byte) 11));
                                    c18Var2.show();
                                    break;
                                }
                            }
                        } else {
                            h7f.h(i2, str2, qzcVar.id);
                            h50.w(ki6.a0(null, null, 2131750417, "@".concat(str2), f7f.e(qzcVar)), f7f.k(), R.raw.contact_check, 36);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ jc5(boolean[] zArr, ze zeVar, boolean z, d7f d7fVar, TLObject tLObject, String str) {
        this.c = zArr;
        this.d = zeVar;
        this.b = z;
        this.e = d7fVar;
        this.f = tLObject;
        this.g = str;
    }
}
