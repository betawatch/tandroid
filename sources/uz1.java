// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class uz1 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ uz1(f9f f9fVar, nmb nmbVar, String str) {
        this.a = (byte) 10;
        this.b = f9fVar;
        this.c = nmbVar;
        this.d = str;
    }

    private final void a() {
        nc9 nc9Var;
        tmd tmdVar = (tmd) this.b;
        HashMap hashMap = tmdVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            nc9Var = (nc9) tmdVar.c.D.get(str);
        }
        if (nc9Var != null) {
            nc9Var.o((String) this.d);
        } else {
            and.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        dl2 dl2Var = (dl2) this.c;
        Intent intent = dl2Var.a;
        String stringExtra = intent.getStringExtra("google.message_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("message_id");
        }
        boolean isEmpty = TextUtils.isEmpty(stringExtra);
        byte b = 0;
        if (isEmpty) {
            u = Tasks.forResult(null);
        } else {
            Bundle bundle = new Bundle();
            Intent intent2 = dl2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = dl2Var.a;
            Integer valueOf = intent3.hasExtra("google.product_id") ? Integer.valueOf(intent3.getIntExtra("google.product_id", 0)) : null;
            if (valueOf != null) {
                bundle.putInt("google.product_id", valueOf.intValue());
            }
            Context context = (Context) this.b;
            bundle.putBoolean("supports_message_handled", true);
            hof t = hof.t(context);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new djf(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(up3.e, new u6e((CountDownLatch) this.d, b));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        String str;
        jnf jnfVar;
        f9f f9fVar = (f9f) this.b;
        nmb nmbVar = (nmb) this.c;
        ute uteVar = ute.b;
        String str2 = (String) this.d;
        dvd dvdVar = (dvd) nmbVar.b;
        dvdVar.c = uteVar;
        p4f p4fVar = (p4f) dvdVar.b;
        if (p4fVar != null) {
            str = p4fVar.d;
            int i = f1e.a;
            if (str != null) {
            }
        }
        str = "NA";
        p0f p0fVar = new p0f();
        p0fVar.a = f9fVar.a;
        p0fVar.b = f9fVar.b;
        synchronized (f9f.class) {
            jnfVar = f9f.j;
            if (jnfVar == null) {
                pd6 a = x1e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    f23 f23Var = oo2.a;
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
                taf tafVar = fff.f;
                jnfVar = i3 == 0 ? jnf.r : new jnf(i3, objArr);
                f9f.j = jnfVar;
            }
        }
        p0fVar.k = jnfVar;
        p0fVar.g = Boolean.TRUE;
        p0fVar.d = str;
        p0fVar.c = str2;
        p0fVar.e = f9fVar.f.isSuccessful() ? (String) f9fVar.f.getResult() : f9fVar.d.a();
        p0fVar.i = 10;
        p0fVar.j = Integer.valueOf(f9fVar.h);
        nmbVar.c = p0fVar;
        f9fVar.c.a(nmbVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        nc9 nc9Var;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((wz1) this.d).K((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                le9 le9Var = (le9) this.d;
                d90 d90Var = (d90) this.b;
                le9Var.b(d90Var, (TaskCompletionSource) this.c);
                ((AtomicInteger) le9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(le9Var.b, le9Var.a()) * (60000.0d / le9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + d90Var.b;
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
                    obj = ((ap4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new zt4(this.c, obj, (byte) 10));
                return;
            case 3:
                fna fnaVar = (fna) this.d;
                fnaVar.d.c.remove((String) this.b);
                mg9 mg9Var = (mg9) this.c;
                if (mg9Var.a instanceof u3) {
                    return;
                }
                try {
                    mg9Var.get();
                    return;
                } catch (Exception e) {
                    fnaVar.c.l(e);
                    return;
                }
            case 4:
                a5d.h((View) this.b, (ufb) this.c);
                ((ValueAnimator) this.d).start();
                return;
            case 5:
                z46 z46Var = (z46) this.b;
                ah8 ah8Var = (ah8) this.d;
                if (ah8Var.a > 0) {
                    Bundle bundle = (Bundle) ah8Var.c;
                    z46Var.onCreate(bundle != null ? bundle.getBundle((String) this.c) : null);
                }
                if (ah8Var.a >= 2) {
                    z46Var.onStart();
                }
                if (ah8Var.a >= 3) {
                    z46Var.onResume();
                }
                if (ah8Var.a >= 4) {
                    z46Var.onStop();
                }
                if (ah8Var.a >= 5) {
                    z46Var.onDestroy();
                    return;
                }
                return;
            case 6:
                a();
                return;
            case 7:
                super/*vi0*/.c((e29) this.c, (zg0) this.d);
                return;
            case 8:
                super/*vi0*/.a((ru2) this.c, (su2) this.d);
                return;
            case 9:
                b();
                return;
            case 10:
                c();
                return;
            default:
                synchronized (((xof) this.b).I) {
                    nc9Var = (nc9) ((xof) this.b).I.get((String) this.c);
                }
                if (nc9Var != null) {
                    nc9Var.o((String) this.d);
                    return;
                } else {
                    xof.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public /* synthetic */ uz1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ uz1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ uz1() {
        this.a = (byte) 2;
    }

    public uz1(View view, e5d e5dVar, ufb ufbVar, ValueAnimator valueAnimator) {
        this.a = (byte) 4;
        this.b = view;
        this.c = ufbVar;
        this.d = valueAnimator;
    }
}
