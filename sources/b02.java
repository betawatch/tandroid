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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class b02 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ b02(xgf xgfVar, sgc sgcVar, String str) {
        this.a = (byte) 9;
        this.b = xgfVar;
        this.c = sgcVar;
        this.d = str;
    }

    private final void a() {
        vi9 vi9Var;
        nud nudVar = (nud) this.b;
        HashMap hashMap = nudVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            vi9Var = (vi9) nudVar.c.D.get(str);
        }
        if (vi9Var != null) {
            vi9Var.o((String) this.d);
        } else {
            uud.H.b("Discarded message for unknown namespace '%s'", str);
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
            awf t = awf.t(context);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new wqf(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(nr3.e, new cjd(this.d, (byte) 6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        String str;
        cvf cvfVar;
        xgf xgfVar = (xgf) this.b;
        sgc sgcVar = (sgc) this.c;
        m1f m1fVar = m1f.b;
        String str2 = (String) this.d;
        byd bydVar = (byd) sgcVar.b;
        bydVar.c = m1fVar;
        hcf hcfVar = (hcf) bydVar.b;
        if (hcfVar != null) {
            str = hcfVar.d;
            int i = y8e.a;
            if (str != null) {
            }
        }
        str = "NA";
        h8f h8fVar = new h8f();
        h8fVar.a = xgfVar.a;
        h8fVar.b = xgfVar.b;
        synchronized (xgf.class) {
            cvfVar = xgf.j;
            if (cvfVar == null) {
                ki6 a = jfe.a(Resources.getSystem().getConfiguration());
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
                lif lifVar = xmf.f;
                cvfVar = i3 == 0 ? cvf.r : new cvf(i3, objArr);
                xgf.j = cvfVar;
            }
        }
        h8fVar.k = cvfVar;
        h8fVar.g = Boolean.TRUE;
        h8fVar.d = str;
        h8fVar.c = str2;
        h8fVar.e = xgfVar.f.isSuccessful() ? (String) xgfVar.f.getResult() : xgfVar.d.a();
        h8fVar.i = 10;
        h8fVar.j = Integer.valueOf(xgfVar.h);
        sgcVar.c = h8fVar;
        xgfVar.c.a(sgcVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        vi9 vi9Var;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((d02) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                tk9 tk9Var = (tk9) this.d;
                m90 m90Var = (m90) this.b;
                tk9Var.b(m90Var, (TaskCompletionSource) this.c);
                ((AtomicInteger) tk9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(tk9Var.b, tk9Var.a()) * (60000.0d / tk9Var.a));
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
                    obj = ((vr4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new ww4(this.c, obj, (byte) 10));
                return;
            case 3:
                vta vtaVar = (vta) this.d;
                vtaVar.d.c.remove((String) this.b);
                nm9 nm9Var = (nm9) this.c;
                if (nm9Var.a instanceof u3) {
                    return;
                }
                try {
                    nm9Var.get();
                    return;
                } catch (Exception e) {
                    vtaVar.c.l(e);
                    return;
                }
            case 4:
                s96 s96Var = (s96) this.b;
                kn8 kn8Var = (kn8) this.d;
                if (kn8Var.a > 0) {
                    Bundle bundle = (Bundle) kn8Var.c;
                    s96Var.onCreate(bundle != null ? bundle.getBundle((String) this.c) : null);
                }
                if (kn8Var.a >= 2) {
                    s96Var.onStart();
                }
                if (kn8Var.a >= 3) {
                    s96Var.onResume();
                }
                if (kn8Var.a >= 4) {
                    s96Var.onStop();
                }
                if (kn8Var.a >= 5) {
                    s96Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                super/*ej0*/.c((a09) this.c, (mh0) this.d);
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
                synchronized (((qwf) this.b).I) {
                    vi9Var = (vi9) ((qwf) this.b).I.get((String) this.c);
                }
                if (vi9Var != null) {
                    vi9Var.o((String) this.d);
                    return;
                } else {
                    qwf.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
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
