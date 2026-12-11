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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ph9 {
    public static final dk6 k = new dk6("RemoteMediaClient", null);
    public final qmd c;
    public final op9 d;
    public final iz6 e;
    public rsd f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final vg9 b = new vg9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = qmd.v;
    }

    public ph9(qmd qmdVar) {
        op9 op9Var = new op9(this);
        this.d = op9Var;
        this.c = qmdVar;
        qmdVar.h = new r6d((Object) this, (byte) 6);
        qmdVar.c = op9Var;
        this.e = new iz6(this);
    }

    public static kab t() {
        kab kabVar = new kab(null, (byte) 1);
        kabVar.a(new nqd(new Status(17, null, null, null), (byte) 0));
        return kabVar;
    }

    public static final void x(erd erdVar) {
        try {
            erdVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            erdVar.a(new nqd(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            f5f.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            f5f.e("Must be called from the main thread.");
            p57 e = e();
            i = e != null ? e.f : 0;
        }
        return i;
    }

    public final lz6 c() {
        f5f.e("Must be called from the main thread.");
        p57 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.O.get(e.x);
        if (num == null) {
            return null;
        }
        return (lz6) e.H.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            f5f.e("Must be called from the main thread.");
            p57 p57Var = this.c.f;
            mediaInfo = p57Var == null ? null : p57Var.a;
        }
        return mediaInfo;
    }

    public final p57 e() {
        p57 p57Var;
        synchronized (this.a) {
            f5f.e("Must be called from the main thread.");
            p57Var = this.c.f;
        }
        return p57Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            f5f.e("Must be called from the main thread.");
            p57 e = e();
            i = e != null ? e.e : 1;
        }
        return i;
    }

    public final long g() {
        long j;
        synchronized (this.a) {
            f5f.e("Must be called from the main thread.");
            p57 p57Var = this.c.f;
            MediaInfo mediaInfo = p57Var == null ? null : p57Var.a;
            j = mediaInfo != null ? mediaInfo.e : 0L;
        }
        return j;
    }

    public final boolean h() {
        f5f.e("Must be called from the main thread.");
        if (i()) {
            return true;
        }
        f5f.e("Must be called from the main thread.");
        p57 e = e();
        return (e != null && e.e == 5) || m() || l() || k();
    }

    public final boolean i() {
        f5f.e("Must be called from the main thread.");
        p57 e = e();
        return e != null && e.e == 4;
    }

    public final boolean j() {
        f5f.e("Must be called from the main thread.");
        MediaInfo d = d();
        return d != null && d.b == 2;
    }

    public final boolean k() {
        f5f.e("Must be called from the main thread.");
        p57 e = e();
        return (e == null || e.x == 0) ? false : true;
    }

    public final boolean l() {
        f5f.e("Must be called from the main thread.");
        p57 e = e();
        if (e == null) {
            return false;
        }
        if (e.e != 3) {
            return j() && b() == 2;
        }
        return true;
    }

    public final boolean m() {
        f5f.e("Must be called from the main thread.");
        p57 e = e();
        return e != null && e.e == 2;
    }

    public final boolean n() {
        f5f.e("Must be called from the main thread.");
        p57 e = e();
        return e != null && e.I;
    }

    public final void o(String str) {
        char c;
        int i;
        p57 p57Var;
        int[] j;
        qmd qmdVar = this.c;
        mnd mndVar = qmdVar.o;
        mnd mndVar2 = qmdVar.n;
        mnd mndVar3 = qmdVar.j;
        List list = qmdVar.d;
        dk6 dk6Var = qmdVar.a;
        dk6Var.b("message received: %s", str);
        String str2 = dk6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(TeXSymbolParser.TYPE_ATTR);
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            mndVar3.b(optLong, 2101, qmd.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            qmdVar.s.b(optLong, 0, null);
                            qmdVar.e("QUEUE_ITEMS", jSONObject);
                            if (qmdVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                lz6[] lz6VarArr = new lz6[jSONArray.length()];
                                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                    lz6VarArr[i2] = new dd3(jSONArray.getJSONObject(i2)).h();
                                }
                                Iterator it = ((ph9) qmdVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((oh9) it.next()).k(lz6VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, dk6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                ((mnd) it2.next()).b(optLong, 2001, qmd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            mndVar3.b(optLong, 2100, qmd.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                ((mnd) it3.next()).b(optLong, 2100, qmd.c(jSONObject));
                            }
                            if (qmdVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it4 = ((ph9) qmdVar.h.b).i.iterator();
                                while (it4.hasNext()) {
                                    ((oh9) it4.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            qmdVar.t.b(optLong, 0, null);
                            qmdVar.e("QUEUE_CHANGE", jSONObject);
                            if (qmdVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = qmd.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it5 = ((ph9) qmdVar.h.b).i.iterator();
                                                while (it5.hasNext()) {
                                                    ((oh9) it5.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it6 = ((ph9) qmdVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((oh9) it6.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = qmd.j(jSONObject.getJSONArray("itemIds"));
                                                f5f.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray == null) {
                                                    Iterator it7 = ((ph9) qmdVar.h.b).i.iterator();
                                                    while (it7.hasNext()) {
                                                        ((oh9) it7.next()).i(j3);
                                                    }
                                                    return;
                                                }
                                                ArrayList c2 = af1.c(j3);
                                                int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                int[] j4 = qmd.j(optJSONArray);
                                                f5f.h(j4);
                                                ArrayList c3 = af1.c(j4);
                                                Iterator it8 = ((ph9) qmdVar.h.b).i.iterator();
                                                while (it8.hasNext()) {
                                                    ((oh9) it8.next()).m(c2, c3, optInt2);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it9 = ((ph9) qmdVar.h.b).i.iterator();
                                                while (it9.hasNext()) {
                                                    ((oh9) it9.next()).n(j2);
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
                            Log.w(str2, dk6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            Iterator it10 = list.iterator();
                            while (it10.hasNext()) {
                                ((mnd) it10.next()).b(optLong, 2100, qmd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = mndVar3.c(optLong);
                                int i3 = ((!mndVar2.d() || mndVar2.c(optLong)) && (!mndVar.d() || mndVar.c(optLong))) ? 0 : 1;
                                if (c4 || (p57Var = qmdVar.f) == null) {
                                    p57 p57Var2 = new p57(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    p57Var2.b(jSONObject2, 0);
                                    qmdVar.f = p57Var2;
                                    qmdVar.e = SystemClock.elapsedRealtime();
                                    i = ru7.K1;
                                } else {
                                    i = p57Var.b(jSONObject2, i3);
                                }
                                if ((i & 1) != 0) {
                                    qmdVar.e = SystemClock.elapsedRealtime();
                                    qmdVar.i = -1;
                                    qmdVar.i();
                                }
                                if ((i & 2) != 0) {
                                    qmdVar.e = SystemClock.elapsedRealtime();
                                    qmdVar.i();
                                }
                                if ((i & 128) != 0) {
                                    qmdVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i & 4) != 0) {
                                    qmdVar.f();
                                }
                                if ((i & 8) != 0) {
                                    qmdVar.h();
                                }
                                if ((i & 16) != 0) {
                                    qmdVar.g();
                                }
                                if ((i & 32) != 0) {
                                    qmdVar.e = SystemClock.elapsedRealtime();
                                    r6d r6dVar = qmdVar.h;
                                    if (r6dVar != null) {
                                        ph9 ph9Var = (ph9) r6dVar.b;
                                        Iterator it11 = ph9Var.h.iterator();
                                        if (it11.hasNext()) {
                                            throw xz6.l(it11);
                                        }
                                        Iterator it12 = ph9Var.i.iterator();
                                        while (it12.hasNext()) {
                                            ((oh9) it12.next()).a();
                                        }
                                    }
                                }
                                if ((i & 64) != 0) {
                                    qmdVar.e = SystemClock.elapsedRealtime();
                                    qmdVar.i();
                                }
                            } else {
                                qmdVar.f = null;
                                qmdVar.i();
                                qmdVar.f();
                                qmdVar.h();
                                qmdVar.g();
                            }
                            Iterator it13 = list.iterator();
                            while (it13.hasNext()) {
                                ((mnd) it13.next()).b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            qmdVar.r.b(optLong, 0, null);
                            qmdVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (qmdVar.h == null || (j = qmd.j(jSONObject.getJSONArray("itemIds"))) == null) {
                                return;
                            }
                            Iterator it14 = ((ph9) qmdVar.h.b).i.iterator();
                            while (it14.hasNext()) {
                                ((oh9) it14.next()).i(j);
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
                Log.w(str2, dk6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(oh9 oh9Var) {
        f5f.e("Must be called from the main thread.");
        if (oh9Var != null) {
            this.i.add(oh9Var);
        }
    }

    public final BasePendingResult q(y17 y17Var) {
        f5f.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        gnd gndVar = new gnd(this, y17Var, (byte) 2);
        x(gndVar);
        return gndVar;
    }

    public final void r() {
        f5f.e("Must be called from the main thread.");
        int f = f();
        if (f == 4 || f == 2) {
            f5f.e("Must be called from the main thread.");
            if (w()) {
                x(new njd(this, (byte) 5));
                return;
            } else {
                t();
                return;
            }
        }
        f5f.e("Must be called from the main thread.");
        if (w()) {
            x(new njd(this, (byte) 6));
        } else {
            t();
        }
    }

    public final int s() {
        lz6 c;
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
        rsd rsdVar = this.f;
        if (rsdVar == null) {
            return;
        }
        f5f.e("Must be called from the main thread.");
        String str = this.c.b;
        af1.b(str);
        synchronized (rsdVar.D) {
            rsdVar.D.put(str, this);
        }
        esb b = fsb.b();
        b.a = new qpd(rsdVar, str, this);
        b.d = (char) 8413;
        rsdVar.e(1, b.a());
        f5f.e("Must be called from the main thread.");
        if (w()) {
            x(new njd(this, (byte) 0));
        } else {
            t();
        }
    }

    public final void v(rsd rsdVar) {
        ph9 ph9Var;
        rsd rsdVar2 = this.f;
        if (rsdVar2 != rsdVar) {
            if (rsdVar2 != null) {
                this.c.m();
                this.e.b();
                f5f.e("Must be called from the main thread.");
                String str = this.c.b;
                if (TextUtils.isEmpty(str)) {
                    ih6.i("Channel namespace cannot be null or empty");
                    return;
                }
                synchronized (rsdVar2.D) {
                    ph9Var = (ph9) rsdVar2.D.remove(str);
                }
                esb b = fsb.b();
                b.a = new qpd(rsdVar2, ph9Var, str);
                b.d = (char) 8414;
                rsdVar2.e(1, b.a());
                this.d.b = null;
                this.b.removeCallbacksAndMessages(null);
            }
            this.f = rsdVar;
            if (rsdVar != null) {
                this.d.b = rsdVar;
            }
        }
    }

    public final boolean w() {
        return this.f != null;
    }
}
