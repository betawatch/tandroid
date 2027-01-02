// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class e75 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ e75(e85 e85Var, m55 m55Var, z55 z55Var, y1d y1dVar, String str, byte[] bArr) {
        this.a = (byte) 3;
        this.b = e85Var;
        this.d = m55Var;
        this.g = z55Var;
        this.e = y1dVar;
        this.c = str;
        this.f = bArr;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        y1d y1dVar;
        int i = 0;
        switch (this.a) {
            case 0:
                e85 e85Var = (e85) this.b;
                m55 m55Var = (m55) this.d;
                y1d y1dVar2 = (y1d) this.e;
                String str = (String) this.c;
                byte[] bArr = (byte[]) this.f;
                a85 a85Var = (a85) this.g;
                z55 z55Var = (z55) obj;
                String str2 = (String) obj2;
                e85Var.getClass();
                if (str2 == null) {
                    if (z55Var != null) {
                        z55 b = z55Var.b();
                        Utilities.e.b(new lb7(e85Var, b, y1dVar2, str, bArr, a85Var, new m55(b, m55Var, (byte) 3), (byte) 9));
                        break;
                    } else {
                        str2 = "Recovery phrase is unavailable";
                    }
                }
                m55Var.a(str2);
                break;
            case 1:
                e85 e85Var2 = (e85) this.b;
                h76 h76Var = (h76) this.d;
                String str3 = (String) this.c;
                String str4 = (String) this.e;
                String str5 = (String) this.f;
                String str6 = (String) this.g;
                y1d y1dVar3 = (y1d) obj;
                bvb bvbVar = (bvb) obj2;
                e85Var2.getClass();
                if (bvbVar != null || y1dVar3 == null) {
                    h76Var.a(null, e85.z(bvbVar, "createSession"));
                    break;
                } else {
                    ArrayList arrayList = e85Var2.d;
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        y1d y1dVar4 = (y1d) obj3;
                        if (y1dVar4.id == y1dVar3.id && (y1dVar4.manifest != null || y1dVar4.manifest_error != null || y1dVar4.closed || y1dVar4.closing)) {
                            y1dVar = y1dVar4;
                            e85Var2.p(y1dVar);
                            h76Var.a(new a85(y1dVar, str3, str4, str5, str6), null);
                            break;
                        }
                    }
                    y1dVar = y1dVar3;
                    e85Var2.p(y1dVar);
                    h76Var.a(new a85(y1dVar, str3, str4, str5, str6), null);
                }
                break;
            case 2:
                e85 e85Var3 = (e85) this.b;
                de2 de2Var = (de2) this.d;
                v8d v8dVar = (v8d) this.e;
                String str7 = (String) this.c;
                byte[] bArr2 = (byte[]) this.f;
                JSONArray jSONArray = (JSONArray) this.g;
                y1d y1dVar5 = (y1d) obj;
                bvb bvbVar2 = (bvb) obj2;
                c cVar = e85Var3.b;
                if (bvbVar2 == null && y1dVar5 != null) {
                    if (y1dVar5.id != v8dVar.tc_session_id || !v8dVar.tc_client_id.equals(y1dVar5.dapp_client_id) || y1dVar5.closed || y1dVar5.closing || y1dVar5.nonce == null || !TextUtils.equals(str7, cVar.A()) || !Arrays.equals(bArr2, cVar.G())) {
                        de2Var.a(null, "Wallet or TON Connect session changed. Open the request again.");
                        break;
                    } else {
                        cVar.H(true, false, false, new d75(e85Var3, de2Var, y1dVar5, str7, bArr2, jSONArray, v8dVar));
                        break;
                    }
                } else {
                    de2Var.a(null, e85.z(bvbVar2, "createSession"));
                    break;
                }
                break;
            case 3:
                e85 e85Var4 = (e85) this.b;
                m55 m55Var2 = (m55) this.d;
                z55 z55Var2 = (z55) this.g;
                y1d y1dVar6 = (y1d) this.e;
                String str8 = (String) this.c;
                byte[] bArr3 = (byte[]) this.f;
                w1d w1dVar = (w1d) obj;
                bvb bvbVar3 = (bvb) obj2;
                e85Var4.getClass();
                if (bvbVar3 == null && w1dVar != null) {
                    Utilities.e.b(new lb7(e85Var4, z55Var2, y1dVar6, str8, bArr3, w1dVar, m55Var2, (byte) 8));
                    break;
                } else {
                    m55Var2.a(e85.z(bvbVar3, "getNextEventId"));
                    break;
                }
            case 4:
                r85 r85Var = (r85) this.b;
                int[] iArr = (int[]) this.d;
                c cVar2 = (c) this.e;
                TextView textView = (TextView) this.c;
                d85 d85Var = (d85) this.f;
                po1 po1Var = (po1) this.g;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str9 = (String) obj2;
                if (!r85Var.e && !r85Var.d) {
                    if (wallettransaction != null && wallettransaction.traceSucceeded && !wallettransaction.traceIncomplete) {
                        iArr[0] = 1;
                        SpannableStringBuilder t = c.t(wallettransaction.fee, true);
                        CharSequence s = cVar2.s(wallettransaction.fee, true);
                        textView.setText(TextUtils.isEmpty(s) ? md6.V(null, null, 2131742463, t) : md6.V(null, null, 2131742462, t, s));
                    } else if (cVar2.C() < d85Var.c) {
                        iArr[0] = 2;
                        textView.setText(md6.M0(2131742409, null));
                    } else {
                        iArr[0] = 3;
                        textView.setText(md6.M0(2131742247, null));
                        if (str9 != null) {
                            e85.m("widget preview", str9);
                        }
                    }
                    po1Var.run();
                    break;
                }
                break;
            default:
                bta btaVar = (bta) this.b;
                boolean[] zArr = (boolean[]) this.d;
                TextView textView2 = (TextView) this.e;
                ird[] irdVarArr = (ird[]) this.c;
                Runnable[] runnableArr = (Runnable[]) this.f;
                long[] jArr = (long[]) this.g;
                ird irdVar = (ird) obj;
                if (!zArr[0]) {
                    if (irdVar != null) {
                        irdVarArr[0] = irdVar;
                        if (c.F(btaVar.a).C() >= irdVar.amount) {
                            runnableArr[0] = c.F(btaVar.a).l(irdVar, new pa7(textView2, jArr, (byte) 12));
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

    public /* synthetic */ e75(e85 e85Var, h76 h76Var, String str, String str2, String str3, String str4) {
        this.a = (byte) 1;
        this.b = e85Var;
        this.d = h76Var;
        this.c = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
    }

    public /* synthetic */ e75(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = obj4;
        this.f = obj5;
        this.g = obj6;
    }
}
