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
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class jz1 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ jz1(obf obfVar, qob qobVar, String str) {
        this.a = (byte) 9;
        this.b = obfVar;
        this.c = qobVar;
        this.d = str;
    }

    private final void a() {
        pe9 pe9Var;
        epd epdVar = (epd) this.b;
        HashMap hashMap = epdVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            pe9Var = (pe9) epdVar.c.D.get(str);
        }
        if (pe9Var != null) {
            pe9Var.o((String) this.d);
        } else {
            lpd.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        yk2 yk2Var = (yk2) this.c;
        Intent intent = yk2Var.a;
        String stringExtra = intent.getStringExtra("google.message_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("message_id");
        }
        boolean isEmpty = TextUtils.isEmpty(stringExtra);
        byte b = 2;
        if (isEmpty) {
            u = Tasks.forResult(null);
        } else {
            Bundle bundle = new Bundle();
            Intent intent2 = yk2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = yk2Var.a;
            Integer valueOf = intent3.hasExtra("google.product_id") ? Integer.valueOf(intent3.getIntExtra("google.product_id", 0)) : null;
            if (valueOf != null) {
                bundle.putInt("google.product_id", valueOf.intValue());
            }
            Context context = (Context) this.b;
            bundle.putBoolean("supports_message_handled", true);
            qqf t = qqf.t(context);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new mlf(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(tp3.e, new osd((CountDownLatch) this.d, b));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        String str;
        spf spfVar;
        obf obfVar = (obf) this.b;
        qob qobVar = (qob) this.c;
        ewe eweVar = ewe.b;
        String str2 = (String) this.d;
        nxd nxdVar = (nxd) qobVar.b;
        nxdVar.c = eweVar;
        y6f y6fVar = (y6f) nxdVar.b;
        if (y6fVar != null) {
            str = y6fVar.d;
            int i = o3e.a;
            if (str != null) {
            }
        }
        str = "NA";
        z2f z2fVar = new z2f();
        z2fVar.a = obfVar.a;
        z2fVar.b = obfVar.b;
        synchronized (obf.class) {
            spfVar = obf.j;
            if (spfVar == null) {
                we6 a = u4e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    d23 d23Var = ko2.a;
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
                cdf cdfVar = ohf.f;
                spfVar = i3 == 0 ? spf.r : new spf(i3, objArr);
                obf.j = spfVar;
            }
        }
        z2fVar.k = spfVar;
        z2fVar.g = Boolean.TRUE;
        z2fVar.d = str;
        z2fVar.c = str2;
        z2fVar.e = obfVar.f.isSuccessful() ? (String) obfVar.f.getResult() : obfVar.d.a();
        z2fVar.i = 10;
        z2fVar.j = Integer.valueOf(obfVar.h);
        qobVar.c = z2fVar;
        obfVar.c.a(qobVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        pe9 pe9Var;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((lz1) this.d).K((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                mg9 mg9Var = (mg9) this.d;
                n80 n80Var = (n80) this.b;
                mg9Var.b(n80Var, (TaskCompletionSource) this.c);
                ((AtomicInteger) mg9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(mg9Var.b, mg9Var.a()) * (60000.0d / mg9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + n80Var.b;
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
                    obj = ((wp4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new vu4(this.c, obj, (byte) 10));
                return;
            case 3:
                lpa lpaVar = (lpa) this.d;
                lpaVar.d.c.remove((String) this.b);
                ni9 ni9Var = (ni9) this.c;
                if (ni9Var.a instanceof u3) {
                    return;
                }
                try {
                    ni9Var.get();
                    return;
                } catch (Exception e) {
                    lpaVar.c.l(e);
                    return;
                }
            case 4:
                e66 e66Var = (e66) this.b;
                fj8 fj8Var = (fj8) this.d;
                if (fj8Var.a > 0) {
                    Bundle bundle = (Bundle) fj8Var.c;
                    e66Var.onCreate(bundle != null ? bundle.getBundle((String) this.c) : null);
                }
                if (fj8Var.a >= 2) {
                    e66Var.onStart();
                }
                if (fj8Var.a >= 3) {
                    e66Var.onResume();
                }
                if (fj8Var.a >= 4) {
                    e66Var.onStop();
                }
                if (fj8Var.a >= 5) {
                    e66Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                super/*fi0*/.c((ru8) this.c, (ng0) this.d);
                return;
            case 7:
                super/*fi0*/.a((pu2) this.c, (qu2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((grf) this.b).I) {
                    pe9Var = (pe9) ((grf) this.b).I.get((String) this.c);
                }
                if (pe9Var != null) {
                    pe9Var.o((String) this.d);
                    return;
                } else {
                    grf.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public /* synthetic */ jz1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ jz1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ jz1() {
        this.a = (byte) 2;
    }
}
