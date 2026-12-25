// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import j$.util.DesugarCollections;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class sp4 implements c1b, md9, u9, cw5, zva, qn8, m45, cy6, cga, vca, uxb, uo4, zc8, s42, yo9 {
    public static sp4 c;
    public static sp4 d;
    public final /* synthetic */ byte a;
    public Object b;

    public sp4(byte b) {
        this.a = b;
        switch (b) {
            case 13:
                this.b = x06.p();
                break;
            case 22:
                this.b = new yd8();
                break;
            default:
                this.b = new SparseArray();
                break;
        }
    }

    public static sp4 A(boolean z) {
        if (z) {
            sp4 sp4Var = d;
            if (sp4Var != null) {
                return sp4Var;
            }
            Point point = cn.q;
            sp4 sp4Var2 = new sp4("pip_round_", point.x, point.y);
            d = sp4Var2;
            return sp4Var2;
        }
        sp4 sp4Var3 = c;
        if (sp4Var3 != null) {
            return sp4Var3;
        }
        Point point2 = cn.q;
        sp4 sp4Var4 = new sp4("pip_floating_", point2.x, point2.y);
        c = sp4Var4;
        return sp4Var4;
    }

    public static sp4 y(Object obj) {
        if (obj != null) {
            return new sp4(obj, (byte) 11);
        }
        pod.j("instance cannot be null");
        return null;
    }

    public final l17 B(s25 s25Var) {
        SparseArray sparseArray = (SparseArray) this.b;
        k35 k35Var = (k35) sparseArray.get(s25Var.a);
        if (k35Var == null) {
            int i = s25Var.b;
            int i2 = s25Var.a;
            long j = s25Var.d;
            String str = s25Var.e;
            k35Var = new k35(s25Var, new l17(i, i2, s25Var.f, s25Var.g, s25Var.h, s25Var.i, j, s25Var.j, str, s25Var.c));
            sparseArray.put(i2, k35Var);
        }
        return k35Var.b;
    }

    public final sp4 C(hw5 hw5Var) {
        qc6 qc6Var = (qc6) this.b;
        LatLng latLng = new LatLng(hw5Var.a, hw5Var.b);
        qc6Var.getClass();
        double d2 = qc6Var.b;
        double d3 = latLng.a;
        qc6Var.b = Math.min(d2, d3);
        qc6Var.c = Math.max(qc6Var.c, d3);
        boolean isNaN = Double.isNaN(qc6Var.d);
        double d4 = latLng.b;
        if (isNaN) {
            qc6Var.d = d4;
            qc6Var.e = d4;
            return this;
        }
        double d5 = qc6Var.d;
        double d6 = qc6Var.e;
        if (d5 > d6 ? !(d5 <= d4 || d4 <= d6) : !(d5 <= d4 && d4 <= d6)) {
            if (((d5 - d4) + 360.0d) % 360.0d < ((d4 - d6) + 360.0d) % 360.0d) {
                qc6Var.d = d4;
                return this;
            }
            qc6Var.e = d4;
        }
        return this;
    }

    public final s25 D(l17 l17Var) {
        k35 k35Var = (k35) ((SparseArray) this.b).get(l17Var.C);
        if (k35Var == null || k35Var.b != l17Var) {
            return null;
        }
        return k35Var.a;
    }

    public final void E(r35 r35Var, j35 j35Var) {
        for (int size = ((SparseArray) this.b).size() - 1; size >= 0; size--) {
            k35 k35Var = (k35) ((SparseArray) this.b).valueAt(size);
            s25 s25Var = k35Var.a;
            s25 c2 = r35Var.c(s25Var.a, s25Var.c);
            if (c2 == null) {
                c2 = r35Var.c(k35Var.a.a, !r3.c);
            }
            if (c2 == null) {
                if (!j35Var.c(k35Var.b)) {
                    ((SparseArray) this.b).removeAt(size);
                }
            } else if (c2 != k35Var.a) {
                l17 l17Var = k35Var.b;
                boolean z = (TextUtils.equals(l17Var.I, c2.e) && l17Var.H == c2.j && l17Var.D == c2.d) ? false : true;
                l17Var.B = c2.b;
                l17Var.D = c2.d;
                l17Var.I = c2.e;
                l17Var.J = c2.f;
                l17Var.E = c2.g;
                l17Var.F = c2.h;
                l17Var.G = c2.i;
                l17Var.H = c2.j;
                if (z) {
                    synchronized (l17Var) {
                        l17Var.V = false;
                        l17Var.W = false;
                        l17Var.m = 0L;
                        l17Var.P = 0L;
                        l17Var.b = c2.c;
                    }
                }
                k35Var.a = c2;
            } else {
                continue;
            }
        }
    }

    @Override // vca
    public final jv6 G0() {
        return null;
    }

    @Override // s42
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        y42 y42Var;
        wg8 wg8Var = (wg8) this.b;
        if (wg8Var.getParentActivity() == null || (y42Var = wg8Var.V0) == null) {
            return;
        }
        if (i != 8) {
            if (i != 7) {
                y42Var.X(i);
                wg8Var.Q1(i);
                return;
            }
            y42Var.V(true);
        }
        HashMap<Object, Object> selectedPhotos = wg8Var.V0.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = wg8Var.V0.s1.getSelectedPhotosOrder();
        if (selectedPhotos.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            l17 l17Var = (l17) selectedPhotos.get(selectedPhotosOrder.get(i4));
            dpa dpaVar = new dpa();
            String str = l17Var.h;
            if (str != null) {
                dpaVar.c = str;
            } else {
                dpaVar.c = l17Var.I;
            }
            arrayList.add(dpaVar);
            l17Var.e();
        }
        wg8Var.R1(arrayList);
    }

    @Override // zc8
    public final void J1(float f) {
        ytb ytbVar = (ytb) this.b;
        vm8.e(ytbVar.l1).k(String.valueOf(t31.a.indexOf(ytbVar.s0.getCurrentBrush())), f);
        lzb lzbVar = ytbVar.g1;
        lzbVar.c = f;
        ytbVar.y0(lzbVar, null, false);
    }

    @Override // s42
    public final boolean K() {
        return false;
    }

    @Override // qn8
    public final void L() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((i06) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // s42
    public final boolean M0() {
        return false;
    }

    @Override // yo9
    public final void O(View view, boolean z) {
        if (z == ((gp8) this.b).b0 && (view instanceof yn8)) {
            yn8 yn8Var = (yn8) view;
            yn8Var.y.c(yn8Var);
        }
    }

    @Override // yo9
    public final boolean T(int i) {
        gp8 gp8Var = (gp8) this.b;
        b17 b17Var = gp8Var.N;
        return gp8Var.b.containsKey(b17Var != null ? Integer.valueOf(((l17) b17Var.e.get(i)).C) : ((p17) gp8Var.f.get(i)).B);
    }

    @Override // uo4
    public final boolean b() {
        return !((o08) this.b).Q;
    }

    @Override // cy6
    public final Object c(Object obj, Object obj2) {
        return ((k15) this.b).apply(obj2);
    }

    @Override // m45
    public final void d() {
        nt1 nt1Var = (nt1) this.b;
        View view = nt1Var.a;
        if (view != null) {
            view.setPressed(false);
            nt1Var.a.setSelected(false);
        }
        View view2 = nt1Var.n;
        if (view2 == null || nt1Var.d) {
            return;
        }
        view2.callOnClick();
        nt1Var.d = true;
    }

    @Override // uo4
    public final void e() {
        ((o08) this.b).y();
    }

    @Override // cga
    public final int e0() {
        return 0;
    }

    @Override // uo4
    public final boolean f(xo4 xo4Var) {
        return false;
    }

    @Override // yo9
    public final void g(boolean z) {
        dx5 dx5Var;
        gp8 gp8Var = (gp8) this.b;
        gp8Var.a0 = z ? (byte) 1 : (byte) 0;
        if (z) {
            dx5Var = ((e) gp8Var).parentLayout;
            dx5Var.getView().requestDisallowInterceptTouchEvent(true);
        }
        gp8Var.O.j1(true);
    }

    @Override // zc8
    public final float get() {
        ytb ytbVar = (ytb) this.b;
        t31 currentBrush = ytbVar.s0.getCurrentBrush();
        int i = ytbVar.l1;
        return currentBrush == null ? vm8.e(i).i : vm8.e(i).f(String.valueOf(t31.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // cga
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        qb3 qb3Var = (qb3) this.b;
        sb.append((Object) qb3Var.a.getText());
        sb.append(" ");
        sb.append((Object) qb3Var.b.getText());
        return sb.toString();
    }

    @Override // uo4
    public final boolean h() {
        return false;
    }

    @Override // vca
    public final boolean h1(int i) {
        return true;
    }

    @Override // uxb
    public final /* synthetic */ kxb j(int i, int i2, byte[] bArr) {
        return bxb.d(this, bArr, i2);
    }

    @Override // s42
    public final void j0() {
        cn.x1(((wg8) this.b).fragmentView.findFocus());
    }

    @Override // qn8
    public final void k(ArrayList arrayList) {
        ((i06) this.b).e(arrayList, false);
    }

    @Override // vca
    public final void k1(ArrayList arrayList) {
        ne7 ne7Var = (ne7) this.b;
        String str = ne7Var.d0;
        if (str != null) {
            ne7Var.U(str, ne7Var.g0, ne7Var.h0, ne7Var.f0, ne7Var.e0);
        }
    }

    @Override // vca
    public final void l(int i) {
        ((ne7) this.b).f();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0064  */
    @Override // cga
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(boolean z, float f) {
        int i;
        float B;
        int i2;
        int i3;
        qb3 qb3Var = (qb3) this.b;
        if (f <= 0.25f) {
            B = y50.B(f, 0.25f, 536576.0f, 512000.0f);
        } else {
            float f2 = f - 0.25f;
            if (f2 < 0.25f) {
                B = y50.B(f2, 0.25f, 9437184.0f, 1048576.0f);
            } else {
                float f3 = f2 - 0.25f;
                if (f3 > 0.25f) {
                    i = (int) ((((f3 - 0.25f) / 0.25f) * 1.9922944E9f) + 1.048576E8f);
                    long j = i;
                    qb3Var.b.setText(uo6.a0("AutodownloadSizeLimitUpTo", null, 2131753726, cn.j0(j, false, false)));
                    qb3Var.d = j;
                    a4c[] a4cVarArr = qb3Var.h;
                    AnimatorSet[] animatorSetArr = qb3Var.n;
                    i2 = qb3Var.e;
                    i3 = qb3Var.r.videosRow;
                    if (i2 != i3) {
                        qb3Var.f.setText(uo6.a0("AutoDownloadPreloadVideoInfo", null, 2131753764, cn.j0(j, false, false)));
                        boolean z2 = i > 2097152;
                        if (z2 != a4cVarArr[0].isEnabled()) {
                            ArrayList arrayList = new ArrayList();
                            a4cVarArr[0].e(arrayList, z2);
                            AnimatorSet animatorSet = animatorSetArr[0];
                            if (animatorSet != null) {
                                animatorSet.cancel();
                                animatorSetArr[0] = null;
                            }
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            animatorSetArr[0] = animatorSet2;
                            animatorSet2.playTogether(arrayList);
                            animatorSetArr[0].addListener(new xi2((Object) qb3Var, (byte) 9));
                            animatorSetArr[0].setDuration(150L);
                            animatorSetArr[0].start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                B = y50.B(f3, 0.25f, 9.437184E7f, 1.048576E7f);
            }
        }
        i = (int) B;
        long j2 = i;
        qb3Var.b.setText(uo6.a0("AutodownloadSizeLimitUpTo", null, 2131753726, cn.j0(j2, false, false)));
        qb3Var.d = j2;
        a4c[] a4cVarArr2 = qb3Var.h;
        AnimatorSet[] animatorSetArr2 = qb3Var.n;
        i2 = qb3Var.e;
        i3 = qb3Var.r.videosRow;
        if (i2 != i3) {
        }
    }

    @Override // uo4
    public final int o(int i) {
        return 0;
    }

    @Override // m45
    public final boolean onDown(MotionEvent motionEvent) {
        nt1 nt1Var = (nt1) this.b;
        View view = nt1Var.a;
        if (view != null) {
            view.setPressed(true);
            nt1Var.a.setSelected(true);
            nt1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        }
        return true;
    }

    @Override // m45
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // m45
    public final void onLongPress(MotionEvent motionEvent) {
        nt1 nt1Var = (nt1) this.b;
        wx1 wx1Var = nt1Var.x;
        if (nt1Var.a != null) {
            wx1Var.o9 = zf0.b(wx1Var, nt1Var.w, wx1Var.p6, wx1Var.c(), wx1Var.Ma);
            o8 o8Var = wx1Var.o9;
            if (o8Var != null) {
                nt1Var.b = o8Var;
                o8Var.setOnDismissListener(new z6(nt1Var, (byte) 3));
                wx1Var.E0.I0();
                wx1Var.G0.R = false;
                ImageView imageView = nt1Var.w;
                wx1Var.Xb(imageView);
                wx1Var.E6(false, imageView != wx1Var.C1, 0.3f);
                wx1Var.M7(false);
                gv1 gv1Var = wx1Var.S3;
                if (gv1Var != null) {
                    gv1Var.d(1, true);
                }
                UndoView undoView = wx1Var.R3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                ju1 ju1Var = wx1Var.e0;
                if (ju1Var == null || ju1Var.getEditField() == null) {
                    return;
                }
                wx1Var.e0.getEditField().setAllowDrawCursor(false);
            }
        }
    }

    @Override // m45
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // m45
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View view;
        nt1 nt1Var = (nt1) this.b;
        if (nt1Var.e || (view = nt1Var.a) == null) {
            return false;
        }
        view.callOnClick();
        nt1Var.e = true;
        return true;
    }

    @Override // yo9
    public final boolean p(int i) {
        return ((gp8) this.b).P.d(i) == 0;
    }

    @Override // zva
    public final boolean p0() {
        if (!cn.G3()) {
            return true;
        }
        ((ul5) this.b).Y0().k(0L, 33, null, null, null, null);
        return true;
    }

    @Override // u9
    public final void q(Object obj) {
        Map map = (Map) obj;
        fz4 fz4Var = (fz4) this.b;
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
        }
        bz4 bz4Var = (bz4) fz4Var.F.pollFirst();
        if (bz4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
        } else {
            String str = bz4Var.a;
            if (fz4Var.c.u(str) == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
            }
        }
    }

    @Override // uo4
    public final void r(vo4 vo4Var, boolean z) {
        eu1 eu1Var = ((o08) this.b).x;
        if (eu1Var != null) {
            eu1Var.E(vo4Var.a);
        }
    }

    @Override // uxb
    public final void s(byte[] bArr, int i, int i2, txb txbVar, ly2 ly2Var) {
        m93 a;
        yd8 yd8Var = (yd8) this.b;
        yd8Var.L(i2 + i, bArr);
        yd8Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (yd8Var.a() > 0) {
            tjf.e("Incomplete Mp4Webvtt Top Level box header found.", yd8Var.a() >= 8);
            int m = yd8Var.m() - 8;
            if (yd8Var.m() == 1987343459) {
                CharSequence charSequence = null;
                l93 l93Var = null;
                while (m > 0) {
                    tjf.e("Incomplete vtt cue box header found.", m >= 8);
                    int m2 = yd8Var.m();
                    int m3 = yd8Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = yd8Var.a;
                    int i4 = yd8Var.b;
                    String str = swc.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    yd8Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        kmd kmdVar = new kmd();
                        lmd.e(str2, kmdVar);
                        l93Var = kmdVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = lmd.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (l93Var != null) {
                    l93Var.a = charSequence;
                    l93Var.b = null;
                    a = l93Var.a();
                } else {
                    Pattern pattern = lmd.a;
                    kmd kmdVar2 = new kmd();
                    kmdVar2.c = charSequence;
                    a = kmdVar2.a().a();
                }
                arrayList.add(a);
            } else {
                yd8Var.O(m);
            }
        }
        ly2Var.accept(new p93(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // uxb
    public final int t() {
        return 2;
    }

    @Override // vca
    public final jv6 t0() {
        return null;
    }

    public final String toString() {
        switch (this.a) {
            case 12:
                awb awbVar = awb.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((la) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            default:
                return super.toString();
        }
    }

    @Override // s42
    public final void u(o1 o1Var) {
        o1Var.run();
    }

    public final nc5 v() {
        qc6 qc6Var = (qc6) this.b;
        rjf.j("no included points", !Double.isNaN(qc6Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(qc6Var.b, qc6Var.d), new LatLng(qc6Var.c, qc6Var.e));
        nc5 nc5Var = new nc5();
        nc5Var.a = latLngBounds;
        return nc5Var;
    }

    public final a77 x() {
        a77 a77Var = (a77) this.b;
        if (a77Var.a == null) {
            to6.k("media cannot be null.");
            return null;
        }
        if (!Double.isNaN(a77Var.d) && a77Var.d < 0.0d) {
            to6.k("startTime cannot be negative or NaN.");
            return null;
        }
        if (Double.isNaN(a77Var.e)) {
            to6.k("playbackDuration cannot be NaN.");
            return null;
        }
        if (!Double.isNaN(a77Var.f) && a77Var.f >= 0.0d) {
            return a77Var;
        }
        to6.k("preloadTime cannot be negative or Nan.");
        return null;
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
    public final ViewGroup z(Activity activity, int i) {
        boolean z;
        String str;
        kn8 kn8Var;
        bn bnVar;
        int i2;
        String str2;
        mn8 mn8Var = (mn8) this.b;
        ArrayList arrayList = mn8Var.E1;
        ArrayList arrayList2 = mn8Var.F1;
        boolean z2 = i != 0;
        if (z2) {
            kn8 kn8Var2 = new kn8(activity);
            TextView textView = new TextView(activity);
            kn8Var2.a = textView;
            int i3 = d7c.A6;
            int i4 = mn8.H1;
            z6c z6cVar = mn8Var.K0;
            boolean z3 = mn8Var.C1;
            f8c.X(textView, i3, z6cVar);
            textView.setTextSize(1, 16.0f);
            textView.setSingleLine(false);
            textView.setGravity((uo6.a0 ? 5 : 3) | 48);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            boolean z4 = uo6.a0;
            kn8Var2.addView(textView, eff.d(-1, -1.0f, (z4 ? 5 : 3) | 48, z4 ? z3 ? 17 : 64 : 72.0f, 10.0f, z4 ? 72.0f : z3 ? 17 : 64, 0.0f));
            TextView textView2 = new TextView(activity);
            kn8Var2.b = textView2;
            f8c.X(textView2, d7c.t6, mn8Var.K0);
            k09.x(textView2, 1, 13.0f, 1, 1);
            textView2.setSingleLine(true);
            textView2.setGravity(uo6.a0 ? 5 : 3);
            boolean z5 = uo6.a0;
            kn8Var2.addView(textView2, eff.d(-2, -2.0f, z5 ? 5 : 3, z5 ? z3 ? 17 : 64 : 72.0f, 35.0f, z5 ? 72.0f : z3 ? 17 : 64, 0.0f));
            ImageView imageView = new ImageView(activity);
            kn8Var2.c = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            f8c.s(imageView, d7c.g6, mn8Var.K0, PorterDuff.Mode.MULTIPLY);
            boolean z6 = uo6.a0;
            kn8Var2.addView(imageView, eff.d(-2, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 20.0f, 20.0f, z6 ? 20.0f : 0.0f, 0.0f));
            kn8Var = kn8Var2;
            if (!z3) {
                Switch r8 = new Switch(activity, null);
                kn8Var2.d = r8;
                int i5 = d7c.G6;
                int i6 = d7c.H6;
                int i7 = d7c.X5;
                r8.d(i5, i6, i7, i7);
                kn8Var2.addView(r8, eff.d(37, 40.0f, (uo6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                kn8Var = kn8Var2;
            }
        } else {
            ?? ln8Var = new ln8(activity);
            ln8Var.setOrientation(1);
            TLRPC.TL_userContact_old2 tL_userContact_old2 = mn8Var.G1;
            if (arrayList2.size() == 1 && arrayList.size() == 0) {
                str = ((bn) arrayList2.get(0)).c(true);
                z = false;
            } else {
                TLRPC.UserStatus userStatus = tL_userContact_old2.status;
                if (userStatus == null || userStatus.expires == 0) {
                    z = true;
                    str = null;
                } else {
                    str = uo6.d0(mn8Var.a, tL_userContact_old2, null, null);
                    z = true;
                }
            }
            le0 le0Var = new le0((z6c) null);
            le0Var.s(cn.M(30.0f));
            le0Var.q(tL_userContact_old2);
            yg0 yg0Var = new yg0(activity);
            yg0Var.setRoundRadius(cn.M(40.0f));
            yg0Var.g(tL_userContact_old2, le0Var);
            ln8Var.addView(yg0Var, eff.t(80, 80, 49, 0, 32, 0, 0));
            TextView textView3 = new TextView(activity);
            k09.w(textView3, 1, 17.0f);
            f8c.X(textView3, d7c.d5, mn8Var.K0);
            textView3.setSingleLine(true);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView3.setEllipsize(truncateAt);
            textView3.setText(h03.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name));
            ln8Var.addView(textView3, eff.t(-2, -2, 49, 10, 10, 10, str != null ? 0 : 27));
            kn8Var = ln8Var;
            if (str != null) {
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                f8c.X(textView4, d7c.l5, mn8Var.K0);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setText(str);
                ln8Var.addView(textView4, eff.t(-2, -2, 49, 10, 3, 10, z ? 27 : 11));
                kn8Var = ln8Var;
            }
        }
        if (z2) {
            kn8 kn8Var3 = kn8Var;
            int i8 = mn8Var.y1;
            char c2 = 2;
            if (i < i8 || i >= mn8Var.z1) {
                bnVar = (bn) arrayList.get(i - mn8Var.A1);
                int i9 = bnVar.c;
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
                            i2 = "ORG".equalsIgnoreCase(bnVar.a(true)) ? R.drawable.msg_work : R.drawable.msg_jobtitle;
                        }
                    }
                    i2 = R.drawable.msg_info;
                }
            } else {
                bnVar = (bn) arrayList2.get(i - i8);
                i2 = R.drawable.msg_calls;
            }
            boolean z7 = i != mn8Var.x1 - 1;
            kn8Var3.a.setText(bnVar.c(true));
            TextView textView5 = kn8Var3.b;
            int i10 = bnVar.c;
            if (i10 == 4) {
                str2 = uo6.M0(2131751710, null);
            } else if (i10 == 3) {
                str2 = uo6.M0(2131751704, null);
            } else if (i10 == 5) {
                str2 = uo6.M0(2131751726, null);
            } else if (i10 == 6) {
                str2 = "ORG".equalsIgnoreCase(bnVar.a(true)) ? uo6.M0(2131751715, null) : uo6.M0(2131751714, null);
            } else {
                int indexOf = bnVar.b.indexOf(58);
                if (indexOf < 0) {
                    str2 = "";
                } else {
                    String substring = bnVar.b.substring(0, indexOf);
                    if (bnVar.c != 20) {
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
                                    c2 = 0;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 2064738:
                                if (substring.equals("CELL")) {
                                    c2 = 1;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 2223327:
                                break;
                            case 2464291:
                                if (substring.equals("PREF")) {
                                    c2 = 3;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 2670353:
                                if (substring.equals("WORK")) {
                                    c2 = 4;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 75532016:
                                if (substring.equals("OTHER")) {
                                    c2 = 5;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            default:
                                c2 = 65535;
                                break;
                        }
                        switch (c2) {
                            case 0:
                            case 1:
                                substring = uo6.M0(2131746856, null);
                                break;
                            case 2:
                                substring = uo6.M0(2131746858, null);
                                break;
                            case 3:
                                substring = uo6.M0(2131746857, null);
                                break;
                            case 4:
                                substring = uo6.M0(2131746846, null);
                                break;
                            case 5:
                                substring = uo6.M0(2131746847, null);
                                break;
                        }
                    } else {
                        substring = substring.substring(2).split(";")[0];
                    }
                    str2 = substring.substring(0, 1).toUpperCase() + substring.substring(1).toLowerCase();
                }
            }
            textView5.setText(str2);
            Switch r2 = kn8Var3.d;
            if (r2 != null) {
                r2.c(bnVar.d, false);
            }
            kn8Var3.c.setImageResource(i2);
            kn8Var3.e = z7;
            kn8Var3.setWillNotDraw(!z7);
        }
        return kn8Var;
    }

    @Override // zva
    public final void J() {
    }

    @Override // s42
    public final void g0() {
    }

    @Override // uxb
    public final void reset() {
    }

    @Override // cga
    public final void w() {
    }

    @Override // s42
    public final void A0(TLRPC.User user) {
    }

    @Override // uo4
    public final void a(float f) {
    }

    @Override // uo4
    public final void i(int i) {
    }

    @Override // s42
    public final void x0(Object obj) {
    }

    public /* synthetic */ sp4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public sp4(MediaInfo mediaInfo) {
        this.a = (byte) 20;
        a77 a77Var = new a77(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = a77Var;
        } else {
            to6.k("media cannot be null.");
            throw null;
        }
    }

    public sp4(JSONObject jSONObject) {
        this.a = (byte) 20;
        this.b = new a77(jSONObject);
    }

    @Override // nd9
    public final Object get() {
        switch (this.a) {
            case 1:
                fr4 fr4Var = (fr4) ((sp4) this.b).b;
                fr4Var.getClass();
                rra rraVar = rra.a;
                return rra.a(fr4Var);
            default:
                return this.b;
        }
    }

    public /* synthetic */ sp4(byte b, boolean z) {
        this.a = b;
    }

    public sp4(Context context, la7 la7Var) {
        this.a = (byte) 19;
        ka7 ka7Var = ((ba7) la7Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new x17(context, ka7Var);
        } else {
            this.b = new w17(context, ka7Var);
        }
    }

    @Override // uo4
    public final void m(int i, int i2) {
    }

    public sp4(String str, int i, int i2) {
        this.a = (byte) 2;
        this.b = a.b.getSharedPreferences(y50.h(i, i2, str, "_"), 0);
    }

    @Override // s42
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
