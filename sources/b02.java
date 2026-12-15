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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class b02 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ b02(vgf vgfVar, qgc qgcVar, String str) {
        this.a = (byte) 9;
        this.b = vgfVar;
        this.c = qgcVar;
        this.d = str;
    }

    private final void a() {
        ui9 ui9Var;
        lud ludVar = (lud) this.b;
        HashMap hashMap = ludVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            ui9Var = (ui9) ludVar.c.D.get(str);
        }
        if (ui9Var != null) {
            ui9Var.o((String) this.d);
        } else {
            sud.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        gm2 gm2Var = (gm2) this.c;
        Intent intent = gm2Var.a;
        String stringExtra = intent.getStringExtra("google.message_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("message_id");
        }
        if (TextUtils.isEmpty(stringExtra)) {
            u = Tasks.forResult(null);
        } else {
            Bundle bundle = new Bundle();
            Intent intent2 = gm2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = gm2Var.a;
            Integer valueOf = intent3.hasExtra("google.product_id") ? Integer.valueOf(intent3.getIntExtra("google.product_id", 0)) : null;
            if (valueOf != null) {
                bundle.putInt("google.product_id", valueOf.intValue());
            }
            Context context = (Context) this.b;
            bundle.putBoolean("supports_message_handled", true);
            yvf t = yvf.t(context);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new uqf(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(mr3.e, new ajd(this.d, (byte) 6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        String str;
        avf avfVar;
        vgf vgfVar = (vgf) this.b;
        qgc qgcVar = (qgc) this.c;
        k1f k1fVar = k1f.b;
        String str2 = (String) this.d;
        zxd zxdVar = (zxd) qgcVar.b;
        zxdVar.c = k1fVar;
        fcf fcfVar = (fcf) zxdVar.b;
        if (fcfVar != null) {
            str = fcfVar.d;
            int i = w8e.a;
            if (str != null) {
            }
        }
        str = "NA";
        f8f f8fVar = new f8f();
        f8fVar.a = vgfVar.a;
        f8fVar.b = vgfVar.b;
        synchronized (vgf.class) {
            avfVar = vgf.j;
            if (avfVar == null) {
                ji6 a = hfe.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    s33 s33Var = tp2.a;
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
                jif jifVar = vmf.f;
                avfVar = i3 == 0 ? avf.r : new avf(i3, objArr);
                vgf.j = avfVar;
            }
        }
        f8fVar.k = avfVar;
        f8fVar.g = Boolean.TRUE;
        f8fVar.d = str;
        f8fVar.c = str2;
        f8fVar.e = vgfVar.f.isSuccessful() ? (String) vgfVar.f.getResult() : vgfVar.d.a();
        f8fVar.i = 10;
        f8fVar.j = Integer.valueOf(vgfVar.h);
        qgcVar.c = f8fVar;
        vgfVar.c.a(qgcVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ui9 ui9Var;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((d02) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                sk9 sk9Var = (sk9) this.d;
                m90 m90Var = (m90) this.b;
                sk9Var.b(m90Var, (TaskCompletionSource) this.c);
                ((AtomicInteger) sk9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(sk9Var.b, sk9Var.a()) * (60000.0d / sk9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + m90Var.b;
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
                    obj = ((ur4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new vw4(this.c, obj, (byte) 10));
                return;
            case 3:
                uta utaVar = (uta) this.d;
                utaVar.d.c.remove((String) this.b);
                mm9 mm9Var = (mm9) this.c;
                if (mm9Var.a instanceof u3) {
                    return;
                }
                try {
                    mm9Var.get();
                    return;
                } catch (Exception e) {
                    utaVar.c.l(e);
                    return;
                }
            case 4:
                r96 r96Var = (r96) this.b;
                jn8 jn8Var = (jn8) this.d;
                if (jn8Var.a > 0) {
                    Bundle bundle = (Bundle) jn8Var.c;
                    r96Var.onCreate(bundle != null ? bundle.getBundle((String) this.c) : null);
                }
                if (jn8Var.a >= 2) {
                    r96Var.onStart();
                }
                if (jn8Var.a >= 3) {
                    r96Var.onResume();
                }
                if (jn8Var.a >= 4) {
                    r96Var.onStop();
                }
                if (jn8Var.a >= 5) {
                    r96Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                super/*ej0*/.c((zz8) this.c, (mh0) this.d);
                return;
            case 7:
                super/*ej0*/.a((cw2) this.c, (dw2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((owf) this.b).I) {
                    ui9Var = (ui9) ((owf) this.b).I.get((String) this.c);
                }
                if (ui9Var != null) {
                    ui9Var.o((String) this.d);
                    return;
                } else {
                    owf.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public /* synthetic */ b02(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ b02(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ b02() {
        this.a = (byte) 2;
    }
}
