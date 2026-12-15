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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ui9 {
    public static final bl6 k = new bl6("RemoteMediaClient", null);
    public final sod c;
    public final bn9 d;
    public final g07 e;
    public sud f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final ai9 b = new ai9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = sod.v;
    }

    public ui9(sod sodVar) {
        bn9 bn9Var = new bn9(this);
        this.d = bn9Var;
        this.c = sodVar;
        sodVar.h = new r89((Object) this, (byte) 27);
        sodVar.c = bn9Var;
        this.e = new g07(this);
    }

    public static acb t() {
        acb acbVar = new acb(null, (byte) 1);
        acbVar.a(new psd(new Status(17, null, null, null), (byte) 0));
        return acbVar;
    }

    public static final void x(gtd gtdVar) {
        try {
            gtdVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            gtdVar.a(new psd(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            j7f.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            j7f.e("Must be called from the main thread.");
            n67 e = e();
            i = e != null ? e.f : 0;
        }
        return i;
    }

    public final j07 c() {
        j7f.e("Must be called from the main thread.");
        n67 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.O.get(e.x);
        if (num == null) {
            return null;
        }
        return (j07) e.H.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            j7f.e("Must be called from the main thread.");
            n67 n67Var = this.c.f;
            mediaInfo = n67Var == null ? null : n67Var.a;
        }
        return mediaInfo;
    }

    public final n67 e() {
        n67 n67Var;
        synchronized (this.a) {
            j7f.e("Must be called from the main thread.");
            n67Var = this.c.f;
        }
        return n67Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            j7f.e("Must be called from the main thread.");
            n67 e = e();
            i = e != null ? e.e : 1;
        }
        return i;
    }

    public final long g() {
        long j;
        synchronized (this.a) {
            j7f.e("Must be called from the main thread.");
            n67 n67Var = this.c.f;
            MediaInfo mediaInfo = n67Var == null ? null : n67Var.a;
            j = mediaInfo != null ? mediaInfo.e : 0L;
        }
        return j;
    }

    public final boolean h() {
        j7f.e("Must be called from the main thread.");
        if (i()) {
            return true;
        }
        j7f.e("Must be called from the main thread.");
        n67 e = e();
        return (e != null && e.e == 5) || m() || l() || k();
    }

    public final boolean i() {
        j7f.e("Must be called from the main thread.");
        n67 e = e();
        return e != null && e.e == 4;
    }

    public final boolean j() {
        j7f.e("Must be called from the main thread.");
        MediaInfo d = d();
        return d != null && d.b == 2;
    }

    public final boolean k() {
        j7f.e("Must be called from the main thread.");
        n67 e = e();
        return (e == null || e.x == 0) ? false : true;
    }

    public final boolean l() {
        j7f.e("Must be called from the main thread.");
        n67 e = e();
        if (e == null) {
            return false;
        }
        if (e.e != 3) {
            return j() && b() == 2;
        }
        return true;
    }

    public final boolean m() {
        j7f.e("Must be called from the main thread.");
        n67 e = e();
        return e != null && e.e == 2;
    }

    public final boolean n() {
        j7f.e("Must be called from the main thread.");
        n67 e = e();
        return e != null && e.I;
    }

    public final void o(String str) {
        char c;
        int i;
        n67 n67Var;
        int[] j;
        sod sodVar = this.c;
        opd opdVar = sodVar.o;
        opd opdVar2 = sodVar.n;
        opd opdVar3 = sodVar.j;
        List list = sodVar.d;
        bl6 bl6Var = sodVar.a;
        bl6Var.b("message received: %s", str);
        String str2 = bl6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(TeXSymbolParser.TYPE_ATTR);
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            opdVar3.b(optLong, 2101, sod.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            sodVar.s.b(optLong, 0, null);
                            sodVar.e("QUEUE_ITEMS", jSONObject);
                            if (sodVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                j07[] j07VarArr = new j07[jSONArray.length()];
                                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                    j07VarArr[i2] = new wl4(jSONArray.getJSONObject(i2)).i();
                                }
                                Iterator it = ((ui9) sodVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((ti9) it.next()).k(j07VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, bl6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                ((opd) it2.next()).b(optLong, 2001, sod.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            opdVar3.b(optLong, 2100, sod.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                ((opd) it3.next()).b(optLong, 2100, sod.c(jSONObject));
                            }
                            if (sodVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it4 = ((ui9) sodVar.h.b).i.iterator();
                                while (it4.hasNext()) {
                                    ((ti9) it4.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            sodVar.t.b(optLong, 0, null);
                            sodVar.e("QUEUE_CHANGE", jSONObject);
                            if (sodVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = sod.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it5 = ((ui9) sodVar.h.b).i.iterator();
                                                while (it5.hasNext()) {
                                                    ((ti9) it5.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it6 = ((ui9) sodVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((ti9) it6.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = sod.j(jSONObject.getJSONArray("itemIds"));
                                                j7f.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray == null) {
                                                    Iterator it7 = ((ui9) sodVar.h.b).i.iterator();
                                                    while (it7.hasNext()) {
                                                        ((ti9) it7.next()).i(j3);
                                                    }
                                                    return;
                                                }
                                                ArrayList c2 = ef1.c(j3);
                                                int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                int[] j4 = sod.j(optJSONArray);
                                                j7f.h(j4);
                                                ArrayList c3 = ef1.c(j4);
                                                Iterator it8 = ((ui9) sodVar.h.b).i.iterator();
                                                while (it8.hasNext()) {
                                                    ((ti9) it8.next()).m(c2, c3, optInt2);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it9 = ((ui9) sodVar.h.b).i.iterator();
                                                while (it9.hasNext()) {
                                                    ((ti9) it9.next()).n(j2);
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
                            Log.w(str2, bl6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            Iterator it10 = list.iterator();
                            while (it10.hasNext()) {
                                ((opd) it10.next()).b(optLong, 2100, sod.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = opdVar3.c(optLong);
                                int i3 = ((!opdVar2.d() || opdVar2.c(optLong)) && (!opdVar.d() || opdVar.c(optLong))) ? 0 : 1;
                                if (c4 || (n67Var = sodVar.f) == null) {
                                    n67 n67Var2 = new n67(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    n67Var2.b(jSONObject2, 0);
                                    sodVar.f = n67Var2;
                                    sodVar.e = SystemClock.elapsedRealtime();
                                    i = rv7.K1;
                                } else {
                                    i = n67Var.b(jSONObject2, i3);
                                }
                                if ((i & 1) != 0) {
                                    sodVar.e = SystemClock.elapsedRealtime();
                                    sodVar.i = -1;
                                    sodVar.i();
                                }
                                if ((i & 2) != 0) {
                                    sodVar.e = SystemClock.elapsedRealtime();
                                    sodVar.i();
                                }
                                if ((i & 128) != 0) {
                                    sodVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i & 4) != 0) {
                                    sodVar.f();
                                }
                                if ((i & 8) != 0) {
                                    sodVar.h();
                                }
                                if ((i & 16) != 0) {
                                    sodVar.g();
                                }
                                if ((i & 32) != 0) {
                                    sodVar.e = SystemClock.elapsedRealtime();
                                    r89 r89Var = sodVar.h;
                                    if (r89Var != null) {
                                        ui9 ui9Var = (ui9) r89Var.b;
                                        Iterator it11 = ui9Var.h.iterator();
                                        if (it11.hasNext()) {
                                            throw d37.l(it11);
                                        }
                                        Iterator it12 = ui9Var.i.iterator();
                                        while (it12.hasNext()) {
                                            ((ti9) it12.next()).a();
                                        }
                                    }
                                }
                                if ((i & 64) != 0) {
                                    sodVar.e = SystemClock.elapsedRealtime();
                                    sodVar.i();
                                }
                            } else {
                                sodVar.f = null;
                                sodVar.i();
                                sodVar.f();
                                sodVar.h();
                                sodVar.g();
                            }
                            Iterator it13 = list.iterator();
                            while (it13.hasNext()) {
                                ((opd) it13.next()).b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            sodVar.r.b(optLong, 0, null);
                            sodVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (sodVar.h == null || (j = sod.j(jSONObject.getJSONArray("itemIds"))) == null) {
                                return;
                            }
                            Iterator it14 = ((ui9) sodVar.h.b).i.iterator();
                            while (it14.hasNext()) {
                                ((ti9) it14.next()).i(j);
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
                Log.w(str2, bl6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(ti9 ti9Var) {
        j7f.e("Must be called from the main thread.");
        if (ti9Var != null) {
            this.i.add(ti9Var);
        }
    }

    public final BasePendingResult q(v27 v27Var) {
        j7f.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        ipd ipdVar = new ipd(this, v27Var, (byte) 2);
        x(ipdVar);
        return ipdVar;
    }

    public final void r() {
        j7f.e("Must be called from the main thread.");
        int f = f();
        if (f == 4 || f == 2) {
            j7f.e("Must be called from the main thread.");
            if (w()) {
                x(new qld(this, (byte) 5));
                return;
            } else {
                t();
                return;
            }
        }
        j7f.e("Must be called from the main thread.");
        if (w()) {
            x(new qld(this, (byte) 6));
        } else {
            t();
        }
    }

    public final int s() {
        j07 c;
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
        sud sudVar = this.f;
        if (sudVar == null) {
            return;
        }
        j7f.e("Must be called from the main thread.");
        String str = this.c.b;
        ef1.b(str);
        synchronized (sudVar.D) {
            sudVar.D.put(str, this);
        }
        xtb b = ytb.b();
        b.a = new srd(sudVar, str, this);
        b.d = (char) 8413;
        sudVar.e(1, b.a());
        j7f.e("Must be called from the main thread.");
        if (w()) {
            x(new qld(this, (byte) 0));
        } else {
            t();
        }
    }

    public final void v(sud sudVar) {
        ui9 ui9Var;
        sud sudVar2 = this.f;
        if (sudVar2 != sudVar) {
            if (sudVar2 != null) {
                this.c.m();
                this.e.b();
                j7f.e("Must be called from the main thread.");
                String str = this.c.b;
                if (TextUtils.isEmpty(str)) {
                    gi6.j("Channel namespace cannot be null or empty");
                    return;
                }
                synchronized (sudVar2.D) {
                    ui9Var = (ui9) sudVar2.D.remove(str);
                }
                xtb b = ytb.b();
                b.a = new srd(sudVar2, ui9Var, str);
                b.d = (char) 8414;
                sudVar2.e(1, b.a());
                this.d.b = null;
                this.b.removeCallbacksAndMessages(null);
            }
            this.f = sudVar;
            if (sudVar != null) {
                this.d.b = sudVar;
            }
        }
    }

    public final boolean w() {
        return this.f != null;
    }
}
