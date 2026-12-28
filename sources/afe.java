// default package

import android.content.Intent;
import android.graphics.Bitmap;
import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.Scroller;
import androidx.appcompat.widget.Toolbar;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class afe implements OnCompleteListener, i05, h87, n4, ktf, xh9, i4g, OnFailureListener, ue6, s9, iia {
    public final /* synthetic */ byte a;
    public Object b;

    public afe(byte b) {
        this.a = b;
        switch (b) {
            case 18:
                break;
            default:
                this.b = new SparseArray();
                break;
        }
    }

    @Override // iia
    public final /* bridge */ /* synthetic */ void B(gha ghaVar) {
    }

    @Override // iia
    public final /* bridge */ /* synthetic */ void C(gha ghaVar, boolean z) {
        xji xjiVar = new xji(new an8(4));
        un2 un2Var = (un2) this.b;
        un2.O(un2Var, xjiVar);
        mji mjiVar = (mji) un2Var.e;
        dvh.h(mjiVar);
        mjiVar.a((cf1) ghaVar);
    }

    @Override // iia
    public final void D(gha ghaVar, int i) {
        an8 an8Var = new an8(8);
        an8Var.b = Integer.valueOf(i);
        xji xjiVar = new xji(an8Var);
        un2 un2Var = (un2) this.b;
        un2.O(un2Var, xjiVar);
        un2Var.Q();
    }

    @Override // i4g
    public final void I(int i) {
        w5g w5gVar = (w5g) this.b;
        ReentrantLock reentrantLock = w5gVar.o;
        reentrantLock.lock();
        try {
            if (w5gVar.n) {
                w5gVar.n = false;
                w5gVar.b.I(i);
                w5gVar.m = null;
                w5gVar.l = null;
            } else {
                w5gVar.n = true;
                w5gVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // iia
    public final void S(gha ghaVar, int i) {
        an8 an8Var = new an8(5);
        an8Var.b = Integer.valueOf(i);
        xji xjiVar = new xji(an8Var);
        un2 un2Var = (un2) this.b;
        un2.O(un2Var, xjiVar);
        un2Var.Q();
    }

    @Override // i4g
    public final void a0(Bundle bundle) {
        w5g w5gVar = (w5g) this.b;
        ReentrantLock reentrantLock = w5gVar.o;
        reentrantLock.lock();
        try {
            w5gVar.m = vu2.f;
            w5gVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // xh9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 9:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                i5g i5gVar = (i5g) ((y3g) obj).k();
                x3g x3gVar = (x3g) this.b;
                Parcel c = i5gVar.c();
                o4g.b(c, x3gVar);
                try {
                    i5gVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 11:
                z0h z0hVar = new z0h((TaskCompletionSource) obj2, (byte) 0);
                qei qeiVar = (qei) ((q9i) obj).k();
                k69 k69Var = (k69) this.b;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(qeiVar.b);
                int i = tig.a;
                obtain.writeStrongBinder(z0hVar);
                obtain.writeInt(1);
                k69Var.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    qeiVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
            case 15:
                w23 w23Var = (w23) this.b;
                sy5 sy5Var = new sy5((TaskCompletionSource) obj2, (byte) 0);
                zp5 zp5Var = (zp5) ((ps5) obj).k();
                up upVar = new up(new yr2(-1, -1, 0, true), false);
                upVar.c = false;
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = wig.a;
                obtain3.writeStrongBinder(sy5Var);
                wig.b(obtain3, w23Var);
                wig.b(obtain3, upVar);
                ((xp5) zp5Var).a(obtain3, 6);
                return;
            default:
                duh duhVar = new duh((TaskCompletionSource) obj2, (byte) 2);
                w9g w9gVar = (w9g) ((g7i) obj).k();
                String[] strArr = (String[]) this.b;
                Parcel R = w9gVar.R();
                pig.d(R, duhVar);
                R.writeStringArray(strArr);
                w9gVar.W(R, 7);
                return;
        }
    }

    @Override // ktf
    public final void b(File file, Bitmap bitmap, boolean z) {
        ple pleVar = new ple(new rtf(file, file, ""), bitmap, false);
        WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
        pleVar.p1(0L);
        wallpapersListActivity.presentFragment(pleVar, z);
    }

    public final boolean c() {
        j4g j4gVar = ((w3g) this.b).d;
        return j4gVar != null && j4gVar.g();
    }

    public final void d() {
        lhf lhfVar = (lhf) this.b;
        if (lhfVar.s0 != 17) {
            if (lhfVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                lhfVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
                return;
            } else {
                if (VoIPService.getSharedState() != null) {
                    lhfVar.i(new ehf(this, (byte) 2));
                    return;
                }
                return;
            }
        }
        Intent intent = new Intent(lhfVar.b, (Class<?>) VoIPService.class);
        intent.putExtra("user_id", lhfVar.d.id);
        intent.putExtra("is_outgoing", true);
        intent.putExtra("start_incall_activity", false);
        intent.putExtra("video_call", lhfVar.X0);
        intent.putExtra("can_video_call", lhfVar.X0);
        intent.putExtra("account", lhfVar.a);
        try {
            lhfVar.b.startService(intent);
        } catch (Throwable th) {
            tg4.g(th, true);
        }
    }

    public final void e() {
        lhf lhfVar = (lhf) this.b;
        if (lhfVar.s0 == 17) {
            lhfVar.x0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            lhfVar.x0.b();
        }
    }

    public final void f(int i, Object obj, zyh zyhVar) {
        mlh mlhVar = (mlh) this.b;
        rfh rfhVar = (rfh) obj;
        mlhVar.c(i, 2);
        int c = rfhVar.c();
        if (c == -1) {
            c = zyhVar.zzb(rfhVar);
            rfhVar.b(c);
        }
        mlhVar.g(c);
        zyhVar.d(rfhVar, mlhVar.a);
    }

    @Override // iia
    public final void g(gha ghaVar, int i) {
        an8 an8Var = new an8(9);
        an8Var.b = Integer.valueOf(i);
        un2 un2Var = (un2) this.b;
        an8Var.c = Boolean.valueOf(((y8g) un2Var.c).c == 2);
        un2.O(un2Var, new xji(an8Var));
        un2Var.Q();
    }

    @Override // i4g
    public final void h(vu2 vu2Var) {
        w5g w5gVar = (w5g) this.b;
        ReentrantLock reentrantLock = w5gVar.o;
        reentrantLock.lock();
        try {
            w5gVar.m = vu2Var;
            w5gVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void i(int i, tkh tkhVar) {
        mlh mlhVar = (mlh) this.b;
        mlhVar.c(i, 2);
        mlhVar.g(tkhVar.g());
        mlhVar.k(tkhVar.b, tkhVar.m(), tkhVar.g());
    }

    @Override // h87
    public final boolean j(j87 j87Var, MenuItem menuItem) {
        return false;
    }

    @Override // iia
    public final void k(gha ghaVar) {
        cf1 cf1Var = (cf1) ghaVar;
        an8 an8Var = new an8(2);
        un2 un2Var = (un2) this.b;
        an8Var.c = Boolean.valueOf(((y8g) un2Var.c).c == 2);
        un2.O(un2Var, new xji(an8Var));
        mji mjiVar = (mji) un2Var.e;
        dvh.h(mjiVar);
        mjiVar.a(cf1Var);
        cf1Var.l = (x6b) un2Var.f;
    }

    public final void l(int i, Object obj, zyh zyhVar) {
        mlh mlhVar = (mlh) this.b;
        mlhVar.c(i, 3);
        zyhVar.d((rfh) obj, mlhVar.a);
        mlhVar.c(i, 4);
    }

    @Override // iia
    public final void l0(gha ghaVar, String str) {
        xji xjiVar = new xji(new an8(7));
        un2 un2Var = (un2) this.b;
        un2.O(un2Var, xjiVar);
        mji mjiVar = (mji) un2Var.e;
        dvh.h(mjiVar);
        mjiVar.a((cf1) ghaVar);
        mji mjiVar2 = (mji) un2Var.e;
        dvh.h(mjiVar2);
        String str2 = mjiVar2.k;
        if (str2 == null) {
            mjiVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            mjiVar2.b(4);
        }
    }

    @Override // h87
    public final void n(j87 j87Var) {
        Toolbar toolbar = (Toolbar) this.b;
        c9 c9Var = toolbar.a.N;
        if (c9Var == null || !c9Var.g()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.d0.c).iterator();
            while (it.hasNext()) {
                ((uu4) it.next()).a.t();
            }
        }
    }

    @Override // iia
    public final void o0(gha ghaVar, String str) {
        xji xjiVar = new xji(new an8(4));
        un2 un2Var = (un2) this.b;
        un2.O(un2Var, xjiVar);
        mji mjiVar = (mji) un2Var.e;
        dvh.h(mjiVar);
        mjiVar.a((cf1) ghaVar);
        mji mjiVar2 = (mji) un2Var.e;
        dvh.h(mjiVar2);
        String str2 = mjiVar2.k;
        if (str2 == null) {
            mjiVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            mjiVar2.b(4);
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        lc1 lc1Var = (lc1) this.b;
        Exception exception = task.getException();
        if (exception != null) {
            lc1Var.resumeWith(new im9(exception));
        } else if (task.isCanceled()) {
            lc1Var.m(null);
        } else {
            lc1Var.resumeWith(task.getResult());
        }
    }

    @Override // i05
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((ple) this.b).c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        return true;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        dgg dggVar = (dgg) this.b;
        dggVar.getClass();
        el6 el6Var = dgg.i;
        Log.w(el6Var.a, el6Var.d("Fail to store SessionState", new Object[0]), exc);
        dggVar.b(100);
    }

    @Override // i05
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ple pleVar = (ple) this.b;
        Scroller scroller = pleVar.c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        pleVar.c.fling((int) pleVar.c2, 0, Math.round(-f), Math.round(f2), 0, (int) pleVar.b2, 0, ConnectionsManager.DEFAULT_DATACENTER_ID);
        pleVar.C0.postInvalidate();
        return true;
    }

    @Override // i05
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ple pleVar = (ple) this.b;
        Scroller scroller = pleVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        pleVar.c2 = Utilities.i(pleVar.c2 + f, pleVar.b2, 0.0f);
        pleVar.f1();
        pleVar.C0.invalidate();
        return true;
    }

    @Override // i05
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // ue6
    public final void q(Object obj) {
        LocationResult locationResult = (LocationResult) this.b;
        cq5 cq5Var = ((d85) obj).a;
        List list = locationResult.a;
        int size = list.size();
        cq5Var.onLocationChanged(size == 0 ? null : (Location) list.get(size - 1));
    }

    @Override // iia
    public final void s(gha ghaVar, int i) {
        an8 an8Var = new an8(6);
        an8Var.b = Integer.valueOf(i);
        xji xjiVar = new xji(an8Var);
        un2 un2Var = (un2) this.b;
        un2.O(un2Var, xjiVar);
        mji mjiVar = (mji) un2Var.e;
        dvh.h(mjiVar);
        mjiVar.a((cf1) ghaVar);
    }

    @Override // s9
    public final void v(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        r9 r9Var = (r9) obj;
        Intent intent = r9Var.b;
        int i = r9Var.a;
        Bundle extras = intent == null ? null : intent.getExtras();
        if (i != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            djg.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", yv7.R1);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = djg.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.S;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            djg.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            djg.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    public /* synthetic */ afe(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public afe(mlh mlhVar) {
        this.a = (byte) 17;
        Charset charset = hqh.a;
        this.b = mlhVar;
        mlhVar.a = this;
    }

    @Override // i05
    public final void W() {
    }

    @Override // ktf
    public final void a() {
    }

    public /* synthetic */ afe(t75 t75Var, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // i05
    public final void onLongPress(MotionEvent motionEvent) {
    }
}
