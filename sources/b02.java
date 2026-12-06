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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class b02 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ b02(ief iefVar, bec becVar, String str) {
        this.a = (byte) 9;
        this.b = iefVar;
        this.c = becVar;
        this.d = str;
    }

    private final void a() {
        vg9 vg9Var;
        yrd yrdVar = (yrd) this.b;
        HashMap hashMap = yrdVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            vg9Var = (vg9) yrdVar.c.D.get(str);
        }
        if (vg9Var != null) {
            vg9Var.o((String) this.d);
        } else {
            fsd.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        ql2 ql2Var = (ql2) this.c;
        Intent intent = ql2Var.a;
        String stringExtra = intent.getStringExtra("google.message_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("message_id");
        }
        if (TextUtils.isEmpty(stringExtra)) {
            u = Tasks.forResult(null);
        } else {
            Bundle bundle = new Bundle();
            Intent intent2 = ql2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = ql2Var.a;
            Integer valueOf = intent3.hasExtra("google.product_id") ? Integer.valueOf(intent3.getIntExtra("google.product_id", 0)) : null;
            if (valueOf != null) {
                bundle.putInt("google.product_id", valueOf.intValue());
            }
            Context context = (Context) this.b;
            bundle.putBoolean("supports_message_handled", true);
            ktf t = ktf.t(context);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new gof(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(uq3.e, new he9((CountDownLatch) this.d, (byte) 29));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        String str;
        msf msfVar;
        ief iefVar = (ief) this.b;
        bec becVar = (bec) this.c;
        wye wyeVar = wye.b;
        String str2 = (String) this.d;
        g0e g0eVar = (g0e) becVar.b;
        g0eVar.c = wyeVar;
        r9f r9fVar = (r9f) g0eVar.b;
        if (r9fVar != null) {
            str = r9fVar.d;
            int i = i6e.a;
            if (str != null) {
            }
        }
        str = "NA";
        r5f r5fVar = new r5f();
        r5fVar.a = iefVar.a;
        r5fVar.b = iefVar.b;
        synchronized (ief.class) {
            msfVar = ief.j;
            if (msfVar == null) {
                hg6 a = n7e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    b33 b33Var = cp2.a;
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
                wff wffVar = ikf.f;
                msfVar = i3 == 0 ? msf.r : new msf(i3, objArr);
                ief.j = msfVar;
            }
        }
        r5fVar.k = msfVar;
        r5fVar.g = Boolean.TRUE;
        r5fVar.d = str;
        r5fVar.c = str2;
        r5fVar.e = iefVar.f.isSuccessful() ? (String) iefVar.f.getResult() : iefVar.d.a();
        r5fVar.i = 10;
        r5fVar.j = Integer.valueOf(iefVar.h);
        becVar.c = r5fVar;
        iefVar.c.a(becVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        vg9 vg9Var;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((d02) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                ti9 ti9Var = (ti9) this.d;
                g90 g90Var = (g90) this.b;
                ti9Var.b(g90Var, (TaskCompletionSource) this.c);
                ((AtomicInteger) ti9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(ti9Var.b, ti9Var.a()) * (60000.0d / ti9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + g90Var.b;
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
                    obj = ((br4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new dw4(this.c, obj, (byte) 10));
                return;
            case 3:
                ura uraVar = (ura) this.d;
                uraVar.d.c.remove((String) this.b);
                uk9 uk9Var = (uk9) this.c;
                if (uk9Var.a instanceof u3) {
                    return;
                }
                try {
                    uk9Var.get();
                    return;
                } catch (Exception e) {
                    uraVar.c.l(e);
                    return;
                }
            case 4:
                o76 o76Var = (o76) this.b;
                jl8 jl8Var = (jl8) this.d;
                if (jl8Var.a > 0) {
                    Bundle bundle = (Bundle) jl8Var.c;
                    o76Var.onCreate(bundle != null ? bundle.getBundle((String) this.c) : null);
                }
                if (jl8Var.a >= 2) {
                    o76Var.onStart();
                }
                if (jl8Var.a >= 3) {
                    o76Var.onResume();
                }
                if (jl8Var.a >= 4) {
                    o76Var.onStop();
                }
                if (jl8Var.a >= 5) {
                    o76Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                super/*yi0*/.c((xu4) this.c, (wh0) this.d);
                return;
            case 7:
                super/*yi0*/.a((mv2) this.c, (nv2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((auf) this.b).I) {
                    vg9Var = (vg9) ((auf) this.b).I.get((String) this.c);
                }
                if (vg9Var != null) {
                    vg9Var.o((String) this.d);
                    return;
                } else {
                    auf.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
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
