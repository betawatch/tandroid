// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import java.util.zip.Inflater;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ofa implements xv4, ot7, bmb, zh9 {
    public static ofa e;
    public static final String[] f = {"Connection", "Upgrade"};
    public static final String[] h = {"Upgrade", "websocket"};
    public static final String[] n = {"Sec-WebSocket-Version", "13"};
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public ofa(Typeface typeface, pk7 pk7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.d = typeface;
        this.a = pk7Var;
        this.c = new rk7(1024);
        int a = pk7Var.a(6);
        if (a != 0) {
            int i5 = a + pk7Var.a;
            i = pk7Var.b.getInt(pk7Var.b.getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.b = new char[i << 1];
        int a2 = pk7Var.a(6);
        if (a2 != 0) {
            int i6 = a2 + pk7Var.a;
            i2 = pk7Var.b.getInt(pk7Var.b.getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            uz3 uz3Var = new uz3(this, i7);
            ok7 b = uz3Var.b();
            int a3 = b.a(4);
            Character.toChars(a3 != 0 ? b.b.getInt(a3 + b.a) : 0, (char[]) this.b, i7 << 1);
            ok7 b2 = uz3Var.b();
            int a4 = b2.a(16);
            if (a4 != 0) {
                int i8 = a4 + b2.a;
                i3 = b2.b.getInt(b2.b.getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            if (!(i3 > 0)) {
                zf6.i("invalid metadata codepoint length");
                throw null;
            }
            rk7 rk7Var = (rk7) this.c;
            ok7 b3 = uz3Var.b();
            int a5 = b3.a(16);
            if (a5 != 0) {
                int i9 = a5 + b3.a;
                i4 = b3.b.getInt(b3.b.getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            rk7Var.a(uz3Var, 0, i4 - 1);
        }
    }

    public static void E(long j, HashMap hashMap) {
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

    public static synchronized ofa v() {
        ofa ofaVar;
        synchronized (ofa.class) {
            ofaVar = e;
            if (ofaVar == null) {
                ofaVar = new ofa((byte) 0);
                e = ofaVar;
            }
        }
        return ofaVar;
    }

    public final void A() {
        long uptimeMillis = SystemClock.uptimeMillis();
        Iterator it = ((LinkedHashMap) this.d).values().iterator();
        while (it.hasNext()) {
            k((long[]) it.next(), uptimeMillis);
        }
        this.d = new LinkedHashMap();
    }

    public final boolean B(g9 g9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.a).onActionItemClicked(r(g9Var), new w67((Context) this.b, (dnb) menuItem));
    }

    public final boolean C(g9 g9Var, o67 o67Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.a;
        ymb r = r(g9Var);
        xsa xsaVar = (xsa) this.d;
        Menu menu = (Menu) xsaVar.get(o67Var);
        if (menu == null) {
            menu = new m77((Context) this.b, o67Var);
            xsaVar.put(o67Var, menu);
        }
        return callback.onCreateActionMode(r, menu);
    }

    public final kr3 D(String str) {
        if (str == null) {
            b8d.i("input must not be null");
            return null;
        }
        pr3 pr3Var = new pr3((ArrayList) this.a, (wt5) this.c, (ArrayList) this.b);
        int i = 0;
        while (true) {
            int length = str.length();
            int i2 = i;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                char charAt = str.charAt(i2);
                if (charAt == '\n' || charAt == '\r') {
                    break;
                }
                i2++;
            }
            if (i2 == -1) {
                break;
            }
            pr3Var.i(str.substring(i, i2));
            i = i2 + 1;
            if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                i = i2 + 2;
            }
        }
        if (str.length() > 0 && (i == 0 || i < str.length())) {
            pr3Var.i(str.substring(i));
        }
        pr3Var.f(pr3Var.n);
        vt5 f1 = pr3Var.j.f1(new cq4((Object) pr3Var.k, (Object) pr3Var.m, (byte) 5));
        Iterator it = pr3Var.o.iterator();
        while (it.hasNext()) {
            ((y1) it.next()).g(f1);
        }
        kr3 kr3Var = (kr3) pr3Var.l.b;
        Iterator it2 = ((ArrayList) this.d).iterator();
        if (it2.hasNext()) {
            throw wx6.l(it2);
        }
        return kr3Var;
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
    public final Object F(xy2 xy2Var) {
        py9 py9Var;
        int i;
        ko7 ko7Var;
        Throwable th;
        ko7 ko7Var2;
        ofa ofaVar;
        try {
            if (xy2Var instanceof py9) {
                py9Var = (py9) xy2Var;
                int i2 = py9Var.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    py9Var.e = i2 - TLObject.FLAG_31;
                    Object obj = py9Var.c;
                    i = py9Var.e;
                    vgc vgcVar = vgc.a;
                    sz2 sz2Var = sz2.a;
                    if (i != 0) {
                        e6f.b(obj);
                        if (!(((mr2) this.b).v() instanceof jt5)) {
                            return vgcVar;
                        }
                        ko7Var = (ko7) this.a;
                        py9Var.a = this;
                        py9Var.b = ko7Var;
                        py9Var.e = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                xob.c("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ko7Var2 = py9Var.b;
                            ofaVar = py9Var.a;
                            try {
                                e6f.b(obj);
                                ((mr2) ofaVar.b).B(vgcVar);
                                ko7Var2.f(null);
                                return vgcVar;
                            } catch (Throwable th2) {
                                th = th2;
                                ko7Var2.f(null);
                                throw th;
                            }
                        }
                        ko7 ko7Var3 = py9Var.b;
                        ofa ofaVar2 = py9Var.a;
                        e6f.b(obj);
                        ko7Var = ko7Var3;
                        this = ofaVar2;
                    }
                    if (((mr2) this.b).v() instanceof jt5) {
                        ko7Var.f(null);
                        return vgcVar;
                    }
                    py9Var.a = this;
                    py9Var.b = ko7Var;
                    py9Var.e = 2;
                    if (this.i(py9Var) != sz2Var) {
                        ofaVar = this;
                        ko7Var2 = ko7Var;
                        ((mr2) ofaVar.b).B(vgcVar);
                        ko7Var2.f(null);
                        return vgcVar;
                    }
                    return sz2Var;
                }
            }
            if (((mr2) this.b).v() instanceof jt5) {
            }
        } catch (Throwable th3) {
            ko7 ko7Var4 = ko7Var;
            th = th3;
            ko7Var2 = ko7Var4;
            ko7Var2.f(null);
            throw th;
        }
        py9Var = new py9(this, xy2Var);
        Object obj2 = py9Var.c;
        i = py9Var.e;
        vgc vgcVar2 = vgc.a;
        sz2 sz2Var2 = sz2.a;
        if (i != 0) {
        }
    }

    public final vh0 G(List list) {
        vh0 vh0Var;
        HashMap hashMap = (HashMap) this.c;
        ArrayList g = g(list);
        if (g.size() < 2) {
            return (vh0) oye.a(g, null);
        }
        Collections.sort(g, new ta((byte) 8));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((vh0) g.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= g.size()) {
                break;
            }
            vh0 vh0Var2 = (vh0) g.get(i3);
            if (i2 == vh0Var2.c) {
                arrayList.add(new Pair(vh0Var2.b, Integer.valueOf(vh0Var2.d)));
                i3++;
            } else if (arrayList.size() == 1) {
                return (vh0) g.get(0);
            }
        }
        vh0 vh0Var3 = (vh0) hashMap.get(arrayList);
        if (vh0Var3 != null) {
            return vh0Var3;
        }
        List subList = g.subList(0, arrayList.size());
        int i4 = 0;
        for (int i5 = 0; i5 < subList.size(); i5++) {
            i4 += ((vh0) subList.get(i5)).d;
        }
        int nextInt = ((Random) this.d).nextInt(i4);
        int i6 = 0;
        while (true) {
            if (i >= subList.size()) {
                vh0Var = (vh0) oye.b(subList);
                break;
            }
            vh0Var = (vh0) subList.get(i);
            i6 += vh0Var.d;
            if (nextInt < i6) {
                break;
            }
            i++;
        }
        hashMap.put(arrayList, vh0Var);
        return vh0Var;
    }

    public final synchronized void H(Exception exc) {
        CountDownLatch countDownLatch = (CountDownLatch) this.a;
        if (countDownLatch == null || ((ArrayList) this.b) == null) {
            throw new IllegalStateException("Cannot set exception before awaiting!");
        }
        if (((Exception) this.d) == null) {
            this.d = exc;
        }
        countDownLatch.countDown();
    }

    public final Bundle I(String str, Bundle bundle) {
        HashMap hashMap = (HashMap) this.c;
        return bundle != null ? (Bundle) hashMap.put(str, bundle) : (Bundle) hashMap.remove(str);
    }

    public final synchronized void J(eva evaVar, Socket socket) {
        ArrayList arrayList;
        if (((CountDownLatch) this.a) == null || (arrayList = (ArrayList) this.b) == null) {
            throw new IllegalStateException("Cannot set socket before awaiting!");
        }
        if (((Socket) this.c) == null) {
            this.c = socket;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                eva evaVar2 = (eva) obj;
                if (evaVar2 != evaVar) {
                    evaVar2.a(new InterruptedException());
                    evaVar2.interrupt();
                }
            }
        } else {
            try {
                socket.close();
            } catch (IOException unused) {
            }
        }
        ((CountDownLatch) this.a).countDown();
    }

    @Override // ot7
    public final void a() {
        co7 co7Var = (co7) this.c;
        if (((nt7) this.b) == null) {
            return;
        }
        ofa ofaVar = (ofa) this.d;
        if (ofaVar != null) {
            ofaVar.a();
            this.d = null;
        }
        int i = co7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            rt7 rt7Var = (rt7) this.a;
            nt7 nt7Var = (nt7) this.b;
            if (i2 < 0 || i2 >= co7Var.b) {
                zf6.g(co7Var.b - 1, io9.l(i2, "Index ", " must be in 0.."));
                return;
            }
            rt7Var.n(nt7Var, co7Var.a[i2]);
        }
        co7Var.b = 0;
        this.a = null;
        this.b = null;
    }

    public final ofa b(int i) {
        if (((nt7) this.b) == null) {
            return this;
        }
        co7 co7Var = (co7) this.c;
        int i2 = co7Var.b + 1;
        int[] iArr = co7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            co7Var.a = iArr;
        }
        int i3 = co7Var.b;
        iArr[i3] = i;
        co7Var.b = i3 + 1;
        ((rt7) this.a).a((nt7) this.b, i);
        return this;
    }

    public final void c(is4 is4Var) {
        if (((ArrayList) this.a).contains(is4Var)) {
            ol4.h(is4Var, "Fragment already added: ");
            return;
        }
        synchronized (((ArrayList) this.a)) {
            ((ArrayList) this.a).add(is4Var);
        }
        is4Var.w = true;
    }

    @Override // zh9
    public final void d() {
        pl.f3(new uh9((e) this.a, (Context) this.b, (hvb) this.c, (hi9) this.d, (byte) 2), 200L);
    }

    public final ofa e(int i) {
        if (((nt7) this.b) == null) {
            return this;
        }
        ofa ofaVar = (ofa) this.d;
        if (ofaVar == null) {
            ofaVar = new ofa(rt7.e(), (nt7) this.b);
            this.d = ofaVar;
        }
        ofaVar.b(i);
        return this;
    }

    @Override // zh9
    public final void f() {
        pl.f3(new qy8((e) this.a, (hi9) this.d, (byte) 29), 200L);
    }

    public final ArrayList g(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = (HashMap) this.a;
        E(elapsedRealtime, hashMap);
        HashMap hashMap2 = (HashMap) this.b;
        E(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            vh0 vh0Var = (vh0) list.get(i);
            if (!hashMap.containsKey(vh0Var.b) && !hashMap2.containsKey(Integer.valueOf(vh0Var.c))) {
                arrayList.add(vh0Var);
            }
        }
        return arrayList;
    }

    public final p40 h() {
        d47 d47Var;
        if (!((nzb) this.c).p() && (d47Var = (d47) this.d) != null) {
            q4f.f(((nzb) this.c).b(d47Var.a) != -1);
        }
        return new p40(this);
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
    public final Object i(xy2 xy2Var) {
        o93 o93Var;
        int i;
        j83 j83Var;
        na3 na3Var = (na3) this.d;
        if (xy2Var instanceof o93) {
            o93Var = (o93) xy2Var;
            int i2 = o93Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                o93Var.d = i2 - TLObject.FLAG_31;
                Object obj = o93Var.b;
                i = o93Var.d;
                if (i != 0) {
                    e6f.b(obj);
                    List list = (List) this.c;
                    sz2 sz2Var = sz2.a;
                    if (list == null || list.isEmpty()) {
                        o93Var.a = this;
                        o93Var.d = 1;
                        obj = na3Var.h(false, o93Var);
                    } else {
                        rv5 c = na3Var.c();
                        r93 r93Var = new r93(na3Var, this, null);
                        o93Var.a = this;
                        o93Var.d = 2;
                        obj = c.c(r93Var, o93Var);
                    }
                    return sz2Var;
                }
                if (i == 1) {
                    this = o93Var.a;
                    e6f.b(obj);
                    j83Var = (j83) obj;
                } else {
                    if (i != 2) {
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = o93Var.a;
                    e6f.b(obj);
                    j83Var = (j83) obj;
                }
                ((na3) this.d).h.J(j83Var);
                return vgc.a;
            }
        }
        o93Var = new o93(this, xy2Var);
        Object obj2 = o93Var.b;
        i = o93Var.d;
        if (i != 0) {
        }
        ((na3) this.d).h.J(j83Var);
        return vgc.a;
    }

    @Override // xv4
    public final void j(Throwable th) {
        ((a47) this.d).c.remove((f17) this.a);
        d7f.a((jo5) this.c);
    }

    public final void k(long[] jArr, long j) {
        if (j - jArr[3] >= 2000) {
            HashSet hashSet = (HashSet) this.b;
            StringBuilder sb = new StringBuilder();
            byte b = 0;
            sb.append(jArr[0]);
            sb.append(":");
            sb.append(jArr[1]);
            if (hashSet.add(sb.toString())) {
                ge geVar = (ge) this.c;
                long j2 = jArr[0];
                int i = (int) jArr[1];
                long j3 = jArr[3];
                int i2 = geVar.b;
                TLRPC.Chat M0 = kh7.s1(i2).M0(Long.valueOf(-j2));
                jd4 jd4Var = new jd4(j2, (M0 == null || M0.min) ? 0L : M0.access_hash, i, "list_view", null, "chat_list", null, gd4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j3) / 1000)), Utilities.b.nextLong());
                jd4Var.i = Integer.valueOf((int) (j - j3));
                String i3 = gd4.i(i2);
                if (i3 != null) {
                    gd4.e.postRunnable(new zc4(i3, jd4Var, b));
                }
            }
        }
    }

    @Override // bmb
    public final /* synthetic */ rlb l(int i, int i2, byte[] bArr) {
        return io9.c(this, bArr, i2);
    }

    @Override // bmb
    public final void m(byte[] bArr, int i, int i2, amb ambVar, kv2 kv2Var) {
        l63 l63Var;
        int i3;
        int i4;
        int i5;
        int D;
        md8 md8Var = (md8) this.c;
        int[] iArr = md8Var.b;
        l48 l48Var = md8Var.a;
        l48 l48Var2 = (l48) this.b;
        l48 l48Var3 = (l48) this.a;
        l48Var3.L(i + i2, bArr);
        l48Var3.N(i);
        Inflater inflater = (Inflater) this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        if (wjc.R(l48Var3, l48Var2, inflater)) {
            l48Var3.L(l48Var2.c, l48Var2.a);
        }
        int i6 = 0;
        md8Var.d = 0;
        md8Var.e = 0;
        md8Var.f = 0;
        md8Var.g = 0;
        md8Var.h = 0;
        md8Var.i = 0;
        l48Var.K(0);
        md8Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (l48Var3.a() >= 3) {
            int i7 = l48Var3.c;
            int A = l48Var3.A();
            int H = l48Var3.H();
            int i8 = l48Var3.b + H;
            if (i8 > i7) {
                l48Var3.N(i7);
                i3 = i6;
                l63Var = null;
            } else {
                char c = 128;
                if (A != 128) {
                    switch (A) {
                        case 20:
                            if (H % 5 == 2) {
                                l48Var3.O(2);
                                Arrays.fill(iArr, i6);
                                int i9 = H / 5;
                                int i10 = i6;
                                while (i10 < i9) {
                                    int A2 = l48Var3.A();
                                    char c2 = c;
                                    double A3 = l48Var3.A();
                                    double A4 = l48Var3.A() - 128;
                                    double A5 = l48Var3.A() - 128;
                                    iArr[A2] = (l48Var3.A() << 24) | (wjc.i((int) ((1.402d * A4) + A3), 0, rt7.d4) << 16) | (wjc.i((int) ((A3 - (0.34414d * A5)) - (A4 * 0.71414d)), 0, rt7.d4) << 8) | wjc.i((int) ((A5 * 1.772d) + A3), 0, rt7.d4);
                                    i10++;
                                    c = c2;
                                    md8Var = md8Var;
                                }
                                md8Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                l48Var3.O(3);
                                int i11 = H - 4;
                                if (((l48Var3.A() & 128) != 0 ? 1 : i6) != 0) {
                                    if (i11 >= 7 && (D = l48Var3.D()) >= 4) {
                                        md8Var.h = l48Var3.H();
                                        md8Var.i = l48Var3.H();
                                        l48Var.K(D - 4);
                                        i11 = H - 11;
                                    }
                                }
                                int i12 = l48Var.b;
                                int i13 = l48Var.c;
                                if (i12 < i13 && i11 > 0) {
                                    int min = Math.min(i11, i13 - i12);
                                    l48Var3.k(i12, min, l48Var.a);
                                    l48Var.N(i12 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                md8Var.d = l48Var3.H();
                                md8Var.e = l48Var3.H();
                                l48Var3.O(11);
                                md8Var.f = l48Var3.H();
                                md8Var.g = l48Var3.H();
                                break;
                            }
                            break;
                    }
                    l63Var = null;
                    i3 = 0;
                } else {
                    if (md8Var.d == 0 || md8Var.e == 0 || md8Var.h == 0 || md8Var.i == 0 || (i4 = l48Var.c) == 0 || l48Var.b != i4 || !md8Var.c) {
                        l63Var = null;
                    } else {
                        l48Var.N(0);
                        int i14 = md8Var.h * md8Var.i;
                        int[] iArr2 = new int[i14];
                        int i15 = 0;
                        while (i15 < i14) {
                            int A6 = l48Var.A();
                            if (A6 != 0) {
                                i5 = i15 + 1;
                                iArr2[i15] = iArr[A6];
                            } else {
                                int A7 = l48Var.A();
                                if (A7 != 0) {
                                    i5 = ((A7 & 64) == 0 ? A7 & 63 : ((A7 & 63) << 8) | l48Var.A()) + i15;
                                    Arrays.fill(iArr2, i15, i5, (A7 & 128) == 0 ? iArr[0] : iArr[l48Var.A()]);
                                }
                            }
                            i15 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, md8Var.h, md8Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = md8Var.f;
                        float f3 = md8Var.d;
                        float f4 = f2 / f3;
                        float f5 = md8Var.g;
                        float f6 = md8Var.e;
                        l63Var = new l63(null, null, null, createBitmap, f5 / f6, 0, 0, f4, 0, TLObject.FLAG_31, -3.4028235E38f, md8Var.h / f3, md8Var.i / f6, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                    }
                    i3 = 0;
                    md8Var.d = 0;
                    md8Var.e = 0;
                    md8Var.f = 0;
                    md8Var.g = 0;
                    md8Var.h = 0;
                    md8Var.i = 0;
                    l48Var.K(0);
                    md8Var.c = false;
                }
                l48Var3.N(i8);
            }
            if (l63Var != null) {
                arrayList.add(l63Var);
            }
            i6 = i3;
        }
        kv2Var.accept(new o63(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // zh9
    public final void n() {
        e eVar = (e) this.a;
        eVar.showDialog(new mr8(eVar, 3, true));
    }

    public final is4 o(String str) {
        yt4 yt4Var = (yt4) ((HashMap) this.b).get(str);
        if (yt4Var != null) {
            return yt4Var.c;
        }
        return null;
    }

    @Override // xv4
    public final void onSuccess(Object obj) {
        d17 d17Var = (d17) obj;
        jo5 jo5Var = (jo5) this.c;
        g27 g27Var = (g27) this.b;
        a47 a47Var = (a47) this.d;
        CopyOnWriteArraySet copyOnWriteArraySet = a47Var.c;
        z17 z17Var = a47Var.b;
        f17 f17Var = (f17) this.a;
        copyOnWriteArraySet.remove(f17Var);
        boolean z = false;
        try {
            if (!g27Var.i()) {
                t37 t37Var = (t37) f17Var.e;
                t37Var.getClass();
                IBinder asBinder = t37Var.a.asBinder();
                d17Var.getClass();
                if (z17Var.Y(f17Var)) {
                    qnd.f("MediaSessionStub", "Controller " + f17Var + " has sent connection request multiple times");
                }
                z17Var.e(asBinder, f17Var, d17Var.a, d17Var.b);
                uz0 S = z17Var.S(f17Var);
                if (S == null) {
                    qnd.f("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    g27Var.t();
                    bn8 bn8Var = g27Var.t;
                    xm8 xm8Var = g27Var.s;
                    g27Var.t();
                    mm8 mm8Var = d17Var.b;
                    xm8 a0 = a47Var.a0(a47Var.b0(xm8Var));
                    if (z17Var.Y(f17Var)) {
                        nzb nzbVar = a0.j;
                        r9c r9cVar = a0.F;
                        z17Var.F0();
                        qu2 qu2Var = (qu2) ((ct) z17Var.c).get(f17Var);
                        if (qu2Var != null) {
                            qu2Var.h = nzbVar;
                            qu2Var.i = r9cVar;
                        }
                    }
                    MediaSession.Token token = ((o17) g27Var.h.p.b).c.b;
                    g27Var.t();
                    rs5 rs5Var = d17Var.c;
                    if (rs5Var == null) {
                        g27Var.t();
                        rs5Var = g27Var.y;
                    }
                    rs5 rs5Var2 = d17Var.d;
                    if (rs5Var2 == null) {
                        g27Var.t();
                        rs5Var2 = g27Var.z;
                    }
                    g27Var.t();
                    rs5 rs5Var3 = rs5Var;
                    yf9 yf9Var = g27Var.r;
                    rs5 rs5Var4 = rs5Var2;
                    cga cgaVar = d17Var.a;
                    mm8 q = bn8Var.q();
                    Bundle bundle = new Bundle(g27Var.j.a.d);
                    Bundle bundle2 = d17Var.e;
                    if (bundle2 == null) {
                        g27Var.t();
                        bundle2 = g27Var.A;
                    }
                    tu2 tu2Var = new tu2(a47Var, rs5Var3, rs5Var4, yf9Var, cgaVar, mm8Var, q, bundle, bundle2, a0, token);
                    if (!g27Var.i()) {
                        try {
                            ((io5) jo5Var).a(S.d(), tu2Var.a(f17Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (!z) {
                            d7f.a(jo5Var);
                            return;
                        } else {
                            if (g27Var.x && g27.j(f17Var)) {
                                return;
                            }
                            g27Var.e.getClass();
                            return;
                        }
                    }
                }
            }
            d7f.a(jo5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                d7f.a(jo5Var);
            }
            throw th;
        }
    }

    @Override // bmb
    public final int p() {
        return 2;
    }

    public final is4 q(String str) {
        for (yt4 yt4Var : ((HashMap) this.b).values()) {
            if (yt4Var != null) {
                is4 is4Var = yt4Var.c;
                if (!str.equals(is4Var.e)) {
                    is4Var = is4Var.M.c.q(str);
                }
                if (is4Var != null) {
                    return is4Var;
                }
            }
        }
        return null;
    }

    public final ymb r(g9 g9Var) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ymb ymbVar = (ymb) arrayList.get(i);
            if (ymbVar != null && ymbVar.b == g9Var) {
                return ymbVar;
            }
        }
        ymb ymbVar2 = new ymb((Context) this.b, g9Var);
        arrayList.add(ymbVar2);
        return ymbVar2;
    }

    public final ArrayList s() {
        ArrayList arrayList = new ArrayList();
        for (yt4 yt4Var : ((HashMap) this.b).values()) {
            if (yt4Var != null) {
                arrayList.add(yt4Var);
            }
        }
        return arrayList;
    }

    public final ArrayList t() {
        ArrayList arrayList = new ArrayList();
        for (yt4 yt4Var : ((HashMap) this.b).values()) {
            if (yt4Var != null) {
                arrayList.add(yt4Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final List u() {
        ArrayList arrayList;
        if (((ArrayList) this.a).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.a)) {
            arrayList = new ArrayList((ArrayList) this.a);
        }
        return arrayList;
    }

    public final boolean w(Context context) {
        if (((Boolean) this.c) == null) {
            this.c = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!((Boolean) this.b).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.c).booleanValue();
    }

    public final boolean x(Context context) {
        Boolean bool = (Boolean) this.b;
        if (bool == null) {
            bool = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
            this.b = bool;
        }
        if (!bool.booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.b).booleanValue();
    }

    public final void y(yt4 yt4Var) {
        is4 is4Var = yt4Var.c;
        String str = is4Var.e;
        HashMap hashMap = (HashMap) this.b;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(is4Var.e, yt4Var);
        if (lt4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + is4Var);
        }
    }

    public final void z(yt4 yt4Var) {
        HashMap hashMap = (HashMap) this.b;
        is4 is4Var = yt4Var.c;
        if (is4Var.T) {
            ((ot4) this.d).f(is4Var);
        }
        if (hashMap.get(is4Var.e) == yt4Var && ((yt4) hashMap.put(is4Var.e, null)) != null && lt4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + is4Var);
        }
    }

    @Override // bmb
    public final void reset() {
    }

    public /* synthetic */ ofa(Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public ofa(byte b) {
        switch (b) {
            case 3:
                Random random = new Random();
                this.c = new HashMap();
                this.d = random;
                this.a = new HashMap();
                this.b = new HashMap();
                break;
            case 6:
                this.a = new ArrayList();
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            case 12:
                this.a = new l48();
                this.b = new l48();
                this.c = new md8();
                break;
            default:
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = new ArrayDeque();
                break;
        }
    }

    public ofa(mr4 mr4Var) {
        this.a = mr4Var;
        this.b = null;
        this.c = nzb.a;
        this.d = null;
    }

    public ofa(rt7 rt7Var, nt7 nt7Var) {
        co7 co7Var = new co7();
        co7Var.a = new int[16];
        this.c = co7Var;
        this.a = rt7Var;
        this.b = nt7Var;
    }
}
