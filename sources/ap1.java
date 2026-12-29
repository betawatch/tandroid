// default package

import android.content.Context;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ap1 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ap1(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        e T;
        byte b = this.a;
        byte b2 = 2;
        y1d y1dVar = null;
        int i = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                yv1 yv1Var = (yv1) obj4;
                yv1Var.getClass();
                nm.h3(new xe7((Object) yv1Var, this.b, obj, obj2, obj3, (byte) 8));
                break;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                m66 m66Var = (m66) obj3;
                ldd lddVar = (ldd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = LaunchActivity.I1;
                if (lddVar instanceof mdd) {
                    y1dVar = ((mdd) lddVar).updates;
                    mk7.w1(launchActivity.S).d4(y1dVar, false);
                } else if (lddVar instanceof ndd) {
                    nm.h3(new m66(launchActivity, (ndd) lddVar, b2));
                }
                nm.h3(new xe7((Object) launchActivity, (Object) m66Var, (Object) tL_error, (Object) y1dVar, this.b, (byte) 18));
                break;
            case 2:
                PasskeysActivity passkeysActivity = (PasskeysActivity) obj4;
                mkc mkcVar = (mkc) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList = passkeysActivity.b;
                if (mob.d(psb.a, (TLEnumObject) obj)) {
                    v41.b0(passkeysActivity).f0("FALSE", false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), mkcVar);
                    passkeysActivity.a.j3.O(true);
                    break;
                } else if (tL_error2 != null) {
                    v41.b0(passkeysActivity).g0(tL_error2, false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), mkcVar);
                    passkeysActivity.a.j3.O(true);
                    break;
                }
                break;
            case 3:
                nbf nbfVar = (nbf) obj4;
                Context context = (Context) obj3;
                a33 a33Var = (a33) obj;
                Throwable th = (Throwable) obj2;
                if ((th instanceof r23) || (th instanceof v23)) {
                    nm.h3(new r95(nbfVar, b2));
                    break;
                } else {
                    byte b3 = 3;
                    if (th instanceof w23) {
                        nm.h3(new r95(nbfVar, b3));
                        break;
                    } else if (th != null) {
                        ug4.g(th, true);
                        nm.h3(new lv7(nbfVar, th, (byte) 24));
                        break;
                    } else {
                        hod hodVar = new hod();
                        try {
                            JSONObject jSONObject = new JSONObject(a33Var.a.getString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON"));
                            y7c y7cVar = new y7c();
                            hodVar.credential = y7cVar;
                            y7cVar.id = jSONObject.getString("id");
                            hodVar.credential.raw_id = jSONObject.getString("rawId");
                            JSONObject jSONObject2 = jSONObject.getJSONObject("response");
                            b8c b8cVar = new b8c();
                            d0c d0cVar = new d0c();
                            b8cVar.client_data = d0cVar;
                            d0cVar.data = new String(Base64.decode(jSONObject2.getString("clientDataJSON"), 8));
                            b8cVar.attestation_object = Base64.decode(jSONObject2.getString("attestationObject"), 8);
                            StringBuilder sb = new StringBuilder();
                            sb.append("AAGUID: ");
                            byte[] copyOfRange = Arrays.copyOfRange(b8cVar.attestation_object, 67, 83);
                            StringBuilder sb2 = new StringBuilder(copyOfRange.length << 1);
                            for (byte b4 : copyOfRange) {
                                sb2.append(String.format("%02x", Byte.valueOf(b4)));
                            }
                            sb.append(sb2.toString());
                            ug4.b(sb.toString());
                            hodVar.credential.response = b8cVar;
                            nm.h3(new ya6((Object) context, this.b, (Object) hodVar, (Object) nbfVar, (byte) 18));
                            break;
                        } catch (Exception e) {
                            ug4.g(e, true);
                            nm.h3(new t95(nbfVar, e, (byte) 3));
                            return;
                        }
                    }
                }
                break;
            case 4:
                ubf ubfVar = (ubf) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                HashSet hashSet = ((x3f) obj4).L;
                if (tL_textWithEntities != null) {
                    hashSet.remove(Integer.valueOf(i));
                    ubfVar.a(tL_textWithEntities);
                    break;
                } else if (tL_error3 != null) {
                    if ("SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error3.text) && (T = LaunchActivity.T()) != null) {
                        o41 K = v41.b0(T).K(R.raw.star_premium_2, fj6.M0(2131743746, null), fj6.M0(2131743745, null), new h29(T, (byte) 9));
                        K.j = 5000;
                        K.k(true);
                    }
                    hashSet.remove(Integer.valueOf(i));
                    ubfVar.a(null);
                    break;
                }
                break;
            default:
                auf aufVar = (auf) obj4;
                TL_wallet.card cardVar = (TL_wallet.card) obj3;
                TL_wallet.card cardVar2 = (TL_wallet.card) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                aufVar.j1 = 0;
                if (cardVar2 != null) {
                    auf.g0(i, cardVar2);
                    if (!aufVar.e1) {
                        if (aufVar.h1) {
                            aufVar.f1 = cardVar2;
                            aufVar.g1 = auf.U(cardVar2);
                            aufVar.R();
                            break;
                        } else {
                            aufVar.d(cardVar2);
                            break;
                        }
                    }
                } else {
                    if (cardVar != null) {
                        auf.g0(i, cardVar);
                    }
                    if (!aufVar.e1) {
                        if (tL_error4 != null) {
                            v41.b0(aufVar.a).g0(tL_error4, false);
                            if ("WALLET_NFT_NOT_OWNED".equals(tL_error4.text)) {
                                aufVar.H1 = true;
                                c.F(i).D().d();
                            }
                        }
                        aufVar.h1 = false;
                        TL_wallet.card cardVar3 = aufVar.f1;
                        if (cardVar3 != null) {
                            aufVar.d(cardVar3);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ ap1(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
