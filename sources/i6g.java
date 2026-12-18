// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.util.Log;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class i6g implements vq9, OnSuccessListener {
    public static i6g e;
    public int a;
    public Object b;
    public Object c;
    public Object d;

    public i6g(byte b) {
        switch (b) {
            case 5:
                jo joVar = new jo(true, true, true);
                this.d = joVar;
                Paint paint = new Paint(1);
                joVar.w(cm.M(13.0f));
                joVar.u(-1);
                joVar.x(cm.o());
                paint.setColor(lq2.o(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new wk3(cm.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new wk3(cm.M(1.0f)), 0, 1, 0);
                break;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                break;
        }
    }

    public static synchronized i6g t(Context context) {
        i6g i6gVar;
        synchronized (i6g.class) {
            i6gVar = e;
            if (i6gVar == null) {
                ScheduledExecutorService unconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new v48("MessengerIpcClient")));
                i6gVar = new i6g();
                i6gVar.d = new lxf(i6gVar);
                i6gVar.a = 1;
                i6gVar.c = unconfigurableScheduledExecutorService;
                i6gVar.b = context.getApplicationContext();
                e = i6gVar;
            }
        }
        return i6gVar;
    }

    public final i6g a(opa opaVar) {
        byte b;
        opaVar.getClass();
        j86 j86Var = (j86) this.b;
        zod b2 = ppf.b(j86Var, opaVar);
        sw6 sw6Var = (sw6) this.d;
        lq lqVar = (lq) sw6Var.c;
        int i = lqVar.b + 1;
        lqVar.b = i;
        Object[] objArr = (Object[]) lqVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            lqVar.c = Arrays.copyOf(objArr, i2);
            lqVar.d = Arrays.copyOf((int[]) lqVar.d, i2);
        }
        ((Object[]) lqVar.c)[i] = opaVar;
        sw6Var.h(b2.a);
        String str = (String) sw6Var.f;
        int i3 = sw6Var.b;
        while (true) {
            int u = sw6Var.u(i3);
            b = 10;
            if (u == -1) {
                sw6Var.b = u;
                break;
            }
            char charAt = str.charAt(u);
            if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                sw6Var.b = u;
                b = kbe.a(charAt);
                break;
            }
            i3 = u + 1;
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            return (ordinal == 1 || ordinal == 2 || ordinal == 3) ? new i6g(j86Var, b2, sw6Var, opaVar) : ((zod) this.c) == b2 ? this : new i6g(j86Var, b2, sw6Var, opaVar);
        }
        sw6.m(sw6Var, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int b(opa opaVar) {
        j86 j86Var = (j86) this.b;
        sw6 sw6Var = (sw6) this.d;
        opaVar.getClass();
        zod zodVar = (zod) this.c;
        int ordinal = zodVar.ordinal();
        boolean z = false;
        byte b = 2;
        int i = -1;
        if (ordinal == 0) {
            boolean z2 = sw6Var.z();
            if (sw6Var.e()) {
                String g = sw6Var.g();
                sw6Var.h(':');
                opaVar.getClass();
                g.getClass();
                r0e.a(j86Var, opaVar);
                int d = opaVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    sud sudVar = j86Var.c;
                    n63 n63Var = new n63(opaVar, j86Var, b);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) sudVar.b;
                    Map map = (Map) concurrentHashMap.get(opaVar);
                    c5g c5gVar = r0e.a;
                    Object obj = map != null ? map.get(c5gVar) : null;
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = n63Var.invoke();
                        Object obj2 = concurrentHashMap.get(opaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(opaVar, obj2);
                        }
                        ((Map) obj2).put(c5gVar, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(g);
                    i = num != null ? num.intValue() : -3;
                }
                if (i == -3) {
                    String obj3 = ((String) sw6Var.f).subSequence(0, sw6Var.b).toString();
                    obj3.getClass();
                    sw6Var.l(obj3.lastIndexOf(g, obj3.length() - 1), "Encountered an unknown key '" + g + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (z2) {
                edf.a(sw6Var, "object");
                throw null;
            }
        } else if (ordinal != 2) {
            boolean z3 = sw6Var.z();
            if (sw6Var.e()) {
                int i2 = this.a;
                if (i2 != -1 && !z3) {
                    sw6.m(sw6Var, "Expected end of the array or comma", 0, 6);
                    throw null;
                }
                i = i2 + 1;
                this.a = i;
            } else if (z3) {
                edf.a(sw6Var, "array");
                throw null;
            }
        } else {
            int i3 = this.a;
            boolean z4 = i3 % 2 != 0;
            if (!z4) {
                sw6Var.h(':');
            } else if (i3 != -1) {
                z = sw6Var.z();
            }
            if (sw6Var.e()) {
                if (z4) {
                    int i4 = this.a;
                    int i5 = sw6Var.b;
                    if (i4 == -1) {
                        if (z) {
                            sw6.m(sw6Var, "Unexpected leading comma", i5, 4);
                            throw null;
                        }
                    } else if (!z) {
                        sw6.m(sw6Var, "Expected comma after the key-value pair", i5, 4);
                        throw null;
                    }
                }
                i = this.a + 1;
                this.a = i;
            } else if (z) {
                edf.a(sw6Var, "object");
                throw null;
            }
        }
        if (zodVar != zod.e) {
            lq lqVar = (lq) sw6Var.c;
            ((int[]) lqVar.d)[lqVar.b] = i;
        }
        return i;
    }

    @Override // vq9
    public final void c() {
        q();
    }

    public final int d() {
        sw6 sw6Var = (sw6) this.d;
        long i = sw6Var.i();
        int i2 = (int) i;
        if (i == i2) {
            return i2;
        }
        sw6.m(sw6Var, "Failed to parse int for input '" + i + '\'', 0, 6);
        throw null;
    }

    @Override // vq9
    public final void e(wq9 wq9Var) {
        q();
    }

    public final int f(opa opaVar, int i) {
        opaVar.getClass();
        return d();
    }

    public final long g() {
        return ((sw6) this.d).i();
    }

    public final long h(opa opaVar, int i) {
        opaVar.getClass();
        return g();
    }

    public final boolean i() {
        boolean z;
        sw6 sw6Var = (sw6) this.d;
        int u = sw6Var.u(sw6Var.y());
        String str = (String) sw6Var.f;
        int length = str.length() - u;
        if (length >= 4 && u != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(u + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || kbe.a(str.charAt(u + 4)) != 0) {
                    sw6Var.b = u + 4;
                    z = true;
                }
            }
        }
        z = false;
        return !z;
    }

    public final Object j(opa opaVar, int i, a96 a96Var, Object obj) {
        opaVar.getClass();
        a96Var.getClass();
        if (a96Var.d().c() || i()) {
            return l(a96Var);
        }
        return null;
    }

    public final Object k(opa opaVar, int i, a96 a96Var, Object obj) {
        lq lqVar = (lq) ((sw6) this.d).c;
        opaVar.getClass();
        a96Var.getClass();
        boolean z = ((zod) this.c) == zod.e && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) lqVar.d;
            int i2 = lqVar.b;
            if (iArr[i2] == -2) {
                ((Object[]) lqVar.c)[i2] = ewe.b;
            }
        }
        Object l = l(a96Var);
        if (z) {
            int[] iArr2 = (int[]) lqVar.d;
            int i3 = lqVar.b;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                lqVar.b = i4;
                Object[] objArr = (Object[]) lqVar.c;
                if (i4 == objArr.length) {
                    int i5 = i4 << 1;
                    lqVar.c = Arrays.copyOf(objArr, i5);
                    iArr2 = Arrays.copyOf((int[]) lqVar.d, i5);
                    lqVar.d = iArr2;
                }
            }
            Object[] objArr2 = (Object[]) lqVar.c;
            int i6 = lqVar.b;
            objArr2[i6] = l;
            iArr2[i6] = -2;
        }
        return l;
    }

    public final Object l(a96 a96Var) {
        a96Var.getClass();
        try {
            return a96Var.c(this);
        } catch (ss7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (cvb.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            throw new ss7(e2.a, e2.getMessage() + " at path: " + ((lq) ((sw6) this.d).c).n(), e2);
        }
    }

    public final String m() {
        return ((sw6) this.d).j();
    }

    public final String n(opa opaVar, int i) {
        opaVar.getClass();
        return m();
    }

    public final void o(opa opaVar) {
        sw6 sw6Var = (sw6) this.d;
        opaVar.getClass();
        if (sw6Var.z()) {
            edf.a(sw6Var, "");
            throw null;
        }
        sw6Var.h(((zod) this.c).b);
        lq lqVar = (lq) sw6Var.c;
        int i = lqVar.b;
        int[] iArr = (int[]) lqVar.d;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            i--;
            lqVar.b = i;
        }
        if (i != -1) {
            lqVar.b = i - 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.gms.tasks.OnSuccessListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSuccess(Object obj) {
        hwe hweVar = (hwe) this.b;
        String str = (String) this.c;
        int i = this.a;
        SharedPreferences sharedPreferences = (SharedPreferences) this.d;
        Bundle bundle = (Bundle) obj;
        gra graVar = hweVar.a;
        mif.h(graVar);
        a4e a4eVar = hweVar.b;
        if (i != 3) {
            if (i == 2) {
                i = 2;
            }
            if (i != 1 || i == 2) {
                fif fifVar = new fif(sharedPreferences, hweVar, hweVar.c, bundle, str);
                graVar.a(new zzb((Object) fifVar, (byte) 18));
                if (a4eVar == null) {
                    zcf zcfVar = new zcf(fifVar, (byte) 0);
                    a4e.i.b("register callback = %s", zcfVar);
                    mif.e("Must be called from the main thread.");
                    a4eVar.b.add(zcfVar);
                    return;
                }
                return;
            }
            return;
        }
        pp2 pp2Var = new pp2(hweVar, hweVar.c, str);
        l2f l2fVar = new l2f();
        l2fVar.a = pp2Var;
        graVar.a(l2fVar);
        if (a4eVar != null) {
            zcf zcfVar2 = new zcf(pp2Var, (byte) 1);
            a4e.i.b("register callback = %s", zcfVar2);
            mif.e("Must be called from the main thread.");
            a4eVar.b.add(zcfVar2);
        }
        if (i != 1) {
        }
        fif fifVar2 = new fif(sharedPreferences, hweVar, hweVar.c, bundle, str);
        graVar.a(new zzb((Object) fifVar2, (byte) 18));
        if (a4eVar == null) {
        }
    }

    public final Looper p() {
        Looper looper;
        synchronized (this.b) {
            looper = (Looper) this.c;
            if (looper == null) {
                nif.q(this.a == 0 && ((HandlerThread) this.d) == null);
                HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                this.d = handlerThread;
                handlerThread.start();
                looper = ((HandlerThread) this.d).getLooper();
                this.c = looper;
            }
            this.a++;
        }
        return looper;
    }

    public final void q() {
        float[] fArr = (float[]) this.b;
        Arrays.fill(fArr, 0.0f);
        Iterator it = ((wq9) this.d).iterator();
        while (it.hasNext()) {
            vi6 vi6Var = (vi6) it.next();
            fArr[((Integer) vi6Var.a).intValue()] = vi6Var.c();
        }
        ((ko1) this.c).run();
    }

    public final void r() {
        HandlerThread handlerThread;
        synchronized (this.b) {
            nif.q(this.a > 0);
            int i = this.a - 1;
            this.a = i;
            if (i == 0 && (handlerThread = (HandlerThread) this.d) != null) {
                handlerThread.quit();
                this.d = null;
                this.c = null;
            }
        }
    }

    public final void s(int i, boolean z, boolean z2) {
        int numberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(this.a);
        int b = dfe.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((wq9) this.d).f(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(e1g e1gVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(e1gVar.toString()));
        }
        if (!((lxf) this.d).a(e1gVar)) {
            lxf lxfVar = new lxf(this);
            this.d = lxfVar;
            lxfVar.a(e1gVar);
        }
        return e1gVar.b.getTask();
    }

    public i6g(j86 j86Var, zod zodVar, sw6 sw6Var, opa opaVar) {
        opaVar.getClass();
        this.b = j86Var;
        this.c = zodVar;
        this.d = sw6Var;
        this.a = -1;
    }

    public i6g(Context context) {
        this.b = context;
        this.a = -1;
    }
}
