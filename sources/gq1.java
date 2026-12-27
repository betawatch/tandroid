// default package

import android.content.Context;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gq1 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gq1(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        e T;
        byte b = this.a;
        byte b2 = 2;
        TLRPC.Updates updates = null;
        int i = this.b;
        byte b3 = 1;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                qx1 qx1Var = (qx1) obj4;
                qx1Var.getClass();
                an.h3(new ek7((Object) qx1Var, this.b, obj, obj2, obj3, (byte) 8));
                break;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                fc6 fc6Var = (fc6) obj3;
                vjc vjcVar = (vjc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = LaunchActivity.I1;
                if (vjcVar instanceof wjc) {
                    updates = ((wjc) vjcVar).updates;
                    wp7.w1(launchActivity.S).f4(updates, false);
                } else if (vjcVar instanceof xjc) {
                    an.h3(new fc6(launchActivity, (xjc) vjcVar, b2));
                }
                an.h3(new ek7((Object) launchActivity, (Object) fc6Var, (Object) tL_error, (Object) updates, this.b, (byte) 18));
                break;
            case 2:
                PasskeysActivity passkeysActivity = (PasskeysActivity) obj4;
                e5c e5cVar = (e5c) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList = passkeysActivity.b;
                if (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolFalse) {
                    w51.b0(passkeysActivity).f0("FALSE", false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), e5cVar);
                    passkeysActivity.a.j3.O(true);
                    break;
                } else if (tL_error2 != null) {
                    w51.b0(passkeysActivity).g0(tL_error2, false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), e5cVar);
                    passkeysActivity.a.j3.O(true);
                    break;
                }
                break;
            case 3:
                xfe xfeVar = (xfe) obj4;
                Context context = (Context) obj3;
                u53 u53Var = (u53) obj;
                Throwable th = (Throwable) obj2;
                if ((th instanceof k53) || (th instanceof o53)) {
                    an.h3(new td5(xfeVar, b3));
                    break;
                } else if (th instanceof p53) {
                    an.h3(new td5(xfeVar, b2));
                    break;
                } else if (th != null) {
                    lk4.g(th, true);
                    an.h3(new n18(xfeVar, th, (byte) 19));
                    break;
                } else {
                    zrc zrcVar = new zrc();
                    try {
                        JSONObject jSONObject = new JSONObject(u53Var.a.getString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON"));
                        TL_account.inputPasskeyCredentialPublicKey inputpasskeycredentialpublickey = new TL_account.inputPasskeyCredentialPublicKey();
                        zrcVar.credential = inputpasskeycredentialpublickey;
                        inputpasskeycredentialpublickey.id = jSONObject.getString("id");
                        zrcVar.credential.raw_id = jSONObject.getString("rawId");
                        JSONObject jSONObject2 = jSONObject.getJSONObject("response");
                        TL_account.inputPasskeyResponseRegister inputpasskeyresponseregister = new TL_account.inputPasskeyResponseRegister();
                        e1c e1cVar = new e1c();
                        inputpasskeyresponseregister.client_data = e1cVar;
                        e1cVar.data = new String(Base64.decode(jSONObject2.getString("clientDataJSON"), 8));
                        inputpasskeyresponseregister.attestation_object = Base64.decode(jSONObject2.getString("attestationObject"), 8);
                        StringBuilder sb = new StringBuilder();
                        sb.append("AAGUID: ");
                        byte[] copyOfRange = Arrays.copyOfRange(inputpasskeyresponseregister.attestation_object, 67, 83);
                        StringBuilder sb2 = new StringBuilder(copyOfRange.length << 1);
                        for (byte b4 : copyOfRange) {
                            sb2.append(String.format("%02x", Byte.valueOf(b4)));
                        }
                        sb.append(sb2.toString());
                        lk4.b(sb.toString());
                        zrcVar.credential.response = inputpasskeyresponseregister;
                        an.h3(new ug6((Object) context, this.b, (Object) zrcVar, (Object) xfeVar, (byte) 18));
                        break;
                    } catch (Exception e) {
                        lk4.g(e, true);
                        an.h3(new ud5(xfeVar, e, (byte) 3));
                        return;
                    }
                }
                break;
            case 4:
                ege egeVar = (ege) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                HashSet hashSet = ((z7e) obj4).L;
                if (tL_textWithEntities != null) {
                    hashSet.remove(Integer.valueOf(i));
                    egeVar.a(tL_textWithEntities);
                    break;
                } else if (tL_error3 != null) {
                    if ("SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error3.text) && (T = LaunchActivity.T()) != null) {
                        p51 K = w51.b0(T).K(R.raw.star_premium_2, oo6.M0(2131743780, null), oo6.M0(2131743779, null), new l89(T, (byte) 9));
                        K.j = 5000;
                        K.k(true);
                    }
                    hashSet.remove(Integer.valueOf(i));
                    egeVar.a(null);
                    break;
                }
                break;
            default:
                gye gyeVar = (gye) obj4;
                TL_wallet.card cardVar = (TL_wallet.card) obj3;
                TL_wallet.card cardVar2 = (TL_wallet.card) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                gyeVar.j1 = 0;
                if (cardVar2 != null) {
                    gye.g0(i, cardVar2);
                    if (!gyeVar.e1) {
                        if (gyeVar.h1) {
                            gyeVar.f1 = cardVar2;
                            gyeVar.g1 = gye.U(cardVar2);
                            gyeVar.R();
                            break;
                        } else {
                            gyeVar.d(cardVar2);
                            break;
                        }
                    }
                } else {
                    if (cardVar != null) {
                        gye.g0(i, cardVar);
                    }
                    if (!gyeVar.e1) {
                        if (tL_error4 != null) {
                            w51.b0(gyeVar.a).g0(tL_error4, false);
                            if ("WALLET_NFT_NOT_OWNED".equals(tL_error4.text)) {
                                gyeVar.H1 = true;
                                c.F(i).D().d();
                            }
                        }
                        gyeVar.h1 = false;
                        TL_wallet.card cardVar3 = gyeVar.f1;
                        if (cardVar3 != null) {
                            gyeVar.d(cardVar3);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ gq1(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
