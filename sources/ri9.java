// default package

import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ri9 {
    public static final zk6 k = new zk6("RemoteMediaClient", null);
    public final iod c;
    public final ym9 d;
    public final d07 e;
    public iud f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final xh9 b = new xh9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = iod.v;
    }

    public ri9(iod iodVar) {
        ym9 ym9Var = new ym9(this);
        this.d = ym9Var;
        this.c = iodVar;
        iodVar.h = new o89((Object) this, (byte) 27);
        iodVar.c = ym9Var;
        this.e = new d07(this);
    }

    public static xbb t() {
        xbb xbbVar = new xbb(null, (byte) 1);
        xbbVar.a(new fsd(new Status(17, null, null, null), (byte) 0));
        return xbbVar;
    }

    public static final void x(wsd wsdVar) {
        try {
            wsdVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            wsdVar.a(new fsd(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            z6f.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            z6f.e("Must be called from the main thread.");
            k67 e = e();
            i = e != null ? e.f : 0;
        }
        return i;
    }

    public final g07 c() {
        z6f.e("Must be called from the main thread.");
        k67 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.O.get(e.x);
        if (num == null) {
            return null;
        }
        return (g07) e.H.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            z6f.e("Must be called from the main thread.");
            k67 k67Var = this.c.f;
            mediaInfo = k67Var == null ? null : k67Var.a;
        }
        return mediaInfo;
    }

    public final k67 e() {
        k67 k67Var;
        synchronized (this.a) {
            z6f.e("Must be called from the main thread.");
            k67Var = this.c.f;
        }
        return k67Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            z6f.e("Must be called from the main thread.");
            k67 e = e();
            i = e != null ? e.e : 1;
        }
        return i;
    }

    public final long g() {
        long j;
        synchronized (this.a) {
            z6f.e("Must be called from the main thread.");
            k67 k67Var = this.c.f;
            MediaInfo mediaInfo = k67Var == null ? null : k67Var.a;
            j = mediaInfo != null ? mediaInfo.e : 0L;
        }
        return j;
    }

    public final boolean h() {
        z6f.e("Must be called from the main thread.");
        if (i()) {
            return true;
        }
        z6f.e("Must be called from the main thread.");
        k67 e = e();
        return (e != null && e.e == 5) || m() || l() || k();
    }

    public final boolean i() {
        z6f.e("Must be called from the main thread.");
        k67 e = e();
        return e != null && e.e == 4;
    }

    public final boolean j() {
        z6f.e("Must be called from the main thread.");
        MediaInfo d = d();
        return d != null && d.b == 2;
    }

    public final boolean k() {
        z6f.e("Must be called from the main thread.");
        k67 e = e();
        return (e == null || e.x == 0) ? false : true;
    }

    public final boolean l() {
        z6f.e("Must be called from the main thread.");
        k67 e = e();
        if (e == null) {
            return false;
        }
        if (e.e != 3) {
            return j() && b() == 2;
        }
        return true;
    }

    public final boolean m() {
        z6f.e("Must be called from the main thread.");
        k67 e = e();
        return e != null && e.e == 2;
    }

    public final boolean n() {
        z6f.e("Must be called from the main thread.");
        k67 e = e();
        return e != null && e.I;
    }

    public final void o(String str) {
        char c;
        int i;
        k67 k67Var;
        int[] j;
        iod iodVar = this.c;
        epd epdVar = iodVar.o;
        epd epdVar2 = iodVar.n;
        epd epdVar3 = iodVar.j;
        List list = iodVar.d;
        zk6 zk6Var = iodVar.a;
        zk6Var.b("message received: %s", str);
        String str2 = zk6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(TeXSymbolParser.TYPE_ATTR);
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            epdVar3.b(optLong, 2101, iod.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            iodVar.s.b(optLong, 0, null);
                            iodVar.e("QUEUE_ITEMS", jSONObject);
                            if (iodVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                g07[] g07VarArr = new g07[jSONArray.length()];
                                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                    g07VarArr[i2] = new ul4(jSONArray.getJSONObject(i2)).m();
                                }
                                Iterator it = ((ri9) iodVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((qi9) it.next()).k(g07VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, zk6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                ((epd) it2.next()).b(optLong, 2001, iod.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            epdVar3.b(optLong, 2100, iod.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                ((epd) it3.next()).b(optLong, 2100, iod.c(jSONObject));
                            }
                            if (iodVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it4 = ((ri9) iodVar.h.b).i.iterator();
                                while (it4.hasNext()) {
                                    ((qi9) it4.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            iodVar.t.b(optLong, 0, null);
                            iodVar.e("QUEUE_CHANGE", jSONObject);
                            if (iodVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = iod.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it5 = ((ri9) iodVar.h.b).i.iterator();
                                                while (it5.hasNext()) {
                                                    ((qi9) it5.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it6 = ((ri9) iodVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((qi9) it6.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = iod.j(jSONObject.getJSONArray("itemIds"));
                                                z6f.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray == null) {
                                                    Iterator it7 = ((ri9) iodVar.h.b).i.iterator();
                                                    while (it7.hasNext()) {
                                                        ((qi9) it7.next()).i(j3);
                                                    }
                                                    return;
                                                }
                                                ArrayList c2 = ef1.c(j3);
                                                int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                int[] j4 = iod.j(optJSONArray);
                                                z6f.h(j4);
                                                ArrayList c3 = ef1.c(j4);
                                                Iterator it8 = ((ri9) iodVar.h.b).i.iterator();
                                                while (it8.hasNext()) {
                                                    ((qi9) it8.next()).m(c2, c3, optInt2);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it9 = ((ri9) iodVar.h.b).i.iterator();
                                                while (it9.hasNext()) {
                                                    ((qi9) it9.next()).n(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        default:
                                            return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 431600379:
                        if (string.equals("INVALID_PLAYER_STATE")) {
                            Log.w(str2, zk6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            Iterator it10 = list.iterator();
                            while (it10.hasNext()) {
                                ((epd) it10.next()).b(optLong, 2100, iod.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = epdVar3.c(optLong);
                                int i3 = ((!epdVar2.d() || epdVar2.c(optLong)) && (!epdVar.d() || epdVar.c(optLong))) ? 0 : 1;
                                if (c4 || (k67Var = iodVar.f) == null) {
                                    k67 k67Var2 = new k67(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    k67Var2.b(jSONObject2, 0);
                                    iodVar.f = k67Var2;
                                    iodVar.e = SystemClock.elapsedRealtime();
                                    i = ov7.K1;
                                } else {
                                    i = k67Var.b(jSONObject2, i3);
                                }
                                if ((i & 1) != 0) {
                                    iodVar.e = SystemClock.elapsedRealtime();
                                    iodVar.i = -1;
                                    iodVar.i();
                                }
                                if ((i & 2) != 0) {
                                    iodVar.e = SystemClock.elapsedRealtime();
                                    iodVar.i();
                                }
                                if ((i & 128) != 0) {
                                    iodVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i & 4) != 0) {
                                    iodVar.f();
                                }
                                if ((i & 8) != 0) {
                                    iodVar.h();
                                }
                                if ((i & 16) != 0) {
                                    iodVar.g();
                                }
                                if ((i & 32) != 0) {
                                    iodVar.e = SystemClock.elapsedRealtime();
                                    o89 o89Var = iodVar.h;
                                    if (o89Var != null) {
                                        ri9 ri9Var = (ri9) o89Var.b;
                                        Iterator it11 = ri9Var.h.iterator();
                                        if (it11.hasNext()) {
                                            throw a37.l(it11);
                                        }
                                        Iterator it12 = ri9Var.i.iterator();
                                        while (it12.hasNext()) {
                                            ((qi9) it12.next()).a();
                                        }
                                    }
                                }
                                if ((i & 64) != 0) {
                                    iodVar.e = SystemClock.elapsedRealtime();
                                    iodVar.i();
                                }
                            } else {
                                iodVar.f = null;
                                iodVar.i();
                                iodVar.f();
                                iodVar.h();
                                iodVar.g();
                            }
                            Iterator it13 = list.iterator();
                            while (it13.hasNext()) {
                                ((epd) it13.next()).b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            iodVar.r.b(optLong, 0, null);
                            iodVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (iodVar.h == null || (j = iod.j(jSONObject.getJSONArray("itemIds"))) == null) {
                                return;
                            }
                            Iterator it14 = ((ri9) iodVar.h.b).i.iterator();
                            while (it14.hasNext()) {
                                ((qi9) it14.next()).i(j);
                            }
                            return;
                        }
                        return;
                    default:
                        return;
                }
            } catch (JSONException e) {
                e = e;
                Object[] objArr = new Object[2];
                objArr[0] = e.getMessage();
                objArr[c] = str;
                Log.w(str2, zk6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(qi9 qi9Var) {
        z6f.e("Must be called from the main thread.");
        if (qi9Var != null) {
            this.i.add(qi9Var);
        }
    }

    public final BasePendingResult q(s27 s27Var) {
        z6f.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        yod yodVar = new yod(this, s27Var, (byte) 2);
        x(yodVar);
        return yodVar;
    }

    public final void r() {
        z6f.e("Must be called from the main thread.");
        int f = f();
        if (f == 4 || f == 2) {
            z6f.e("Must be called from the main thread.");
            if (w()) {
                x(new hld(this, (byte) 5));
                return;
            } else {
                t();
                return;
            }
        }
        z6f.e("Must be called from the main thread.");
        if (w()) {
            x(new hld(this, (byte) 6));
        } else {
            t();
        }
    }

    public final int s() {
        g07 c;
        if (d() != null && h()) {
            if (i()) {
                return 6;
            }
            if (m()) {
                return 3;
            }
            if (l()) {
                return 2;
            }
            if (k() && (c = c()) != null && c.a != null) {
                return 6;
            }
        }
        return 0;
    }

    public final void u() {
        iud iudVar = this.f;
        if (iudVar == null) {
            return;
        }
        z6f.e("Must be called from the main thread.");
        String str = this.c.b;
        ef1.b(str);
        synchronized (iudVar.D) {
            iudVar.D.put(str, this);
        }
        qtb b = rtb.b();
        b.a = new ird(iudVar, str, this);
        b.d = (char) 8413;
        iudVar.e(1, b.a());
        z6f.e("Must be called from the main thread.");
        if (w()) {
            x(new hld(this, (byte) 0));
        } else {
            t();
        }
    }

    public final void v(iud iudVar) {
        ri9 ri9Var;
        iud iudVar2 = this.f;
        if (iudVar2 != iudVar) {
            if (iudVar2 != null) {
                this.c.m();
                this.e.b();
                z6f.e("Must be called from the main thread.");
                String str = this.c.b;
                if (TextUtils.isEmpty(str)) {
                    ei6.j("Channel namespace cannot be null or empty");
                    return;
                }
                synchronized (iudVar2.D) {
                    ri9Var = (ri9) iudVar2.D.remove(str);
                }
                qtb b = rtb.b();
                b.a = new ird(iudVar2, ri9Var, str);
                b.d = (char) 8414;
                iudVar2.e(1, b.a());
                this.d.b = null;
                this.b.removeCallbacksAndMessages(null);
            }
            this.f = iudVar;
            if (iudVar != null) {
                this.d.b = iudVar;
            }
        }
    }

    public final boolean w() {
        return this.f != null;
    }
}
