// default package

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class q12 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ q12(zch zchVar, l8b l8bVar, String str) {
        this.a = (byte) 9;
        this.b = zchVar;
        this.c = l8bVar;
        this.d = str;
    }

    private final void a() {
        fr9 fr9Var;
        rqf rqfVar = (rqf) this.b;
        HashMap hashMap = rqfVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            fr9Var = (fr9) rqfVar.c.D.get(str);
        }
        if (fr9Var != null) {
            fr9Var.o((String) this.d);
        } else {
            yqf.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        eo2 eo2Var = (eo2) this.c;
        Intent intent = eo2Var.a;
        String stringExtra = intent.getStringExtra("google.message_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("message_id");
        }
        if (TextUtils.isEmpty(stringExtra)) {
            u = Tasks.forResult(null);
        } else {
            Bundle bundle = new Bundle();
            Intent intent2 = eo2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = eo2Var.a;
            Integer valueOf = intent3.hasExtra("google.product_id") ? Integer.valueOf(intent3.getIntExtra("google.product_id", 0)) : null;
            if (valueOf != null) {
                bundle.putInt("google.product_id", valueOf.intValue());
            }
            Context context = (Context) this.b;
            bundle.putBoolean("supports_message_handled", true);
            bsh t = bsh.t(context);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new wmh(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(dv3.e, new tee(this.d, (byte) 11));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        String str;
        drh drhVar;
        zch zchVar = (zch) this.b;
        l8b l8bVar = (l8b) this.c;
        oxg oxgVar = oxg.b;
        String str2 = (String) this.d;
        nof nofVar = (nof) l8bVar.b;
        nofVar.c = oxgVar;
        j8h j8hVar = (j8h) nofVar.b;
        if (j8hVar != null) {
            str = j8hVar.d;
            int i = c5g.a;
            if (str != null) {
            }
        }
        str = "NA";
        j4h j4hVar = new j4h();
        j4hVar.a = zchVar.a;
        j4hVar.b = zchVar.b;
        synchronized (zch.class) {
            drhVar = zch.j;
            if (drhVar == null) {
                so6 a = mlg.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    j5 j5Var = sr2.a;
                    String languageTag = locale.toLanguageTag();
                    languageTag.getClass();
                    int i4 = i3 + 1;
                    int length = objArr.length;
                    if (length < i4) {
                        int i5 = length + (length >> 1) + 1;
                        if (i5 < i4) {
                            i5 = Integer.highestOneBit(i3) << 1;
                        }
                        if (i5 < 0) {
                            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        }
                        objArr = Arrays.copyOf(objArr, i5);
                    }
                    objArr[i3] = languageTag;
                    i2++;
                    i3 = i4;
                }
                neh nehVar = yih.f;
                drhVar = i3 == 0 ? drh.r : new drh(i3, objArr);
                zch.j = drhVar;
            }
        }
        j4hVar.k = drhVar;
        j4hVar.g = Boolean.TRUE;
        j4hVar.d = str;
        j4hVar.c = str2;
        j4hVar.e = zchVar.f.isSuccessful() ? (String) zchVar.f.getResult() : zchVar.d.a();
        j4hVar.i = 10;
        j4hVar.j = Integer.valueOf(zchVar.h);
        l8bVar.c = j4hVar;
        zchVar.c.a(l8bVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        fr9 fr9Var;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((s12) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                dt9 dt9Var = (dt9) this.d;
                va0 va0Var = (va0) this.b;
                dt9Var.b(va0Var, (TaskCompletionSource) this.c);
                ((AtomicInteger) dt9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(dt9Var.b, dt9Var.a()) * (60000.0d / dt9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + va0Var.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", str, null);
                }
                try {
                    Thread.sleep((long) min);
                    return;
                } catch (InterruptedException unused) {
                    return;
                }
            case 2:
                try {
                    obj = ((pw4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new z15(this.c, obj, (byte) 10));
                return;
            case 3:
                w2b w2bVar = (w2b) this.d;
                w2bVar.d.c.remove((String) this.b);
                zu9 zu9Var = (zu9) this.c;
                if (zu9Var.a instanceof u3) {
                    return;
                }
                try {
                    zu9Var.get();
                    return;
                } catch (Exception e) {
                    w2bVar.c.l(e);
                    return;
                }
            case 4:
                zf6 zf6Var = (zf6) this.b;
                kv8 kv8Var = (kv8) this.d;
                if (kv8Var.a > 0) {
                    Bundle bundle = (Bundle) kv8Var.c;
                    zf6Var.onCreate(bundle != null ? bundle.getBundle((String) this.c) : null);
                }
                if (kv8Var.a >= 2) {
                    zf6Var.onStart();
                }
                if (kv8Var.a >= 3) {
                    zf6Var.onResume();
                }
                if (kv8Var.a >= 4) {
                    zf6Var.onStop();
                }
                if (kv8Var.a >= 5) {
                    zf6Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                super/*nk0*/.c((zl8) this.c, (tg0) this.d);
                return;
            case 7:
                super/*nk0*/.a((dy2) this.c, (ey2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((rsh) this.b).I) {
                    fr9Var = (fr9) ((rsh) this.b).I.get((String) this.c);
                }
                if (fr9Var != null) {
                    fr9Var.o((String) this.d);
                    return;
                } else {
                    rsh.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public /* synthetic */ q12(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ q12(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ q12() {
        this.a = (byte) 2;
    }
}
