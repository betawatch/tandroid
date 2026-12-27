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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class cef implements dq9, rra, u9, OnSuccessListener, off, OnCompleteListener {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ cef(zi4 zi4Var, String[] strArr) {
        this.a = (byte) 5;
        this.b = strArr;
    }

    @Override // rra
    public final /* bridge */ /* synthetic */ void C(kqa kqaVar, String str) {
    }

    @Override // rra
    public final void D(kqa kqaVar, String str) {
        c67 c67Var;
        jr6 jr6Var = hof.i;
        hof hofVar = (hof) this.b;
        byte b = 1;
        jr6Var.b("onSessionStarted with transferType = %d", Integer.valueOf(hofVar.e));
        if (hofVar.a.H && hofVar.e == 2) {
            if (hofVar.h == null) {
                jr6Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                gq9 a = hofVar.a();
                if (a == null) {
                    jr6Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    jr6Var.b("resume SessionState to current session", new Object[0]);
                    wra wraVar = hofVar.h;
                    if (wraVar != null && (c67Var = wraVar.a) != null) {
                        gq9.k.b("resume SessionState", new Object[0]);
                        t2h.e("Must be called from the main thread.");
                        if (a.w()) {
                            gq9.x(new akf(a, c67Var, b));
                        } else {
                            gq9.t();
                        }
                    }
                }
            }
        }
        hofVar.c();
    }

    @Override // dq9
    public final void accept(Object obj, Object obj2) {
        byte b = 1;
        switch (this.a) {
            case 0:
                fef fefVar = (fef) this.b;
                eef eefVar = new eef((TaskCompletionSource) obj2);
                aff affVar = (aff) ((gef) obj).k();
                String str = fefVar.l;
                Parcel e = affVar.e();
                int i = lef.a;
                e.writeStrongBinder(eefVar);
                e.writeString(str);
                affVar.f(e, 2);
                return;
            case 1:
                e66 e66Var = (e66) this.b;
                kgf kgfVar = (kgf) obj;
                kgfVar.getClass();
                bgf bgfVar = new bgf((TaskCompletionSource) obj2, b);
                try {
                    zmh zmhVar = (zmh) kgfVar.k();
                    Bundle B = kgfVar.B();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i2 = jrf.a;
                    obtain.writeInt(1);
                    e66Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(bgfVar);
                    try {
                        zmhVar.a.transact(14, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e2) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e2);
                    Bundle bundle = Bundle.EMPTY;
                    h7h.a(Status.h, Boolean.FALSE, bgfVar.c);
                    return;
                }
            case 2:
                prh prhVar = (prh) obj;
                khf khfVar = (khf) prhVar.k();
                cpf cpfVar = ((jpf) this.b).l;
                Parcel R = khfVar.R();
                sqf.d(R, cpfVar);
                khfVar.W(R, 18);
                khf khfVar2 = (khf) prhVar.k();
                khfVar2.W(khfVar2.R(), 17);
                ((TaskCompletionSource) obj2).setResult(null);
                return;
            default:
                h2h h2hVar = new h2h((TaskCompletionSource) obj2, b);
                aif aifVar = (aif) ((jfh) obj).k();
                String[] strArr = (String[]) this.b;
                Parcel R2 = aifVar.R();
                sqf.d(R2, h2hVar);
                R2.writeStringArray(strArr);
                aifVar.W(R2, 6);
                return;
        }
    }

    @Override // rra
    public final void d(kqa kqaVar, int i) {
        jr6 jr6Var = hof.i;
        jr6Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        hof hofVar = (hof) this.b;
        byte b = hofVar.e;
        if (b != 0) {
            if (hofVar.h != null) {
                jr6Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), hofVar.h);
                Iterator it = new HashSet(hofVar.b).iterator();
                while (it.hasNext()) {
                    dxg dxgVar = (dxg) it.next();
                    byte b2 = hofVar.e;
                    switch (dxgVar.a) {
                        case 0:
                            j2h.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                            j2h j2hVar = (j2h) dxgVar.b;
                            j2hVar.c();
                            beh b3 = j2hVar.c.b(j2hVar.g);
                            pdh m = qdh.m(b3.d());
                            m.c();
                            qdh.v((qdh) m.b, b2);
                            b3.e((qdh) m.a());
                            j2hVar.a.a((deh) b3.a(), q28.H3);
                            j2hVar.i = false;
                            j2hVar.g = null;
                            break;
                    }
                }
            } else {
                jr6Var.b("No need to notify with null sessionState", new Object[0]);
            }
        } else {
            jr6Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        }
        if (hofVar.e == 2) {
            return;
        }
        hofVar.c();
    }

    @Override // off
    public final void h(Bitmap bitmap) {
        jr6 jr6Var = oqh.v;
        Bitmap bitmap2 = null;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            float f = width;
            int height = bitmap.getHeight();
            int c = (int) cz6.c(f, 9.0f, 16.0f, 0.5f);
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
        ((oqh) this.b).e(0, bitmap2);
    }

    @Override // u9
    public final void j(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = grf.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.Q;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = t9Var.a;
        if (i2 != -1 || i != 0) {
            grf.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // rra
    public final /* bridge */ /* synthetic */ void m(kqa kqaVar) {
    }

    @Override // rra
    public final /* bridge */ /* synthetic */ void n(kqa kqaVar, int i) {
    }

    @Override // rra
    public final /* bridge */ /* synthetic */ void o(kqa kqaVar) {
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        kg1.h((kg1) ((hgf) this.b).c, "launchApplication", task);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        nfh nfhVar;
        pbh b;
        gg1 gg1Var = (gg1) this.b;
        Bundle bundle = (Bundle) obj;
        if (mgg.j) {
            Context context = gg1Var.a;
            zi4 zi4Var = gg1Var.f;
            mgg mggVar = new mgg(context, zi4Var, gg1Var.c, gg1Var.j, gg1Var.g);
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
            String q = jl4.q(packageName, ".client_cast_analytics_data");
            mggVar.h = bundle.getLong("com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE") == 0 ? (byte) 1 : (byte) 2;
            g8e.b(context);
            mggVar.g = g8e.a().c(m81.e).a("CAST_SENDER_SDK", new ka4("proto"), gph.f);
            if (bundle.containsKey("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE")) {
                mggVar.e = Long.valueOf(bundle.getLong("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"));
            }
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(q, 0);
            if (i != 0) {
                bmd b2 = cmd.b();
                b2.a = new cef(zi4Var, new String[]{"com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON"});
                b2.c = new hg4[]{fpf.c};
                b2.b = false;
                b2.d = (char) 8426;
                Task e = zi4Var.e(0, b2.a());
                mqh mqhVar = new mqh();
                mqhVar.b = mggVar;
                mqhVar.c = packageName;
                mqhVar.a = i;
                mqhVar.d = sharedPreferences;
                e.addOnSuccessListener(mqhVar);
            }
            if (z) {
                t2h.h(sharedPreferences);
                jr6 jr6Var = nfh.i;
                synchronized (nfh.class) {
                    nfhVar = nfh.k;
                    if (nfhVar == null) {
                        nfhVar = new nfh(sharedPreferences, mggVar, packageName);
                        nfh.k = nfhVar;
                    }
                }
                String str = nfhVar.c;
                SharedPreferences sharedPreferences2 = nfhVar.b;
                HashSet hashSet = nfhVar.f;
                String string = sharedPreferences2.getString("feature_usage_sdk_version", null);
                String string2 = sharedPreferences2.getString("feature_usage_package_name", null);
                hashSet.clear();
                HashSet hashSet2 = nfhVar.g;
                hashSet2.clear();
                nfhVar.h = 0L;
                String str2 = nfh.j;
                if (str2.equals(string) && str.equals(string2)) {
                    nfhVar.h = sharedPreferences2.getLong("feature_usage_last_report_time", 0L);
                    long currentTimeMillis = System.currentTimeMillis();
                    HashSet hashSet3 = new HashSet();
                    for (String str3 : sharedPreferences2.getAll().keySet()) {
                        if (str3.startsWith("feature_usage_timestamp_")) {
                            long j = sharedPreferences2.getLong(str3, 0L);
                            if (j != 0 && currentTimeMillis - j > 1209600000) {
                                hashSet3.add(str3);
                            } else if (str3.startsWith("feature_usage_timestamp_reported_feature_")) {
                                pbh b3 = nfh.b(str3.substring(41));
                                if (b3 != null) {
                                    hashSet2.add(b3);
                                    hashSet.add(b3);
                                }
                            } else if (str3.startsWith("feature_usage_timestamp_detected_feature_") && (b = nfh.b(str3.substring(41))) != null) {
                                hashSet.add(b);
                            }
                        }
                    }
                    nfhVar.c(hashSet3);
                    nfhVar.e.post(nfhVar.d);
                } else {
                    HashSet hashSet4 = new HashSet();
                    for (String str4 : sharedPreferences2.getAll().keySet()) {
                        if (str4.startsWith("feature_usage_timestamp_")) {
                            hashSet4.add(str4);
                        }
                    }
                    hashSet4.add("feature_usage_last_report_time");
                    nfhVar.c(hashSet4);
                    sharedPreferences2.edit().putString("feature_usage_sdk_version", str2).putString("feature_usage_package_name", str).apply();
                }
                nfh.a(pbh.h);
            }
        }
    }

    @Override // rra
    public final /* bridge */ /* synthetic */ void r(kqa kqaVar, boolean z) {
    }

    @Override // rra
    public final /* bridge */ /* synthetic */ void t(kqa kqaVar, int i) {
    }

    @Override // rra
    public final /* bridge */ /* synthetic */ void y(kqa kqaVar, int i) {
    }

    public /* synthetic */ cef(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
