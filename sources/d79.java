// default package

import android.R;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.location.Location;
import android.media.MediaCodec;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.text.Editable;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.reflect.InvocationHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class d79 implements wn0, cvb, ple, sfa, bl, ov9, iw9, rva, v68, ake, toa, sza, fb3, uc8, qz6, vfa, of2, h9, one, WebMessageListenerBoundaryInterface, dq9 {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ d79() {
        this.a = (byte) 25;
    }

    @Override // of2
    public final boolean A1(ao aoVar) {
        return false;
    }

    @Override // fb3
    public final long B0(long j, long j2) {
        return 0L;
    }

    @Override // ov9
    public final void B1() {
        jz9 jz9Var = ((lz9) this.b).K;
        if (jz9Var != null) {
            uy9 uy9Var = ((qy9) jz9Var).a;
            jx9 jx9Var = uy9Var.U3;
            if (jx9Var != null) {
                jx9Var.g();
            }
            uy9Var.s3.onContentChanged();
        }
    }

    @Override // fb3
    public final long C(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        r26 J0 = an.J0(h8fVar, false);
        jba jbaVar = (jba) this.b;
        jbaVar.w.setPadding(J0.a, J0.b, J0.c, J0.d);
        jbaVar.s.requestLayout();
        return h8f.b;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        fx9 fx9Var = (fx9) this.b;
        fx9Var.E0(i, i2, z);
        hj7 hj7Var = fx9Var.S0;
        if (hj7Var != null) {
            hj7Var.g();
            fx9Var.S0 = null;
        }
    }

    @Override // sza
    public final c8 D0(String str) {
        c8 g = ((w66) this.b).g();
        g.setText(str);
        return g;
    }

    @Override // wn0
    public final int D1() {
        wn0 g2 = g2();
        if (g2 != null) {
            return g2.D1();
        }
        return 0;
    }

    @Override // ov9
    public final hod E0() {
        jz9 jz9Var = ((lz9) this.b).K;
        if (jz9Var != null) {
            return ((qy9) jz9Var).a.getTextSelectionHelper();
        }
        return null;
    }

    @Override // wn0
    public final int F0() {
        o3b o3bVar;
        o3b o3bVar2;
        wn0 g2 = g2();
        if (g2 == null) {
            return 0;
        }
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        o3bVar = ((e) profileActivity).simpleActionBar;
        if (o3bVar == null) {
            return 0;
        }
        o3bVar2 = ((e) profileActivity).simpleActionBar;
        if (o3bVar2.D0) {
            return g2.F0();
        }
        return 0;
    }

    @Override // toa
    public final void F1(Location location) {
        xoa xoaVar = (xoa) this.b;
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeo.geo = tL_geoPoint;
        tL_geoPoint.lat = an.c0(location.getLatitude());
        tL_messageMediaGeo.geo._long = an.c0(location.getLongitude());
        HashMap hashMap = xoaVar.n;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            hh7 hh7Var = (hh7) ((Map.Entry) it.next()).getValue();
            xoaVar.q0(voa.d(tL_messageMediaGeo, hh7.E0(hh7Var.k), hh7Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    @Override // iw9
    public final void G(jw9 jw9Var, int i, int i2) {
        t1a t1aVar;
        hod textSelectionHelper;
        v1a v1aVar = (v1a) this.b;
        if (v1aVar.x || i == i2 || (t1aVar = v1aVar.s) == null || (textSelectionHelper = ((by9) t1aVar).a.getTextSelectionHelper()) == null) {
            return;
        }
        jw9Var.post(new z11((Object) this, (Object) jw9Var, i2, (Object) textSelectionHelper, i, (byte) 4));
    }

    @Override // sfa
    public final void G0(float f) {
        hh7 hh7Var = ((fv9) this.b).T;
        if (hh7Var == null) {
            return;
        }
        hh7Var.b0 = f;
    }

    @Override // of2
    public final void H(vf2 vf2Var, int i, float f, float f2, boolean z) {
        ftd ftdVar = (ftd) this.b;
        ptb ptbVar = ftdVar.I;
        if (ftdVar.a()) {
            ftdVar.H = 0;
            vf2Var.invalidate();
            an.r(ptbVar);
            an.i3(ptbVar, 5000L);
        }
    }

    @Override // iw9
    public final void H1(jw9 jw9Var) {
        jn0 jn0Var;
        v1a v1aVar = (v1a) this.b;
        t1a t1aVar = v1aVar.s;
        if (t1aVar == null || (jn0Var = v1aVar.a) == null) {
            return;
        }
        uy9 uy9Var = ((by9) t1aVar).a;
        ArrayList arrayList = uy9Var.w3;
        long j = jn0Var.t;
        if (j != 0) {
            int i = -1;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((jn0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                    i = i2;
                }
            }
            if (i >= 0) {
                jx9 jx9Var = uy9Var.U3;
                if (jx9Var != null) {
                    jx9Var.d();
                }
                jn0 jn0Var2 = new jn0(new TL_iv.pageBlockParagraph(), 0, 0);
                ArrayList arrayList2 = jn0Var.k;
                ArrayList arrayList3 = jn0Var2.k;
                arrayList3.addAll(arrayList2);
                if (!arrayList3.isEmpty()) {
                    jl4.v(1, arrayList3);
                }
                arrayList.add(i + 1, jn0Var2);
                uy9Var.C4();
                uy9Var.j3.O(false);
                jx9 jx9Var2 = uy9Var.U3;
                if (jx9Var2 != null) {
                    jx9Var2.h();
                }
                uy9Var.post(new qx9(uy9Var, jn0Var2, (byte) 26));
            }
        }
    }

    @Override // ple
    public final int I(View view) {
        return bo9.w(view) - ((ViewGroup.MarginLayoutParams) ((co9) view.getLayoutParams())).leftMargin;
    }

    @Override // wn0
    public final float I0() {
        wn0 g2 = g2();
        if (g2 != null) {
            return g2.I0();
        }
        return -1.0f;
    }

    @Override // of2
    public final boolean J() {
        return false;
    }

    @Override // wn0
    public final float J0() {
        wn0 g2 = g2();
        if (g2 != null) {
            return g2.J0();
        }
        return -1.0f;
    }

    @Override // of2
    public final yt8 J1() {
        return null;
    }

    @Override // of2
    public final boolean L() {
        return false;
    }

    @Override // of2
    public final boolean L1(long j) {
        return false;
    }

    @Override // iw9
    public final boolean M(jw9 jw9Var) {
        return false;
    }

    @Override // ov9
    public final void M0(CharSequence charSequence) {
        jz9 jz9Var = ((lz9) this.b).K;
        if (jz9Var != null) {
            qy9 qy9Var = (qy9) jz9Var;
            if (charSequence == null || charSequence.length() <= 0) {
                return;
            }
            qy9Var.a.D4(charSequence.toString());
        }
    }

    @Override // uc8
    public final void M1(float f) {
        ((vlb) this.b).setOutlineWidth(f);
    }

    @Override // fb3
    public final dj9 N(long j) {
        return (dj9) this.b;
    }

    @Override // of2
    public final boolean N0(vf2 vf2Var, i8c i8cVar) {
        return false;
    }

    @Override // of2
    public final int O() {
        return 0;
    }

    @Override // of2
    public final String O0(vf2 vf2Var) {
        return null;
    }

    @Override // ple
    public final View O1(int i) {
        return ((bo9) this.b).q(i);
    }

    @Override // of2
    public final int Q(vf2 vf2Var) {
        return 0;
    }

    @Override // of2
    public final boolean Q0(vf2 vf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // iw9
    public final boolean Q1(boolean z) {
        return false;
    }

    @Override // fb3
    public final long R1() {
        return 0L;
    }

    @Override // one
    public final boolean S(int i) {
        ine ineVar = ((qne) this.b).P;
        if (ineVar == null) {
            return false;
        }
        return ineVar.c(i);
    }

    @Override // of2
    public final boolean S1(hh7 hh7Var) {
        return true;
    }

    @Override // of2
    public final ay1 T() {
        return null;
    }

    @Override // ple
    public final int U0() {
        bo9 bo9Var = (bo9) this.b;
        return bo9Var.m - bo9Var.D();
    }

    @Override // one
    public final void W0(ArrayList arrayList) {
        ine ineVar = ((qne) this.b).P;
        if (ineVar == null) {
            return;
        }
        ineVar.a(arrayList);
    }

    @Override // of2
    public final boolean W1(vf2 vf2Var, TLRPC.User user) {
        return false;
    }

    @Override // sfa
    public final void X(float f) {
        fv9 fv9Var = (fv9) this.b;
        hh7 hh7Var = fv9Var.T;
        if (hh7Var == null) {
            return;
        }
        hh7Var.b0 = f;
        MediaController.x().f0(fv9Var.T, f);
    }

    @Override // ov9
    public final god X0() {
        return (lz9) this.b;
    }

    @Override // ple
    public final int X1(View view) {
        return bo9.x(view) + ((ViewGroup.MarginLayoutParams) ((co9) view.getLayoutParams())).rightMargin;
    }

    @Override // of2
    public final boolean Y1(vf2 vf2Var) {
        return false;
    }

    @Override // of2
    public final boolean Z() {
        return false;
    }

    @Override // fb3
    public final long Z1(long j) {
        return 1L;
    }

    @Override // one
    public final void a(float f) {
        qne qneVar = (qne) this.b;
        View[] viewArr = qneVar.e;
        if (f == 1.0f) {
            if (viewArr[1] != null) {
                qneVar.G();
                qneVar.h.put(qneVar.f[1], viewArr[1]);
                qneVar.removeView(viewArr[1]);
                qneVar.F(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            qneVar.A(qneVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (qneVar.H) {
            qneVar.F(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            qneVar.F(viewArr[0], (-r0.getMeasuredWidth()) * f);
        } else {
            qneVar.F(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            qneVar.F(viewArr[0], r0.getMeasuredWidth() * f);
        }
        qneVar.w(false);
    }

    @Override // of2
    public final CharacterStyle a0(vf2 vf2Var) {
        return null;
    }

    @Override // sza
    public final c8 a2(int i, Runnable runnable, String str, boolean z, boolean z2) {
        w66 w66Var = (w66) this.b;
        int A = w66Var.A();
        w66Var.b(i, str, new k47((Object) runnable, z2, (Object) w66Var, (byte) 24), z);
        View z3 = w66Var.z(A);
        if (z3 instanceof c8) {
            return (c8) z3;
        }
        return null;
    }

    @Override // dq9
    public final void accept(Object obj, Object obj2) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        ldf ldfVar = (ldf) ((vdf) obj).k();
        mmd mmdVar = (mmd) this.b;
        Parcel c = ldfVar.c();
        pcf.b(c, mmdVar);
        try {
            ldfVar.b.transact(1, c, null, 1);
            c.recycle();
            taskCompletionSource.setResult(null);
        } catch (Throwable th) {
            c.recycle();
            throw th;
        }
    }

    @Override // of2
    public final boolean b() {
        switch (this.a) {
            case 23:
                return ((ftd) this.b).a();
            default:
                qne qneVar = (qne) this.b;
                return (qneVar.y || qneVar.L) ? false : true;
        }
    }

    @Override // cvb
    public final void b0(long j, int i, pl8 pl8Var) {
        r69 r69Var = (r69) this.b;
        int i2 = ProfileStoriesView.w0;
        r69Var.f(true, false);
        pl8Var.run();
    }

    @Override // ov9
    public final jn0 b1() {
        return ((lz9) this.b).a;
    }

    @Override // fb3
    public final long b2(long j, long j2) {
        return 1L;
    }

    @Override // qz6
    public final void c(int i, y83 y83Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, y83Var.i, j, i2);
    }

    @Override // of2
    public final boolean c0() {
        return ((ftd) this.b).a();
    }

    @Override // ov9
    public final boolean c1() {
        jz9 jz9Var = ((lz9) this.b).K;
        return jz9Var != null && ((qy9) jz9Var).a.e5();
    }

    @Override // one
    public final void d(int i, boolean z) {
        qne qneVar = (qne) this.b;
        qneVar.H = z;
        qneVar.d = i;
        qneVar.K(1);
        qneVar.y(i, z);
        View[] viewArr = qneVar.e;
        View view = viewArr[0];
        int measuredWidth = view != null ? view.getMeasuredWidth() : 0;
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                qneVar.F(view2, measuredWidth);
            } else {
                qneVar.F(view2, -measuredWidth);
            }
        }
    }

    @Override // ov9, iw9
    public final void e(jw9 jw9Var) {
        switch (this.a) {
            case 8:
                jz9 jz9Var = ((lz9) this.b).K;
                if (jz9Var != null) {
                    uy9 uy9Var = ((qy9) jz9Var).a;
                    uy9Var.r4(jw9Var);
                    uy9Var.s3.Y(jw9Var, true);
                    break;
                }
                break;
            default:
                t1a t1aVar = ((v1a) this.b).s;
                if (t1aVar != null) {
                    uy9 uy9Var2 = ((by9) t1aVar).a;
                    uy9Var2.r4(jw9Var);
                    uy9Var2.s3.Y(jw9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // fb3
    public final long f(long j) {
        return 0L;
    }

    @Override // ov9
    public final void f2() {
        jz9 jz9Var = ((lz9) this.b).K;
        if (jz9Var != null) {
            ((qy9) jz9Var).a.f4();
        }
    }

    @Override // vfa
    public final int g0() {
        ard ardVar = (ard) this.b;
        return ardVar.d - ardVar.c;
    }

    @Override // of2
    public final boolean g1(vf2 vf2Var, i8c i8cVar, boolean z) {
        return false;
    }

    public final wn0 g2() {
        o3b o3bVar;
        o3b o3bVar2;
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        o3bVar = ((e) profileActivity).simpleActionBar;
        if (o3bVar == null) {
            return null;
        }
        o3bVar2 = ((e) profileActivity).simpleActionBar;
        return o3bVar2.getMenuGlassColorProvider();
    }

    @Override // uc8
    public final float get() {
        return ((vlb) this.b).J;
    }

    @Override // vfa
    public final CharSequence getContentDescription() {
        ard ardVar = (ard) this.b;
        return String.valueOf(Math.round((ardVar.b.getProgress() * (ardVar.d - r0)) + ardVar.c));
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // qz6
    public final void h(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // of2
    public final boolean h1() {
        return false;
    }

    @Override // of2
    public final boolean i() {
        return true;
    }

    @Override // ple
    public final int i0() {
        return ((bo9) this.b).C();
    }

    @Override // of2
    public final /* synthetic */ boolean i1(hh7 hh7Var) {
        return wr1.a(hh7Var);
    }

    @Override // of2
    public final boolean i2(int i) {
        return false;
    }

    @Override // of2
    public final boolean j0(vf2 vf2Var, boolean z) {
        return false;
    }

    @Override // of2
    public final boolean j1(vf2 vf2Var, int i) {
        return i == ((ftd) this.b).H;
    }

    @Override // of2
    public final boolean j2(vf2 vf2Var, hh7 hh7Var) {
        return false;
    }

    @Override // one
    public final void k() {
        ((qne) this.b).q();
    }

    @Override // wn0
    public final int l() {
        wn0 g2 = g2();
        if (g2 != null) {
            return g2.l();
        }
        return fqd.u0(fqd.A8, ((ProfileActivity) this.b).D0);
    }

    @Override // wn0
    public final int l0() {
        o3b o3bVar;
        o3b o3bVar2;
        wn0 g2 = g2();
        if (g2 == null) {
            return 0;
        }
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        o3bVar = ((e) profileActivity).simpleActionBar;
        if (o3bVar == null) {
            return 0;
        }
        o3bVar2 = ((e) profileActivity).simpleActionBar;
        if (o3bVar2.D0) {
            return g2.l0();
        }
        return 0;
    }

    @Override // of2
    public final iod l2() {
        return null;
    }

    @Override // cvb
    public final boolean m(long j, int i, int i2, int i3, dvb dvbVar) {
        ImageReceiver imageReceiver;
        wb9 wb9Var;
        wb9 wb9Var2;
        dvbVar.b = null;
        dvbVar.c = null;
        r69 r69Var = (r69) this.b;
        o69 o69Var = r69Var.h;
        ArrayList arrayList = r69Var.x;
        if (r69Var.R < 0.2f) {
            dvbVar.b = o69Var.getImageReceiver();
            dvbVar.c = null;
            dvbVar.a = o69Var;
            dvbVar.h = 0.0f;
            dvbVar.i = an.q.y;
            dvbVar.g = (View) r69Var.getParent();
            dvbVar.d = r69Var.H;
            dvbVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 >= arrayList.size()) {
                imageReceiver = null;
                wb9Var = null;
                wb9Var2 = null;
                break;
            }
            wb9 wb9Var3 = (wb9) arrayList.get(i4);
            if (wb9Var3.e < 1.0f || wb9Var3.a != i2) {
                i4++;
            } else {
                int i5 = i4 - 1;
                int i6 = i4 - 2;
                wb9 d = ProfileStoriesView.d(i5 >= 0 ? (wb9) arrayList.get(i5) : null, i6 >= 0 ? (wb9) arrayList.get(i6) : null, wb9Var3);
                imageReceiver = wb9Var3.b;
                wb9Var2 = d;
                wb9Var = wb9Var3;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        dvbVar.c = imageReceiver;
        dvbVar.b = null;
        dvbVar.a = r69Var;
        dvbVar.h = 0.0f;
        dvbVar.i = an.q.y;
        dvbVar.g = (View) r69Var.getParent();
        if (wb9Var == null || wb9Var2 == null) {
            dvbVar.f = null;
            return true;
        }
        dvbVar.f = new ri(this, new RectF(wb9Var.m), wb9Var, new RectF(wb9Var2.m), wb9Var2);
        return true;
    }

    @Override // ov9
    public final void m1(int i, int i2) {
        jx9 jx9Var;
        jz9 jz9Var = ((lz9) this.b).K;
        if (jz9Var == null || (jx9Var = ((qy9) jz9Var).a.U3) == null) {
            return;
        }
        jx9Var.f(i, i2);
    }

    @Override // of2
    public final boolean n0(vf2 vf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // wn0
    public final float n1() {
        wn0 g2 = g2();
        if (g2 != null) {
            return g2.n1();
        }
        return 0.0f;
    }

    public final void n2() {
        yq9 yq9Var = ((ar9) this.b).d;
        if (yq9Var != null) {
            xq9 xq9Var = yq9Var.s;
            if (xq9Var != null) {
                yq9Var.cancelRunnable(xq9Var);
                yq9Var.s = null;
            }
            xq9 xq9Var2 = new xq9(yq9Var, (byte) 2);
            yq9Var.s = xq9Var2;
            yq9Var.postRunnable(xq9Var2, 1L);
        }
    }

    @Override // vfa
    public final void o(boolean z, float f) {
        ard ardVar = (ard) this.b;
        ardVar.L.M0(Math.round(((ardVar.d - r0) * f) + ardVar.c));
    }

    @Override // wn0
    public final int o1() {
        wn0 g2 = g2();
        if (g2 != null) {
            return g2.o1();
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z, InvocationHandler invocationHandler2) {
        rz rzVar;
        rz rzVar2;
        WebMessageBoundaryInterface webMessageBoundaryInterface = (WebMessageBoundaryInterface) g11.a(WebMessageBoundaryInterface.class, invocationHandler);
        InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
        h8a[] h8aVarArr = new h8a[ports.length];
        boolean z2 = false;
        for (int i = 0; i < ports.length; i++) {
            InvocationHandler invocationHandler3 = ports[i];
            h8a h8aVar = new h8a((byte) 16, z2);
            h8aVar.b = (WebMessagePortBoundaryInterface) g11.a(WebMessagePortBoundaryInterface.class, invocationHandler3);
            h8aVarArr[i] = h8aVar;
        }
        if (v4f.a.b()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) g11.a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type == 0) {
                rzVar = new rz(webMessagePayloadBoundaryInterface.getAsString());
            } else {
                if (type != 1) {
                    rzVar2 = null;
                    if (rzVar2 == null) {
                        JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) g11.a(JsReplyProxyBoundaryInterface.class, invocationHandler2);
                        ((r4f) this.b).a(webView, rzVar2, uri, z, (v76) jsReplyProxyBoundaryInterface.getOrCreatePeer(new fm(jsReplyProxyBoundaryInterface, (byte) 2)));
                        return;
                    }
                    return;
                }
                rzVar = new rz(webMessagePayloadBoundaryInterface.getAsArrayBuffer());
            }
        } else {
            rzVar = new rz(webMessageBoundaryInterface.getData());
        }
        rzVar2 = rzVar;
        if (rzVar2 == null) {
        }
    }

    @Override // ake
    public final void onRenderedFirstFrame() {
        an.h3(new bx9(this, (byte) 24));
    }

    @Override // ake
    public final void onStateChanged(boolean z, int i) {
        jfa jfaVar = (jfa) this.b;
        if (i == 4) {
            jfaVar.dismiss();
        } else {
            an.r(jfaVar.e0);
            an.i3(jfaVar.e0, 16L);
        }
    }

    @Override // ake
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // iw9
    public final boolean p() {
        return false;
    }

    @Override // toa
    public final void p1() {
        xoa xoaVar = (xoa) this.b;
        HashMap hashMap = xoaVar.n;
        xoaVar.getNotificationCenter().k(q28.T0, new HashMap(hashMap));
        hashMap.clear();
    }

    @Override // of2
    public final boolean q0(vf2 vf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // of2
    public final void q1(vf2 vf2Var, int i) {
        ftd ftdVar = (ftd) this.b;
        ptb ptbVar = ftdVar.I;
        if (ftdVar.a()) {
            ftdVar.H = 2;
            vf2Var.invalidate();
            an.r(ptbVar);
            an.i3(ptbVar, 5000L);
        }
    }

    public void q2() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // rva
    public final boolean r0() {
        switch (this.a) {
            case 10:
                if (an.H3()) {
                    ((z7a) this.b).M.k(0L, 33, null, null, null, null);
                    break;
                }
                break;
            default:
                p51 k = ((hdb) this.b).j().k(false);
                k.u = true;
                k.j();
                break;
        }
        return true;
    }

    public final xsa r2(JSONObject jSONObject) {
        ota gphVar;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            gphVar = new m9h((byte) 18);
        } else {
            gphVar = new gph((byte) 26);
        }
        return gphVar.b1((jgg) this.b, jSONObject);
    }

    @Override // ov9
    public final void s() {
        lz9 lz9Var = (lz9) this.b;
        jz9 jz9Var = lz9Var.K;
        if (jz9Var != null) {
            ((qy9) jz9Var).a.c4(lz9Var.a);
        }
    }

    @Override // fb3
    public final boolean s1() {
        return true;
    }

    public final void s2(qo9 qo9Var, bh9 bh9Var, bh9 bh9Var2) {
        int i;
        int i2;
        boolean z;
        qo9 W;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(qo9Var);
        recyclerView.h(qo9Var);
        qo9Var.q(false);
        h4b h4bVar = (h4b) recyclerView.g0;
        h4bVar.getClass();
        int i4 = bh9Var.b;
        int i5 = bh9Var.c;
        View view = qo9Var.a;
        if (bh9Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = bh9Var2.b;
            i = bh9Var2.c;
            i2 = i6;
        }
        if (qo9Var.j() || (i4 == i2 && i5 == i)) {
            int i7 = qo9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (W = recyclerView.W(childAt)) != null && !W.j() && (i3 = W.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            qo9Var.i = (qo9Var.h - i8) + (i8 * 1000);
            h4bVar.s(qo9Var, bh9Var);
            z = true;
        } else {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = h4bVar.r(qo9Var, bh9Var, i4, i5, i2, i);
        }
        if (z) {
            recyclerView.r0();
        }
    }

    @Override // qz6
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    @Override // of2
    public final boolean t0(vf2 vf2Var) {
        return false;
    }

    @Override // of2
    public final void t1(hh7 hh7Var, String str, String str2, String str3, String str4, int i, int i2) {
        ftd ftdVar = (ftd) this.b;
        ptb ptbVar = ftdVar.I;
        if (ftdVar.a()) {
            ftdVar.H = 2;
            an.r(ptbVar);
            an.i3(ptbVar, 5000L);
        }
    }

    public void t2() {
        View view;
        View view2 = (View) this.b;
        if (view2 != null) {
            if (view2.isInEditMode() || view2.onCheckIsTextEditor()) {
                view2.requestFocus();
                view = view2;
            } else {
                view = view2.getRootView().findFocus();
            }
            if (view == null) {
                view = view2.getRootView().findViewById(R.id.content);
            }
            if (view == null || !view.hasWindowFocus()) {
                return;
            }
            view.post(new he(view, (byte) 6));
        }
    }

    @Override // of2
    public final String u(long j) {
        return null;
    }

    @Override // of2
    public final int u0() {
        return 0;
    }

    @Override // of2
    public final void u1(vf2 vf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        f31.u(vf2Var.getContext(), str);
    }

    public final void u2(qo9 qo9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        bo9 bo9Var = recyclerView.y;
        View view = qo9Var.a;
        ul2 ul2Var = recyclerView.b;
        fa7 fa7Var = bo9Var.a;
        jc5 jc5Var = (jc5) fa7Var.b;
        int indexOfChild = ((RecyclerView) jc5Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((fl2) fa7Var.c).H(indexOfChild)) {
                fa7Var.F0(view);
            }
            jc5Var.g1(indexOfChild);
        }
        ul2Var.h(view);
    }

    @Override // iw9
    public final boolean v0(jw9 jw9Var) {
        return false;
    }

    @Override // of2
    public final boolean w1() {
        return false;
    }

    @Override // of2
    public final boolean x0(long j) {
        return false;
    }

    @Override // fb3
    public final long y(long j, long j2) {
        return 0L;
    }

    @Override // wn0
    public final int y0() {
        wn0 g2 = g2();
        if (g2 != null) {
            return g2.y0();
        }
        return 0;
    }

    @Override // iw9
    public final void y1(Editable editable) {
        ((v1a) this.b).h();
    }

    @Override // rva
    public final void z() {
        byte b = this.a;
    }

    @Override // sza
    public final void z0() {
        ((w66) this.b).k();
    }

    public /* synthetic */ d79(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ake
    public final void onRenderedFirstFrame(nl nlVar) {
    }

    private final void o2() {
    }

    private final void p2() {
    }

    @Override // of2
    public final void R0() {
    }

    @Override // one
    public final void T1() {
    }

    @Override // qz6
    public final void d1() {
    }

    @Override // of2
    public final void d2() {
    }

    @Override // qz6
    public final void flush() {
    }

    @Override // of2
    public final void j() {
    }

    @Override // of2
    public final void k2() {
    }

    @Override // of2
    public final void p0() {
    }

    @Override // of2
    public final void r() {
    }

    @Override // qz6
    public final void shutdown() {
    }

    @Override // qz6
    public final void start() {
    }

    @Override // iw9
    public final void w0() {
    }

    @Override // vfa
    public final void x() {
    }

    @Override // of2
    public final void z1() {
    }

    @Override // of2
    public final void B(vf2 vf2Var) {
    }

    @Override // of2
    public final void C0(vf2 vf2Var) {
    }

    @Override // of2
    public final void F(vf2 vf2Var) {
    }

    @Override // of2
    public final void G1(vf2 vf2Var) {
    }

    @Override // of2
    public final void I1(vf2 vf2Var) {
    }

    @Override // of2
    public final void K0(vf2 vf2Var) {
    }

    @Override // of2
    public final void P(vf2 vf2Var) {
    }

    @Override // of2
    public final void P0(vf2 vf2Var) {
    }

    @Override // of2
    public final void P1(vf2 vf2Var) {
    }

    @Override // of2
    public final void R(vf2 vf2Var) {
    }

    @Override // of2
    public final void S0(vf2 vf2Var) {
    }

    @Override // of2
    public final void U(hh7 hh7Var) {
    }

    @Override // of2
    public final void V0(vf2 vf2Var) {
    }

    @Override // of2
    public final void Y(int i) {
    }

    @Override // of2
    public final void Y0(vf2 vf2Var) {
    }

    @Override // iw9
    public final void Z0(CharSequence charSequence) {
    }

    @Override // of2
    public final void d0(hh7 hh7Var) {
    }

    @Override // of2
    public final void e0(String str) {
    }

    @Override // of2
    public final void e2(vf2 vf2Var) {
    }

    @Override // of2
    public final void f1(vf2 vf2Var) {
    }

    @Override // cvb
    public final void g(boolean z) {
    }

    @Override // of2
    public final void h0(vf2 vf2Var) {
    }

    @Override // of2
    public final void l1(eh7 eh7Var) {
    }

    @Override // of2
    public final void m2(vf2 vf2Var) {
    }

    @Override // of2
    public final void n(vf2 vf2Var) {
    }

    @Override // ake
    public final void onSeekFinished(nl nlVar) {
    }

    @Override // ake
    public final void onSeekStarted(nl nlVar) {
    }

    @Override // ake
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // of2
    public final void v1(vf2 vf2Var) {
    }

    @Override // of2
    public final void A0(vf2 vf2Var, boolean z) {
    }

    @Override // of2
    public final void H0(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // of2
    public final void K1(String str, String str2) {
    }

    @Override // of2
    public final void N1(vf2 vf2Var, hj8 hj8Var) {
    }

    @Override // of2
    public final void V(vf2 vf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // of2
    public final void V1(vf2 vf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // of2
    public final void f0(vf2 vf2Var, int i) {
    }

    @Override // of2
    public final void k0(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // of2
    public final void k1(vf2 vf2Var, boolean z) {
    }

    @Override // ake
    public final void onError(cke ckeVar, Exception exc) {
    }

    @Override // of2
    public final void s0(vf2 vf2Var, long j) {
    }

    @Override // fb3
    public final long t(long j, long j2) {
        return j2;
    }

    @Override // iw9
    public final void v(int i, int i2) {
    }

    @Override // of2
    public final void x1(vf2 vf2Var, ct0 ct0Var) {
    }

    @Override // of2
    public final void E(vf2 vf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // of2
    public final void E1(vf2 vf2Var, TLObject tLObject, boolean z) {
    }

    @Override // of2
    public final void K(vf2 vf2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // of2
    public final void L0(vf2 vf2Var, float f, float f2) {
    }

    @Override // of2
    public final void c2(vf2 vf2Var, float f, float f2) {
    }

    @Override // of2
    public final void e1(vf2 vf2Var, float f, float f2) {
    }

    @Override // of2
    public final void h2(vf2 vf2Var, boolean z, boolean z2) {
    }

    @Override // of2
    public final void m0(vf2 vf2Var, int i, int i2) {
    }

    @Override // of2
    public final void r1(vf2 vf2Var, boolean z, boolean z2) {
    }

    @Override // of2
    public final void w(vf2 vf2Var, float f, float f2) {
    }

    @Override // of2
    public final void A(vf2 vf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // of2
    public final void W(vf2 vf2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // of2
    public final void o0(vf2 vf2Var, float f, float f2, boolean z) {
    }

    @Override // ake
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // of2
    public final void q(vf2 vf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // of2
    public final void T0(vf2 vf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // of2
    public final void a1(vf2 vf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // of2
    public final void U1(vf2 vf2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }
}
