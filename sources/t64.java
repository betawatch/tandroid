// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.media.Rating;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.io.EOFException;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class t64 implements rf9, soc, je6, aq5, sd1, wp5, kj9, sz7, yj4, q58, v22, eh9, g6d, e2c, o39 {
    public Object a;

    public t64(byte b) {
        switch (b) {
            case 10:
                this.a = new p68(10);
                break;
            case 13:
                this.a = Collections.newSetFromMap(new WeakHashMap());
                break;
            case 18:
                this.a = new Bundle();
                break;
            case 27:
                this.a = new Paint(2);
                break;
            default:
                this.a = new nv4(5, 1.0f, false, (byte) 0);
                break;
        }
    }

    public static oe6 j0(Looper looper, Object obj, String str) {
        z6f.i(obj, "Listener must not be null");
        z6f.i(looper, "Looper must not be null");
        return new oe6(looper, obj, str);
    }

    public static void o0(String str, TreeMap treeMap) {
        String[] split = str.split(":", 2);
        if (split.length < 2) {
            return;
        }
        String trim = split[0].trim();
        String trim2 = split[1].trim();
        List list = (List) treeMap.get(trim);
        if (list == null) {
            list = new ArrayList();
            treeMap.put(trim, list);
        }
        list.add(trim2);
    }

    @Override // v22
    public final void A(p1 p1Var) {
        p1Var.run();
    }

    @Override // e2c
    public final void B(boolean z, float f) {
        gv8 gv8Var = (gv8) this.a;
        whb whbVar = gv8Var.d;
        if (whbVar != null) {
            whbVar.Z = f;
            whbVar.j = true;
            mpc mpcVar = gv8Var.e;
            if (mpcVar == null || mpcVar.U() == -9223372036854775807L) {
                return;
            }
            gv8Var.m((long) (f * gv8Var.e.U()));
        }
    }

    @Override // o39
    public final void C() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // v22
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var;
        o98 o98Var = (o98) this.a;
        if (o98Var.getParentActivity() == null || (b32Var = o98Var.S0) == null) {
            return;
        }
        if (i != 8) {
            if (i != 7) {
                b32Var.Y(i);
                o98Var.J1(i);
                return;
            }
            b32Var.W(true);
        }
        HashMap<Object, Object> selectedPhotos = o98Var.S0.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = o98Var.S0.p1.getSelectedPhotosOrder();
        if (selectedPhotos.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            qu6 qu6Var = (qu6) selectedPhotos.get(selectedPhotosOrder.get(i4));
            mga mgaVar = new mga();
            String str = qu6Var.h;
            if (str != null) {
                mgaVar.c = str;
            } else {
                mgaVar.c = qu6Var.I;
            }
            arrayList.add(mgaVar);
            qu6Var.e();
        }
        o98Var.K1(arrayList);
    }

    @Override // sd1
    public final long D() {
        return ((vk8) this.a).getCaptionsVideoPosition();
    }

    @Override // kj9
    public final boolean E() {
        return true;
    }

    @Override // e2c
    public final void F(float f) {
        gv8 gv8Var = (gv8) this.a;
        whb whbVar = gv8Var.d;
        if (whbVar == null) {
            return;
        }
        whbVar.s0 = f;
        whbVar.j = true;
        gv8Var.y(true);
    }

    @Override // e2c
    public final void G(boolean z) {
        gv8 gv8Var = (gv8) this.a;
        if (gv8Var.i()) {
            gv8Var.F.getClass();
        }
        gv8Var.x(-4, z);
    }

    @Override // g6d
    public final void H(Canvas canvas, u5d u5dVar) {
        Paint paint = (Paint) this.a;
        paint.setAlpha(u5dVar.a);
        canvas.save();
        canvas.concat(u5dVar.c);
        canvas.drawBitmap(u5dVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override // e2c
    public final void I(float f, int i) {
        ArrayList arrayList;
        gv8 gv8Var = (gv8) this.a;
        whb whbVar = gv8Var.d;
        if (whbVar == null || (arrayList = whbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((whb) gv8Var.d.T.get(i)).P = f;
    }

    @Override // sd1
    public final FrameLayout J() {
        return (vk8) this.a;
    }

    @Override // sd1
    public final long K() {
        return ((vk8) this.a).getCaptionsTrimEnd();
    }

    @Override // q58
    public final void K1(float f) {
        rkb rkbVar = (rkb) this.a;
        nf8.e(rkbVar.g1).k(String.valueOf(e21.a.indexOf(rkbVar.p0.getCurrentBrush())), f);
        cqb cqbVar = rkbVar.b1;
        cqbVar.c = f;
        rkbVar.y0(cqbVar, null, false);
    }

    @Override // e2c
    public final void L(float f) {
        gv8 gv8Var = (gv8) this.a;
        whb whbVar = gv8Var.d;
        if (whbVar == null) {
            return;
        }
        whbVar.P = f;
        gv8Var.b();
    }

    @Override // v22
    public final void M0() {
        bm.w1(((o98) this.a).fragmentView.findFocus());
    }

    @Override // yj4
    public final int N(int i) {
        return 0;
    }

    @Override // yj4
    public final void O(zj4 zj4Var, boolean z) {
        rs1 rs1Var = ((jt7) this.a).x;
        if (rs1Var != null) {
            rs1Var.E(zj4Var.a);
        }
    }

    @Override // e2c
    public final void P(long j) {
        gv8 gv8Var = (gv8) this.a;
        whb whbVar = gv8Var.d;
        if (whbVar == null) {
            return;
        }
        whbVar.r0 = j;
        whbVar.j = true;
        gv8Var.y(true);
    }

    @Override // e2c
    public final void Q(boolean z) {
        ky9 ky9Var;
        nlb nlbVar = ((clb) ((gv8) this.a)).D0;
        rkb rkbVar = nlbVar.w1;
        if (rkbVar != null) {
            ky9 ky9Var2 = null;
            if (!z) {
                if (rkbVar.getSelectedEntity() instanceof ky9) {
                    nlbVar.w1.x0(null, true);
                    return;
                }
                return;
            }
            if (rkbVar.getSelectedEntity() instanceof ky9) {
                return;
            }
            j58 j58Var = nlbVar.w1.s0;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= j58Var.getChildCount()) {
                    ky9Var = null;
                    break;
                }
                View childAt = j58Var.getChildAt(i2);
                if (childAt instanceof ky9) {
                    ky9Var = (ky9) childAt;
                    break;
                }
                i2++;
            }
            if (ky9Var != null) {
                rkb rkbVar2 = nlbVar.w1;
                j58 j58Var2 = rkbVar2.s0;
                while (true) {
                    if (i >= j58Var2.getChildCount()) {
                        break;
                    }
                    View childAt2 = j58Var2.getChildAt(i);
                    if (childAt2 instanceof ky9) {
                        ky9Var2 = (ky9) childAt2;
                        break;
                    }
                    i++;
                }
                rkbVar2.x0(ky9Var2, true);
            }
        }
    }

    @Override // e2c
    public final void R(float f, int i) {
        ArrayList arrayList;
        gv8 gv8Var = (gv8) this.a;
        whb whbVar = gv8Var.d;
        if (whbVar == null || (arrayList = whbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((whb) gv8Var.d.T.get(i)).V = f;
    }

    @Override // eh9
    public final void S(View view, boolean z) {
        if (z == ((wh8) this.a).Y && (view instanceof qg8)) {
            qg8 qg8Var = (qg8) view;
            qg8Var.y.d(qg8Var);
        }
    }

    @Override // sd1
    public final long T() {
        return ((vk8) this.a).getCaptionsTrimStart();
    }

    @Override // e2c
    public final void U(float f) {
        gv8 gv8Var = (gv8) this.a;
        whb whbVar = gv8Var.d;
        if (whbVar == null) {
            return;
        }
        whbVar.F = f;
        whbVar.j = true;
        gv8Var.w(true);
    }

    @Override // v22
    public final boolean U1() {
        return false;
    }

    @Override // v22
    public final boolean V() {
        return false;
    }

    @Override // sd1
    public final void W(yd1 yd1Var) {
        ((vk8) this.a).U(yd1Var);
    }

    @Override // e2c
    public final void X(float f) {
        gv8 gv8Var = (gv8) this.a;
        whb whbVar = gv8Var.d;
        if (whbVar == null) {
            return;
        }
        whbVar.E = f;
        whbVar.j = true;
        gv8Var.w(true);
    }

    @Override // kj9
    public final void Y() {
        uk8 uk8Var = (uk8) this.a;
        uk8Var.b.a.i();
        uk8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = uk8Var.L;
        Drawable[] drawableArr = PhotoViewer.f9;
        photoViewer.g2(true, true);
    }

    @Override // e2c
    public final void Z(float f, int i) {
        ArrayList arrayList;
        gv8 gv8Var = (gv8) this.a;
        whb whbVar = gv8Var.d;
        if (whbVar == null || (arrayList = whbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((whb) gv8Var.d.T.get(i)).W = f;
    }

    @Override // e2c
    public final void a0(float f) {
        whb whbVar = ((gv8) this.a).d;
        if (whbVar == null) {
            return;
        }
        whbVar.a0 = f;
        whbVar.j = true;
    }

    @Override // yj4
    public final boolean b() {
        return !((jt7) this.a).N;
    }

    @Override // e2c
    public final void b0() {
        ((gv8) this.a).p(null);
    }

    @Override // e2c
    public final void c(int i) {
        wn2 wn2Var = ((gv8) this.a).F;
        if (wn2Var != null) {
            ArrayList arrayList = wn2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                vn2 vn2Var = (vn2) obj;
                if (vn2Var.a == i) {
                    vn2Var.b.e(true, 1.0f);
                    wn2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override // eh9
    public final boolean c0(int i) {
        wh8 wh8Var = (wh8) this.a;
        gu6 gu6Var = wh8Var.K;
        return wh8Var.b.containsKey(gu6Var != null ? Integer.valueOf(((qu6) gu6Var.e.get(i)).C) : ((uu6) wh8Var.f.get(i)).B);
    }

    @Override // yj4
    public final void d() {
        ((jt7) this.a).v();
    }

    @Override // sd1
    public final void d0(long j) {
        o94 o94Var;
        PhotoViewer photoViewer = ((vk8) this.a).U1;
        mpc mpcVar = photoViewer.G2;
        if (mpcVar == null || (o94Var = mpcVar.d) == null || !o94Var.c0()) {
            return;
        }
        photoViewer.G2.o0(j);
    }

    @Override // rf9
    public final void e() {
        ((wk4) this.a).j0.finish();
    }

    @Override // e2c
    public final void e0(float f) {
        gv8 gv8Var = (gv8) this.a;
        whb whbVar = gv8Var.d;
        if (whbVar == null) {
            return;
        }
        whbVar.t0 = f;
        whbVar.j = true;
        gv8Var.y(true);
    }

    @Override // je6
    public final void e2(int i, int i2) {
        ((w05) this.a).r1.n(i + 1, i2, null);
    }

    @Override // yj4
    public final boolean f(bk4 bk4Var) {
        return false;
    }

    @Override // e2c
    public final void f0(int i, long j) {
        ArrayList arrayList;
        gv8 gv8Var = (gv8) this.a;
        whb whbVar = gv8Var.d;
        if (whbVar == null || (arrayList = whbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((whb) gv8Var.d.T.get(i)).X = j;
    }

    @Override // rf9
    public final boolean g(float f, float f2, int i, View view) {
        wk4 wk4Var = (wk4) this.a;
        if (view instanceof foa) {
            wk4Var.f(((foa) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof ioa) {
            wk4Var.f(((ioa) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof boa) {
            wk4Var.f(((boa) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof mz2) {
            wk4Var.f(((mz2) view).getMessageObject(), view, 0);
            return true;
        }
        if (view instanceof ji3) {
            if (!wk4Var.p0.u()) {
                ji3 ji3Var = (ji3) view;
                if (ji3Var.Z(f)) {
                    wk4Var.j0.y(ji3Var);
                    return true;
                }
            }
            wk4Var.f(((ji3) view).getMessage(), view, 0);
        }
        return true;
    }

    @Override // sd1
    public final void g0(e74 e74Var) {
        ((vk8) this.a).m0(e74Var);
    }

    @Override // q58
    public final float get() {
        rkb rkbVar = (rkb) this.a;
        e21 currentBrush = rkbVar.p0.getCurrentBrush();
        int i = rkbVar.g1;
        return currentBrush == null ? nf8.e(i).i : nf8.e(i).f(String.valueOf(e21.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // rf9
    public final void h(float f) {
        ((wk4) this.a).j0.h(f);
    }

    @Override // kj9
    public final void h0() {
        ((uk8) this.a).x.setViewHidden(true);
    }

    @Override // o39
    public final void i(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.a).setResultCode(i);
    }

    public final void i0(StringBuilder sb, Iterator it) {
        y26 y26Var = (y26) this.a;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(y26.e(entry.getKey()));
            sb.append("=");
            sb.append(y26.e(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) y26Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(y26.e(entry2.getKey()));
                sb.append("=");
                sb.append(y26.e(entry2.getValue()));
            }
        }
    }

    @Override // soc
    public final void invalidate() {
        ((rp4) this.a).o.invalidate();
    }

    @Override // e2c
    public final void j(float f) {
        gv8 gv8Var = (gv8) this.a;
        whb whbVar = gv8Var.d;
        if (whbVar == null) {
            return;
        }
        whbVar.u0 = f;
        whbVar.j = true;
        gv8Var.b();
    }

    @Override // yj4
    public final boolean k() {
        return false;
    }

    @Override // e2c
    public final void k0(long j) {
        gv8 gv8Var = (gv8) this.a;
        whb whbVar = gv8Var.d;
        if (whbVar == null) {
            return;
        }
        whbVar.D = j;
        whbVar.j = true;
        gv8Var.w(true);
    }

    @Override // sd1
    public final void l(boolean z) {
        vk8 vk8Var = (vk8) this.a;
        PhotoViewer photoViewer = vk8Var.U1;
        mpc mpcVar = photoViewer.G2;
        if (mpcVar != null) {
            if (z) {
                if (mpcVar.c0()) {
                    vk8Var.T1 = true;
                    photoViewer.m();
                    photoViewer.G2.f0();
                    return;
                }
                return;
            }
            if (vk8Var.T1) {
                vk8Var.T1 = false;
                if (photoViewer.H2 || photoViewer.T0()) {
                    return;
                }
                photoViewer.G2.g0();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0355, code lost:
    
        if (r7.equals("HOME") == false) goto L167;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ViewGroup l0(Activity activity, int i) {
        boolean z;
        String str;
        cg8 cg8Var;
        am amVar;
        int i2;
        String str2;
        eg8 eg8Var = (eg8) this.a;
        ArrayList arrayList = eg8Var.B1;
        ArrayList arrayList2 = eg8Var.C1;
        boolean z2 = i != 0;
        if (z2) {
            cg8 cg8Var2 = new cg8(activity);
            TextView textView = new TextView(activity);
            cg8Var2.a = textView;
            int i3 = vxb.A6;
            int i4 = eg8.E1;
            rxb rxbVar = eg8Var.H0;
            boolean z3 = eg8Var.z1;
            xyb.X(textView, i3, rxbVar);
            textView.setTextSize(1, 16.0f);
            textView.setSingleLine(false);
            textView.setGravity((fi6.a0 ? 5 : 3) | 48);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            boolean z4 = fi6.a0;
            cg8Var2.addView(textView, x2f.d(-1, -1.0f, (z4 ? 5 : 3) | 48, z4 ? z3 ? 17 : 64 : 72.0f, 10.0f, z4 ? 72.0f : z3 ? 17 : 64, 0.0f));
            TextView textView2 = new TextView(activity);
            cg8Var2.b = textView2;
            xyb.X(textView2, vxb.t6, eg8Var.H0);
            zs8.x(textView2, 1, 13.0f, 1, 1);
            textView2.setSingleLine(true);
            textView2.setGravity(fi6.a0 ? 5 : 3);
            boolean z5 = fi6.a0;
            cg8Var2.addView(textView2, x2f.d(-2, -2.0f, z5 ? 5 : 3, z5 ? z3 ? 17 : 64 : 72.0f, 35.0f, z5 ? 72.0f : z3 ? 17 : 64, 0.0f));
            ImageView imageView = new ImageView(activity);
            cg8Var2.c = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            xyb.s(imageView, vxb.g6, eg8Var.H0, PorterDuff.Mode.MULTIPLY);
            boolean z6 = fi6.a0;
            cg8Var2.addView(imageView, x2f.d(-2, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 20.0f, 20.0f, z6 ? 20.0f : 0.0f, 0.0f));
            cg8Var = cg8Var2;
            if (!z3) {
                Switch r8 = new Switch(activity, null);
                cg8Var2.d = r8;
                int i5 = vxb.G6;
                int i6 = vxb.H6;
                int i7 = vxb.X5;
                r8.d(i5, i6, i7, i7);
                cg8Var2.addView(r8, x2f.d(37, 40.0f, (fi6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                cg8Var = cg8Var2;
            }
        } else {
            ?? dg8Var = new dg8(activity);
            dg8Var.setOrientation(1);
            TLRPC.TL_userContact_old2 tL_userContact_old2 = eg8Var.D1;
            if (arrayList2.size() == 1 && arrayList.size() == 0) {
                str = ((am) arrayList2.get(0)).c(true);
                z = false;
            } else {
                TLRPC.UserStatus userStatus = tL_userContact_old2.status;
                if (userStatus == null || userStatus.expires == 0) {
                    z = true;
                    str = null;
                } else {
                    str = fi6.d0(eg8Var.a, tL_userContact_old2, null, null);
                    z = true;
                }
            }
            ad0 ad0Var = new ad0((rxb) null);
            ad0Var.s(bm.M(30.0f));
            ad0Var.q(tL_userContact_old2);
            mf0 mf0Var = new mf0(activity);
            mf0Var.setRoundRadius(bm.M(40.0f));
            mf0Var.g(tL_userContact_old2, ad0Var);
            dg8Var.addView(mf0Var, x2f.t(80, 80, 49, 0, 32, 0, 0));
            TextView textView3 = new TextView(activity);
            zs8.w(textView3, 1, 17.0f);
            xyb.X(textView3, vxb.d5, eg8Var.H0);
            textView3.setSingleLine(true);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView3.setEllipsize(truncateAt);
            textView3.setText(by2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name));
            dg8Var.addView(textView3, x2f.t(-2, -2, 49, 10, 10, 10, str != null ? 0 : 27));
            cg8Var = dg8Var;
            if (str != null) {
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                xyb.X(textView4, vxb.l5, eg8Var.H0);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setText(str);
                dg8Var.addView(textView4, x2f.t(-2, -2, 49, 10, 3, 10, z ? 27 : 11));
                cg8Var = dg8Var;
            }
        }
        if (z2) {
            cg8 cg8Var3 = cg8Var;
            int i8 = eg8Var.v1;
            char c = 2;
            if (i < i8 || i >= eg8Var.w1) {
                amVar = (am) arrayList.get(i - eg8Var.x1);
                int i9 = amVar.c;
                if (i9 == 1) {
                    i2 = R.drawable.msg_mention;
                } else if (i9 == 2) {
                    i2 = R.drawable.msg_location;
                } else if (i9 == 3) {
                    i2 = R.drawable.msg_link;
                } else {
                    if (i9 != 4) {
                        if (i9 == 5) {
                            i2 = R.drawable.msg_calendar2;
                        } else if (i9 == 6) {
                            i2 = "ORG".equalsIgnoreCase(amVar.a(true)) ? R.drawable.msg_work : R.drawable.msg_jobtitle;
                        }
                    }
                    i2 = R.drawable.msg_info;
                }
            } else {
                amVar = (am) arrayList2.get(i - i8);
                i2 = R.drawable.msg_calls;
            }
            boolean z7 = i != eg8Var.u1 - 1;
            cg8Var3.a.setText(amVar.c(true));
            TextView textView5 = cg8Var3.b;
            int i10 = amVar.c;
            if (i10 == 4) {
                str2 = fi6.M0(2131751746, null);
            } else if (i10 == 3) {
                str2 = fi6.M0(2131751740, null);
            } else if (i10 == 5) {
                str2 = fi6.M0(2131751762, null);
            } else if (i10 == 6) {
                str2 = "ORG".equalsIgnoreCase(amVar.a(true)) ? fi6.M0(2131751751, null) : fi6.M0(2131751750, null);
            } else {
                int indexOf = amVar.b.indexOf(58);
                if (indexOf < 0) {
                    str2 = "";
                } else {
                    String substring = amVar.b.substring(0, indexOf);
                    if (amVar.c != 20) {
                        String[] split = substring.split(";");
                        for (int i11 = 0; i11 < split.length; i11++) {
                            if (split[i11].indexOf(61) < 0) {
                                substring = split[i11];
                            }
                        }
                        if (substring.startsWith("X-")) {
                            substring = substring.substring(2);
                        }
                        switch (substring.hashCode()) {
                            case -2015525726:
                                if (substring.equals("MOBILE")) {
                                    c = 0;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2064738:
                                if (substring.equals("CELL")) {
                                    c = 1;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2223327:
                                break;
                            case 2464291:
                                if (substring.equals("PREF")) {
                                    c = 3;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2670353:
                                if (substring.equals("WORK")) {
                                    c = 4;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 75532016:
                                if (substring.equals("OTHER")) {
                                    c = 5;
                                    break;
                                }
                                c = 65535;
                                break;
                            default:
                                c = 65535;
                                break;
                        }
                        switch (c) {
                            case 0:
                            case 1:
                                substring = fi6.M0(2131746933, null);
                                break;
                            case 2:
                                substring = fi6.M0(2131746935, null);
                                break;
                            case 3:
                                substring = fi6.M0(2131746934, null);
                                break;
                            case 4:
                                substring = fi6.M0(2131746923, null);
                                break;
                            case 5:
                                substring = fi6.M0(2131746924, null);
                                break;
                        }
                    } else {
                        substring = substring.substring(2).split(";")[0];
                    }
                    str2 = substring.substring(0, 1).toUpperCase() + substring.substring(1).toLowerCase();
                }
            }
            textView5.setText(str2);
            Switch r2 = cg8Var3.d;
            if (r2 != null) {
                r2.c(amVar.d, false);
            }
            cg8Var3.c.setImageResource(i2);
            cg8Var3.e = z7;
            cg8Var3.setWillNotDraw(!z7);
        }
        return cg8Var;
    }

    @Override // je6
    public final void l1(int i, int i2) {
        ((w05) this.a).r1.q(i + 1, i2);
    }

    @Override // eh9
    public final void m(boolean z) {
        dr5 dr5Var;
        wh8 wh8Var = (wh8) this.a;
        wh8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            dr5Var = ((e) wh8Var).parentLayout;
            dr5Var.getView().requestDisallowInterceptTouchEvent(true);
        }
        wh8Var.L.i1(true);
    }

    public final void m0() {
        ((dt4) this.a).d.R();
    }

    @Override // e2c
    public final void n(float f) {
        gv8 gv8Var = (gv8) this.a;
        whb whbVar = gv8Var.d;
        if (whbVar == null) {
            return;
        }
        whbVar.G = f;
        whbVar.j = true;
        gv8Var.b();
    }

    public final void n0(a27 a27Var, f17 f17Var, ArrayList arrayList) {
        t55 t55Var = (t55) this.a;
        if (a27Var != t55Var.y || f17Var == null) {
            if (a27Var == t55Var.e) {
                if (f17Var != null) {
                    t55Var.n(t55Var.d, f17Var);
                }
                t55Var.d.n(arrayList);
                return;
            }
            return;
        }
        i27 i27Var = t55Var.x.a;
        String d = f17Var.d();
        j27 j27Var = new j27(i27Var, d, t55Var.b(i27Var, d), false);
        j27Var.i(f17Var);
        if (t55Var.d != j27Var) {
            t55Var.h(t55Var, j27Var, t55Var.y, 3, t55Var.x, arrayList);
            t55Var.x = null;
            t55Var.y = null;
        }
    }

    @Override // sd1
    public final FrameLayout o() {
        return ((vk8) this.a).U1.f0;
    }

    @Override // wp5
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((zj6) this.a).m(location);
    }

    @Override // e2c
    public final void p(long j, boolean z) {
        gv8 gv8Var = (gv8) this.a;
        if (!z) {
            gv8Var.m(j);
            return;
        }
        mpc mpcVar = gv8Var.e;
        if (mpcVar != null) {
            mpcVar.p0(j, true);
            return;
        }
        if (gv8Var.i()) {
            gv8Var.F.m(j, true);
            return;
        }
        mpc mpcVar2 = gv8Var.E;
        if (mpcVar2 != null) {
            mpcVar2.p0(j, false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        r3.N(r9);
        r8 = r3.b;
        r3.O(6);
        r9 = r3.z();
        r10 = r9 + 10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
    
        if (r1 == (-1)) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        if ((r17.g() + r9) <= r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0073, code lost:
    
        zpd.f("Id3Peeker", "Skipping ID3 tag with tagLength=" + r10 + " greater than input length=" + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008f, code lost:
    
        if (r6 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        r6 = new byte[r10];
        java.lang.System.arraycopy(r3.a, r8, r6, 0, 10);
        r17.f(r6, 10, r9, false);
        r6 = new ds5(r18).c(r10, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
    
        r17.a(r9, false);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hm7 p0(yd3 yd3Var, bs5 bs5Var, int i) {
        int i2;
        long j = yd3Var.c;
        p68 p68Var = (p68) this.a;
        int i3 = 0;
        hm7 hm7Var = null;
        loop0: while (true) {
            int i4 = 0;
            while (true) {
                int i5 = i4 % 10;
                int i6 = i5 + 10;
                if (i5 == 0 && i4 != 0) {
                    byte[] bArr = p68Var.a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i7 = i4 == 0 ? 10 : 1;
                try {
                    yd3Var.f(p68Var.a, i6 - i7, i7, false);
                    p68Var.N(i5);
                    p68Var.M(i6);
                    if (p68Var.a() < 3) {
                        e95.k("position=", p68Var.b, ", limit=", p68Var.c);
                        return null;
                    }
                    int D = p68Var.D();
                    p68Var.b -= 3;
                    if (D != 4801587) {
                        if (gqd.a(p68Var.i()) != -1) {
                            break loop0;
                        }
                    } else {
                        p68Var.O(3);
                        int A = p68Var.A();
                        if (A >= 2 && A <= 4) {
                            break;
                        }
                    }
                    if (i4 == 0) {
                        p68Var.c(20);
                    }
                    i4++;
                    if (i4 > i) {
                        break loop0;
                    }
                } catch (EOFException unused) {
                }
            }
            i3 += i2;
        }
        yd3Var.f = 0;
        yd3Var.a(i3, false);
        return hm7Var;
    }

    @Override // sd1
    public final rxb q() {
        return ((vk8) this.a).r1;
    }

    @Override // je6
    public final void q0(int i, int i2) {
        ((w05) this.a).r1.p(i + 1, i2);
    }

    @Override // sd1
    public final yd1 r() {
        return ((vk8) this.a).W();
    }

    public final void r0(String str, Bitmap bitmap) {
        Integer num = (Integer) rz6.c.get(str);
        if (num == null || num.intValue() == 2) {
            ((Bundle) this.a).putParcelable(str, bitmap);
        } else {
            ei6.j(go4.x("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    @Override // sz7
    public final edd r1(View view, edd eddVar) {
        yc7 yc7Var = (yc7) this.a;
        sw5 I0 = bm.I0(eddVar, false);
        yc7Var.d = I0;
        yc7Var.G.setPadding(I0.a, I0.b, I0.c, I0.d);
        yc7Var.F.requestLayout();
        return edd.b;
    }

    @Override // kj9
    public final void s() {
        uk8 uk8Var = (uk8) this.a;
        uk8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new qf6(uk8Var, (byte) 4)).setInterpolator(f73.h);
    }

    public final void s0(long j, String str) {
        Integer num = (Integer) rz6.c.get(str);
        if (num == null || num.intValue() == 0) {
            ((Bundle) this.a).putLong(str, j);
        } else {
            ei6.j(go4.x("The ", str, " key cannot be used to put a long"));
        }
    }

    @Override // eh9
    public final boolean t(int i) {
        return ((wh8) this.a).M.d(i) == 0;
    }

    public final void t0(String str, tb9 tb9Var) {
        Rating rating;
        float f = tb9Var.b;
        Integer num = (Integer) rz6.c.get(str);
        if (num != null && num.intValue() != 3) {
            ei6.j(go4.x("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.a;
        Rating rating2 = tb9Var.c;
        if (rating2 == null) {
            boolean b = tb9Var.b();
            int i = tb9Var.a;
            if (b) {
                switch (i) {
                    case 1:
                        rating2 = Rating.newHeartRating(i == 1 && f == 1.0f);
                        tb9Var.c = rating2;
                        break;
                    case 2:
                        rating2 = Rating.newThumbRating(i == 2 && f == 1.0f);
                        tb9Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, tb9Var.a());
                        tb9Var.c = rating2;
                        break;
                    case 6:
                        if (i != 6 || !tb9Var.b()) {
                            f = -1.0f;
                        }
                        rating2 = Rating.newPercentageRating(f);
                        tb9Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            tb9Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    public final void u0(String str, String str2) {
        Integer num = (Integer) rz6.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.a).putCharSequence(str, str2);
        } else {
            ei6.j(go4.x("The ", str, " key cannot be used to put a String"));
        }
    }

    public final void v0(CharSequence charSequence, String str) {
        Integer num = (Integer) rz6.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.a).putCharSequence(str, charSequence);
        } else {
            ei6.j(go4.x("The ", str, " key cannot be used to put a CharSequence"));
        }
    }

    public final void w0() {
        o89 o89Var = (o89) this.a;
        o89Var.getClass();
        try {
            ovd ovdVar = (ovd) o89Var.b;
            Parcel R = ovdVar.R();
            int i = zvd.a;
            R.writeInt(0);
            ovdVar.V(R, 2);
        } catch (RemoteException e) {
            oad.g(e);
        }
    }

    @Override // sd1
    public final yd1 x() {
        b56 b56Var = ((vk8) this.a).A0;
        for (int i = 0; i < b56Var.getChildCount(); i++) {
            if (b56Var.getChildAt(i) instanceof yd1) {
                return (yd1) b56Var.getChildAt(i);
            }
        }
        return null;
    }

    public final void x0() {
        o89 o89Var = (o89) this.a;
        o89Var.getClass();
        try {
            ovd ovdVar = (ovd) o89Var.b;
            Parcel R = ovdVar.R();
            int i = zvd.a;
            R.writeInt(0);
            ovdVar.V(R, 3);
        } catch (RemoteException e) {
            oad.g(e);
        }
    }

    @Override // e2c
    public final void y() {
        gv8 gv8Var = (gv8) this.a;
        gv8Var.s(null, null, true);
        nlb nlbVar = ((clb) gv8Var).D0;
        clb clbVar = nlbVar.Y0;
        if (clbVar != null) {
            clbVar.s(null, null, true);
        }
        rkb rkbVar = nlbVar.w1;
        if (rkbVar != null) {
            rkbVar.h0();
        }
        dlb dlbVar = nlbVar.d1;
        if (dlbVar != null) {
            dlbVar.setHasRoundVideo(false);
        }
        whb whbVar = nlbVar.L1;
        if (whbVar != null) {
            File file = whbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                whbVar = nlbVar.L1;
                whbVar.o0 = null;
            }
            if (whbVar.p0 != null) {
                try {
                    new File(nlbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                nlbVar.L1.p0 = null;
            }
        }
    }

    public final void y0() {
        o89 o89Var = (o89) this.a;
        o89Var.getClass();
        try {
            ovd ovdVar = (ovd) o89Var.b;
            Parcel R = ovdVar.R();
            int i = zvd.a;
            R.writeInt(0);
            ovdVar.V(R, 1);
        } catch (RemoteException e) {
            oad.g(e);
        }
    }

    @Override // je6
    public final void z(int i, int i2) {
        ((w05) this.a).r1.j(i + 1, i2 + 1);
    }

    public final void z0(wo5 wo5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list == null || (str = (String) list.get(0)) == null || str.length() == 0) {
            return;
        }
        synchronized (((k9d) this.a).c) {
        }
        throw new c28(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), wo5Var);
    }

    @Override // v22
    public final void B0() {
    }

    @Override // kj9
    public final void u() {
    }

    @Override // kj9
    public final void w() {
    }

    @Override // v22
    public final void T0(Object obj) {
    }

    @Override // yj4
    public final void a(float f) {
    }

    @Override // v22
    public final void i1(TLRPC.User user) {
    }

    @Override // yj4
    public final void v(int i) {
    }

    @Override // yj4
    public final void M(int i, int i2) {
    }

    public /* synthetic */ t64(Object obj) {
        this.a = obj;
    }

    @Override // v22
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
