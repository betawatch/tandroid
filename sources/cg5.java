// default package

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_wallet_tonConnectRegisterKey;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class cg5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ cg5(xu1 xu1Var, boolean[] zArr, String str, LinearLayout linearLayout, ArrayList arrayList, String str2, hqc hqcVar, o8 o8Var, ArrayList arrayList2) {
        this.a = (byte) 5;
        this.b = xu1Var;
        this.h = zArr;
        this.c = str;
        this.e = linearLayout;
        this.d = arrayList;
        this.n = str2;
        this.r = hqcVar;
        this.s = o8Var;
        this.f = arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        n67 n67Var;
        boolean z;
        View view;
        String B0;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                fh5 fh5Var = (fh5) this.b;
                ye5 ye5Var = (ye5) this.h;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                String str2 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                JSONArray jSONArray = (JSONArray) this.n;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.r;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) this.s;
                ej2 ej2Var = (ej2) this.f;
                fh5Var.getClass();
                try {
                    cn.g3(new gm7((Object) fh5Var, str2, (Object) bArr, (Object) fh5.s(ye5Var, tonconnectsession, str2, bArr, jSONArray, tL_urlAuthResultRequest.domain, null, tonconnectchallenge, fh5Var.f.getCurrentTime()), (Object) ej2Var, (Object) tonconnectsession, (byte) 15));
                    break;
                } catch (Exception e) {
                    ej2Var.a(null, fh5.h("prepare OAuth connect", e));
                    return;
                }
            case 1:
                final fh5 fh5Var2 = (fh5) this.b;
                final String str3 = (String) this.c;
                final byte[] bArr2 = (byte[]) this.d;
                final TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.e;
                String str4 = ((ch5) this.s).a;
                final ej2 ej2Var2 = (ej2) this.f;
                final ye5 ye5Var2 = (ye5) this.h;
                final JSONArray jSONArray2 = (JSONArray) this.n;
                final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = (TLRPC.TL_urlAuthResultRequest) this.r;
                c cVar = fh5Var2.b;
                if (!TextUtils.equals(str3, cVar.A()) || !Arrays.equals(bArr2, cVar.G()) || ((str = tonconnectsession2.client_id) != null && !str4.equalsIgnoreCase(str))) {
                    ej2Var2.a(null, "Wallet or TON Connect session changed. Open the request again.");
                    break;
                } else {
                    TLMethod_wallet_tonConnectRegisterKey tLMethod_wallet_tonConnectRegisterKey = new TLMethod_wallet_tonConnectRegisterKey();
                    tLMethod_wallet_tonConnectRegisterKey.session_id = tonconnectsession2.id;
                    tLMethod_wallet_tonConnectRegisterKey.client_id = str4;
                    fh5Var2.f.sendRequestTyped(tLMethod_wallet_tonConnectRegisterKey, new oc((byte) 0), new dyc() { // from class: bg5
                        @Override // dyc
                        public final void a(Object obj, Object obj2) {
                            fh5 fh5Var3 = fh5.this;
                            ej2 ej2Var3 = ej2Var2;
                            ye5 ye5Var3 = ye5Var2;
                            TL_wallet.tonConnectSession tonconnectsession3 = tonconnectsession2;
                            String str5 = str3;
                            byte[] bArr3 = bArr2;
                            JSONArray jSONArray3 = jSONArray2;
                            TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                            TL_wallet.tonConnectChallenge tonconnectchallenge2 = (TL_wallet.tonConnectChallenge) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            fh5Var3.getClass();
                            if (tL_error != null || tonconnectchallenge2 == null) {
                                ej2Var3.a(null, fh5.z(tL_error, "registerKey"));
                            } else {
                                Utilities.e.b(new cg5(fh5Var3, ye5Var3, tonconnectsession3, str5, bArr3, jSONArray3, tL_urlAuthResultRequest3, tonconnectchallenge2, ej2Var3, (byte) 0));
                            }
                        }
                    });
                    break;
                }
                break;
            case 2:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.b;
                ArrayList arrayList = (ArrayList) this.h;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.n;
                ArrayList arrayList6 = (ArrayList) this.r;
                ArrayList arrayList7 = (ArrayList) this.s;
                ArrayList arrayList8 = (ArrayList) this.f;
                notificationsCustomSettingsActivity.getMessagesController().o4(arrayList, true);
                notificationsCustomSettingsActivity.getMessagesController().h4(arrayList2, true);
                notificationsCustomSettingsActivity.getMessagesController().l4(arrayList3);
                int i = notificationsCustomSettingsActivity.s;
                if (i == 1) {
                    notificationsCustomSettingsActivity.x = arrayList4;
                } else if (i == 0) {
                    notificationsCustomSettingsActivity.x = arrayList5;
                } else if (i == 3) {
                    notificationsCustomSettingsActivity.x = arrayList6;
                    notificationsCustomSettingsActivity.w = arrayList7;
                } else {
                    notificationsCustomSettingsActivity.x = arrayList8;
                }
                notificationsCustomSettingsActivity.y0(true);
                break;
            case 3:
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = (TLRPC.TL_urlAuthResultRequest) this.r;
                i01 i01Var = (i01) this.b;
                i01[] i01VarArr = (i01[]) this.h;
                Context context = (Context) this.e;
                int[] iArr = (int[]) this.c;
                h8c h8cVar = (h8c) this.d;
                boolean[] zArr = (boolean[]) this.n;
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) this.s;
                pg pgVar = (pg) this.f;
                if (!tL_urlAuthResultRequest3.request_wallet) {
                    t68.a = i01Var;
                    i01Var.show();
                    break;
                } else {
                    oz7 D = fh5.D(context, iArr[0], null, tL_urlAuthResultRequest3, h8cVar, new tg5(i01VarArr, zArr, inputtonconnectoauthsessionArr, tL_urlAuthResultRequest3, i01Var, pgVar, (byte) 5), new d28(i01VarArr, zArr, (byte) 10));
                    i01VarArr[0] = D;
                    t68.a = D;
                    break;
                }
            case 4:
                File file = (File) this.b;
                n7a n7aVar = (n7a) this.h;
                ync[] yncVarArr = (ync[]) this.e;
                HandlerThread handlerThread = (HandlerThread) this.c;
                boolean[] zArr2 = (boolean[]) this.d;
                CountDownLatch countDownLatch = (CountDownLatch) this.n;
                File file2 = (File) this.r;
                Handler handler = (Handler) this.s;
                m5a m5aVar = (m5a) this.f;
                try {
                    Uri fromFile = Uri.fromFile(file);
                    s67 s67Var = s67.g;
                    g67 g67Var = new g67();
                    j67 j67Var = new j67();
                    List list = Collections.EMPTY_LIST;
                    bw4 bw4Var = b16.b;
                    zq9 zq9Var = zq9.e;
                    l67 l67Var = new l67();
                    o67 o67Var = o67.d;
                    alf.q(j67Var.b == null || j67Var.a != null);
                    if (fromFile != null) {
                        n67Var = new n67(fromFile, null, j67Var.a != null ? new k67(j67Var) : null, null, list, null, zq9Var, -9223372036854775807L);
                    } else {
                        n67Var = null;
                    }
                    s67 s67Var2 = new s67("", new i67(g67Var), n67Var, new m67(l67Var), a77.M, o67Var);
                    p14 p14Var = new p14();
                    p14Var.a = s67Var2;
                    n67 n67Var2 = s67Var2.b;
                    p14Var.d = n67Var2 == null ? -9223372036854775807L : ayc.X(n67Var2.h);
                    p14Var.e = -2147483647;
                    p14Var.f = x14.c;
                    p14Var.g = bs5.c;
                    bw4 bw4Var2 = b16.b;
                    p14Var.h = zq9.e;
                    p14Var.f = new x14(Collections.EMPTY_LIST, Collections.singletonList(new l5a(n7aVar, 0L, true)));
                    q14 q14Var = new q14(p14Var);
                    wnc wncVar = new wnc(a.b);
                    Looper looper = handlerThread.getLooper();
                    wncVar.l = looper;
                    kl6 kl6Var = wncVar.g;
                    f1c f1cVar = kl6Var.a;
                    il6 il6Var = kl6Var.d;
                    alf.q(f1cVar != null || il6Var == null);
                    wncVar.g = new kl6(kl6Var.e, looper, looper.getThread(), f1cVar, il6Var, kl6Var.j);
                    String n = zt7.n("video/avc");
                    alf.h(zt7.m(n), "Not a video MIME type: %s", n);
                    wncVar.b = n;
                    wncVar.g.a(new n5a(zArr2, countDownLatch));
                    ync a = wncVar.a();
                    yncVarArr[0] = a;
                    a.e(q14Var, file2.getAbsolutePath());
                    handler.post(m5aVar);
                    break;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    countDownLatch.countDown();
                    return;
                }
            default:
                final xu1 xu1Var = (xu1) this.b;
                boolean[] zArr3 = (boolean[]) this.h;
                String str5 = (String) this.c;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ArrayList arrayList9 = (ArrayList) this.d;
                String str6 = (String) this.n;
                final hqc hqcVar = (hqc) this.r;
                final o8 o8Var = (o8) this.s;
                ArrayList arrayList10 = (ArrayList) this.f;
                if (!zArr3[0]) {
                    if (str5 != null && (B0 = voc.B0(voc.G0(str5, null, null))) != null) {
                        c8 c8Var = new c8(2, xu1Var.d, xu1Var.getContext(), false, false);
                        c8Var.setChecked(true);
                        c8Var.setText(B0);
                        linearLayout.addView(c8Var);
                    }
                    int size = arrayList9.size();
                    int i2 = 0;
                    while (i2 < size) {
                        int i3 = i2 + 1;
                        zpc zpcVar = (zpc) arrayList9.get(i2);
                        final String str7 = zpcVar.a;
                        if (TextUtils.equals(str7, str6)) {
                            i2 = i3;
                        } else {
                            c8 c8Var2 = new c8(2, xu1Var.d, xu1Var.getContext(), false, false);
                            if (str5 == null || !str5.equals(str7)) {
                                z = z2 ? 1 : 0;
                            } else {
                                z = z2 ? 1 : 0;
                                z2 = true;
                            }
                            c8Var2.setChecked(z2);
                            c8Var2.setText(zpcVar.b);
                            if (z2) {
                                view = c8Var2;
                            } else {
                                view = c8Var2;
                                final byte b = 0;
                                view.setOnClickListener(new View.OnClickListener() { // from class: ipc
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        byte b2 = b;
                                        o8 o8Var2 = o8Var;
                                        String str8 = str7;
                                        hqc hqcVar2 = hqcVar;
                                        xu1 xu1Var2 = xu1Var;
                                        switch (b2) {
                                            case 0:
                                                hqcVar2.J(xu1Var2.b, str8);
                                                o8Var2.d(true);
                                                xu1Var2.b();
                                                break;
                                            default:
                                                hqcVar2.J(xu1Var2.b, str8);
                                                o8Var2.d(true);
                                                xu1Var2.b();
                                                break;
                                        }
                                    }
                                });
                            }
                            linearLayout.addView(view);
                            i2 = i3;
                            z2 = z;
                        }
                    }
                    int i4 = z2 ? 1 : 0;
                    linearLayout.addView(new l8(xu1Var.getContext(), xu1Var.d), mgf.o(-1, 8));
                    int size2 = arrayList10.size();
                    int i5 = i4;
                    while (i5 < size2) {
                        Object obj = arrayList10.get(i5);
                        i5++;
                        zpc zpcVar2 = (zpc) obj;
                        final String str8 = zpcVar2.a;
                        if (!TextUtils.equals(str8, str6)) {
                            boolean z3 = (str5 == null || !str5.equals(str8)) ? i4 : 1;
                            c8 c8Var3 = new c8(2, xu1Var.d, xu1Var.getContext(), false, false);
                            c8Var3.setChecked(z3);
                            c8Var3.setText(zpcVar2.b);
                            if (z3 == 0) {
                                final byte b2 = 1;
                                c8Var3.setOnClickListener(new View.OnClickListener() { // from class: ipc
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        byte b22 = b2;
                                        o8 o8Var2 = o8Var;
                                        String str82 = str8;
                                        hqc hqcVar2 = hqcVar;
                                        xu1 xu1Var2 = xu1Var;
                                        switch (b22) {
                                            case 0:
                                                hqcVar2.J(xu1Var2.b, str82);
                                                o8Var2.d(true);
                                                xu1Var2.b();
                                                break;
                                            default:
                                                hqcVar2.J(xu1Var2.b, str82);
                                                o8Var2.d(true);
                                                xu1Var2.b();
                                                break;
                                        }
                                    }
                                });
                            }
                            linearLayout.addView(c8Var3);
                        }
                    }
                    zArr3[i4] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ cg5(fh5 fh5Var, String str, byte[] bArr, TL_wallet.tonConnectSession tonconnectsession, ch5 ch5Var, ej2 ej2Var, ye5 ye5Var, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.a = (byte) 1;
        this.b = fh5Var;
        this.c = str;
        this.d = bArr;
        this.e = tonconnectsession;
        this.s = ch5Var;
        this.f = ej2Var;
        this.h = ye5Var;
        this.n = jSONArray;
        this.r = tL_urlAuthResultRequest;
    }

    public /* synthetic */ cg5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, byte b) {
        this.a = b;
        this.b = obj;
        this.h = obj2;
        this.e = obj3;
        this.c = obj4;
        this.d = obj5;
        this.n = obj6;
        this.r = obj7;
        this.s = obj8;
        this.f = obj9;
    }

    public /* synthetic */ cg5(TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, i01 i01Var, i01[] i01VarArr, Context context, int[] iArr, h8c h8cVar, boolean[] zArr, TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr, pg pgVar) {
        this.a = (byte) 3;
        this.r = tL_urlAuthResultRequest;
        this.b = i01Var;
        this.h = i01VarArr;
        this.e = context;
        this.c = iArr;
        this.d = h8cVar;
        this.n = zArr;
        this.s = inputtonconnectoauthsessionArr;
        this.f = pgVar;
    }
}
