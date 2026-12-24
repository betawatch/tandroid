// default package

import android.app.Activity;
import java.lang.ref.WeakReference;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_wallet_tonConnectRegisterKey;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u85 implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ u85(cpc cpcVar, boolean z, TLObject tLObject, String str) {
        this.a = (byte) 2;
        this.c = cpcVar;
        this.b = z;
        this.d = tLObject;
        this.e = str;
    }

    @Override // vpc
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                j95 j95Var = (j95) this.d;
                vpc vpcVar = (vpc) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge != null) {
                    int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                    StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                    xu2.v(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                    sb.append(proofchallenge.expires - currentTime);
                    sb.append("s");
                    c.V(sb.toString());
                    Utilities.d.b(new x85(cVar, z, j95Var, proofchallenge, currentTime, vpcVar));
                    break;
                } else {
                    j95Var.close();
                    vpcVar.a(null, tL_error == null ? "NULL_ERROR" : tL_error.text);
                    break;
                }
            case 1:
                pb5 pb5Var = (pb5) this.c;
                rd rdVar = (rd) this.d;
                lb5 lb5Var = (lb5) this.e;
                boolean z2 = this.b;
                j95 j95Var2 = (j95) obj;
                String str = (String) obj2;
                if (j95Var2 != null && str == null) {
                    j95 b = j95Var2.b();
                    w85 w85Var = new w85(b, rdVar, (byte) 7);
                    String str2 = lb5Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = lb5Var.a;
                    if (!"sendTransaction".equals(str2) || !pk7.u1(pb5Var.a).a4.contains(pb5.k(tonconnectsession.id, lb5Var.b).concat(".transfer"))) {
                        hb5 hb5Var = new hb5(pb5Var, lb5Var, w85Var, z2, b);
                        if (!tonconnectsession.closed) {
                            TLMethod_wallet_tonConnectRegisterKey tLMethod_wallet_tonConnectRegisterKey = new TLMethod_wallet_tonConnectRegisterKey();
                            tLMethod_wallet_tonConnectRegisterKey.session_id = tonconnectsession.id;
                            tLMethod_wallet_tonConnectRegisterKey.client_id = tonconnectsession.client_id;
                            pb5Var.f.sendRequestTyped(tLMethod_wallet_tonConnectRegisterKey, new tc((byte) 0), new sv0((Object) w85Var, (Object) b, (Object) lb5Var, (Object) hb5Var, (byte) 10));
                            break;
                        } else {
                            hb5Var.a(null);
                            break;
                        }
                    } else {
                        pb5Var.B(lb5Var, b, w85Var);
                        break;
                    }
                } else {
                    if (str == null) {
                        str = "Recovery phrase is unavailable";
                    }
                    rdVar.a(str);
                    break;
                }
            default:
                cpc cpcVar = (cpc) this.c;
                boolean z3 = this.b;
                TLObject tLObject = (TLObject) this.d;
                String str3 = (String) this.e;
                TLObject tLObject2 = (TLObject) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                cpcVar.p = false;
                String str4 = cpcVar.d;
                int i = cpcVar.b;
                if (!z3 || !(tLObject2 instanceof TL_fragment.TL_assignUsernameResultWallet)) {
                    if (!(tLObject2 instanceof TL_fragment.TL_assignUsernameResultAssigned)) {
                        epc.j(cpcVar.o, tL_error2 != null ? tL_error2.text : null);
                        break;
                    } else {
                        if (z3) {
                            fpc.a(i, str4);
                        } else if (fpc.c(i, str4)) {
                            fpc.h(i, str4, 0L);
                        }
                        long j = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : -((TLRPC.Chat) tLObject).id;
                        pfc pfcVar = cpcVar.n;
                        if (pfcVar != null) {
                            pfcVar.run();
                        }
                        epc.i(cpcVar.b, cpcVar.c, cpcVar.d, j, wi6.a0(null, null, 2131750461, str3, epc.e(tLObject)));
                        break;
                    }
                } else {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    TL_fragment.TL_assignUsernameResultWallet tL_assignUsernameResultWallet = (TL_fragment.TL_assignUsernameResultWallet) tLObject2;
                    if (!fpc.c(i, str4)) {
                        if (!c.F(i).R()) {
                            epc.j(cpcVar.o, "WALLET_UNAVAILABLE");
                            break;
                        } else {
                            Activity activity = cpcVar.a;
                            int i2 = cpcVar.b;
                            String str5 = cpcVar.d;
                            k0c k0cVar = cpcVar.f;
                            pfc pfcVar2 = cpcVar.n;
                            yoc yocVar = cpcVar.m;
                            String j2 = o40.j("@", str5);
                            String r = moc.r(user);
                            h95 h95Var = new h95(tL_assignUsernameResultWallet.nft_address, tL_assignUsernameResultWallet.amount, tL_assignUsernameResultWallet.payload, null, 3);
                            boolean[] zArr = new boolean[1];
                            WeakReference weakReference = fpc.c;
                            k28 k28Var = weakReference == null ? null : (k28) weakReference.get();
                            if (k28Var == null || !k28Var.isShowing()) {
                                k28 k28Var2 = new k28(activity, i2, null, k0cVar);
                                vvb vvbVar = k28Var2.U1;
                                fpc.c = new WeakReference(k28Var2);
                                k28Var2.c1(bm.W2(wi6.a0(null, null, 2131750454, j2)), wi6.M0(2131750453, null));
                                vvbVar.g(wi6.M0(2131750452, null), j2, null, null);
                                vvbVar.g(wi6.M0(2131750462, null), r, null, null);
                                vvbVar.g(wi6.M0(2131749426, null), l38.l(tL_assignUsernameResultWallet.amount), null, null);
                                k28Var2.Z0(wi6.M0(2131750459, null));
                                k28Var2.l2 = 2131750457;
                                k28Var2.a1(h95Var);
                                k28Var2.t2 = new ir2(i2, str5, k28Var2, h95Var, (byte) 10);
                                k28Var2.m2 = new h6c(i2, (Object) str5, (Object) user, (byte) 3);
                                k28Var2.p2 = new aqa((Object) zArr, i2, str5, (Object) user, (byte) 18);
                                k28Var2.Y0(new djb(pfcVar2, j2, r, (byte) 21), new ug7(i2, str5, zArr, h95Var, user, j2), new k86(i2, str5, user, yocVar, k28Var2));
                                k28Var2.show();
                                break;
                            }
                        }
                    } else {
                        fpc.h(i, str4, user.id);
                        o40.w(wi6.a0(null, null, 2131750451, "@".concat(str4), epc.e(user)), cpcVar.o, R.raw.contact_check, 36);
                        yoc yocVar2 = cpcVar.m;
                        if (yocVar2 != null) {
                            yocVar2.run();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ u85(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }
}
