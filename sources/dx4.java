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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class dx4 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public final Object c;

    public /* synthetic */ dx4(ej0 ej0Var, bw2 bw2Var, aw2 aw2Var) {
        this.a = (byte) 17;
        this.b = ej0Var;
        this.c = bw2Var;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        nqf nqfVar = (nqf) this.b;
        synchronized (nqfVar) {
            if (iBinder == null) {
                nqfVar.b("Null service connection");
                return;
            }
            try {
                nqfVar.c = new zob(iBinder);
                nqfVar.a = (byte) 2;
                ((ScheduledExecutorService) nqfVar.f.c).execute(new v5f(nqfVar, (byte) 1));
            } catch (RemoteException e) {
                nqfVar.b(e.getMessage());
            }
        }
    }

    private final void b() {
        guf gufVar = (guf) this.c;
        nqf nqfVar = (nqf) this.b;
        int i = gufVar.a;
        synchronized (nqfVar) {
            SparseArray sparseArray = nqfVar.e;
            guf gufVar2 = (guf) sparseArray.get(i);
            if (gufVar2 != null) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                gufVar2.c(new e50("Timed out waiting for response", null));
                nqfVar.d();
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
    
        mja.f.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.b), (java.lang.Throwable) r3);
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
                synchronized (((mja) this.c).b) {
                    if (!z) {
                        mja mjaVar = (mja) this.c;
                        if (mjaVar.c != 4) {
                            mjaVar.d++;
                            mjaVar.c = 4;
                            z = true;
                        }
                    }
                    Runnable runnable = (Runnable) ((mja) this.c).b.poll();
                    this.b = runnable;
                    if (runnable == null) {
                        ((mja) this.c).c = 1;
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
        n97 n97Var;
        boolean z;
        Throwable th = null;
        int i = 0;
        switch (this.a) {
            case 0:
                cx4 cx4Var = (cx4) this.c;
                cf6 cf6Var = (cf6) this.b;
                if (cf6Var instanceof u2) {
                    u2 u2Var = (u2) cf6Var;
                    if (u2Var instanceof p2) {
                        Object obj = u2Var.a;
                        if (obj instanceof k2) {
                            th = ((k2) obj).a;
                        }
                    }
                    if (th != null) {
                        cx4Var.m(th);
                        return;
                    }
                }
                try {
                    cx4Var.onSuccess(v1f.a(cf6Var));
                    return;
                } catch (ExecutionException e) {
                    cx4Var.m(e.getCause());
                    return;
                } catch (Throwable th2) {
                    cx4Var.m(th2);
                    return;
                }
            case 1:
                b9 b9Var = (b9) this.b;
                e9 e9Var = (e9) this.c;
                p97 p97Var = e9Var.c;
                if (p97Var != null && (n97Var = p97Var.e) != null) {
                    n97Var.d2(p97Var);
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
                vk0 vk0Var = ((kk0) this.c).m0;
                i7e i7eVar = vk0Var.c;
                if (i7eVar == null) {
                    i7eVar = new sk0();
                    vk0Var.c = i7eVar;
                }
                i7eVar.c((pk0) this.b);
                return;
            case 4:
                zv1 zv1Var = ((ku1) this.c).b;
                if (this == zv1Var.c6) {
                    zv1Var.tb((CharSequence) this.b, false);
                    zv1Var.c6 = null;
                    return;
                }
                return;
            case 5:
                jxb jxbVar = (jxb) this.b;
                boolean z2 = jxbVar.d.h;
                jxbVar.setChecked(!z2);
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
                bm.Z3(ji2Var.c);
                di2 B0 = ji2Var.B0();
                ji2Var.G0();
                ji2Var.E0(B0);
                return;
            case 6:
                qe3 qe3Var = (qe3) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    oe3 oe3Var = (oe3) obj2;
                    qe3Var.B(oe3Var);
                    qe3Var.x.add(oe3Var);
                }
                arrayList.clear();
                qe3Var.v.remove(arrayList);
                return;
            case 7:
                ((b41) this.b).j();
                ((wy3) this.c).F = null;
                return;
            case 8:
                i16 i16Var = (i16) this.b;
                cj9 cj9Var = i16Var.e;
                m16 m16Var = (m16) this.c;
                RecyclerView recyclerView = m16Var.I;
                if (recyclerView == null || !recyclerView.H || i16Var.w || cj9Var.b() == -1) {
                    return;
                }
                li9 itemAnimator = m16Var.I.getItemAnimator();
                if (itemAnimator == null || !itemAnimator.k()) {
                    ArrayList arrayList2 = m16Var.G;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        if (((i16) arrayList2.get(i)).x) {
                            i++;
                        }
                    }
                    m16Var.y.r(cj9Var);
                    return;
                }
                m16Var.I.post(this);
                return;
            case 9:
                ArrayList arrayList3 = (ArrayList) this.b;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    if (arrayList3.get(i2) != null && ((ug2) arrayList3.get(i2)).a != null) {
                        ((ug2) arrayList3.get(i2)).a.m(0);
                    }
                }
                bm.g3(new xo6((Object) this, (Object) arrayList3, (byte) 15));
                return;
            case 10:
                ((wr4) this.b).accept(this.c);
                return;
            case 11:
                try {
                    c();
                    return;
                } catch (Error e2) {
                    synchronized (((mja) this.c).b) {
                        ((mja) this.c).c = 1;
                        throw e2;
                    }
                }
            case 12:
                mo9 mo9Var = (mo9) this.c;
                try {
                    ((mo9) this.b).get();
                    mo9Var.k(null);
                    return;
                } catch (Exception e3) {
                    mo9Var.l(e3);
                    return;
                }
            case 13:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                pt ptVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((jt) ptVar.values()).iterator();
                while (it.hasNext()) {
                    ((cf6) it.next()).cancel(false);
                }
                ptVar.clear();
                shortcutInfoCompatSaverImpl.h((mo9) this.b);
                return;
            case 14:
                if (((mo9) this.b).a instanceof u3) {
                    return;
                }
                try {
                    ((Runnable) this.c).run();
                    ((mo9) this.b).k(null);
                    return;
                } catch (Exception e4) {
                    ((mo9) this.b).l(e4);
                    return;
                }
            case 15:
                ff6 ff6Var = (ff6) this.b;
                ef6 ef6Var = (ef6) this.c;
                df6 df6Var = ff6Var.b;
                if (df6Var != null) {
                    ef6Var.e(df6Var.a);
                    return;
                }
                return;
            case 16:
                ej0 ej0Var = (ej0) this.b;
                pj0 pj0Var = (pj0) this.c;
                mj0 mj0Var = (mj0) ej0Var.f.c;
                oj0 oj0Var = ej0Var.f;
                if (mj0Var != null) {
                    ((mj0) oj0Var.c).m(pj0Var, null, null);
                    return;
                } else {
                    d0e.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 17:
                ej0 ej0Var2 = (ej0) this.b;
                bw2 bw2Var = (bw2) this.c;
                pj0 pj0Var2 = w2e.i;
                ej0Var2.x(24, 4, pj0Var2);
                bw2Var.d(pj0Var2);
                return;
            case 18:
                ej0 ej0Var3 = (ej0) this.b;
                i99 i99Var = (i99) this.c;
                pj0 pj0Var3 = w2e.i;
                ej0Var3.x(24, 9, pj0Var3);
                xxd xxdVar = jyd.b;
                i99Var.a(pj0Var3, t0e.e);
                return;
            case 19:
                ((vvd) this.b).V((m37) this.c);
                return;
            case 20:
                fyd fydVar = ((yxd) this.b).c;
                fod fodVar = (fod) this.c;
                ql6 ql6Var = fyd.H;
                String str = fodVar.a;
                if (af1.d(str, fydVar.v)) {
                    z = false;
                } else {
                    fydVar.v = str;
                    z = true;
                }
                fyd.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(fydVar.o));
                w0g w0gVar = fydVar.E;
                if (w0gVar != null && (z || fydVar.o)) {
                    w0gVar.d();
                }
                fydVar.o = false;
                return;
            case 21:
                a();
                return;
            case 22:
                b();
                return;
            case 23:
                WearAuthListenerService wearAuthListenerService = ((jod) this.c).c;
                loe loeVar = (loe) this.b;
                String str2 = loeVar.b;
                String str3 = loeVar.d;
                byte[] bArr = loeVar.c;
                if ("/tg-wear-auth/offer".equals(str2)) {
                    try {
                        Intent intent = new Intent(wearAuthListenerService, (Class<?>) LaunchActivity.class);
                        intent.addFlags(268566528);
                        wearAuthListenerService.startActivity(intent);
                    } catch (Exception e5) {
                        zf4.e("wear-auth: failed to pop LaunchActivity", e5);
                    }
                }
                bm.g3(new ptc(str2, str3, bArr, (byte) 21));
                return;
            case 24:
                sl4 sl4Var = (sl4) this.b;
                AtomicReference atomicReference = (AtomicReference) sl4Var.d;
                raf.k(((Thread) atomicReference.getAndSet(Thread.currentThread())) == null);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    sl4Var.M();
                    return;
                } catch (Throwable th3) {
                    try {
                        atomicReference.set(null);
                        sl4Var.M();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            default:
                awd awdVar = (awd) this.b;
                WearAuthListenerService wearAuthListenerService2 = ((jod) this.c).c;
                awdVar.b(wearAuthListenerService2);
                awdVar.b(wearAuthListenerService2.n);
                return;
        }
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ue3 ue3Var = new ue3(dx4.class.getSimpleName(), (byte) 25);
                xq4 xq4Var = new xq4((byte) 12);
                ((xq4) ue3Var.d).c = xq4Var;
                ue3Var.d = xq4Var;
                xq4Var.b = (cx4) obj;
                return ue3Var.toString();
            case 11:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((mja) obj).c;
                sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "RUNNING" : "QUEUED" : "QUEUING" : "IDLE");
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ dx4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ dx4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public dx4(mja mjaVar) {
        this.a = (byte) 11;
        this.c = mjaVar;
    }

    public dx4(m16 m16Var, i16 i16Var, int i) {
        this.a = (byte) 8;
        this.c = m16Var;
        this.b = i16Var;
    }
}
