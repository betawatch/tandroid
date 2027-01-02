// default package

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cla implements i25, zo5, yv2, fcb, ko6, ky9, vu7, xw9, p4, w4g, ma9, ofg, OnFailureListener, h96, u9, h9a {
    public final /* synthetic */ byte a;
    public Object b;

    public cla(byte b) {
        this.a = b;
        switch (b) {
            case 21:
                this.b = new HashMap();
                break;
            case 25:
                break;
            default:
                this.b = new cri((byte) 18);
                break;
        }
    }

    public final void A(int i, Object obj, aai aaiVar) {
        nwh nwhVar = (nwh) this.b;
        sqh sqhVar = (sqh) obj;
        nwhVar.c(i, 2);
        int c = sqhVar.c();
        if (c == -1) {
            c = aaiVar.zzb(sqhVar);
            sqhVar.b(c);
        }
        nwhVar.g(c);
        aaiVar.g(sqhVar, nwhVar.a);
    }

    public final void B(int i, uvh uvhVar) {
        nwh nwhVar = (nwh) this.b;
        nwhVar.c(i, 2);
        nwhVar.g(uvhVar.g());
        nwhVar.k(uvhVar.b, uvhVar.m(), uvhVar.g());
    }

    public final void D(int i, Object obj, aai aaiVar) {
        nwh nwhVar = (nwh) this.b;
        nwhVar.c(i, 3);
        aaiVar.g((sqh) obj, nwhVar.a);
        nwhVar.c(i, 4);
    }

    @Override // i25
    public final void E(int i, int i2, float f, float f2, Matrix matrix) {
        gi7 gi7Var = (gi7) this.b;
        if (!(gi7Var.t != null)) {
            gi7Var.e(i, i2, 0.0f, f, f2, matrix);
            return;
        }
        float intrinsicWidth = gi7Var.getIntrinsicWidth();
        float intrinsicHeight = gi7Var.getIntrinsicHeight();
        float max = Math.max(f / intrinsicWidth, f2 / intrinsicHeight);
        float f3 = intrinsicHeight * max;
        float f4 = (f2 - f3) / 2.0f;
        ((gi7) this.b).e(i, i2, f4, intrinsicWidth * max, f4 + f3, matrix);
    }

    @Override // yv2
    public final boolean E1(dsb dsbVar) {
        return false;
    }

    @Override // yv2
    public final Boolean F(dsb dsbVar) {
        return null;
    }

    public final void G(IBinder iBinder) {
        synchronized (((HashMap) this.b)) {
            if (iBinder != null) {
                iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
            }
            new ivh();
            for (Map.Entry entry : ((HashMap) this.b).entrySet()) {
                if (entry.getValue() != null) {
                    throw new ClassCastException();
                }
                try {
                    throw null;
                } catch (RemoteException unused) {
                    Log.w("WearableClient", "onPostInitHandler: Didn't add: " + String.valueOf(entry.getKey()) + "/null");
                }
            }
        }
    }

    @Override // ky9
    public final int G0() {
        yve yveVar = (yve) this.b;
        return yveVar.d - yveVar.c;
    }

    @Override // u9
    public final void H(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = t9Var.a;
        Bundle extras = intent == null ? null : intent.getExtras();
        if (i != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            fug.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", jq7.R1);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = fug.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.S;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            fug.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            fug.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // h9a
    public final /* bridge */ /* synthetic */ void J0(g8a g8aVar, boolean z) {
        vui vuiVar = new vui(new eh8(4));
        ll2 ll2Var = (ll2) this.b;
        ll2.P(ll2Var, vuiVar);
        kui kuiVar = (kui) ll2Var.e;
        c7i.h(kuiVar);
        kuiVar.a((ie1) g8aVar);
    }

    @Override // yv2
    public final boolean J1() {
        return true;
    }

    @Override // yv2
    public final boolean K() {
        return false;
    }

    @Override // yv2
    public final boolean M0(dsb dsbVar) {
        return false;
    }

    @Override // yv2
    public final boolean N0() {
        return true;
    }

    @Override // yv2
    public final uv5 N1(ViewGroup viewGroup) {
        return null;
    }

    @Override // yv2
    public final boolean Q(int i) {
        return ((i2b) this.b).U1 != null;
    }

    @Override // h9a
    public final void R0(g8a g8aVar, int i) {
        eh8 eh8Var = new eh8(8);
        eh8Var.b = Integer.valueOf(i);
        vui vuiVar = new vui(eh8Var);
        ll2 ll2Var = (ll2) this.b;
        ll2.P(ll2Var, vuiVar);
        ll2Var.S();
    }

    @Override // h9a
    public final void S(g8a g8aVar, int i) {
        eh8 eh8Var = new eh8(6);
        eh8Var.b = Integer.valueOf(i);
        vui vuiVar = new vui(eh8Var);
        ll2 ll2Var = (ll2) this.b;
        ll2.P(ll2Var, vuiVar);
        kui kuiVar = (kui) ll2Var.e;
        c7i.h(kuiVar);
        kuiVar.a((ie1) g8aVar);
    }

    @Override // yv2
    public final void S1(o6a o6aVar) {
        ((i2b) this.b).I0(o6aVar);
    }

    @Override // yv2
    public final void T(dsb dsbVar) {
        i2b i2bVar = (i2b) this.b;
        i2bVar.L1.documents.remove(dsbVar);
        boolean isEmpty = i2bVar.L1.documents.isEmpty();
        if (isEmpty) {
            i2bVar.dismiss();
        }
        i2bVar.m1.f();
        bf bfVar = new bf(3, i2bVar.K0, i2bVar.getContext());
        bfVar.r(350L);
        bme bmeVar = new bme();
        bmeVar.sticker = ut6.d0(dsbVar, "").document;
        ConnectionsManager.getInstance(i2bVar.a).sendRequest(bmeVar, new oj1((Object) this, isEmpty, (Object) bfVar, (byte) 16));
    }

    @Override // yv2
    public final void U(dsb dsbVar, String str, Object obj, boolean z, int i, int i2) {
        i2b i2bVar = (i2b) this.b;
        f2b f2bVar = i2bVar.U1;
        if (f2bVar == null) {
            return;
        }
        f2bVar.r(dsbVar, str, obj, null, i2bVar.b2, z, i, 0);
        i2bVar.dismiss();
    }

    @Override // h9a
    public final void X1(g8a g8aVar, String str) {
        vui vuiVar = new vui(new eh8(7));
        ll2 ll2Var = (ll2) this.b;
        ll2.P(ll2Var, vuiVar);
        kui kuiVar = (kui) ll2Var.e;
        c7i.h(kuiVar);
        kuiVar.a((ie1) g8aVar);
        kui kuiVar2 = (kui) ll2Var.e;
        c7i.h(kuiVar2);
        String str2 = kuiVar2.k;
        if (str2 == null) {
            kuiVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            kuiVar2.b(4);
        }
    }

    @Override // yv2
    public final long a() {
        e eVar = ((i2b) this.b).E1;
        if (eVar instanceof ku1) {
            return ((ku1) eVar).a();
        }
        return 0L;
    }

    @Override // ma9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 15:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                ogg oggVar = (ogg) ((efg) obj).k();
                dfg dfgVar = (dfg) this.b;
                Parcel c = oggVar.c();
                ufg.b(c, dfgVar);
                try {
                    oggVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 17:
                ach achVar = new ach((TaskCompletionSource) obj2, (byte) 0);
                opi opiVar = (opi) ((qki) obj).k();
                lz8 lz8Var = (lz8) this.b;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(opiVar.b);
                int i = vtg.a;
                obtain.writeStrongBinder(achVar);
                obtain.writeInt(1);
                lz8Var.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    opiVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
            case 22:
                g03 g03Var = (g03) this.b;
                kt5 kt5Var = new kt5((TaskCompletionSource) obj2, (byte) 0);
                xk5 xk5Var = (xk5) ((mn5) obj).k();
                wp wpVar = new wp(new np2(-1, -1, 0, true), false);
                wpVar.c = false;
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = ytg.a;
                obtain3.writeStrongBinder(kt5Var);
                ytg.b(obtain3, g03Var);
                ytg.b(obtain3, wpVar);
                ((vk5) xk5Var).a(obtain3, 6);
                return;
            default:
                e5i e5iVar = new e5i((TaskCompletionSource) obj2, (byte) 2);
                zkg zkgVar = (zkg) ((gii) obj).k();
                String[] strArr = (String[]) this.b;
                Parcel R = zkgVar.R();
                rtg.d(R, e5iVar);
                R.writeStringArray(strArr);
                zkgVar.W(R, 7);
                return;
        }
    }

    @Override // yv2
    public final boolean b() {
        f2b f2bVar = ((i2b) this.b).U1;
        return f2bVar != null && f2bVar.b();
    }

    @Override // yv2
    public final n57 b1() {
        return null;
    }

    @Override // yv2
    public final boolean b3() {
        return false;
    }

    @Override // ko6
    public final void c(int i, m33 m33Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, m33Var.i, j, i2);
    }

    @Override // yv2
    public final boolean c1() {
        return false;
    }

    @Override // ko6
    public final void d(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // yv2
    public final boolean f() {
        f2b f2bVar = ((i2b) this.b).U1;
        return f2bVar != null && f2bVar.f();
    }

    @Override // yv2
    public final boolean f0() {
        return false;
    }

    @Override // yv2
    public final boolean f2() {
        return false;
    }

    @Override // xw9
    public final void finish() {
        Point point = pm.q;
        if (point.x > point.y) {
            ((k6f) this.b).z0.finishPreviewFragment();
        }
    }

    @Override // w4g
    public final void g(File file, Bitmap bitmap, boolean z) {
        oxe oxeVar = new oxe(new c5g(file, file, ""), bitmap, false);
        WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
        oxeVar.p1(0L);
        wallpapersListActivity.presentFragment(oxeVar, z);
    }

    @Override // yv2
    public final boolean g1() {
        return true;
    }

    @Override // ky9
    public final CharSequence getContentDescription() {
        yve yveVar = (yve) this.b;
        return String.valueOf(Math.round((yveVar.b.getProgress() * (yveVar.d - r0)) + yveVar.c));
    }

    @Override // h9a
    public final void h2(g8a g8aVar, String str) {
        vui vuiVar = new vui(new eh8(4));
        ll2 ll2Var = (ll2) this.b;
        ll2.P(ll2Var, vuiVar);
        kui kuiVar = (kui) ll2Var.e;
        c7i.h(kuiVar);
        kuiVar.a((ie1) g8aVar);
        kui kuiVar2 = (kui) ll2Var.e;
        c7i.h(kuiVar2);
        String str2 = kuiVar2.k;
        if (str2 == null) {
            kuiVar2.k = str;
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            kuiVar2.b(4);
        }
    }

    @Override // h9a
    public final void i(g8a g8aVar, int i) {
        eh8 eh8Var = new eh8(9);
        eh8Var.b = Integer.valueOf(i);
        ll2 ll2Var = (ll2) this.b;
        eh8Var.c = Boolean.valueOf(((bkg) ll2Var.c).c == 2);
        ll2.P(ll2Var, new vui(eh8Var));
        ll2Var.S();
    }

    @Override // xw9
    public final void j(float f) {
        Point point = pm.q;
        if (point.x > point.y) {
            ((k6f) this.b).z0.movePreviewFragment(f);
        }
    }

    @Override // ofg
    public final void k(ks2 ks2Var) {
        ahg ahgVar = (ahg) this.b;
        ReentrantLock reentrantLock = ahgVar.o;
        reentrantLock.lock();
        try {
            ahgVar.m = ks2Var;
            ahgVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // h96
    public final void l(Object obj) {
        LocationResult locationResult = (LocationResult) this.b;
        al5 al5Var = ((n35) obj).a;
        List list = locationResult.a;
        int size = list.size();
        al5Var.onLocationChanged(size == 0 ? null : (Location) list.get(size - 1));
    }

    @Override // xw9
    public final void m(fg3 fg3Var) {
        n6f n6fVar = ((k6f) this.b).z0;
        HashSet hashSet = n6f.v1;
        n6fVar.Y0(fg3Var);
    }

    @Override // ky9
    public final void n(boolean z, float f) {
        yve yveVar = (yve) this.b;
        yveVar.L.M0(Math.round(((yveVar.d - r0) * f) + yveVar.c));
    }

    @Override // i25
    public final long o() {
        return ((gi7) this.b).i0;
    }

    @Override // h9a
    public final void o1(g8a g8aVar, int i) {
        eh8 eh8Var = new eh8(5);
        eh8Var.b = Integer.valueOf(i);
        vui vuiVar = new vui(eh8Var);
        ll2 ll2Var = (ll2) this.b;
        ll2.P(ll2Var, vuiVar);
        ll2Var.S();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        grg grgVar = (grg) this.b;
        grgVar.getClass();
        dg6 dg6Var = grg.i;
        Log.w(dg6Var.a, dg6Var.d("Fail to store SessionState", new Object[0]), exc);
        grgVar.b(100);
    }

    @Override // ofg
    public final void p(int i) {
        ahg ahgVar = (ahg) this.b;
        ReentrantLock reentrantLock = ahgVar.o;
        reentrantLock.lock();
        try {
            if (ahgVar.n) {
                ahgVar.n = false;
                ahgVar.b.p(i);
                ahgVar.m = null;
                ahgVar.l = null;
            } else {
                ahgVar.n = true;
                ahgVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean q() {
        pfg pfgVar = ((cfg) this.b).d;
        return pfgVar != null && pfgVar.g();
    }

    @Override // yv2
    public final bfc r() {
        return null;
    }

    @Override // h9a
    public final /* bridge */ /* synthetic */ void r0(g8a g8aVar) {
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        p0f p0fVar = (p0f) this.b;
        wr5 g = mbgVar.a.g(519);
        p0fVar.n = g;
        p0fVar.c.setPadding(g.a, g.b, g.c, g.d);
        p0fVar.b.requestLayout();
        return mbg.b;
    }

    @Override // ofg
    public final void s(Bundle bundle) {
        ahg ahgVar = (ahg) this.b;
        ReentrantLock reentrantLock = ahgVar.o;
        reentrantLock.lock();
        try {
            ahgVar.m = ks2.f;
            ahgVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // ko6
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    @Override // yv2
    public final boolean t() {
        return ((i2b) this.b).Q1 != null;
    }

    @Override // yv2
    public final boolean t0(dsb dsbVar) {
        return false;
    }

    @Override // yv2
    public final boc u() {
        return null;
    }

    public final void w() {
        ktf ktfVar = (ktf) this.b;
        if (ktfVar.s0 != 17) {
            if (ktfVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                ktfVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
                return;
            } else {
                if (VoIPService.getSharedState() != null) {
                    ktfVar.i(new fpf(this, (byte) 6));
                    return;
                }
                return;
            }
        }
        Intent intent = new Intent(ktfVar.b, (Class<?>) VoIPService.class);
        intent.putExtra("user_id", ktfVar.d.id);
        intent.putExtra("is_outgoing", true);
        intent.putExtra("start_incall_activity", false);
        intent.putExtra("video_call", ktfVar.X0);
        intent.putExtra("can_video_call", ktfVar.X0);
        intent.putExtra("account", ktfVar.a);
        try {
            ktfVar.b.startService(intent);
        } catch (Throwable th) {
            xc4.g(th, true);
        }
    }

    @Override // yv2
    public final String w1(boolean z) {
        return null;
    }

    @Override // h9a
    public final void x(g8a g8aVar) {
        ie1 ie1Var = (ie1) g8aVar;
        eh8 eh8Var = new eh8(2);
        ll2 ll2Var = (ll2) this.b;
        eh8Var.c = Boolean.valueOf(((bkg) ll2Var.c).c == 2);
        ll2.P(ll2Var, new vui(eh8Var));
        kui kuiVar = (kui) ll2Var.e;
        c7i.h(kuiVar);
        kuiVar.a(ie1Var);
        ie1Var.l = (abb) ll2Var.f;
    }

    @Override // yv2
    public final boolean y() {
        uzc uzcVar;
        jpd jpdVar = ((i2b) this.b).L1;
        return jpdVar == null || (uzcVar = jpdVar.set) == null || !uzcVar.emojis;
    }

    @Override // zo5
    public final void y0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        n39 x;
        boolean[] zArr = (boolean[]) this.b;
        if (!z || (x = imageReceiver.x()) == null) {
            return;
        }
        byte b = 0;
        if (zArr[0]) {
            return;
        }
        x.J(0, false, false);
        pm.h3(new yw4(x, b));
        zArr[0] = true;
    }

    @Override // yv2
    public final void y2(dsb dsbVar) {
        i2b i2bVar = (i2b) this.b;
        i2b.C0(i2bVar.E1, i2bVar.L1, dsbVar);
    }

    public final void z() {
        ktf ktfVar = (ktf) this.b;
        if (ktfVar.s0 == 17) {
            ktfVar.x0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            ktfVar.x0.b();
        }
    }

    @Override // yv2
    public final void C2() {
    }

    @Override // ky9
    public final void M() {
    }

    @Override // w4g
    public final void e() {
    }

    @Override // ko6
    public final void flush() {
    }

    @Override // ko6
    public final void h() {
    }

    @Override // yv2
    public final void l0() {
    }

    @Override // yv2
    public final void m2() {
    }

    @Override // yv2
    public final void o0() {
    }

    @Override // ko6
    public final void shutdown() {
    }

    @Override // ko6
    public final void start() {
    }

    @Override // yv2
    public final void C(dsb dsbVar) {
    }

    @Override // yv2
    public final void R2(String str) {
    }

    @Override // yv2
    public final void V0(String str) {
    }

    @Override // yv2
    public final void W(dsb dsbVar) {
    }

    @Override // yv2
    public final void Y(String str) {
    }

    @Override // zo5
    public final void b0(ImageReceiver imageReceiver) {
    }

    @Override // yv2
    public final void n2(dsb dsbVar) {
    }

    @Override // yv2
    public final void v(dsb dsbVar) {
    }

    public /* synthetic */ cla(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public cla(nwh nwhVar) {
        this.a = (byte) 24;
        Charset charset = i1i.a;
        this.b = nwhVar;
        nwhVar.a = this;
    }

    public cla(View view) {
        this.a = (byte) 1;
        if (Build.VERSION.SDK_INT >= 30) {
            kma kmaVar = new kma(view, (byte) 27);
            kmaVar.c = view;
            this.b = kmaVar;
            return;
        }
        this.b = new vm7(view, (byte) 27);
    }

    @Override // zo5
    public final void P0(int i, Drawable drawable) {
    }

    @Override // yv2
    public final void X(a5c a5cVar, boolean z) {
    }

    @Override // yv2
    public final void Z1(Object obj, Object obj2) {
    }

    @Override // yv2
    public final void m1(uzc uzcVar, String str) {
    }

    public /* synthetic */ cla(d35 d35Var, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // yv2
    public final void l2(CharSequence charSequence, String str, aw1 aw1Var) {
    }

    @Override // yv2
    public final void Q0(Object obj, Object obj2, boolean z, int i, int i2) {
    }
}
