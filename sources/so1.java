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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class so1 implements yjc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ so1(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override // yjc
    public final void a(Object obj, Object obj2) {
        e S;
        byte b = this.a;
        byte b2 = 8;
        TLRPC.Updates updates = null;
        int i = this.b;
        byte b3 = 1;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                bw1 bw1Var = (bw1) obj4;
                bw1Var.getClass();
                pl.e3(new zb7((Object) bw1Var, this.b, obj, obj2, obj3, (byte) 8));
                break;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                oh5 oh5Var = (oh5) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = LaunchActivity.C1;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    kh7.s1(launchActivity.P).Z3(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    pl.e3(new oh5(launchActivity, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, (byte) 20));
                }
                pl.e3(new zb7((Object) launchActivity, (Object) oh5Var, (Object) tL_error, (Object) updates, this.b, (byte) 18));
                break;
            case 2:
                PasskeysActivity passkeysActivity = (PasskeysActivity) obj4;
                TL_account.Passkey passkey = (TL_account.Passkey) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList = passkeysActivity.b;
                if (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolFalse) {
                    c41.b0(passkeysActivity).f0("FALSE", false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), passkey);
                    passkeysActivity.a.g3.O(true);
                    break;
                } else if (tL_error2 != null) {
                    c41.b0(passkeysActivity).g0(tL_error2, false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), passkey);
                    passkeysActivity.a.g3.O(true);
                    break;
                }
                break;
            case 3:
                yjc yjcVar = (yjc) obj4;
                Context context = (Context) obj3;
                a33 a33Var = (a33) obj;
                Throwable th = (Throwable) obj2;
                if ((th instanceof q23) || (th instanceof u23)) {
                    pl.e3(new z55(yjcVar, b3));
                    break;
                } else if (th instanceof v23) {
                    pl.e3(new z55(yjcVar, (byte) 2));
                    break;
                } else if (th != null) {
                    ef4.g(th, true);
                    pl.e3(new s38(yjcVar, th, (byte) 4));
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
                        for (byte b4 : copyOfRange) {
                            sb2.append(String.format("%02x", Byte.valueOf(b4)));
                        }
                        sb.append(sb2.toString());
                        ef4.b(sb.toString());
                        registerpasskey.credential.response = inputpasskeyresponseregister;
                        pl.e3(new g86((Object) context, this.b, (Object) registerpasskey, (Object) yjcVar, (byte) 18));
                        break;
                    } catch (Exception e) {
                        ef4.g(e, true);
                        pl.e3(new a65(yjcVar, e, (byte) 3));
                        return;
                    }
                }
            case 4:
                fkc fkcVar = (fkc) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                HashSet hashSet = ((ncc) obj4).H;
                if (tL_textWithEntities != null) {
                    hashSet.remove(Integer.valueOf(i));
                    fkcVar.a(tL_textWithEntities);
                    break;
                } else if (tL_error3 != null) {
                    if ("SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error3.text) && (S = LaunchActivity.S()) != null) {
                        u31 K = c41.b0(S).K(R.raw.star_premium_2, ag6.M0(2131743925, null), ag6.M0(2131743924, null), new vy8(S, b2));
                        K.j = 5000;
                        K.k(true);
                    }
                    hashSet.remove(Integer.valueOf(i));
                    fkcVar.a(null);
                    break;
                }
                break;
            default:
                t0d t0dVar = (t0d) obj4;
                TL_wallet.card cardVar = (TL_wallet.card) obj3;
                TL_wallet.card cardVar2 = (TL_wallet.card) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                t0dVar.g1 = 0;
                if (cardVar2 != null) {
                    t0d.g0(i, cardVar2);
                    if (!t0dVar.b1) {
                        if (t0dVar.e1) {
                            t0dVar.c1 = cardVar2;
                            t0dVar.d1 = t0d.U(cardVar2);
                            t0dVar.R();
                            break;
                        } else {
                            t0dVar.d(cardVar2);
                            break;
                        }
                    }
                } else {
                    if (cardVar != null) {
                        t0d.g0(i, cardVar);
                    }
                    if (!t0dVar.b1) {
                        if (tL_error4 != null) {
                            c41.b0(t0dVar.a).g0(tL_error4, false);
                            if ("WALLET_NFT_NOT_OWNED".equals(tL_error4.text)) {
                                t0dVar.E1 = true;
                                c.D(i).B().d();
                            }
                        }
                        t0dVar.e1 = false;
                        TL_wallet.card cardVar3 = t0dVar.c1;
                        if (cardVar3 != null) {
                            t0dVar.d(cardVar3);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ so1(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
