// default package

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class d99 implements uy5, cv9, pm2, du4, tc9, mfa, OnCompleteListener, k35, i68, en8, qp9, fsd, OnFailureListener, wj6, u9 {
    public final /* synthetic */ byte a;
    public Object b;

    public d99(m2d m2dVar, k2d k2dVar, b63 b63Var) {
        this.a = (byte) 19;
        m2dVar.getClass();
        k2dVar.getClass();
        b63Var.getClass();
        this.b = new e29(m2dVar, k2dVar, b63Var);
    }

    public final void A(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int X = recyclerView.e.X();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < X; i6++) {
            View W = recyclerView.e.W(i6);
            co9 X2 = RecyclerView.X(W);
            if (X2 != null && !X2.r() && (i4 = X2.c) >= i && i4 < i5) {
                X2.a(2);
                if (obj == null) {
                    X2.a(1024);
                } else if ((X2.l & 1024) == 0) {
                    if (X2.m == null) {
                        ArrayList arrayList = new ArrayList();
                        X2.m = arrayList;
                        X2.n = DesugarCollections.unmodifiableList(arrayList);
                    }
                    X2.m.add(obj);
                }
                ((on9) W.getLayoutParams()).c = true;
            }
        }
        bl2 bl2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) bl2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            co9 co9Var = (co9) arrayList2.get(size);
            if (co9Var != null && (i3 = co9Var.c) >= i && i3 < i5) {
                co9Var.a(2);
                bl2Var.g(size);
            }
        }
        recyclerView.C0 = true;
    }

    @Override // cv9
    public final void A1() {
        fy9 fy9Var = ((rv9) this.b).W;
        if (fy9Var != null) {
            ky9 ky9Var = fy9Var.a;
            xw9 xw9Var = ky9Var.V3;
            if (xw9Var != null) {
                xw9Var.g();
            }
            ky9Var.t3.onContentChanged();
        }
    }

    public final void B(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int X = recyclerView.e.X();
        for (int i3 = 0; i3 < X; i3++) {
            co9 X2 = RecyclerView.X(recyclerView.e.W(i3));
            if (X2 != null && !X2.r() && X2.c >= i) {
                X2.n(i2, false);
                recyclerView.y0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            co9 co9Var = (co9) arrayList.get(i4);
            if (co9Var != null && co9Var.c >= i) {
                co9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.B0 = true;
    }

    public final void C(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int X = recyclerView.e.X();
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
        for (int i11 = 0; i11 < X; i11++) {
            co9 X2 = RecyclerView.X(recyclerView.e.W(i11));
            if (X2 != null && (i9 = X2.c) >= i4 && i9 <= i3) {
                if (i9 == i) {
                    X2.n(i2 - i, false);
                } else {
                    X2.n(i5, false);
                }
                recyclerView.y0.f = true;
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
            co9 co9Var = (co9) arrayList.get(i12);
            if (co9Var != null && (i8 = co9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    co9Var.n(i2 - i, false);
                } else {
                    co9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.B0 = true;
    }

    @Override // pm2
    public final boolean D() {
        return true;
    }

    @Override // uy5
    public final void E(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // cv9
    public final k4c F0() {
        fy9 fy9Var = ((rv9) this.b).W;
        if (fy9Var == null) {
            return null;
        }
        return fy9Var.a.getTextSelectionHelper();
    }

    public final void G(wd4 wd4Var, td4 td4Var) {
        ulc ulcVar = (ulc) this.b;
        ulcVar.c();
        ulcVar.f.e(-1, new g8a(this, wd4Var, td4Var));
        if (ulcVar.a()) {
            z40 z40Var = new z40();
            if (Looper.myLooper() != ulcVar.k) {
                wzb.b("Transformer is accessed on the wrong thread.");
                return;
            }
            sf3 sf3Var = ulcVar.o;
            int i = (sf3Var == null ? 0 : sf3Var.b(z40Var)) == 2 ? z40Var.a : -1;
            if (ulcVar.s == null) {
                ulcVar.d();
            }
            n04 n04Var = ulcVar.s;
            n04Var.getClass();
            n04Var.f(i, td4Var, wd4Var);
        }
        ulcVar.o = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H(int i) {
        TLRPC.TL_exportedNoPaidMessagesToken c;
        xf9 xf9Var = ((tf9) this.b).e;
        if (xf9Var == null || xf9Var.d == i) {
            return;
        }
        byte b = i;
        b = i;
        if (xf9Var.c.d && i == 2) {
            b = 1;
        }
        xf9Var.d = b;
        xf9Var.f().edit().putBoolean("qrNoPaidPermanent", xf9Var.d == 2).apply();
        byte b2 = xf9Var.d;
        if (b2 == 0) {
            if (xf9Var.n != 0) {
                ConnectionsManager.getInstance(xf9Var.a).cancelRequest(xf9Var.n, true);
                xf9Var.n = 0;
                return;
            }
            return;
        }
        if (b2 == 2 && (c = xf9Var.c()) != null) {
            xf9Var.f = c;
            xf9Var.b.setFreeLink(xf9Var.d(c));
        }
        xf9Var.n(false, xf9Var.d == 1);
    }

    @Override // i68
    public final cod J0(View view, cod codVar) {
        ecc eccVar = (ecc) this.b;
        u16 g = codVar.a.g(519);
        eccVar.n = g;
        eccVar.c.setPadding(g.a, g.b, g.c, g.d);
        eccVar.b.requestLayout();
        return cod.b;
    }

    @Override // pm2
    public final void N() {
        a0a a0aVar = (a0a) this.b;
        a0aVar.m0(a0aVar.g0);
    }

    @Override // cv9
    public final void N0(CharSequence charSequence) {
        fy9 fy9Var = ((rv9) this.b).W;
        if (fy9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        fy9Var.a.B4(charSequence.toString());
    }

    @Override // en8
    public final void O() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((pp2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // pm2
    public final void R() {
        a0a a0aVar = (a0a) this.b;
        a0aVar.m0(null);
        a0aVar.g0 = null;
    }

    @Override // cv9
    public final j4c X0() {
        return (rv9) this.b;
    }

    @Override // cv9
    public final void Z1() {
        fy9 fy9Var = ((rv9) this.b).W;
        if (fy9Var != null) {
            fy9Var.a.d4();
        }
    }

    @Override // cv9
    public final void a(yv9 yv9Var) {
        fy9 fy9Var = ((rv9) this.b).W;
        if (fy9Var != null) {
            ky9 ky9Var = fy9Var.a;
            ky9Var.p4(yv9Var);
            ky9Var.t3.x(yv9Var, true);
        }
    }

    @Override // qp9
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 23:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                ftd ftdVar = (ftd) ((vrd) obj).k();
                urd urdVar = (urd) this.b;
                Parcel c = ftdVar.c();
                lsd.b(c, urdVar);
                try {
                    ftdVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 24:
            default:
                x43 x43Var = (x43) this.b;
                h36 h36Var = new h36((TaskCompletionSource) obj2, (byte) 0);
                qu5 qu5Var = (qu5) ((gx5) obj).k();
                jp jpVar = new jp(new st2(-1, -1, 0, true), false);
                jpVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i = s6e.a;
                obtain.writeStrongBinder(h36Var);
                s6e.b(obtain, x43Var);
                s6e.b(obtain, jpVar);
                ((ou5) qu5Var).a(obtain, 6);
                return;
            case 25:
                woe woeVar = new woe((TaskCompletionSource) obj2, (byte) 0);
                q2g q2gVar = (q2g) ((pxf) obj).k();
                vd9 vd9Var = (vd9) this.b;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken(q2gVar.b);
                int i2 = p6e.a;
                obtain2.writeStrongBinder(woeVar);
                obtain2.writeInt(1);
                vd9Var.writeToParcel(obtain2, 0);
                Parcel obtain3 = Parcel.obtain();
                try {
                    q2gVar.a.transact(1, obtain2, obtain3, 0);
                    obtain3.readException();
                    return;
                } finally {
                    obtain2.recycle();
                    obtain3.recycle();
                }
        }
    }

    public final int b(int[] iArr, int i) {
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        f35 f35Var = (f35) this.b;
        if (iArr.length == 0) {
            ce8.d();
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
            int i7 = f35Var.a[(f35Var.g ? 1 : 0) + i6];
            if (i7 == 0) {
                i3 = iArr2[iArr2.length - 1];
            } else {
                if (i7 == 1) {
                    i2 = 0;
                    for (int i8 : iArr2) {
                        f35 f35Var2 = f35.h;
                        i2 ^= i8;
                    }
                } else {
                    i2 = iArr2[0];
                    int length2 = iArr2.length;
                    for (int i9 = 1; i9 < length2; i9++) {
                        i2 = f35Var.c(i7, i2) ^ iArr2[i9];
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
        g35 g35Var = new g35(f35Var, iArr5);
        g35 a = f35Var.a(i, 1);
        g35 g35Var2 = f35Var.c;
        if (a.d() >= g35Var.d()) {
            a = g35Var;
            g35Var = a;
        }
        g35 g35Var3 = f35Var.d;
        g35 g35Var4 = a;
        g35 g35Var5 = g35Var;
        g35 g35Var6 = g35Var4;
        g35 g35Var7 = g35Var2;
        while ((g35Var6.d() << 1) >= i) {
            if (g35Var6.e()) {
                throw new io9("r_{i-1} was zero");
            }
            int b = f35Var.b(g35Var6.c(g35Var6.d()));
            g35 g35Var8 = g35Var2;
            while (g35Var5.d() >= g35Var6.d() && !g35Var5.e()) {
                int d = g35Var5.d() - g35Var6.d();
                int c = f35Var.c(g35Var5.c(g35Var5.d()), b);
                g35Var8 = g35Var8.a(f35Var.a(d, c));
                g35Var5 = g35Var5.a(g35Var6.h(d, c));
            }
            g35 a2 = g35Var8.g(g35Var3).a(g35Var7);
            if (g35Var5.d() >= g35Var6.d()) {
                throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + g35Var5 + ", rLast: " + g35Var6);
            }
            g35 g35Var9 = g35Var5;
            g35Var5 = g35Var6;
            g35Var6 = g35Var9;
            g35Var7 = g35Var3;
            g35Var3 = a2;
        }
        int c2 = g35Var3.c(0);
        if (c2 == 0) {
            throw new io9("sigmaTilde(0) was zero");
        }
        int b2 = f35Var.b(c2);
        g35[] g35VarArr = {g35Var3.f(b2), g35Var6.f(b2)};
        g35 g35Var10 = g35VarArr[0];
        g35 g35Var11 = g35VarArr[1];
        int d2 = g35Var10.d();
        if (d2 == 1) {
            iArr3 = new int[]{g35Var10.c(1)};
        } else {
            int[] iArr6 = new int[d2];
            int i10 = 0;
            for (int i11 = 1; i11 < f35Var.e && i10 < d2; i11++) {
                if (g35Var10.b(i11) == 0) {
                    iArr6[i10] = f35Var.b(i11);
                    i10++;
                }
            }
            if (i10 != d2) {
                throw new io9("Error locator degree does not match number of roots");
            }
            iArr3 = iArr6;
        }
        int length3 = iArr3.length;
        int[] iArr7 = new int[length3];
        for (int i12 = 0; i12 < length3; i12++) {
            int b3 = f35Var.b(iArr3[i12]);
            int i13 = 1;
            for (int i14 = 0; i14 < length3; i14++) {
                if (i12 != i14) {
                    int c3 = f35Var.c(iArr3[i14], b3);
                    i13 = f35Var.c(i13, (c3 & 1) == 0 ? c3 | 1 : c3 & (-2));
                }
            }
            int c4 = f35Var.c(g35Var11.b(b3), f35Var.b(i13));
            iArr7[i12] = c4;
            if (f35Var.g) {
                iArr7[i12] = f35Var.c(c4, b3);
            }
        }
        for (int i15 = 0; i15 < iArr3.length; i15++) {
            int length4 = iArr.length - 1;
            int i16 = iArr3[i15];
            if (i16 == 0) {
                ce8.d();
                return 0;
            }
            int i17 = length4 - f35Var.b[i16];
            if (i17 < 0) {
                throw new io9("Bad error location");
            }
            iArr[i17] = iArr[i17] ^ iArr7[i15];
        }
        return iArr3.length;
    }

    @Override // pm2
    public final boolean b0(float f, float f2) {
        a0a a0aVar = (a0a) this.b;
        zz9 j0 = a0aVar.j0(f, f2);
        if (j0 == null || j0.b) {
            j0 = null;
        }
        a0aVar.g0 = j0;
        return j0 != null;
    }

    @Override // cv9
    public final mm0 b1() {
        return ((rv9) this.b).a;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // du4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(eu4 eu4Var, v03 v03Var) {
        f2 f2Var;
        int i;
        s8a s8aVar;
        if (v03Var instanceof f2) {
            f2Var = (f2) v03Var;
            int i2 = f2Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                f2Var.d = i2 - TLObject.FLAG_31;
                Object obj = f2Var.b;
                i = f2Var.d;
                fsc fscVar = fsc.a;
                if (i != 0) {
                    wjf.b(obj);
                    s8a s8aVar2 = new s8a(eu4Var, f2Var.getContext());
                    try {
                        f2Var.a = s8aVar2;
                        f2Var.d = 1;
                        try {
                            Object invoke = ((l05) this.b).invoke(s8aVar2, f2Var);
                            r13 r13Var = r13.a;
                            if (invoke != r13Var) {
                                invoke = fscVar;
                            }
                            if (invoke == r13Var) {
                                return r13Var;
                            }
                            s8aVar = s8aVar2;
                        } catch (Throwable th) {
                            th = th;
                            s8aVar = s8aVar2;
                            s8aVar.releaseIntercepted();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    if (i != 1) {
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    s8aVar = f2Var.a;
                    try {
                        wjf.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        s8aVar.releaseIntercepted();
                        throw th;
                    }
                }
                s8aVar.releaseIntercepted();
                return fscVar;
            }
        }
        f2Var = new f2(this, v03Var);
        Object obj2 = f2Var.b;
        i = f2Var.d;
        fsc fscVar2 = fsc.a;
        if (i != 0) {
        }
        s8aVar.releaseIntercepted();
        return fscVar2;
    }

    @Override // pm2
    public final boolean d0(View view, float f, float f2) {
        a0a a0aVar = (a0a) this.b;
        if (a0aVar.g0 == null) {
            return false;
        }
        zz9 j0 = a0aVar.j0(f, f2);
        zz9 zz9Var = a0aVar.g0;
        if (j0 != zz9Var) {
            return false;
        }
        d1a d1aVar = a0aVar.a;
        ve2 ve2Var = d1aVar.F;
        if (ve2Var == null) {
            return true;
        }
        ve2Var.k0(d1aVar.E, zz9Var.c);
        return true;
    }

    @Override // fsd
    public final void e(sw2 sw2Var) {
        ttd ttdVar = (ttd) this.b;
        ReentrantLock reentrantLock = ttdVar.o;
        reentrantLock.lock();
        try {
            ttdVar.m = sw2Var;
            ttdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // cv9
    public final boolean e1() {
        fy9 fy9Var = ((rv9) this.b).W;
        return fy9Var != null && fy9Var.a.c5();
    }

    @Override // wj6
    public final void f(Object obj) {
        LocationResult locationResult = (LocationResult) this.b;
        tu5 tu5Var = ((db5) obj).a;
        List list = locationResult.a;
        int size = list.size();
        tu5Var.onLocationChanged(size == 0 ? null : (Location) list.get(size - 1));
    }

    @Override // fsd
    public final void g(int i) {
        ttd ttdVar = (ttd) this.b;
        ReentrantLock reentrantLock = ttdVar.o;
        reentrantLock.lock();
        try {
            if (ttdVar.n) {
                ttdVar.n = false;
                ttdVar.b.g(i);
                ttdVar.m = null;
                ttdVar.l = null;
            } else {
                ttdVar.n = true;
                ttdVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // mfa
    public final int g0() {
        p4b p4bVar = ((q4b) this.b).r;
        if (p4bVar == null) {
            return 0;
        }
        return p4bVar.c != null ? (r0.length - 1) * p4bVar.d : p4bVar.a() - p4bVar.b();
    }

    @Override // uc9
    public final Object get() {
        return new uqa((era) ((tc9) this.b).get());
    }

    @Override // mfa
    public final CharSequence getContentDescription() {
        svc svcVar;
        q4b q4bVar = (q4b) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(q4bVar.s)) {
                sb.append(q4bVar.s);
            }
            p4b p4bVar = q4bVar.r;
            if (p4bVar != null && (svcVar = p4bVar.e) != null) {
                CharSequence charSequence = (CharSequence) svcVar.i(0, Integer.valueOf(q4bVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) q4bVar.r.e.i(-1, Integer.valueOf(q4bVar.r.b()));
                CharSequence charSequence3 = (CharSequence) q4bVar.r.e.i(1, Integer.valueOf(q4bVar.r.a()));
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
            pj4.g(th, true);
            return q4bVar.s;
        }
    }

    @Override // pm2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // en8
    public final void i(ArrayList arrayList) {
        pp2 pp2Var = (pp2) this.b;
        try {
            if (arrayList.isEmpty()) {
                return;
            }
            moa moaVar = (moa) arrayList.get(0);
            if (moaVar.c != null) {
                pp2Var.f = new File(kj4.A(4), Utilities.b.nextInt() + ".jpg");
                Point e1 = cm.e1();
                Bitmap H = py5.H(moaVar.c, null, (float) e1.x, (float) e1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) pp2Var.f));
                ((dhd) pp2Var.e).b((File) pp2Var.f, H, true);
            }
        } catch (Throwable th) {
            pj4.g(th, true);
        }
    }

    @Override // uy5
    public final void l(ImageReceiver imageReceiver) {
        switch (this.a) {
            case 0:
                a99 a99Var = ((e99) this.b).h.K0;
                if (a99Var != null) {
                    a99Var.d();
                    break;
                }
                break;
        }
    }

    @Override // pm2
    public final void m(float f, float f2) {
        a0a a0aVar = (a0a) this.b;
        zz9 j0 = a0aVar.j0(f, f2);
        zz9 zz9Var = a0aVar.g0;
        if (j0 != zz9Var) {
            zz9Var = null;
        }
        a0aVar.m0(zz9Var);
    }

    @Override // cv9
    public final void m1(int i, int i2) {
        xw9 xw9Var;
        fy9 fy9Var = ((rv9) this.b).W;
        if (fy9Var == null || (xw9Var = fy9Var.a.V3) == null) {
            return;
        }
        xw9Var.f(i, i2);
    }

    @Override // mfa
    public final void n(boolean z, float f) {
        int round;
        q4b q4bVar = (q4b) this.b;
        p4b p4bVar = q4bVar.r;
        if (p4bVar == null || q4bVar.n == null) {
            return;
        }
        if (p4bVar.c != null) {
            double length = f * (r0.length - 1);
            int j = Utilities.j((int) Math.floor(length), q4bVar.r.c.length - 1, 0);
            int j2 = Utilities.j((int) Math.ceil(length), q4bVar.r.c.length - 1, 0);
            int[] iArr = q4bVar.r.c;
            round = Math.round(cm.X1(Math.round(((float) (length - Math.floor(length))) * q4bVar.r.d) / q4bVar.r.d, iArr[j], iArr[j2]));
        } else {
            round = Math.round(((q4bVar.r.a() - q4bVar.r.b()) * f) + p4bVar.b());
        }
        int i = q4bVar.h;
        if (i != Integer.MIN_VALUE) {
            round = Math.max(round, i);
        }
        int i2 = q4bVar.f;
        if (i2 != round) {
            if (q4bVar.c(i2) != q4bVar.c(round)) {
                cm.Z3(q4bVar.e);
            }
            q4bVar.f = round;
            q4bVar.e(round, true);
            yvc yvcVar = q4bVar.n;
            if (yvcVar != null) {
                yvcVar.a(Integer.valueOf(q4bVar.f));
            }
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        ad1 ad1Var = (ad1) this.b;
        Exception exception = task.getException();
        if (exception != null) {
            ad1Var.resumeWith(new cu9(exception));
        } else if (task.isCanceled()) {
            ad1Var.m(null);
        } else {
            ad1Var.resumeWith(task.getResult());
        }
    }

    @Override // k35
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((f9c) this.b).c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        return true;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        a4e a4eVar = (a4e) this.b;
        a4eVar.getClass();
        jq6 jq6Var = a4e.i;
        Log.w(jq6Var.a, jq6Var.d("Fail to store SessionState", new Object[0]), exc);
        a4eVar.b(100);
    }

    @Override // k35
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        f9c f9cVar = (f9c) this.b;
        Scroller scroller = f9cVar.c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        f9cVar.c.fling((int) f9cVar.c2, 0, Math.round(-f), Math.round(f2), 0, (int) f9cVar.b2, 0, ConnectionsManager.DEFAULT_DATACENTER_ID);
        f9cVar.C0.postInvalidate();
        return true;
    }

    @Override // k35
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        f9c f9cVar = (f9c) this.b;
        Scroller scroller = f9cVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        f9cVar.c2 = Utilities.i(f9cVar.c2 + f, f9cVar.b2, 0.0f);
        f9cVar.f1();
        f9cVar.C0.invalidate();
        return true;
    }

    @Override // k35
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    public final void p(ka kaVar) {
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

    @Override // cv9
    public final void q() {
        rv9 rv9Var = (rv9) this.b;
        fy9 fy9Var = rv9Var.W;
        if (fy9Var != null) {
            fy9Var.a.a4(rv9Var.a);
        }
    }

    @Override // pm2
    public final boolean r0() {
        return true;
    }

    @Override // u9
    public final void s(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = t9Var.a;
        Bundle extras = intent == null ? null : intent.getExtras();
        if (i != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            z6e.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", v18.R1);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = z6e.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.S;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            z6e.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            z6e.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    public final h2d t(Class cls) {
        String str;
        String a;
        xl2 a2 = po9.a(cls);
        e29 e29Var = (e29) this.b;
        Map map = xl2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            str = (!componentType.isPrimitive() || (a = eie.a(componentType.getName())) == null) ? null : a.concat("Array");
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = eie.a(cls2.getName());
            str = a3 == null ? cls2.getCanonicalName() : a3;
        }
        if (str != null) {
            return e29Var.L(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        nn6.k("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // uy5
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        bi9 x;
        switch (this.a) {
            case 0:
                break;
            default:
                boolean[] zArr = (boolean[]) this.b;
                if (z && (x = imageReceiver.x()) != null) {
                    byte b = 0;
                    if (!zArr[0]) {
                        x.J(0, false, false);
                        cm.f3(new j45(x, b));
                        zArr[0] = true;
                        break;
                    }
                }
                break;
        }
    }

    @Override // pm2
    public final void v(float f, float f2) {
        d1a d1aVar;
        ve2 ve2Var;
        a0a a0aVar = (a0a) this.b;
        zz9 zz9Var = a0aVar.g0;
        if (zz9Var == null || (ve2Var = (d1aVar = a0aVar.a).F) == null) {
            return;
        }
        ve2Var.I0(d1aVar.E, zz9Var.c);
    }

    @Override // fsd
    public final void y(Bundle bundle) {
        ttd ttdVar = (ttd) this.b;
        ReentrantLock reentrantLock = ttdVar.o;
        reentrantLock.lock();
        try {
            ttdVar.m = sw2.f;
            ttdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean z() {
        gsd gsdVar = ((trd) this.b).d;
        return gsdVar != null && gsdVar.g();
    }

    @Override // mfa
    public final void w() {
    }

    @Override // k35
    public final void x() {
    }

    public /* synthetic */ d99(di4 di4Var, vd9 vd9Var) {
        this.a = (byte) 25;
        this.b = vd9Var;
    }

    public /* synthetic */ d99(kf8 kf8Var) {
        this.a = (byte) 2;
        this.b = (g5e) kf8Var.b;
    }

    public /* synthetic */ d99(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d99(m2d m2dVar, k2d k2dVar) {
        this(m2dVar, k2dVar, z53.b);
        this.a = (byte) 19;
        m2dVar.getClass();
    }

    private final void F(ImageReceiver imageReceiver) {
    }

    @Override // k35
    public final void onLongPress(MotionEvent motionEvent) {
    }

    public /* synthetic */ d99(byte b) {
        this.a = b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d99(dx4 dx4Var) {
        this(dx4Var.f(), dx4Var.c(), dx4Var.d());
        this.a = (byte) 19;
        dx4Var.getClass();
    }

    private final void j(int i, Drawable drawable) {
    }

    private final void k(int i, Drawable drawable) {
    }

    @Override // pm2
    public final void h(View view, float f, float f2) {
    }

    @Override // pm2
    public final void j0(View view, float f, float f2) {
    }

    @Override // pm2
    public final void r(View view, float f, float f2) {
    }

    private final void c(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
