// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf5 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ sf5(ug5 ug5Var, de5 de5Var, qe5 qe5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        this.a = (byte) 3;
        this.b = ug5Var;
        this.d = de5Var;
        this.g = qe5Var;
        this.e = tonconnectsession;
        this.c = str;
        this.f = bArr;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        TL_wallet.tonConnectSession tonconnectsession;
        int i = 0;
        switch (this.a) {
            case 0:
                ug5 ug5Var = (ug5) this.b;
                de5 de5Var = (de5) this.d;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.e;
                String str = (String) this.c;
                byte[] bArr = (byte[]) this.f;
                qg5 qg5Var = (qg5) this.g;
                qe5 qe5Var = (qe5) obj;
                String str2 = (String) obj2;
                ug5Var.getClass();
                if (str2 == null) {
                    if (qe5Var != null) {
                        qe5 b = qe5Var.b();
                        Utilities.e.b(new mn7(ug5Var, b, tonconnectsession2, str, bArr, qg5Var, new de5(b, de5Var, (byte) 5), (byte) 8));
                        break;
                    } else {
                        str2 = "Recovery phrase is unavailable";
                    }
                }
                de5Var.a(str2);
                break;
            case 1:
                ug5 ug5Var2 = (ug5) this.b;
                wi6 wi6Var = (wi6) this.d;
                String str3 = (String) this.c;
                String str4 = (String) this.e;
                String str5 = (String) this.f;
                String str6 = (String) this.g;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ug5Var2.getClass();
                if (tL_error != null || tonconnectsession3 == null) {
                    wi6Var.a(null, ug5.z(tL_error, "createSession"));
                    break;
                } else {
                    ArrayList arrayList = ug5Var2.d;
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        TL_wallet.tonConnectSession tonconnectsession4 = (TL_wallet.tonConnectSession) obj3;
                        if (tonconnectsession4.id == tonconnectsession3.id && (tonconnectsession4.manifest != null || tonconnectsession4.manifest_error != null || tonconnectsession4.closed || tonconnectsession4.closing)) {
                            tonconnectsession = tonconnectsession4;
                            ug5Var2.p(tonconnectsession);
                            wi6Var.a(new qg5(tonconnectsession, str3, str4, str5, str6), null);
                            break;
                        }
                    }
                    tonconnectsession = tonconnectsession3;
                    ug5Var2.p(tonconnectsession);
                    wi6Var.a(new qg5(tonconnectsession, str3, str4, str5, str6), null);
                }
                break;
            case 2:
                ug5 ug5Var3 = (ug5) this.b;
                ui2 ui2Var = (ui2) this.d;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.e;
                String str7 = (String) this.c;
                byte[] bArr2 = (byte[]) this.f;
                JSONArray jSONArray = (JSONArray) this.g;
                TL_wallet.tonConnectSession tonconnectsession5 = (TL_wallet.tonConnectSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                c cVar = ug5Var3.b;
                if (tL_error2 == null && tonconnectsession5 != null) {
                    if (tonconnectsession5.id != tL_urlAuthResultRequest.tc_session_id || !tL_urlAuthResultRequest.tc_client_id.equals(tonconnectsession5.dapp_client_id) || tonconnectsession5.closed || tonconnectsession5.closing || tonconnectsession5.nonce == null || !TextUtils.equals(str7, cVar.A()) || !Arrays.equals(bArr2, cVar.G())) {
                        ui2Var.a(null, "Wallet or TON Connect session changed. Open the request again.");
                        break;
                    } else {
                        cVar.H(true, false, false, new vf5(ug5Var3, ui2Var, tonconnectsession5, str7, bArr2, jSONArray, tL_urlAuthResultRequest));
                        break;
                    }
                } else {
                    ui2Var.a(null, ug5.z(tL_error2, "createSession"));
                    break;
                }
                break;
            case 3:
                ug5 ug5Var4 = (ug5) this.b;
                de5 de5Var2 = (de5) this.d;
                qe5 qe5Var2 = (qe5) this.g;
                TL_wallet.tonConnectSession tonconnectsession6 = (TL_wallet.tonConnectSession) this.e;
                String str8 = (String) this.c;
                byte[] bArr3 = (byte[]) this.f;
                k8c k8cVar = (k8c) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ug5Var4.getClass();
                if (tL_error3 == null && k8cVar != null) {
                    Utilities.e.b(new mn7(ug5Var4, qe5Var2, tonconnectsession6, str8, bArr3, k8cVar, de5Var2, (byte) 9));
                    break;
                } else {
                    de5Var2.a(ug5.z(tL_error3, "getNextEventId"));
                    break;
                }
            case 4:
                hh5 hh5Var = (hh5) this.b;
                int[] iArr = (int[]) this.d;
                c cVar2 = (c) this.e;
                TextView textView = (TextView) this.c;
                tg5 tg5Var = (tg5) this.f;
                wq1 wq1Var = (wq1) this.g;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str9 = (String) obj2;
                if (!hh5Var.e && !hh5Var.d) {
                    if (wallettransaction != null && wallettransaction.traceSucceeded && !wallettransaction.traceIncomplete) {
                        iArr[0] = 1;
                        SpannableStringBuilder t = c.t(wallettransaction.fee, true);
                        CharSequence s = cVar2.s(wallettransaction.fee, true);
                        textView.setText(TextUtils.isEmpty(s) ? oo6.V(null, null, 2131742562, t) : oo6.V(null, null, 2131742561, t, s));
                    } else if (cVar2.C() < tg5Var.c) {
                        iArr[0] = 2;
                        textView.setText(oo6.M0(2131742508, null));
                    } else {
                        iArr[0] = 3;
                        textView.setText(oo6.M0(2131742346, null));
                        if (str9 != null) {
                            ug5.m("widget preview", str9);
                        }
                    }
                    wq1Var.run();
                    break;
                }
                break;
            default:
                hdb hdbVar = (hdb) this.b;
                boolean[] zArr = (boolean[]) this.d;
                TextView textView2 = (TextView) this.e;
                inc[] incVarArr = (inc[]) this.c;
                Runnable[] runnableArr = (Runnable[]) this.f;
                long[] jArr = (long[]) this.g;
                inc incVar = (inc) obj;
                if (!zArr[0]) {
                    if (incVar != null) {
                        incVarArr[0] = incVar;
                        if (c.F(hdbVar.a).C() >= incVar.amount) {
                            runnableArr[0] = c.F(hdbVar.a).l(incVar, new pm7(textView2, jArr, (byte) 12));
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

    public /* synthetic */ sf5(ug5 ug5Var, wi6 wi6Var, String str, String str2, String str3, String str4) {
        this.a = (byte) 1;
        this.b = ug5Var;
        this.d = wi6Var;
        this.c = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
    }

    public /* synthetic */ sf5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = obj4;
        this.f = obj5;
        this.g = obj6;
    }
}
