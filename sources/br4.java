// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.SurfaceTexture;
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
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class br4 implements tc9, u9, zu5, jva, en8, k35, hx6, mfa, hca, ywb, rn4, kc8, x32, fo9, chd, zzc, lza {
    public final /* synthetic */ byte a;
    public Object b;

    public br4(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = uz5.p();
                break;
            case 19:
                this.b = new jd8();
                break;
            case 27:
                this.b = new Paint(2);
                break;
            default:
                this.b = new SparseArray();
                break;
        }
    }

    public final p07 A(q15 q15Var) {
        SparseArray sparseArray = (SparseArray) this.b;
        i25 i25Var = (i25) sparseArray.get(q15Var.a);
        if (i25Var == null) {
            int i = q15Var.b;
            int i2 = q15Var.a;
            long j = q15Var.d;
            String str = q15Var.e;
            i25Var = new i25(q15Var, new p07(i, i2, q15Var.f, q15Var.g, q15Var.h, q15Var.i, j, q15Var.j, str, q15Var.c));
            sparseArray.put(i2, i25Var);
        }
        return i25Var.b;
    }

    @Override // hca
    public final cu6 A0() {
        return null;
    }

    public final br4 B(ev5 ev5Var) {
        kb6 kb6Var = (kb6) this.b;
        LatLng latLng = new LatLng(ev5Var.a, ev5Var.b);
        kb6Var.getClass();
        double d = kb6Var.b;
        double d2 = latLng.a;
        kb6Var.b = Math.min(d, d2);
        kb6Var.c = Math.max(kb6Var.c, d2);
        boolean isNaN = Double.isNaN(kb6Var.d);
        double d3 = latLng.b;
        if (isNaN) {
            kb6Var.d = d3;
            kb6Var.e = d3;
            return this;
        }
        double d4 = kb6Var.d;
        double d5 = kb6Var.e;
        if (d4 > d5 ? !(d4 <= d3 || d3 <= d5) : !(d4 <= d3 && d3 <= d5)) {
            if (((d4 - d3) + 360.0d) % 360.0d < ((d3 - d5) + 360.0d) % 360.0d) {
                kb6Var.d = d3;
                return this;
            }
            kb6Var.e = d3;
        }
        return this;
    }

    @Override // hca
    public final boolean B1(int i) {
        return true;
    }

    public final q15 C(p07 p07Var) {
        i25 i25Var = (i25) ((SparseArray) this.b).get(p07Var.C);
        if (i25Var == null || i25Var.b != p07Var) {
            return null;
        }
        return i25Var.a;
    }

    public final void D(p25 p25Var, h25 h25Var) {
        for (int size = ((SparseArray) this.b).size() - 1; size >= 0; size--) {
            i25 i25Var = (i25) ((SparseArray) this.b).valueAt(size);
            q15 q15Var = i25Var.a;
            q15 c = p25Var.c(q15Var.a, q15Var.c);
            if (c == null) {
                c = p25Var.c(i25Var.a.a, !r3.c);
            }
            if (c == null) {
                if (!h25Var.d(i25Var.b)) {
                    ((SparseArray) this.b).removeAt(size);
                }
            } else if (c != i25Var.a) {
                p07 p07Var = i25Var.b;
                boolean z = (TextUtils.equals(p07Var.I, c.e) && p07Var.H == c.j && p07Var.D == c.d) ? false : true;
                p07Var.B = c.b;
                p07Var.D = c.d;
                p07Var.I = c.e;
                p07Var.J = c.f;
                p07Var.E = c.g;
                p07Var.F = c.h;
                p07Var.G = c.i;
                p07Var.H = c.j;
                if (z) {
                    synchronized (p07Var) {
                        p07Var.V = false;
                        p07Var.W = false;
                        p07Var.m = 0L;
                        p07Var.P = 0L;
                        p07Var.b = c.c;
                    }
                }
                i25Var.a = c;
            } else {
                continue;
            }
        }
    }

    @Override // x32
    public final boolean F() {
        return false;
    }

    @Override // x32
    public final void G0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        d42 d42Var;
        lg8 lg8Var = (lg8) this.b;
        if (lg8Var.getParentActivity() == null || (d42Var = lg8Var.V0) == null) {
            return;
        }
        if (i != 8) {
            if (i != 7) {
                d42Var.X(i);
                lg8Var.Q1(i);
                return;
            }
            d42Var.V(true);
        }
        HashMap<Object, Object> selectedPhotos = lg8Var.V0.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = lg8Var.V0.s1.getSelectedPhotosOrder();
        if (selectedPhotos.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            p07 p07Var = (p07) selectedPhotos.get(selectedPhotosOrder.get(i4));
            moa moaVar = new moa();
            String str = p07Var.h;
            if (str != null) {
                moaVar.c = str;
            } else {
                moaVar.c = p07Var.I;
            }
            arrayList.add(moaVar);
            p07Var.e();
        }
        lg8Var.R1(arrayList);
    }

    @Override // x32
    public final boolean J0() {
        return false;
    }

    @Override // en8
    public final void O() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((fz5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // fo9
    public final void P(View view, boolean z) {
        if (z == ((so8) this.b).b0 && (view instanceof mn8)) {
            mn8 mn8Var = (mn8) view;
            mn8Var.y.c(mn8Var);
        }
    }

    @Override // fo9
    public final boolean U(int i) {
        so8 so8Var = (so8) this.b;
        f07 f07Var = so8Var.N;
        return so8Var.b.containsKey(f07Var != null ? Integer.valueOf(((p07) f07Var.e.get(i)).C) : ((t07) so8Var.f.get(i)).B);
    }

    @Override // hca
    public final void V1(ArrayList arrayList) {
        pd7 pd7Var = (pd7) this.b;
        String str = pd7Var.d0;
        if (str != null) {
            pd7Var.U(str, pd7Var.g0, pd7Var.h0, pd7Var.f0, pd7Var.e0);
        }
    }

    @Override // rn4
    public final boolean b() {
        return !((pz7) this.b).Q;
    }

    @Override // hx6
    public final Object c(Object obj, Object obj2) {
        return ((h05) this.b).apply(obj2);
    }

    @Override // hca
    public final cu6 c1() {
        return null;
    }

    public final hb5 d() {
        kb6 kb6Var = (kb6) this.b;
        mif.j("no included points", !Double.isNaN(kb6Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(kb6Var.b, kb6Var.d), new LatLng(kb6Var.c, kb6Var.e));
        hb5 hb5Var = new hb5();
        hb5Var.a = latLngBounds;
        return hb5Var;
    }

    @Override // kc8
    public final void d1(float f) {
        vsb vsbVar = (vsb) this.b;
        jm8.e(vsbVar.j1).k(String.valueOf(v21.a.indexOf(vsbVar.s0.getCurrentBrush())), f);
        qyb qybVar = vsbVar.e1;
        qybVar.c = f;
        vsbVar.y0(qybVar, null, false);
    }

    @Override // rn4
    public final void e() {
        ((pz7) this.b).x();
    }

    @Override // rn4
    public final boolean f(un4 un4Var) {
        return false;
    }

    @Override // fo9
    public final void g(boolean z) {
        aw5 aw5Var;
        so8 so8Var = (so8) this.b;
        so8Var.a0 = z ? (byte) 1 : (byte) 0;
        if (z) {
            aw5Var = ((e) so8Var).parentLayout;
            aw5Var.getView().requestDisallowInterceptTouchEvent(true);
        }
        so8Var.O.i1(true);
    }

    @Override // mfa
    public final int g0() {
        return 0;
    }

    @Override // kc8
    public final float get() {
        vsb vsbVar = (vsb) this.b;
        v21 currentBrush = vsbVar.s0.getCurrentBrush();
        int i = vsbVar.j1;
        return currentBrush == null ? jm8.e(i).i : jm8.e(i).f(String.valueOf(v21.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // mfa
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        oa3 oa3Var = (oa3) this.b;
        sb.append((Object) oa3Var.a.getText());
        sb.append(" ");
        sb.append((Object) oa3Var.b.getText());
        return sb.toString();
    }

    @Override // rn4
    public final boolean h() {
        return false;
    }

    @Override // en8
    public final void i(ArrayList arrayList) {
        ((fz5) this.b).e(arrayList, false);
    }

    @Override // ywb
    public final /* synthetic */ owb k(int i, int i2, byte[] bArr) {
        return le9.a(this, bArr, i2);
    }

    @Override // rn4
    public final int m(int i) {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0064  */
    @Override // mfa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(boolean z, float f) {
        int i;
        float B;
        int i2;
        int i3;
        oa3 oa3Var = (oa3) this.b;
        if (f <= 0.25f) {
            B = y40.B(f, 0.25f, 536576.0f, 512000.0f);
        } else {
            float f2 = f - 0.25f;
            if (f2 < 0.25f) {
                B = y40.B(f2, 0.25f, 9437184.0f, 1048576.0f);
            } else {
                float f3 = f2 - 0.25f;
                if (f3 > 0.25f) {
                    i = (int) ((((f3 - 0.25f) / 0.25f) * 1.9922944E9f) + 1.048576E8f);
                    long j = i;
                    oa3Var.b.setText(on6.a0("AutodownloadSizeLimitUpTo", null, 2131753758, cm.j0(j, false, false)));
                    oa3Var.d = j;
                    f3c[] f3cVarArr = oa3Var.h;
                    AnimatorSet[] animatorSetArr = oa3Var.n;
                    i2 = oa3Var.e;
                    i3 = oa3Var.r.videosRow;
                    if (i2 != i3) {
                        oa3Var.f.setText(on6.a0("AutoDownloadPreloadVideoInfo", null, 2131753796, cm.j0(j, false, false)));
                        boolean z2 = i > 2097152;
                        if (z2 != f3cVarArr[0].isEnabled()) {
                            ArrayList arrayList = new ArrayList();
                            f3cVarArr[0].e(arrayList, z2);
                            AnimatorSet animatorSet = animatorSetArr[0];
                            if (animatorSet != null) {
                                animatorSet.cancel();
                                animatorSetArr[0] = null;
                            }
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            animatorSetArr[0] = animatorSet2;
                            animatorSet2.playTogether(arrayList);
                            animatorSetArr[0].addListener(new bk2(oa3Var, (byte) 7));
                            animatorSetArr[0].setDuration(150L);
                            animatorSetArr[0].start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                B = y40.B(f3, 0.25f, 9.437184E7f, 1.048576E7f);
            }
        }
        i = (int) B;
        long j2 = i;
        oa3Var.b.setText(on6.a0("AutodownloadSizeLimitUpTo", null, 2131753758, cm.j0(j2, false, false)));
        oa3Var.d = j2;
        f3c[] f3cVarArr2 = oa3Var.h;
        AnimatorSet[] animatorSetArr2 = oa3Var.n;
        i2 = oa3Var.e;
        i3 = oa3Var.r.videosRow;
        if (i2 != i3) {
        }
    }

    @Override // hca
    public final void o(int i) {
        ((pd7) this.b).f();
    }

    @Override // k35
    public final boolean onDown(MotionEvent motionEvent) {
        rs1 rs1Var = (rs1) this.b;
        View view = rs1Var.a;
        if (view != null) {
            view.setPressed(true);
            rs1Var.a.setSelected(true);
            rs1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        }
        return true;
    }

    @Override // k35
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // k35
    public final void onLongPress(MotionEvent motionEvent) {
        rs1 rs1Var = (rs1) this.b;
        zw1 zw1Var = rs1Var.x;
        if (rs1Var.a != null) {
            zw1Var.m9 = ze0.b(zw1Var, rs1Var.w, zw1Var.o6, zw1Var.c(), zw1Var.Ka);
            o8 o8Var = zw1Var.m9;
            if (o8Var != null) {
                rs1Var.b = o8Var;
                o8Var.setOnDismissListener(new z6(rs1Var, (byte) 3));
                zw1Var.D0.I0();
                zw1Var.F0.R = false;
                ImageView imageView = rs1Var.w;
                zw1Var.Tb(imageView);
                zw1Var.E6(false, imageView != zw1Var.B1, 0.3f);
                zw1Var.K7(false);
                ku1 ku1Var = zw1Var.R3;
                if (ku1Var != null) {
                    ku1Var.d(1, true);
                }
                UndoView undoView = zw1Var.Q3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                ot1 ot1Var = zw1Var.d0;
                if (ot1Var == null || ot1Var.getEditField() == null) {
                    return;
                }
                zw1Var.d0.getEditField().setAllowDrawCursor(false);
            }
        }
    }

    @Override // k35
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // k35
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View view;
        rs1 rs1Var = (rs1) this.b;
        if (rs1Var.e || (view = rs1Var.a) == null) {
            return false;
        }
        view.callOnClick();
        rs1Var.e = true;
        return true;
    }

    @Override // zzc
    public final void onStateChanged(boolean z, int i) {
        f29 f29Var = (f29) this.b;
        d29 d29Var = f29Var.P;
        cm.r(d29Var);
        b0d b0dVar = f29Var.H;
        if (b0dVar == null || !b0dVar.c0()) {
            return;
        }
        cm.f3(d29Var);
    }

    @Override // zzc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // zzc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((f29) this.b).h();
    }

    @Override // rn4
    public final void p(sn4 sn4Var, boolean z) {
        jt1 jt1Var = ((pz7) this.b).x;
        if (jt1Var != null) {
            jt1Var.E(sn4Var.a);
        }
    }

    @Override // ywb
    public final void q(byte[] bArr, int i, int i2, xwb xwbVar, kx2 kx2Var) {
        k83 a;
        jd8 jd8Var = (jd8) this.b;
        jd8Var.L(i2 + i, bArr);
        jd8Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (jd8Var.a() > 0) {
            nif.e("Incomplete Mp4Webvtt Top Level box header found.", jd8Var.a() >= 8);
            int m = jd8Var.m() - 8;
            if (jd8Var.m() == 1987343459) {
                CharSequence charSequence = null;
                j83 j83Var = null;
                while (m > 0) {
                    nif.e("Incomplete vtt cue box header found.", m >= 8);
                    int m2 = jd8Var.m();
                    int m3 = jd8Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = jd8Var.a;
                    int i4 = jd8Var.b;
                    String str = ovc.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    jd8Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        dld dldVar = new dld();
                        eld.e(str2, dldVar);
                        j83Var = dldVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = eld.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (j83Var != null) {
                    j83Var.a = charSequence;
                    j83Var.b = null;
                    a = j83Var.a();
                } else {
                    Pattern pattern = eld.a;
                    dld dldVar2 = new dld();
                    dldVar2.c = charSequence;
                    a = dldVar2.a().a();
                }
                arrayList.add(a);
            } else {
                jd8Var.O(m);
            }
        }
        kx2Var.accept(new n83(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // ywb
    public final int r() {
        return 2;
    }

    @Override // jva
    public final boolean r0() {
        if (!cm.F3()) {
            return true;
        }
        ((rk5) this.b).X0().k(0L, 33, null, null, null, null);
        return true;
    }

    @Override // u9
    public final void s(Object obj) {
        Map map = (Map) obj;
        dy4 dy4Var = (dy4) this.b;
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
        }
        zx4 zx4Var = (zx4) dy4Var.F.pollFirst();
        if (zx4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
        } else {
            String str = zx4Var.a;
            if (dy4Var.c.u(str) == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
            }
        }
    }

    @Override // x32
    public final void s0() {
        cm.w1(((lg8) this.b).fragmentView.findFocus());
    }

    @Override // fo9
    public final boolean t(int i) {
        return ((so8) this.b).P.d(i) == 0;
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                xub xubVar = xub.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((la) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            default:
                return super.toString();
        }
    }

    @Override // x32
    public final void u(o1 o1Var) {
        o1Var.run();
    }

    @Override // chd
    public final void v(Canvas canvas, qgd qgdVar) {
        Paint paint = (Paint) this.b;
        paint.setAlpha(qgdVar.a);
        canvas.save();
        canvas.concat(qgdVar.c);
        canvas.drawBitmap(qgdVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override // k35
    public final void x() {
        rs1 rs1Var = (rs1) this.b;
        View view = rs1Var.a;
        if (view != null) {
            view.setPressed(false);
            rs1Var.a.setSelected(false);
        }
        View view2 = rs1Var.n;
        if (view2 == null || rs1Var.d) {
            return;
        }
        view2.callOnClick();
        rs1Var.d = true;
    }

    public final d67 y() {
        d67 d67Var = (d67) this.b;
        if (d67Var.a == null) {
            nn6.k("media cannot be null.");
            return null;
        }
        if (!Double.isNaN(d67Var.d) && d67Var.d < 0.0d) {
            nn6.k("startTime cannot be negative or NaN.");
            return null;
        }
        if (Double.isNaN(d67Var.e)) {
            nn6.k("playbackDuration cannot be NaN.");
            return null;
        }
        if (!Double.isNaN(d67Var.f) && d67Var.f >= 0.0d) {
            return d67Var;
        }
        nn6.k("preloadTime cannot be negative or Nan.");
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
        ym8 ym8Var;
        bm bmVar;
        int i2;
        String str2;
        an8 an8Var = (an8) this.b;
        ArrayList arrayList = an8Var.E1;
        ArrayList arrayList2 = an8Var.F1;
        boolean z2 = i != 0;
        if (z2) {
            ym8 ym8Var2 = new ym8(activity);
            TextView textView = new TextView(activity);
            ym8Var2.a = textView;
            int i3 = j6c.A6;
            int i4 = an8.H1;
            f6c f6cVar = an8Var.K0;
            boolean z3 = an8Var.C1;
            m7c.X(textView, i3, f6cVar);
            textView.setTextSize(1, 16.0f);
            textView.setSingleLine(false);
            textView.setGravity((on6.a0 ? 5 : 3) | 48);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            boolean z4 = on6.a0;
            ym8Var2.addView(textView, zdf.d(-1, -1.0f, (z4 ? 5 : 3) | 48, z4 ? z3 ? 17 : 64 : 72.0f, 10.0f, z4 ? 72.0f : z3 ? 17 : 64, 0.0f));
            TextView textView2 = new TextView(activity);
            ym8Var2.b = textView2;
            m7c.X(textView2, j6c.t6, an8Var.K0);
            wz8.x(textView2, 1, 13.0f, 1, 1);
            textView2.setSingleLine(true);
            textView2.setGravity(on6.a0 ? 5 : 3);
            boolean z5 = on6.a0;
            ym8Var2.addView(textView2, zdf.d(-2, -2.0f, z5 ? 5 : 3, z5 ? z3 ? 17 : 64 : 72.0f, 35.0f, z5 ? 72.0f : z3 ? 17 : 64, 0.0f));
            ImageView imageView = new ImageView(activity);
            ym8Var2.c = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            m7c.s(imageView, j6c.g6, an8Var.K0, PorterDuff.Mode.MULTIPLY);
            boolean z6 = on6.a0;
            ym8Var2.addView(imageView, zdf.d(-2, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 20.0f, 20.0f, z6 ? 20.0f : 0.0f, 0.0f));
            ym8Var = ym8Var2;
            if (!z3) {
                Switch r8 = new Switch(activity, null);
                ym8Var2.d = r8;
                int i5 = j6c.G6;
                int i6 = j6c.H6;
                int i7 = j6c.X5;
                r8.d(i5, i6, i7, i7);
                ym8Var2.addView(r8, zdf.d(37, 40.0f, (on6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                ym8Var = ym8Var2;
            }
        } else {
            ?? zm8Var = new zm8(activity);
            zm8Var.setOrientation(1);
            TLRPC.TL_userContact_old2 tL_userContact_old2 = an8Var.G1;
            if (arrayList2.size() == 1 && arrayList.size() == 0) {
                str = ((bm) arrayList2.get(0)).c(true);
                z = false;
            } else {
                TLRPC.UserStatus userStatus = tL_userContact_old2.status;
                if (userStatus == null || userStatus.expires == 0) {
                    z = true;
                    str = null;
                } else {
                    str = on6.d0(an8Var.a, tL_userContact_old2, null, null);
                    z = true;
                }
            }
            ld0 ld0Var = new ld0((f6c) null);
            ld0Var.s(cm.M(30.0f));
            ld0Var.q(tL_userContact_old2);
            xf0 xf0Var = new xf0(activity);
            xf0Var.setRoundRadius(cm.M(40.0f));
            xf0Var.g(tL_userContact_old2, ld0Var);
            zm8Var.addView(xf0Var, zdf.t(80, 80, 49, 0, 32, 0, 0));
            TextView textView3 = new TextView(activity);
            wz8.w(textView3, 1, 17.0f);
            m7c.X(textView3, j6c.d5, an8Var.K0);
            textView3.setSingleLine(true);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView3.setEllipsize(truncateAt);
            textView3.setText(gz2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name));
            zm8Var.addView(textView3, zdf.t(-2, -2, 49, 10, 10, 10, str != null ? 0 : 27));
            ym8Var = zm8Var;
            if (str != null) {
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                m7c.X(textView4, j6c.l5, an8Var.K0);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setText(str);
                zm8Var.addView(textView4, zdf.t(-2, -2, 49, 10, 3, 10, z ? 27 : 11));
                ym8Var = zm8Var;
            }
        }
        if (z2) {
            ym8 ym8Var3 = ym8Var;
            int i8 = an8Var.y1;
            char c = 2;
            if (i < i8 || i >= an8Var.z1) {
                bmVar = (bm) arrayList.get(i - an8Var.A1);
                int i9 = bmVar.c;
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
                            i2 = "ORG".equalsIgnoreCase(bmVar.a(true)) ? R.drawable.msg_work : R.drawable.msg_jobtitle;
                        }
                    }
                    i2 = R.drawable.msg_info;
                }
            } else {
                bmVar = (bm) arrayList2.get(i - i8);
                i2 = R.drawable.msg_calls;
            }
            boolean z7 = i != an8Var.x1 - 1;
            ym8Var3.a.setText(bmVar.c(true));
            TextView textView5 = ym8Var3.b;
            int i10 = bmVar.c;
            if (i10 == 4) {
                str2 = on6.M0(2131751746, null);
            } else if (i10 == 3) {
                str2 = on6.M0(2131751740, null);
            } else if (i10 == 5) {
                str2 = on6.M0(2131751762, null);
            } else if (i10 == 6) {
                str2 = "ORG".equalsIgnoreCase(bmVar.a(true)) ? on6.M0(2131751751, null) : on6.M0(2131751750, null);
            } else {
                int indexOf = bmVar.b.indexOf(58);
                if (indexOf < 0) {
                    str2 = "";
                } else {
                    String substring = bmVar.b.substring(0, indexOf);
                    if (bmVar.c != 20) {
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
                                substring = on6.M0(2131746897, null);
                                break;
                            case 2:
                                substring = on6.M0(2131746899, null);
                                break;
                            case 3:
                                substring = on6.M0(2131746898, null);
                                break;
                            case 4:
                                substring = on6.M0(2131746887, null);
                                break;
                            case 5:
                                substring = on6.M0(2131746888, null);
                                break;
                        }
                    } else {
                        substring = substring.substring(2).split(";")[0];
                    }
                    str2 = substring.substring(0, 1).toUpperCase() + substring.substring(1).toLowerCase();
                }
            }
            textView5.setText(str2);
            Switch r2 = ym8Var3.d;
            if (r2 != null) {
                r2.c(bmVar.d, false);
            }
            ym8Var3.c.setImageResource(i2);
            ym8Var3.e = z7;
            ym8Var3.setWillNotDraw(!z7);
        }
        return ym8Var;
    }

    @Override // zzc
    public final void onRenderedFirstFrame() {
    }

    @Override // jva
    public final void L() {
    }

    @Override // x32
    public final void n0() {
    }

    @Override // ywb
    public final void reset() {
    }

    @Override // mfa
    public final void w() {
    }

    @Override // x32
    public final void C0(TLRPC.User user) {
    }

    @Override // rn4
    public final void a(float f) {
    }

    @Override // rn4
    public final void j(int i) {
    }

    @Override // zzc
    public final void onRenderedFirstFrame(pk pkVar) {
    }

    @Override // zzc
    public final void onSeekFinished(pk pkVar) {
    }

    @Override // zzc
    public final void onSeekStarted(pk pkVar) {
    }

    @Override // x32
    public final void w0(Object obj) {
    }

    @Override // rn4
    public final void l(int i, int i2) {
    }

    @Override // zzc
    public final void onError(b0d b0dVar, Exception exc) {
    }

    @Override // uc9
    public final Object get() {
        aq4 aq4Var = (aq4) ((x16) this.b).a;
        aq4Var.getClass();
        ara araVar = ara.a;
        return ara.a(aq4Var);
    }

    public /* synthetic */ br4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public br4(MediaInfo mediaInfo) {
        this.a = (byte) 17;
        d67 d67Var = new d67(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = d67Var;
        } else {
            nn6.k("media cannot be null.");
            throw null;
        }
    }

    public br4(JSONObject jSONObject) {
        this.a = (byte) 17;
        this.b = new d67(jSONObject);
    }

    public /* synthetic */ br4(byte b, boolean z) {
        this.a = b;
    }

    public br4(Context context, o97 o97Var) {
        this.a = (byte) 16;
        n97 n97Var = ((e97) o97Var.a).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new a17(context, n97Var);
        } else {
            this.b = new z07(context, n97Var);
        }
    }

    @Override // zzc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // x32
    public final void x0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
