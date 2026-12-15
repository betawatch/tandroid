// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationHandler;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class uz8 implements mra, vt5, zn9, ml2, hq4, v59, o7a, OnCompleteListener, ez4, sz7, tsc, WebMessageListenerBoundaryInterface, oi9, eja {
    public final /* synthetic */ byte a;
    public Object b;

    public uz8(Context context) {
        boolean isEmpty;
        this.a = (byte) 17;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.b = sharedPreferences;
        File file = new File(context.getNoBackupFilesDir(), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (file.createNewFile()) {
                synchronized (this) {
                    isEmpty = sharedPreferences.getAll().isEmpty();
                }
                if (isEmpty) {
                    return;
                }
                Log.i("FirebaseMessaging", "App restored, clearing state");
                h();
            }
        } catch (IOException e) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
            }
        }
    }

    @Override // eja
    public final /* bridge */ /* synthetic */ void C(xha xhaVar, String str) {
    }

    @Override // eja
    public final void D(xha xhaVar, String str) {
        mz6 mz6Var;
        zk6 zk6Var = gtd.i;
        gtd gtdVar = (gtd) this.b;
        byte b = 1;
        zk6Var.b("onSessionStarted with transferType = %d", Integer.valueOf(gtdVar.e));
        if (gtdVar.a.E && gtdVar.e == 2) {
            if (gtdVar.h == null) {
                zk6Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                ri9 a = gtdVar.a();
                if (a == null) {
                    zk6Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    zk6Var.b("resume SessionState to current session", new Object[0]);
                    kja kjaVar = gtdVar.h;
                    if (kjaVar != null && (mz6Var = kjaVar.a) != null) {
                        ri9.k.b("resume SessionState", new Object[0]);
                        z6f.e("Must be called from the main thread.");
                        if (a.w()) {
                            ri9.x(new yod(a, mz6Var, b));
                        } else {
                            ri9.t();
                        }
                    }
                }
            }
        }
        gtdVar.c();
    }

    @Override // zn9
    public final yvb E0() {
        br9 br9Var = ((oo9) this.b).T;
        if (br9Var == null) {
            return null;
        }
        return br9Var.a.getTextSelectionHelper();
    }

    public final void I(ka kaVar) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        byte b = kaVar.a;
        if (b == 1) {
            recyclerView.y.U(recyclerView, kaVar.b, kaVar.d);
            return;
        }
        if (b == 2) {
            recyclerView.y.X(recyclerView, kaVar.b, kaVar.d);
        } else if (b == 4) {
            recyclerView.y.Z(recyclerView, kaVar.b, kaVar.d, kaVar.c);
        } else {
            if (b != 8) {
                return;
            }
            recyclerView.y.W(recyclerView, kaVar.b, kaVar.d);
        }
    }

    public final void J(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int S = recyclerView.e.S();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < S; i6++) {
            View R = recyclerView.e.R(i6);
            bh9 W = RecyclerView.W(R);
            if (W != null && !W.r() && (i4 = W.c) >= i && i4 < i5) {
                W.a(2);
                if (obj == null) {
                    W.a(1024);
                } else if ((W.l & 1024) == 0) {
                    if (W.m == null) {
                        ArrayList arrayList = new ArrayList();
                        W.m = arrayList;
                        W.n = DesugarCollections.unmodifiableList(arrayList);
                    }
                    W.m.add(obj);
                }
                ((ng9) R.getLayoutParams()).c = true;
            }
        }
        yj2 yj2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) yj2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            bh9 bh9Var = (bh9) arrayList2.get(size);
            if (bh9Var != null && (i3 = bh9Var.c) >= i && i3 < i5) {
                bh9Var.a(2);
                yj2Var.g(size);
            }
        }
        recyclerView.z0 = true;
    }

    public final void K(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int S = recyclerView.e.S();
        for (int i3 = 0; i3 < S; i3++) {
            bh9 W = RecyclerView.W(recyclerView.e.R(i3));
            if (W != null && !W.r() && W.c >= i) {
                W.n(i2, false);
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            bh9 bh9Var = (bh9) arrayList.get(i4);
            if (bh9Var != null && bh9Var.c >= i) {
                bh9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override // ml2
    public final boolean K0(float f, float f2) {
        xs9 xs9Var = (xs9) this.b;
        ws9 j0 = xs9Var.j0(f, f2);
        if (j0 == null || j0.b) {
            j0 = null;
        }
        xs9Var.d0 = j0;
        return j0 != null;
    }

    public final void L(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int S = recyclerView.e.S();
        int i10 = -1;
        if (i < i2) {
            i4 = i;
            i3 = i2;
            i5 = -1;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i11 = 0; i11 < S; i11++) {
            bh9 W = RecyclerView.W(recyclerView.e.R(i11));
            if (W != null && (i9 = W.c) >= i4 && i9 <= i3) {
                if (i9 == i) {
                    W.n(i2 - i, false);
                } else {
                    W.n(i5, false);
                }
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        if (i < i2) {
            i7 = i;
            i6 = i2;
        } else {
            i6 = i;
            i7 = i2;
            i10 = 1;
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            bh9 bh9Var = (bh9) arrayList.get(i12);
            if (bh9Var != null && (i8 = bh9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    bh9Var.n(i2 - i, false);
                } else {
                    bh9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override // zn9
    public final void L0(CharSequence charSequence) {
        br9 br9Var = ((oo9) this.b).T;
        if (br9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        br9Var.a.B4(charSequence.toString());
    }

    @Override // ml2
    public final void M(float f, float f2) {
        zt9 zt9Var;
        sd2 sd2Var;
        xs9 xs9Var = (xs9) this.b;
        ws9 ws9Var = xs9Var.d0;
        if (ws9Var == null || (sd2Var = (zt9Var = xs9Var.a).F) == null) {
            return;
        }
        sd2Var.Z0(zt9Var.E, ws9Var.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O(int i) {
        TLRPC.TL_exportedNoPaidMessagesToken c;
        w89 w89Var = ((s89) this.b).e;
        if (w89Var == null || w89Var.d == i) {
            return;
        }
        byte b = i;
        b = i;
        if (w89Var.c.d && i == 2) {
            b = 1;
        }
        w89Var.d = b;
        w89Var.f().edit().putBoolean("qrNoPaidPermanent", w89Var.d == 2).apply();
        byte b2 = w89Var.d;
        if (b2 == 0) {
            if (w89Var.n != 0) {
                ConnectionsManager.getInstance(w89Var.a).cancelRequest(w89Var.n, true);
                w89Var.n = 0;
                return;
            }
            return;
        }
        if (b2 == 2 && (c = w89Var.c()) != null) {
            w89Var.f = c;
            w89Var.b.setFreeLink(w89Var.d(c));
        }
        w89Var.n(false, w89Var.d == 1);
    }

    @Override // zn9
    public final xvb P0() {
        return (oo9) this.b;
    }

    @Override // ml2
    public final boolean T0(View view, float f, float f2) {
        xs9 xs9Var = (xs9) this.b;
        if (xs9Var.d0 == null) {
            return false;
        }
        ws9 j0 = xs9Var.j0(f, f2);
        ws9 ws9Var = xs9Var.d0;
        if (j0 != ws9Var) {
            return false;
        }
        zt9 zt9Var = xs9Var.a;
        sd2 sd2Var = zt9Var.F;
        if (sd2Var == null) {
            return true;
        }
        sd2Var.x0(zt9Var.E, ws9Var.c);
        return true;
    }

    @Override // zn9
    public final wl0 V0() {
        return ((oo9) this.b).a;
    }

    @Override // zn9
    public final boolean Y0() {
        br9 br9Var = ((oo9) this.b).T;
        return br9Var != null && br9Var.a.c5();
    }

    @Override // tsc
    public final void a(float f) {
        vsc vscVar = (vsc) this.b;
        View[] viewArr = vscVar.e;
        if (f == 1.0f) {
            if (viewArr[1] != null) {
                vscVar.G();
                vscVar.h.put(vscVar.f[1], viewArr[1]);
                vscVar.removeView(viewArr[1]);
                vscVar.F(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            vscVar.A(vscVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (vscVar.E) {
            vscVar.F(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            vscVar.F(viewArr[0], (-r0.getMeasuredWidth()) * f);
        } else {
            vscVar.F(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            vscVar.F(viewArr[0], r0.getMeasuredWidth() * f);
        }
        vscVar.x(false);
    }

    @Override // oi9
    public final void accept(Object obj, Object obj2) {
        byte b = 1;
        switch (this.a) {
            case 25:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                hid hidVar = (hid) ((qid) obj).k();
                fub fubVar = (fub) this.b;
                Parcel c = hidVar.c();
                lhd.b(c, fubVar);
                try {
                    hidVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 26:
                zid zidVar = (zid) this.b;
                yid yidVar = new yid((TaskCompletionSource) obj2);
                ujd ujdVar = (ujd) ((ajd) obj).k();
                String str = zidVar.l;
                Parcel e = ujdVar.e();
                int i = fjd.a;
                e.writeStrongBinder(yidVar);
                e.writeString(str);
                ujdVar.f(e, 2);
                return;
            case 27:
                yz5 yz5Var = (yz5) this.b;
                eld eldVar = (eld) obj;
                eldVar.getClass();
                vkd vkdVar = new vkd((TaskCompletionSource) obj2, b);
                try {
                    csf csfVar = (csf) eldVar.k();
                    Bundle B = eldVar.B();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i2 = hwd.a;
                    obtain.writeInt(1);
                    yz5Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(vkdVar);
                    try {
                        csfVar.a.transact(14, obtain, null, 1);
                        obtain.recycle();
                        return;
                    } catch (Throwable th2) {
                        obtain.recycle();
                        throw th2;
                    }
                } catch (RemoteException e2) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e2);
                    Bundle bundle = Bundle.EMPTY;
                    taf.a(Status.h, Boolean.FALSE, vkdVar.c);
                    return;
                }
            default:
                rwf rwfVar = (rwf) obj;
                hmd hmdVar = (hmd) rwfVar.k();
                bud budVar = ((iud) this.b).l;
                Parcel R = hmdVar.R();
                qvd.d(R, budVar);
                hmdVar.W(R, 18);
                hmd hmdVar2 = (hmd) rwfVar.k();
                hmdVar2.W(hmdVar2.R(), 17);
                ((TaskCompletionSource) obj2).setResult(null);
                return;
        }
    }

    @Override // tsc
    public final boolean b() {
        vsc vscVar = (vsc) this.b;
        return (vscVar.y || vscVar.I) ? false : true;
    }

    @Override // tsc
    public final void c(int i, boolean z) {
        vsc vscVar = (vsc) this.b;
        vscVar.E = z;
        vscVar.d = i;
        vscVar.K(1);
        vscVar.z(i, z);
        View[] viewArr = vscVar.e;
        View view = viewArr[0];
        int measuredWidth = view != null ? view.getMeasuredWidth() : 0;
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                vscVar.F(view2, measuredWidth);
            } else {
                vscVar.F(view2, -measuredWidth);
            }
        }
    }

    @Override // zn9, uo9
    public final void d(vo9 vo9Var) {
        br9 br9Var = ((oo9) this.b).T;
        if (br9Var != null) {
            gr9 gr9Var = br9Var.a;
            gr9Var.p4(vo9Var);
            gr9Var.q3.r(vo9Var, true);
        }
    }

    @Override // zn9
    public final void d1(int i, int i2) {
        tp9 tp9Var;
        br9 br9Var = ((oo9) this.b).T;
        if (br9Var == null || (tp9Var = br9Var.a.S3) == null) {
            return;
        }
        tp9Var.f(i, i2);
    }

    public final int e(int[] iArr, int i) {
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        zy4 zy4Var = (zy4) this.b;
        if (iArr.length == 0) {
            fd8.h();
            return 0;
        }
        int length = iArr.length;
        if (length <= 1 || iArr[0] != 0) {
            iArr2 = iArr;
        } else {
            int i4 = 1;
            while (i4 < length && iArr[i4] == 0) {
                i4++;
            }
            if (i4 == length) {
                iArr2 = new int[]{0};
            } else {
                int i5 = length - i4;
                int[] iArr4 = new int[i5];
                System.arraycopy(iArr, i4, iArr4, 0, i5);
                iArr2 = iArr4;
            }
        }
        int[] iArr5 = new int[i];
        int i6 = 0;
        boolean z = true;
        while (i6 < i) {
            int i7 = zy4Var.a[(zy4Var.g ? 1 : 0) + i6];
            if (i7 == 0) {
                i3 = iArr2[iArr2.length - 1];
            } else {
                if (i7 == 1) {
                    i2 = 0;
                    for (int i8 : iArr2) {
                        zy4 zy4Var2 = zy4.h;
                        i2 ^= i8;
                    }
                } else {
                    i2 = iArr2[0];
                    int length2 = iArr2.length;
                    for (int i9 = 1; i9 < length2; i9++) {
                        i2 = zy4Var.c(i7, i2) ^ iArr2[i9];
                    }
                }
                i3 = i2;
            }
            iArr5[(i - 1) - i6] = i3;
            if (i3 != 0) {
                z = false;
            }
            i6++;
            z = z;
        }
        if (z) {
            return 0;
        }
        az4 az4Var = new az4(zy4Var, iArr5);
        az4 a = zy4Var.a(i, 1);
        az4 az4Var2 = zy4Var.c;
        if (a.d() >= az4Var.d()) {
            a = az4Var;
            az4Var = a;
        }
        az4 az4Var3 = zy4Var.d;
        az4 az4Var4 = a;
        az4 az4Var5 = az4Var;
        az4 az4Var6 = az4Var4;
        az4 az4Var7 = az4Var2;
        while ((az4Var6.d() << 1) >= i) {
            if (az4Var6.e()) {
                throw new hh9("r_{i-1} was zero");
            }
            int b = zy4Var.b(az4Var6.c(az4Var6.d()));
            az4 az4Var8 = az4Var2;
            while (az4Var5.d() >= az4Var6.d() && !az4Var5.e()) {
                int d = az4Var5.d() - az4Var6.d();
                int c = zy4Var.c(az4Var5.c(az4Var5.d()), b);
                az4Var8 = az4Var8.a(zy4Var.a(d, c));
                az4Var5 = az4Var5.a(az4Var6.h(d, c));
            }
            az4 a2 = az4Var8.g(az4Var3).a(az4Var7);
            if (az4Var5.d() >= az4Var6.d()) {
                throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + az4Var5 + ", rLast: " + az4Var6);
            }
            az4 az4Var9 = az4Var5;
            az4Var5 = az4Var6;
            az4Var6 = az4Var9;
            az4Var7 = az4Var3;
            az4Var3 = a2;
        }
        int c2 = az4Var3.c(0);
        if (c2 == 0) {
            throw new hh9("sigmaTilde(0) was zero");
        }
        int b2 = zy4Var.b(c2);
        az4[] az4VarArr = {az4Var3.f(b2), az4Var6.f(b2)};
        az4 az4Var10 = az4VarArr[0];
        az4 az4Var11 = az4VarArr[1];
        int d2 = az4Var10.d();
        if (d2 == 1) {
            iArr3 = new int[]{az4Var10.c(1)};
        } else {
            int[] iArr6 = new int[d2];
            int i10 = 0;
            for (int i11 = 1; i11 < zy4Var.e && i10 < d2; i11++) {
                if (az4Var10.b(i11) == 0) {
                    iArr6[i10] = zy4Var.b(i11);
                    i10++;
                }
            }
            if (i10 != d2) {
                throw new hh9("Error locator degree does not match number of roots");
            }
            iArr3 = iArr6;
        }
        int length3 = iArr3.length;
        int[] iArr7 = new int[length3];
        for (int i12 = 0; i12 < length3; i12++) {
            int b3 = zy4Var.b(iArr3[i12]);
            int i13 = 1;
            for (int i14 = 0; i14 < length3; i14++) {
                if (i12 != i14) {
                    int c3 = zy4Var.c(iArr3[i14], b3);
                    i13 = zy4Var.c(i13, (c3 & 1) == 0 ? c3 | 1 : c3 & (-2));
                }
            }
            int c4 = zy4Var.c(az4Var11.b(b3), zy4Var.b(i13));
            iArr7[i12] = c4;
            if (zy4Var.g) {
                iArr7[i12] = zy4Var.c(c4, b3);
            }
        }
        for (int i15 = 0; i15 < iArr3.length; i15++) {
            int length4 = iArr.length - 1;
            int i16 = iArr3[i15];
            if (i16 == 0) {
                fd8.h();
                return 0;
            }
            int i17 = length4 - zy4Var.b[i16];
            if (i17 < 0) {
                throw new hh9("Bad error location");
            }
            iArr[i17] = iArr[i17] ^ iArr7[i15];
        }
        return iArr3.length;
    }

    @Override // eja
    public final void f(xha xhaVar, int i) {
        zk6 zk6Var = gtd.i;
        zk6Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        gtd gtdVar = (gtd) this.b;
        byte b = gtdVar.e;
        if (b != 0) {
            if (gtdVar.h != null) {
                zk6Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), gtdVar.h);
                Iterator it = new HashSet(gtdVar.b).iterator();
                while (it.hasNext()) {
                    e2f e2fVar = (e2f) it.next();
                    byte b2 = gtdVar.e;
                    switch (e2fVar.a) {
                        case 0:
                            k7f.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                            k7f k7fVar = (k7f) e2fVar.b;
                            k7fVar.c();
                            djf b3 = k7fVar.c.b(k7fVar.g);
                            rif m = sif.m(b3.d());
                            m.c();
                            sif.v((sif) m.b, b2);
                            b3.e((sif) m.a());
                            k7fVar.a.a((fjf) b3.a(), 231);
                            k7fVar.i = false;
                            k7fVar.g = null;
                            break;
                    }
                }
            } else {
                zk6Var.b("No need to notify with null sessionState", new Object[0]);
            }
        } else {
            zk6Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        }
        if (gtdVar.e == 2) {
            return;
        }
        gtdVar.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // hq4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(iq4 iq4Var, qz2 qz2Var) {
        g2 g2Var;
        int i;
        a1a a1aVar;
        if (qz2Var instanceof g2) {
            g2Var = (g2) qz2Var;
            int i2 = g2Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                g2Var.d = i2 - TLObject.FLAG_31;
                Object obj = g2Var.b;
                i = g2Var.d;
                fjc fjcVar = fjc.a;
                if (i != 0) {
                    q8f.b(obj);
                    a1a a1aVar2 = new a1a(iq4Var, g2Var.getContext());
                    try {
                        g2Var.a = a1aVar2;
                        g2Var.d = 1;
                        try {
                            Object invoke = ((ew4) this.b).invoke(a1aVar2, g2Var);
                            m03 m03Var = m03.a;
                            if (invoke != m03Var) {
                                invoke = fjcVar;
                            }
                            if (invoke == m03Var) {
                                return m03Var;
                            }
                            a1aVar = a1aVar2;
                        } catch (Throwable th) {
                            th = th;
                            a1aVar = a1aVar2;
                            a1aVar.releaseIntercepted();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    if (i != 1) {
                        irb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    a1aVar = g2Var.a;
                    try {
                        q8f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        a1aVar.releaseIntercepted();
                        throw th;
                    }
                }
                a1aVar.releaseIntercepted();
                return fjcVar;
            }
        }
        g2Var = new g2(this, qz2Var);
        Object obj2 = g2Var.b;
        i = g2Var.d;
        fjc fjcVar2 = fjc.a;
        if (i != 0) {
        }
        a1aVar.releaseIntercepted();
        return fjcVar2;
    }

    @Override // w59
    public final Object get() {
        return new ria((bja) ((v59) this.b).get());
    }

    @Override // o7a
    public final CharSequence getContentDescription() {
        kmc kmcVar;
        owa owaVar = (owa) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(owaVar.s)) {
                sb.append(owaVar.s);
            }
            nwa nwaVar = owaVar.r;
            if (nwaVar != null && (kmcVar = nwaVar.e) != null) {
                CharSequence charSequence = (CharSequence) kmcVar.f(0, Integer.valueOf(owaVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) owaVar.r.e.f(-1, Integer.valueOf(owaVar.r.b()));
                CharSequence charSequence3 = (CharSequence) owaVar.r.e.f(1, Integer.valueOf(owaVar.r.a()));
                if (!TextUtils.isEmpty(charSequence2) && !TextUtils.isEmpty(charSequence3)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence2);
                    sb.append(" – ");
                    sb.append(charSequence3);
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
            return null;
        } catch (Throwable th) {
            zf4.g(th, true);
            return owaVar.s;
        }
    }

    @Override // ml2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    public final synchronized void h() {
        ((SharedPreferences) this.b).edit().clear().commit();
    }

    @Override // tsc
    public final void i() {
        ((vsc) this.b).q();
    }

    @Override // ml2
    public final boolean i0() {
        return true;
    }

    @Override // eja
    public final /* bridge */ /* synthetic */ void j(xha xhaVar) {
    }

    @Override // o7a
    public final void k(boolean z, float f) {
        int round;
        owa owaVar = (owa) this.b;
        nwa nwaVar = owaVar.r;
        if (nwaVar == null || owaVar.n == null) {
            return;
        }
        if (nwaVar.c != null) {
            double length = f * (r0.length - 1);
            int j = Utilities.j((int) Math.floor(length), owaVar.r.c.length - 1, 0);
            int j2 = Utilities.j((int) Math.ceil(length), owaVar.r.c.length - 1, 0);
            int[] iArr = owaVar.r.c;
            round = Math.round(bm.X1(Math.round(((float) (length - Math.floor(length))) * owaVar.r.d) / owaVar.r.d, iArr[j], iArr[j2]));
        } else {
            round = Math.round(((owaVar.r.a() - owaVar.r.b()) * f) + nwaVar.b());
        }
        int i = owaVar.h;
        if (i != Integer.MIN_VALUE) {
            round = Math.max(round, i);
        }
        int i2 = owaVar.f;
        if (i2 != round) {
            if (owaVar.c(i2) != owaVar.c(round)) {
                bm.Z3(owaVar.e);
            }
            owaVar.f = round;
            owaVar.e(round, true);
            qmc qmcVar = owaVar.n;
            if (qmcVar != null) {
                qmcVar.a(Integer.valueOf(owaVar.f));
            }
        }
    }

    @Override // eja
    public final /* bridge */ /* synthetic */ void l(xha xhaVar, int i) {
    }

    @Override // ml2
    public final void m0() {
        xs9 xs9Var = (xs9) this.b;
        xs9Var.m0(xs9Var.d0);
    }

    @Override // zn9
    public final void m1() {
        br9 br9Var = ((oo9) this.b).T;
        if (br9Var != null) {
            gr9 gr9Var = br9Var.a;
            tp9 tp9Var = gr9Var.S3;
            if (tp9Var != null) {
                tp9Var.g();
            }
            gr9Var.q3.onContentChanged();
        }
    }

    @Override // ml2
    public final boolean m2() {
        return true;
    }

    @Override // zn9
    public final void n2() {
        br9 br9Var = ((oo9) this.b).T;
        if (br9Var != null) {
            br9Var.a.d4();
        }
    }

    @Override // ml2
    public final void o(float f, float f2) {
        xs9 xs9Var = (xs9) this.b;
        ws9 j0 = xs9Var.j0(f, f2);
        ws9 ws9Var = xs9Var.d0;
        if (j0 != ws9Var) {
            ws9Var = null;
        }
        xs9Var.m0(ws9Var);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        jc1 jc1Var = (jc1) this.b;
        Exception exception = task.getException();
        if (exception != null) {
            jc1Var.resumeWith(new xm9(exception));
        } else if (task.isCanceled()) {
            jc1Var.m(null);
        } else {
            jc1Var.resumeWith(task.getResult());
        }
    }

    @Override // ez4
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((p0c) this.b).c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        return true;
    }

    @Override // ez4
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        p0c p0cVar = (p0c) this.b;
        Scroller scroller = p0cVar.c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        p0cVar.c.fling((int) p0cVar.Z1, 0, Math.round(-f), Math.round(f2), 0, (int) p0cVar.Y1, 0, ConnectionsManager.DEFAULT_DATACENTER_ID);
        p0cVar.z0.postInvalidate();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z, InvocationHandler invocationHandler2) {
        oy oyVar;
        oy oyVar2;
        WebMessageBoundaryInterface webMessageBoundaryInterface = (WebMessageBoundaryInterface) yz0.a(WebMessageBoundaryInterface.class, invocationHandler);
        InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
        o89[] o89VarArr = new o89[ports.length];
        for (int i = 0; i < ports.length; i++) {
            InvocationHandler invocationHandler3 = ports[i];
            o89 o89Var = new o89();
            o89Var.b = (WebMessagePortBoundaryInterface) yz0.a(WebMessagePortBoundaryInterface.class, invocationHandler3);
            o89VarArr[i] = o89Var;
        }
        if (v9d.a.b()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) yz0.a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type == 0) {
                oyVar = new oy(webMessagePayloadBoundaryInterface.getAsString());
            } else {
                if (type != 1) {
                    oyVar2 = null;
                    if (oyVar2 == null) {
                        JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) yz0.a(JsReplyProxyBoundaryInterface.class, invocationHandler2);
                        ((r9d) this.b).i(webView, oyVar2, uri, z, (n16) jsReplyProxyBoundaryInterface.getOrCreatePeer(new gl(jsReplyProxyBoundaryInterface, (byte) 2)));
                        return;
                    }
                    return;
                }
                oyVar = new oy(webMessagePayloadBoundaryInterface.getAsArrayBuffer());
            }
        } else {
            oyVar = new oy(webMessageBoundaryInterface.getData());
        }
        oyVar2 = oyVar;
        if (oyVar2 == null) {
        }
    }

    @Override // ez4
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        p0c p0cVar = (p0c) this.b;
        Scroller scroller = p0cVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        p0cVar.Z1 = Utilities.i(p0cVar.Z1 + f, p0cVar.Y1, 0.0f);
        p0cVar.Y0();
        p0cVar.z0.invalidate();
        return true;
    }

    @Override // ez4
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // zn9
    public final void p() {
        oo9 oo9Var = (oo9) this.b;
        br9 br9Var = oo9Var.T;
        if (br9Var != null) {
            br9Var.a.a4(oo9Var.a);
        }
    }

    @Override // o7a
    public final int p0() {
        nwa nwaVar = ((owa) this.b).r;
        if (nwaVar == null) {
            return 0;
        }
        return nwaVar.c != null ? (r0.length - 1) * nwaVar.d : nwaVar.a() - nwaVar.b();
    }

    @Override // vt5
    public final void q(ImageReceiver imageReceiver) {
        switch (this.a) {
            case 1:
                d29 d29Var = ((g29) this.b).h.H0;
                if (d29Var != null) {
                    d29Var.d();
                    break;
                }
                break;
        }
    }

    @Override // eja
    public final /* bridge */ /* synthetic */ void r(xha xhaVar) {
    }

    @Override // ml2
    public final void r0() {
        xs9 xs9Var = (xs9) this.b;
        xs9Var.m0(null);
        xs9Var.d0 = null;
    }

    @Override // sz7
    public final edd r1(View view, edd eddVar) {
        l3c l3cVar = (l3c) this.b;
        sw5 g = eddVar.a.g(519);
        l3cVar.n = g;
        l3cVar.c.setPadding(g.a, g.b, g.c, g.d);
        l3cVar.b.requestLayout();
        return edd.b;
    }

    @Override // tsc
    public final boolean s(int i) {
        nsc nscVar = ((vsc) this.b).M;
        if (nscVar == null) {
            return false;
        }
        return nscVar.c(i);
    }

    @Override // vt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ab9 y;
        switch (this.a) {
            case 1:
                break;
            default:
                boolean[] zArr = (boolean[]) this.b;
                if (z && (y = imageReceiver.y()) != null) {
                    byte b = 0;
                    if (!zArr[0]) {
                        y.J(0, false, false);
                        bm.f3(new d05(y, b));
                        zArr[0] = true;
                        break;
                    }
                }
                break;
        }
    }

    @Override // eja
    public final /* bridge */ /* synthetic */ void u(xha xhaVar, boolean z) {
    }

    @Override // eja
    public final /* bridge */ /* synthetic */ void w(xha xhaVar, int i) {
    }

    @Override // vt5
    public final void x(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // eja
    public final /* bridge */ /* synthetic */ void y(xha xhaVar, int i) {
    }

    @Override // tsc
    public final void z(ArrayList arrayList) {
        nsc nscVar = ((vsc) this.b).M;
        if (nscVar == null) {
            return;
        }
        nscVar.a(arrayList);
    }

    @Override // o7a
    public final void A() {
    }

    @Override // ez4
    public final void B() {
    }

    @Override // tsc
    public final void E() {
    }

    private final void N(ImageReceiver imageReceiver) {
    }

    @Override // ez4
    public final void onLongPress(MotionEvent motionEvent) {
    }

    private final void G(int i, Drawable drawable) {
    }

    private final void H(int i, Drawable drawable) {
    }

    @Override // ml2
    public final void n(View view, float f, float f2) {
    }

    @Override // ml2
    public final void v(View view, float f, float f2) {
    }

    @Override // ml2
    public final void v1(View view, float f, float f2) {
    }

    public /* synthetic */ uz8(hx8 hx8Var) {
        this.a = (byte) 3;
        this.b = (mud) hx8Var.b;
    }

    public /* synthetic */ uz8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ uz8(byte b) {
        this.a = b;
    }

    public uz8(ArrayList arrayList) {
        this.a = (byte) 15;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }

    private final void F(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
