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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class bsh implements hs9, OnSuccessListener {
    public static bsh e;
    public int a;
    public Object b;
    public Object c;
    public Object d;

    public bsh(byte b) {
        switch (b) {
            case 5:
                hp hpVar = new hp(true, true, true);
                this.d = hpVar;
                Paint paint = new Paint(1);
                hpVar.w(an.M(13.0f));
                hpVar.u(-1);
                hpVar.x(an.o());
                paint.setColor(gr2.p(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new tl3(an.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new tl3(an.M(1.0f)), 0, 1, 0);
                break;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                break;
        }
    }

    public static synchronized bsh t(Context context) {
        bsh bshVar;
        synchronized (bsh.class) {
            bshVar = e;
            if (bshVar == null) {
                ScheduledExecutorService unconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new f68("MessengerIpcClient")));
                bshVar = new bsh();
                bshVar.d = new ejh(bshVar);
                bshVar.a = 1;
                bshVar.c = unconfigurableScheduledExecutorService;
                bshVar.b = context.getApplicationContext();
                e = bshVar;
            }
        }
        return bshVar;
    }

    @Override // hs9
    public final void a() {
        q();
    }

    public final bsh b(xqa xqaVar) {
        byte b;
        xqaVar.getClass();
        j96 j96Var = (j96) this.b;
        taf b2 = obh.b(j96Var, xqaVar);
        wx6 wx6Var = (wx6) this.d;
        jr jrVar = (jr) wx6Var.c;
        int i = jrVar.b + 1;
        jrVar.b = i;
        Object[] objArr = (Object[]) jrVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            jrVar.c = Arrays.copyOf(objArr, i2);
            jrVar.d = Arrays.copyOf((int[]) jrVar.d, i2);
        }
        ((Object[]) jrVar.c)[i] = xqaVar;
        wx6Var.h(b2.a);
        String str = (String) wx6Var.f;
        int i3 = wx6Var.b;
        while (true) {
            int u = wx6Var.u(i3);
            b = 10;
            if (u == -1) {
                wx6Var.b = u;
                break;
            }
            char charAt = str.charAt(u);
            if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                wx6Var.b = u;
                b = mxf.a(charAt);
                break;
            }
            i3 = u + 1;
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            return (ordinal == 1 || ordinal == 2 || ordinal == 3) ? new bsh(j96Var, b2, wx6Var, xqaVar) : ((taf) this.c) == b2 ? this : new bsh(j96Var, b2, wx6Var, xqaVar);
        }
        wx6.m(wx6Var, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int c(xqa xqaVar) {
        j96 j96Var = (j96) this.b;
        wx6 wx6Var = (wx6) this.d;
        xqaVar.getClass();
        taf tafVar = (taf) this.c;
        int ordinal = tafVar.ordinal();
        boolean z = false;
        byte b = 2;
        int i = -1;
        if (ordinal == 0) {
            boolean z2 = wx6Var.z();
            if (wx6Var.e()) {
                String g = wx6Var.g();
                wx6Var.h(':');
                xqaVar.getClass();
                g.getClass();
                qmf.a(j96Var, xqaVar);
                int d = xqaVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    bl3 bl3Var = j96Var.c;
                    i73 i73Var = new i73(xqaVar, j96Var, b);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) bl3Var.b;
                    Map map = (Map) concurrentHashMap.get(xqaVar);
                    vqh vqhVar = qmf.a;
                    Object obj = map != null ? map.get(vqhVar) : null;
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = i73Var.invoke();
                        Object obj2 = concurrentHashMap.get(xqaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(xqaVar, obj2);
                        }
                        ((Map) obj2).put(vqhVar, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(g);
                    i = num != null ? num.intValue() : -3;
                }
                if (i == -3) {
                    String obj3 = ((String) wx6Var.f).subSequence(0, wx6Var.b).toString();
                    obj3.getClass();
                    wx6Var.l(obj3.lastIndexOf(g, obj3.length() - 1), "Encountered an unknown key '" + g + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (z2) {
                ezg.a(wx6Var, "object");
                throw null;
            }
        } else if (ordinal != 2) {
            boolean z3 = wx6Var.z();
            if (wx6Var.e()) {
                int i2 = this.a;
                if (i2 != -1 && !z3) {
                    wx6.m(wx6Var, "Expected end of the array or comma", 0, 6);
                    throw null;
                }
                i = i2 + 1;
                this.a = i;
            } else if (z3) {
                ezg.a(wx6Var, "array");
                throw null;
            }
        } else {
            int i3 = this.a;
            boolean z4 = i3 % 2 != 0;
            if (!z4) {
                wx6Var.h(':');
            } else if (i3 != -1) {
                z = wx6Var.z();
            }
            if (wx6Var.e()) {
                if (z4) {
                    int i4 = this.a;
                    int i5 = wx6Var.b;
                    if (i4 == -1) {
                        if (z) {
                            wx6.m(wx6Var, "Unexpected leading comma", i5, 4);
                            throw null;
                        }
                    } else if (!z) {
                        wx6.m(wx6Var, "Expected comma after the key-value pair", i5, 4);
                        throw null;
                    }
                }
                i = this.a + 1;
                this.a = i;
            } else if (z) {
                ezg.a(wx6Var, "object");
                throw null;
            }
        }
        if (tafVar != taf.e) {
            jr jrVar = (jr) wx6Var.c;
            ((int[]) jrVar.d)[jrVar.b] = i;
        }
        return i;
    }

    public final int d() {
        wx6 wx6Var = (wx6) this.d;
        long i = wx6Var.i();
        int i2 = (int) i;
        if (i == i2) {
            return i2;
        }
        wx6.m(wx6Var, "Failed to parse int for input '" + i + '\'', 0, 6);
        throw null;
    }

    public final int e(xqa xqaVar, int i) {
        xqaVar.getClass();
        return d();
    }

    public final long f() {
        return ((wx6) this.d).i();
    }

    @Override // hs9
    public final void g(is9 is9Var) {
        q();
    }

    public final long h(xqa xqaVar, int i) {
        xqaVar.getClass();
        return f();
    }

    public final boolean i() {
        boolean z;
        wx6 wx6Var = (wx6) this.d;
        int u = wx6Var.u(wx6Var.y());
        String str = (String) wx6Var.f;
        int length = str.length() - u;
        if (length >= 4 && u != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(u + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || mxf.a(str.charAt(u + 4)) != 0) {
                    wx6Var.b = u + 4;
                    z = true;
                }
            }
        }
        z = false;
        return !z;
    }

    public final Object j(xqa xqaVar, int i, aa6 aa6Var, Object obj) {
        xqaVar.getClass();
        aa6Var.getClass();
        if (aa6Var.d().c() || i()) {
            return l(aa6Var);
        }
        return null;
    }

    public final Object k(xqa xqaVar, int i, aa6 aa6Var, Object obj) {
        jr jrVar = (jr) ((wx6) this.d).c;
        xqaVar.getClass();
        aa6Var.getClass();
        boolean z = ((taf) this.c) == taf.e && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) jrVar.d;
            int i2 = jrVar.b;
            if (iArr[i2] == -2) {
                ((Object[]) jrVar.c)[i2] = yhg.b;
            }
        }
        Object l = l(aa6Var);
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

    public final Object l(aa6 aa6Var) {
        aa6Var.getClass();
        try {
            return aa6Var.c(this);
        } catch (au7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (wwb.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            throw new au7(e2.a, e2.getMessage() + " at path: " + ((jr) ((wx6) this.d).c).n(), e2);
        }
    }

    public final String m() {
        return ((wx6) this.d).j();
    }

    public final String n(xqa xqaVar, int i) {
        xqaVar.getClass();
        return m();
    }

    public final void o(xqa xqaVar) {
        wx6 wx6Var = (wx6) this.d;
        xqaVar.getClass();
        if (wx6Var.z()) {
            ezg.a(wx6Var, "");
            throw null;
        }
        wx6Var.h(((taf) this.c).b);
        jr jrVar = (jr) wx6Var.c;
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
        big bigVar = (big) this.b;
        String str = (String) this.c;
        int i = this.a;
        SharedPreferences sharedPreferences = (SharedPreferences) this.d;
        Bundle bundle = (Bundle) obj;
        psa psaVar = bigVar.a;
        g4h.h(psaVar);
        wpf wpfVar = bigVar.b;
        if (i != 3) {
            if (i == 2) {
                i = 2;
            }
            if (i != 1 || i == 2) {
                y3h y3hVar = new y3h(sharedPreferences, bigVar, bigVar.c, bundle, str);
                psaVar.a(new tee((Object) y3hVar, (byte) 14));
                if (wpfVar == null) {
                    syg sygVar = new syg(y3hVar, (byte) 0);
                    wpf.i.b("register callback = %s", sygVar);
                    g4h.e("Must be called from the main thread.");
                    wpfVar.b.add(sygVar);
                    return;
                }
                return;
            }
            return;
        }
        jq2 jq2Var = new jq2(bigVar, bigVar.c, str);
        psaVar.a(new tgf(jq2Var, (byte) 8));
        if (wpfVar != null) {
            syg sygVar2 = new syg(jq2Var, (byte) 1);
            wpf.i.b("register callback = %s", sygVar2);
            g4h.e("Must be called from the main thread.");
            wpfVar.b.add(sygVar2);
        }
        if (i != 1) {
        }
        y3h y3hVar2 = new y3h(sharedPreferences, bigVar, bigVar.c, bundle, str);
        psaVar.a(new tee((Object) y3hVar2, (byte) 14));
        if (wpfVar == null) {
        }
    }

    public final Looper p() {
        Looper looper;
        synchronized (this.b) {
            looper = (Looper) this.c;
            if (looper == null) {
                i4h.q(this.a == 0 && ((HandlerThread) this.d) == null);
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
        Iterator it = ((is9) this.d).iterator();
        while (it.hasNext()) {
            yj6 yj6Var = (yj6) it.next();
            fArr[((Integer) yj6Var.a).intValue()] = yj6Var.c();
        }
        ((ro1) this.c).run();
    }

    public final void r() {
        HandlerThread handlerThread;
        synchronized (this.b) {
            i4h.q(this.a > 0);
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
        int b = e1g.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((is9) this.d).c(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(wmh wmhVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(wmhVar.toString()));
        }
        if (!((ejh) this.d).a(wmhVar)) {
            ejh ejhVar = new ejh(this);
            this.d = ejhVar;
            ejhVar.a(wmhVar);
        }
        return wmhVar.b.getTask();
    }

    public bsh(j96 j96Var, taf tafVar, wx6 wx6Var, xqa xqaVar) {
        xqaVar.getClass();
        this.b = j96Var;
        this.c = tafVar;
        this.d = wx6Var;
        this.a = -1;
    }

    public bsh(Context context) {
        this.b = context;
        this.a = -1;
    }
}
