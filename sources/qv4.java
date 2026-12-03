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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class qv4 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public final Object c;

    public /* synthetic */ qv4(ti0 ti0Var, kv2 kv2Var, jv2 jv2Var) {
        this.a = (byte) 17;
        this.b = ti0Var;
        this.c = kv2Var;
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
                tifVar.c = new qib(iBinder);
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
                lmfVar2.c(new t40("Timed out waiting for response", null));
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
    
        aea.f.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.b), (java.lang.Throwable) r3);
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
                synchronized (((aea) this.c).b) {
                    if (!z) {
                        aea aeaVar = (aea) this.c;
                        if (aeaVar.c != 4) {
                            aeaVar.d++;
                            aeaVar.c = 4;
                            z = true;
                        }
                    }
                    Runnable runnable = (Runnable) ((aea) this.c).b.poll();
                    this.b = runnable;
                    if (runnable == null) {
                        ((aea) this.c).c = 1;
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
        c67 c67Var;
        boolean z;
        byte b = 9;
        Throwable th = null;
        int i = 0;
        switch (this.a) {
            case 0:
                pv4 pv4Var = (pv4) this.c;
                wb6 wb6Var = (wb6) this.b;
                if (wb6Var instanceof u2) {
                    u2 u2Var = (u2) wb6Var;
                    if (u2Var instanceof p2) {
                        Object obj = u2Var.a;
                        if (obj instanceof k2) {
                            th = ((k2) obj).a;
                        }
                    }
                    if (th != null) {
                        pv4Var.k(th);
                        return;
                    }
                }
                try {
                    pv4Var.onSuccess(due.a(wb6Var));
                    return;
                } catch (ExecutionException e) {
                    pv4Var.k(e.getCause());
                    return;
                } catch (Throwable th2) {
                    pv4Var.k(th2);
                    return;
                }
            case 1:
                y8 y8Var = (y8) this.b;
                b9 b9Var = (b9) this.c;
                e67 e67Var = b9Var.c;
                if (e67Var != null && (c67Var = e67Var.e) != null) {
                    c67Var.Q1(e67Var);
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
                lk0 lk0Var = ((ak0) this.c).m0;
                vzd vzdVar = lk0Var.c;
                if (vzdVar == null) {
                    vzdVar = new ik0();
                    lk0Var.c = vzdVar;
                }
                vzdVar.c((fk0) this.b);
                return;
            case 4:
                cw1 cw1Var = ((nu1) this.c).b;
                if (this == cw1Var.b6) {
                    cw1Var.ub((CharSequence) this.b, false);
                    cw1Var.b6 = null;
                    return;
                }
                return;
            case 5:
                tqb tqbVar = (tqb) this.b;
                boolean z2 = tqbVar.d.h;
                tqbVar.setChecked(!z2);
                sh2 sh2Var = ((oh2) this.c).d;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = sh2Var.E;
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
                pl.X3(sh2Var.c);
                mh2 A0 = sh2Var.A0();
                sh2Var.F0();
                sh2Var.D0(A0);
                return;
            case 6:
                zd3 zd3Var = (zd3) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    xd3 xd3Var = (xd3) obj2;
                    zd3Var.B(xd3Var);
                    zd3Var.x.add(xd3Var);
                }
                arrayList.clear();
                zd3Var.v.remove(arrayList);
                return;
            case 7:
                ((u31) this.b).j();
                ((xx3) this.c).F = null;
                return;
            case 8:
                fy5 fy5Var = (fy5) this.b;
                pd9 pd9Var = fy5Var.e;
                jy5 jy5Var = (jy5) this.c;
                RecyclerView recyclerView = jy5Var.I;
                if (recyclerView == null || !recyclerView.H || fy5Var.w || pd9Var.b() == -1) {
                    return;
                }
                xc9 itemAnimator = jy5Var.I.getItemAnimator();
                if (itemAnimator == null || !itemAnimator.k()) {
                    ArrayList arrayList2 = jy5Var.G;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        if (((fy5) arrayList2.get(i)).x) {
                            i++;
                        }
                    }
                    jy5Var.y.r(pd9Var);
                    return;
                }
                jy5Var.I.post(this);
                return;
            case 9:
                ArrayList arrayList3 = (ArrayList) this.b;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    if (arrayList3.get(i2) != null && ((eg2) arrayList3.get(i2)).a != null) {
                        ((eg2) arrayList3.get(i2)).a.m(0);
                    }
                }
                pl.e3(new nr6(this, arrayList3, b));
                return;
            case 10:
                ((sq4) this.b).accept(this.c);
                return;
            case 11:
                try {
                    c();
                    return;
                } catch (Error e2) {
                    synchronized (((aea) this.c).b) {
                        ((aea) this.c).c = 1;
                        throw e2;
                    }
                }
            case 12:
                dj9 dj9Var = (dj9) this.c;
                try {
                    ((dj9) this.b).get();
                    dj9Var.k(null);
                    return;
                } catch (Exception e3) {
                    dj9Var.l(e3);
                    return;
                }
            case 13:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                ct ctVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((ws) ctVar.values()).iterator();
                while (it.hasNext()) {
                    ((wb6) it.next()).cancel(false);
                }
                ctVar.clear();
                shortcutInfoCompatSaverImpl.h((dj9) this.b);
                return;
            case 14:
                if (((dj9) this.b).a instanceof u3) {
                    return;
                }
                try {
                    ((Runnable) this.c).run();
                    ((dj9) this.b).k(null);
                    return;
                } catch (Exception e4) {
                    ((dj9) this.b).l(e4);
                    return;
                }
            case 15:
                zb6 zb6Var = (zb6) this.b;
                yb6 yb6Var = (yb6) this.c;
                xb6 xb6Var = zb6Var.b;
                if (xb6Var != null) {
                    yb6Var.R(xb6Var.a);
                    return;
                }
                return;
            case 16:
                ti0 ti0Var = (ti0) this.b;
                fj0 fj0Var = (fj0) this.c;
                bj0 bj0Var = (bj0) ti0Var.f.c;
                ej0 ej0Var = ti0Var.f;
                if (bj0Var != null) {
                    ((bj0) ej0Var.c).m(fj0Var, null, null);
                    return;
                } else {
                    gsd.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 17:
                ti0 ti0Var2 = (ti0) this.b;
                kv2 kv2Var = (kv2) this.c;
                fj0 fj0Var2 = zud.i;
                ti0Var2.y(24, 4, fj0Var2);
                kv2Var.d(fj0Var2);
                return;
            case 18:
                ti0 ti0Var3 = (ti0) this.b;
                r39 r39Var = (r39) this.c;
                fj0 fj0Var3 = zud.i;
                ti0Var3.y(24, 9, fj0Var3);
                cqd cqdVar = oqd.b;
                r39Var.a(fj0Var3, wsd.e);
                return;
            case 19:
                ((aod) this.b).V((a07) this.c);
                return;
            case 20:
                kqd kqdVar = ((dqd) this.b).c;
                kgd kgdVar = (kgd) this.c;
                ki6 ki6Var = kqd.H;
                String str = kgdVar.a;
                if (re1.d(str, kqdVar.v)) {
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
                        ve4.e("wear-auth: failed to pop LaunchActivity", e5);
                    }
                }
                pl.e3(new lyc(bArr, str2, str3));
                return;
            case 24:
                qk4 qk4Var = (qk4) this.b;
                AtomicReference atomicReference = (AtomicReference) qk4Var.d;
                u2f.k(((Thread) atomicReference.getAndSet(Thread.currentThread())) == null);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    qk4Var.N();
                    return;
                } catch (Throwable th3) {
                    try {
                        atomicReference.set(null);
                        qk4Var.N();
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
                oo3 oo3Var = new oo3(qv4.class.getSimpleName(), (byte) 23);
                up4 up4Var = new up4((byte) 12);
                ((up4) oo3Var.d).c = up4Var;
                oo3Var.d = up4Var;
                up4Var.b = (pv4) obj;
                return oo3Var.toString();
            case 11:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((aea) obj).c;
                sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "RUNNING" : "QUEUED" : "QUEUING" : "IDLE");
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ qv4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ qv4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public qv4(aea aeaVar) {
        this.a = (byte) 11;
        this.c = aeaVar;
    }

    public qv4(jy5 jy5Var, fy5 fy5Var, int i) {
        this.a = (byte) 8;
        this.c = jy5Var;
        this.b = fy5Var;
    }
}
