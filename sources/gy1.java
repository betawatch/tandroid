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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gy1 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ gy1(hei heiVar, slg slgVar, String str) {
        this.a = (byte) 9;
        this.b = heiVar;
        this.c = slgVar;
        this.d = str;
    }

    private final void a() {
        pa9 pa9Var;
        bsg bsgVar = (bsg) this.b;
        HashMap hashMap = bsgVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            pa9Var = (pa9) bsgVar.c.D.get(str);
        }
        if (pa9Var != null) {
            pa9Var.o((String) this.d);
        } else {
            isg.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        hj2 hj2Var = (hj2) this.c;
        Intent intent = hj2Var.a;
        String stringExtra = intent.getStringExtra("google.message_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("message_id");
        }
        if (TextUtils.isEmpty(stringExtra)) {
            u = Tasks.forResult(null);
        } else {
            Bundle bundle = new Bundle();
            Intent intent2 = hj2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = hj2Var.a;
            Integer valueOf = intent3.hasExtra("google.product_id") ? Integer.valueOf(intent3.getIntExtra("google.product_id", 0)) : null;
            if (valueOf != null) {
                bundle.putInt("google.product_id", valueOf.intValue());
            }
            Context context = (Context) this.b;
            bundle.putBoolean("supports_message_handled", true);
            gti t = gti.t(context);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new coi(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(ep3.e, new abb(this.d, (byte) 17));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        String str;
        isi isiVar;
        hei heiVar = (hei) this.b;
        slg slgVar = (slg) this.c;
        wyh wyhVar = wyh.b;
        String str2 = (String) this.d;
        mlf mlfVar = (mlf) slgVar.a;
        mlfVar.c = wyhVar;
        s9i s9iVar = (s9i) mlfVar.b;
        if (s9iVar != null) {
            str = s9iVar.d;
            int i = l6h.a;
            if (str != null) {
            }
        }
        str = "NA";
        rlf rlfVar = new rlf();
        rlfVar.a = heiVar.a;
        rlfVar.b = heiVar.b;
        synchronized (hei.class) {
            isiVar = hei.j;
            if (isiVar == null) {
                od6 a = wph.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    k5 k5Var = um2.a;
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
                vfi vfiVar = gki.f;
                isiVar = i3 == 0 ? isi.r : new isi(i3, objArr);
                hei.j = isiVar;
            }
        }
        rlfVar.e = isiVar;
        rlfVar.h = Boolean.TRUE;
        rlfVar.d = str;
        rlfVar.c = str2;
        rlfVar.f = heiVar.f.isSuccessful() ? (String) heiVar.f.getResult() : heiVar.d.a();
        rlfVar.j = 10;
        rlfVar.k = Integer.valueOf(heiVar.h);
        slgVar.b = rlfVar;
        heiVar.c.a(slgVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        pa9 pa9Var;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((hx1) this.d).O((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                mc9 mc9Var = (mc9) this.d;
                z90 z90Var = (z90) this.b;
                mc9Var.b(z90Var, (TaskCompletionSource) this.c);
                ((AtomicInteger) mc9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(mc9Var.b, mc9Var.a()) * (60000.0d / mc9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + z90Var.b;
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
                    obj = ((jo4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new qt4(this.c, obj, (byte) 10));
                return;
            case 3:
                dia diaVar = (dia) this.d;
                diaVar.d.c.remove((String) this.b);
                ee9 ee9Var = (ee9) this.c;
                if (ee9Var.a instanceof v3) {
                    return;
                }
                try {
                    ee9Var.get();
                    return;
                } catch (Exception e) {
                    diaVar.c.l(e);
                    return;
                }
            case 4:
                l46 l46Var = (l46) this.b;
                eh8 eh8Var = (eh8) this.d;
                if (eh8Var.a > 0) {
                    Bundle bundle = (Bundle) eh8Var.c;
                    l46Var.onCreate(bundle != null ? bundle.getBundle((String) this.c) : null);
                }
                if (eh8Var.a >= 2) {
                    l46Var.onStart();
                }
                if (eh8Var.a >= 3) {
                    l46Var.onResume();
                }
                if (eh8Var.a >= 4) {
                    l46Var.onStop();
                }
                if (eh8Var.a >= 5) {
                    l46Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                super/*nj0*/.c((vm7) this.c, (tf0) this.d);
                return;
            case 7:
                super/*nj0*/.a((at2) this.c, (bt2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((wti) this.b).I) {
                    pa9Var = (pa9) ((wti) this.b).I.get((String) this.c);
                }
                if (pa9Var != null) {
                    pa9Var.o((String) this.d);
                    return;
                } else {
                    wti.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public /* synthetic */ gy1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ gy1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ gy1() {
        this.a = (byte) 2;
    }
}
