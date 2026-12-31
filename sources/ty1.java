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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ty1 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ ty1(nei neiVar, mqg mqgVar, String str) {
        this.a = (byte) 9;
        this.b = neiVar;
        this.c = mqgVar;
        this.d = str;
    }

    private final void a() {
        ie9 ie9Var;
        isg isgVar = (isg) this.b;
        HashMap hashMap = isgVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            ie9Var = (ie9) isgVar.c.D.get(str);
        }
        if (ie9Var != null) {
            ie9Var.o((String) this.d);
        } else {
            psg.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        dk2 dk2Var = (dk2) this.c;
        Intent intent = dk2Var.a;
        String stringExtra = intent.getStringExtra("google.message_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("message_id");
        }
        if (TextUtils.isEmpty(stringExtra)) {
            u = Tasks.forResult(null);
        } else {
            Bundle bundle = new Bundle();
            Intent intent2 = dk2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = dk2Var.a;
            Integer valueOf = intent3.hasExtra("google.product_id") ? Integer.valueOf(intent3.getIntExtra("google.product_id", 0)) : null;
            if (valueOf != null) {
                bundle.putInt("google.product_id", valueOf.intValue());
            }
            Context context = (Context) this.b;
            bundle.putBoolean("supports_message_handled", true);
            nti t = nti.t(context);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new joi(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(nq3.e, new ina(this.d, (byte) 21));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        String str;
        psi psiVar;
        nei neiVar = (nei) this.b;
        mqg mqgVar = (mqg) this.c;
        dzh dzhVar = dzh.b;
        String str2 = (String) this.d;
        qqf qqfVar = (qqf) mqgVar.a;
        qqfVar.c = dzhVar;
        y9i y9iVar = (y9i) qqfVar.b;
        if (y9iVar != null) {
            str = y9iVar.d;
            int i = s6h.a;
            if (str != null) {
            }
        }
        str = "NA";
        rlf rlfVar = new rlf();
        rlfVar.a = neiVar.a;
        rlfVar.b = neiVar.b;
        synchronized (nei.class) {
            psiVar = nei.j;
            if (psiVar == null) {
                tf6 a = wph.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    k5 k5Var = qn2.a;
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
                cgi cgiVar = mki.f;
                psiVar = i3 == 0 ? psi.r : new psi(i3, objArr);
                nei.j = psiVar;
            }
        }
        rlfVar.e = psiVar;
        rlfVar.h = Boolean.TRUE;
        rlfVar.d = str;
        rlfVar.c = str2;
        rlfVar.f = neiVar.f.isSuccessful() ? (String) neiVar.f.getResult() : neiVar.d.a();
        rlfVar.j = 10;
        rlfVar.k = Integer.valueOf(neiVar.h);
        mqgVar.b = rlfVar;
        neiVar.c.a(mqgVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ie9 ie9Var;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((ux1) this.d).O((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                fg9 fg9Var = (fg9) this.d;
                aa0 aa0Var = (aa0) this.b;
                fg9Var.b(aa0Var, (TaskCompletionSource) this.c);
                ((AtomicInteger) fg9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(fg9Var.b, fg9Var.a()) * (60000.0d / fg9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + aa0Var.b;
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
                    obj = ((dq4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new kv4(this.c, obj, (byte) 10));
                return;
            case 3:
                zma zmaVar = (zma) this.d;
                zmaVar.d.c.remove((String) this.b);
                zh9 zh9Var = (zh9) this.c;
                if (zh9Var.a instanceof v3) {
                    return;
                }
                try {
                    zh9Var.get();
                    return;
                } catch (Exception e) {
                    zmaVar.c.l(e);
                    return;
                }
            case 4:
                q66 q66Var = (q66) this.b;
                yj8 yj8Var = (yj8) this.d;
                if (yj8Var.a > 0) {
                    Bundle bundle = (Bundle) yj8Var.c;
                    q66Var.onCreate(bundle != null ? bundle.getBundle((String) this.c) : null);
                }
                if (yj8Var.a >= 2) {
                    q66Var.onStart();
                }
                if (yj8Var.a >= 3) {
                    q66Var.onResume();
                }
                if (yj8Var.a >= 4) {
                    q66Var.onStop();
                }
                if (yj8Var.a >= 5) {
                    q66Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                super/*oj0*/.c((m59) this.c, (uf0) this.d);
                return;
            case 7:
                super/*oj0*/.a((xt2) this.c, (yt2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((dui) this.b).I) {
                    ie9Var = (ie9) ((dui) this.b).I.get((String) this.c);
                }
                if (ie9Var != null) {
                    ie9Var.o((String) this.d);
                    return;
                } else {
                    dui.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public /* synthetic */ ty1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ ty1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ ty1() {
        this.a = (byte) 2;
    }
}
