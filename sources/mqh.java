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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mqh implements ir9, OnSuccessListener {
    public static mqh e;
    public int a;
    public Object b;
    public Object c;
    public Object d;

    public mqh(byte b) {
        switch (b) {
            case 5:
                hp hpVar = new hp(true, true, true);
                this.d = hpVar;
                Paint paint = new Paint(1);
                hpVar.w(an.M(13.0f));
                hpVar.u(-1);
                hpVar.x(an.o());
                paint.setColor(fr2.p(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new sl3(an.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new sl3(an.M(1.0f)), 0, 1, 0);
                break;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                break;
        }
    }

    public static synchronized mqh t(Context context) {
        mqh mqhVar;
        synchronized (mqh.class) {
            mqhVar = e;
            if (mqhVar == null) {
                ScheduledExecutorService unconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new r58("MessengerIpcClient")));
                mqhVar = new mqh();
                mqhVar.d = new phh(mqhVar);
                mqhVar.a = 1;
                mqhVar.c = unconfigurableScheduledExecutorService;
                mqhVar.b = context.getApplicationContext();
                e = mqhVar;
            }
        }
        return mqhVar;
    }

    @Override // ir9
    public final void a() {
        q();
    }

    public final mqh b(ypa ypaVar) {
        byte b;
        ypaVar.getClass();
        h96 h96Var = (h96) this.b;
        e9f b2 = lah.b(h96Var, ypaVar);
        s4e s4eVar = (s4e) this.d;
        jr jrVar = (jr) s4eVar.c;
        int i = jrVar.b + 1;
        jrVar.b = i;
        Object[] objArr = (Object[]) jrVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            jrVar.c = Arrays.copyOf(objArr, i2);
            jrVar.d = Arrays.copyOf((int[]) jrVar.d, i2);
        }
        ((Object[]) jrVar.c)[i] = ypaVar;
        s4eVar.h(b2.a);
        String str = (String) s4eVar.f;
        int i3 = s4eVar.b;
        while (true) {
            int r = s4eVar.r(i3);
            b = 10;
            if (r == -1) {
                s4eVar.b = r;
                break;
            }
            char charAt = str.charAt(r);
            if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                s4eVar.b = r;
                b = bwf.a(charAt);
                break;
            }
            i3 = r + 1;
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            return (ordinal == 1 || ordinal == 2 || ordinal == 3) ? new mqh(h96Var, b2, s4eVar, ypaVar) : ((e9f) this.c) == b2 ? this : new mqh(h96Var, b2, s4eVar, ypaVar);
        }
        s4e.m(s4eVar, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int c(ypa ypaVar) {
        h96 h96Var = (h96) this.b;
        s4e s4eVar = (s4e) this.d;
        ypaVar.getClass();
        e9f e9fVar = (e9f) this.c;
        int ordinal = e9fVar.ordinal();
        boolean z = false;
        byte b = 2;
        int i = -1;
        if (ordinal == 0) {
            boolean w = s4eVar.w();
            if (s4eVar.e()) {
                String g = s4eVar.g();
                s4eVar.h(':');
                ypaVar.getClass();
                g.getClass();
                clf.a(h96Var, ypaVar);
                int d = ypaVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    al3 al3Var = h96Var.c;
                    h73 h73Var = new h73(ypaVar, h96Var, b);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) al3Var.b;
                    Map map = (Map) concurrentHashMap.get(ypaVar);
                    gph gphVar = clf.a;
                    Object obj = map != null ? map.get(gphVar) : null;
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = h73Var.invoke();
                        Object obj2 = concurrentHashMap.get(ypaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(ypaVar, obj2);
                        }
                        ((Map) obj2).put(gphVar, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(g);
                    i = num != null ? num.intValue() : -3;
                }
                if (i == -3) {
                    String obj3 = ((String) s4eVar.f).subSequence(0, s4eVar.b).toString();
                    obj3.getClass();
                    s4eVar.l(obj3.lastIndexOf(g, obj3.length() - 1), "Encountered an unknown key '" + g + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (w) {
                qxg.a(s4eVar, "object");
                throw null;
            }
        } else if (ordinal != 2) {
            boolean w2 = s4eVar.w();
            if (s4eVar.e()) {
                int i2 = this.a;
                if (i2 != -1 && !w2) {
                    s4e.m(s4eVar, "Expected end of the array or comma", 0, 6);
                    throw null;
                }
                i = i2 + 1;
                this.a = i;
            } else if (w2) {
                qxg.a(s4eVar, "array");
                throw null;
            }
        } else {
            int i3 = this.a;
            boolean z2 = i3 % 2 != 0;
            if (!z2) {
                s4eVar.h(':');
            } else if (i3 != -1) {
                z = s4eVar.w();
            }
            if (s4eVar.e()) {
                if (z2) {
                    int i4 = this.a;
                    int i5 = s4eVar.b;
                    if (i4 == -1) {
                        if (z) {
                            s4e.m(s4eVar, "Unexpected leading comma", i5, 4);
                            throw null;
                        }
                    } else if (!z) {
                        s4e.m(s4eVar, "Expected comma after the key-value pair", i5, 4);
                        throw null;
                    }
                }
                i = this.a + 1;
                this.a = i;
            } else if (z) {
                qxg.a(s4eVar, "object");
                throw null;
            }
        }
        if (e9fVar != e9f.e) {
            jr jrVar = (jr) s4eVar.c;
            ((int[]) jrVar.d)[jrVar.b] = i;
        }
        return i;
    }

    public final int d() {
        s4e s4eVar = (s4e) this.d;
        long i = s4eVar.i();
        int i2 = (int) i;
        if (i == i2) {
            return i2;
        }
        s4e.m(s4eVar, "Failed to parse int for input '" + i + '\'', 0, 6);
        throw null;
    }

    public final int e(ypa ypaVar, int i) {
        ypaVar.getClass();
        return d();
    }

    public final long f() {
        return ((s4e) this.d).i();
    }

    @Override // ir9
    public final void g(jr9 jr9Var) {
        q();
    }

    public final long h(ypa ypaVar, int i) {
        ypaVar.getClass();
        return f();
    }

    public final boolean i() {
        boolean z;
        s4e s4eVar = (s4e) this.d;
        int r = s4eVar.r(s4eVar.v());
        String str = (String) s4eVar.f;
        int length = str.length() - r;
        if (length >= 4 && r != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(r + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || bwf.a(str.charAt(r + 4)) != 0) {
                    s4eVar.b = r + 4;
                    z = true;
                }
            }
        }
        z = false;
        return !z;
    }

    public final Object j(ypa ypaVar, int i, y96 y96Var, Object obj) {
        ypaVar.getClass();
        y96Var.getClass();
        if (y96Var.d().c() || i()) {
            return l(y96Var);
        }
        return null;
    }

    public final Object k(ypa ypaVar, int i, y96 y96Var, Object obj) {
        jr jrVar = (jr) ((s4e) this.d).c;
        ypaVar.getClass();
        y96Var.getClass();
        boolean z = ((e9f) this.c) == e9f.e && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) jrVar.d;
            int i2 = jrVar.b;
            if (iArr[i2] == -2) {
                ((Object[]) jrVar.c)[i2] = jgg.b;
            }
        }
        Object l = l(y96Var);
        if (z) {
            int[] iArr2 = (int[]) jrVar.d;
            int i3 = jrVar.b;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                jrVar.b = i4;
                Object[] objArr = (Object[]) jrVar.c;
                if (i4 == objArr.length) {
                    int i5 = i4 << 1;
                    jrVar.c = Arrays.copyOf(objArr, i5);
                    iArr2 = Arrays.copyOf((int[]) jrVar.d, i5);
                    jrVar.d = iArr2;
                }
            }
            Object[] objArr2 = (Object[]) jrVar.c;
            int i6 = jrVar.b;
            objArr2[i6] = l;
            iArr2[i6] = -2;
        }
        return l;
    }

    public final Object l(y96 y96Var) {
        y96Var.getClass();
        try {
            return y96Var.c(this);
        } catch (mt7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (yvb.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            throw new mt7(e2.a, e2.getMessage() + " at path: " + ((jr) ((s4e) this.d).c).n(), e2);
        }
    }

    public final String m() {
        return ((s4e) this.d).j();
    }

    public final String n(ypa ypaVar, int i) {
        ypaVar.getClass();
        return m();
    }

    public final void o(ypa ypaVar) {
        s4e s4eVar = (s4e) this.d;
        ypaVar.getClass();
        if (s4eVar.w()) {
            qxg.a(s4eVar, "");
            throw null;
        }
        s4eVar.h(((e9f) this.c).b);
        jr jrVar = (jr) s4eVar.c;
        int i = jrVar.b;
        int[] iArr = (int[]) jrVar.d;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            i--;
            jrVar.b = i;
        }
        if (i != -1) {
            jrVar.b = i - 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.gms.tasks.OnSuccessListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSuccess(Object obj) {
        mgg mggVar = (mgg) this.b;
        String str = (String) this.c;
        int i = this.a;
        SharedPreferences sharedPreferences = (SharedPreferences) this.d;
        Bundle bundle = (Bundle) obj;
        qra qraVar = mggVar.a;
        t2h.h(qraVar);
        hof hofVar = mggVar.b;
        if (i != 3) {
            if (i == 2) {
                i = 2;
            }
            if (i != 1 || i == 2) {
                j2h j2hVar = new j2h(sharedPreferences, mggVar, mggVar.c, bundle, str);
                qraVar.a(new hde((Object) j2hVar, (byte) 14));
                if (hofVar == null) {
                    dxg dxgVar = new dxg(j2hVar, (byte) 0);
                    hof.i.b("register callback = %s", dxgVar);
                    t2h.e("Must be called from the main thread.");
                    hofVar.b.add(dxgVar);
                    return;
                }
                return;
            }
            return;
        }
        iq2 iq2Var = new iq2(mggVar, mggVar.c, str);
        qraVar.a(new eff(iq2Var, (byte) 8));
        if (hofVar != null) {
            dxg dxgVar2 = new dxg(iq2Var, (byte) 1);
            hof.i.b("register callback = %s", dxgVar2);
            t2h.e("Must be called from the main thread.");
            hofVar.b.add(dxgVar2);
        }
        if (i != 1) {
        }
        j2h j2hVar2 = new j2h(sharedPreferences, mggVar, mggVar.c, bundle, str);
        qraVar.a(new hde((Object) j2hVar2, (byte) 14));
        if (hofVar == null) {
        }
    }

    public final Looper p() {
        Looper looper;
        synchronized (this.b) {
            looper = (Looper) this.c;
            if (looper == null) {
                v2h.q(this.a == 0 && ((HandlerThread) this.d) == null);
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
        Iterator it = ((jr9) this.d).iterator();
        while (it.hasNext()) {
            wj6 wj6Var = (wj6) it.next();
            fArr[((Integer) wj6Var.a).intValue()] = wj6Var.c();
        }
        ((qo1) this.c).run();
    }

    public final void r() {
        HandlerThread handlerThread;
        synchronized (this.b) {
            v2h.q(this.a > 0);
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
        int b = wzf.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((jr9) this.d).c(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(hlh hlhVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(hlhVar.toString()));
        }
        if (!((phh) this.d).a(hlhVar)) {
            phh phhVar = new phh(this);
            this.d = phhVar;
            phhVar.a(hlhVar);
        }
        return hlhVar.b.getTask();
    }

    public mqh(h96 h96Var, e9f e9fVar, s4e s4eVar, ypa ypaVar) {
        ypaVar.getClass();
        this.b = h96Var;
        this.c = e9fVar;
        this.d = s4eVar;
        this.a = -1;
    }

    public mqh(Context context) {
        this.b = context;
        this.a = -1;
    }
}
