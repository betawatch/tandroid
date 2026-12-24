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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ke5 implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ke5(lxc lxcVar, boolean z, TLObject tLObject, String str) {
        this.a = (byte) 2;
        this.c = lxcVar;
        this.b = z;
        this.d = tLObject;
        this.e = str;
    }

    @Override // dyc
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                ye5 ye5Var = (ye5) this.d;
                dyc dycVar = (dyc) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge != null) {
                    int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                    StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                    ax2.w(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                    sb.append(proofchallenge.expires - currentTime);
                    sb.append("s");
                    c.V(sb.toString());
                    Utilities.d.b(new me5(cVar, z, ye5Var, proofchallenge, currentTime, dycVar));
                    break;
                } else {
                    ye5Var.close();
                    dycVar.a(null, tL_error == null ? "NULL_ERROR" : tL_error.text);
                    break;
                }
            case 1:
                fh5 fh5Var = (fh5) this.c;
                se seVar = (se) this.d;
                bh5 bh5Var = (bh5) this.e;
                boolean z2 = this.b;
                ye5 ye5Var2 = (ye5) obj;
                String str = (String) obj2;
                if (ye5Var2 != null && str == null) {
                    ye5 b = ye5Var2.b();
                    je5 je5Var = new je5(b, seVar, (byte) 8);
                    String str2 = bh5Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = bh5Var.a;
                    if (!"sendTransaction".equals(str2) || !pq7.v1(fh5Var.a).d4.contains(fh5.k(tonconnectsession.id, bh5Var.b).concat(".transfer"))) {
                        xg5 xg5Var = new xg5(fh5Var, bh5Var, je5Var, z2, b);
                        if (!tonconnectsession.closed) {
                            TLMethod_wallet_tonConnectRegisterKey tLMethod_wallet_tonConnectRegisterKey = new TLMethod_wallet_tonConnectRegisterKey();
                            tLMethod_wallet_tonConnectRegisterKey.session_id = tonconnectsession.id;
                            tLMethod_wallet_tonConnectRegisterKey.client_id = tonconnectsession.client_id;
                            fh5Var.f.sendRequestTyped(tLMethod_wallet_tonConnectRegisterKey, new oc((byte) 0), new jx0((Object) je5Var, (Object) b, (Object) bh5Var, (Object) xg5Var, (byte) 10));
                            break;
                        } else {
                            xg5Var.a(null);
                            break;
                        }
                    } else {
                        fh5Var.B(bh5Var, b, je5Var);
                        break;
                    }
                } else {
                    if (str == null) {
                        str = "Recovery phrase is unavailable";
                    }
                    seVar.a(str);
                    break;
                }
            default:
                lxc lxcVar = (lxc) this.c;
                boolean z3 = this.b;
                TLObject tLObject = (TLObject) this.d;
                String str3 = (String) this.e;
                TLObject tLObject2 = (TLObject) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                lxcVar.p = false;
                String str4 = lxcVar.d;
                int i = lxcVar.b;
                if (!z3 || !(tLObject2 instanceof TL_fragment.TL_assignUsernameResultWallet)) {
                    if (!(tLObject2 instanceof TL_fragment.TL_assignUsernameResultAssigned)) {
                        nxc.j(lxcVar.o, tL_error2 != null ? tL_error2.text : null);
                        break;
                    } else {
                        if (z3) {
                            oxc.a(i, str4);
                        } else if (oxc.c(i, str4)) {
                            oxc.h(i, str4, 0L);
                        }
                        long j = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : -((TLRPC.Chat) tLObject).id;
                        fxc fxcVar = lxcVar.n;
                        if (fxcVar != null) {
                            fxcVar.run();
                        }
                        nxc.i(lxcVar.b, lxcVar.c, lxcVar.d, j, xo6.a0(null, null, 2131750428, str3, nxc.e(tLObject)));
                        break;
                    }
                } else {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    TL_fragment.TL_assignUsernameResultWallet tL_assignUsernameResultWallet = (TL_fragment.TL_assignUsernameResultWallet) tLObject2;
                    if (!oxc.c(i, str4)) {
                        if (!c.F(i).R()) {
                            nxc.j(lxcVar.o, "WALLET_UNAVAILABLE");
                            break;
                        } else {
                            Activity activity = lxcVar.a;
                            int i2 = lxcVar.b;
                            String str5 = lxcVar.d;
                            h8c h8cVar = lxcVar.f;
                            fxc fxcVar2 = lxcVar.n;
                            hxc hxcVar = lxcVar.m;
                            String i3 = y50.i("@", str5);
                            String r = uwc.r(user);
                            we5 we5Var = new we5(tL_assignUsernameResultWallet.nft_address, tL_assignUsernameResultWallet.amount, tL_assignUsernameResultWallet.payload, null, 3);
                            boolean[] zArr = new boolean[1];
                            WeakReference weakReference = oxc.c;
                            x88 x88Var = weakReference == null ? null : (x88) weakReference.get();
                            if (x88Var == null || !x88Var.isShowing()) {
                                x88 x88Var2 = new x88(activity, i2, null, h8cVar);
                                r3c r3cVar = x88Var2.X1;
                                oxc.c = new WeakReference(x88Var2);
                                x88Var2.c1(cn.W2(xo6.a0(null, null, 2131750421, i3)), xo6.M0(2131750420, null));
                                r3cVar.g(xo6.M0(2131750419, null), i3, null, null);
                                r3cVar.g(xo6.M0(2131750429, null), r, null, null);
                                r3cVar.g(xo6.M0(2131749393, null), z98.l(tL_assignUsernameResultWallet.amount), null, null);
                                x88Var2.Z0(xo6.M0(2131750426, null));
                                x88Var2.o2 = 2131750424;
                                x88Var2.a1(we5Var);
                                x88Var2.w2 = new st2(i2, str5, x88Var2, we5Var, (byte) 10);
                                x88Var2.p2 = new fec(i2, (Object) str5, (Object) user, (byte) 3);
                                x88Var2.s2 = new qxa((Object) zArr, i2, str5, (Object) user, (byte) 18);
                                x88Var2.Y0(new fpb((Object) fxcVar2, (Object) i3, (Object) r, (byte) 24), new um7(i2, str5, zArr, we5Var, user, i3), new me6(i2, str5, user, hxcVar, x88Var2));
                                x88Var2.show();
                                break;
                            }
                        }
                    } else {
                        oxc.h(i, str4, user.id);
                        y50.w(xo6.a0(null, null, 2131750418, "@".concat(str4), nxc.e(user)), lxcVar.o, R.raw.contact_check, 36);
                        hxc hxcVar2 = lxcVar.m;
                        if (hxcVar2 != null) {
                            hxcVar2.run();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ ke5(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }
}
