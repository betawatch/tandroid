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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class f02 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ f02(bff bffVar, vec vecVar, String str) {
        this.a = (byte) 9;
        this.b = bffVar;
        this.c = vecVar;
        this.d = str;
    }

    private final void a() {
        yh9 yh9Var;
        qsd qsdVar = (qsd) this.b;
        HashMap hashMap = qsdVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            yh9Var = (yh9) qsdVar.c.D.get(str);
        }
        if (yh9Var != null) {
            yh9Var.o((String) this.d);
        } else {
            xsd.H.b("Discarded message for unknown namespace '%s'", str);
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
        boolean isEmpty = TextUtils.isEmpty(stringExtra);
        byte b = 2;
        if (isEmpty) {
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
            duf t = duf.t(context);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new zof(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(xq3.e, new awd((CountDownLatch) this.d, b));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        String str;
        ftf ftfVar;
        bff bffVar = (bff) this.b;
        vec vecVar = (vec) this.c;
        qze qzeVar = qze.b;
        String str2 = (String) this.d;
        z0e z0eVar = (z0e) vecVar.b;
        z0eVar.c = qzeVar;
        laf lafVar = (laf) z0eVar.b;
        if (lafVar != null) {
            str = lafVar.d;
            int i = b7e.a;
            if (str != null) {
            }
        }
        str = "NA";
        l6f l6fVar = new l6f();
        l6fVar.a = bffVar.a;
        l6fVar.b = bffVar.b;
        synchronized (bff.class) {
            ftfVar = bff.j;
            if (ftfVar == null) {
                mh6 a = g8e.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    h33 h33Var = hp2.a;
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
                pgf pgfVar = blf.f;
                ftfVar = i3 == 0 ? ftf.r : new ftf(i3, objArr);
                bff.j = ftfVar;
            }
        }
        l6fVar.k = ftfVar;
        l6fVar.g = Boolean.TRUE;
        l6fVar.d = str;
        l6fVar.c = str2;
        l6fVar.e = bffVar.f.isSuccessful() ? (String) bffVar.f.getResult() : bffVar.d.a();
        l6fVar.i = 10;
        l6fVar.j = Integer.valueOf(bffVar.h);
        vecVar.c = l6fVar;
        bffVar.c.a(vecVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        yh9 yh9Var;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((h02) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                xj9 xj9Var = (xj9) this.d;
                l90 l90Var = (l90) this.b;
                xj9Var.b(l90Var, (TaskCompletionSource) this.c);
                ((AtomicInteger) xj9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(xj9Var.b, xj9Var.a()) * (60000.0d / xj9Var.a));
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
                    obj = ((hr4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new iw4(this.c, obj, (byte) 10));
                return;
            case 3:
                qsa qsaVar = (qsa) this.d;
                qsaVar.d.c.remove((String) this.b);
                ol9 ol9Var = (ol9) this.c;
                if (ol9Var.a instanceof u3) {
                    return;
                }
                try {
                    ol9Var.get();
                    return;
                } catch (Exception e) {
                    qsaVar.c.l(e);
                    return;
                }
            case 4:
                v86 v86Var = (v86) this.b;
                qm8 qm8Var = (qm8) this.d;
                if (qm8Var.a > 0) {
                    Bundle bundle = (Bundle) qm8Var.c;
                    v86Var.onCreate(bundle != null ? bundle.getBundle((String) this.c) : null);
                }
                if (qm8Var.a >= 2) {
                    v86Var.onStart();
                }
                if (qm8Var.a >= 3) {
                    v86Var.onResume();
                }
                if (qm8Var.a >= 4) {
                    v86Var.onStop();
                }
                if (qm8Var.a >= 5) {
                    v86Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                super/*dj0*/.c((n19) this.c, (lh0) this.d);
                return;
            case 7:
                super/*dj0*/.a((sv2) this.c, (tv2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((tuf) this.b).I) {
                    yh9Var = (yh9) ((tuf) this.b).I.get((String) this.c);
                }
                if (yh9Var != null) {
                    yh9Var.o((String) this.d);
                    return;
                } else {
                    tuf.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public /* synthetic */ f02(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ f02(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ f02() {
        this.a = (byte) 2;
    }
}
