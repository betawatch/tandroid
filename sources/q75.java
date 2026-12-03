// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ q75(bt1 bt1Var, boolean[] zArr, String str, LinearLayout linearLayout, ArrayList arrayList, String str2, zac zacVar, m8 m8Var, ArrayList arrayList2) {
        this.a = (byte) 4;
        this.b = bt1Var;
        this.h = zArr;
        this.c = str;
        this.e = linearLayout;
        this.d = arrayList;
        this.n = str2;
        this.r = zacVar;
        this.s = m8Var;
        this.f = arrayList2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String z0;
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.s;
        Object obj3 = this.r;
        Object obj4 = this.n;
        Object obj5 = this.d;
        Object obj6 = this.e;
        Object obj7 = this.c;
        Object obj8 = this.h;
        Object obj9 = this.b;
        switch (b) {
            case 0:
                t85 t85Var = (t85) obj9;
                n65 n65Var = (n65) obj8;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj6;
                String str2 = (String) obj7;
                byte[] bArr = (byte[]) obj5;
                JSONArray jSONArray = (JSONArray) obj4;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj3;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj2;
                hg2 hg2Var = (hg2) obj;
                t85Var.getClass();
                try {
                    pl.e3(new yc7((Object) t85Var, str2, (Object) bArr, (Object) t85.s(n65Var, tonconnectsession, str2, bArr, jSONArray, tL_urlAuthResultRequest.domain, null, tonconnectchallenge, t85Var.f.getCurrentTime()), (Object) hg2Var, (Object) tonconnectsession, (byte) 14));
                    break;
                } catch (Exception e) {
                    hg2Var.a(null, t85.h("prepare OAuth connect", e));
                    return;
                }
            case 1:
                final t85 t85Var2 = (t85) obj9;
                final String str3 = (String) obj7;
                final byte[] bArr2 = (byte[]) obj5;
                final TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj6;
                String str4 = ((q85) obj2).a;
                final hg2 hg2Var2 = (hg2) obj;
                final n65 n65Var2 = (n65) obj8;
                final JSONArray jSONArray2 = (JSONArray) obj4;
                final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = (TLRPC.TL_urlAuthResultRequest) obj3;
                c cVar = t85Var2.b;
                if (!TextUtils.equals(str3, cVar.y()) || !Arrays.equals(bArr2, cVar.E()) || ((str = tonconnectsession2.client_id) != null && !str4.equalsIgnoreCase(str))) {
                    hg2Var2.a(null, "Wallet or TON Connect session changed. Open the request again.");
                    break;
                } else {
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession2.id;
                    tonconnectregisterkey.client_id = str4;
                    t85Var2.f.sendRequestTyped(tonconnectregisterkey, new qc((byte) 0), new jic() { // from class: p75
                        @Override // jic
                        public final void a(Object obj10, Object obj11) {
                            t85 t85Var3 = t85.this;
                            hg2 hg2Var3 = hg2Var2;
                            n65 n65Var3 = n65Var2;
                            TL_wallet.tonConnectSession tonconnectsession3 = tonconnectsession2;
                            String str5 = str3;
                            byte[] bArr3 = bArr2;
                            JSONArray jSONArray3 = jSONArray2;
                            TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                            TL_wallet.tonConnectChallenge tonconnectchallenge2 = (TL_wallet.tonConnectChallenge) obj10;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj11;
                            t85Var3.getClass();
                            if (tL_error != null || tonconnectchallenge2 == null) {
                                hg2Var3.a(null, t85.z(tL_error, "registerKey"));
                            } else {
                                Utilities.e.b(new q75(t85Var3, n65Var3, tonconnectsession3, str5, bArr3, jSONArray3, tL_urlAuthResultRequest3, tonconnectchallenge2, hg2Var3, (byte) 0));
                            }
                        }
                    });
                    break;
                }
                break;
            case 2:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj9;
                ArrayList arrayList = (ArrayList) obj5;
                ArrayList arrayList2 = (ArrayList) obj4;
                ArrayList arrayList3 = (ArrayList) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                ArrayList arrayList5 = (ArrayList) obj;
                notificationsCustomSettingsActivity.getMessagesController().k4((ArrayList) obj8, true);
                notificationsCustomSettingsActivity.getMessagesController().d4((ArrayList) obj6, true);
                notificationsCustomSettingsActivity.getMessagesController().h4((ArrayList) obj7);
                int i = notificationsCustomSettingsActivity.s;
                if (i == 1) {
                    notificationsCustomSettingsActivity.x = arrayList;
                } else if (i == 0) {
                    notificationsCustomSettingsActivity.x = arrayList2;
                } else if (i == 3) {
                    notificationsCustomSettingsActivity.x = arrayList3;
                    notificationsCustomSettingsActivity.w = arrayList4;
                } else {
                    notificationsCustomSettingsActivity.x = arrayList5;
                }
                notificationsCustomSettingsActivity.q0(true);
                break;
            case 3:
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = (TLRPC.TL_urlAuthResultRequest) obj3;
                ly0 ly0Var = (ly0) obj9;
                ly0[] ly0VarArr = (ly0[]) obj8;
                Context context = (Context) obj6;
                int[] iArr = (int[]) obj7;
                stb stbVar = (stb) obj5;
                boolean[] zArr = (boolean[]) obj4;
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj2;
                bf bfVar = (bf) obj;
                if (!tL_urlAuthResultRequest3.request_wallet) {
                    sv7.a = ly0Var;
                    ly0Var.show();
                    break;
                } else {
                    mp7 D = t85.D(context, iArr[0], null, tL_urlAuthResultRequest3, stbVar, new h85(ly0VarArr, zArr, inputtonconnectoauthsessionArr, tL_urlAuthResultRequest3, ly0Var, bfVar, (byte) 5), new sp7(ly0VarArr, zArr, (byte) 15));
                    ly0VarArr[0] = D;
                    sv7.a = D;
                    break;
                }
            default:
                final bt1 bt1Var = (bt1) obj9;
                boolean[] zArr2 = (boolean[]) obj8;
                String str5 = (String) obj7;
                LinearLayout linearLayout = (LinearLayout) obj6;
                ArrayList arrayList6 = (ArrayList) obj5;
                String str6 = (String) obj4;
                final zac zacVar = (zac) obj3;
                final m8 m8Var = (m8) obj2;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr2[0]) {
                    if (str5 != null && (z0 = p9c.z0(p9c.E0(str5, null, null))) != null) {
                        a8 a8Var = new a8(2, bt1Var.d, bt1Var.getContext(), false, false);
                        a8Var.setChecked(true);
                        a8Var.setText(z0);
                        linearLayout.addView(a8Var);
                    }
                    int size = arrayList6.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj10 = arrayList6.get(i2);
                        i2++;
                        sac sacVar = (sac) obj10;
                        final String str7 = sacVar.a;
                        if (!TextUtils.equals(str7, str6)) {
                            a8 a8Var2 = new a8(2, bt1Var.d, bt1Var.getContext(), false, false);
                            boolean z = str5 != null && str5.equals(str7);
                            a8Var2.setChecked(z);
                            a8Var2.setText(sacVar.b);
                            if (!z) {
                                final byte b2 = 0;
                                a8Var2.setOnClickListener(new View.OnClickListener() { // from class: aac
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        byte b3 = b2;
                                        m8 m8Var2 = m8Var;
                                        String str8 = str7;
                                        zac zacVar2 = zacVar;
                                        bt1 bt1Var2 = bt1Var;
                                        switch (b3) {
                                            case 0:
                                                zacVar2.I(bt1Var2.b, str8);
                                                m8Var2.d(true);
                                                bt1Var2.b();
                                                break;
                                            default:
                                                zacVar2.I(bt1Var2.b, str8);
                                                m8Var2.d(true);
                                                bt1Var2.b();
                                                break;
                                        }
                                    }
                                });
                            }
                            linearLayout.addView(a8Var2);
                        }
                    }
                    linearLayout.addView(new j8(bt1Var.getContext(), bt1Var.d), sye.o(-1, 8));
                    int size2 = arrayList7.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj11 = arrayList7.get(i3);
                        i3++;
                        sac sacVar2 = (sac) obj11;
                        final String str8 = sacVar2.a;
                        if (!TextUtils.equals(str8, str6)) {
                            boolean z2 = str5 != null && str5.equals(str8);
                            a8 a8Var3 = new a8(2, bt1Var.d, bt1Var.getContext(), false, false);
                            a8Var3.setChecked(z2);
                            a8Var3.setText(sacVar2.b);
                            if (!z2) {
                                final byte b3 = 1;
                                a8Var3.setOnClickListener(new View.OnClickListener() { // from class: aac
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        byte b32 = b3;
                                        m8 m8Var2 = m8Var;
                                        String str82 = str8;
                                        zac zacVar2 = zacVar;
                                        bt1 bt1Var2 = bt1Var;
                                        switch (b32) {
                                            case 0:
                                                zacVar2.I(bt1Var2.b, str82);
                                                m8Var2.d(true);
                                                bt1Var2.b();
                                                break;
                                            default:
                                                zacVar2.I(bt1Var2.b, str82);
                                                m8Var2.d(true);
                                                bt1Var2.b();
                                                break;
                                        }
                                    }
                                });
                            }
                            linearLayout.addView(a8Var3);
                        }
                    }
                    zArr2[0] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ q75(t85 t85Var, String str, byte[] bArr, TL_wallet.tonConnectSession tonconnectsession, q85 q85Var, hg2 hg2Var, n65 n65Var, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.a = (byte) 1;
        this.b = t85Var;
        this.c = str;
        this.d = bArr;
        this.e = tonconnectsession;
        this.s = q85Var;
        this.f = hg2Var;
        this.h = n65Var;
        this.n = jSONArray;
        this.r = tL_urlAuthResultRequest;
    }

    public /* synthetic */ q75(Object obj, Object obj2, Object obj3, Serializable serializable, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
        this.a = b;
        this.b = obj;
        this.h = obj2;
        this.e = obj3;
        this.c = serializable;
        this.d = obj4;
        this.n = obj5;
        this.r = obj6;
        this.s = obj7;
        this.f = obj8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ q75(TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, ly0 ly0Var, ly0[] ly0VarArr, Context context, int[] iArr, stb stbVar, boolean[] zArr, TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr, bf bfVar) {
        this.a = (byte) 3;
        this.r = tL_urlAuthResultRequest;
        this.b = ly0Var;
        this.h = ly0VarArr;
        this.e = context;
        this.c = iArr;
        this.d = stbVar;
        this.n = zArr;
        this.s = inputtonconnectoauthsessionArr;
        this.f = bfVar;
    }
}
