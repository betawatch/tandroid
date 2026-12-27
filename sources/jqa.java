// default package

import android.app.Activity;
import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.drawable.IconCompat;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jqa implements x15, vk9, xr9 {
    public static jqa f;
    public static final String[] h = {"Connection", "Upgrade"};
    public static final String[] n = {"Upgrade", "websocket"};
    public static final String[] r = {"Sec-WebSocket-Version", "13"};
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public jqa(lf6 lf6Var) {
        this.a = (byte) 8;
        LinearLayout linearLayout = new LinearLayout(lf6Var.getContext());
        this.e = linearLayout;
        linearLayout.setPadding(an.M(4.0f), an.M(2.0f), an.M(4.0f), an.M(2.0f));
        if (lf6Var.I) {
            TextView textView = new TextView(lf6Var.getContext());
            this.d = textView;
            linearLayout.addView(textView);
            textView.getLayoutParams().width = an.M(36.0f);
            textView.setVisibility(8);
            textView.setTypeface(an.o());
            textView.setTextSize(1, 13.0f);
        }
        TextView textView2 = new TextView(lf6Var.getContext());
        this.c = textView2;
        linearLayout.addView(textView2, hyg.k(0.0f, 0.0f, 20.0f, 0.0f, -2, -2));
        zn znVar = new zn(lf6Var.getContext());
        this.b = znVar;
        linearLayout.addView(znVar, hyg.o(-1, -2));
        textView2.setGravity(8388611);
        znVar.setGravity(8388613);
        znVar.setTypeface(an.o());
        znVar.setTextSize(1, 13.0f);
        textView2.setTextSize(1, 13.0f);
    }

    public static void D(long j, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            hashMap.remove(arrayList.get(i));
        }
    }

    public static synchronized jqa u() {
        jqa jqaVar;
        synchronized (jqa.class) {
            jqaVar = f;
            if (jqaVar == null) {
                jqaVar = new jqa((byte) 0);
                f = jqaVar;
            }
        }
        return jqaVar;
    }

    public final void A() {
        long uptimeMillis = SystemClock.uptimeMillis();
        Iterator it = ((LinkedHashMap) this.e).values().iterator();
        while (it.hasNext()) {
            l(uptimeMillis, (long[]) it.next());
        }
        this.e = new LinkedHashMap();
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x005f, code lost:
    
        if (r9.d(r0) != r6) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071 A[Catch: all -> 0x008d, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x008d, blocks: (B:25:0x0061, B:29:0x0071), top: B:24:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object E(p13 p13Var) {
        s8a s8aVar;
        int i;
        ex7 ex7Var;
        Throwable th;
        ex7 ex7Var2;
        jqa jqaVar;
        try {
            if (p13Var instanceof s8a) {
                s8aVar = (s8a) p13Var;
                int i2 = s8aVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    s8aVar.e = i2 - TLObject.FLAG_31;
                    Object obj = s8aVar.c;
                    i = s8aVar.e;
                    fce fceVar = fce.a;
                    k23 k23Var = k23.a;
                    if (i != 0) {
                        c4h.b(obj);
                        if (!(((fu2) this.c).v() instanceof l16)) {
                            return fceVar;
                        }
                        ex7Var = (ex7) this.b;
                        s8aVar.a = this;
                        s8aVar.b = ex7Var;
                        s8aVar.e = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                ujd.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ex7Var2 = s8aVar.b;
                            jqaVar = s8aVar.a;
                            try {
                                c4h.b(obj);
                                ((fu2) jqaVar.c).B(fceVar);
                                ex7Var2.f(null);
                                return fceVar;
                            } catch (Throwable th2) {
                                th = th2;
                                ex7Var2.f(null);
                                throw th;
                            }
                        }
                        ex7 ex7Var3 = s8aVar.b;
                        jqa jqaVar2 = s8aVar.a;
                        c4h.b(obj);
                        ex7Var = ex7Var3;
                        this = jqaVar2;
                    }
                    if (((fu2) this.c).v() instanceof l16) {
                        ex7Var.f(null);
                        return fceVar;
                    }
                    s8aVar.a = this;
                    s8aVar.b = ex7Var;
                    s8aVar.e = 2;
                    if (this.h(s8aVar) != k23Var) {
                        jqaVar = this;
                        ex7Var2 = ex7Var;
                        ((fu2) jqaVar.c).B(fceVar);
                        ex7Var2.f(null);
                        return fceVar;
                    }
                    return k23Var;
                }
            }
            if (((fu2) this.c).v() instanceof l16) {
            }
        } catch (Throwable th3) {
            ex7 ex7Var4 = ex7Var;
            th = th3;
            ex7Var2 = ex7Var4;
            ex7Var2.f(null);
            throw th;
        }
        s8aVar = new s8a(this, p13Var);
        Object obj2 = s8aVar.c;
        i = s8aVar.e;
        fce fceVar2 = fce.a;
        k23 k23Var2 = k23.a;
        if (i != 0) {
        }
    }

    @Override // vk9
    public final boolean E0() {
        byte b = this.a;
        return false;
    }

    public final pj0 F(List list) {
        pj0 pj0Var;
        HashMap hashMap = (HashMap) this.d;
        ArrayList d = d(list);
        if (d.size() < 2) {
            return (pj0) hxg.b(d, null);
        }
        Collections.sort(d, new wa((byte) 8));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((pj0) d.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= d.size()) {
                break;
            }
            pj0 pj0Var2 = (pj0) d.get(i3);
            if (i2 == pj0Var2.c) {
                arrayList.add(new Pair(pj0Var2.b, Integer.valueOf(pj0Var2.d)));
                i3++;
            } else if (arrayList.size() == 1) {
                return (pj0) d.get(0);
            }
        }
        pj0 pj0Var3 = (pj0) hashMap.get(arrayList);
        if (pj0Var3 != null) {
            return pj0Var3;
        }
        List subList = d.subList(0, arrayList.size());
        int i4 = 0;
        for (int i5 = 0; i5 < subList.size(); i5++) {
            i4 += ((pj0) subList.get(i5)).d;
        }
        int nextInt = ((Random) this.e).nextInt(i4);
        int i6 = 0;
        while (true) {
            if (i >= subList.size()) {
                pj0Var = (pj0) hxg.c(subList);
                break;
            }
            pj0Var = (pj0) subList.get(i);
            i6 += pj0Var.d;
            if (nextInt < i6) {
                break;
            }
            i++;
        }
        hashMap.put(arrayList, pj0Var);
        return pj0Var;
    }

    public final Bundle G(String str, Bundle bundle) {
        HashMap hashMap = (HashMap) this.d;
        return bundle != null ? (Bundle) hashMap.put(str, bundle) : (Bundle) hashMap.remove(str);
    }

    @Override // vk9
    public final boolean S() {
        byte b = this.a;
        return false;
    }

    public final void a(s28 s28Var) {
        ((ArrayList) this.c).add(s28Var);
    }

    public final void b(xx4 xx4Var) {
        if (((ArrayList) this.b).contains(xx4Var)) {
            zq4.f(xx4Var, "Fragment already added: ");
            return;
        }
        synchronized (((ArrayList) this.b)) {
            ((ArrayList) this.b).add(xx4Var);
        }
        xx4Var.w = true;
    }

    public final void c(ws7 ws7Var) {
        if (ws7Var instanceof cv7) {
            this.b = (cv7) ws7Var;
            return;
        }
        if (ws7Var instanceof av7) {
            this.c = (av7) ws7Var;
            return;
        }
        if (ws7Var instanceof dv7) {
            this.e = (dv7) ws7Var;
        } else if (ws7Var instanceof dz6) {
            ((HashSet) this.d).add((dz6) ws7Var);
        } else {
            no6.j("Unsupported metadata");
        }
    }

    public final Object clone() {
        switch (this.a) {
            case 12:
                jqa jqaVar = new jqa((byte) 12);
                jqaVar.c = new ArrayList((ArrayList) this.c);
                jqaVar.d = new ArrayList((ArrayList) this.d);
                jqaVar.b = (String) this.b;
                jqaVar.e = (String) this.e;
                return jqaVar;
            default:
                return super.clone();
        }
    }

    public final ArrayList d(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = (HashMap) this.b;
        D(elapsedRealtime, hashMap);
        HashMap hashMap2 = (HashMap) this.c;
        D(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            pj0 pj0Var = (pj0) list.get(i);
            if (!hashMap.containsKey(pj0Var.b) && !hashMap2.containsKey(Integer.valueOf(pj0Var.c))) {
                arrayList.add(pj0Var);
            }
        }
        return arrayList;
    }

    public final j60 e() {
        jc7 jc7Var;
        if (!((nud) this.d).p() && (jc7Var = (jc7) this.e) != null) {
            v2h.f(((nud) this.d).b(jc7Var.a) != -1);
        }
        return new j60(this);
    }

    @Override // xr9
    public final void f() {
        an.i3(new rr9((qx1) this.b, (Activity) this.c, (bqd) this.d, (hh7) this.e, (byte) 2), 200L);
    }

    @Override // x15
    public final void g(Throwable th) {
        ((gc7) this.e).c.remove((l97) this.b);
        f5h.a((gw5) this.d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        if (r7 != r2) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006b, code lost:
    
        if (r7 == r2) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(p13 p13Var) {
        lc3 lc3Var;
        int i;
        gb3 gb3Var;
        kd3 kd3Var = (kd3) this.e;
        if (p13Var instanceof lc3) {
            lc3Var = (lc3) p13Var;
            int i2 = lc3Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                lc3Var.d = i2 - TLObject.FLAG_31;
                Object obj = lc3Var.b;
                i = lc3Var.d;
                if (i != 0) {
                    c4h.b(obj);
                    List list = (List) this.d;
                    k23 k23Var = k23.a;
                    if (list == null || list.isEmpty()) {
                        lc3Var.a = this;
                        lc3Var.d = 1;
                        obj = kd3Var.h(false, lc3Var);
                    } else {
                        z36 c = kd3Var.c();
                        oc3 oc3Var = new oc3(kd3Var, this, null);
                        lc3Var.a = this;
                        lc3Var.d = 2;
                        obj = c.c(oc3Var, lc3Var);
                    }
                    return k23Var;
                }
                if (i == 1) {
                    this = lc3Var.a;
                    c4h.b(obj);
                    gb3Var = (gb3) obj;
                } else {
                    if (i != 2) {
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = lc3Var.a;
                    c4h.b(obj);
                    gb3Var = (gb3) obj;
                }
                ((kd3) this.e).h.c1(gb3Var);
                return fce.a;
            }
        }
        lc3Var = new lc3(this, p13Var);
        Object obj2 = lc3Var.b;
        i = lc3Var.d;
        if (i != 0) {
        }
        ((kd3) this.e).h.c1(gb3Var);
        return fce.a;
    }

    @Override // xr9
    public final void j() {
        an.i3(new ap1((qx1) this.b, (hh7) this.e, (byte) 8), 200L);
    }

    public final void l(long j, long[] jArr) {
        if (j - jArr[3] >= 2000) {
            if (((HashSet) this.c).add(jArr[0] + ":" + jArr[1])) {
                uf ufVar = (uf) this.d;
                long j2 = jArr[0];
                int i = (int) jArr[1];
                long j3 = jArr[3];
                int i2 = ufVar.b;
                TLRPC.Chat O0 = wp7.w1(i2).O0(Long.valueOf(-j2));
                pi4 pi4Var = new pi4(j2, (O0 == null || O0.min) ? 0L : O0.access_hash, i, "list_view", null, "chat_list", null, mi4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j3) / 1000)), Utilities.b.nextLong());
                pi4Var.i = Integer.valueOf((int) (j - j3));
                String i3 = mi4.i(i2);
                if (i3 != null) {
                    mi4.e.postRunnable(new gi4(i3, pi4Var, (byte) 0));
                }
            }
        }
    }

    @Override // xr9
    public final void m() {
        qx1 qx1Var = (qx1) this.b;
        qx1Var.showDialog(new w09((e) qx1Var, 3, true));
    }

    public final void n(d38 d38Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.c).isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(((ArrayList) this.c).size());
            ArrayList arrayList2 = (ArrayList) this.c;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                s28 s28Var = (s28) obj;
                IconCompat a = s28Var.a();
                boolean z = s28Var.d;
                Bundle bundle2 = s28Var.a;
                Notification.Action.Builder a2 = o38.a(a != null ? svg.a(a, null) : null, s28Var.h, s28Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    p38.a(a2, z);
                }
                if (i2 >= 31) {
                    q38.a(a2, false);
                }
                n38.a(a2, bundle3);
                eq9[] eq9VarArr = s28Var.c;
                if (eq9VarArr != null) {
                    for (RemoteInput remoteInput : eq9.a(eq9VarArr)) {
                        n38.b(a2, remoteInput);
                    }
                }
                arrayList.add(n38.c(a2));
            }
            bundle.putParcelableArrayList("actions", arrayList);
        }
        if (!((ArrayList) this.d).isEmpty()) {
            ArrayList arrayList3 = (ArrayList) this.d;
            bundle.putParcelableArray("pages", (Parcelable[]) arrayList3.toArray(new Notification[arrayList3.size()]));
        }
        String str = (String) this.b;
        if (str != null) {
            bundle.putString("dismissalId", str);
        }
        String str2 = (String) this.e;
        if (str2 != null) {
            bundle.putString("bridgeTag", str2);
        }
        Bundle bundle4 = d38Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            d38Var.v = bundle4;
        }
        bundle4.putBundle("android.wearable.EXTENSIONS", bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f2  */
    @Override // vk9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(View view, kl9 kl9Var, boolean z, boolean z2) {
        float f2;
        float f3;
        ll9 ll9Var;
        il9 k;
        float f4;
        int i;
        float f5;
        float f6;
        float f7;
        ll9 ll9Var2;
        il9 k2;
        float f8;
        int i2;
        float f9;
        float f10 = 0.0f;
        switch (this.a) {
            case 14:
                qx1 qx1Var = (qx1) this.b;
                ai0 U6 = qx1Var.U6(((hh7) this.c).i1(), true);
                if (U6 instanceof vf2) {
                    ll9 ll9Var3 = ((vf2) U6).R;
                    il9 k3 = ll9Var3.k(kl9Var);
                    if (k3 == null) {
                        f5 = 0.0f;
                        f2 = f10;
                        f3 = f5;
                        qx1Var.Hb(U6, (hh7) this.c, (wk9) this.d, view, f2, f3, kl9Var, false, (kl9Var == null && kl9Var.a) ? true : z, z2, false);
                        ((fy8) this.e).b(false);
                        break;
                    } else {
                        f10 = ll9Var3.b + k3.w + (k3.z / 2.0f);
                        f4 = ll9Var3.c + k3.x;
                        i = k3.A;
                    }
                } else if (!(U6 instanceof yn1) || (k = (ll9Var = ((yn1) U6).d0).k(kl9Var)) == null) {
                    f2 = 0.0f;
                    f3 = 0.0f;
                    qx1Var.Hb(U6, (hh7) this.c, (wk9) this.d, view, f2, f3, kl9Var, false, (kl9Var == null && kl9Var.a) ? true : z, z2, false);
                    ((fy8) this.e).b(false);
                } else {
                    f10 = ll9Var.b + k.w + (k.z / 2.0f);
                    f4 = ll9Var.c + k.x;
                    i = k.A;
                }
                f5 = (i / 2.0f) + f4;
                f2 = f10;
                f3 = f5;
                qx1Var.Hb(U6, (hh7) this.c, (wk9) this.d, view, f2, f3, kl9Var, false, (kl9Var == null && kl9Var.a) ? true : z, z2, false);
                ((fy8) this.e).b(false);
                break;
            default:
                qx1 qx1Var2 = (qx1) this.b;
                ai0 U62 = qx1Var2.U6(((hh7) this.c).i1(), true);
                if (U62 instanceof vf2) {
                    ll9 ll9Var4 = ((vf2) U62).R;
                    il9 k4 = ll9Var4.k(kl9Var);
                    if (k4 == null) {
                        f9 = 0.0f;
                        f6 = f10;
                        f7 = f9;
                        qx1Var2.Hb(U62, (hh7) this.c, (wk9) this.d, view, f6, f7, kl9Var, false, (kl9Var == null && kl9Var.a) ? true : z, z2, false);
                        ((bwd) this.e).b(false);
                        break;
                    } else {
                        f10 = ll9Var4.b + k4.w + (k4.z / 2.0f);
                        f8 = ll9Var4.c + k4.x;
                        i2 = k4.A;
                    }
                } else if (!(U62 instanceof yn1) || (k2 = (ll9Var2 = ((yn1) U62).d0).k(kl9Var)) == null) {
                    f6 = 0.0f;
                    f7 = 0.0f;
                    qx1Var2.Hb(U62, (hh7) this.c, (wk9) this.d, view, f6, f7, kl9Var, false, (kl9Var == null && kl9Var.a) ? true : z, z2, false);
                    ((bwd) this.e).b(false);
                } else {
                    f10 = ll9Var2.b + k2.w + (k2.z / 2.0f);
                    f8 = ll9Var2.c + k2.x;
                    i2 = k2.A;
                }
                f9 = (i2 / 2.0f) + f8;
                f6 = f10;
                f7 = f9;
                qx1Var2.Hb(U62, (hh7) this.c, (wk9) this.d, view, f6, f7, kl9Var, false, (kl9Var == null && kl9Var.a) ? true : z, z2, false);
                ((bwd) this.e).b(false);
                break;
        }
    }

    @Override // x15
    public final void onSuccess(Object obj) {
        j97 j97Var = (j97) obj;
        gw5 gw5Var = (gw5) this.d;
        ma7 ma7Var = (ma7) this.c;
        gc7 gc7Var = (gc7) this.e;
        CopyOnWriteArraySet copyOnWriteArraySet = gc7Var.c;
        fa7 fa7Var = gc7Var.b;
        l97 l97Var = (l97) this.b;
        copyOnWriteArraySet.remove(l97Var);
        boolean z = false;
        try {
            if (!ma7Var.i()) {
                zb7 zb7Var = (zb7) l97Var.e;
                zb7Var.getClass();
                IBinder asBinder = zb7Var.a.asBinder();
                j97Var.getClass();
                if (fa7Var.a0(l97Var)) {
                    flf.g("MediaSessionStub", "Controller " + l97Var + " has sent connection request multiple times");
                }
                fa7Var.f(asBinder, l97Var, j97Var.a, j97Var.b);
                m11 T = fa7Var.T(l97Var);
                if (T == null) {
                    flf.g("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    ma7Var.t();
                    kw8 kw8Var = ma7Var.t;
                    gw8 gw8Var = ma7Var.s;
                    ma7Var.t();
                    vv8 vv8Var = j97Var.b;
                    gw8 a0 = gc7Var.a0(gc7Var.b0(gw8Var));
                    if (fa7Var.a0(l97Var)) {
                        nud nudVar = a0.j;
                        u4e u4eVar = a0.F;
                        fa7Var.L0();
                        kx2 kx2Var = (kx2) ((pu) fa7Var.c).get(l97Var);
                        if (kx2Var != null) {
                            kx2Var.h = nudVar;
                            kx2Var.i = u4eVar;
                        }
                    }
                    MediaSession.Token token = ((u97) ma7Var.h.p.b).c.b;
                    ma7Var.t();
                    r06 r06Var = j97Var.c;
                    if (r06Var == null) {
                        ma7Var.t();
                        r06Var = ma7Var.y;
                    }
                    r06 r06Var2 = j97Var.d;
                    if (r06Var2 == null) {
                        ma7Var.t();
                        r06Var2 = ma7Var.z;
                    }
                    ma7Var.t();
                    r06 r06Var3 = r06Var;
                    up9 up9Var = ma7Var.r;
                    r06 r06Var4 = r06Var2;
                    xqa xqaVar = j97Var.a;
                    vv8 q = kw8Var.q();
                    Bundle bundle = new Bundle(ma7Var.j.a.d);
                    Bundle bundle2 = j97Var.e;
                    if (bundle2 == null) {
                        ma7Var.t();
                        bundle2 = ma7Var.A;
                    }
                    nx2 nx2Var = new nx2(gc7Var, r06Var3, r06Var4, up9Var, xqaVar, vv8Var, q, bundle, bundle2, a0, token);
                    if (!ma7Var.i()) {
                        try {
                            ((fw5) gw5Var).a(T.d(), nx2Var.a(l97Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (!z) {
                            f5h.a(gw5Var);
                            return;
                        } else {
                            if (ma7Var.x && ma7.j(l97Var)) {
                                return;
                            }
                            ma7Var.e.getClass();
                            return;
                        }
                    }
                }
            }
            f5h.a(gw5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                f5h.a(gw5Var);
            }
            throw th;
        }
    }

    public final xx4 p(String str) {
        nz4 nz4Var = (nz4) ((HashMap) this.c).get(str);
        if (nz4Var != null) {
            return nz4Var.c;
        }
        return null;
    }

    public final xx4 q(String str) {
        for (nz4 nz4Var : ((HashMap) this.c).values()) {
            if (nz4Var != null) {
                xx4 xx4Var = nz4Var.c;
                if (!str.equals(xx4Var.e)) {
                    xx4Var = xx4Var.P.c.q(str);
                }
                if (xx4Var != null) {
                    return xx4Var;
                }
            }
        }
        return null;
    }

    public final ArrayList r() {
        ArrayList arrayList = new ArrayList();
        for (nz4 nz4Var : ((HashMap) this.c).values()) {
            if (nz4Var != null) {
                arrayList.add(nz4Var);
            }
        }
        return arrayList;
    }

    @Override // vk9
    public final void r0(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
        byte b = this.a;
    }

    public final ArrayList s() {
        ArrayList arrayList = new ArrayList();
        for (nz4 nz4Var : ((HashMap) this.c).values()) {
            if (nz4Var != null) {
                arrayList.add(nz4Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final List t() {
        ArrayList arrayList;
        if (((ArrayList) this.b).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.b)) {
            arrayList = new ArrayList((ArrayList) this.b);
        }
        return arrayList;
    }

    @Override // vk9
    public final boolean v() {
        byte b = this.a;
        return true;
    }

    public final boolean w(Context context) {
        if (((Boolean) this.d) == null) {
            this.d = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!((Boolean) this.c).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.d).booleanValue();
    }

    @Override // vk9
    public final void w0() {
        byte b = this.a;
    }

    public final boolean x(Context context) {
        Boolean bool = (Boolean) this.c;
        if (bool == null) {
            bool = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
            this.c = bool;
        }
        if (!bool.booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.c).booleanValue();
    }

    public final void y(nz4 nz4Var) {
        xx4 xx4Var = nz4Var.c;
        String str = xx4Var.e;
        HashMap hashMap = (HashMap) this.c;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(xx4Var.e, nz4Var);
        if (az4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + xx4Var);
        }
    }

    public final void z(nz4 nz4Var) {
        HashMap hashMap = (HashMap) this.c;
        xx4 xx4Var = nz4Var.c;
        if (xx4Var.W) {
            ((dz4) this.e).f(xx4Var);
        }
        if (hashMap.get(xx4Var.e) == nz4Var && ((nz4) hashMap.put(xx4Var.e, null)) != null && az4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + xx4Var);
        }
    }

    private final void B() {
    }

    private final void C() {
    }

    public /* synthetic */ jqa(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public /* synthetic */ jqa(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public jqa(j23 j23Var, hd3 hd3Var, gl1 gl1Var) {
        this.a = (byte) 16;
        this.b = j23Var;
        this.c = gl1Var;
        this.d = i2g.a(ConnectionsManager.DEFAULT_DATACENTER_ID, null, 6);
        this.e = new xef((byte) 7);
        x76 x76Var = (x76) j23Var.c().get(vt7.b);
        if (x76Var != null) {
            x76Var.invokeOnCompletion(new fw7(hd3Var, this, (byte) 1));
        }
    }

    public jqa(String str, String str2, String str3, boolean z) {
        this.a = (byte) 1;
        this.b = str;
        this.c = str2;
        this.d = str3;
        URI.create((z ? "wss" : "ws") + "://" + str2 + str3);
    }

    public jqa(dc3 dc3Var, jc3 jc3Var, xd8 xd8Var) {
        this.a = (byte) 13;
        this.c = dc3Var;
        this.d = jc3Var;
        this.e = xd8Var;
    }

    public jqa(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                Random random = new Random();
                this.d = new HashMap();
                this.e = random;
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            case 6:
                this.b = new ArrayList();
                this.c = new HashMap();
                this.d = new HashMap();
                break;
            case 10:
                this.b = new cv7(0);
                this.d = new HashSet();
                long currentTimeMillis = (System.currentTimeMillis() / 1000) + 2082844800;
                this.e = new dv7(currentTimeMillis, currentTimeMillis);
                break;
            case 12:
                this.c = new ArrayList();
                this.d = new ArrayList();
                break;
            default:
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = new ArrayDeque();
                break;
        }
    }

    public jqa(bx4 bx4Var) {
        this.a = (byte) 2;
        this.b = bx4Var;
        this.c = null;
        this.d = nud.a;
        this.e = null;
    }

    public /* synthetic */ jqa(byte b, boolean z) {
        this.a = b;
    }

    public jqa(up9 up9Var, nx7 nx7Var, ts4 ts4Var, nx7 nx7Var2) {
        Object obj;
        this.a = (byte) 11;
        if (up9Var != null) {
            obj = r06.q(up9Var);
        } else {
            uv4 uv4Var = r06.b;
            obj = up9.e;
        }
        this.b = obj;
        this.c = nx7Var;
        this.d = ts4Var;
        this.e = nx7Var2;
    }

    public jqa(av3 av3Var, HashSet hashSet, uf ufVar) {
        this.a = (byte) 5;
        this.e = new LinkedHashMap();
        this.b = av3Var;
        this.c = hashSet;
        this.d = ufVar;
    }

    public jqa(JSONObject jSONObject) {
        this.a = (byte) 7;
        this.b = jSONObject.getString("clientId");
        this.c = jSONObject.has("challengeAnswer") ? Base64.decode(jSONObject.getString("challengeAnswer"), 2) : null;
        this.d = jSONObject.has("body") ? Base64.decode(jSONObject.getString("body"), 2) : null;
    }

    public jqa(kd3 kd3Var, List list) {
        this.a = (byte) 4;
        this.e = kd3Var;
        this.b = new ex7();
        this.c = sjg.a();
        this.d = aq2.l(list);
    }

    private final void i(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }

    private final void k(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
