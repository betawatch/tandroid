// default package

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class kq6 implements t18, cs, v8a, an0, cua, tm7, s97, rg9, mu1, vh8, ok, zx3, fi9, hoe, SuccessContinuation, oba, kh6 {
    public static kq6 d;
    public final /* synthetic */ byte a;
    public final Object b;
    public static final Object c = new Object();
    public static final lth e = new lth(1);

    public kq6(byte b) {
        yzh yzhVar;
        this.a = b;
        switch (b) {
            case 2:
                if (Build.VERSION.SDK_INT < 26) {
                    this.b = new w4(this);
                    break;
                } else {
                    this.b = new x4(this);
                    break;
                }
            case 28:
                this.b = new iab(h7f.b);
                break;
            default:
                try {
                    yzhVar = (yzh) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    yzhVar = e;
                }
                yzh[] yzhVarArr = {lth.b, yzhVar};
                pyh pyhVar = new pyh();
                pyhVar.a = yzhVarArr;
                Charset charset = buh.a;
                this.b = pyhVar;
                break;
        }
    }

    public static Task F(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        zkg.a(1, new ay4((Object) callable, (Object) taskCompletionSource, (byte) 21));
        return taskCompletionSource.getTask();
    }

    public static kq6 w() {
        kq6 kq6Var;
        synchronized (c) {
            kq6Var = d;
            if (kq6Var == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                kq6 kq6Var2 = new kq6(handlerThread.getLooper());
                d = kq6Var2;
                kq6Var = kq6Var2;
            }
        }
        return kq6Var;
    }

    public final void A() {
        d65 d65Var;
        kt0 kt0Var = (kt0) this.b;
        gt0 gt0Var = kt0Var.n;
        d65Var = ((e) kt0Var).glassEngine;
        d65Var.g();
        p8a p8aVar = kt0Var.c;
        if (p8aVar != null) {
            p8aVar.invalidate();
        }
        if (kt0Var.s == null) {
            nm.r(gt0Var);
            nm.i3(gt0Var, 300L);
        }
    }

    @Override // fi9
    public final boolean B(int i) {
        return ((ChatAttachAlertPhotoLayout) this.b).V.d(i) == 0;
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        ((ex1) this.b).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }

    public boolean D(int i, int i2, Bundle bundle) {
        return false;
    }

    @Override // an0
    public final int D0() {
        return 0;
    }

    @Override // kh6
    public final void E(nh6 nh6Var, long j, long j2) {
        long j3;
        w88 w88Var = (w88) nh6Var;
        j83 j83Var = (j83) this.b;
        hh6 hh6Var = new hh6(w88Var.a, w88Var.b, j);
        vbb vbbVar = w88Var.d;
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        j83Var.n.getClass();
        j83Var.r.q(ih6Var, w88Var.c);
        a83 a83Var = (a83) w88Var.f;
        a83 a83Var2 = j83Var.J;
        int size = a83Var2 == null ? 0 : a83Var2.l.size();
        long j4 = a83Var.b(0).b;
        int i = 0;
        while (i < size && j83Var.J.b(i).b < j4) {
            i++;
        }
        if (a83Var.d) {
            if (size - i > a83Var.l.size()) {
                tgg.g("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = j83Var.P;
                j3 = -9223372036854775807L;
                if (j5 == -9223372036854775807L || a83Var.h * 1000 > j5) {
                    j83Var.O = 0;
                } else {
                    tgg.g("DashMediaSource", "Loaded stale dynamic manifest: " + a83Var.h + ", " + j83Var.P);
                }
            }
            int i2 = j83Var.O;
            j83Var.O = i2 + 1;
            if (i2 < j83Var.n.f(w88Var.c)) {
                j83Var.I.postDelayed(j83Var.w, Math.min((j83Var.O - 1) * 1000, 5000));
                return;
            } else {
                j83Var.H = new rm2();
                return;
            }
        }
        j3 = -9223372036854775807L;
        j83Var.J = a83Var;
        j83Var.K &= a83Var.d;
        j83Var.L = j - j2;
        j83Var.M = j;
        j83Var.Q += i;
        Uri uri = w88Var.b.a;
        synchronized (j83Var.u) {
            yr4 listIterator = j83Var.B.listIterator(0);
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                }
                if (uri.equals(((nj6) listIterator.next()).a)) {
                    if (a83Var.m.isEmpty()) {
                        j83Var.B = fv5.u(new nj6(o5h.a(w88Var.d.c)));
                    } else {
                        j83Var.B = a83Var.m;
                    }
                }
            }
        }
        a83 a83Var3 = j83Var.J;
        if (!a83Var3.d || j83Var.N != j3) {
            j83Var.z(true);
            return;
        }
        i5 i5Var = a83Var3.i;
        if (i5Var == null) {
            j83Var.w();
            return;
        }
        String str = i5Var.b;
        if (Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") || Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
            try {
                j83Var.N = lbf.a0(i5Var.c) - j83Var.M;
                j83Var.z(true);
                return;
            } catch (u88 e2) {
                j83Var.y(e2);
                return;
            }
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            j83Var.A(i5Var, new i83());
            return;
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            j83Var.A(i5Var, new d5i((byte) 17));
        } else if (Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") || Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
            j83Var.w();
        } else {
            j83Var.y(new IOException("Unsupported UTC timing scheme"));
        }
    }

    @Override // cua
    public final float E0() {
        int h;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                h = di0.h(((t81) obj).T);
                break;
            default:
                h = di0.h(((zk1) obj).X0);
                break;
        }
        return h50.d(9.66f, h, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r6.a > r2.a) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G(gab gabVar) {
        Object obj;
        Object obj2;
        gabVar.getClass();
        iab iabVar = (iab) this.b;
        do {
            Object objectVolatile = ny.a.getObjectVolatile(iabVar, iab.e);
            obj = yhg.a;
            obj2 = objectVolatile;
            if (objectVolatile == obj) {
                obj2 = null;
            }
            gab gabVar2 = (gab) obj2;
            if (!(gabVar2 instanceof ef9 ? true : vy5.a(gabVar2, h7f.b))) {
                if (!(gabVar2 instanceof l83)) {
                    if (!(gabVar2 instanceof om4)) {
                        throw new wr2();
                    }
                }
                if (obj2 == null) {
                    obj2 = obj;
                }
                if (gabVar2 != null) {
                    obj = gabVar2;
                }
            }
            gabVar2 = gabVar;
            if (obj2 == null) {
            }
            if (gabVar2 != null) {
            }
        } while (!iabVar.d(obj2, obj));
    }

    @Override // cua
    public final int I0() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                return ((t81) obj).U;
            default:
                zk1 zk1Var = (zk1) obj;
                return zk1Var.Y0 + zk1Var.Z0;
        }
    }

    @Override // fi9
    public final boolean K0(int i) {
        bw6 N = ((ChatAttachAlertPhotoLayout) this.b).V.N(i);
        return N != null && ChatAttachAlertPhotoLayout.V1.containsKey(Integer.valueOf(N.C));
    }

    @Override // an0
    public final int N1() {
        qd0 qd0Var = (qd0) this.b;
        nn0 nn0Var = qd0Var.e0;
        return yle.q1(qd0Var.f0, nn0Var.a(nn0Var.b));
    }

    @Override // an0
    public final int O0() {
        qd0 qd0Var = (qd0) this.b;
        nn0 nn0Var = qd0Var.e0;
        return so2.f(qd0Var.f0, 352321535, nn0Var.a(nn0Var.d));
    }

    @Override // an0
    public final float Q0() {
        return -1.0f;
    }

    @Override // kh6
    public final void R(nh6 nh6Var, long j, long j2, int i) {
        w88 w88Var = (w88) nh6Var;
        j83 j83Var = (j83) this.b;
        hh6 hh6Var = new hh6(w88Var.a, w88Var.b, j);
        if (i != 0) {
            vbb vbbVar = w88Var.d;
            hh6Var.d = vbbVar.c;
            hh6Var.e = vbbVar.d;
            hh6Var.f = j2;
            hh6Var.g = vbbVar.b;
        }
        j83Var.r.v(new ih6(hh6Var), w88Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override // an0
    public final float R0() {
        return -1.0f;
    }

    @Override // hoe
    public final boolean a() {
        return ((ig2) this.b).F1;
    }

    @Override // s97
    public final void c(p97 p97Var, t97 t97Var) {
        ((we1) this.b).f.removeCallbacksAndMessages(p97Var);
    }

    @Override // rg9
    public final void e(float f, float f2, int i, View view) {
        dc7 messageObject;
        kh1 kh1Var = (kh1) this.b;
        HashSet hashSet = kh1Var.u0;
        if ((view instanceof pm1) && (messageObject = ((pm1) view).getMessageObject()) != null) {
            long j = messageObject.J0;
            if (j != -1) {
                if (hashSet.contains(Long.valueOf(j))) {
                    hashSet.remove(Long.valueOf(messageObject.J0));
                } else {
                    hashSet.add(Long.valueOf(messageObject.J0));
                }
                kh1Var.i1(true);
                kh1Var.W0();
                kh1Var.I.f();
                return;
            }
        }
        kh1Var.U0(view, f, f2);
    }

    @Override // v8a
    public final int f0() {
        ky kyVar = (ky) this.b;
        return kyVar.c - kyVar.b;
    }

    public v4 g(int i) {
        return null;
    }

    @Override // v8a
    public final CharSequence getContentDescription() {
        ky kyVar = (ky) this.b;
        return String.valueOf(Math.round((kyVar.a.getProgress() * (kyVar.c - r0)) + kyVar.b));
    }

    public v4 h(int i) {
        return null;
    }

    @Override // kh6
    public final void i(nh6 nh6Var, long j, long j2, boolean z) {
        ((j83) this.b).x((w88) nh6Var, j, j2);
    }

    public final gab j() {
        Object objectVolatile = ny.a.getObjectVolatile((iab) this.b, iab.e);
        if (objectVolatile == yhg.a) {
            objectVolatile = null;
        }
        return (gab) objectVolatile;
    }

    @Override // s97
    public final void k(p97 p97Var, t97 t97Var) {
        we1 we1Var = (we1) this.b;
        Handler handler = we1Var.f;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = we1Var.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (p97Var == ((ve1) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new ue1(this, i2 < arrayList.size() ? (ve1) arrayList.get(i2) : null, t97Var, p97Var), p97Var, SystemClock.uptimeMillis() + 200);
    }

    @Override // an0
    public final int k0() {
        qd0 qd0Var = (qd0) this.b;
        nn0 nn0Var = qd0Var.e0;
        return so2.f(qd0Var.f0, 553648127, nn0Var.a(nn0Var.c));
    }

    @Override // an0
    public final int l() {
        qd0 qd0Var = (qd0) this.b;
        nn0 nn0Var = qd0Var.e0;
        return yle.q1(qd0Var.f0, nn0Var.a(nn0Var.e));
    }

    @Override // fi9
    public final void m0(View view, boolean z) {
        if (z == ((ChatAttachAlertPhotoLayout) this.b).c0 && (view instanceof ei8)) {
            ei8 ei8Var = (ei8) view;
            ei8Var.y.h(ei8Var);
        }
    }

    @Override // tm7
    public final void n(boolean z) {
        lr5 lr5Var;
        lr5 lr5Var2;
        lr5 lr5Var3;
        lr5 lr5Var4;
        ea1 ea1Var = (ea1) this.b;
        ea1Var.finishFragment();
        lr5Var = ((e) ea1Var).parentLayout;
        if (lr5Var != null) {
            lr5Var2 = ((e) ea1Var).parentLayout;
            if (lr5Var2.getFragmentStack().size() >= 2) {
                lr5Var3 = ((e) ea1Var).parentLayout;
                List fragmentStack = lr5Var3.getFragmentStack();
                lr5Var4 = ((e) ea1Var).parentLayout;
                e eVar = (e) fragmentStack.get(lr5Var4.getFragmentStack().size() - 2);
                if (eVar instanceof yv1) {
                    ((yv1) eVar).q6(ea1Var.T, ea1Var.U + 86400, z);
                    return;
                }
                return;
            }
        }
        yv1 yv1Var = ea1Var.R;
        if (yv1Var != null) {
            yv1Var.q6(ea1Var.T, ea1Var.U + 86400, z);
        }
    }

    @Override // v8a
    public final void o(boolean z, float f) {
        ky kyVar = (ky) this.b;
        int round = Math.round(((kyVar.c - r6) * f) + kyVar.b);
        if (round != apa.V0) {
            apa.V0 = round;
            SharedPreferences.Editor edit = mk7.g1().edit();
            edit.putInt("iv_font_size", apa.V0);
            edit.commit();
            kyVar.f.y0[0].getAdapter().H.clear();
            l lVar = kyVar.f;
            for (int i = 0; i < 2; i++) {
                lVar.y0[i].c.f();
                my myVar = lVar.y0[i].c;
                ArrayList arrayList = myVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i2);
                    if (pageBlock != null) {
                        pageBlock.cachedWidth = 0;
                        pageBlock.cachedHeight = 0;
                    }
                }
                Utilities.e.a(myVar.P);
                Utilities.e.c(myVar.P, 100L);
            }
            kyVar.invalidate();
        }
    }

    @Override // kh6
    public final lh6 o0(nh6 nh6Var, long j, long j2, IOException iOException, int i) {
        int size;
        int i2;
        nj6 nj6Var;
        w88 w88Var = (w88) nh6Var;
        j83 j83Var = (j83) this.b;
        hh6 hh6Var = new hh6(w88Var.a, w88Var.b, j);
        vbb vbbVar = w88Var.d;
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        ne neVar = new ne((Object) iOException, i, (byte) 7);
        synchronized (j83Var.u) {
            size = j83Var.B.size();
            yr4 listIterator = j83Var.B.listIterator(0);
            i2 = 0;
            while (listIterator.hasNext()) {
                Long l = (Long) j83Var.A.get(((nj6) listIterator.next()).b);
                if (l != null && l.longValue() > j) {
                    i2++;
                }
            }
        }
        fh6 fh6Var = new fh6(false, size, i2, 1, 0);
        j83Var.n.getClass();
        gh6 e2 = d8i.e(fh6Var, neVar);
        if (e2 != null && e2.a == 1) {
            Uri uri = w88Var.b.a;
            synchronized (j83Var.u) {
                yr4 listIterator2 = j83Var.B.listIterator(0);
                while (true) {
                    if (!listIterator2.hasNext()) {
                        nj6Var = null;
                        break;
                    }
                    nj6Var = (nj6) listIterator2.next();
                    if (uri.equals(nj6Var.a)) {
                        break;
                    }
                }
                if (nj6Var != null) {
                    j83Var.A.put(nj6Var.b, Long.valueOf(e2.b + j));
                }
            }
            if (nj6Var != null) {
                j83Var.I.postDelayed(j83Var.w, 0L);
                j83Var.r.t(ih6Var, w88Var.c, iOException, true);
                j83Var.n.getClass();
                return d57.y;
            }
        }
        j83Var.n.getClass();
        long g = d8i.g(neVar);
        lh6 lh6Var = g == -9223372036854775807L ? d57.H : new lh6(0, g);
        boolean a = lh6Var.a();
        j83Var.r.t(ih6Var, w88Var.c, iOException, !a);
        if (!a) {
            j83Var.n.getClass();
        }
        return lh6Var;
    }

    @Override // hoe
    public final boolean p() {
        return true;
    }

    public final int q(boolean z) {
        w22 w22Var = (w22) this.b;
        int i = w22Var.o() ? w22Var.F3 : w22Var.E3;
        if (i <= 0) {
            i = mk7.f1().getInt(w22Var.o() ? "kbd_height_land3" : "kbd_height", nm.M(200.0f));
        }
        int i2 = i + w22Var.W.e;
        if (z) {
            i2 += nm.M(200.0f);
        }
        int i3 = w22Var.k0;
        if (i3 <= 0) {
            return i2;
        }
        ay3 j0 = w22Var.j0();
        return Math.max(nm.M(100.0f), Math.min(i2, ((i3 - w22Var.W.c) - w22Var.N0()) - (j0 != null ? j0.getMeasuredHeight() : 0)));
    }

    @Override // fi9
    public final void s(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        chatAttachAlertPhotoLayout.d0 = z ? (byte) 1 : (byte) 0;
        chatAttachAlertPhotoLayout.T.j1(true);
    }

    @Override // hoe
    public final void t(boolean z) {
        ig2 ig2Var = (ig2) this.b;
        yv1 yv1Var = ig2Var.t1;
        ig2Var.F1 = !ig2Var.F1;
        if (ig2Var.E1 != null) {
            ig2Var.H1 = true;
            yv1Var.B7 = true;
            m4d m4dVar = ig2Var.F0() ? null : ig2Var.q1.g;
            y24 y24Var = ig2Var.E1.a;
            boolean z2 = y24Var.a;
            wv1 wv1Var = ig2Var.q1;
            if (z2) {
                wv1Var.s(null, m4dVar, z, Boolean.valueOf(ig2Var.F1), false);
            } else {
                wv1Var.s(y24Var, m4dVar, z, Boolean.valueOf(ig2Var.F1), false);
            }
            yv1Var.B7 = false;
        }
    }

    @Override // vh8
    public final void t0() {
        try {
            Intent intent = new Intent();
            intent.setType("video/*");
            intent.setAction("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
            Intent intent2 = new Intent("android.intent.action.PICK");
            intent2.setType("image/*");
            Intent createChooser = Intent.createChooser(intent2, null);
            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
            ((yv1) this.b).startActivityForResult(createChooser, 1);
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        ila ilaVar = (ila) obj;
        c57 c57Var = (c57) this.b;
        if (ilaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        u03 u03Var = (u03) c57Var.c;
        p03 p03Var = u03.r;
        u03Var.h();
        u03Var.m.h((e23) u03Var.e.b, null);
        u03Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    @Override // mu1
    public final void u(String str) {
        ((yv1) ((ap0) this.b).c).Da(str, false);
    }

    @Override // an0
    public final float u1() {
        return 0.0f;
    }

    @Override // an0
    public final int v1() {
        return 0;
    }

    @Override // t18
    public final b4g w1(View view, b4g b4gVar) {
        boolean z;
        int b;
        int c2;
        boolean z2;
        int d2 = b4gVar.d();
        nq nqVar = (nq) this.b;
        Context context = nqVar.e;
        int d3 = b4gVar.d();
        ActionBarContextView actionBarContextView = nqVar.H;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) nqVar.H.getLayoutParams();
            if (nqVar.H.isShown()) {
                if (nqVar.p0 == null) {
                    nqVar.p0 = new Rect();
                    nqVar.q0 = new Rect();
                }
                Rect rect = nqVar.p0;
                Rect rect2 = nqVar.q0;
                rect.set(b4gVar.b(), b4gVar.d(), b4gVar.c(), b4gVar.a());
                ViewGroup viewGroup = nqVar.N;
                Method method = akf.a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e2) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e2);
                    }
                }
                int i = rect.top;
                int i2 = rect.left;
                int i3 = rect.right;
                ViewGroup viewGroup2 = nqVar.N;
                WeakHashMap weakHashMap = cif.a;
                b4g a = vhf.a(viewGroup2);
                if (a == null) {
                    c2 = 0;
                    b = 0;
                } else {
                    b = a.b();
                    c2 = a.c();
                }
                if (marginLayoutParams.topMargin == i && marginLayoutParams.leftMargin == i2 && marginLayoutParams.rightMargin == i3) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i;
                    marginLayoutParams.leftMargin = i2;
                    marginLayoutParams.rightMargin = i3;
                    z2 = true;
                }
                if (i <= 0 || nqVar.P != null) {
                    View view2 = nqVar.P;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i4 = marginLayoutParams2.height;
                        int i5 = marginLayoutParams.topMargin;
                        if (i4 != i5 || marginLayoutParams2.leftMargin != b || marginLayoutParams2.rightMargin != c2) {
                            marginLayoutParams2.height = i5;
                            marginLayoutParams2.leftMargin = b;
                            marginLayoutParams2.rightMargin = c2;
                            nqVar.P.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    nqVar.P = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b;
                    layoutParams.rightMargin = c2;
                    nqVar.N.addView(nqVar.P, -1, layoutParams);
                }
                View view4 = nqVar.P;
                r7 = view4 != null;
                if (r7 && view4.getVisibility() != 0) {
                    View view5 = nqVar.P;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & TLObject.FLAG_13) != 0 ? context.getColor(R.color.abc_decor_view_status_guard_light) : context.getColor(R.color.abc_decor_view_status_guard));
                }
                if (!nqVar.U && r7) {
                    d3 = 0;
                }
                z = r7;
                r7 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                r7 = false;
            }
            if (r7) {
                nqVar.H.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = nqVar.P;
        if (view6 != null) {
            view6.setVisibility(z ? 0 : 8);
        }
        return cif.i(view, d2 != d3 ? b4gVar.f(b4gVar.b(), d3, b4gVar.c(), b4gVar.a()) : b4gVar);
    }

    @Override // cua
    public final void x(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                fo0 fo0Var = ((t81) obj).X;
                if (fo0Var != null && fo0Var.f != z) {
                    fo0Var.a(z, true);
                    break;
                }
                break;
            default:
                Runnable runnable = ((zk1) obj).V0;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    @Override // rg9
    public final boolean z(View view) {
        return false;
    }

    @Override // v8a
    public final void y() {
    }

    public void b(int i) {
    }

    public void d(int i) {
    }

    @Override // vh8
    public final void m(ArrayList arrayList) {
    }

    @Override // mu1
    public final void v(int i) {
    }

    @Override // mu1
    public final void f(boolean z, boolean z2) {
    }

    @Override // rg9
    public final void r(View view, float f, float f2) {
    }

    public kq6(pr5 pr5Var) {
        this.a = (byte) 8;
        ryh.h(pr5Var);
        this.b = pr5Var;
    }

    public kq6(Looper looper) {
        this.a = (byte) 0;
        yi9 yi9Var = new yi9(looper);
        Looper.getMainLooper();
        this.b = yi9Var;
    }

    public /* synthetic */ kq6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
