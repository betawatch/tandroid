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
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class c75 implements Runnable {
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

    public /* synthetic */ c75(zr1 zr1Var, boolean[] zArr, String str, LinearLayout linearLayout, ArrayList arrayList, String str2, fcf fcfVar, o8 o8Var, ArrayList arrayList2) {
        this.a = (byte) 5;
        this.b = zr1Var;
        this.h = zArr;
        this.c = str;
        this.e = linearLayout;
        this.d = arrayList;
        this.n = str2;
        this.r = fcfVar;
        this.s = o8Var;
        this.f = arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        ku6 ku6Var;
        boolean z;
        View view;
        String B0;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                e85 e85Var = (e85) this.b;
                z55 z55Var = (z55) this.h;
                y1d y1dVar = (y1d) this.e;
                String str2 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                JSONArray jSONArray = (JSONArray) this.n;
                v8d v8dVar = (v8d) this.r;
                jvd jvdVar = (jvd) this.s;
                de2 de2Var = (de2) this.f;
                e85Var.getClass();
                try {
                    pm.h3(new h97((Object) e85Var, str2, (Object) bArr, (Object) e85.s(z55Var, y1dVar, str2, bArr, jSONArray, v8dVar.domain, null, jvdVar, e85Var.f.getCurrentTime()), (Object) de2Var, (Object) y1dVar, (byte) 16));
                    break;
                } catch (Exception e) {
                    de2Var.a(null, e85.h("prepare OAuth connect", e));
                    return;
                }
            case 1:
                final e85 e85Var2 = (e85) this.b;
                final String str3 = (String) this.c;
                final byte[] bArr2 = (byte[]) this.d;
                final y1d y1dVar2 = (y1d) this.e;
                String str4 = (String) ((f8a) this.s).a;
                final de2 de2Var2 = (de2) this.f;
                final z55 z55Var2 = (z55) this.h;
                final JSONArray jSONArray2 = (JSONArray) this.n;
                final v8d v8dVar2 = (v8d) this.r;
                c cVar = e85Var2.b;
                if (!TextUtils.equals(str3, cVar.A()) || !Arrays.equals(bArr2, cVar.G()) || ((str = y1dVar2.client_id) != null && !str4.equalsIgnoreCase(str))) {
                    de2Var2.a(null, "Wallet or TON Connect session changed. Open the request again.");
                    break;
                } else {
                    roe roeVar = new roe();
                    roeVar.session_id = y1dVar2.id;
                    roeVar.client_id = str4;
                    e85Var2.f.sendRequestTyped(roeVar, new mc((byte) 0), new qjf() { // from class: x75
                        @Override // qjf
                        public final void a(Object obj, Object obj2) {
                            e85 e85Var3 = e85.this;
                            de2 de2Var3 = de2Var2;
                            z55 z55Var3 = z55Var2;
                            y1d y1dVar3 = y1dVar2;
                            String str5 = str3;
                            byte[] bArr3 = bArr2;
                            JSONArray jSONArray3 = jSONArray2;
                            v8d v8dVar3 = v8dVar2;
                            jvd jvdVar2 = (jvd) obj;
                            bvb bvbVar = (bvb) obj2;
                            e85Var3.getClass();
                            if (bvbVar != null || jvdVar2 == null) {
                                de2Var3.a(null, e85.z(bvbVar, "registerKey"));
                            } else {
                                Utilities.e.b(new c75(e85Var3, z55Var3, y1dVar3, str5, bArr3, jSONArray3, v8dVar3, jvdVar2, de2Var3, (byte) 0));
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
                v8d v8dVar3 = (v8d) this.r;
                ny0 ny0Var = (ny0) this.b;
                ny0[] ny0VarArr = (ny0[]) this.h;
                Context context = (Context) this.e;
                int[] iArr = (int[]) this.c;
                ave aveVar = (ave) this.d;
                boolean[] zArr = (boolean[]) this.n;
                f6c[] f6cVarArr = (f6c[]) this.s;
                ug ugVar = (ug) this.f;
                if (!v8dVar3.request_wallet) {
                    q5i.a = ny0Var;
                    ny0Var.show();
                    break;
                } else {
                    qm7 D = e85.D(context, iArr[0], null, v8dVar3, aveVar, new s75(ny0VarArr, zArr, f6cVarArr, v8dVar3, ny0Var, ugVar, (byte) 5), new qo7(ny0VarArr, zArr, (byte) 12));
                    ny0VarArr[0] = D;
                    q5i.a = D;
                    break;
                }
            case 4:
                File file = (File) this.b;
                jp9 jp9Var = (jp9) this.h;
                s9f[] s9fVarArr = (s9f[]) this.e;
                HandlerThread handlerThread = (HandlerThread) this.c;
                boolean[] zArr2 = (boolean[]) this.d;
                CountDownLatch countDownLatch = (CountDownLatch) this.n;
                File file2 = (File) this.r;
                Handler handler = (Handler) this.s;
                kn9 kn9Var = (kn9) this.f;
                try {
                    Uri fromFile = Uri.fromFile(file);
                    pu6 pu6Var = pu6.g;
                    du6 du6Var = new du6();
                    gu6 gu6Var = new gu6();
                    List list = Collections.EMPTY_LIST;
                    sn4 sn4Var = xp5.b;
                    da9 da9Var = da9.e;
                    iu6 iu6Var = new iu6();
                    mu6 mu6Var = mu6.d;
                    d7i.q(gu6Var.b == null || gu6Var.a != null);
                    if (fromFile != null) {
                        ku6Var = new ku6(fromFile, null, gu6Var.a != null ? new hu6(gu6Var) : null, null, list, null, da9Var, -9223372036854775807L);
                    } else {
                        ku6Var = null;
                    }
                    pu6 pu6Var2 = new pu6("", new fu6(du6Var), ku6Var, new ju6(iu6Var), xu6.M, mu6Var);
                    hv3 hv3Var = new hv3();
                    hv3Var.a = pu6Var2;
                    ku6 ku6Var2 = pu6Var2.b;
                    hv3Var.d = ku6Var2 == null ? -9223372036854775807L : ojf.X(ku6Var2.h);
                    hv3Var.e = -2147483647;
                    hv3Var.f = pv3.c;
                    hv3Var.g = fh5.d;
                    sn4 sn4Var2 = xp5.b;
                    hv3Var.h = da9.e;
                    hv3Var.f = new pv3(Collections.EMPTY_LIST, Collections.singletonList(new jn9(jp9Var, 0L, true)));
                    iv3 iv3Var = new iv3(hv3Var);
                    q9f q9fVar = new q9f(a.b);
                    Looper looper = handlerThread.getLooper();
                    q9fVar.l = looper;
                    m96 m96Var = q9fVar.g;
                    peb pebVar = m96Var.a;
                    k96 k96Var = m96Var.d;
                    d7i.q(pebVar != null || k96Var == null);
                    q9fVar.g = new m96(m96Var.e, looper, looper.getThread(), pebVar, k96Var, m96Var.j);
                    String n = ch7.n("video/avc");
                    d7i.h(ch7.m(n), "Not a video MIME type: %s", n);
                    q9fVar.b = n;
                    q9fVar.g.a(new ln9(zArr2, countDownLatch));
                    s9f a = q9fVar.a();
                    s9fVarArr[0] = a;
                    a.e(iv3Var, file2.getAbsolutePath());
                    handler.post(kn9Var);
                    break;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    countDownLatch.countDown();
                    return;
                }
            default:
                final zr1 zr1Var = (zr1) this.b;
                boolean[] zArr3 = (boolean[]) this.h;
                String str5 = (String) this.c;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ArrayList arrayList9 = (ArrayList) this.d;
                String str6 = (String) this.n;
                final fcf fcfVar = (fcf) this.r;
                final o8 o8Var = (o8) this.s;
                ArrayList arrayList10 = (ArrayList) this.f;
                if (!zArr3[0]) {
                    if (str5 != null && (B0 = qaf.B0(qaf.H0(str5, null, null))) != null) {
                        c8 c8Var = new c8(2, zr1Var.d, zr1Var.getContext(), false, false);
                        c8Var.setChecked(true);
                        c8Var.setText(B0);
                        linearLayout.addView(c8Var);
                    }
                    int size = arrayList9.size();
                    int i2 = 0;
                    while (i2 < size) {
                        int i3 = i2 + 1;
                        ybf ybfVar = (ybf) arrayList9.get(i2);
                        final String str7 = ybfVar.a;
                        if (TextUtils.equals(str7, str6)) {
                            i2 = i3;
                        } else {
                            c8 c8Var2 = new c8(2, zr1Var.d, zr1Var.getContext(), false, false);
                            if (str5 == null || !str5.equals(str7)) {
                                z = z2 ? 1 : 0;
                            } else {
                                z = z2 ? 1 : 0;
                                z2 = true;
                            }
                            c8Var2.setChecked(z2);
                            c8Var2.setText(ybfVar.b);
                            if (z2) {
                                view = c8Var2;
                            } else {
                                view = c8Var2;
                                final byte b = 0;
                                view.setOnClickListener(new View.OnClickListener() { // from class: bbf
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        byte b2 = b;
                                        o8 o8Var2 = o8Var;
                                        String str8 = str7;
                                        fcf fcfVar2 = fcfVar;
                                        zr1 zr1Var2 = zr1Var;
                                        switch (b2) {
                                            case 0:
                                                fcfVar2.S(zr1Var2.b, str8);
                                                o8Var2.d(true);
                                                zr1Var2.b();
                                                break;
                                            default:
                                                fcfVar2.S(zr1Var2.b, str8);
                                                o8Var2.d(true);
                                                zr1Var2.b();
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
                    linearLayout.addView(new l8(zr1Var.getContext(), zr1Var.d), f2i.o(-1, 8));
                    int size2 = arrayList10.size();
                    int i5 = i4;
                    while (i5 < size2) {
                        Object obj = arrayList10.get(i5);
                        i5++;
                        ybf ybfVar2 = (ybf) obj;
                        final String str8 = ybfVar2.a;
                        if (!TextUtils.equals(str8, str6)) {
                            boolean z3 = (str5 == null || !str5.equals(str8)) ? i4 : 1;
                            c8 c8Var3 = new c8(2, zr1Var.d, zr1Var.getContext(), false, false);
                            c8Var3.setChecked(z3);
                            c8Var3.setText(ybfVar2.b);
                            if (z3 == 0) {
                                final byte b2 = 1;
                                c8Var3.setOnClickListener(new View.OnClickListener() { // from class: bbf
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        byte b22 = b2;
                                        o8 o8Var2 = o8Var;
                                        String str82 = str8;
                                        fcf fcfVar2 = fcfVar;
                                        zr1 zr1Var2 = zr1Var;
                                        switch (b22) {
                                            case 0:
                                                fcfVar2.S(zr1Var2.b, str82);
                                                o8Var2.d(true);
                                                zr1Var2.b();
                                                break;
                                            default:
                                                fcfVar2.S(zr1Var2.b, str82);
                                                o8Var2.d(true);
                                                zr1Var2.b();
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

    public /* synthetic */ c75(e85 e85Var, String str, byte[] bArr, y1d y1dVar, f8a f8aVar, de2 de2Var, z55 z55Var, JSONArray jSONArray, v8d v8dVar) {
        this.a = (byte) 1;
        this.b = e85Var;
        this.c = str;
        this.d = bArr;
        this.e = y1dVar;
        this.s = f8aVar;
        this.f = de2Var;
        this.h = z55Var;
        this.n = jSONArray;
        this.r = v8dVar;
    }

    public /* synthetic */ c75(v8d v8dVar, ny0 ny0Var, ny0[] ny0VarArr, Context context, int[] iArr, ave aveVar, boolean[] zArr, f6c[] f6cVarArr, ug ugVar) {
        this.a = (byte) 3;
        this.r = v8dVar;
        this.b = ny0Var;
        this.h = ny0VarArr;
        this.e = context;
        this.c = iArr;
        this.d = aveVar;
        this.n = zArr;
        this.s = f6cVarArr;
        this.f = ugVar;
    }

    public /* synthetic */ c75(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, byte b) {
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
}
