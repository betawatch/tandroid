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
import android.os.ResultReceiver;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class tjg implements cka, s9, OnSuccessListener, dbg, OnCompleteListener {
    public Object a;

    public /* synthetic */ tjg(Object obj) {
        this.a = obj;
    }

    @Override // cka
    public final /* bridge */ /* synthetic */ void B(aja ajaVar) {
    }

    @Override // cka
    public final /* bridge */ /* synthetic */ void C(aja ajaVar, boolean z) {
    }

    @Override // cka
    public final /* bridge */ /* synthetic */ void D(aja ajaVar, int i) {
    }

    @Override // cka
    public final /* bridge */ /* synthetic */ void T(aja ajaVar, int i) {
    }

    @Override // dbg
    public final void a(Bitmap bitmap) {
        zl6 zl6Var = emi.v;
        Bitmap bitmap2 = null;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            float f = width;
            int height = bitmap.getHeight();
            int d = (int) zt6.d(f, 9.0f, 16.0f, 0.5f);
            float f2 = (d - height) / 2.0f;
            RectF rectF = new RectF(0.0f, f2, f, height + f2);
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            Bitmap createBitmap = Bitmap.createBitmap(width, d, config);
            new Canvas(createBitmap).drawBitmap(bitmap, (Rect) null, rectF, (Paint) null);
            bitmap2 = createBitmap;
        }
        ((emi) this.a).e(0, bitmap2);
    }

    @Override // cka
    public final void g(aja ajaVar, int i) {
        zl6 zl6Var = xjg.i;
        zl6Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        xjg xjgVar = (xjg) this.a;
        byte b = xjgVar.e;
        if (b != 0) {
            if (xjgVar.h != null) {
                zl6Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), xjgVar.h);
                Iterator it = new HashSet(xjgVar.b).iterator();
                while (it.hasNext()) {
                    tsh tshVar = (tsh) it.next();
                    byte b2 = xjgVar.e;
                    switch (tshVar.a) {
                        case 0:
                            zxh.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                            zxh zxhVar = (zxh) tshVar.b;
                            zxhVar.c();
                            s9i b3 = zxhVar.c.b(zxhVar.g);
                            g9i m = h9i.m(b3.d());
                            m.c();
                            h9i.v((h9i) m.b, b2);
                            b3.e((h9i) m.a());
                            zxhVar.a.a((u9i) b3.a(), ex7.H3);
                            zxhVar.i = false;
                            zxhVar.g = null;
                            break;
                    }
                }
            } else {
                zl6Var.b("No need to notify with null sessionState", new Object[0]);
            }
        } else {
            zl6Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        }
        if (xjgVar.e == 2) {
            return;
        }
        xjgVar.c();
    }

    @Override // cka
    public final /* bridge */ /* synthetic */ void k(aja ajaVar) {
    }

    @Override // cka
    public final /* bridge */ /* synthetic */ void n0(aja ajaVar, String str) {
    }

    @Override // cka
    public final void o0(aja ajaVar, String str) {
        z07 z07Var;
        zl6 zl6Var = xjg.i;
        xjg xjgVar = (xjg) this.a;
        byte b = 1;
        zl6Var.b("onSessionStarted with transferType = %d", Integer.valueOf(xjgVar.e));
        if (xjgVar.a.H && xjgVar.e == 2) {
            if (xjgVar.h == null) {
                zl6Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                sj9 a = xjgVar.a();
                if (a == null) {
                    zl6Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    zl6Var.b("resume SessionState to current session", new Object[0]);
                    hka hkaVar = xjgVar.h;
                    if (hkaVar != null && (z07Var = hkaVar.a) != null) {
                        sj9.k.b("resume SessionState", new Object[0]);
                        ryh.e("Must be called from the main thread.");
                        if (a.w()) {
                            sj9.x(new rfg(a, z07Var, b));
                        } else {
                            sj9.t();
                        }
                    }
                }
            }
        }
        xjgVar.c();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        df1.h((df1) ((xbg) this.a).c, "launchApplication", task);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        dbi dbiVar;
        f7i b;
        ze1 ze1Var = (ze1) this.a;
        Bundle bundle = (Bundle) obj;
        if (dch.j) {
            Context context = ze1Var.a;
            if4 if4Var = ze1Var.f;
            dch dchVar = new dch(context, if4Var, ze1Var.c, ze1Var.j, ze1Var.g);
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
            String q = sh4.q(packageName, ".client_cast_analytics_data");
            dchVar.h = bundle.getLong("com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE") == 0 ? (byte) 1 : (byte) 2;
            h4f.b(context);
            dchVar.g = h4f.a().c(k71.e).a("CAST_SENDER_SDK", new w64("proto"), wki.f);
            if (bundle.containsKey("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE")) {
                dchVar.e = Long.valueOf(bundle.getLong("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"));
            }
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(q, 0);
            if (i != 0) {
                the b2 = uhe.b();
                b2.a = new kpf(if4Var, new String[]{"com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON"});
                b2.c = new tc4[]{pkg.c};
                b2.b = false;
                b2.d = (char) 8426;
                Task e = if4Var.e(0, b2.a());
                cmi cmiVar = new cmi();
                cmiVar.b = dchVar;
                cmiVar.c = packageName;
                cmiVar.a = i;
                cmiVar.d = sharedPreferences;
                e.addOnSuccessListener(cmiVar);
            }
            if (z) {
                ryh.h(sharedPreferences);
                zl6 zl6Var = dbi.i;
                synchronized (dbi.class) {
                    dbiVar = dbi.k;
                    if (dbiVar == null) {
                        dbiVar = new dbi(sharedPreferences, dchVar, packageName);
                        dbi.k = dbiVar;
                    }
                }
                String str = dbiVar.c;
                SharedPreferences sharedPreferences2 = dbiVar.b;
                HashSet hashSet = dbiVar.f;
                String string = sharedPreferences2.getString("feature_usage_sdk_version", null);
                String string2 = sharedPreferences2.getString("feature_usage_package_name", null);
                hashSet.clear();
                HashSet hashSet2 = dbiVar.g;
                hashSet2.clear();
                dbiVar.h = 0L;
                String str2 = dbi.j;
                if (str2.equals(string) && str.equals(string2)) {
                    dbiVar.h = sharedPreferences2.getLong("feature_usage_last_report_time", 0L);
                    long currentTimeMillis = System.currentTimeMillis();
                    HashSet hashSet3 = new HashSet();
                    for (String str3 : sharedPreferences2.getAll().keySet()) {
                        if (str3.startsWith("feature_usage_timestamp_")) {
                            long j = sharedPreferences2.getLong(str3, 0L);
                            if (j != 0 && currentTimeMillis - j > 1209600000) {
                                hashSet3.add(str3);
                            } else if (str3.startsWith("feature_usage_timestamp_reported_feature_")) {
                                f7i b3 = dbi.b(str3.substring(41));
                                if (b3 != null) {
                                    hashSet2.add(b3);
                                    hashSet.add(b3);
                                }
                            } else if (str3.startsWith("feature_usage_timestamp_detected_feature_") && (b = dbi.b(str3.substring(41))) != null) {
                                hashSet.add(b);
                            }
                        }
                    }
                    dbiVar.c(hashSet3);
                    dbiVar.e.post(dbiVar.d);
                } else {
                    HashSet hashSet4 = new HashSet();
                    for (String str4 : sharedPreferences2.getAll().keySet()) {
                        if (str4.startsWith("feature_usage_timestamp_")) {
                            hashSet4.add(str4);
                        }
                    }
                    hashSet4.add("feature_usage_last_report_time");
                    dbiVar.c(hashSet4);
                    sharedPreferences2.edit().putString("feature_usage_sdk_version", str2).putString("feature_usage_package_name", str).apply();
                }
                dbi.a(f7i.h);
            }
        }
    }

    @Override // cka
    public final /* bridge */ /* synthetic */ void s(aja ajaVar, int i) {
    }

    @Override // s9
    public final void v(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.a;
        r9 r9Var = (r9) obj;
        Intent intent = r9Var.b;
        int i = xmg.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.Q;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = r9Var.a;
        if (i2 != -1 || i != 0) {
            xmg.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }
}
