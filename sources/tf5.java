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
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tf5 implements Runnable {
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

    public /* synthetic */ tf5(pu1 pu1Var, boolean[] zArr, String str, LinearLayout linearLayout, ArrayList arrayList, String str2, z7e z7eVar, o8 o8Var, ArrayList arrayList2) {
        this.a = (byte) 5;
        this.b = pu1Var;
        this.h = zArr;
        this.c = str;
        this.e = linearLayout;
        this.d = arrayList;
        this.n = str2;
        this.r = z7eVar;
        this.s = o8Var;
        this.f = arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        s57 s57Var;
        boolean z;
        View view;
        String B0;
        boolean z2 = false;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                ug5 ug5Var = (ug5) this.b;
                qe5 qe5Var = (qe5) this.h;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                String str2 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                JSONArray jSONArray = (JSONArray) this.n;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.r;
                rpc rpcVar = (rpc) this.s;
                ui2 ui2Var = (ui2) this.f;
                ug5Var.getClass();
                try {
                    an.h3(new fl7((Object) ug5Var, str2, (Object) bArr, (Object) ug5.s(qe5Var, tonconnectsession, str2, bArr, jSONArray, tL_urlAuthResultRequest.domain, null, rpcVar, ug5Var.f.getCurrentTime()), (Object) ui2Var, (Object) tonconnectsession, (byte) 15));
                    break;
                } catch (Exception e) {
                    ui2Var.a(null, ug5.h("prepare OAuth connect", e));
                    return;
                }
            case 1:
                final ug5 ug5Var2 = (ug5) this.b;
                final String str3 = (String) this.c;
                final byte[] bArr2 = (byte[]) this.d;
                final TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.e;
                String str4 = (String) ((jqa) this.s).b;
                final ui2 ui2Var2 = (ui2) this.f;
                final qe5 qe5Var2 = (qe5) this.h;
                final JSONArray jSONArray2 = (JSONArray) this.n;
                final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = (TLRPC.TL_urlAuthResultRequest) this.r;
                c cVar = ug5Var2.b;
                if (!TextUtils.equals(str3, cVar.A()) || !Arrays.equals(bArr2, cVar.G()) || ((str = tonconnectsession2.client_id) != null && !str4.equalsIgnoreCase(str))) {
                    ui2Var2.a(null, "Wallet or TON Connect session changed. Open the request again.");
                    break;
                } else {
                    kjd kjdVar = new kjd();
                    kjdVar.session_id = tonconnectsession2.id;
                    kjdVar.client_id = str4;
                    ug5Var2.f.sendRequestTyped(kjdVar, new oc(objArr == true ? 1 : 0), new xfe() { // from class: rf5
                        @Override // xfe
                        public final void a(Object obj, Object obj2) {
                            ug5 ug5Var3 = ug5.this;
                            ui2 ui2Var3 = ui2Var2;
                            qe5 qe5Var3 = qe5Var2;
                            TL_wallet.tonConnectSession tonconnectsession3 = tonconnectsession2;
                            String str5 = str3;
                            byte[] bArr3 = bArr2;
                            JSONArray jSONArray3 = jSONArray2;
                            TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                            rpc rpcVar2 = (rpc) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            ug5Var3.getClass();
                            if (tL_error != null || rpcVar2 == null) {
                                ui2Var3.a(null, ug5.z(tL_error, "registerKey"));
                            } else {
                                Utilities.e.b(new tf5(ug5Var3, qe5Var3, tonconnectsession3, str5, bArr3, jSONArray3, tL_urlAuthResultRequest3, rpcVar2, ui2Var3, (byte) 0));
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
                notificationsCustomSettingsActivity.getMessagesController().q4(arrayList, true);
                notificationsCustomSettingsActivity.getMessagesController().j4(arrayList2, true);
                notificationsCustomSettingsActivity.getMessagesController().n4(arrayList3);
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
                d01 d01Var = (d01) this.b;
                d01[] d01VarArr = (d01[]) this.h;
                Context context = (Context) this.e;
                int[] iArr = (int[]) this.c;
                bqd bqdVar = (bqd) this.d;
                boolean[] zArr = (boolean[]) this.n;
                d4c[] d4cVarArr = (d4c[]) this.s;
                og ogVar = (og) this.f;
                if (!tL_urlAuthResultRequest3.request_wallet) {
                    a68.a = d01Var;
                    d01Var.show();
                    break;
                } else {
                    xy7 D = ug5.D(context, iArr[0], null, tL_urlAuthResultRequest3, bqdVar, new jg5(d01VarArr, zArr, d4cVarArr, tL_urlAuthResultRequest3, d01Var, ogVar, (byte) 5), new n18(d01VarArr, zArr, (byte) 9));
                    d01VarArr[0] = D;
                    a68.a = D;
                    break;
                }
            case 4:
                File file = (File) this.b;
                h6a h6aVar = (h6a) this.h;
                q5e[] q5eVarArr = (q5e[]) this.e;
                HandlerThread handlerThread = (HandlerThread) this.c;
                boolean[] zArr2 = (boolean[]) this.d;
                CountDownLatch countDownLatch = (CountDownLatch) this.n;
                File file2 = (File) this.r;
                Handler handler = (Handler) this.s;
                f4a f4aVar = (f4a) this.f;
                try {
                    Uri fromFile = Uri.fromFile(file);
                    x57 x57Var = x57.g;
                    l57 l57Var = new l57();
                    o57 o57Var = new o57();
                    List list = Collections.EMPTY_LIST;
                    uv4 uv4Var = r06.b;
                    up9 up9Var = up9.e;
                    q57 q57Var = new q57();
                    t57 t57Var = t57.d;
                    v2h.q(o57Var.b == null || o57Var.a != null);
                    if (fromFile != null) {
                        s57Var = new s57(fromFile, null, o57Var.a != null ? new p57(o57Var) : null, null, list, null, up9Var, -9223372036854775807L);
                    } else {
                        s57Var = null;
                    }
                    x57 x57Var2 = new x57("", new n57(l57Var), s57Var, new r57(q57Var), f67.M, t57Var);
                    j14 j14Var = new j14();
                    j14Var.a = x57Var2;
                    s57 s57Var2 = x57Var2.b;
                    j14Var.d = s57Var2 == null ? -9223372036854775807L : ufe.X(s57Var2.h);
                    j14Var.e = -2147483647;
                    j14Var.f = r14.c;
                    j14Var.g = qr5.c;
                    uv4 uv4Var2 = r06.b;
                    j14Var.h = up9.e;
                    j14Var.f = new r14(Collections.EMPTY_LIST, Collections.singletonList(new e4a(h6aVar, 0L, true)));
                    k14 k14Var = new k14(j14Var);
                    o5e o5eVar = new o5e(a.b);
                    Looper looper = handlerThread.getLooper();
                    o5eVar.l = looper;
                    cl6 cl6Var = o5eVar.g;
                    rzb rzbVar = cl6Var.a;
                    al6 al6Var = cl6Var.d;
                    v2h.q(rzbVar != null || al6Var == null);
                    o5eVar.g = new cl6(cl6Var.e, looper, looper.getThread(), rzbVar, al6Var, cl6Var.j);
                    String n = ht7.n("video/avc");
                    v2h.h(ht7.m(n), "Not a video MIME type: %s", n);
                    o5eVar.b = n;
                    o5eVar.g.a(new g4a(zArr2, countDownLatch));
                    q5e a = o5eVar.a();
                    q5eVarArr[0] = a;
                    a.e(k14Var, file2.getAbsolutePath());
                    handler.post(f4aVar);
                    break;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    countDownLatch.countDown();
                    return;
                }
            default:
                final pu1 pu1Var = (pu1) this.b;
                boolean[] zArr3 = (boolean[]) this.h;
                String str5 = (String) this.c;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ArrayList arrayList9 = (ArrayList) this.d;
                String str6 = (String) this.n;
                final z7e z7eVar = (z7e) this.r;
                final o8 o8Var = (o8) this.s;
                ArrayList arrayList10 = (ArrayList) this.f;
                if (!zArr3[0]) {
                    if (str5 != null && (B0 = o6e.B0(o6e.G0(str5, null, null))) != null) {
                        c8 c8Var = new c8(2, pu1Var.d, pu1Var.getContext(), false, false);
                        c8Var.setChecked(true);
                        c8Var.setText(B0);
                        linearLayout.addView(c8Var);
                    }
                    int size = arrayList9.size();
                    int i2 = 0;
                    while (i2 < size) {
                        int i3 = i2 + 1;
                        r7e r7eVar = (r7e) arrayList9.get(i2);
                        final String str7 = r7eVar.a;
                        if (TextUtils.equals(str7, str6)) {
                            i2 = i3;
                        } else {
                            c8 c8Var2 = new c8(2, pu1Var.d, pu1Var.getContext(), false, false);
                            if (str5 == null || !str5.equals(str7)) {
                                z = z2 ? 1 : 0;
                            } else {
                                z = z2 ? 1 : 0;
                                z2 = true;
                            }
                            c8Var2.setChecked(z2);
                            c8Var2.setText(r7eVar.b);
                            if (z2) {
                                view = c8Var2;
                            } else {
                                view = c8Var2;
                                final byte b = 0;
                                view.setOnClickListener(new View.OnClickListener() { // from class: a7e
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        byte b2 = b;
                                        o8 o8Var2 = o8Var;
                                        String str8 = str7;
                                        z7e z7eVar2 = z7eVar;
                                        pu1 pu1Var2 = pu1Var;
                                        switch (b2) {
                                            case 0:
                                                z7eVar2.K(pu1Var2.b, str8);
                                                o8Var2.d(true);
                                                pu1Var2.b();
                                                break;
                                            default:
                                                z7eVar2.K(pu1Var2.b, str8);
                                                o8Var2.d(true);
                                                pu1Var2.b();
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
                    linearLayout.addView(new l8(pu1Var.getContext(), pu1Var.d), hyg.o(-1, 8));
                    int size2 = arrayList10.size();
                    int i5 = i4;
                    while (i5 < size2) {
                        Object obj = arrayList10.get(i5);
                        i5++;
                        r7e r7eVar2 = (r7e) obj;
                        final String str8 = r7eVar2.a;
                        if (!TextUtils.equals(str8, str6)) {
                            boolean z3 = (str5 == null || !str5.equals(str8)) ? i4 : 1;
                            c8 c8Var3 = new c8(2, pu1Var.d, pu1Var.getContext(), false, false);
                            c8Var3.setChecked(z3);
                            c8Var3.setText(r7eVar2.b);
                            if (z3 == 0) {
                                final byte b2 = 1;
                                c8Var3.setOnClickListener(new View.OnClickListener() { // from class: a7e
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        byte b22 = b2;
                                        o8 o8Var2 = o8Var;
                                        String str82 = str8;
                                        z7e z7eVar2 = z7eVar;
                                        pu1 pu1Var2 = pu1Var;
                                        switch (b22) {
                                            case 0:
                                                z7eVar2.K(pu1Var2.b, str82);
                                                o8Var2.d(true);
                                                pu1Var2.b();
                                                break;
                                            default:
                                                z7eVar2.K(pu1Var2.b, str82);
                                                o8Var2.d(true);
                                                pu1Var2.b();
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

    public /* synthetic */ tf5(ug5 ug5Var, String str, byte[] bArr, TL_wallet.tonConnectSession tonconnectsession, jqa jqaVar, ui2 ui2Var, qe5 qe5Var, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.a = (byte) 1;
        this.b = ug5Var;
        this.c = str;
        this.d = bArr;
        this.e = tonconnectsession;
        this.s = jqaVar;
        this.f = ui2Var;
        this.h = qe5Var;
        this.n = jSONArray;
        this.r = tL_urlAuthResultRequest;
    }

    public /* synthetic */ tf5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, byte b) {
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

    public /* synthetic */ tf5(TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, d01 d01Var, d01[] d01VarArr, Context context, int[] iArr, bqd bqdVar, boolean[] zArr, d4c[] d4cVarArr, og ogVar) {
        this.a = (byte) 3;
        this.r = tL_urlAuthResultRequest;
        this.b = d01Var;
        this.h = d01VarArr;
        this.e = context;
        this.c = iArr;
        this.d = bqdVar;
        this.n = zArr;
        this.s = d4cVarArr;
        this.f = ogVar;
    }
}
