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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class up4 implements c2b, le9, u9, gw5, zwa, qo8, o45, ry6, cha, vda, azb, wo4, zd8, u42, yp9 {
    public static up4 c;
    public static up4 d;
    public final /* synthetic */ byte a;
    public Object b;

    public up4(byte b) {
        this.a = b;
        switch (b) {
            case 13:
                this.b = b16.p();
                break;
            case 22:
                this.b = new ye8();
                break;
            default:
                this.b = new SparseArray();
                break;
        }
    }

    public static up4 A(boolean z) {
        if (z) {
            up4 up4Var = d;
            if (up4Var != null) {
                return up4Var;
            }
            Point point = cn.q;
            up4 up4Var2 = new up4("pip_round_", point.x, point.y);
            d = up4Var2;
            return up4Var2;
        }
        up4 up4Var3 = c;
        if (up4Var3 != null) {
            return up4Var3;
        }
        Point point2 = cn.q;
        up4 up4Var4 = new up4("pip_floating_", point2.x, point2.y);
        c = up4Var4;
        return up4Var4;
    }

    public static up4 y(Object obj) {
        if (obj != null) {
            return new up4(obj, (byte) 11);
        }
        uod.j("instance cannot be null");
        return null;
    }

    public final a27 B(u25 u25Var) {
        SparseArray sparseArray = (SparseArray) this.b;
        m35 m35Var = (m35) sparseArray.get(u25Var.a);
        if (m35Var == null) {
            int i = u25Var.b;
            int i2 = u25Var.a;
            long j = u25Var.d;
            String str = u25Var.e;
            m35Var = new m35(u25Var, new a27(i, i2, u25Var.f, u25Var.g, u25Var.h, u25Var.i, j, u25Var.j, str, u25Var.c));
            sparseArray.put(i2, m35Var);
        }
        return m35Var.b;
    }

    public final up4 C(lw5 lw5Var) {
        tc6 tc6Var = (tc6) this.b;
        LatLng latLng = new LatLng(lw5Var.a, lw5Var.b);
        tc6Var.getClass();
        double d2 = tc6Var.b;
        double d3 = latLng.a;
        tc6Var.b = Math.min(d2, d3);
        tc6Var.c = Math.max(tc6Var.c, d3);
        boolean isNaN = Double.isNaN(tc6Var.d);
        double d4 = latLng.b;
        if (isNaN) {
            tc6Var.d = d4;
            tc6Var.e = d4;
            return this;
        }
        double d5 = tc6Var.d;
        double d6 = tc6Var.e;
        if (d5 > d6 ? !(d5 <= d4 || d4 <= d6) : !(d5 <= d4 && d4 <= d6)) {
            if (((d5 - d4) + 360.0d) % 360.0d < ((d4 - d6) + 360.0d) % 360.0d) {
                tc6Var.d = d4;
                return this;
            }
            tc6Var.e = d4;
        }
        return this;
    }

    public final u25 D(a27 a27Var) {
        m35 m35Var = (m35) ((SparseArray) this.b).get(a27Var.C);
        if (m35Var == null || m35Var.b != a27Var) {
            return null;
        }
        return m35Var.a;
    }

    public final void E(t35 t35Var, l35 l35Var) {
        for (int size = ((SparseArray) this.b).size() - 1; size >= 0; size--) {
            m35 m35Var = (m35) ((SparseArray) this.b).valueAt(size);
            u25 u25Var = m35Var.a;
            u25 c2 = t35Var.c(u25Var.a, u25Var.c);
            if (c2 == null) {
                c2 = t35Var.c(m35Var.a.a, !r3.c);
            }
            if (c2 == null) {
                if (!l35Var.d(m35Var.b)) {
                    ((SparseArray) this.b).removeAt(size);
                }
            } else if (c2 != m35Var.a) {
                a27 a27Var = m35Var.b;
                boolean z = (TextUtils.equals(a27Var.I, c2.e) && a27Var.H == c2.j && a27Var.D == c2.d) ? false : true;
                a27Var.B = c2.b;
                a27Var.D = c2.d;
                a27Var.I = c2.e;
                a27Var.J = c2.f;
                a27Var.E = c2.g;
                a27Var.F = c2.h;
                a27Var.G = c2.i;
                a27Var.H = c2.j;
                if (z) {
                    synchronized (a27Var) {
                        a27Var.V = false;
                        a27Var.W = false;
                        a27Var.m = 0L;
                        a27Var.P = 0L;
                        a27Var.b = c2.c;
                    }
                }
                m35Var.a = c2;
            } else {
                continue;
            }
        }
    }

    @Override // vda
    public final mv6 H0() {
        return null;
    }

    @Override // u42
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        a52 a52Var;
        wh8 wh8Var = (wh8) this.b;
        if (wh8Var.getParentActivity() == null || (a52Var = wh8Var.V0) == null) {
            return;
        }
        if (i != 8) {
            if (i != 7) {
                a52Var.X(i);
                wh8Var.Q1(i);
                return;
            }
            a52Var.V(true);
        }
        HashMap<Object, Object> selectedPhotos = wh8Var.V0.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = wh8Var.V0.s1.getSelectedPhotosOrder();
        if (selectedPhotos.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            a27 a27Var = (a27) selectedPhotos.get(selectedPhotosOrder.get(i4));
            dqa dqaVar = new dqa();
            String str = a27Var.h;
            if (str != null) {
                dqaVar.c = str;
            } else {
                dqaVar.c = a27Var.I;
            }
            arrayList.add(dqaVar);
            a27Var.e();
        }
        wh8Var.R1(arrayList);
    }

    @Override // u42
    public final boolean K() {
        return false;
    }

    @Override // zd8
    public final void K1(float f) {
        xub xubVar = (xub) this.b;
        vn8.e(xubVar.l1).k(String.valueOf(v31.a.indexOf(xubVar.s0.getCurrentBrush())), f);
        s0c s0cVar = xubVar.g1;
        s0cVar.c = f;
        xubVar.y0(s0cVar, null, false);
    }

    @Override // qo8
    public final void L() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((m06) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // u42
    public final boolean N0() {
        return false;
    }

    @Override // yp9
    public final void O(View view, boolean z) {
        if (z == ((gq8) this.b).b0 && (view instanceof yo8)) {
            yo8 yo8Var = (yo8) view;
            yo8Var.y.c(yo8Var);
        }
    }

    @Override // yp9
    public final boolean T(int i) {
        gq8 gq8Var = (gq8) this.b;
        q17 q17Var = gq8Var.N;
        return gq8Var.b.containsKey(q17Var != null ? Integer.valueOf(((a27) q17Var.e.get(i)).C) : ((e27) gq8Var.f.get(i)).B);
    }

    @Override // wo4
    public final boolean b() {
        return !((c18) this.b).Q;
    }

    @Override // ry6
    public final Object c(Object obj, Object obj2) {
        return ((m15) this.b).apply(obj2);
    }

    @Override // o45
    public final void d() {
        pt1 pt1Var = (pt1) this.b;
        View view = pt1Var.a;
        if (view != null) {
            view.setPressed(false);
            pt1Var.a.setSelected(false);
        }
        View view2 = pt1Var.n;
        if (view2 == null || pt1Var.d) {
            return;
        }
        view2.callOnClick();
        pt1Var.d = true;
    }

    @Override // wo4
    public final void e() {
        ((c18) this.b).y();
    }

    @Override // wo4
    public final boolean f(zo4 zo4Var) {
        return false;
    }

    @Override // cha
    public final int f0() {
        return 0;
    }

    @Override // yp9
    public final void g(boolean z) {
        hx5 hx5Var;
        gq8 gq8Var = (gq8) this.b;
        gq8Var.a0 = z ? (byte) 1 : (byte) 0;
        if (z) {
            hx5Var = ((e) gq8Var).parentLayout;
            hx5Var.getView().requestDisallowInterceptTouchEvent(true);
        }
        gq8Var.O.j1(true);
    }

    @Override // zd8
    public final float get() {
        xub xubVar = (xub) this.b;
        v31 currentBrush = xubVar.s0.getCurrentBrush();
        int i = xubVar.l1;
        return currentBrush == null ? vn8.e(i).i : vn8.e(i).f(String.valueOf(v31.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // cha
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        sb3 sb3Var = (sb3) this.b;
        sb.append((Object) sb3Var.a.getText());
        sb.append(" ");
        sb.append((Object) sb3Var.b.getText());
        return sb.toString();
    }

    @Override // wo4
    public final boolean h() {
        return false;
    }

    @Override // vda
    public final boolean i1(int i) {
        return true;
    }

    @Override // azb
    public final /* synthetic */ pyb j(int i, int i2, byte[] bArr) {
        return xyb.d(this, bArr, i2);
    }

    @Override // qo8
    public final void k(ArrayList arrayList) {
        ((m06) this.b).e(arrayList, false);
    }

    @Override // u42
    public final void k0() {
        cn.x1(((wh8) this.b).fragmentView.findFocus());
    }

    @Override // vda
    public final void l(int i) {
        ((cf7) this.b).f();
    }

    @Override // vda
    public final void l1(ArrayList arrayList) {
        cf7 cf7Var = (cf7) this.b;
        String str = cf7Var.d0;
        if (str != null) {
            cf7Var.U(str, cf7Var.g0, cf7Var.h0, cf7Var.f0, cf7Var.e0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0064  */
    @Override // cha
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(boolean z, float f) {
        int i;
        float B;
        int i2;
        int i3;
        sb3 sb3Var = (sb3) this.b;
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
                    sb3Var.b.setText(xo6.a0("AutodownloadSizeLimitUpTo", null, 2131753726, cn.j0(j, false, false)));
                    sb3Var.d = j;
                    g5c[] g5cVarArr = sb3Var.h;
                    AnimatorSet[] animatorSetArr = sb3Var.n;
                    i2 = sb3Var.e;
                    i3 = sb3Var.r.videosRow;
                    if (i2 != i3) {
                        sb3Var.f.setText(xo6.a0("AutoDownloadPreloadVideoInfo", null, 2131753764, cn.j0(j, false, false)));
                        boolean z2 = i > 2097152;
                        if (z2 != g5cVarArr[0].isEnabled()) {
                            ArrayList arrayList = new ArrayList();
                            g5cVarArr[0].e(arrayList, z2);
                            AnimatorSet animatorSet = animatorSetArr[0];
                            if (animatorSet != null) {
                                animatorSet.cancel();
                                animatorSetArr[0] = null;
                            }
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            animatorSetArr[0] = animatorSet2;
                            animatorSet2.playTogether(arrayList);
                            animatorSetArr[0].addListener(new zi2((Object) sb3Var, (byte) 9));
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
        sb3Var.b.setText(xo6.a0("AutodownloadSizeLimitUpTo", null, 2131753726, cn.j0(j2, false, false)));
        sb3Var.d = j2;
        g5c[] g5cVarArr2 = sb3Var.h;
        AnimatorSet[] animatorSetArr2 = sb3Var.n;
        i2 = sb3Var.e;
        i3 = sb3Var.r.videosRow;
        if (i2 != i3) {
        }
    }

    @Override // wo4
    public final int o(int i) {
        return 0;
    }

    @Override // o45
    public final boolean onDown(MotionEvent motionEvent) {
        pt1 pt1Var = (pt1) this.b;
        View view = pt1Var.a;
        if (view != null) {
            view.setPressed(true);
            pt1Var.a.setSelected(true);
            pt1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        }
        return true;
    }

    @Override // o45
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // o45
    public final void onLongPress(MotionEvent motionEvent) {
        pt1 pt1Var = (pt1) this.b;
        yx1 yx1Var = pt1Var.x;
        if (pt1Var.a != null) {
            yx1Var.o9 = zf0.b(yx1Var, pt1Var.w, yx1Var.p6, yx1Var.c(), yx1Var.Ma);
            o8 o8Var = yx1Var.o9;
            if (o8Var != null) {
                pt1Var.b = o8Var;
                o8Var.setOnDismissListener(new z6(pt1Var, (byte) 3));
                yx1Var.E0.I0();
                yx1Var.G0.R = false;
                ImageView imageView = pt1Var.w;
                yx1Var.Wb(imageView);
                yx1Var.E6(false, imageView != yx1Var.C1, 0.3f);
                yx1Var.M7(false);
                iv1 iv1Var = yx1Var.S3;
                if (iv1Var != null) {
                    iv1Var.d(1, true);
                }
                UndoView undoView = yx1Var.R3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                lu1 lu1Var = yx1Var.e0;
                if (lu1Var == null || lu1Var.getEditField() == null) {
                    return;
                }
                yx1Var.e0.getEditField().setAllowDrawCursor(false);
            }
        }
    }

    @Override // o45
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // o45
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View view;
        pt1 pt1Var = (pt1) this.b;
        if (pt1Var.e || (view = pt1Var.a) == null) {
            return false;
        }
        view.callOnClick();
        pt1Var.e = true;
        return true;
    }

    @Override // yp9
    public final boolean p(int i) {
        return ((gq8) this.b).P.d(i) == 0;
    }

    @Override // u9
    public final void q(Object obj) {
        Map map = (Map) obj;
        hz4 hz4Var = (hz4) this.b;
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
        }
        dz4 dz4Var = (dz4) hz4Var.F.pollFirst();
        if (dz4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
        } else {
            String str = dz4Var.a;
            if (hz4Var.c.u(str) == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
            }
        }
    }

    @Override // zwa
    public final boolean q0() {
        if (!cn.G3()) {
            return true;
        }
        ((yl5) this.b).Y0().k(0L, 33, null, null, null, null);
        return true;
    }

    @Override // wo4
    public final void r(xo4 xo4Var, boolean z) {
        gu1 gu1Var = ((c18) this.b).x;
        if (gu1Var != null) {
            gu1Var.E(xo4Var.a);
        }
    }

    @Override // azb
    public final void s(byte[] bArr, int i, int i2, zyb zybVar, ny2 ny2Var) {
        o93 a;
        ye8 ye8Var = (ye8) this.b;
        ye8Var.L(i2 + i, bArr);
        ye8Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (ye8Var.a() > 0) {
            alf.e("Incomplete Mp4Webvtt Top Level box header found.", ye8Var.a() >= 8);
            int m = ye8Var.m() - 8;
            if (ye8Var.m() == 1987343459) {
                CharSequence charSequence = null;
                n93 n93Var = null;
                while (m > 0) {
                    alf.e("Incomplete vtt cue box header found.", m >= 8);
                    int m2 = ye8Var.m();
                    int m3 = ye8Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = ye8Var.a;
                    int i4 = ye8Var.b;
                    String str = ayc.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    ye8Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        snd sndVar = new snd();
                        tnd.e(str2, sndVar);
                        n93Var = sndVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = tnd.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (n93Var != null) {
                    n93Var.a = charSequence;
                    n93Var.b = null;
                    a = n93Var.a();
                } else {
                    Pattern pattern = tnd.a;
                    snd sndVar2 = new snd();
                    sndVar2.c = charSequence;
                    a = sndVar2.a().a();
                }
                arrayList.add(a);
            } else {
                ye8Var.O(m);
            }
        }
        ny2Var.accept(new r93(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // azb
    public final int t() {
        return 2;
    }

    public final String toString() {
        switch (this.a) {
            case 12:
                ywb ywbVar = ywb.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((la) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            default:
                return super.toString();
        }
    }

    @Override // u42
    public final void u(o1 o1Var) {
        o1Var.run();
    }

    @Override // vda
    public final mv6 u0() {
        return null;
    }

    public final qc5 v() {
        tc6 tc6Var = (tc6) this.b;
        zkf.j("no included points", !Double.isNaN(tc6Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(tc6Var.b, tc6Var.d), new LatLng(tc6Var.c, tc6Var.e));
        qc5 qc5Var = new qc5();
        qc5Var.a = latLngBounds;
        return qc5Var;
    }

    public final p77 x() {
        p77 p77Var = (p77) this.b;
        if (p77Var.a == null) {
            wo6.j("media cannot be null.");
            return null;
        }
        if (!Double.isNaN(p77Var.d) && p77Var.d < 0.0d) {
            wo6.j("startTime cannot be negative or NaN.");
            return null;
        }
        if (Double.isNaN(p77Var.e)) {
            wo6.j("playbackDuration cannot be NaN.");
            return null;
        }
        if (!Double.isNaN(p77Var.f) && p77Var.f >= 0.0d) {
            return p77Var;
        }
        wo6.j("preloadTime cannot be negative or Nan.");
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
        ko8 ko8Var;
        bn bnVar;
        int i2;
        String str2;
        mo8 mo8Var = (mo8) this.b;
        ArrayList arrayList = mo8Var.E1;
        ArrayList arrayList2 = mo8Var.F1;
        boolean z2 = i != 0;
        if (z2) {
            ko8 ko8Var2 = new ko8(activity);
            TextView textView = new TextView(activity);
            ko8Var2.a = textView;
            int i3 = l8c.A6;
            int i4 = mo8.H1;
            h8c h8cVar = mo8Var.K0;
            boolean z3 = mo8Var.C1;
            n9c.X(textView, i3, h8cVar);
            textView.setTextSize(1, 16.0f);
            textView.setSingleLine(false);
            textView.setGravity((xo6.a0 ? 5 : 3) | 48);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            boolean z4 = xo6.a0;
            ko8Var2.addView(textView, mgf.d(-1, -1.0f, (z4 ? 5 : 3) | 48, z4 ? z3 ? 17 : 64 : 72.0f, 10.0f, z4 ? 72.0f : z3 ? 17 : 64, 0.0f));
            TextView textView2 = new TextView(activity);
            ko8Var2.b = textView2;
            n9c.X(textView2, l8c.t6, mo8Var.K0);
            j19.x(textView2, 1, 13.0f, 1, 1);
            textView2.setSingleLine(true);
            textView2.setGravity(xo6.a0 ? 5 : 3);
            boolean z5 = xo6.a0;
            ko8Var2.addView(textView2, mgf.d(-2, -2.0f, z5 ? 5 : 3, z5 ? z3 ? 17 : 64 : 72.0f, 35.0f, z5 ? 72.0f : z3 ? 17 : 64, 0.0f));
            ImageView imageView = new ImageView(activity);
            ko8Var2.c = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            n9c.s(imageView, l8c.g6, mo8Var.K0, PorterDuff.Mode.MULTIPLY);
            boolean z6 = xo6.a0;
            ko8Var2.addView(imageView, mgf.d(-2, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 20.0f, 20.0f, z6 ? 20.0f : 0.0f, 0.0f));
            ko8Var = ko8Var2;
            if (!z3) {
                Switch r8 = new Switch(activity, null);
                ko8Var2.d = r8;
                int i5 = l8c.G6;
                int i6 = l8c.H6;
                int i7 = l8c.X5;
                r8.d(i5, i6, i7, i7);
                ko8Var2.addView(r8, mgf.d(37, 40.0f, (xo6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                ko8Var = ko8Var2;
            }
        } else {
            ?? lo8Var = new lo8(activity);
            lo8Var.setOrientation(1);
            TLRPC.TL_userContact_old2 tL_userContact_old2 = mo8Var.G1;
            if (arrayList2.size() == 1 && arrayList.size() == 0) {
                str = ((bn) arrayList2.get(0)).c(true);
                z = false;
            } else {
                TLRPC.UserStatus userStatus = tL_userContact_old2.status;
                if (userStatus == null || userStatus.expires == 0) {
                    z = true;
                    str = null;
                } else {
                    str = xo6.d0(mo8Var.a, tL_userContact_old2, null, null);
                    z = true;
                }
            }
            le0 le0Var = new le0((h8c) null);
            le0Var.s(cn.M(30.0f));
            le0Var.q(tL_userContact_old2);
            yg0 yg0Var = new yg0(activity);
            yg0Var.setRoundRadius(cn.M(40.0f));
            yg0Var.g(tL_userContact_old2, le0Var);
            lo8Var.addView(yg0Var, mgf.t(80, 80, 49, 0, 32, 0, 0));
            TextView textView3 = new TextView(activity);
            j19.w(textView3, 1, 17.0f);
            n9c.X(textView3, l8c.d5, mo8Var.K0);
            textView3.setSingleLine(true);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView3.setEllipsize(truncateAt);
            textView3.setText(j03.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name));
            lo8Var.addView(textView3, mgf.t(-2, -2, 49, 10, 10, 10, str != null ? 0 : 27));
            ko8Var = lo8Var;
            if (str != null) {
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                n9c.X(textView4, l8c.l5, mo8Var.K0);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setText(str);
                lo8Var.addView(textView4, mgf.t(-2, -2, 49, 10, 3, 10, z ? 27 : 11));
                ko8Var = lo8Var;
            }
        }
        if (z2) {
            ko8 ko8Var3 = ko8Var;
            int i8 = mo8Var.y1;
            char c2 = 2;
            if (i < i8 || i >= mo8Var.z1) {
                bnVar = (bn) arrayList.get(i - mo8Var.A1);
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
            boolean z7 = i != mo8Var.x1 - 1;
            ko8Var3.a.setText(bnVar.c(true));
            TextView textView5 = ko8Var3.b;
            int i10 = bnVar.c;
            if (i10 == 4) {
                str2 = xo6.M0(2131751710, null);
            } else if (i10 == 3) {
                str2 = xo6.M0(2131751704, null);
            } else if (i10 == 5) {
                str2 = xo6.M0(2131751726, null);
            } else if (i10 == 6) {
                str2 = "ORG".equalsIgnoreCase(bnVar.a(true)) ? xo6.M0(2131751715, null) : xo6.M0(2131751714, null);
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
                                substring = xo6.M0(2131746853, null);
                                break;
                            case 2:
                                substring = xo6.M0(2131746855, null);
                                break;
                            case 3:
                                substring = xo6.M0(2131746854, null);
                                break;
                            case 4:
                                substring = xo6.M0(2131746843, null);
                                break;
                            case 5:
                                substring = xo6.M0(2131746844, null);
                                break;
                        }
                    } else {
                        substring = substring.substring(2).split(";")[0];
                    }
                    str2 = substring.substring(0, 1).toUpperCase() + substring.substring(1).toLowerCase();
                }
            }
            textView5.setText(str2);
            Switch r2 = ko8Var3.d;
            if (r2 != null) {
                r2.c(bnVar.d, false);
            }
            ko8Var3.c.setImageResource(i2);
            ko8Var3.e = z7;
            ko8Var3.setWillNotDraw(!z7);
        }
        return ko8Var;
    }

    @Override // zwa
    public final void J() {
    }

    @Override // u42
    public final void h0() {
    }

    @Override // azb
    public final void reset() {
    }

    @Override // cha
    public final void w() {
    }

    @Override // u42
    public final void B0(TLRPC.User user) {
    }

    @Override // wo4
    public final void a(float f) {
    }

    @Override // wo4
    public final void i(int i) {
    }

    @Override // u42
    public final void y0(Object obj) {
    }

    public /* synthetic */ up4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public up4(MediaInfo mediaInfo) {
        this.a = (byte) 20;
        p77 p77Var = new p77(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = p77Var;
        } else {
            wo6.j("media cannot be null.");
            throw null;
        }
    }

    public up4(JSONObject jSONObject) {
        this.a = (byte) 20;
        this.b = new p77(jSONObject);
    }

    @Override // me9
    public final Object get() {
        switch (this.a) {
            case 1:
                hr4 hr4Var = (hr4) ((up4) this.b).b;
                hr4Var.getClass();
                rsa rsaVar = rsa.a;
                return rsa.a(hr4Var);
            default:
                return this.b;
        }
    }

    public /* synthetic */ up4(byte b, boolean z) {
        this.a = b;
    }

    public up4(Context context, ab7 ab7Var) {
        this.a = (byte) 19;
        za7 za7Var = ((qa7) ab7Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new l27(context, za7Var);
        } else {
            this.b = new k27(context, za7Var);
        }
    }

    @Override // wo4
    public final void m(int i, int i2) {
    }

    public up4(String str, int i, int i2) {
        this.a = (byte) 2;
        this.b = a.b.getSharedPreferences(y50.h(i, i2, str, "_"), 0);
    }

    @Override // u42
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
