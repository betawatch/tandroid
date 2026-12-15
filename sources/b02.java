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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class b02 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ b02(zgf zgfVar, ugc ugcVar, String str) {
        this.a = (byte) 9;
        this.b = zgfVar;
        this.c = ugcVar;
        this.d = str;
    }

    private final void a() {
        xi9 xi9Var;
        pud pudVar = (pud) this.b;
        HashMap hashMap = pudVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            xi9Var = (xi9) pudVar.c.D.get(str);
        }
        if (xi9Var != null) {
            xi9Var.o((String) this.d);
        } else {
            wud.H.b("Discarded message for unknown namespace '%s'", str);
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
            cwf t = cwf.t(context);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new yqf(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(nr3.e, new ejd(this.d, (byte) 6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        String str;
        evf evfVar;
        zgf zgfVar = (zgf) this.b;
        ugc ugcVar = (ugc) this.c;
        o1f o1fVar = o1f.b;
        String str2 = (String) this.d;
        dyd dydVar = (dyd) ugcVar.b;
        dydVar.c = o1fVar;
        jcf jcfVar = (jcf) dydVar.b;
        if (jcfVar != null) {
            str = jcfVar.d;
            int i = a9e.a;
            if (str != null) {
            }
        }
        str = "NA";
        j8f j8fVar = new j8f();
        j8fVar.a = zgfVar.a;
        j8fVar.b = zgfVar.b;
        synchronized (zgf.class) {
            evfVar = zgf.j;
            if (evfVar == null) {
                mi6 a = lfe.a(Resources.getSystem().getConfiguration());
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
                nif nifVar = zmf.f;
                evfVar = i3 == 0 ? evf.r : new evf(i3, objArr);
                zgf.j = evfVar;
            }
        }
        j8fVar.k = evfVar;
        j8fVar.g = Boolean.TRUE;
        j8fVar.d = str;
        j8fVar.c = str2;
        j8fVar.e = zgfVar.f.isSuccessful() ? (String) zgfVar.f.getResult() : zgfVar.d.a();
        j8fVar.i = 10;
        j8fVar.j = Integer.valueOf(zgfVar.h);
        ugcVar.c = j8fVar;
        zgfVar.c.a(ugcVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        xi9 xi9Var;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((d02) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                vk9 vk9Var = (vk9) this.d;
                m90 m90Var = (m90) this.b;
                vk9Var.b(m90Var, (TaskCompletionSource) this.c);
                ((AtomicInteger) vk9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(vk9Var.b, vk9Var.a()) * (60000.0d / vk9Var.a));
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
                ((Handler) this.d).post(new yw4(this.c, obj, (byte) 10));
                return;
            case 3:
                xta xtaVar = (xta) this.d;
                xtaVar.d.c.remove((String) this.b);
                pm9 pm9Var = (pm9) this.c;
                if (pm9Var.a instanceof u3) {
                    return;
                }
                try {
                    pm9Var.get();
                    return;
                } catch (Exception e) {
                    xtaVar.c.l(e);
                    return;
                }
            case 4:
                u96 u96Var = (u96) this.b;
                mn8 mn8Var = (mn8) this.d;
                if (mn8Var.a > 0) {
                    Bundle bundle = (Bundle) mn8Var.c;
                    u96Var.onCreate(bundle != null ? bundle.getBundle((String) this.c) : null);
                }
                if (mn8Var.a >= 2) {
                    u96Var.onStart();
                }
                if (mn8Var.a >= 3) {
                    u96Var.onResume();
                }
                if (mn8Var.a >= 4) {
                    u96Var.onStop();
                }
                if (mn8Var.a >= 5) {
                    u96Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                super/*ej0*/.c((c09) this.c, (mh0) this.d);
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
                synchronized (((swf) this.b).I) {
                    xi9Var = (xi9) ((swf) this.b).I.get((String) this.c);
                }
                if (xi9Var != null) {
                    xi9Var.o((String) this.d);
                    return;
                } else {
                    swf.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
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
