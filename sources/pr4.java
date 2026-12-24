// default package

import android.animation.AnimatorSet;
import android.content.ClipDescription;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.cast.MediaInfo;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class pr4 implements or4, u9, af6, gja, nz4, ps6, p9a, l6a, frb, vb1, a69, no8, q63, qj8, isc, e31, im0 {
    public final /* synthetic */ byte a;
    public final Object b;

    public pr4(Context context, a57 a57Var) {
        this.a = (byte) 16;
        z47 z47Var = ((q47) a57Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new iw6(context, z47Var);
        } else {
            this.b = new hw6(context, z47Var);
        }
    }

    @Override // qj8
    public final void B(String str) {
        ((zj8) this.b).m0(str);
    }

    @Override // or4
    public final Cursor C(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, null, null);
        } catch (RemoteException e) {
            Log.w("FontsProvider", "Unable to query the content provider", e);
            return null;
        }
    }

    @Override // q63
    public final void C0(boolean z) {
        ((si8) this.b).c.setAspectLock(z);
    }

    @Override // no8
    public final TextureView D() {
        return null;
    }

    @Override // vb1
    public final String D0() {
        return null;
    }

    public final void E(String str) {
        ArrayList y = y();
        boolean z = false;
        for (int size = y.size() - 1; size >= 0; size--) {
            if (((String) y.get(size)).equalsIgnoreCase(str)) {
                y.remove(size);
                z = true;
            }
        }
        if (z) {
            ((SharedPreferences) this.b).edit().putString("market_search_recent", TextUtils.join("\n", y)).apply();
        }
    }

    public final void F(HashMap hashMap) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (sb.length() > 0) {
                sb.append(',');
            }
            sb.append(entry.getKey());
            sb.append(':');
            sb.append(entry.getValue());
        }
        ((SharedPreferences) this.b).edit().putString("market_search_collections", sb.toString()).apply();
    }

    @Override // im0
    public final int H0() {
        return 0;
    }

    @Override // vb1
    public final boolean J(String str, ob1 ob1Var) {
        return false;
    }

    @Override // af6
    public final void K(int i, int i2) {
        ((gi9) this.b).p(i, i2);
    }

    @Override // af6
    public final void K0(int i, int i2) {
        ((gi9) this.b).n(i, i2, null);
    }

    @Override // q63
    public final void M0(boolean z) {
        ri8 ri8Var = ((si8) this.b).a;
        if (ri8Var != null) {
            ((dl8) ri8Var).b(z);
        }
    }

    @Override // l6a
    public final boolean M1(int i) {
        return true;
    }

    @Override // l6a
    public final kp6 N0() {
        return null;
    }

    @Override // q63
    public final void O0() {
        ri8 ri8Var = ((si8) this.b).a;
        if (ri8Var != null) {
            PhotoViewer photoViewer = ((dl8) ri8Var).a;
            if (photoViewer.d2 == 1) {
                photoViewer.H2 = true;
                photoViewer.C2();
            }
        }
    }

    @Override // im0
    public final int P0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        vm0 vm0Var = profileActivity.P5;
        return fp2.f(profileActivity.l2(), 352321535, vm0Var.a(vm0Var.d));
    }

    @Override // im0
    public final int P1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        vm0 vm0Var = profileActivity.P5;
        return p0c.p1(profileActivity.l2(), vm0Var.a(vm0Var.b));
    }

    @Override // no8
    public final void R(fc7 fc7Var) {
        ((hob) ((vg8) this.b).r1).f(false);
    }

    @Override // q63
    public final void S() {
        ri8 ri8Var = ((si8) this.b).a;
        if (ri8Var != null) {
            ((dl8) ri8Var).a.f0.invalidate();
        }
    }

    @Override // im0
    public final float S0() {
        return -1.0f;
    }

    @Override // im0
    public final float T0() {
        return -1.0f;
    }

    @Override // ps6
    public final Object c(Object obj, Object obj2) {
        return ((kw4) this.b).apply(obj2);
    }

    @Override // or4
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override // qj8
    public final void d() {
        zj8 zj8Var = (zj8) this.b;
        zj8Var.a.c0();
        zj8Var.b.c0();
    }

    @Override // e31
    public final void e(f31 f31Var, p21 p21Var, ys0 ys0Var, j62 j62Var) {
        ((jo8) this.b).g(true, p21Var, ys0Var, j62Var);
    }

    @Override // gja
    public final void f(hja hjaVar) {
        tn5 tn5Var = (tn5) this.b;
        tn5Var.H.f(tn5Var);
    }

    @Override // no8
    public final void g(fc7 fc7Var) {
        ((hob) ((vg8) this.b).r1).f(true);
    }

    @Override // p9a
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        d93 d93Var = (d93) this.b;
        sb.append((Object) d93Var.a.getText());
        sb.append(" ");
        sb.append((Object) d93Var.b.getText());
        return sb.toString();
    }

    @Override // a69
    public final void h() {
        ((az7) this.b).a();
    }

    @Override // u9
    public final void i(Object obj) {
        t9 t9Var = (t9) obj;
        hu4 hu4Var = (hu4) this.b;
        du4 du4Var = (du4) hu4Var.F.pollLast();
        if (du4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = du4Var.a;
        int i = du4Var.b;
        et4 v = hu4Var.c.v(str);
        if (v != null) {
            v.x(i, t9Var.a, t9Var.b);
            return;
        }
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }

    @Override // isc
    public final void invalidate() {
        ((PhotoViewer) this.b).f0.invalidate();
    }

    @Override // im0
    public final int j() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        vm0 vm0Var = profileActivity.P5;
        return p0c.p1(profileActivity.l2(), vm0Var.a(vm0Var.e));
    }

    @Override // frb
    public final /* synthetic */ vqb k(int i, int i2, byte[] bArr) {
        return nu9.c(this, bArr, i2);
    }

    @Override // l6a
    public final void k2(ArrayList arrayList) {
        b97 b97Var = (b97) this.b;
        String str = b97Var.a0;
        if (str != null) {
            b97Var.U(str, b97Var.d0, b97Var.e0, b97Var.c0, b97Var.b0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0064  */
    @Override // p9a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(boolean z, float f) {
        int i;
        float B;
        int i2;
        int i3;
        d93 d93Var = (d93) this.b;
        if (f <= 0.25f) {
            B = o40.B(f, 0.25f, 536576.0f, 512000.0f);
        } else {
            float f2 = f - 0.25f;
            if (f2 < 0.25f) {
                B = o40.B(f2, 0.25f, 9437184.0f, 1048576.0f);
            } else {
                float f3 = f2 - 0.25f;
                if (f3 > 0.25f) {
                    i = (int) ((((f3 - 0.25f) / 0.25f) * 1.9922944E9f) + 1.048576E8f);
                    long j = i;
                    d93Var.b.setText(wi6.a0("AutodownloadSizeLimitUpTo", null, 2131753758, bm.j0(j, false, false)));
                    d93Var.d = j;
                    kxb[] kxbVarArr = d93Var.h;
                    AnimatorSet[] animatorSetArr = d93Var.n;
                    i2 = d93Var.e;
                    i3 = d93Var.r.videosRow;
                    if (i2 != i3) {
                        d93Var.f.setText(wi6.a0("AutoDownloadPreloadVideoInfo", null, 2131753796, bm.j0(j, false, false)));
                        boolean z2 = i > 2097152;
                        if (z2 != kxbVarArr[0].isEnabled()) {
                            ArrayList arrayList = new ArrayList();
                            kxbVarArr[0].e(arrayList, z2);
                            AnimatorSet animatorSet = animatorSetArr[0];
                            if (animatorSet != null) {
                                animatorSet.cancel();
                                animatorSetArr[0] = null;
                            }
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            animatorSetArr[0] = animatorSet2;
                            animatorSet2.playTogether(arrayList);
                            animatorSetArr[0].addListener(new zi2(d93Var, (byte) 6));
                            animatorSetArr[0].setDuration(150L);
                            animatorSetArr[0].start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                B = o40.B(f3, 0.25f, 9.437184E7f, 1.048576E7f);
            }
        }
        i = (int) B;
        long j2 = i;
        d93Var.b.setText(wi6.a0("AutodownloadSizeLimitUpTo", null, 2131753758, bm.j0(j2, false, false)));
        d93Var.d = j2;
        kxb[] kxbVarArr2 = d93Var.h;
        AnimatorSet[] animatorSetArr2 = d93Var.n;
        i2 = d93Var.e;
        i3 = d93Var.r.videosRow;
        if (i2 != i3) {
        }
    }

    @Override // e31
    public final void m(f31 f31Var, p21 p21Var, q21 q21Var, dx dxVar) {
        ((jo8) this.b).g(false, p21Var, q21Var, dxVar);
    }

    @Override // p9a
    public final int m0() {
        return 0;
    }

    @Override // l6a
    public final kp6 m1() {
        return null;
    }

    @Override // frb
    public final void n(byte[] bArr, int i, int i2, erb erbVar, cw2 cw2Var) {
        c73 a;
        m88 m88Var = (m88) this.b;
        m88Var.L(i2 + i, bArr);
        m88Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (m88Var.a() > 0) {
            vaf.e("Incomplete Mp4Webvtt Top Level box header found.", m88Var.a() >= 8);
            int m = m88Var.m() - 8;
            if (m88Var.m() == 1987343459) {
                CharSequence charSequence = null;
                b73 b73Var = null;
                while (m > 0) {
                    vaf.e("Incomplete vtt cue box header found.", m >= 8);
                    int m2 = m88Var.m();
                    int m3 = m88Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = m88Var.a;
                    int i4 = m88Var.b;
                    String str = spc.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    m88Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        ced cedVar = new ced();
                        ded.e(str2, cedVar);
                        b73Var = cedVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = ded.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (b73Var != null) {
                    b73Var.a = charSequence;
                    b73Var.b = null;
                    a = b73Var.a();
                } else {
                    Pattern pattern = ded.a;
                    ced cedVar2 = new ced();
                    cedVar2.c = charSequence;
                    a = cedVar2.a().a();
                }
                arrayList.add(a);
            } else {
                m88Var.O(m);
            }
        }
        cw2Var.accept(new f73(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // frb
    public final int o() {
        return 2;
    }

    @Override // nz4
    public final boolean onDown(MotionEvent motionEvent) {
        rr1 rr1Var = (rr1) this.b;
        View view = rr1Var.a;
        if (view != null) {
            view.setPressed(true);
            rr1Var.a.setSelected(true);
            rr1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        }
        return true;
    }

    @Override // nz4
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // nz4
    public final void onLongPress(MotionEvent motionEvent) {
        rr1 rr1Var = (rr1) this.b;
        zv1 zv1Var = rr1Var.x;
        if (rr1Var.a != null) {
            zv1Var.k9 = oe0.b(zv1Var, rr1Var.w, zv1Var.m6, zv1Var.c(), zv1Var.Ia);
            o8 o8Var = zv1Var.k9;
            if (o8Var != null) {
                rr1Var.b = o8Var;
                o8Var.setOnDismissListener(new z6(rr1Var, (byte) 3));
                zv1Var.B0.I0();
                zv1Var.D0.R = false;
                ImageView imageView = rr1Var.w;
                zv1Var.Ob(imageView);
                zv1Var.x6(false, imageView != zv1Var.z1, 0.3f);
                zv1Var.E7(false);
                lt1 lt1Var = zv1Var.P3;
                if (lt1Var != null) {
                    lt1Var.d(1, true);
                }
                UndoView undoView = zv1Var.O3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                ps1 ps1Var = zv1Var.b0;
                if (ps1Var == null || ps1Var.getEditField() == null) {
                    return;
                }
                zv1Var.b0.getEditField().setAllowDrawCursor(false);
            }
        }
    }

    @Override // nz4
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // nz4
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View view;
        rr1 rr1Var = (rr1) this.b;
        if (rr1Var.e || (view = rr1Var.a) == null) {
            return false;
        }
        view.callOnClick();
        rr1Var.e = true;
        return true;
    }

    public final o17 p() {
        o17 o17Var = (o17) this.b;
        if (o17Var.a == null) {
            vi6.i("media cannot be null.");
            return null;
        }
        if (!Double.isNaN(o17Var.d) && o17Var.d < 0.0d) {
            vi6.i("startTime cannot be negative or NaN.");
            return null;
        }
        if (Double.isNaN(o17Var.e)) {
            vi6.i("playbackDuration cannot be NaN.");
            return null;
        }
        if (!Double.isNaN(o17Var.f) && o17Var.f >= 0.0d) {
            return o17Var;
        }
        vi6.i("preloadTime cannot be negative or Nan.");
        return null;
    }

    @Override // l6a
    public final void q(int i) {
        ((b97) this.b).f();
    }

    public final void r(long j) {
        HashMap s = s();
        Integer num = (Integer) s.get(Long.valueOf(j));
        s.put(Long.valueOf(j), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
        F(s);
    }

    @Override // im0
    public final int r0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        vm0 vm0Var = profileActivity.P5;
        return fp2.f(profileActivity.l2(), 553648127, vm0Var.a(vm0Var.c));
    }

    public final HashMap s() {
        HashMap hashMap = new HashMap();
        String string = ((SharedPreferences) this.b).getString("market_search_collections", "");
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split(",")) {
                int indexOf = str.indexOf(58);
                if (indexOf > 0) {
                    try {
                        hashMap.put(Long.valueOf(Long.parseLong(str.substring(0, indexOf))), Integer.valueOf(Integer.parseInt(str.substring(indexOf + 1))));
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
        return hashMap;
    }

    public final String t(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            v36 v36Var = (v36) this.b;
            b46 b46Var = new b46(stringWriter, v36Var.a, v36Var.b, v36Var.c, v36Var.d);
            b46Var.h(obj);
            b46Var.j();
            b46Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    @Override // af6
    public final void u(int i, int i2) {
        ((gi9) this.b).j(i, i2);
    }

    public final ClipDescription v() {
        return ((ex5) this.b).getDescription();
    }

    public final void w() {
        tn5 tn5Var = (tn5) this.b;
        int i = tn5Var.I - 1;
        tn5Var.I = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (so5 so5Var : tn5Var.K) {
            so5Var.f();
            i2 += so5Var.Z.a;
        }
        sec[] secVarArr = new sec[i2];
        int i3 = 0;
        for (so5 so5Var2 : tn5Var.K) {
            so5Var2.f();
            int i4 = so5Var2.Z.a;
            int i5 = 0;
            while (i5 < i4) {
                so5Var2.f();
                secVarArr[i3] = so5Var2.Z.a(i5);
                i5++;
                i3++;
            }
        }
        tn5Var.J = new tec(secVarArr);
        tn5Var.H.a(tn5Var);
    }

    @Override // vb1
    public final void x(String str) {
        String c = s11.c(str);
        if (TextUtils.isEmpty(c)) {
            bm.g3(new ft6((byte) 5));
        } else {
            pk7.u1(((jt7) this.b).a).c2().a(c, null, new hn0((byte) 18));
        }
    }

    @Override // im0
    public final float x1() {
        return 0.0f;
    }

    public final ArrayList y() {
        ArrayList arrayList = new ArrayList();
        String string = ((SharedPreferences) this.b).getString("market_search_recent", "");
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split("\n")) {
                if (!TextUtils.isEmpty(str)) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    @Override // af6
    public final void y0(int i, int i2) {
        ((gi9) this.b).q(i, i2);
    }

    @Override // im0
    public final int y1() {
        return 0;
    }

    @Override // nz4
    public final void z() {
        rr1 rr1Var = (rr1) this.b;
        View view = rr1Var.a;
        if (view != null) {
            view.setPressed(false);
            rr1Var.a.setSelected(false);
        }
        View view2 = rr1Var.n;
        if (view2 == null || rr1Var.d) {
            return;
        }
        view2.callOnClick();
        rr1Var.d = true;
    }

    @Override // p9a
    public final void A() {
    }

    @Override // vb1
    public final void onDismiss() {
    }

    @Override // frb
    public final void reset() {
    }

    @Override // vb1
    public final void F0(wp7 wp7Var) {
    }

    @Override // a69
    public final void b(iz7 iz7Var) {
    }

    public pr4(MediaInfo mediaInfo) {
        this.a = (byte) 17;
        o17 o17Var = new o17(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = o17Var;
        } else {
            vi6.i("media cannot be null.");
            throw null;
        }
    }

    public pr4(JSONObject jSONObject) {
        this.a = (byte) 17;
        this.b = new o17(jSONObject);
    }

    public pr4() {
        this.a = (byte) 19;
        this.b = new m88();
    }

    public pr4(int i) {
        this.a = (byte) 3;
        this.b = pk7.u1(i).a4;
    }

    public pr4(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 2;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public pr4(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 8;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new dx5(uri, clipDescription, uri2);
        } else {
            this.b = new ue3((Object) uri, (Object) clipDescription, (Object) uri2, (byte) 13);
        }
    }

    public pr4(Context context, Uri uri) {
        this.a = (byte) 0;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public /* synthetic */ pr4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
