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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class b02 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ b02(tef tefVar, qec qecVar, String str) {
        this.a = (byte) 9;
        this.b = tefVar;
        this.c = qecVar;
        this.d = str;
    }

    private final void a() {
        ph9 ph9Var;
        ksd ksdVar = (ksd) this.b;
        HashMap hashMap = ksdVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            ph9Var = (ph9) ksdVar.c.D.get(str);
        }
        if (ph9Var != null) {
            ph9Var.o((String) this.d);
        } else {
            rsd.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        ul2 ul2Var = (ul2) this.c;
        Intent intent = ul2Var.a;
        String stringExtra = intent.getStringExtra("google.message_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("message_id");
        }
        if (TextUtils.isEmpty(stringExtra)) {
            u = Tasks.forResult(null);
        } else {
            Bundle bundle = new Bundle();
            Intent intent2 = ul2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = ul2Var.a;
            Integer valueOf = intent3.hasExtra("google.product_id") ? Integer.valueOf(intent3.getIntExtra("google.product_id", 0)) : null;
            if (valueOf != null) {
                bundle.putInt("google.product_id", valueOf.intValue());
            }
            Context context = (Context) this.b;
            bundle.putBoolean("supports_message_handled", true);
            vtf t = vtf.t(context);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new rof(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(wq3.e, new ykd(this.d, (byte) 4));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        String str;
        xsf xsfVar;
        tef tefVar = (tef) this.b;
        qec qecVar = (qec) this.c;
        hze hzeVar = hze.b;
        String str2 = (String) this.d;
        r0e r0eVar = (r0e) qecVar.b;
        r0eVar.c = hzeVar;
        caf cafVar = (caf) r0eVar.b;
        if (cafVar != null) {
            str = cafVar.d;
            int i = u6e.a;
            if (str != null) {
            }
        }
        str = "NA";
        c6f c6fVar = new c6f();
        c6fVar.a = tefVar.a;
        c6fVar.b = tefVar.b;
        synchronized (tef.class) {
            xsfVar = tef.j;
            if (xsfVar == null) {
                lh6 a = z7e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    f33 f33Var = hp2.a;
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
                hgf hgfVar = tkf.f;
                xsfVar = i3 == 0 ? xsf.r : new xsf(i3, objArr);
                tef.j = xsfVar;
            }
        }
        c6fVar.k = xsfVar;
        c6fVar.g = Boolean.TRUE;
        c6fVar.d = str;
        c6fVar.c = str2;
        c6fVar.e = tefVar.f.isSuccessful() ? (String) tefVar.f.getResult() : tefVar.d.a();
        c6fVar.i = 10;
        c6fVar.j = Integer.valueOf(tefVar.h);
        qecVar.c = c6fVar;
        tefVar.c.a(qecVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ph9 ph9Var;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((d02) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                oj9 oj9Var = (oj9) this.d;
                l90 l90Var = (l90) this.b;
                oj9Var.b(l90Var, (TaskCompletionSource) this.c);
                ((AtomicInteger) oj9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(oj9Var.b, oj9Var.a()) * (60000.0d / oj9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + l90Var.b;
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
                    obj = ((fr4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new gw4(this.c, obj, (byte) 10));
                return;
            case 3:
                isa isaVar = (isa) this.d;
                isaVar.d.c.remove((String) this.b);
                gl9 gl9Var = (gl9) this.c;
                if (gl9Var.a instanceof u3) {
                    return;
                }
                try {
                    gl9Var.get();
                    return;
                } catch (Exception e) {
                    isaVar.c.l(e);
                    return;
                }
            case 4:
                t86 t86Var = (t86) this.b;
                gm8 gm8Var = (gm8) this.d;
                if (gm8Var.a > 0) {
                    Bundle bundle = (Bundle) gm8Var.c;
                    t86Var.onCreate(bundle != null ? bundle.getBundle((String) this.c) : null);
                }
                if (gm8Var.a >= 2) {
                    t86Var.onStart();
                }
                if (gm8Var.a >= 3) {
                    t86Var.onResume();
                }
                if (gm8Var.a >= 4) {
                    t86Var.onStop();
                }
                if (gm8Var.a >= 5) {
                    t86Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                super/*ej0*/.c((fu8) this.c, (mh0) this.d);
                return;
            case 7:
                super/*ej0*/.a((qv2) this.c, (rv2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((luf) this.b).I) {
                    ph9Var = (ph9) ((luf) this.b).I.get((String) this.c);
                }
                if (ph9Var != null) {
                    ph9Var.o((String) this.d);
                    return;
                } else {
                    luf.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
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
