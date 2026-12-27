// default package

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.util.Log;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class rff implements cr9, qsa, u9, OnSuccessListener, dhf, OnCompleteListener {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ rff(aj4 aj4Var, String[] strArr) {
        this.a = (byte) 5;
        this.b = strArr;
    }

    @Override // qsa
    public final /* bridge */ /* synthetic */ void C(jra jraVar, String str) {
    }

    @Override // qsa
    public final void D(jra jraVar, String str) {
        q67 q67Var;
        lr6 lr6Var = wpf.i;
        wpf wpfVar = (wpf) this.b;
        byte b = 1;
        lr6Var.b("onSessionStarted with transferType = %d", Integer.valueOf(wpfVar.e));
        if (wpfVar.a.H && wpfVar.e == 2) {
            if (wpfVar.h == null) {
                lr6Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                fr9 a = wpfVar.a();
                if (a == null) {
                    lr6Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    lr6Var.b("resume SessionState to current session", new Object[0]);
                    vsa vsaVar = wpfVar.h;
                    if (vsaVar != null && (q67Var = vsaVar.a) != null) {
                        fr9.k.b("resume SessionState", new Object[0]);
                        g4h.e("Must be called from the main thread.");
                        if (a.w()) {
                            fr9.x(new plf(a, q67Var, b));
                        } else {
                            fr9.t();
                        }
                    }
                }
            }
        }
        wpfVar.c();
    }

    @Override // cr9
    public final void accept(Object obj, Object obj2) {
        byte b = 1;
        switch (this.a) {
            case 0:
                uff uffVar = (uff) this.b;
                tff tffVar = new tff((TaskCompletionSource) obj2);
                pgf pgfVar = (pgf) ((vff) obj).k();
                String str = uffVar.l;
                Parcel e = pgfVar.e();
                int i = agf.a;
                e.writeStrongBinder(tffVar);
                e.writeString(str);
                pgfVar.f(e, 2);
                return;
            case 1:
                g66 g66Var = (g66) this.b;
                zhf zhfVar = (zhf) obj;
                zhfVar.getClass();
                qhf qhfVar = new qhf((TaskCompletionSource) obj2, b);
                try {
                    ooh oohVar = (ooh) zhfVar.k();
                    Bundle B = zhfVar.B();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i2 = ysf.a;
                    obtain.writeInt(1);
                    g66Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(qhfVar);
                    try {
                        oohVar.a.transact(14, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e2) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e2);
                    Bundle bundle = Bundle.EMPTY;
                    t8h.a(Status.h, Boolean.FALSE, qhfVar.c);
                    return;
                }
            case 2:
                eth ethVar = (eth) obj;
                zif zifVar = (zif) ethVar.k();
                rqf rqfVar = ((yqf) this.b).l;
                Parcel R = zifVar.R();
                hsf.d(R, rqfVar);
                zifVar.W(R, 18);
                zif zifVar2 = (zif) ethVar.k();
                zifVar2.W(zifVar2.R(), 17);
                ((TaskCompletionSource) obj2).setResult(null);
                return;
            default:
                w3h w3hVar = new w3h((TaskCompletionSource) obj2, b);
                pjf pjfVar = (pjf) ((ygh) obj).k();
                String[] strArr = (String[]) this.b;
                Parcel R2 = pjfVar.R();
                hsf.d(R2, w3hVar);
                R2.writeStringArray(strArr);
                pjfVar.W(R2, 6);
                return;
        }
    }

    @Override // qsa
    public final void d(jra jraVar, int i) {
        lr6 lr6Var = wpf.i;
        lr6Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        wpf wpfVar = (wpf) this.b;
        byte b = wpfVar.e;
        if (b != 0) {
            if (wpfVar.h != null) {
                lr6Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), wpfVar.h);
                Iterator it = new HashSet(wpfVar.b).iterator();
                while (it.hasNext()) {
                    syg sygVar = (syg) it.next();
                    byte b2 = wpfVar.e;
                    switch (sygVar.a) {
                        case 0:
                            y3h.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                            y3h y3hVar = (y3h) sygVar.b;
                            y3hVar.c();
                            qfh b3 = y3hVar.c.b(y3hVar.g);
                            efh m = ffh.m(b3.d());
                            m.c();
                            ffh.v((ffh) m.b, b2);
                            b3.e((ffh) m.a());
                            y3hVar.a.a((sfh) b3.a(), e38.H3);
                            y3hVar.i = false;
                            y3hVar.g = null;
                            break;
                    }
                }
            } else {
                lr6Var.b("No need to notify with null sessionState", new Object[0]);
            }
        } else {
            lr6Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        }
        if (wpfVar.e == 2) {
            return;
        }
        wpfVar.c();
    }

    @Override // dhf
    public final void h(Bitmap bitmap) {
        lr6 lr6Var = dsh.v;
        Bitmap bitmap2 = null;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            float f = width;
            int height = bitmap.getHeight();
            int c = (int) qz6.c(f, 9.0f, 16.0f, 0.5f);
            float f2 = (c - height) / 2.0f;
            RectF rectF = new RectF(0.0f, f2, f, height + f2);
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            Bitmap createBitmap = Bitmap.createBitmap(width, c, config);
            new Canvas(createBitmap).drawBitmap(bitmap, (Rect) null, rectF, (Paint) null);
            bitmap2 = createBitmap;
        }
        ((dsh) this.b).e(0, bitmap2);
    }

    @Override // u9
    public final void j(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = vsf.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.Q;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = t9Var.a;
        if (i2 != -1 || i != 0) {
            vsf.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // qsa
    public final /* bridge */ /* synthetic */ void m(jra jraVar) {
    }

    @Override // qsa
    public final /* bridge */ /* synthetic */ void n(jra jraVar, int i) {
    }

    @Override // qsa
    public final /* bridge */ /* synthetic */ void o(jra jraVar) {
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        lg1.h((lg1) ((whf) this.b).c, "launchApplication", task);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        chh chhVar;
        edh b;
        hg1 hg1Var = (hg1) this.b;
        Bundle bundle = (Bundle) obj;
        if (big.j) {
            Context context = hg1Var.a;
            aj4 aj4Var = hg1Var.f;
            big bigVar = new big(context, aj4Var, hg1Var.c, hg1Var.j, hg1Var.g);
            int i = bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE") ? bundle.getInt("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", 0) : (bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED") && bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", false)) ? 1 : 0;
            boolean z = bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED", false);
            if (i == 0) {
                if (!z) {
                    return;
                }
                i = 0;
                z = true;
            }
            String packageName = context.getPackageName();
            Locale locale = Locale.ROOT;
            String q = kl4.q(packageName, ".client_cast_analytics_data");
            bigVar.h = bundle.getLong("com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE") == 0 ? (byte) 1 : (byte) 2;
            s9e.b(context);
            bigVar.g = s9e.a().c(n81.e).a("CAST_SENDER_SDK", new la4("proto"), vqh.f);
            if (bundle.containsKey("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE")) {
                bigVar.e = Long.valueOf(bundle.getLong("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"));
            }
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(q, 0);
            if (i != 0) {
                knd b2 = lnd.b();
                b2.a = new rff(aj4Var, new String[]{"com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON"});
                b2.c = new ig4[]{oqf.c};
                b2.b = false;
                b2.d = (char) 8426;
                Task e = aj4Var.e(0, b2.a());
                bsh bshVar = new bsh();
                bshVar.b = bigVar;
                bshVar.c = packageName;
                bshVar.a = i;
                bshVar.d = sharedPreferences;
                e.addOnSuccessListener(bshVar);
            }
            if (z) {
                g4h.h(sharedPreferences);
                lr6 lr6Var = chh.i;
                synchronized (chh.class) {
                    chhVar = chh.k;
                    if (chhVar == null) {
                        chhVar = new chh(sharedPreferences, bigVar, packageName);
                        chh.k = chhVar;
                    }
                }
                String str = chhVar.c;
                SharedPreferences sharedPreferences2 = chhVar.b;
                HashSet hashSet = chhVar.f;
                String string = sharedPreferences2.getString("feature_usage_sdk_version", null);
                String string2 = sharedPreferences2.getString("feature_usage_package_name", null);
                hashSet.clear();
                HashSet hashSet2 = chhVar.g;
                hashSet2.clear();
                chhVar.h = 0L;
                String str2 = chh.j;
                if (str2.equals(string) && str.equals(string2)) {
                    chhVar.h = sharedPreferences2.getLong("feature_usage_last_report_time", 0L);
                    long currentTimeMillis = System.currentTimeMillis();
                    HashSet hashSet3 = new HashSet();
                    for (String str3 : sharedPreferences2.getAll().keySet()) {
                        if (str3.startsWith("feature_usage_timestamp_")) {
                            long j = sharedPreferences2.getLong(str3, 0L);
                            if (j != 0 && currentTimeMillis - j > 1209600000) {
                                hashSet3.add(str3);
                            } else if (str3.startsWith("feature_usage_timestamp_reported_feature_")) {
                                edh b3 = chh.b(str3.substring(41));
                                if (b3 != null) {
                                    hashSet2.add(b3);
                                    hashSet.add(b3);
                                }
                            } else if (str3.startsWith("feature_usage_timestamp_detected_feature_") && (b = chh.b(str3.substring(41))) != null) {
                                hashSet.add(b);
                            }
                        }
                    }
                    chhVar.c(hashSet3);
                    chhVar.e.post(chhVar.d);
                } else {
                    HashSet hashSet4 = new HashSet();
                    for (String str4 : sharedPreferences2.getAll().keySet()) {
                        if (str4.startsWith("feature_usage_timestamp_")) {
                            hashSet4.add(str4);
                        }
                    }
                    hashSet4.add("feature_usage_last_report_time");
                    chhVar.c(hashSet4);
                    sharedPreferences2.edit().putString("feature_usage_sdk_version", str2).putString("feature_usage_package_name", str).apply();
                }
                chh.a(edh.h);
            }
        }
    }

    @Override // qsa
    public final /* bridge */ /* synthetic */ void r(jra jraVar, boolean z) {
    }

    @Override // qsa
    public final /* bridge */ /* synthetic */ void t(jra jraVar, int i) {
    }

    @Override // qsa
    public final /* bridge */ /* synthetic */ void y(jra jraVar, int i) {
    }

    public /* synthetic */ rff(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
