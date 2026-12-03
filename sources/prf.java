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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class prf implements fg9, OnSuccessListener {
    public static prf e;
    public int a;
    public final Object b;
    public Object c;
    public Object d;

    public prf(byte b) {
        switch (b) {
            case 3:
                tn tnVar = new tn(true, true, true);
                this.d = tnVar;
                Paint paint = new Paint(1);
                tnVar.w(ol.M(13.0f));
                tnVar.u(-1);
                tnVar.x(ol.o());
                paint.setColor(lo2.o(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new kh3(ol.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new kh3(ol.M(1.0f)), 0, 1, 0);
                break;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                break;
        }
    }

    public static synchronized prf t(Context context) {
        prf prfVar;
        synchronized (prf.class) {
            prfVar = e;
            if (prfVar == null) {
                prfVar = new prf(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new hv7("MessengerIpcClient"))));
                e = prfVar;
            }
        }
        return prfVar;
    }

    public final prf a(aea aeaVar) {
        byte b;
        aeaVar.getClass();
        l06 l06Var = (l06) this.b;
        cad b2 = z9f.b(l06Var, aeaVar);
        a8c a8cVar = (a8c) this.d;
        wp wpVar = (wp) a8cVar.c;
        int i = wpVar.b + 1;
        wpVar.b = i;
        Object[] objArr = (Object[]) wpVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            wpVar.c = Arrays.copyOf(objArr, i2);
            wpVar.d = Arrays.copyOf((int[]) wpVar.d, i2);
        }
        ((Object[]) wpVar.c)[i] = aeaVar;
        a8cVar.h(b2.a);
        String str = (String) a8cVar.f;
        int i3 = a8cVar.b;
        while (true) {
            int r = a8cVar.r(i3);
            b = 10;
            if (r == -1) {
                a8cVar.b = r;
                break;
            }
            char charAt = str.charAt(r);
            if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                a8cVar.b = r;
                b = owd.a(charAt);
                break;
            }
            i3 = r + 1;
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            return (ordinal == 1 || ordinal == 2 || ordinal == 3) ? new prf(l06Var, b2, a8cVar, aeaVar) : ((cad) this.c) == b2 ? this : new prf(l06Var, b2, a8cVar, aeaVar);
        }
        a8c.m(a8cVar, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int b(aea aeaVar) {
        l06 l06Var = (l06) this.b;
        a8c a8cVar = (a8c) this.d;
        aeaVar.getClass();
        cad cadVar = (cad) this.c;
        int ordinal = cadVar.ordinal();
        boolean z = false;
        byte b = 2;
        int i = -1;
        if (ordinal == 0) {
            boolean u = a8cVar.u();
            if (a8cVar.e()) {
                String g = a8cVar.g();
                a8cVar.h(':');
                aeaVar.getClass();
                g.getClass();
                wld.a(l06Var, aeaVar);
                int d = aeaVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    hf9 hf9Var = l06Var.c;
                    n43 n43Var = new n43(aeaVar, l06Var, b);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) hf9Var.b;
                    Map map = (Map) concurrentHashMap.get(aeaVar);
                    jj5 jj5Var = wld.a;
                    Object obj = map != null ? map.get(jj5Var) : null;
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = n43Var.invoke();
                        Object obj2 = concurrentHashMap.get(aeaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(aeaVar, obj2);
                        }
                        ((Map) obj2).put(jj5Var, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(g);
                    i = num != null ? num.intValue() : -3;
                }
                if (i == -3) {
                    String obj3 = ((String) a8cVar.f).subSequence(0, a8cVar.b).toString();
                    obj3.getClass();
                    a8cVar.l(obj3.lastIndexOf(g, obj3.length() - 1), "Encountered an unknown key '" + g + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (u) {
                hxe.a(a8cVar, "object");
                throw null;
            }
        } else if (ordinal != 2) {
            boolean u2 = a8cVar.u();
            if (a8cVar.e()) {
                int i2 = this.a;
                if (i2 != -1 && !u2) {
                    a8c.m(a8cVar, "Expected end of the array or comma", 0, 6);
                    throw null;
                }
                i = i2 + 1;
                this.a = i;
            } else if (u2) {
                hxe.a(a8cVar, "array");
                throw null;
            }
        } else {
            int i3 = this.a;
            boolean z2 = i3 % 2 != 0;
            if (!z2) {
                a8cVar.h(':');
            } else if (i3 != -1) {
                z = a8cVar.u();
            }
            if (a8cVar.e()) {
                if (z2) {
                    int i4 = this.a;
                    int i5 = a8cVar.b;
                    if (i4 == -1) {
                        if (z) {
                            a8c.m(a8cVar, "Unexpected leading comma", i5, 4);
                            throw null;
                        }
                    } else if (!z) {
                        a8c.m(a8cVar, "Expected comma after the key-value pair", i5, 4);
                        throw null;
                    }
                }
                i = this.a + 1;
                this.a = i;
            } else if (z) {
                hxe.a(a8cVar, "object");
                throw null;
            }
        }
        if (cadVar != cad.e) {
            wp wpVar = (wp) a8cVar.c;
            ((int[]) wpVar.d)[wpVar.b] = i;
        }
        return i;
    }

    public final int c() {
        a8c a8cVar = (a8c) this.d;
        long i = a8cVar.i();
        int i2 = (int) i;
        if (i == i2) {
            return i2;
        }
        a8c.m(a8cVar, "Failed to parse int for input '" + i + '\'', 0, 6);
        throw null;
    }

    @Override // fg9
    public final void d() {
        q();
    }

    @Override // fg9
    public final void e(gg9 gg9Var) {
        q();
    }

    public final int f(aea aeaVar, int i) {
        aeaVar.getClass();
        return c();
    }

    public final long g() {
        return ((a8c) this.d).i();
    }

    public final long h(aea aeaVar, int i) {
        aeaVar.getClass();
        return g();
    }

    public final boolean i() {
        boolean z;
        a8c a8cVar = (a8c) this.d;
        int r = a8cVar.r(a8cVar.t());
        String str = (String) a8cVar.f;
        int length = str.length() - r;
        if (length >= 4 && r != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(r + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || owd.a(str.charAt(r + 4)) != 0) {
                    a8cVar.b = r + 4;
                    z = true;
                }
            }
        }
        z = false;
        return !z;
    }

    public final Object j(aea aeaVar, int i, c16 c16Var, Object obj) {
        aeaVar.getClass();
        c16Var.getClass();
        if (c16Var.d().c() || i()) {
            return l(c16Var);
        }
        return null;
    }

    public final Object k(aea aeaVar, int i, c16 c16Var, Object obj) {
        wp wpVar = (wp) ((a8c) this.d).c;
        aeaVar.getClass();
        c16Var.getClass();
        boolean z = ((cad) this.c) == cad.e && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) wpVar.d;
            int i2 = wpVar.b;
            if (iArr[i2] == -2) {
                ((Object[]) wpVar.c)[i2] = wk7.c;
            }
        }
        Object l = l(c16Var);
        if (z) {
            int[] iArr2 = (int[]) wpVar.d;
            int i3 = wpVar.b;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                wpVar.b = i4;
                Object[] objArr = (Object[]) wpVar.c;
                if (i4 == objArr.length) {
                    int i5 = i4 << 1;
                    wpVar.c = Arrays.copyOf(objArr, i5);
                    iArr2 = Arrays.copyOf((int[]) wpVar.d, i5);
                    wpVar.d = iArr2;
                }
            }
            Object[] objArr2 = (Object[]) wpVar.c;
            int i6 = wpVar.b;
            objArr2[i6] = l;
            iArr2[i6] = -2;
        }
        return l;
    }

    public final Object l(c16 c16Var) {
        c16Var.getClass();
        try {
            return c16Var.c(this);
        } catch (nk7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (zib.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            throw new nk7(e2.a, e2.getMessage() + " at path: " + ((wp) ((a8c) this.d).c).m(), e2);
        }
    }

    public final String m() {
        return ((a8c) this.d).j();
    }

    public final String n(aea aeaVar, int i) {
        aeaVar.getClass();
        return m();
    }

    public final void o(aea aeaVar) {
        a8c a8cVar = (a8c) this.d;
        aeaVar.getClass();
        if (a8cVar.u()) {
            hxe.a(a8cVar, "");
            throw null;
        }
        a8cVar.h(((cad) this.c).b);
        wp wpVar = (wp) a8cVar.c;
        int i = wpVar.b;
        int[] iArr = (int[]) wpVar.d;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            i--;
            wpVar.b = i;
        }
        if (i != -1) {
            wpVar.b = i - 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.gms.tasks.OnSuccessListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSuccess(Object obj) {
        ohe oheVar = (ohe) this.b;
        String str = (String) this.c;
        int i = this.a;
        SharedPreferences sharedPreferences = (SharedPreferences) this.d;
        Bundle bundle = (Bundle) obj;
        nfa nfaVar = oheVar.a;
        u2f.h(nfaVar);
        ipd ipdVar = oheVar.b;
        byte b = 2;
        if (i != 3) {
            if (i == 2) {
                i = 2;
            }
            if (i != 1 || i == 2) {
                l3f l3fVar = new l3f(sharedPreferences, oheVar, oheVar.c, bundle, str);
                nfaVar.a(new mhe(l3fVar, b));
                if (ipdVar == null) {
                    fye fyeVar = new fye(l3fVar, (byte) 0);
                    ipd.i.b("register callback = %s", fyeVar);
                    u2f.e("Must be called from the main thread.");
                    ipdVar.b.add(fyeVar);
                    return;
                }
                return;
            }
            return;
        }
        rn2 rn2Var = new rn2(oheVar, oheVar.c, str);
        l8f l8fVar = new l8f();
        l8fVar.a = rn2Var;
        nfaVar.a(l8fVar);
        if (ipdVar != null) {
            fye fyeVar2 = new fye(rn2Var, (byte) 1);
            ipd.i.b("register callback = %s", fyeVar2);
            u2f.e("Must be called from the main thread.");
            ipdVar.b.add(fyeVar2);
        }
        if (i != 1) {
        }
        l3f l3fVar2 = new l3f(sharedPreferences, oheVar, oheVar.c, bundle, str);
        nfaVar.a(new mhe(l3fVar2, b));
        if (ipdVar == null) {
        }
    }

    public final Looper p() {
        Looper looper;
        synchronized (this.b) {
            looper = (Looper) this.c;
            if (looper == null) {
                v2f.p(this.a == 0 && ((HandlerThread) this.d) == null);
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
        Iterator it = ((gg9) this.d).iterator();
        while (it.hasNext()) {
            va6 va6Var = (va6) it.next();
            fArr[((Integer) va6Var.a).intValue()] = va6Var.c();
        }
        ((in1) this.c).run();
    }

    public final void r() {
        HandlerThread handlerThread;
        synchronized (this.b) {
            v2f.p(this.a > 0);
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
        int b = a0e.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((gg9) this.d).h(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(lmf lmfVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(lmfVar.toString()));
        }
        if (!((tif) this.d).a(lmfVar)) {
            tif tifVar = new tif(this);
            this.d = tifVar;
            tifVar.a(lmfVar);
        }
        return lmfVar.b.getTask();
    }

    public prf(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.d = new tif(this);
        this.a = 1;
        this.c = scheduledExecutorService;
        this.b = context.getApplicationContext();
    }

    public prf(in1 in1Var) {
        this.b = new float[32];
        this.a = 1;
        this.d = new gg9(this, ho.a, 240L);
        this.c = in1Var;
    }

    public prf(l06 l06Var, cad cadVar, a8c a8cVar, aea aeaVar) {
        aeaVar.getClass();
        this.b = l06Var;
        this.c = cadVar;
        this.d = a8cVar;
        this.a = -1;
    }

    public /* synthetic */ prf(ohe oheVar, String str, int i, SharedPreferences sharedPreferences) {
        this.b = oheVar;
        this.c = str;
        this.a = i;
        this.d = sharedPreferences;
    }
}
