// default package

import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gq9 {
    public static final jr6 k = new jr6("RemoteMediaClient", null);
    public final kjf c;
    public final ymf d;
    public final k57 e;
    public jpf f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final mp9 b = new mp9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = kjf.v;
    }

    public gq9(kjf kjfVar) {
        ymf ymfVar = new ymf(this);
        this.d = ymfVar;
        this.c = kjfVar;
        kjfVar.h = new h8a((Object) this, (byte) 22);
        kjfVar.c = ymfVar;
        k57 k57Var = new k57();
        k57Var.m = DesugarCollections.synchronizedSet(new HashSet());
        k57Var.b = new jr6("MediaQueue", null);
        k57Var.c = this;
        k57Var.d = new ArrayList();
        k57Var.e = new SparseIntArray();
        k57Var.g = new ArrayList();
        k57Var.h = new ArrayDeque(20);
        k57Var.i = new mp9(Looper.getMainLooper(), (byte) 3);
        k57Var.j = new t34(k57Var, (byte) 4);
        p(new flh(k57Var, (byte) 1));
        k57Var.f = new glh(k57Var);
        k57Var.a = k57Var.e();
        k57Var.d();
        this.e = k57Var;
    }

    public static okb t() {
        okb okbVar = new okb(null, (byte) 1);
        okbVar.a(new gnf(new Status(17, null, null, null), (byte) 0));
        return okbVar;
    }

    public static final void x(xnf xnfVar) {
        try {
            xnfVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            xnfVar.a(new gnf(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            t2h.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            t2h.e("Must be called from the main thread.");
            xc7 e = e();
            i = e != null ? e.f : 0;
        }
        return i;
    }

    public final u67 c() {
        t2h.e("Must be called from the main thread.");
        xc7 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.R.get(e.x);
        if (num == null) {
            return null;
        }
        return (u67) e.K.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            t2h.e("Must be called from the main thread.");
            xc7 xc7Var = this.c.f;
            mediaInfo = xc7Var == null ? null : xc7Var.a;
        }
        return mediaInfo;
    }

    public final xc7 e() {
        xc7 xc7Var;
        synchronized (this.a) {
            t2h.e("Must be called from the main thread.");
            xc7Var = this.c.f;
        }
        return xc7Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            t2h.e("Must be called from the main thread.");
            xc7 e = e();
            i = e != null ? e.e : 1;
        }
        return i;
    }

    public final long g() {
        long j;
        synchronized (this.a) {
            t2h.e("Must be called from the main thread.");
            xc7 xc7Var = this.c.f;
            MediaInfo mediaInfo = xc7Var == null ? null : xc7Var.a;
            j = mediaInfo != null ? mediaInfo.e : 0L;
        }
        return j;
    }

    public final boolean h() {
        t2h.e("Must be called from the main thread.");
        if (i()) {
            return true;
        }
        t2h.e("Must be called from the main thread.");
        xc7 e = e();
        return (e != null && e.e == 5) || m() || l() || k();
    }

    public final boolean i() {
        t2h.e("Must be called from the main thread.");
        xc7 e = e();
        return e != null && e.e == 4;
    }

    public final boolean j() {
        t2h.e("Must be called from the main thread.");
        MediaInfo d = d();
        return d != null && d.b == 2;
    }

    public final boolean k() {
        t2h.e("Must be called from the main thread.");
        xc7 e = e();
        return (e == null || e.x == 0) ? false : true;
    }

    public final boolean l() {
        t2h.e("Must be called from the main thread.");
        xc7 e = e();
        if (e == null) {
            return false;
        }
        if (e.e != 3) {
            return j() && b() == 2;
        }
        return true;
    }

    public final boolean m() {
        t2h.e("Must be called from the main thread.");
        xc7 e = e();
        return e != null && e.e == 2;
    }

    public final boolean n() {
        t2h.e("Must be called from the main thread.");
        xc7 e = e();
        return e != null && e.L;
    }

    public final void o(String str) {
        char c;
        int i;
        xc7 xc7Var;
        int[] j;
        kjf kjfVar = this.c;
        gkf gkfVar = kjfVar.o;
        gkf gkfVar2 = kjfVar.n;
        gkf gkfVar3 = kjfVar.j;
        List list = kjfVar.d;
        jr6 jr6Var = kjfVar.a;
        jr6Var.b("message received: %s", str);
        String str2 = jr6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(TeXSymbolParser.TYPE_ATTR);
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            gkfVar3.b(optLong, 2101, kjf.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            kjfVar.s.b(optLong, 0, null);
                            kjfVar.e("QUEUE_ITEMS", jSONObject);
                            if (kjfVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                u67[] u67VarArr = new u67[jSONArray.length()];
                                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                    u67VarArr[i2] = new yo4(jSONArray.getJSONObject(i2)).C();
                                }
                                Iterator it = ((gq9) kjfVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((fq9) it.next()).k(u67VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, jr6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                ((gkf) it2.next()).b(optLong, 2001, kjf.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            gkfVar3.b(optLong, 2100, kjf.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                ((gkf) it3.next()).b(optLong, 2100, kjf.c(jSONObject));
                            }
                            if (kjfVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it4 = ((gq9) kjfVar.h.b).i.iterator();
                                while (it4.hasNext()) {
                                    ((fq9) it4.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            kjfVar.t.b(optLong, 0, null);
                            kjfVar.e("QUEUE_CHANGE", jSONObject);
                            if (kjfVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = kjf.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it5 = ((gq9) kjfVar.h.b).i.iterator();
                                                while (it5.hasNext()) {
                                                    ((fq9) it5.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it6 = ((gq9) kjfVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((fq9) it6.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = kjf.j(jSONObject.getJSONArray("itemIds"));
                                                t2h.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray == null) {
                                                    Iterator it7 = ((gq9) kjfVar.h.b).i.iterator();
                                                    while (it7.hasNext()) {
                                                        ((fq9) it7.next()).i(j3);
                                                    }
                                                    return;
                                                }
                                                ArrayList c2 = og1.c(j3);
                                                int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                int[] j4 = kjf.j(optJSONArray);
                                                t2h.h(j4);
                                                ArrayList c3 = og1.c(j4);
                                                Iterator it8 = ((gq9) kjfVar.h.b).i.iterator();
                                                while (it8.hasNext()) {
                                                    ((fq9) it8.next()).m(c2, c3, optInt2);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it9 = ((gq9) kjfVar.h.b).i.iterator();
                                                while (it9.hasNext()) {
                                                    ((fq9) it9.next()).n(j2);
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
                            Log.w(str2, jr6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            Iterator it10 = list.iterator();
                            while (it10.hasNext()) {
                                ((gkf) it10.next()).b(optLong, 2100, kjf.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = gkfVar3.c(optLong);
                                int i3 = ((!gkfVar2.d() || gkfVar2.c(optLong)) && (!gkfVar.d() || gkfVar.c(optLong))) ? 0 : 1;
                                if (c4 || (xc7Var = kjfVar.f) == null) {
                                    xc7 xc7Var2 = new xc7(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    xc7Var2.b(jSONObject2, 0);
                                    kjfVar.f = xc7Var2;
                                    kjfVar.e = SystemClock.elapsedRealtime();
                                    i = q28.K1;
                                } else {
                                    i = xc7Var.b(jSONObject2, i3);
                                }
                                if ((i & 1) != 0) {
                                    kjfVar.e = SystemClock.elapsedRealtime();
                                    kjfVar.i = -1;
                                    kjfVar.i();
                                }
                                if ((i & 2) != 0) {
                                    kjfVar.e = SystemClock.elapsedRealtime();
                                    kjfVar.i();
                                }
                                if ((i & 128) != 0) {
                                    kjfVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i & 4) != 0) {
                                    kjfVar.f();
                                }
                                if ((i & 8) != 0) {
                                    kjfVar.h();
                                }
                                if ((i & 16) != 0) {
                                    kjfVar.g();
                                }
                                if ((i & 32) != 0) {
                                    kjfVar.e = SystemClock.elapsedRealtime();
                                    h8a h8aVar = kjfVar.h;
                                    if (h8aVar != null) {
                                        gq9 gq9Var = (gq9) h8aVar.b;
                                        Iterator it11 = gq9Var.h.iterator();
                                        if (it11.hasNext()) {
                                            throw cz6.k(it11);
                                        }
                                        Iterator it12 = gq9Var.i.iterator();
                                        while (it12.hasNext()) {
                                            ((fq9) it12.next()).a();
                                        }
                                    }
                                }
                                if ((i & 64) != 0) {
                                    kjfVar.e = SystemClock.elapsedRealtime();
                                    kjfVar.i();
                                }
                            } else {
                                kjfVar.f = null;
                                kjfVar.i();
                                kjfVar.f();
                                kjfVar.h();
                                kjfVar.g();
                            }
                            Iterator it13 = list.iterator();
                            while (it13.hasNext()) {
                                ((gkf) it13.next()).b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            kjfVar.r.b(optLong, 0, null);
                            kjfVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (kjfVar.h == null || (j = kjf.j(jSONObject.getJSONArray("itemIds"))) == null) {
                                return;
                            }
                            Iterator it14 = ((gq9) kjfVar.h.b).i.iterator();
                            while (it14.hasNext()) {
                                ((fq9) it14.next()).i(j);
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
                Log.w(str2, jr6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(fq9 fq9Var) {
        t2h.e("Must be called from the main thread.");
        if (fq9Var != null) {
            this.i.add(fq9Var);
        }
    }

    public final BasePendingResult q(g97 g97Var) {
        t2h.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        akf akfVar = new akf(this, g97Var, (byte) 2);
        x(akfVar);
        return akfVar;
    }

    public final void r() {
        t2h.e("Must be called from the main thread.");
        int f = f();
        if (f == 4 || f == 2) {
            t2h.e("Must be called from the main thread.");
            if (w()) {
                x(new ngf(this, (byte) 5));
                return;
            } else {
                t();
                return;
            }
        }
        t2h.e("Must be called from the main thread.");
        if (w()) {
            x(new ngf(this, (byte) 6));
        } else {
            t();
        }
    }

    public final int s() {
        u67 c;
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
        jpf jpfVar = this.f;
        if (jpfVar == null) {
            return;
        }
        t2h.e("Must be called from the main thread.");
        String str = this.c.b;
        og1.b(str);
        synchronized (jpfVar.D) {
            jpfVar.D.put(str, this);
        }
        bmd b = cmd.b();
        b.a = new jmf(jpfVar, str, this);
        b.d = (char) 8413;
        jpfVar.e(1, b.a());
        t2h.e("Must be called from the main thread.");
        if (w()) {
            x(new ngf(this, (byte) 0));
        } else {
            t();
        }
    }

    public final void v(jpf jpfVar) {
        gq9 gq9Var;
        jpf jpfVar2 = this.f;
        if (jpfVar2 != jpfVar) {
            if (jpfVar2 != null) {
                this.c.m();
                this.e.c();
                t2h.e("Must be called from the main thread.");
                String str = this.c.b;
                if (TextUtils.isEmpty(str)) {
                    no6.j("Channel namespace cannot be null or empty");
                    return;
                }
                synchronized (jpfVar2.D) {
                    gq9Var = (gq9) jpfVar2.D.remove(str);
                }
                bmd b = cmd.b();
                b.a = new jmf(jpfVar2, gq9Var, str);
                b.d = (char) 8414;
                jpfVar2.e(1, b.a());
                this.d.b = null;
                this.b.removeCallbacksAndMessages(null);
            }
            this.f = jpfVar;
            if (jpfVar != null) {
                this.d.b = jpfVar;
            }
        }
    }

    public final boolean w() {
        return this.f != null;
    }
}
