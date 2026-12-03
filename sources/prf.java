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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class prf implements gg9, OnSuccessListener {
    public static prf e;
    public int a;
    public final Object b;
    public Object c;
    public Object d;

    public prf(byte b) {
        switch (b) {
            case 3:
                un unVar = new un(true, true, true);
                this.d = unVar;
                Paint paint = new Paint(1);
                unVar.w(pl.M(13.0f));
                unVar.u(-1);
                unVar.x(pl.o());
                paint.setColor(mo2.o(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new lh3(pl.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new lh3(pl.M(1.0f)), 0, 1, 0);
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
                prfVar = new prf(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new iv7("MessengerIpcClient"))));
                e = prfVar;
            }
        }
        return prfVar;
    }

    public final prf a(bea beaVar) {
        byte b;
        beaVar.getClass();
        n06 n06Var = (n06) this.b;
        cad b2 = z9f.b(n06Var, beaVar);
        b8c b8cVar = (b8c) this.d;
        xp xpVar = (xp) b8cVar.c;
        int i = xpVar.b + 1;
        xpVar.b = i;
        Object[] objArr = (Object[]) xpVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            xpVar.c = Arrays.copyOf(objArr, i2);
            xpVar.d = Arrays.copyOf((int[]) xpVar.d, i2);
        }
        ((Object[]) xpVar.c)[i] = beaVar;
        b8cVar.h(b2.a);
        String str = (String) b8cVar.f;
        int i3 = b8cVar.b;
        while (true) {
            int r = b8cVar.r(i3);
            b = 10;
            if (r == -1) {
                b8cVar.b = r;
                break;
            }
            char charAt = str.charAt(r);
            if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                b8cVar.b = r;
                b = owd.a(charAt);
                break;
            }
            i3 = r + 1;
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            return (ordinal == 1 || ordinal == 2 || ordinal == 3) ? new prf(n06Var, b2, b8cVar, beaVar) : ((cad) this.c) == b2 ? this : new prf(n06Var, b2, b8cVar, beaVar);
        }
        b8c.m(b8cVar, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int b(bea beaVar) {
        n06 n06Var = (n06) this.b;
        b8c b8cVar = (b8c) this.d;
        beaVar.getClass();
        cad cadVar = (cad) this.c;
        int ordinal = cadVar.ordinal();
        boolean z = false;
        byte b = 2;
        int i = -1;
        if (ordinal == 0) {
            boolean u = b8cVar.u();
            if (b8cVar.e()) {
                String g = b8cVar.g();
                b8cVar.h(':');
                beaVar.getClass();
                g.getClass();
                wld.a(n06Var, beaVar);
                int d = beaVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    if9 if9Var = n06Var.c;
                    o43 o43Var = new o43(beaVar, n06Var, b);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) if9Var.b;
                    Map map = (Map) concurrentHashMap.get(beaVar);
                    lj5 lj5Var = wld.a;
                    Object obj = map != null ? map.get(lj5Var) : null;
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = o43Var.invoke();
                        Object obj2 = concurrentHashMap.get(beaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(beaVar, obj2);
                        }
                        ((Map) obj2).put(lj5Var, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(g);
                    i = num != null ? num.intValue() : -3;
                }
                if (i == -3) {
                    String obj3 = ((String) b8cVar.f).subSequence(0, b8cVar.b).toString();
                    obj3.getClass();
                    b8cVar.l(obj3.lastIndexOf(g, obj3.length() - 1), "Encountered an unknown key '" + g + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (u) {
                hxe.a(b8cVar, "object");
                throw null;
            }
        } else if (ordinal != 2) {
            boolean u2 = b8cVar.u();
            if (b8cVar.e()) {
                int i2 = this.a;
                if (i2 != -1 && !u2) {
                    b8c.m(b8cVar, "Expected end of the array or comma", 0, 6);
                    throw null;
                }
                i = i2 + 1;
                this.a = i;
            } else if (u2) {
                hxe.a(b8cVar, "array");
                throw null;
            }
        } else {
            int i3 = this.a;
            boolean z2 = i3 % 2 != 0;
            if (!z2) {
                b8cVar.h(':');
            } else if (i3 != -1) {
                z = b8cVar.u();
            }
            if (b8cVar.e()) {
                if (z2) {
                    int i4 = this.a;
                    int i5 = b8cVar.b;
                    if (i4 == -1) {
                        if (z) {
                            b8c.m(b8cVar, "Unexpected leading comma", i5, 4);
                            throw null;
                        }
                    } else if (!z) {
                        b8c.m(b8cVar, "Expected comma after the key-value pair", i5, 4);
                        throw null;
                    }
                }
                i = this.a + 1;
                this.a = i;
            } else if (z) {
                hxe.a(b8cVar, "object");
                throw null;
            }
        }
        if (cadVar != cad.e) {
            xp xpVar = (xp) b8cVar.c;
            ((int[]) xpVar.d)[xpVar.b] = i;
        }
        return i;
    }

    public final int c() {
        b8c b8cVar = (b8c) this.d;
        long i = b8cVar.i();
        int i2 = (int) i;
        if (i == i2) {
            return i2;
        }
        b8c.m(b8cVar, "Failed to parse int for input '" + i + '\'', 0, 6);
        throw null;
    }

    @Override // gg9
    public final void d() {
        q();
    }

    @Override // gg9
    public final void e(hg9 hg9Var) {
        q();
    }

    public final int f(bea beaVar, int i) {
        beaVar.getClass();
        return c();
    }

    public final long g() {
        return ((b8c) this.d).i();
    }

    public final long h(bea beaVar, int i) {
        beaVar.getClass();
        return g();
    }

    public final boolean i() {
        boolean z;
        b8c b8cVar = (b8c) this.d;
        int r = b8cVar.r(b8cVar.t());
        String str = (String) b8cVar.f;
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
                    b8cVar.b = r + 4;
                    z = true;
                }
            }
        }
        z = false;
        return !z;
    }

    public final Object j(bea beaVar, int i, e16 e16Var, Object obj) {
        beaVar.getClass();
        e16Var.getClass();
        if (e16Var.d().c() || i()) {
            return l(e16Var);
        }
        return null;
    }

    public final Object k(bea beaVar, int i, e16 e16Var, Object obj) {
        xp xpVar = (xp) ((b8c) this.d).c;
        beaVar.getClass();
        e16Var.getClass();
        boolean z = ((cad) this.c) == cad.e && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) xpVar.d;
            int i2 = xpVar.b;
            if (iArr[i2] == -2) {
                ((Object[]) xpVar.c)[i2] = xk7.c;
            }
        }
        Object l = l(e16Var);
        if (z) {
            int[] iArr2 = (int[]) xpVar.d;
            int i3 = xpVar.b;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                xpVar.b = i4;
                Object[] objArr = (Object[]) xpVar.c;
                if (i4 == objArr.length) {
                    int i5 = i4 << 1;
                    xpVar.c = Arrays.copyOf(objArr, i5);
                    iArr2 = Arrays.copyOf((int[]) xpVar.d, i5);
                    xpVar.d = iArr2;
                }
            }
            Object[] objArr2 = (Object[]) xpVar.c;
            int i6 = xpVar.b;
            objArr2[i6] = l;
            iArr2[i6] = -2;
        }
        return l;
    }

    public final Object l(e16 e16Var) {
        e16Var.getClass();
        try {
            return e16Var.c(this);
        } catch (ok7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (ajb.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            throw new ok7(e2.a, e2.getMessage() + " at path: " + ((xp) ((b8c) this.d).c).m(), e2);
        }
    }

    public final String m() {
        return ((b8c) this.d).j();
    }

    public final String n(bea beaVar, int i) {
        beaVar.getClass();
        return m();
    }

    public final void o(bea beaVar) {
        b8c b8cVar = (b8c) this.d;
        beaVar.getClass();
        if (b8cVar.u()) {
            hxe.a(b8cVar, "");
            throw null;
        }
        b8cVar.h(((cad) this.c).b);
        xp xpVar = (xp) b8cVar.c;
        int i = xpVar.b;
        int[] iArr = (int[]) xpVar.d;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            i--;
            xpVar.b = i;
        }
        if (i != -1) {
            xpVar.b = i - 1;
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
        ofa ofaVar = oheVar.a;
        u2f.h(ofaVar);
        ipd ipdVar = oheVar.b;
        byte b = 2;
        if (i != 3) {
            if (i == 2) {
                i = 2;
            }
            if (i != 1 || i == 2) {
                l3f l3fVar = new l3f(sharedPreferences, oheVar, oheVar.c, bundle, str);
                ofaVar.a(new mhe(l3fVar, b));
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
        sn2 sn2Var = new sn2(oheVar, oheVar.c, str);
        l8f l8fVar = new l8f();
        l8fVar.a = sn2Var;
        ofaVar.a(l8fVar);
        if (ipdVar != null) {
            fye fyeVar2 = new fye(sn2Var, (byte) 1);
            ipd.i.b("register callback = %s", fyeVar2);
            u2f.e("Must be called from the main thread.");
            ipdVar.b.add(fyeVar2);
        }
        if (i != 1) {
        }
        l3f l3fVar2 = new l3f(sharedPreferences, oheVar, oheVar.c, bundle, str);
        ofaVar.a(new mhe(l3fVar2, b));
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
        Iterator it = ((hg9) this.d).iterator();
        while (it.hasNext()) {
            xa6 xa6Var = (xa6) it.next();
            fArr[((Integer) xa6Var.a).intValue()] = xa6Var.c();
        }
        ((jn1) this.c).run();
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
            ((hg9) this.d).h(Integer.valueOf(numberOfLeadingZeros2), z2);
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

    public prf(jn1 jn1Var) {
        this.b = new float[32];
        this.a = 1;
        this.d = new hg9(this, io.a, 240L);
        this.c = jn1Var;
    }

    public prf(n06 n06Var, cad cadVar, b8c b8cVar, bea beaVar) {
        beaVar.getClass();
        this.b = n06Var;
        this.c = cadVar;
        this.d = b8cVar;
        this.a = -1;
    }

    public /* synthetic */ prf(ohe oheVar, String str, int i, SharedPreferences sharedPreferences) {
        this.b = oheVar;
        this.c = str;
        this.a = i;
        this.d = sharedPreferences;
    }
}
