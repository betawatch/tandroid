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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class p12 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ p12(kbh kbhVar, m7b m7bVar, String str) {
        this.a = (byte) 9;
        this.b = kbhVar;
        this.c = m7bVar;
        this.d = str;
    }

    private final void a() {
        gq9 gq9Var;
        cpf cpfVar = (cpf) this.b;
        HashMap hashMap = cpfVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            gq9Var = (gq9) cpfVar.c.D.get(str);
        }
        if (gq9Var != null) {
            gq9Var.o((String) this.d);
        } else {
            jpf.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        do2 do2Var = (do2) this.c;
        Intent intent = do2Var.a;
        String stringExtra = intent.getStringExtra("google.message_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("message_id");
        }
        if (TextUtils.isEmpty(stringExtra)) {
            u = Tasks.forResult(null);
        } else {
            Bundle bundle = new Bundle();
            Intent intent2 = do2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = do2Var.a;
            Integer valueOf = intent3.hasExtra("google.product_id") ? Integer.valueOf(intent3.getIntExtra("google.product_id", 0)) : null;
            if (valueOf != null) {
                bundle.putInt("google.product_id", valueOf.intValue());
            }
            Context context = (Context) this.b;
            bundle.putBoolean("supports_message_handled", true);
            mqh t = mqh.t(context);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new hlh(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(cv3.e, new hde(this.d, (byte) 11));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        String str;
        oph ophVar;
        kbh kbhVar = (kbh) this.b;
        m7b m7bVar = (m7b) this.c;
        zvg zvgVar = zvg.b;
        String str2 = (String) this.d;
        ymf ymfVar = (ymf) m7bVar.b;
        ymfVar.c = zvgVar;
        u6h u6hVar = (u6h) ymfVar.b;
        if (u6hVar != null) {
            str = u6hVar.d;
            int i = n3g.a;
            if (str != null) {
            }
        }
        str = "NA";
        u2h u2hVar = new u2h();
        u2hVar.a = kbhVar.a;
        u2hVar.b = kbhVar.b;
        synchronized (kbh.class) {
            ophVar = kbh.j;
            if (ophVar == null) {
                qo6 a = fkg.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    j5 j5Var = rr2.a;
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
                ych ychVar = jhh.f;
                ophVar = i3 == 0 ? oph.r : new oph(i3, objArr);
                kbh.j = ophVar;
            }
        }
        u2hVar.k = ophVar;
        u2hVar.g = Boolean.TRUE;
        u2hVar.d = str;
        u2hVar.c = str2;
        u2hVar.e = kbhVar.f.isSuccessful() ? (String) kbhVar.f.getResult() : kbhVar.d.a();
        u2hVar.i = 10;
        u2hVar.j = Integer.valueOf(kbhVar.h);
        m7bVar.c = u2hVar;
        kbhVar.c.a(m7bVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        gq9 gq9Var;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((r12) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                es9 es9Var = (es9) this.d;
                va0 va0Var = (va0) this.b;
                es9Var.b(va0Var, (TaskCompletionSource) this.c);
                ((AtomicInteger) es9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(es9Var.b, es9Var.a()) * (60000.0d / es9Var.a));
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
                    obj = ((ow4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new y15(this.c, obj, (byte) 10));
                return;
            case 3:
                x1b x1bVar = (x1b) this.d;
                x1bVar.d.c.remove((String) this.b);
                au9 au9Var = (au9) this.c;
                if (au9Var.a instanceof u3) {
                    return;
                }
                try {
                    au9Var.get();
                    return;
                } catch (Exception e) {
                    x1bVar.c.l(e);
                    return;
                }
            case 4:
                xf6 xf6Var = (xf6) this.b;
                ku8 ku8Var = (ku8) this.d;
                if (ku8Var.a > 0) {
                    Bundle bundle = (Bundle) ku8Var.c;
                    xf6Var.onCreate(bundle != null ? bundle.getBundle((String) this.c) : null);
                }
                if (ku8Var.a >= 2) {
                    xf6Var.onStart();
                }
                if (ku8Var.a >= 3) {
                    xf6Var.onResume();
                }
                if (ku8Var.a >= 4) {
                    xf6Var.onStop();
                }
                if (ku8Var.a >= 5) {
                    xf6Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                super/*nk0*/.c((zk8) this.c, (tg0) this.d);
                return;
            case 7:
                super/*nk0*/.a((cy2) this.c, (dy2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((crh) this.b).I) {
                    gq9Var = (gq9) ((crh) this.b).I.get((String) this.c);
                }
                if (gq9Var != null) {
                    gq9Var.o((String) this.d);
                    return;
                } else {
                    crh.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public /* synthetic */ p12(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ p12(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ p12() {
        this.a = (byte) 2;
    }
}
