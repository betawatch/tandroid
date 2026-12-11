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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class gw4 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public final Object c;

    public /* synthetic */ gw4(ej0 ej0Var, rv2 rv2Var, qv2 qv2Var) {
        this.a = (byte) 17;
        this.b = ej0Var;
        this.c = rv2Var;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        zkf zkfVar = (zkf) this.b;
        synchronized (zkfVar) {
            if (iBinder == null) {
                zkfVar.b("Null service connection");
                return;
            }
            try {
                zkfVar.c = new qec(iBinder);
                zkfVar.a = (byte) 2;
                ((ScheduledExecutorService) zkfVar.f.c).execute(new g0f(zkfVar, (byte) 1));
            } catch (RemoteException e) {
                zkfVar.b(e.getMessage());
            }
        }
    }

    private final void b() {
        rof rofVar = (rof) this.c;
        zkf zkfVar = (zkf) this.b;
        int i = rofVar.a;
        synchronized (zkfVar) {
            SparseArray sparseArray = zkfVar.e;
            rof rofVar2 = (rof) sparseArray.get(i);
            if (rofVar2 != null) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                rofVar2.c(new d50("Timed out waiting for response", null));
                zkfVar.d();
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
    
        fga.f.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.b), (java.lang.Throwable) r3);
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
                synchronized (((fga) this.c).b) {
                    if (!z) {
                        fga fgaVar = (fga) this.c;
                        if (fgaVar.c != 4) {
                            fgaVar.d++;
                            fgaVar.c = 4;
                            z = true;
                        }
                    }
                    Runnable runnable = (Runnable) ((fga) this.c).b.poll();
                    this.b = runnable;
                    if (runnable == null) {
                        ((fga) this.c).c = 1;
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
        k77 k77Var;
        boolean z;
        byte b = 9;
        Throwable th = null;
        int i = 0;
        switch (this.a) {
            case 0:
                fw4 fw4Var = (fw4) this.c;
                pd6 pd6Var = (pd6) this.b;
                if (pd6Var instanceof u2) {
                    u2 u2Var = (u2) pd6Var;
                    if (u2Var instanceof p2) {
                        Object obj = u2Var.a;
                        if (obj instanceof k2) {
                            th = ((k2) obj).a;
                        }
                    }
                    if (th != null) {
                        fw4Var.k(th);
                        return;
                    }
                }
                try {
                    fw4Var.onSuccess(jwe.a(pd6Var));
                    return;
                } catch (ExecutionException e) {
                    fw4Var.k(e.getCause());
                    return;
                } catch (Throwable th2) {
                    fw4Var.k(th2);
                    return;
                }
            case 1:
                a9 a9Var = (a9) this.b;
                d9 d9Var = (d9) this.c;
                m77 m77Var = d9Var.c;
                if (m77Var != null && (k77Var = m77Var.e) != null) {
                    k77Var.Q1(m77Var);
                }
                View view = (View) d9Var.n;
                if (view != null && view.getWindowToken() != null) {
                    if (!a9Var.b()) {
                        if (a9Var.e != null) {
                            a9Var.d(0, 0, false, false);
                        }
                    }
                    d9Var.J = a9Var;
                }
                d9Var.L = null;
                return;
            case 2:
                ((Application) this.b).unregisterActivityLifecycleCallbacks((q9) this.c);
                return;
            case 3:
                wk0 wk0Var = ((lk0) this.c).m0;
                c2e c2eVar = wk0Var.c;
                if (c2eVar == null) {
                    c2eVar = new tk0();
                    wk0Var.c = c2eVar;
                }
                c2eVar.c((qk0) this.b);
                return;
            case 4:
                hw1 hw1Var = ((su1) this.c).b;
                if (this == hw1Var.b6) {
                    hw1Var.vb((CharSequence) this.b, false);
                    hw1Var.b6 = null;
                    return;
                }
                return;
            case 5:
                etb etbVar = (etb) this.b;
                boolean z2 = etbVar.d.h;
                etbVar.setChecked(!z2);
                zh2 zh2Var = ((vh2) this.c).d;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = zh2Var.E;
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
                am.Y3(zh2Var.c);
                th2 B0 = zh2Var.B0();
                zh2Var.G0();
                zh2Var.E0(B0);
                return;
            case 6:
                he3 he3Var = (he3) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    fe3 fe3Var = (fe3) obj2;
                    he3Var.B(fe3Var);
                    he3Var.x.add(fe3Var);
                }
                arrayList.clear();
                he3Var.v.remove(arrayList);
                return;
            case 7:
                ((e41) this.b).j();
                ((ey3) this.c).F = null;
                return;
            case 8:
                wz5 wz5Var = (wz5) this.b;
                zf9 zf9Var = wz5Var.e;
                a06 a06Var = (a06) this.c;
                RecyclerView recyclerView = a06Var.I;
                if (recyclerView == null || !recyclerView.H || wz5Var.w || zf9Var.b() == -1) {
                    return;
                }
                if9 itemAnimator = a06Var.I.getItemAnimator();
                if (itemAnimator == null || !itemAnimator.k()) {
                    ArrayList arrayList2 = a06Var.G;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        if (((wz5) arrayList2.get(i)).x) {
                            i++;
                        }
                    }
                    a06Var.y.r(zf9Var);
                    return;
                }
                a06Var.I.post(this);
                return;
            case 9:
                ArrayList arrayList3 = (ArrayList) this.b;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    if (arrayList3.get(i2) != null && ((lg2) arrayList3.get(i2)).a != null) {
                        ((lg2) arrayList3.get(i2)).a.m(0);
                    }
                }
                am.f3(new jn6((Object) this, (Object) arrayList3, (byte) 14));
                return;
            case 10:
                ((gr4) this.b).accept(this.c);
                return;
            case 11:
                try {
                    c();
                    return;
                } catch (Error e2) {
                    synchronized (((fga) this.c).b) {
                        ((fga) this.c).c = 1;
                        throw e2;
                    }
                }
            case 12:
                gl9 gl9Var = (gl9) this.c;
                try {
                    ((gl9) this.b).get();
                    gl9Var.k(null);
                    return;
                } catch (Exception e3) {
                    gl9Var.l(e3);
                    return;
                }
            case 13:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                ot otVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((ht) otVar.values()).iterator();
                while (it.hasNext()) {
                    ((pd6) it.next()).cancel(false);
                }
                otVar.clear();
                shortcutInfoCompatSaverImpl.h((gl9) this.b);
                return;
            case 14:
                if (((gl9) this.b).a instanceof u3) {
                    return;
                }
                try {
                    ((Runnable) this.c).run();
                    ((gl9) this.b).k(null);
                    return;
                } catch (Exception e4) {
                    ((gl9) this.b).l(e4);
                    return;
                }
            case 15:
                sd6 sd6Var = (sd6) this.b;
                rd6 rd6Var = (rd6) this.c;
                qd6 qd6Var = sd6Var.b;
                if (qd6Var != null) {
                    rd6Var.c(qd6Var.a);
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
                    nud.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 17:
                ej0 ej0Var2 = (ej0) this.b;
                rv2 rv2Var = (rv2) this.c;
                qj0 qj0Var2 = gxd.i;
                ej0Var2.y(24, 4, qj0Var2);
                rv2Var.e(qj0Var2);
                return;
            case 18:
                ej0 ej0Var3 = (ej0) this.b;
                h69 h69Var = (h69) this.c;
                qj0 qj0Var3 = gxd.i;
                ej0Var3.y(24, 9, qj0Var3);
                jsd jsdVar = vsd.b;
                h69Var.a(qj0Var3, dvd.e);
                return;
            case 19:
                ((gqd) this.b).V((j17) this.c);
                return;
            case 20:
                rsd rsdVar = ((ksd) this.b).c;
                qid qidVar = (qid) this.c;
                dk6 dk6Var = rsd.H;
                String str = qidVar.a;
                if (af1.d(str, rsdVar.v)) {
                    z = false;
                } else {
                    rsdVar.v = str;
                    z = true;
                }
                rsd.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(rsdVar.o));
                ivf ivfVar = rsdVar.E;
                if (ivfVar != null && (z || rsdVar.o)) {
                    ivfVar.d();
                }
                rsdVar.o = false;
                return;
            case 21:
                a();
                return;
            case 22:
                b();
                return;
            case 23:
                WearAuthListenerService wearAuthListenerService = ((uid) this.c).c;
                wie wieVar = (wie) this.b;
                String str2 = wieVar.b;
                String str3 = wieVar.d;
                byte[] bArr = wieVar.c;
                if ("/tg-wear-auth/offer".equals(str2)) {
                    try {
                        Intent intent = new Intent(wearAuthListenerService, (Class<?>) LaunchActivity.class);
                        intent.addFlags(268566528);
                        wearAuthListenerService.startActivity(intent);
                    } catch (Exception e5) {
                        lf4.e("wear-auth: failed to pop LaunchActivity", e5);
                    }
                }
                am.f3(new nyc(str2, str3, bArr, b));
                return;
            case 24:
                hl4 hl4Var = (hl4) this.b;
                AtomicReference atomicReference = (AtomicReference) hl4Var.d;
                f5f.k(((Thread) atomicReference.getAndSet(Thread.currentThread())) == null);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    hl4Var.M();
                    return;
                } catch (Throwable th3) {
                    try {
                        atomicReference.set(null);
                        hl4Var.M();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            default:
                lqd lqdVar = (lqd) this.b;
                WearAuthListenerService wearAuthListenerService2 = ((uid) this.c).c;
                lqdVar.b(wearAuthListenerService2);
                lqdVar.b(wearAuthListenerService2.n);
                return;
        }
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                wo3 wo3Var = new wo3(gw4.class.getSimpleName(), (byte) 23);
                it4 it4Var = new it4((byte) 11, false);
                ((it4) wo3Var.d).c = it4Var;
                wo3Var.d = it4Var;
                it4Var.b = (fw4) obj;
                return wo3Var.toString();
            case 11:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((fga) obj).c;
                sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "RUNNING" : "QUEUED" : "QUEUING" : "IDLE");
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ gw4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ gw4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public gw4(fga fgaVar) {
        this.a = (byte) 11;
        this.c = fgaVar;
    }

    public gw4(a06 a06Var, wz5 wz5Var, int i) {
        this.a = (byte) 8;
        this.c = a06Var;
        this.b = wz5Var;
    }
}
