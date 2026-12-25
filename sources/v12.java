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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class v12 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ v12(ksf ksfVar, t7b t7bVar, String str) {
        this.a = (byte) 9;
        this.b = ksfVar;
        this.c = t7bVar;
        this.d = str;
    }

    private final void a() {
        lq9 lq9Var;
        b6e b6eVar = (b6e) this.b;
        HashMap hashMap = b6eVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            lq9Var = (lq9) b6eVar.c.D.get(str);
        }
        if (lq9Var != null) {
            lq9Var.o((String) this.d);
        } else {
            i6e.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task u;
        ko2 ko2Var = (ko2) this.c;
        Intent intent = ko2Var.a;
        String stringExtra = intent.getStringExtra("google.message_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("message_id");
        }
        if (TextUtils.isEmpty(stringExtra)) {
            u = Tasks.forResult(null);
        } else {
            Bundle bundle = new Bundle();
            Intent intent2 = ko2Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = ko2Var.a;
            Integer valueOf = intent3.hasExtra("google.product_id") ? Integer.valueOf(intent3.getIntExtra("google.product_id", 0)) : null;
            if (valueOf != null) {
                bundle.putInt("google.product_id", valueOf.intValue());
            }
            Context context = (Context) this.b;
            bundle.putBoolean("supports_message_handled", true);
            l7g t = l7g.t(context);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new h2g(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(hv3.e, new awd(this.d, (byte) 5));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        String str;
        n6g n6gVar;
        ksf ksfVar = (ksf) this.b;
        t7b t7bVar = (t7b) this.c;
        zcf zcfVar = zcf.b;
        String str2 = (String) this.d;
        x3e x3eVar = (x3e) t7bVar.b;
        x3eVar.c = zcfVar;
        tnf tnfVar = (tnf) x3eVar.b;
        if (tnfVar != null) {
            str = tnfVar.d;
            int i = nke.a;
            if (str != null) {
            }
        }
        str = "NA";
        ujf ujfVar = new ujf();
        ujfVar.a = ksfVar.a;
        ujfVar.b = ksfVar.b;
        synchronized (ksf.class) {
            n6gVar = ksf.j;
            if (n6gVar == null) {
                wo6 a = x0f.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    j5 j5Var = yr2.a;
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
                xtf xtfVar = jyf.f;
                n6gVar = i3 == 0 ? n6g.r : new n6g(i3, objArr);
                ksf.j = n6gVar;
            }
        }
        ujfVar.k = n6gVar;
        ujfVar.g = Boolean.TRUE;
        ujfVar.d = str;
        ujfVar.c = str2;
        ujfVar.e = ksfVar.f.isSuccessful() ? (String) ksfVar.f.getResult() : ksfVar.d.a();
        ujfVar.i = 10;
        ujfVar.j = Integer.valueOf(ksfVar.h);
        t7bVar.c = ujfVar;
        ksfVar.c.a(t7bVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        lq9 lq9Var;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((x12) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                ks9 ks9Var = (ks9) this.d;
                xa0 xa0Var = (xa0) this.b;
                ks9Var.b(xa0Var, (TaskCompletionSource) this.c);
                ((AtomicInteger) ks9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(ks9Var.b, ks9Var.a()) * (60000.0d / ks9Var.a));
                String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + xa0Var.b;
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
                    obj = ((tw4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new d25(this.c, obj, (byte) 10));
                return;
            case 3:
                e2b e2bVar = (e2b) this.d;
                e2bVar.d.c.remove((String) this.b);
                eu9 eu9Var = (eu9) this.c;
                if (eu9Var.a instanceof u3) {
                    return;
                }
                try {
                    eu9Var.get();
                    return;
                } catch (Exception e) {
                    e2bVar.c.l(e);
                    return;
                }
            case 4:
                eg6 eg6Var = (eg6) this.b;
                ou8 ou8Var = (ou8) this.d;
                if (ou8Var.a > 0) {
                    Bundle bundle = (Bundle) ou8Var.c;
                    eg6Var.onCreate(bundle != null ? bundle.getBundle((String) this.c) : null);
                }
                if (ou8Var.a >= 2) {
                    eg6Var.onStart();
                }
                if (ou8Var.a >= 3) {
                    eg6Var.onResume();
                }
                if (ou8Var.a >= 4) {
                    eg6Var.onStop();
                }
                if (ou8Var.a >= 5) {
                    eg6Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                super/*qk0*/.c((r29) this.c, (wg0) this.d);
                return;
            case 7:
                super/*qk0*/.a((jy2) this.c, (ky2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((b8g) this.b).I) {
                    lq9Var = (lq9) ((b8g) this.b).I.get((String) this.c);
                }
                if (lq9Var != null) {
                    lq9Var.o((String) this.d);
                    return;
                } else {
                    b8g.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public /* synthetic */ v12(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ v12(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ v12() {
        this.a = (byte) 2;
    }
}
