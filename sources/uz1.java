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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class uz1 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ uz1(ikf ikfVar, zob zobVar, String str) {
        this.a = (byte) 9;
        this.b = ikfVar;
        this.c = zobVar;
        this.d = str;
    }

    private final void a() {
        sk9 sk9Var;
        yxd yxdVar = (yxd) this.b;
        HashMap hashMap = yxdVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            sk9Var = (sk9) yxdVar.c.D.get(str);
        }
        if (sk9Var != null) {
            sk9Var.o((String) this.d);
        } else {
            fyd.H.b("Discarded message for unknown namespace '%s'", str);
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
            kzf t = kzf.t(context);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new guf(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(qr3.e, new rdd(this.d, (byte) 9));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        String str;
        myf myfVar;
        ikf ikfVar = (ikf) this.b;
        zob zobVar = (zob) this.c;
        x4f x4fVar = x4f.b;
        String str2 = (String) this.d;
        b0e b0eVar = (b0e) zobVar.b;
        b0eVar.c = x4fVar;
        sff sffVar = (sff) b0eVar.b;
        if (sffVar != null) {
            str = sffVar.d;
            int i = ice.a;
            if (str != null) {
            }
        }
        str = "NA";
        sbf sbfVar = new sbf();
        sbfVar.a = ikfVar.a;
        sbfVar.b = ikfVar.b;
        synchronized (ikf.class) {
            myfVar = ikf.j;
            if (myfVar == null) {
                yi6 a = gde.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    oh3 oh3Var = rp2.a;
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
                wlf wlfVar = iqf.f;
                myfVar = i3 == 0 ? myf.r : new myf(i3, objArr);
                ikf.j = myfVar;
            }
        }
        sbfVar.k = myfVar;
        sbfVar.g = Boolean.TRUE;
        sbfVar.d = str;
        sbfVar.c = str2;
        sbfVar.e = ikfVar.f.isSuccessful() ? (String) ikfVar.f.getResult() : ikfVar.d.a();
        sbfVar.i = 10;
        sbfVar.j = Integer.valueOf(ikfVar.h);
        zobVar.c = sbfVar;
        ikfVar.c.a(zobVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        sk9 sk9Var;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((wz1) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                qm9 qm9Var = (qm9) this.d;
                m90 m90Var = (m90) this.b;
                qm9Var.b(m90Var, (TaskCompletionSource) this.c);
                ((AtomicInteger) qm9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(qm9Var.b, qm9Var.a()) * (60000.0d / qm9Var.a));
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
                ((Handler) this.d).post(new dx4(this.c, obj, (byte) 10));
                return;
            case 3:
                ova ovaVar = (ova) this.d;
                ovaVar.d.c.remove((String) this.b);
                mo9 mo9Var = (mo9) this.c;
                if (mo9Var.a instanceof u3) {
                    return;
                }
                try {
                    mo9Var.get();
                    return;
                } catch (Exception e) {
                    ovaVar.c.l(e);
                    return;
                }
            case 4:
                ga6 ga6Var = (ga6) this.b;
                cp8 cp8Var = (cp8) this.d;
                if (cp8Var.a > 0) {
                    Bundle bundle = (Bundle) cp8Var.c;
                    ga6Var.onCreate(bundle != null ? bundle.getBundle((String) this.c) : null);
                }
                if (cp8Var.a >= 2) {
                    ga6Var.onStart();
                }
                if (cp8Var.a >= 3) {
                    ga6Var.onResume();
                }
                if (cp8Var.a >= 4) {
                    ga6Var.onStop();
                }
                if (cp8Var.a >= 5) {
                    ga6Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                super/*ej0*/.c((en4) this.c, (mh0) this.d);
                return;
            case 7:
                super/*ej0*/.a((aw2) this.c, (bw2) this.d);
                return;
            case 8:
                b();
                return;
            case 9:
                c();
                return;
            default:
                synchronized (((a0g) this.b).I) {
                    sk9Var = (sk9) ((a0g) this.b).I.get((String) this.c);
                }
                if (sk9Var != null) {
                    sk9Var.o((String) this.d);
                    return;
                } else {
                    a0g.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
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
}
