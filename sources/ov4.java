// default package

import android.app.Application;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.WearAuthListenerService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ov4 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public final Object c;

    public /* synthetic */ ov4(si0 si0Var, jv2 jv2Var, iv2 iv2Var) {
        this.a = (byte) 17;
        this.b = si0Var;
        this.c = jv2Var;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        tif tifVar = (tif) this.b;
        synchronized (tifVar) {
            if (iBinder == null) {
                tifVar.b("Null service connection");
                return;
            }
            try {
                tifVar.c = new pib(iBinder);
                tifVar.a = (byte) 2;
                ((ScheduledExecutorService) tifVar.f.c).execute(new aye(tifVar, (byte) 1));
            } catch (RemoteException e) {
                tifVar.b(e.getMessage());
            }
        }
    }

    private final void b() {
        lmf lmfVar = (lmf) this.c;
        tif tifVar = (tif) this.b;
        int i = lmfVar.a;
        synchronized (tifVar) {
            SparseArray sparseArray = tifVar.e;
            lmf lmfVar2 = (lmf) sparseArray.get(i);
            if (lmfVar2 != null) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                lmfVar2.c(new s40("Timed out waiting for response", null));
                tifVar.d();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0049, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004b, code lost:
    
        ((java.lang.Runnable) r10.b).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0073, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0074, code lost:
    
        r10.b = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0076, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
    
        zda.f.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.b), (java.lang.Throwable) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        boolean z = false;
        boolean z2 = false;
        while (true) {
            try {
                synchronized (((zda) this.c).b) {
                    if (!z) {
                        zda zdaVar = (zda) this.c;
                        if (zdaVar.c != 4) {
                            zdaVar.d++;
                            zdaVar.c = 4;
                            z = true;
                        }
                    }
                    Runnable runnable = (Runnable) ((zda) this.c).b.poll();
                    this.b = runnable;
                    if (runnable == null) {
                        ((zda) this.c).c = 1;
                    }
                }
                if (!z2) {
                    return;
                }
                this.b = null;
            } finally {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        a67 a67Var;
        boolean z;
        byte b = 9;
        Throwable th = null;
        int i = 0;
        switch (this.a) {
            case 0:
                nv4 nv4Var = (nv4) this.c;
                ub6 ub6Var = (ub6) this.b;
                if (ub6Var instanceof u2) {
                    u2 u2Var = (u2) ub6Var;
                    if (u2Var instanceof p2) {
                        Object obj = u2Var.a;
                        if (obj instanceof k2) {
                            th = ((k2) obj).a;
                        }
                    }
                    if (th != null) {
                        nv4Var.k(th);
                        return;
                    }
                }
                try {
                    nv4Var.onSuccess(due.a(ub6Var));
                    return;
                } catch (ExecutionException e) {
                    nv4Var.k(e.getCause());
                    return;
                } catch (Throwable th2) {
                    nv4Var.k(th2);
                    return;
                }
            case 1:
                y8 y8Var = (y8) this.b;
                b9 b9Var = (b9) this.c;
                c67 c67Var = b9Var.c;
                if (c67Var != null && (a67Var = c67Var.e) != null) {
                    a67Var.Q1(c67Var);
                }
                View view = (View) b9Var.n;
                if (view != null && view.getWindowToken() != null) {
                    if (!y8Var.b()) {
                        if (y8Var.e != null) {
                            y8Var.d(0, 0, false, false);
                        }
                    }
                    b9Var.J = y8Var;
                }
                b9Var.L = null;
                return;
            case 2:
                ((Application) this.b).unregisterActivityLifecycleCallbacks((o9) this.c);
                return;
            case 3:
                kk0 kk0Var = ((zj0) this.c).m0;
                vzd vzdVar = kk0Var.c;
                if (vzdVar == null) {
                    vzdVar = new hk0();
                    kk0Var.c = vzdVar;
                }
                vzdVar.c((ek0) this.b);
                return;
            case 4:
                bw1 bw1Var = ((mu1) this.c).b;
                if (this == bw1Var.b6) {
                    bw1Var.ub((CharSequence) this.b, false);
                    bw1Var.b6 = null;
                    return;
                }
                return;
            case 5:
                sqb sqbVar = (sqb) this.b;
                boolean z2 = sqbVar.d.h;
                sqbVar.setChecked(!z2);
                rh2 rh2Var = ((nh2) this.c).d;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = rh2Var.E;
                tL_chatBannedRights.send_media = z2;
                tL_chatBannedRights.send_gifs = z2;
                tL_chatBannedRights.send_inline = z2;
                tL_chatBannedRights.send_games = z2;
                tL_chatBannedRights.send_photos = z2;
                tL_chatBannedRights.send_videos = z2;
                tL_chatBannedRights.send_stickers = z2;
                tL_chatBannedRights.send_audios = z2;
                tL_chatBannedRights.send_docs = z2;
                tL_chatBannedRights.send_voices = z2;
                tL_chatBannedRights.send_roundvideos = z2;
                tL_chatBannedRights.embed_links = z2;
                tL_chatBannedRights.send_polls = z2;
                tL_chatBannedRights.send_reactions = z2;
                ol.W3(rh2Var.c);
                lh2 A0 = rh2Var.A0();
                rh2Var.F0();
                rh2Var.D0(A0);
                return;
            case 6:
                yd3 yd3Var = (yd3) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    wd3 wd3Var = (wd3) obj2;
                    yd3Var.B(wd3Var);
                    yd3Var.x.add(wd3Var);
                }
                arrayList.clear();
                yd3Var.v.remove(arrayList);
                return;
            case 7:
                ((t31) this.b).j();
                ((wx3) this.c).F = null;
                return;
            case 8:
                dy5 dy5Var = (dy5) this.b;
                od9 od9Var = dy5Var.e;
                hy5 hy5Var = (hy5) this.c;
                RecyclerView recyclerView = hy5Var.I;
                if (recyclerView == null || !recyclerView.H || dy5Var.w || od9Var.b() == -1) {
                    return;
                }
                wc9 itemAnimator = hy5Var.I.getItemAnimator();
                if (itemAnimator == null || !itemAnimator.k()) {
                    ArrayList arrayList2 = hy5Var.G;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        if (((dy5) arrayList2.get(i)).x) {
                            i++;
                        }
                    }
                    hy5Var.y.r(od9Var);
                    return;
                }
                hy5Var.I.post(this);
                return;
            case 9:
                ArrayList arrayList3 = (ArrayList) this.b;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    if (arrayList3.get(i2) != null && ((dg2) arrayList3.get(i2)).a != null) {
                        ((dg2) arrayList3.get(i2)).a.m(0);
                    }
                }
                ol.d3(new lr6(this, arrayList3, b));
                return;
            case 10:
                ((qq4) this.b).accept(this.c);
                return;
            case 11:
                try {
                    c();
                    return;
                } catch (Error e2) {
                    synchronized (((zda) this.c).b) {
                        ((zda) this.c).c = 1;
                        throw e2;
                    }
                }
            case 12:
                cj9 cj9Var = (cj9) this.c;
                try {
                    ((cj9) this.b).get();
                    cj9Var.k(null);
                    return;
                } catch (Exception e3) {
                    cj9Var.l(e3);
                    return;
                }
            case 13:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                bt btVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((vs) btVar.values()).iterator();
                while (it.hasNext()) {
                    ((ub6) it.next()).cancel(false);
                }
                btVar.clear();
                shortcutInfoCompatSaverImpl.h((cj9) this.b);
                return;
            case 14:
                if (((cj9) this.b).a instanceof u3) {
                    return;
                }
                try {
                    ((Runnable) this.c).run();
                    ((cj9) this.b).k(null);
                    return;
                } catch (Exception e4) {
                    ((cj9) this.b).l(e4);
                    return;
                }
            case 15:
                xb6 xb6Var = (xb6) this.b;
                wb6 wb6Var = (wb6) this.c;
                vb6 vb6Var = xb6Var.b;
                if (vb6Var != null) {
                    wb6Var.R(vb6Var.a);
                    return;
                }
                return;
            case 16:
                si0 si0Var = (si0) this.b;
                ej0 ej0Var = (ej0) this.c;
                aj0 aj0Var = (aj0) si0Var.f.c;
                dj0 dj0Var = si0Var.f;
                if (aj0Var != null) {
                    ((aj0) dj0Var.c).m(ej0Var, null, null);
                    return;
                } else {
                    gsd.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 17:
                si0 si0Var2 = (si0) this.b;
                jv2 jv2Var = (jv2) this.c;
                ej0 ej0Var2 = zud.i;
                si0Var2.y(24, 4, ej0Var2);
                jv2Var.d(ej0Var2);
                return;
            case 18:
                si0 si0Var3 = (si0) this.b;
                q39 q39Var = (q39) this.c;
                ej0 ej0Var3 = zud.i;
                si0Var3.y(24, 9, ej0Var3);
                cqd cqdVar = oqd.b;
                q39Var.a(ej0Var3, wsd.e);
                return;
            case 19:
                ((aod) this.b).V((zz6) this.c);
                return;
            case 20:
                kqd kqdVar = ((dqd) this.b).c;
                kgd kgdVar = (kgd) this.c;
                ii6 ii6Var = kqd.H;
                String str = kgdVar.a;
                if (qe1.d(str, kqdVar.v)) {
                    z = false;
                } else {
                    kqdVar.v = str;
                    z = true;
                }
                kqd.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(kqdVar.o));
                btf btfVar = kqdVar.E;
                if (btfVar != null && (z || kqdVar.o)) {
                    btfVar.d();
                }
                kqdVar.o = false;
                return;
            case 21:
                a();
                return;
            case 22:
                b();
                return;
            case 23:
                WearAuthListenerService wearAuthListenerService = ((ogd) this.c).c;
                pge pgeVar = (pge) this.b;
                String str2 = pgeVar.b;
                String str3 = pgeVar.d;
                byte[] bArr = pgeVar.c;
                if ("/tg-wear-auth/offer".equals(str2)) {
                    try {
                        Intent intent = new Intent(wearAuthListenerService, (Class<?>) LaunchActivity.class);
                        intent.addFlags(268566528);
                        wearAuthListenerService.startActivity(intent);
                    } catch (Exception e5) {
                        ue4.e("wear-auth: failed to pop LaunchActivity", e5);
                    }
                }
                ol.d3(new kyc(bArr, str2, str3));
                return;
            case 24:
                pk4 pk4Var = (pk4) this.b;
                AtomicReference atomicReference = (AtomicReference) pk4Var.d;
                u2f.k(((Thread) atomicReference.getAndSet(Thread.currentThread())) == null);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    pk4Var.N();
                    return;
                } catch (Throwable th3) {
                    try {
                        atomicReference.set(null);
                        pk4Var.N();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            default:
                fod fodVar = (fod) this.b;
                WearAuthListenerService wearAuthListenerService2 = ((ogd) this.c).c;
                fodVar.b(wearAuthListenerService2);
                fodVar.b(wearAuthListenerService2.n);
                return;
        }
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                no3 no3Var = new no3(ov4.class.getSimpleName(), (byte) 23);
                sp4 sp4Var = new sp4((byte) 12);
                ((sp4) no3Var.d).c = sp4Var;
                no3Var.d = sp4Var;
                sp4Var.b = (nv4) obj;
                return no3Var.toString();
            case 11:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((zda) obj).c;
                sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "RUNNING" : "QUEUED" : "QUEUING" : "IDLE");
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ ov4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ ov4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ov4(zda zdaVar) {
        this.a = (byte) 11;
        this.c = zdaVar;
    }

    public ov4(hy5 hy5Var, dy5 dy5Var, int i) {
        this.a = (byte) 8;
        this.c = hy5Var;
        this.b = dy5Var;
    }
}
