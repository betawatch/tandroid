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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ira implements y15, ul9, ws9 {
    public static ira f;
    public static final String[] h = {"Connection", "Upgrade"};
    public static final String[] n = {"Upgrade", "websocket"};
    public static final String[] r = {"Sec-WebSocket-Version", "13"};
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public ira(nf6 nf6Var) {
        this.a = (byte) 8;
        LinearLayout linearLayout = new LinearLayout(nf6Var.getContext());
        this.e = linearLayout;
        linearLayout.setPadding(an.M(4.0f), an.M(2.0f), an.M(4.0f), an.M(2.0f));
        if (nf6Var.I) {
            TextView textView = new TextView(nf6Var.getContext());
            this.d = textView;
            linearLayout.addView(textView);
            textView.getLayoutParams().width = an.M(36.0f);
            textView.setVisibility(8);
            textView.setTypeface(an.o());
            textView.setTextSize(1, 13.0f);
        }
        TextView textView2 = new TextView(nf6Var.getContext());
        this.c = textView2;
        linearLayout.addView(textView2, tzg.k(0.0f, 0.0f, 20.0f, 0.0f, -2, -2));
        zn znVar = new zn(nf6Var.getContext());
        this.b = znVar;
        linearLayout.addView(znVar, tzg.o(-1, -2));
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

    public static synchronized ira u() {
        ira iraVar;
        synchronized (ira.class) {
            iraVar = f;
            if (iraVar == null) {
                iraVar = new ira((byte) 0);
                f = iraVar;
            }
        }
        return iraVar;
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
    public final Object E(q13 q13Var) {
        r9a r9aVar;
        int i;
        sx7 sx7Var;
        Throwable th;
        sx7 sx7Var2;
        ira iraVar;
        try {
            if (q13Var instanceof r9a) {
                r9aVar = (r9a) q13Var;
                int i2 = r9aVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    r9aVar.e = i2 - TLObject.FLAG_31;
                    Object obj = r9aVar.c;
                    i = r9aVar.e;
                    rde rdeVar = rde.a;
                    l23 l23Var = l23.a;
                    if (i != 0) {
                        q5h.b(obj);
                        if (!(((gu2) this.c).v() instanceof n16)) {
                            return rdeVar;
                        }
                        sx7Var = (sx7) this.b;
                        r9aVar.a = this;
                        r9aVar.b = sx7Var;
                        r9aVar.e = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                dld.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            sx7Var2 = r9aVar.b;
                            iraVar = r9aVar.a;
                            try {
                                q5h.b(obj);
                                ((gu2) iraVar.c).B(rdeVar);
                                sx7Var2.f(null);
                                return rdeVar;
                            } catch (Throwable th2) {
                                th = th2;
                                sx7Var2.f(null);
                                throw th;
                            }
                        }
                        sx7 sx7Var3 = r9aVar.b;
                        ira iraVar2 = r9aVar.a;
                        q5h.b(obj);
                        sx7Var = sx7Var3;
                        this = iraVar2;
                    }
                    if (((gu2) this.c).v() instanceof n16) {
                        sx7Var.f(null);
                        return rdeVar;
                    }
                    r9aVar.a = this;
                    r9aVar.b = sx7Var;
                    r9aVar.e = 2;
                    if (this.h(r9aVar) != l23Var) {
                        iraVar = this;
                        sx7Var2 = sx7Var;
                        ((gu2) iraVar.c).B(rdeVar);
                        sx7Var2.f(null);
                        return rdeVar;
                    }
                    return l23Var;
                }
            }
            if (((gu2) this.c).v() instanceof n16) {
            }
        } catch (Throwable th3) {
            sx7 sx7Var4 = sx7Var;
            th = th3;
            sx7Var2 = sx7Var4;
            sx7Var2.f(null);
            throw th;
        }
        r9aVar = new r9a(this, q13Var);
        Object obj2 = r9aVar.c;
        i = r9aVar.e;
        rde rdeVar2 = rde.a;
        l23 l23Var2 = l23.a;
        if (i != 0) {
        }
    }

    public final pj0 F(List list) {
        pj0 pj0Var;
        HashMap hashMap = (HashMap) this.d;
        ArrayList d = d(list);
        if (d.size() < 2) {
            return (pj0) hyg.b(d, null);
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
                pj0Var = (pj0) hyg.c(subList);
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

    @Override // ul9
    public final boolean F0() {
        byte b = this.a;
        return false;
    }

    public final Bundle G(String str, Bundle bundle) {
        HashMap hashMap = (HashMap) this.d;
        return bundle != null ? (Bundle) hashMap.put(str, bundle) : (Bundle) hashMap.remove(str);
    }

    @Override // ul9
    public final boolean S() {
        byte b = this.a;
        return false;
    }

    public final void a(g38 g38Var) {
        ((ArrayList) this.c).add(g38Var);
    }

    public final void b(yx4 yx4Var) {
        if (((ArrayList) this.b).contains(yx4Var)) {
            ar4.h(yx4Var, "Fragment already added: ");
            return;
        }
        synchronized (((ArrayList) this.b)) {
            ((ArrayList) this.b).add(yx4Var);
        }
        yx4Var.w = true;
    }

    public final void c(kt7 kt7Var) {
        if (kt7Var instanceof qv7) {
            this.b = (qv7) kt7Var;
            return;
        }
        if (kt7Var instanceof ov7) {
            this.c = (ov7) kt7Var;
            return;
        }
        if (kt7Var instanceof rv7) {
            this.e = (rv7) kt7Var;
        } else if (kt7Var instanceof rz6) {
            ((HashSet) this.d).add((rz6) kt7Var);
        } else {
            po6.j("Unsupported metadata");
        }
    }

    public final Object clone() {
        switch (this.a) {
            case 12:
                ira iraVar = new ira((byte) 12);
                iraVar.c = new ArrayList((ArrayList) this.c);
                iraVar.d = new ArrayList((ArrayList) this.d);
                iraVar.b = (String) this.b;
                iraVar.e = (String) this.e;
                return iraVar;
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
        xc7 xc7Var;
        if (!((awd) this.d).p() && (xc7Var = (xc7) this.e) != null) {
            i4h.f(((awd) this.d).b(xc7Var.a) != -1);
        }
        return new j60(this);
    }

    @Override // ws9
    public final void f() {
        an.i3(new qs9((rx1) this.b, (Activity) this.c, (krd) this.d, (vh7) this.e, (byte) 2), 200L);
    }

    @Override // y15
    public final void g(Throwable th) {
        ((uc7) this.e).c.remove((z97) this.b);
        t6h.a((iw5) this.d);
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
    public final Object h(q13 q13Var) {
        mc3 mc3Var;
        int i;
        hb3 hb3Var;
        ld3 ld3Var = (ld3) this.e;
        if (q13Var instanceof mc3) {
            mc3Var = (mc3) q13Var;
            int i2 = mc3Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                mc3Var.d = i2 - TLObject.FLAG_31;
                Object obj = mc3Var.b;
                i = mc3Var.d;
                if (i != 0) {
                    q5h.b(obj);
                    List list = (List) this.d;
                    l23 l23Var = l23.a;
                    if (list == null || list.isEmpty()) {
                        mc3Var.a = this;
                        mc3Var.d = 1;
                        obj = ld3Var.h(false, mc3Var);
                    } else {
                        b46 c = ld3Var.c();
                        pc3 pc3Var = new pc3(ld3Var, this, null);
                        mc3Var.a = this;
                        mc3Var.d = 2;
                        obj = c.c(pc3Var, mc3Var);
                    }
                    return l23Var;
                }
                if (i == 1) {
                    this = mc3Var.a;
                    q5h.b(obj);
                    hb3Var = (hb3) obj;
                } else {
                    if (i != 2) {
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = mc3Var.a;
                    q5h.b(obj);
                    hb3Var = (hb3) obj;
                }
                ((ld3) this.e).h.d1(hb3Var);
                return rde.a;
            }
        }
        mc3Var = new mc3(this, q13Var);
        Object obj2 = mc3Var.b;
        i = mc3Var.d;
        if (i != 0) {
        }
        ((ld3) this.e).h.d1(hb3Var);
        return rde.a;
    }

    @Override // ws9
    public final void j() {
        an.i3(new bp1((rx1) this.b, (vh7) this.e, (byte) 8), 200L);
    }

    public final void l(long j, long[] jArr) {
        if (j - jArr[3] >= 2000) {
            if (((HashSet) this.c).add(jArr[0] + ":" + jArr[1])) {
                uf ufVar = (uf) this.d;
                long j2 = jArr[0];
                int i = (int) jArr[1];
                long j3 = jArr[3];
                int i2 = ufVar.b;
                TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(-j2));
                qi4 qi4Var = new qi4(j2, (O0 == null || O0.min) ? 0L : O0.access_hash, i, "list_view", null, "chat_list", null, ni4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j3) / 1000)), Utilities.b.nextLong());
                qi4Var.i = Integer.valueOf((int) (j - j3));
                String i3 = ni4.i(i2);
                if (i3 != null) {
                    ni4.e.postRunnable(new hi4(i3, qi4Var, (byte) 0));
                }
            }
        }
    }

    @Override // ws9
    public final void m() {
        rx1 rx1Var = (rx1) this.b;
        rx1Var.showDialog(new w19((e) rx1Var, 3, true));
    }

    public final void n(r38 r38Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.c).isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(((ArrayList) this.c).size());
            ArrayList arrayList2 = (ArrayList) this.c;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                g38 g38Var = (g38) obj;
                IconCompat a = g38Var.a();
                boolean z = g38Var.d;
                Bundle bundle2 = g38Var.a;
                Notification.Action.Builder a2 = c48.a(a != null ? gxg.a(a, null) : null, g38Var.h, g38Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    d48.a(a2, z);
                }
                if (i2 >= 31) {
                    e48.a(a2, false);
                }
                b48.a(a2, bundle3);
                dr9[] dr9VarArr = g38Var.c;
                if (dr9VarArr != null) {
                    for (RemoteInput remoteInput : dr9.a(dr9VarArr)) {
                        b48.b(a2, remoteInput);
                    }
                }
                arrayList.add(b48.c(a2));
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
        Bundle bundle4 = r38Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            r38Var.v = bundle4;
        }
        bundle4.putBundle("android.wearable.EXTENSIONS", bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f2  */
    @Override // ul9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(View view, jm9 jm9Var, boolean z, boolean z2) {
        float f2;
        float f3;
        km9 km9Var;
        hm9 k;
        float f4;
        int i;
        float f5;
        float f6;
        float f7;
        km9 km9Var2;
        hm9 k2;
        float f8;
        int i2;
        float f9;
        float f10 = 0.0f;
        switch (this.a) {
            case 14:
                rx1 rx1Var = (rx1) this.b;
                ai0 U6 = rx1Var.U6(((vh7) this.c).i1(), true);
                if (U6 instanceof wf2) {
                    km9 km9Var3 = ((wf2) U6).R;
                    hm9 k3 = km9Var3.k(jm9Var);
                    if (k3 == null) {
                        f5 = 0.0f;
                        f2 = f10;
                        f3 = f5;
                        rx1Var.Hb(U6, (vh7) this.c, (vl9) this.d, view, f2, f3, jm9Var, false, (jm9Var == null && jm9Var.a) ? true : z, z2, false);
                        ((fz8) this.e).b(false);
                        break;
                    } else {
                        f10 = km9Var3.b + k3.w + (k3.z / 2.0f);
                        f4 = km9Var3.c + k3.x;
                        i = k3.A;
                    }
                } else if (!(U6 instanceof zn1) || (k = (km9Var = ((zn1) U6).d0).k(jm9Var)) == null) {
                    f2 = 0.0f;
                    f3 = 0.0f;
                    rx1Var.Hb(U6, (vh7) this.c, (vl9) this.d, view, f2, f3, jm9Var, false, (jm9Var == null && jm9Var.a) ? true : z, z2, false);
                    ((fz8) this.e).b(false);
                } else {
                    f10 = km9Var.b + k.w + (k.z / 2.0f);
                    f4 = km9Var.c + k.x;
                    i = k.A;
                }
                f5 = (i / 2.0f) + f4;
                f2 = f10;
                f3 = f5;
                rx1Var.Hb(U6, (vh7) this.c, (vl9) this.d, view, f2, f3, jm9Var, false, (jm9Var == null && jm9Var.a) ? true : z, z2, false);
                ((fz8) this.e).b(false);
                break;
            default:
                rx1 rx1Var2 = (rx1) this.b;
                ai0 U62 = rx1Var2.U6(((vh7) this.c).i1(), true);
                if (U62 instanceof wf2) {
                    km9 km9Var4 = ((wf2) U62).R;
                    hm9 k4 = km9Var4.k(jm9Var);
                    if (k4 == null) {
                        f9 = 0.0f;
                        f6 = f10;
                        f7 = f9;
                        rx1Var2.Hb(U62, (vh7) this.c, (vl9) this.d, view, f6, f7, jm9Var, false, (jm9Var == null && jm9Var.a) ? true : z, z2, false);
                        ((nxd) this.e).b(false);
                        break;
                    } else {
                        f10 = km9Var4.b + k4.w + (k4.z / 2.0f);
                        f8 = km9Var4.c + k4.x;
                        i2 = k4.A;
                    }
                } else if (!(U62 instanceof zn1) || (k2 = (km9Var2 = ((zn1) U62).d0).k(jm9Var)) == null) {
                    f6 = 0.0f;
                    f7 = 0.0f;
                    rx1Var2.Hb(U62, (vh7) this.c, (vl9) this.d, view, f6, f7, jm9Var, false, (jm9Var == null && jm9Var.a) ? true : z, z2, false);
                    ((nxd) this.e).b(false);
                } else {
                    f10 = km9Var2.b + k2.w + (k2.z / 2.0f);
                    f8 = km9Var2.c + k2.x;
                    i2 = k2.A;
                }
                f9 = (i2 / 2.0f) + f8;
                f6 = f10;
                f7 = f9;
                rx1Var2.Hb(U62, (vh7) this.c, (vl9) this.d, view, f6, f7, jm9Var, false, (jm9Var == null && jm9Var.a) ? true : z, z2, false);
                ((nxd) this.e).b(false);
                break;
        }
    }

    @Override // y15
    public final void onSuccess(Object obj) {
        x97 x97Var = (x97) obj;
        iw5 iw5Var = (iw5) this.d;
        ab7 ab7Var = (ab7) this.c;
        uc7 uc7Var = (uc7) this.e;
        CopyOnWriteArraySet copyOnWriteArraySet = uc7Var.c;
        ta7 ta7Var = uc7Var.b;
        z97 z97Var = (z97) this.b;
        copyOnWriteArraySet.remove(z97Var);
        boolean z = false;
        try {
            if (!ab7Var.i()) {
                nc7 nc7Var = (nc7) z97Var.e;
                nc7Var.getClass();
                IBinder asBinder = nc7Var.a.asBinder();
                x97Var.getClass();
                if (ta7Var.a0(z97Var)) {
                    rmf.g("MediaSessionStub", "Controller " + z97Var + " has sent connection request multiple times");
                }
                ta7Var.f(asBinder, z97Var, x97Var.a, x97Var.b);
                m11 T = ta7Var.T(z97Var);
                if (T == null) {
                    rmf.g("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    ab7Var.t();
                    kx8 kx8Var = ab7Var.t;
                    gx8 gx8Var = ab7Var.s;
                    ab7Var.t();
                    vw8 vw8Var = x97Var.b;
                    gx8 a0 = uc7Var.a0(uc7Var.b0(gx8Var));
                    if (ta7Var.a0(z97Var)) {
                        awd awdVar = a0.j;
                        g6e g6eVar = a0.F;
                        ta7Var.L0();
                        lx2 lx2Var = (lx2) ((pu) ta7Var.c).get(z97Var);
                        if (lx2Var != null) {
                            lx2Var.h = awdVar;
                            lx2Var.i = g6eVar;
                        }
                    }
                    MediaSession.Token token = ((ia7) ab7Var.h.p.b).c.b;
                    ab7Var.t();
                    t06 t06Var = x97Var.c;
                    if (t06Var == null) {
                        ab7Var.t();
                        t06Var = ab7Var.y;
                    }
                    t06 t06Var2 = x97Var.d;
                    if (t06Var2 == null) {
                        ab7Var.t();
                        t06Var2 = ab7Var.z;
                    }
                    ab7Var.t();
                    t06 t06Var3 = t06Var;
                    tq9 tq9Var = ab7Var.r;
                    t06 t06Var4 = t06Var2;
                    wra wraVar = x97Var.a;
                    vw8 q = kx8Var.q();
                    Bundle bundle = new Bundle(ab7Var.j.a.d);
                    Bundle bundle2 = x97Var.e;
                    if (bundle2 == null) {
                        ab7Var.t();
                        bundle2 = ab7Var.A;
                    }
                    ox2 ox2Var = new ox2(uc7Var, t06Var3, t06Var4, tq9Var, wraVar, vw8Var, q, bundle, bundle2, a0, token);
                    if (!ab7Var.i()) {
                        try {
                            ((hw5) iw5Var).a(T.d(), ox2Var.a(z97Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (!z) {
                            t6h.a(iw5Var);
                            return;
                        } else {
                            if (ab7Var.x && ab7.j(z97Var)) {
                                return;
                            }
                            ab7Var.e.getClass();
                            return;
                        }
                    }
                }
            }
            t6h.a(iw5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                t6h.a(iw5Var);
            }
            throw th;
        }
    }

    public final yx4 p(String str) {
        oz4 oz4Var = (oz4) ((HashMap) this.c).get(str);
        if (oz4Var != null) {
            return oz4Var.c;
        }
        return null;
    }

    public final yx4 q(String str) {
        for (oz4 oz4Var : ((HashMap) this.c).values()) {
            if (oz4Var != null) {
                yx4 yx4Var = oz4Var.c;
                if (!str.equals(yx4Var.e)) {
                    yx4Var = yx4Var.P.c.q(str);
                }
                if (yx4Var != null) {
                    return yx4Var;
                }
            }
        }
        return null;
    }

    public final ArrayList r() {
        ArrayList arrayList = new ArrayList();
        for (oz4 oz4Var : ((HashMap) this.c).values()) {
            if (oz4Var != null) {
                arrayList.add(oz4Var);
            }
        }
        return arrayList;
    }

    public final ArrayList s() {
        ArrayList arrayList = new ArrayList();
        for (oz4 oz4Var : ((HashMap) this.c).values()) {
            if (oz4Var != null) {
                arrayList.add(oz4Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    @Override // ul9
    public final void s0(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
        byte b = this.a;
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

    @Override // ul9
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

    @Override // ul9
    public final void x0() {
        byte b = this.a;
    }

    public final void y(oz4 oz4Var) {
        yx4 yx4Var = oz4Var.c;
        String str = yx4Var.e;
        HashMap hashMap = (HashMap) this.c;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(yx4Var.e, oz4Var);
        if (bz4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + yx4Var);
        }
    }

    public final void z(oz4 oz4Var) {
        HashMap hashMap = (HashMap) this.c;
        yx4 yx4Var = oz4Var.c;
        if (yx4Var.W) {
            ((ez4) this.e).f(yx4Var);
        }
        if (hashMap.get(yx4Var.e) == oz4Var && ((oz4) hashMap.put(yx4Var.e, null)) != null && bz4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + yx4Var);
        }
    }

    private final void B() {
    }

    private final void C() {
    }

    public /* synthetic */ ira(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public /* synthetic */ ira(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public ira(k23 k23Var, id3 id3Var, hl1 hl1Var) {
        this.a = (byte) 16;
        this.b = k23Var;
        this.c = hl1Var;
        this.d = s3g.a(ConnectionsManager.DEFAULT_DATACENTER_ID, null, 6);
        this.e = new mgf((byte) 7);
        z76 z76Var = (z76) k23Var.c().get(ju7.b);
        if (z76Var != null) {
            z76Var.invokeOnCompletion(new tw7(id3Var, this, (byte) 1));
        }
    }

    public ira(String str, String str2, String str3, boolean z) {
        this.a = (byte) 1;
        this.b = str;
        this.c = str2;
        this.d = str3;
        URI.create((z ? "wss" : "ws") + "://" + str2 + str3);
    }

    public ira(ec3 ec3Var, kc3 kc3Var, xe8 xe8Var) {
        this.a = (byte) 13;
        this.c = ec3Var;
        this.d = kc3Var;
        this.e = xe8Var;
    }

    public ira(byte b) {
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
                this.b = new qv7(0);
                this.d = new HashSet();
                long currentTimeMillis = (System.currentTimeMillis() / 1000) + 2082844800;
                this.e = new rv7(currentTimeMillis, currentTimeMillis);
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

    public ira(cx4 cx4Var) {
        this.a = (byte) 2;
        this.b = cx4Var;
        this.c = null;
        this.d = awd.a;
        this.e = null;
    }

    public /* synthetic */ ira(byte b, boolean z) {
        this.a = b;
    }

    public ira(tq9 tq9Var, by7 by7Var, us4 us4Var, by7 by7Var2) {
        Object obj;
        this.a = (byte) 11;
        if (tq9Var != null) {
            obj = t06.q(tq9Var);
        } else {
            vv4 vv4Var = t06.b;
            obj = tq9.e;
        }
        this.b = obj;
        this.c = by7Var;
        this.d = us4Var;
        this.e = by7Var2;
    }

    public ira(bv3 bv3Var, HashSet hashSet, uf ufVar) {
        this.a = (byte) 5;
        this.e = new LinkedHashMap();
        this.b = bv3Var;
        this.c = hashSet;
        this.d = ufVar;
    }

    public ira(JSONObject jSONObject) {
        this.a = (byte) 7;
        this.b = jSONObject.getString("clientId");
        this.c = jSONObject.has("challengeAnswer") ? Base64.decode(jSONObject.getString("challengeAnswer"), 2) : null;
        this.d = jSONObject.has("body") ? Base64.decode(jSONObject.getString("body"), 2) : null;
    }

    public ira(ld3 ld3Var, List list) {
        this.a = (byte) 4;
        this.e = ld3Var;
        this.b = new sx7();
        this.c = blg.a();
        this.d = bq2.k(list);
    }

    private final void i(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }

    private final void k(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
