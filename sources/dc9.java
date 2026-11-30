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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class dc9 {
    public static final mf6 k = new mf6("RemoteMediaClient", null);
    public final ogd c;
    public final uq9 d;
    public final fv6 e;
    public omd f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final jb9 b = new jb9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = ogd.v;
    }

    public dc9(ogd ogdVar) {
        uq9 uq9Var = new uq9(this);
        this.d = uq9Var;
        this.c = ogdVar;
        ogdVar.h = new r29((Object) this, (byte) 29);
        ogdVar.c = uq9Var;
        this.e = new fv6(this);
    }

    public static s4b t() {
        s4b s4bVar = new s4b(null, (byte) 1);
        s4bVar.a(new lkd(new Status(17, null, null, null), (byte) 0));
        return s4bVar;
    }

    public static final void x(cld cldVar) {
        try {
            cldVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            cldVar.a(new lkd(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            vye.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            vye.e("Must be called from the main thread.");
            n17 e = e();
            i = e != null ? e.f : 0;
        }
        return i;
    }

    public final iv6 c() {
        vye.e("Must be called from the main thread.");
        n17 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.O.get(e.x);
        if (num == null) {
            return null;
        }
        return (iv6) e.H.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            vye.e("Must be called from the main thread.");
            n17 n17Var = this.c.f;
            mediaInfo = n17Var == null ? null : n17Var.a;
        }
        return mediaInfo;
    }

    public final n17 e() {
        n17 n17Var;
        synchronized (this.a) {
            vye.e("Must be called from the main thread.");
            n17Var = this.c.f;
        }
        return n17Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            vye.e("Must be called from the main thread.");
            n17 e = e();
            i = e != null ? e.e : 1;
        }
        return i;
    }

    public final long g() {
        long j;
        synchronized (this.a) {
            vye.e("Must be called from the main thread.");
            n17 n17Var = this.c.f;
            MediaInfo mediaInfo = n17Var == null ? null : n17Var.a;
            j = mediaInfo != null ? mediaInfo.e : 0L;
        }
        return j;
    }

    public final boolean h() {
        vye.e("Must be called from the main thread.");
        if (i()) {
            return true;
        }
        vye.e("Must be called from the main thread.");
        n17 e = e();
        return (e != null && e.e == 5) || m() || l() || k();
    }

    public final boolean i() {
        vye.e("Must be called from the main thread.");
        n17 e = e();
        return e != null && e.e == 4;
    }

    public final boolean j() {
        vye.e("Must be called from the main thread.");
        MediaInfo d = d();
        return d != null && d.b == 2;
    }

    public final boolean k() {
        vye.e("Must be called from the main thread.");
        n17 e = e();
        return (e == null || e.x == 0) ? false : true;
    }

    public final boolean l() {
        vye.e("Must be called from the main thread.");
        n17 e = e();
        if (e == null) {
            return false;
        }
        if (e.e != 3) {
            return j() && b() == 2;
        }
        return true;
    }

    public final boolean m() {
        vye.e("Must be called from the main thread.");
        n17 e = e();
        return e != null && e.e == 2;
    }

    public final boolean n() {
        vye.e("Must be called from the main thread.");
        n17 e = e();
        return e != null && e.I;
    }

    public final void o(String str) {
        char c;
        int i;
        n17 n17Var;
        int[] j;
        ogd ogdVar = this.c;
        khd khdVar = ogdVar.o;
        khd khdVar2 = ogdVar.n;
        khd khdVar3 = ogdVar.j;
        List list = ogdVar.d;
        mf6 mf6Var = ogdVar.a;
        mf6Var.b("message received: %s", str);
        String str2 = mf6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(TeXSymbolParser.TYPE_ATTR);
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            khdVar3.b(optLong, 2101, ogd.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            ogdVar.s.b(optLong, 0, null);
                            ogdVar.e("QUEUE_ITEMS", jSONObject);
                            if (ogdVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                iv6[] iv6VarArr = new iv6[jSONArray.length()];
                                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                    iv6VarArr[i2] = new hk4(jSONArray.getJSONObject(i2)).v();
                                }
                                Iterator it = ((dc9) ogdVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((cc9) it.next()).k(iv6VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, mf6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                ((khd) it2.next()).b(optLong, 2001, ogd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            khdVar3.b(optLong, 2100, ogd.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                ((khd) it3.next()).b(optLong, 2100, ogd.c(jSONObject));
                            }
                            if (ogdVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it4 = ((dc9) ogdVar.h.b).i.iterator();
                                while (it4.hasNext()) {
                                    ((cc9) it4.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            ogdVar.t.b(optLong, 0, null);
                            ogdVar.e("QUEUE_CHANGE", jSONObject);
                            if (ogdVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = ogd.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it5 = ((dc9) ogdVar.h.b).i.iterator();
                                                while (it5.hasNext()) {
                                                    ((cc9) it5.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it6 = ((dc9) ogdVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((cc9) it6.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = ogd.j(jSONObject.getJSONArray("itemIds"));
                                                vye.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray == null) {
                                                    Iterator it7 = ((dc9) ogdVar.h.b).i.iterator();
                                                    while (it7.hasNext()) {
                                                        ((cc9) it7.next()).i(j3);
                                                    }
                                                    return;
                                                }
                                                ArrayList c2 = sd1.c(j3);
                                                int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                int[] j4 = ogd.j(optJSONArray);
                                                vye.h(j4);
                                                ArrayList c3 = sd1.c(j4);
                                                Iterator it8 = ((dc9) ogdVar.h.b).i.iterator();
                                                while (it8.hasNext()) {
                                                    ((cc9) it8.next()).m(c2, c3, optInt2);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it9 = ((dc9) ogdVar.h.b).i.iterator();
                                                while (it9.hasNext()) {
                                                    ((cc9) it9.next()).n(j2);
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
                            Log.w(str2, mf6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            Iterator it10 = list.iterator();
                            while (it10.hasNext()) {
                                ((khd) it10.next()).b(optLong, 2100, ogd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = khdVar3.c(optLong);
                                int i3 = ((!khdVar2.d() || khdVar2.c(optLong)) && (!khdVar.d() || khdVar.c(optLong))) ? 0 : 1;
                                if (c4 || (n17Var = ogdVar.f) == null) {
                                    n17 n17Var2 = new n17(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    n17Var2.b(jSONObject2, 0);
                                    ogdVar.f = n17Var2;
                                    ogdVar.e = SystemClock.elapsedRealtime();
                                    i = ep7.K1;
                                } else {
                                    i = n17Var.b(jSONObject2, i3);
                                }
                                if ((i & 1) != 0) {
                                    ogdVar.e = SystemClock.elapsedRealtime();
                                    ogdVar.i = -1;
                                    ogdVar.i();
                                }
                                if ((i & 2) != 0) {
                                    ogdVar.e = SystemClock.elapsedRealtime();
                                    ogdVar.i();
                                }
                                if ((i & 128) != 0) {
                                    ogdVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i & 4) != 0) {
                                    ogdVar.f();
                                }
                                if ((i & 8) != 0) {
                                    ogdVar.h();
                                }
                                if ((i & 16) != 0) {
                                    ogdVar.g();
                                }
                                if ((i & 32) != 0) {
                                    ogdVar.e = SystemClock.elapsedRealtime();
                                    r29 r29Var = ogdVar.h;
                                    if (r29Var != null) {
                                        dc9 dc9Var = (dc9) r29Var.b;
                                        Iterator it11 = dc9Var.h.iterator();
                                        if (it11.hasNext()) {
                                            throw uv6.l(it11);
                                        }
                                        Iterator it12 = dc9Var.i.iterator();
                                        while (it12.hasNext()) {
                                            ((cc9) it12.next()).a();
                                        }
                                    }
                                }
                                if ((i & 64) != 0) {
                                    ogdVar.e = SystemClock.elapsedRealtime();
                                    ogdVar.i();
                                }
                            } else {
                                ogdVar.f = null;
                                ogdVar.i();
                                ogdVar.f();
                                ogdVar.h();
                                ogdVar.g();
                            }
                            Iterator it13 = list.iterator();
                            while (it13.hasNext()) {
                                ((khd) it13.next()).b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            ogdVar.r.b(optLong, 0, null);
                            ogdVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (ogdVar.h == null || (j = ogd.j(jSONObject.getJSONArray("itemIds"))) == null) {
                                return;
                            }
                            Iterator it14 = ((dc9) ogdVar.h.b).i.iterator();
                            while (it14.hasNext()) {
                                ((cc9) it14.next()).i(j);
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
                Log.w(str2, mf6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(cc9 cc9Var) {
        vye.e("Must be called from the main thread.");
        if (cc9Var != null) {
            this.i.add(cc9Var);
        }
    }

    public final BasePendingResult q(wx6 wx6Var) {
        vye.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        ehd ehdVar = new ehd(this, wx6Var, (byte) 2);
        x(ehdVar);
        return ehdVar;
    }

    public final void r() {
        vye.e("Must be called from the main thread.");
        int f = f();
        if (f == 4 || f == 2) {
            vye.e("Must be called from the main thread.");
            if (w()) {
                x(new ndd(this, (byte) 5));
                return;
            } else {
                t();
                return;
            }
        }
        vye.e("Must be called from the main thread.");
        if (w()) {
            x(new ndd(this, (byte) 6));
        } else {
            t();
        }
    }

    public final int s() {
        iv6 c;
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
        omd omdVar = this.f;
        if (omdVar == null) {
            return;
        }
        vye.e("Must be called from the main thread.");
        String str = this.c.b;
        sd1.b(str);
        synchronized (omdVar.D) {
            omdVar.D.put(str, this);
        }
        lmb b = mmb.b();
        b.a = new ojd(omdVar, str, this);
        b.d = (char) 8413;
        omdVar.e(1, b.a());
        vye.e("Must be called from the main thread.");
        if (w()) {
            x(new ndd(this, (byte) 0));
        } else {
            t();
        }
    }

    public final void v(omd omdVar) {
        dc9 dc9Var;
        omd omdVar2 = this.f;
        if (omdVar2 != omdVar) {
            if (omdVar2 != null) {
                this.c.m();
                this.e.b();
                vye.e("Must be called from the main thread.");
                String str = this.c.b;
                if (TextUtils.isEmpty(str)) {
                    kr5.i("Channel namespace cannot be null or empty");
                    return;
                }
                synchronized (omdVar2.D) {
                    dc9Var = (dc9) omdVar2.D.remove(str);
                }
                lmb b = mmb.b();
                b.a = new ojd(omdVar2, dc9Var, str);
                b.d = (char) 8414;
                omdVar2.e(1, b.a());
                this.d.b = null;
                this.b.removeCallbacksAndMessages(null);
            }
            this.f = omdVar;
            if (omdVar != null) {
                this.d.b = omdVar;
            }
        }
    }

    public final boolean w() {
        return this.f != null;
    }
}
