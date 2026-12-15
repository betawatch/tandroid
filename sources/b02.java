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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class b02 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ b02(lgf lgfVar, bza bzaVar, String str) {
        this.a = (byte) 9;
        this.b = lgfVar;
        this.c = bzaVar;
        this.d = str;
    }

    private final void a() {
        ri9 ri9Var;
        bud budVar = (bud) this.b;
        HashMap hashMap = budVar.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            ri9Var = (ri9) budVar.c.D.get(str);
        }
        if (ri9Var != null) {
            ri9Var.o((String) this.d);
        } else {
            iud.H.b("Discarded message for unknown namespace '%s'", str);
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
            ovf t = ovf.t(context);
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            u = t.u(new kqf(i, 2, bundle, (byte) 0));
        }
        u.addOnCompleteListener(kr3.e, new rid(this.d, (byte) 6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        String str;
        quf qufVar;
        lgf lgfVar = (lgf) this.b;
        bza bzaVar = (bza) this.c;
        a1f a1fVar = a1f.b;
        String str2 = (String) this.d;
        pxd pxdVar = (pxd) bzaVar.b;
        pxdVar.c = a1fVar;
        vbf vbfVar = (vbf) pxdVar.b;
        if (vbfVar != null) {
            str = vbfVar.d;
            int i = m8e.a;
            if (str != null) {
            }
        }
        str = "NA";
        v7f v7fVar = new v7f();
        v7fVar.a = lgfVar.a;
        v7fVar.b = lgfVar.b;
        synchronized (lgf.class) {
            qufVar = lgf.j;
            if (qufVar == null) {
                hi6 a = xee.a(Resources.getSystem().getConfiguration());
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
                zhf zhfVar = lmf.f;
                qufVar = i3 == 0 ? quf.r : new quf(i3, objArr);
                lgf.j = qufVar;
            }
        }
        v7fVar.k = qufVar;
        v7fVar.g = Boolean.TRUE;
        v7fVar.d = str;
        v7fVar.c = str2;
        v7fVar.e = lgfVar.f.isSuccessful() ? (String) lgfVar.f.getResult() : lgfVar.d.a();
        v7fVar.i = 10;
        v7fVar.j = Integer.valueOf(lgfVar.h);
        bzaVar.c = v7fVar;
        lgfVar.c.a(bzaVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ri9 ri9Var;
        Object obj = null;
        switch (this.a) {
            case 0:
                ((d02) this.d).L((File) this.c, (ArrayList) this.b);
                return;
            case 1:
                pk9 pk9Var = (pk9) this.d;
                m90 m90Var = (m90) this.b;
                pk9Var.b(m90Var, (TaskCompletionSource) this.c);
                ((AtomicInteger) pk9Var.i.c).set(0);
                double min = Math.min(3600000.0d, Math.pow(pk9Var.b, pk9Var.a()) * (60000.0d / pk9Var.a));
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
                    obj = ((sr4) this.b).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.d).post(new tw4(this.c, obj, (byte) 10));
                return;
            case 3:
                rta rtaVar = (rta) this.d;
                rtaVar.d.c.remove((String) this.b);
                jm9 jm9Var = (jm9) this.c;
                if (jm9Var.a instanceof u3) {
                    return;
                }
                try {
                    jm9Var.get();
                    return;
                } catch (Exception e) {
                    rtaVar.c.l(e);
                    return;
                }
            case 4:
                p96 p96Var = (p96) this.b;
                gn8 gn8Var = (gn8) this.d;
                if (gn8Var.a > 0) {
                    Bundle bundle = (Bundle) gn8Var.c;
                    p96Var.onCreate(bundle != null ? bundle.getBundle((String) this.c) : null);
                }
                if (gn8Var.a >= 2) {
                    p96Var.onStart();
                }
                if (gn8Var.a >= 3) {
                    p96Var.onResume();
                }
                if (gn8Var.a >= 4) {
                    p96Var.onStop();
                }
                if (gn8Var.a >= 5) {
                    p96Var.onDestroy();
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                super/*ej0*/.c((uz8) this.c, (mh0) this.d);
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
                synchronized (((ewf) this.b).I) {
                    ri9Var = (ri9) ((ewf) this.b).I.get((String) this.c);
                }
                if (ri9Var != null) {
                    ri9Var.o((String) this.d);
                    return;
                } else {
                    ewf.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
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
