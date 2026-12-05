// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b85 implements yjc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ b85(b95 b95Var, d75 d75Var, v65 v65Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        this.a = (byte) 3;
        this.b = b95Var;
        this.d = d75Var;
        this.e = v65Var;
        this.f = tonconnectsession;
        this.c = str;
        this.g = bArr;
    }

    @Override // yjc
    public final void a(Object obj, Object obj2) {
        TL_wallet.tonConnectSession tonconnectsession;
        int i = 0;
        switch (this.a) {
            case 0:
                b95 b95Var = (b95) this.b;
                ga6 ga6Var = (ga6) this.d;
                String str = (String) this.c;
                String str2 = (String) this.e;
                String str3 = (String) this.f;
                String str4 = (String) this.g;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                b95Var.getClass();
                if (tL_error != null || tonconnectsession2 == null) {
                    ga6Var.a(null, b95.z(tL_error, "createSession"));
                    break;
                } else {
                    ArrayList arrayList = b95Var.d;
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj3;
                        if (tonconnectsession3.id == tonconnectsession2.id && (tonconnectsession3.manifest != null || tonconnectsession3.manifest_error != null || tonconnectsession3.closed || tonconnectsession3.closing)) {
                            tonconnectsession = tonconnectsession3;
                            b95Var.p(tonconnectsession);
                            ga6Var.a(new w85(tonconnectsession, str, str2, str3, str4), null);
                            break;
                        }
                    }
                    tonconnectsession = tonconnectsession2;
                    b95Var.p(tonconnectsession);
                    ga6Var.a(new w85(tonconnectsession, str, str2, str3, str4), null);
                }
                break;
            case 1:
                b95 b95Var2 = (b95) this.b;
                d75 d75Var = (d75) this.d;
                TL_wallet.tonConnectSession tonconnectsession4 = (TL_wallet.tonConnectSession) this.e;
                String str5 = (String) this.c;
                byte[] bArr = (byte[]) this.f;
                w85 w85Var = (w85) this.g;
                v65 v65Var = (v65) obj;
                String str6 = (String) obj2;
                b95Var2.getClass();
                if (str6 == null) {
                    if (v65Var != null) {
                        v65 b = v65Var.b();
                        Utilities.e.b(new gf7((Object) b95Var2, (Object) b, (Object) tonconnectsession4, (Object) str5, (Object) bArr, (Object) w85Var, (Object) new d75(b, d75Var, (byte) 1), (byte) 8));
                        break;
                    } else {
                        str6 = "Recovery phrase is unavailable";
                    }
                }
                d75Var.a(str6);
                break;
            case 2:
                b95 b95Var3 = (b95) this.b;
                gg2 gg2Var = (gg2) this.d;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.e;
                String str7 = (String) this.c;
                byte[] bArr2 = (byte[]) this.f;
                JSONArray jSONArray = (JSONArray) this.g;
                TL_wallet.tonConnectSession tonconnectsession5 = (TL_wallet.tonConnectSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                c cVar = b95Var3.b;
                if (tL_error2 == null && tonconnectsession5 != null) {
                    if (tonconnectsession5.id != tL_urlAuthResultRequest.tc_session_id || !tL_urlAuthResultRequest.tc_client_id.equals(tonconnectsession5.dapp_client_id) || tonconnectsession5.closed || tonconnectsession5.closing || tonconnectsession5.nonce == null || !TextUtils.equals(str7, cVar.y()) || !Arrays.equals(bArr2, cVar.E())) {
                        gg2Var.a(null, "Wallet or TON Connect session changed. Open the request again.");
                        break;
                    } else {
                        cVar.F(true, false, false, new a85(b95Var3, gg2Var, tonconnectsession5, str7, bArr2, jSONArray, tL_urlAuthResultRequest));
                        break;
                    }
                } else {
                    gg2Var.a(null, b95.z(tL_error2, "createSession"));
                    break;
                }
                break;
            case 3:
                b95 b95Var4 = (b95) this.b;
                d75 d75Var2 = (d75) this.d;
                v65 v65Var2 = (v65) this.e;
                TL_wallet.tonConnectSession tonconnectsession6 = (TL_wallet.tonConnectSession) this.f;
                String str8 = (String) this.c;
                byte[] bArr3 = (byte[]) this.g;
                TL_wallet.tonConnectNextEventId tonconnectnexteventid = (TL_wallet.tonConnectNextEventId) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                b95Var4.getClass();
                if (tL_error3 == null && tonconnectnexteventid != null) {
                    Utilities.e.b(new gf7((Object) b95Var4, (Object) v65Var2, (Object) tonconnectsession6, (Object) str8, (Object) bArr3, (Object) tonconnectnexteventid, (Object) d75Var2, (byte) 10));
                    break;
                } else {
                    d75Var2.a(b95.z(tL_error3, "getNextEventId"));
                    break;
                }
            case 4:
                o95 o95Var = (o95) this.b;
                int[] iArr = (int[]) this.d;
                c cVar2 = (c) this.c;
                TextView textView = (TextView) this.e;
                a95 a95Var = (a95) this.f;
                dp1 dp1Var = (dp1) this.g;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str9 = (String) obj2;
                if (!o95Var.e && !o95Var.d) {
                    if (wallettransaction != null && wallettransaction.traceSucceeded && !wallettransaction.traceIncomplete) {
                        iArr[0] = 1;
                        SpannableStringBuilder r = c.r(wallettransaction.fee, true);
                        CharSequence q = cVar2.q(wallettransaction.fee, true);
                        textView.setText(TextUtils.isEmpty(q) ? ag6.V(null, null, 2131742711, r) : ag6.V(null, null, 2131742710, r, q));
                    } else if (cVar2.A() < a95Var.c) {
                        iArr[0] = 2;
                        textView.setText(ag6.M0(2131742657, null));
                    } else {
                        iArr[0] = 3;
                        textView.setText(ag6.M0(2131742499, null));
                        if (str9 != null) {
                            b95.m("widget preview", str9);
                        }
                    }
                    dp1Var.run();
                    break;
                }
                break;
            default:
                d2b d2bVar = (d2b) this.b;
                boolean[] zArr = (boolean[]) this.d;
                TextView textView2 = (TextView) this.c;
                TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr = (TL_stars.starGiftDepositPayload[]) this.e;
                Runnable[] runnableArr = (Runnable[]) this.f;
                long[] jArr = (long[]) this.g;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                if (!zArr[0]) {
                    if (stargiftdepositpayload != null) {
                        stargiftdepositpayloadArr[0] = stargiftdepositpayload;
                        if (c.D(d2bVar.a).A() >= stargiftdepositpayload.amount) {
                            runnableArr[0] = c.D(d2bVar.a).j(stargiftdepositpayload, new xe7(textView2, jArr, (byte) 11));
                            break;
                        } else {
                            textView2.setVisibility(8);
                            break;
                        }
                    } else {
                        textView2.setVisibility(8);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ b85(b95 b95Var, Object obj, TLObject tLObject, String str, byte[] bArr, Object obj2, byte b) {
        this.a = b;
        this.b = b95Var;
        this.d = obj;
        this.e = tLObject;
        this.c = str;
        this.f = bArr;
        this.g = obj2;
    }

    public /* synthetic */ b85(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
        this.g = obj6;
    }
}
