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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class qrf implements gg9, OnSuccessListener {
    public static qrf e;
    public int a;
    public final Object b;
    public Object c;
    public Object d;

    public qrf(byte b) {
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

    public static synchronized qrf t(Context context) {
        qrf qrfVar;
        synchronized (qrf.class) {
            qrfVar = e;
            if (qrfVar == null) {
                qrfVar = new qrf(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new iv7("MessengerIpcClient"))));
                e = qrfVar;
            }
        }
        return qrfVar;
    }

    public final qrf a(bea beaVar) {
        byte b;
        beaVar.getClass();
        m06 m06Var = (m06) this.b;
        dad b2 = aaf.b(m06Var, beaVar);
        b8c b8cVar = (b8c) this.d;
        wp wpVar = (wp) b8cVar.c;
        int i = wpVar.b + 1;
        wpVar.b = i;
        Object[] objArr = (Object[]) wpVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            wpVar.c = Arrays.copyOf(objArr, i2);
            wpVar.d = Arrays.copyOf((int[]) wpVar.d, i2);
        }
        ((Object[]) wpVar.c)[i] = beaVar;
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
                b = pwd.a(charAt);
                break;
            }
            i3 = r + 1;
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            return (ordinal == 1 || ordinal == 2 || ordinal == 3) ? new qrf(m06Var, b2, b8cVar, beaVar) : ((dad) this.c) == b2 ? this : new qrf(m06Var, b2, b8cVar, beaVar);
        }
        b8c.m(b8cVar, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int b(bea beaVar) {
        m06 m06Var = (m06) this.b;
        b8c b8cVar = (b8c) this.d;
        beaVar.getClass();
        dad dadVar = (dad) this.c;
        int ordinal = dadVar.ordinal();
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
                xld.a(m06Var, beaVar);
                int d = beaVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    if9 if9Var = m06Var.c;
                    n43 n43Var = new n43(beaVar, m06Var, b);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) if9Var.b;
                    Map map = (Map) concurrentHashMap.get(beaVar);
                    kj5 kj5Var = xld.a;
                    Object obj = map != null ? map.get(kj5Var) : null;
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = n43Var.invoke();
                        Object obj2 = concurrentHashMap.get(beaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(beaVar, obj2);
                        }
                        ((Map) obj2).put(kj5Var, obj);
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
                ixe.a(b8cVar, "object");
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
                ixe.a(b8cVar, "array");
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
                ixe.a(b8cVar, "object");
                throw null;
            }
        }
        if (dadVar != dad.e) {
            wp wpVar = (wp) b8cVar.c;
            ((int[]) wpVar.d)[wpVar.b] = i;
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
                } else if (length <= 4 || pwd.a(str.charAt(r + 4)) != 0) {
                    b8cVar.b = r + 4;
                    z = true;
                }
            }
        }
        z = false;
        return !z;
    }

    public final Object j(bea beaVar, int i, d16 d16Var, Object obj) {
        beaVar.getClass();
        d16Var.getClass();
        if (d16Var.d().c() || i()) {
            return l(d16Var);
        }
        return null;
    }

    public final Object k(bea beaVar, int i, d16 d16Var, Object obj) {
        wp wpVar = (wp) ((b8c) this.d).c;
        beaVar.getClass();
        d16Var.getClass();
        boolean z = ((dad) this.c) == dad.e && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) wpVar.d;
            int i2 = wpVar.b;
            if (iArr[i2] == -2) {
                ((Object[]) wpVar.c)[i2] = xk7.c;
            }
        }
        Object l = l(d16Var);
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

    public final Object l(d16 d16Var) {
        d16Var.getClass();
        try {
            return d16Var.c(this);
        } catch (ok7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (ajb.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            throw new ok7(e2.a, e2.getMessage() + " at path: " + ((wp) ((b8c) this.d).c).m(), e2);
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
            ixe.a(b8cVar, "");
            throw null;
        }
        b8cVar.h(((dad) this.c).b);
        wp wpVar = (wp) b8cVar.c;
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
        phe pheVar = (phe) this.b;
        String str = (String) this.c;
        int i = this.a;
        SharedPreferences sharedPreferences = (SharedPreferences) this.d;
        Bundle bundle = (Bundle) obj;
        ofa ofaVar = pheVar.a;
        v2f.h(ofaVar);
        jpd jpdVar = pheVar.b;
        byte b = 2;
        if (i != 3) {
            if (i == 2) {
                i = 2;
            }
            if (i != 1 || i == 2) {
                m3f m3fVar = new m3f(sharedPreferences, pheVar, pheVar.c, bundle, str);
                ofaVar.a(new nhe(m3fVar, b));
                if (jpdVar == null) {
                    gye gyeVar = new gye(m3fVar, (byte) 0);
                    jpd.i.b("register callback = %s", gyeVar);
                    v2f.e("Must be called from the main thread.");
                    jpdVar.b.add(gyeVar);
                    return;
                }
                return;
            }
            return;
        }
        rn2 rn2Var = new rn2(pheVar, pheVar.c, str);
        m8f m8fVar = new m8f();
        m8fVar.a = rn2Var;
        ofaVar.a(m8fVar);
        if (jpdVar != null) {
            gye gyeVar2 = new gye(rn2Var, (byte) 1);
            jpd.i.b("register callback = %s", gyeVar2);
            v2f.e("Must be called from the main thread.");
            jpdVar.b.add(gyeVar2);
        }
        if (i != 1) {
        }
        m3f m3fVar2 = new m3f(sharedPreferences, pheVar, pheVar.c, bundle, str);
        ofaVar.a(new nhe(m3fVar2, b));
        if (jpdVar == null) {
        }
    }

    public final Looper p() {
        Looper looper;
        synchronized (this.b) {
            looper = (Looper) this.c;
            if (looper == null) {
                w2f.p(this.a == 0 && ((HandlerThread) this.d) == null);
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
            wa6 wa6Var = (wa6) it.next();
            fArr[((Integer) wa6Var.a).intValue()] = wa6Var.c();
        }
        ((in1) this.c).run();
    }

    public final void r() {
        HandlerThread handlerThread;
        synchronized (this.b) {
            w2f.p(this.a > 0);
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
        int b = b0e.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((hg9) this.d).h(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(mmf mmfVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(mmfVar.toString()));
        }
        if (!((uif) this.d).a(mmfVar)) {
            uif uifVar = new uif(this);
            this.d = uifVar;
            uifVar.a(mmfVar);
        }
        return mmfVar.b.getTask();
    }

    public qrf(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.d = new uif(this);
        this.a = 1;
        this.c = scheduledExecutorService;
        this.b = context.getApplicationContext();
    }

    public qrf(in1 in1Var) {
        this.b = new float[32];
        this.a = 1;
        this.d = new hg9(this, ho.a, 240L);
        this.c = in1Var;
    }

    public qrf(m06 m06Var, dad dadVar, b8c b8cVar, bea beaVar) {
        beaVar.getClass();
        this.b = m06Var;
        this.c = dadVar;
        this.d = b8cVar;
        this.a = -1;
    }

    public /* synthetic */ qrf(phe pheVar, String str, int i, SharedPreferences sharedPreferences) {
        this.b = pheVar;
        this.c = str;
        this.a = i;
        this.d = sharedPreferences;
    }
}
