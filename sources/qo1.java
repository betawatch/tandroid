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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qo1 implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qo1(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override // iic
    public final void a(Object obj, Object obj2) {
        e S;
        byte b = this.a;
        TLRPC.Updates updates = null;
        int i = this.b;
        byte b2 = 1;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                bw1 bw1Var = (bw1) obj4;
                bw1Var.getClass();
                ol.d3(new nb7((Object) bw1Var, this.b, obj, obj2, obj3, (byte) 8));
                break;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                nk5 nk5Var = (nk5) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = LaunchActivity.C1;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    yg7.s1(launchActivity.P).X3(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    ol.d3(new nk5(launchActivity, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, (byte) 18));
                }
                ol.d3(new nb7((Object) launchActivity, (Object) nk5Var, (Object) tL_error, (Object) updates, this.b, (byte) 18));
                break;
            case 2:
                PasskeysActivity passkeysActivity = (PasskeysActivity) obj4;
                TL_account.Passkey passkey = (TL_account.Passkey) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList = passkeysActivity.b;
                if (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolFalse) {
                    b41.b0(passkeysActivity).f0("FALSE", false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), passkey);
                    passkeysActivity.a.g3.O(true);
                    break;
                } else if (tL_error2 != null) {
                    b41.b0(passkeysActivity).g0(tL_error2, false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), passkey);
                    passkeysActivity.a.g3.O(true);
                    break;
                }
                break;
            case 3:
                iic iicVar = (iic) obj4;
                Context context = (Context) obj3;
                a33 a33Var = (a33) obj;
                Throwable th = (Throwable) obj2;
                if ((th instanceof q23) || (th instanceof u23)) {
                    ol.d3(new p55(iicVar, b2));
                    break;
                } else if (th instanceof v23) {
                    ol.d3(new p55(iicVar, (byte) 2));
                    break;
                } else if (th != null) {
                    ue4.g(th, true);
                    ol.d3(new rp7(iicVar, th, (byte) 24));
                    break;
                } else {
                    TL_account.registerPasskey registerpasskey = new TL_account.registerPasskey();
                    try {
                        JSONObject jSONObject = new JSONObject(a33Var.a.getString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON"));
                        TL_account.inputPasskeyCredentialPublicKey inputpasskeycredentialpublickey = new TL_account.inputPasskeyCredentialPublicKey();
                        registerpasskey.credential = inputpasskeycredentialpublickey;
                        inputpasskeycredentialpublickey.id = jSONObject.getString("id");
                        registerpasskey.credential.raw_id = jSONObject.getString("rawId");
                        JSONObject jSONObject2 = jSONObject.getJSONObject("response");
                        TL_account.inputPasskeyResponseRegister inputpasskeyresponseregister = new TL_account.inputPasskeyResponseRegister();
                        TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                        inputpasskeyresponseregister.client_data = tL_dataJSON;
                        tL_dataJSON.data = new String(Base64.decode(jSONObject2.getString("clientDataJSON"), 8));
                        inputpasskeyresponseregister.attestation_object = Base64.decode(jSONObject2.getString("attestationObject"), 8);
                        StringBuilder sb = new StringBuilder();
                        sb.append("AAGUID: ");
                        byte[] copyOfRange = Arrays.copyOfRange(inputpasskeyresponseregister.attestation_object, 67, 83);
                        StringBuilder sb2 = new StringBuilder(copyOfRange.length << 1);
                        for (byte b3 : copyOfRange) {
                            sb2.append(String.format("%02x", Byte.valueOf(b3)));
                        }
                        sb.append(sb2.toString());
                        ue4.b(sb.toString());
                        registerpasskey.credential.response = inputpasskeyresponseregister;
                        ol.d3(new u76((Object) context, this.b, (Object) registerpasskey, (Object) iicVar, (byte) 18));
                        break;
                    } catch (Exception e) {
                        ue4.g(e, true);
                        ol.d3(new q55(iicVar, e, (byte) 3));
                        return;
                    }
                }
                break;
            case 4:
                pic picVar = (pic) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                HashSet hashSet = ((yac) obj4).G;
                if (tL_textWithEntities != null) {
                    hashSet.remove(Integer.valueOf(i));
                    picVar.a(tL_textWithEntities);
                    break;
                } else if (tL_error3 != null) {
                    if ("SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error3.text) && (S = LaunchActivity.S()) != null) {
                        t31 K = b41.b0(S).K(R.raw.star_premium_2, of6.M0(2131743970, null), of6.M0(2131743969, null), new mx8(S, (byte) 28));
                        K.j = 5000;
                        K.k(true);
                    }
                    hashSet.remove(Integer.valueOf(i));
                    picVar.a(null);
                    break;
                }
                break;
            default:
                dzc dzcVar = (dzc) obj4;
                TL_wallet.card cardVar = (TL_wallet.card) obj3;
                TL_wallet.card cardVar2 = (TL_wallet.card) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                dzcVar.g1 = 0;
                if (cardVar2 != null) {
                    dzc.g0(i, cardVar2);
                    if (!dzcVar.b1) {
                        if (dzcVar.e1) {
                            dzcVar.c1 = cardVar2;
                            dzcVar.d1 = dzc.U(cardVar2);
                            dzcVar.R();
                            break;
                        } else {
                            dzcVar.d(cardVar2);
                            break;
                        }
                    }
                } else {
                    if (cardVar != null) {
                        dzc.g0(i, cardVar);
                    }
                    if (!dzcVar.b1) {
                        if (tL_error4 != null) {
                            b41.b0(dzcVar.a).g0(tL_error4, false);
                            if ("WALLET_NFT_NOT_OWNED".equals(tL_error4.text)) {
                                dzcVar.E1 = true;
                                c.D(i).B().d();
                            }
                        }
                        dzcVar.e1 = false;
                        TL_wallet.card cardVar3 = dzcVar.c1;
                        if (cardVar3 != null) {
                            dzcVar.d(cardVar3);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ qo1(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
