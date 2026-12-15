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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class tw4 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public final Object c;

    public /* synthetic */ tw4(ej0 ej0Var, dw2 dw2Var, cw2 cw2Var) {
        this.a = (byte) 17;
        this.b = ej0Var;
        this.c = dw2Var;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        rmf rmfVar = (rmf) this.b;
        synchronized (rmfVar) {
            if (iBinder == null) {
                rmfVar.b("Null service connection");
                return;
            }
            try {
                rmfVar.c = new bza(iBinder);
                rmfVar.a = (byte) 2;
                ((ScheduledExecutorService) rmfVar.f.c).execute(new z1f(rmfVar, (byte) 1));
            } catch (RemoteException e) {
                rmfVar.b(e.getMessage());
            }
        }
    }

    private final void b() {
        kqf kqfVar = (kqf) this.c;
        rmf rmfVar = (rmf) this.b;
        int i = kqfVar.a;
        synchronized (rmfVar) {
            SparseArray sparseArray = rmfVar.e;
            kqf kqfVar2 = (kqf) sparseArray.get(i);
            if (kqfVar2 != null) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                kqfVar2.c(new e50("Timed out waiting for response", null));
                rmfVar.d();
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
    
        kha.f.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.b), (java.lang.Throwable) r3);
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
                synchronized (((kha) this.c).b) {
                    if (!z) {
                        kha khaVar = (kha) this.c;
                        if (khaVar.c != 4) {
                            khaVar.d++;
                            khaVar.c = 4;
                            z = true;
                        }
                    }
                    Runnable runnable = (Runnable) ((kha) this.c).b.poll();
                    this.b = runnable;
                    if (runnable == null) {
                        ((kha) this.c).c = 1;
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
        f87 f87Var;
        boolean z;
        Throwable th = null;
        int i = 0;
        switch (this.a) {
            case 0:
                sw4 sw4Var = (sw4) this.c;
                le6 le6Var = (le6) this.b;
                if (le6Var instanceof u2) {
                    u2 u2Var = (u2) le6Var;
                    if (u2Var instanceof p2) {
                        Object obj = u2Var.a;
                        if (obj instanceof k2) {
                            th = ((k2) obj).a;
                        }
                    }
                    if (th != null) {
                        sw4Var.k(th);
                        return;
                    }
                }
                try {
                    sw4Var.onSuccess(dye.a(le6Var));
                    return;
                } catch (ExecutionException e) {
                    sw4Var.k(e.getCause());
                    return;
                } catch (Throwable th2) {
                    sw4Var.k(th2);
                    return;
                }
            case 1:
                b9 b9Var = (b9) this.b;
                e9 e9Var = (e9) this.c;
                h87 h87Var = e9Var.c;
                if (h87Var != null && (f87Var = h87Var.e) != null) {
                    f87Var.R1(h87Var);
                }
                View view = (View) e9Var.n;
                if (view != null && view.getWindowToken() != null) {
                    if (!b9Var.b()) {
                        if (b9Var.e != null) {
                            b9Var.d(0, 0, false, false);
                        }
                    }
                    e9Var.J = b9Var;
                }
                e9Var.L = null;
                return;
            case 2:
                ((Application) this.b).unregisterActivityLifecycleCallbacks((r9) this.c);
                return;
            case 3:
                wk0 wk0Var = ((lk0) this.c).m0;
                u3e u3eVar = wk0Var.c;
                if (u3eVar == null) {
                    u3eVar = new tk0();
                    wk0Var.c = u3eVar;
                }
                u3eVar.c((qk0) this.b);
                return;
            case 4:
                gw1 gw1Var = ((ru1) this.c).b;
                if (this == gw1Var.b6) {
                    gw1Var.rb((CharSequence) this.b, false);
                    gw1Var.b6 = null;
                    return;
                }
                return;
            case 5:
                sub subVar = (sub) this.b;
                boolean z2 = subVar.d.h;
                subVar.setChecked(!z2);
                ji2 ji2Var = ((fi2) this.c).d;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = ji2Var.E;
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
                bm.Y3(ji2Var.c);
                di2 B0 = ji2Var.B0();
                ji2Var.G0();
                ji2Var.E0(B0);
                return;
            case 6:
                ve3 ve3Var = (ve3) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    te3 te3Var = (te3) obj2;
                    ve3Var.B(te3Var);
                    ve3Var.x.add(te3Var);
                }
                arrayList.clear();
                ve3Var.v.remove(arrayList);
                return;
            case 7:
                ((e41) this.b).j();
                ((sy3) this.c).F = null;
                return;
            case 8:
                s06 s06Var = (s06) this.b;
                bh9 bh9Var = s06Var.e;
                w06 w06Var = (w06) this.c;
                RecyclerView recyclerView = w06Var.I;
                if (recyclerView == null || !recyclerView.H || s06Var.w || bh9Var.b() == -1) {
                    return;
                }
                kg9 itemAnimator = w06Var.I.getItemAnimator();
                if (itemAnimator == null || !itemAnimator.k()) {
                    ArrayList arrayList2 = w06Var.G;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        if (((s06) arrayList2.get(i)).x) {
                            i++;
                        }
                    }
                    w06Var.y.r(bh9Var);
                    return;
                }
                w06Var.I.post(this);
                return;
            case 9:
                ArrayList arrayList3 = (ArrayList) this.b;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    if (arrayList3.get(i2) != null && ((ug2) arrayList3.get(i2)).a != null) {
                        ((ug2) arrayList3.get(i2)).a.m(0);
                    }
                }
                bm.f3(new lo6((Object) this, (Object) arrayList3, (byte) 13));
                return;
            case 10:
                ((tr4) this.b).accept(this.c);
                return;
            case 11:
                try {
                    c();
                    return;
                } catch (Error e2) {
                    synchronized (((kha) this.c).b) {
                        ((kha) this.c).c = 1;
                        throw e2;
                    }
                }
            case 12:
                jm9 jm9Var = (jm9) this.c;
                try {
                    ((jm9) this.b).get();
                    jm9Var.k(null);
                    return;
                } catch (Exception e3) {
                    jm9Var.l(e3);
                    return;
                }
            case 13:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                pt ptVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((jt) ptVar.values()).iterator();
                while (it.hasNext()) {
                    ((le6) it.next()).cancel(false);
                }
                ptVar.clear();
                shortcutInfoCompatSaverImpl.h((jm9) this.b);
                return;
            case 14:
                if (((jm9) this.b).a instanceof u3) {
                    return;
                }
                try {
                    ((Runnable) this.c).run();
                    ((jm9) this.b).k(null);
                    return;
                } catch (Exception e4) {
                    ((jm9) this.b).l(e4);
                    return;
                }
            case 15:
                oe6 oe6Var = (oe6) this.b;
                ne6 ne6Var = (ne6) this.c;
                me6 me6Var = oe6Var.b;
                if (me6Var != null) {
                    ne6Var.b(me6Var.a);
                    return;
                }
                return;
            case 16:
                ej0 ej0Var = (ej0) this.b;
                qj0 qj0Var = (qj0) this.c;
                mj0 mj0Var = (mj0) ej0Var.f.c;
                pj0 pj0Var = ej0Var.f;
                if (mj0Var != null) {
                    ((mj0) pj0Var.c).m(qj0Var, null, null);
                    return;
                } else {
                    ewd.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 17:
                ej0 ej0Var2 = (ej0) this.b;
                dw2 dw2Var = (dw2) this.c;
                qj0 qj0Var2 = yyd.i;
                ej0Var2.y(24, 4, qj0Var2);
                dw2Var.d(qj0Var2);
                return;
            case 18:
                ej0 ej0Var3 = (ej0) this.b;
                i79 i79Var = (i79) this.c;
                qj0 qj0Var3 = yyd.i;
                ej0Var3.y(24, 9, qj0Var3);
                aud audVar = mud.b;
                i79Var.a(qj0Var3, uwd.e);
                return;
            case 19:
                ((yrd) this.b).V((d27) this.c);
                return;
            case 20:
                iud iudVar = ((bud) this.b).c;
                kkd kkdVar = (kkd) this.c;
                zk6 zk6Var = iud.H;
                String str = kkdVar.a;
                if (ef1.d(str, iudVar.v)) {
                    z = false;
                } else {
                    iudVar.v = str;
                    z = true;
                }
                iud.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(iudVar.o));
                axf axfVar = iudVar.E;
                if (axfVar != null && (z || iudVar.o)) {
                    axfVar.d();
                }
                iudVar.o = false;
                return;
            case 21:
                a();
                return;
            case 22:
                b();
                return;
            case 23:
                WearAuthListenerService wearAuthListenerService = ((okd) this.c).c;
                oke okeVar = (oke) this.b;
                String str2 = okeVar.b;
                String str3 = okeVar.d;
                byte[] bArr = okeVar.c;
                if ("/tg-wear-auth/offer".equals(str2)) {
                    try {
                        Intent intent = new Intent(wearAuthListenerService, (Class<?>) LaunchActivity.class);
                        intent.addFlags(268566528);
                        wearAuthListenerService.startActivity(intent);
                    } catch (Exception e5) {
                        zf4.e("wear-auth: failed to pop LaunchActivity", e5);
                    }
                }
                bm.f3(new szc(str2, str3, bArr, (byte) 11));
                return;
            case 24:
                tl4 tl4Var = (tl4) this.b;
                AtomicReference atomicReference = (AtomicReference) tl4Var.d;
                z6f.k(((Thread) atomicReference.getAndSet(Thread.currentThread())) == null);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    tl4Var.N();
                    return;
                } catch (Throwable th3) {
                    try {
                        atomicReference.set(null);
                        tl4Var.N();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            default:
                dsd dsdVar = (dsd) this.b;
                WearAuthListenerService wearAuthListenerService2 = ((okd) this.c).c;
                dsdVar.b(wearAuthListenerService2);
                dsdVar.b(wearAuthListenerService2.n);
                return;
        }
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                jp3 jp3Var = new jp3(tw4.class.getSimpleName(), (byte) 24);
                vt4 vt4Var = new vt4((byte) 11, false);
                ((vt4) jp3Var.d).c = vt4Var;
                jp3Var.d = vt4Var;
                vt4Var.b = (sw4) obj;
                return jp3Var.toString();
            case 11:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((kha) obj).c;
                sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "RUNNING" : "QUEUED" : "QUEUING" : "IDLE");
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ tw4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ tw4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public tw4(kha khaVar) {
        this.a = (byte) 11;
        this.c = khaVar;
    }

    public tw4(w06 w06Var, s06 s06Var, int i) {
        this.a = (byte) 8;
        this.c = w06Var;
        this.b = s06Var;
    }
}
