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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ca5 implements Runnable {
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

    public /* synthetic */ ca5(it1 it1Var, boolean[] zArr, String str, LinearLayout linearLayout, ArrayList arrayList, String str2, jfc jfcVar, o8 o8Var, ArrayList arrayList2) {
        this.a = (byte) 4;
        this.b = it1Var;
        this.h = zArr;
        this.c = str;
        this.e = linearLayout;
        this.d = arrayList;
        this.n = str2;
        this.r = jfcVar;
        this.s = o8Var;
        this.f = arrayList2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String A0;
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
                fb5 fb5Var = (fb5) obj9;
                z85 z85Var = (z85) obj8;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj6;
                String str2 = (String) obj7;
                byte[] bArr = (byte[]) obj5;
                JSONArray jSONArray = (JSONArray) obj4;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj3;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj2;
                xg2 xg2Var = (xg2) obj;
                fb5Var.getClass();
                try {
                    bm.f3(new ag7((Object) fb5Var, str2, (Object) bArr, (Object) fb5.s(z85Var, tonconnectsession, str2, bArr, jSONArray, tL_urlAuthResultRequest.domain, null, tonconnectchallenge, fb5Var.f.getCurrentTime()), (Object) xg2Var, (Object) tonconnectsession, (byte) 14));
                    break;
                } catch (Exception e) {
                    xg2Var.a(null, fb5.h("prepare OAuth connect", e));
                    return;
                }
            case 1:
                final fb5 fb5Var2 = (fb5) obj9;
                final String str3 = (String) obj7;
                final byte[] bArr2 = (byte[]) obj5;
                final TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj6;
                String str4 = ((cb5) obj2).a;
                final xg2 xg2Var2 = (xg2) obj;
                final z85 z85Var2 = (z85) obj8;
                final JSONArray jSONArray2 = (JSONArray) obj4;
                final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = (TLRPC.TL_urlAuthResultRequest) obj3;
                c cVar = fb5Var2.b;
                if (!TextUtils.equals(str3, cVar.y()) || !Arrays.equals(bArr2, cVar.E()) || ((str = tonconnectsession2.client_id) != null && !str4.equalsIgnoreCase(str))) {
                    xg2Var2.a(null, "Wallet or TON Connect session changed. Open the request again.");
                    break;
                } else {
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession2.id;
                    tonconnectregisterkey.client_id = str4;
                    fb5Var2.f.sendRequestTyped(tonconnectregisterkey, new tc((byte) 0), new smc() { // from class: ba5
                        @Override // smc
                        public final void a(Object obj10, Object obj11) {
                            fb5 fb5Var3 = fb5.this;
                            xg2 xg2Var3 = xg2Var2;
                            z85 z85Var3 = z85Var2;
                            TL_wallet.tonConnectSession tonconnectsession3 = tonconnectsession2;
                            String str5 = str3;
                            byte[] bArr3 = bArr2;
                            JSONArray jSONArray3 = jSONArray2;
                            TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                            TL_wallet.tonConnectChallenge tonconnectchallenge2 = (TL_wallet.tonConnectChallenge) obj10;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj11;
                            fb5Var3.getClass();
                            if (tL_error != null || tonconnectchallenge2 == null) {
                                xg2Var3.a(null, fb5.z(tL_error, "registerKey"));
                            } else {
                                Utilities.e.b(new ca5(fb5Var3, z85Var3, tonconnectsession3, str5, bArr3, jSONArray3, tL_urlAuthResultRequest3, tonconnectchallenge2, xg2Var3, (byte) 0));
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
                notificationsCustomSettingsActivity.r0(true);
                break;
            case 3:
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = (TLRPC.TL_urlAuthResultRequest) obj3;
                vy0 vy0Var = (vy0) obj9;
                vy0[] vy0VarArr = (vy0[]) obj8;
                Context context = (Context) obj6;
                int[] iArr = (int[]) obj7;
                ayb aybVar = (ayb) obj5;
                boolean[] zArr = (boolean[]) obj4;
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj2;
                of ofVar = (of) obj;
                if (!tL_urlAuthResultRequest3.request_wallet) {
                    bz7.a = vy0Var;
                    vy0Var.show();
                    break;
                } else {
                    yr7 D = fb5.D(context, iArr[0], null, tL_urlAuthResultRequest3, aybVar, new ta5(vy0VarArr, zArr, inputtonconnectoauthsessionArr, tL_urlAuthResultRequest3, vy0Var, ofVar, (byte) 5), new gl7(vy0VarArr, zArr, (byte) 27));
                    vy0VarArr[0] = D;
                    bz7.a = D;
                    break;
                }
            default:
                final it1 it1Var = (it1) obj9;
                boolean[] zArr2 = (boolean[]) obj8;
                String str5 = (String) obj7;
                LinearLayout linearLayout = (LinearLayout) obj6;
                ArrayList arrayList6 = (ArrayList) obj5;
                String str6 = (String) obj4;
                final jfc jfcVar = (jfc) obj3;
                final o8 o8Var = (o8) obj2;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr2[0]) {
                    if (str5 != null && (A0 = zdc.A0(zdc.F0(str5, null, null, false))) != null) {
                        c8 c8Var = new c8(2, it1Var.d, it1Var.getContext(), false, false);
                        c8Var.setChecked(true);
                        c8Var.setText(A0);
                        linearLayout.addView(c8Var);
                    }
                    int size = arrayList6.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj10 = arrayList6.get(i2);
                        i2++;
                        bfc bfcVar = (bfc) obj10;
                        final String str7 = bfcVar.a;
                        if (!TextUtils.equals(str7, str6)) {
                            c8 c8Var2 = new c8(2, it1Var.d, it1Var.getContext(), false, false);
                            boolean z = str5 != null && str5.equals(str7);
                            c8Var2.setChecked(z);
                            c8Var2.setText(bfcVar.b);
                            if (!z) {
                                final byte b2 = 0;
                                c8Var2.setOnClickListener(new View.OnClickListener() { // from class: kec
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        byte b3 = b2;
                                        o8 o8Var2 = o8Var;
                                        String str8 = str7;
                                        jfc jfcVar2 = jfcVar;
                                        it1 it1Var2 = it1Var;
                                        switch (b3) {
                                            case 0:
                                                jfcVar2.J(it1Var2.b, str8);
                                                o8Var2.d(true);
                                                it1Var2.b();
                                                break;
                                            default:
                                                jfcVar2.J(it1Var2.b, str8);
                                                o8Var2.d(true);
                                                it1Var2.b();
                                                break;
                                        }
                                    }
                                });
                            }
                            linearLayout.addView(c8Var2);
                        }
                    }
                    linearLayout.addView(new l8(it1Var.getContext(), it1Var.d), j3f.o(-1, 8));
                    int size2 = arrayList7.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj11 = arrayList7.get(i3);
                        i3++;
                        bfc bfcVar2 = (bfc) obj11;
                        final String str8 = bfcVar2.a;
                        if (!TextUtils.equals(str8, str6)) {
                            boolean z2 = str5 != null && str5.equals(str8);
                            c8 c8Var3 = new c8(2, it1Var.d, it1Var.getContext(), false, false);
                            c8Var3.setChecked(z2);
                            c8Var3.setText(bfcVar2.b);
                            if (!z2) {
                                final byte b3 = 1;
                                c8Var3.setOnClickListener(new View.OnClickListener() { // from class: kec
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        byte b32 = b3;
                                        o8 o8Var2 = o8Var;
                                        String str82 = str8;
                                        jfc jfcVar2 = jfcVar;
                                        it1 it1Var2 = it1Var;
                                        switch (b32) {
                                            case 0:
                                                jfcVar2.J(it1Var2.b, str82);
                                                o8Var2.d(true);
                                                it1Var2.b();
                                                break;
                                            default:
                                                jfcVar2.J(it1Var2.b, str82);
                                                o8Var2.d(true);
                                                it1Var2.b();
                                                break;
                                        }
                                    }
                                });
                            }
                            linearLayout.addView(c8Var3);
                        }
                    }
                    zArr2[0] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ca5(fb5 fb5Var, String str, byte[] bArr, TL_wallet.tonConnectSession tonconnectsession, cb5 cb5Var, xg2 xg2Var, z85 z85Var, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.a = (byte) 1;
        this.b = fb5Var;
        this.c = str;
        this.d = bArr;
        this.e = tonconnectsession;
        this.s = cb5Var;
        this.f = xg2Var;
        this.h = z85Var;
        this.n = jSONArray;
        this.r = tL_urlAuthResultRequest;
    }

    public /* synthetic */ ca5(Object obj, Object obj2, Object obj3, Serializable serializable, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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
    public /* synthetic */ ca5(TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, vy0 vy0Var, vy0[] vy0VarArr, Context context, int[] iArr, ayb aybVar, boolean[] zArr, TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr, of ofVar) {
        this.a = (byte) 3;
        this.r = tL_urlAuthResultRequest;
        this.b = vy0Var;
        this.h = vy0VarArr;
        this.e = context;
        this.c = iArr;
        this.d = aybVar;
        this.n = zArr;
        this.s = inputtonconnectoauthsessionArr;
        this.f = ofVar;
    }
}
