// default package

import android.animation.AnimatorSet;
import android.content.ClipDescription;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dj4 implements ht7, uo4, r9, pl5, t96, aba, e54, iw4, rm6, m1a, jy9, shb, mb1, hd1, tga, o7, rb8, tic, st7, kic {
    public final /* synthetic */ byte a;
    public Object b;

    public dj4(Context context, nz6 nz6Var) {
        this.a = (byte) 16;
        mz6 mz6Var = ((dz6) nz6Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new wq6(context, mz6Var);
        } else {
            this.b = new vq6(context, mz6Var);
        }
    }

    @Override // hd1
    public final long A() {
        zab zabVar = ((wdb) this.b).b2;
        if (zabVar == null) {
            return 0L;
        }
        return (long) (zabVar.a0 * zabVar.h0);
    }

    @Override // tga
    public final boolean B() {
        ((x88) this.b).I0();
        return true;
    }

    @Override // mb1
    public final boolean C(String str, fb1 fb1Var) {
        byte b = this.a;
        return false;
    }

    @Override // jy9
    public final boolean C1(int i) {
        return true;
    }

    @Override // iw4
    public final void D() {
        pr1 pr1Var = (pr1) this.b;
        View view = pr1Var.a;
        if (view != null) {
            view.setPressed(false);
            pr1Var.a.setSelected(false);
        }
        View view2 = pr1Var.n;
        if (view2 == null || pr1Var.d) {
            return;
        }
        view2.callOnClick();
        pr1Var.d = true;
    }

    @Override // jy9
    public final zj6 D0() {
        return null;
    }

    @Override // hd1
    public final long E() {
        zab zabVar = ((wdb) this.b).b2;
        if (zabVar == null) {
            return 0L;
        }
        return (long) (zabVar.Z * zabVar.h0);
    }

    @Override // hd1
    public final void F(md1 md1Var) {
        ((wdb) this.b).a0(md1Var);
    }

    public final cw6 G() {
        cw6 cw6Var = (cw6) this.b;
        if (cw6Var.a == null) {
            no5.i("media cannot be null.");
            return null;
        }
        if (!Double.isNaN(cw6Var.d) && cw6Var.d < 0.0d) {
            no5.i("startTime cannot be negative or NaN.");
            return null;
        }
        if (Double.isNaN(cw6Var.e)) {
            no5.i("playbackDuration cannot be NaN.");
            return null;
        }
        if (!Double.isNaN(cw6Var.f) && cw6Var.f >= 0.0d) {
            return cw6Var;
        }
        no5.i("preloadTime cannot be negative or Nan.");
        return null;
    }

    @Override // e54
    public final m54 H() {
        return ((re8) this.b).I0;
    }

    @Override // t96
    public final void I(int i, int i2) {
        ((aa9) this.b).p(i, i2);
    }

    @Override // shb
    public final void J(byte[] bArr, int i, int i2, rhb rhbVar, tu2 tu2Var) {
        t53 a;
        n08 n08Var = (n08) this.b;
        n08Var.L(i2 + i, bArr);
        n08Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (n08Var.a() > 0) {
            kze.e("Incomplete Mp4Webvtt Top Level box header found.", n08Var.a() >= 8);
            int m = n08Var.m() - 8;
            if (n08Var.m() == 1987343459) {
                CharSequence charSequence = null;
                s53 s53Var = null;
                while (m > 0) {
                    kze.e("Incomplete vtt cue box header found.", m >= 8);
                    int m2 = n08Var.m();
                    int m3 = n08Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = n08Var.a;
                    int i4 = n08Var.b;
                    String str = ifc.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    n08Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        x2d x2dVar = new x2d();
                        y2d.e(str2, x2dVar);
                        s53Var = x2dVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = y2d.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (s53Var != null) {
                    s53Var.a = charSequence;
                    s53Var.b = null;
                    a = s53Var.a();
                } else {
                    Pattern pattern = y2d.a;
                    x2d x2dVar2 = new x2d();
                    x2dVar2.c = charSequence;
                    a = x2dVar2.a().a();
                }
                arrayList.add(a);
            } else {
                n08Var.O(m);
            }
        }
        tu2Var.accept(new w53(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // hd1
    public final void K(long j) {
        v74 v74Var;
        heb hebVar = ((wdb) this.b).W1;
        if (hebVar != null) {
            mic micVar = hebVar.e;
            if (micVar == null || ((v74Var = micVar.d) != null && v74Var.c0())) {
                hebVar.m(j);
            }
        }
    }

    @Override // o7
    public final void L() {
        sb8 sb8Var = (sb8) this.b;
        sb8Var.R.setText(nd6.M0(sb8Var.Z ? 2131745042 : 2131745041, null));
        sb8Var.R.setIcon(sb8Var.Z ? R.drawable.msg_media : R.drawable.msg_list);
    }

    @Override // mb1
    public final void L0(jk7 jk7Var) {
        switch (this.a) {
            case 20:
                break;
            default:
                j38 j38Var = (j38) this.b;
                if (!TextUtils.isEmpty(jk7Var.b)) {
                    j38Var.Z[0].setText(jk7Var.b);
                }
                if (!TextUtils.isEmpty(jk7Var.d)) {
                    j38Var.Z[1].setText(jk7Var.d);
                }
                if (!TextUtils.isEmpty(jk7Var.c)) {
                    j38Var.Z[2].setText(jk7Var.c);
                }
                int i = jk7Var.n;
                if (i != 0) {
                    if (i == 1) {
                        j38Var.x = "male";
                        j38Var.Z[4].setText(nd6.M0(2131747203, null));
                    } else if (i == 2) {
                        j38Var.x = "female";
                        j38Var.Z[4].setText(nd6.M0(2131747264, null));
                    }
                }
                if (!TextUtils.isEmpty(jk7Var.m)) {
                    String str = jk7Var.m;
                    j38Var.s = str;
                    String str2 = (String) j38Var.Z0.get(str);
                    if (str2 != null) {
                        j38Var.Z[5].setText(str2);
                    }
                }
                if (!TextUtils.isEmpty(jk7Var.l)) {
                    String str3 = jk7Var.l;
                    j38Var.w = str3;
                    String str4 = (String) j38Var.Z0.get(str3);
                    if (str4 != null) {
                        j38Var.Z[6].setText(str4);
                    }
                }
                int i2 = jk7Var.k;
                if (i2 > 0 && jk7Var.j > 0 && jk7Var.i > 0) {
                    j38Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(jk7Var.j), Integer.valueOf(jk7Var.i)));
                    break;
                }
                break;
        }
    }

    @Override // hd1
    public final void M(m54 m54Var) {
        ((wdb) this.b).B0(m54Var);
    }

    public final String P(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            ry5 ry5Var = (ry5) this.b;
            xy5 xy5Var = new xy5(stringWriter, ry5Var.a, ry5Var.b, ry5Var.c, ry5Var.d);
            xy5Var.h(obj);
            xy5Var.j();
            xy5Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public final ClipDescription Q() {
        return ((ds5) this.b).getDescription();
    }

    @Override // st7
    public final t5d R(View view, t5d t5dVar) {
        vk8 vk8Var = (vk8) this.b;
        gs5 g = t5dVar.a.g(519);
        vk8Var.r = g;
        vk8Var.d.setPadding(g.a, g.b, g.c, g.d);
        vk8Var.c.requestLayout();
        return t5d.b;
    }

    @Override // t96
    public final void R0(int i, int i2) {
        ((aa9) this.b).n(i, i2, null);
    }

    public final dj4 S(ul5 ul5Var) {
        m16 m16Var = (m16) this.b;
        LatLng latLng = new LatLng(ul5Var.a, ul5Var.b);
        m16Var.getClass();
        double d = m16Var.b;
        double d2 = latLng.a;
        m16Var.b = Math.min(d, d2);
        m16Var.c = Math.max(m16Var.c, d2);
        boolean isNaN = Double.isNaN(m16Var.d);
        double d3 = latLng.b;
        if (isNaN) {
            m16Var.d = d3;
            m16Var.e = d3;
            return this;
        }
        double d4 = m16Var.d;
        double d5 = m16Var.e;
        if (d4 > d5 ? !(d4 <= d3 || d3 <= d5) : !(d4 <= d3 && d3 <= d5)) {
            if (((d4 - d3) + 360.0d) % 360.0d < ((d3 - d5) + 360.0d) % 360.0d) {
                m16Var.d = d3;
                return this;
            }
            m16Var.e = d3;
        }
        return this;
    }

    @Override // shb
    public final int V() {
        return 2;
    }

    public final void W() {
        qi5 qi5Var = (qi5) this.b;
        int i = qi5Var.I - 1;
        qi5Var.I = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (pj5 pj5Var : qi5Var.K) {
            pj5Var.g();
            i2 += pj5Var.Z.a;
        }
        u4c[] u4cVarArr = new u4c[i2];
        int i3 = 0;
        for (pj5 pj5Var2 : qi5Var.K) {
            pj5Var2.g();
            int i4 = pj5Var2.Z.a;
            int i5 = 0;
            while (i5 < i4) {
                pj5Var2.g();
                u4cVarArr[i3] = pj5Var2.Z.a(i5);
                i5++;
                i3++;
            }
        }
        qi5Var.J = new v4c(u4cVarArr);
        qi5Var.H.a(qi5Var);
    }

    @Override // jy9
    public final void X1(ArrayList arrayList) {
        p37 p37Var = (p37) this.b;
        String str = p37Var.a0;
        if (str != null) {
            p37Var.U(str, p37Var.d0, p37Var.e0, p37Var.c0, p37Var.b0);
        }
    }

    @Override // jy9
    public final zj6 a1() {
        return null;
    }

    @Override // rb8
    public final void b() {
        ac8 ac8Var = (ac8) this.b;
        ac8Var.a.c0();
        ac8Var.b.c0();
    }

    @Override // r9
    public final void c(Object obj) {
        q9 q9Var = (q9) obj;
        mr4 mr4Var = (mr4) this.b;
        ir4 ir4Var = (ir4) mr4Var.F.pollLast();
        if (ir4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = ir4Var.a;
        int i = ir4Var.b;
        jq4 o = mr4Var.c.o(str);
        if (o != null) {
            o.x(i, q9Var.a, q9Var.b);
            return;
        }
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }

    @Override // uo4
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override // e54
    public final void d() {
        ((re8) this.b).t0(null, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x003b, code lost:
    
        if (r2 == 1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0040, code lost:
    
        if (r2 == 3) goto L18;
     */
    @Override // ht7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d1(Object obj) {
        Integer num = (Integer) obj;
        gj4 gj4Var = (gj4) this.b;
        Handler handler = gj4Var.B0;
        e14 e14Var = gj4Var.C0;
        handler.removeCallbacks(e14Var);
        int intValue = num.intValue();
        if (gj4Var.G0 != null) {
            int i = gj4Var.D0.w;
            Context n = gj4Var.n();
            Drawable drawable = null;
            if (n == null) {
                Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
            } else {
                int i2 = R.drawable.fingerprint_dialog_fp_icon;
                if (i != 0 || intValue != 1) {
                    if (i == 1 && intValue == 2) {
                        i2 = R.drawable.fingerprint_dialog_error;
                    } else {
                        if (i == 2) {
                        }
                        if (i == 1) {
                        }
                    }
                }
                drawable = n.getDrawable(i2);
            }
            if (drawable != null) {
                gj4Var.G0.setImageDrawable(drawable);
                if ((i != 0 || intValue != 1) && ((i == 1 && intValue == 2) || (i == 2 && intValue == 1))) {
                    ej4.a(drawable);
                }
                gj4Var.D0.w = intValue;
            }
        }
        int intValue2 = num.intValue();
        TextView textView = gj4Var.H0;
        if (textView != null) {
            textView.setTextColor(intValue2 == 2 ? gj4Var.E0 : gj4Var.F0);
        }
        handler.postDelayed(e14Var, 2000L);
    }

    @Override // rm6
    public final Object e(Object obj, Object obj2) {
        return ((gt4) this.b).apply(obj2);
    }

    @Override // mb1
    public final String e0() {
        byte b = this.a;
        return null;
    }

    @Override // t96
    public final void f(int i, int i2) {
        ((aa9) this.b).j(i, i2);
    }

    @Override // tic
    public final void g(float f) {
        xe8 xe8Var;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        if (photoViewer.G2 != null || ((xe8Var = photoViewer.g0) != null && xe8Var.y)) {
            if (!photoViewer.H8 && photoViewer.X7.getVisibility() == 0) {
                f = ((photoViewer.Y7.getRightProgress() - photoViewer.Y7.getLeftProgress()) * f) + photoViewer.Y7.getLeftProgress();
            }
            if (photoViewer.z0() == -9223372036854775807L) {
                photoViewer.a3 = f;
            } else {
                photoViewer.C1((int) (f * r0));
            }
            photoViewer.l2(false);
            photoViewer.u3 = false;
        }
    }

    @Override // m1a
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        v73 v73Var = (v73) this.b;
        sb.append((Object) v73Var.a.getText());
        sb.append(" ");
        sb.append((Object) v73Var.b.getText());
        return sb.toString();
    }

    public final n25 h() {
        m16 m16Var = (m16) this.b;
        hze.j("no included points", !Double.isNaN(m16Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(m16Var.b, m16Var.d), new LatLng(m16Var.c, m16Var.e));
        n25 n25Var = new n25();
        n25Var.a = latLngBounds;
        return n25Var;
    }

    @Override // tic
    public final void i(float f) {
        je8 je8Var;
        je8 je8Var2;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        xe8 xe8Var = photoViewer.g0;
        if (xe8Var != null && xe8Var.y && (je8Var2 = photoViewer.s3) != null) {
            int i = photoViewer.q3.h - uic.S;
            je8Var2.O = xe8Var;
            if (je8Var2.a0 != 0) {
                je8Var2.a0 = 0L;
                je8Var2.g0 = null;
                je8Var2.f0 = null;
                je8Var2.e0 = null;
                je8Var2.b(-1);
            }
            if (i != 0) {
                je8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (je8Var2.n != i2) {
                    je8Var2.n = i2;
                }
            }
            je8Var2.E = hm.g0((int) (((long) (xe8Var.getVideoDuration() * f)) / 1000), false, false);
            je8Var2.F = (int) Math.ceil(je8Var2.G.measureText(r0));
            je8Var2.invalidate();
            if (je8Var2.f != null) {
                Utilities.e.a(je8Var2.f);
            }
            double videoDuration = (f * xe8Var.getVideoDuration()) / 1000.0d;
            je8Var2.P = videoDuration;
            String b = xe8Var.b((int) videoDuration);
            if (b != null) {
                je8Var2.R.e0(b, null, null, null, 0L);
            }
        } else if (photoViewer.G2 != null && (je8Var = photoViewer.s3) != null) {
            je8Var.e(photoViewer.S4, f, photoViewer.q3.h - uic.S);
        }
        ((PhotoViewer) this.b).l2(true);
        ((PhotoViewer) this.b).R2();
    }

    @Override // m1a
    public final int i0() {
        return 0;
    }

    @Override // hd1
    public final void j(boolean z) {
        heb hebVar = ((wdb) this.b).W1;
        if (hebVar != null) {
            hebVar.x(-8713, z);
        }
    }

    @Override // rb8
    public final void k(String str) {
        ((ac8) this.b).m0(str);
    }

    @Override // shb
    public final /* synthetic */ ihb l(int i, int i2, byte[] bArr) {
        return mk9.c(this, bArr, i2);
    }

    @Override // hd1
    public final FrameLayout m() {
        return ((wdb) this.b).C1;
    }

    @Override // hd1
    public final wqb n() {
        return ((wdb) this.b).w1;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0064  */
    @Override // m1a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(boolean z, float f) {
        int i;
        float B;
        int i2;
        int i3;
        v73 v73Var = (v73) this.b;
        if (f <= 0.25f) {
            B = b10.B(f, 0.25f, 536576.0f, 512000.0f);
        } else {
            float f2 = f - 0.25f;
            if (f2 < 0.25f) {
                B = b10.B(f2, 0.25f, 9437184.0f, 1048576.0f);
            } else {
                float f3 = f2 - 0.25f;
                if (f3 > 0.25f) {
                    i = (int) ((((f3 - 0.25f) / 0.25f) * 1.9922944E9f) + 1.048576E8f);
                    long j = i;
                    v73Var.b.setText(nd6.a0("AutodownloadSizeLimitUpTo", null, 2131753733, hm.i0(j, false, false)));
                    v73Var.d = j;
                    xnb[] xnbVarArr = v73Var.h;
                    AnimatorSet[] animatorSetArr = v73Var.n;
                    i2 = v73Var.e;
                    i3 = v73Var.r.videosRow;
                    if (i2 != i3) {
                        v73Var.f.setText(nd6.a0("AutoDownloadPreloadVideoInfo", null, 2131753771, hm.i0(j, false, false)));
                        boolean z2 = i > 2097152;
                        if (z2 != xnbVarArr[0].isEnabled()) {
                            ArrayList arrayList = new ArrayList();
                            xnbVarArr[0].e(arrayList, z2);
                            AnimatorSet animatorSet = animatorSetArr[0];
                            if (animatorSet != null) {
                                animatorSet.cancel();
                                animatorSetArr[0] = null;
                            }
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            animatorSetArr[0] = animatorSet2;
                            animatorSet2.playTogether(arrayList);
                            animatorSetArr[0].addListener(new wh2(v73Var, (byte) 6));
                            animatorSetArr[0].setDuration(150L);
                            animatorSetArr[0].start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                B = b10.B(f3, 0.25f, 9.437184E7f, 1.048576E7f);
            }
        }
        i = (int) B;
        long j2 = i;
        v73Var.b.setText(nd6.a0("AutodownloadSizeLimitUpTo", null, 2131753733, hm.i0(j2, false, false)));
        v73Var.d = j2;
        xnb[] xnbVarArr2 = v73Var.h;
        AnimatorSet[] animatorSetArr2 = v73Var.n;
        i2 = v73Var.e;
        i3 = v73Var.r.videosRow;
        if (i2 != i3) {
        }
    }

    @Override // mb1
    public final void onDismiss() {
        byte b = this.a;
    }

    @Override // iw4
    public final boolean onDown(MotionEvent motionEvent) {
        pr1 pr1Var = (pr1) this.b;
        View view = pr1Var.a;
        if (view != null) {
            view.setPressed(true);
            pr1Var.a.setSelected(true);
            pr1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        }
        return true;
    }

    @Override // iw4
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // iw4
    public final void onLongPress(MotionEvent motionEvent) {
        pr1 pr1Var = (pr1) this.b;
        zv1 zv1Var = pr1Var.x;
        if (pr1Var.a != null) {
            zv1Var.h9 = fe0.b(zv1Var, pr1Var.w, zv1Var.l6, zv1Var.c(), zv1Var.Ca);
            m8 m8Var = zv1Var.h9;
            if (m8Var != null) {
                pr1Var.b = m8Var;
                m8Var.setOnDismissListener(new x6(pr1Var, (byte) 3));
                zv1Var.A0.E0();
                zv1Var.C0.R = false;
                ImageView imageView = pr1Var.w;
                zv1Var.Nb(imageView);
                zv1Var.y6(false, imageView != zv1Var.y1, 0.3f);
                zv1Var.H7(false);
                lt1 lt1Var = zv1Var.O3;
                if (lt1Var != null) {
                    lt1Var.d(1, true);
                }
                UndoView undoView = zv1Var.N3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                ns1 ns1Var = zv1Var.a0;
                if (ns1Var == null || ns1Var.getEditField() == null) {
                    return;
                }
                zv1Var.a0.getEditField().setAllowDrawCursor(false);
            }
        }
    }

    @Override // iw4
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // iw4
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View view;
        pr1 pr1Var = (pr1) this.b;
        if (pr1Var.e || (view = pr1Var.a) == null) {
            return false;
        }
        view.callOnClick();
        pr1Var.e = true;
        return true;
    }

    @Override // kic
    public final void onStateChanged(boolean z, int i) {
        ap8 ap8Var = (ap8) this.b;
        mic micVar = ap8Var.y;
        if (micVar == null) {
            return;
        }
        boolean c0 = micVar.c0();
        zo8 zo8Var = ap8Var.N;
        if (c0) {
            hm.c3(zo8Var);
        } else {
            hm.r(zo8Var);
        }
    }

    @Override // kic
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // kic
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        hs9 hs9Var = ((ap8) this.b).x;
        if (hs9Var != null) {
            float f2 = i / i2;
            if (Math.abs(hs9Var.A0 - f2) >= 1.0E-4f) {
                hs9Var.A0 = f2;
                hs9Var.requestLayout();
            }
        }
    }

    @Override // jy9
    public final void p(int i) {
        ((p37) this.b).f();
    }

    @Override // hd1
    public final md1 q() {
        wdb wdbVar = (wdb) this.b;
        wdbVar.f2 = true;
        return wdbVar.e0();
    }

    @Override // aba
    public final void r(bba bbaVar) {
        qi5 qi5Var = (qi5) this.b;
        qi5Var.H.r(qi5Var);
    }

    @Override // mb1
    public final void s(String str) {
        switch (this.a) {
            case 20:
                String c = m11.c(str);
                if (!TextUtils.isEmpty(c)) {
                    ye7.t1(((xn7) this.b).a).b2().a(c, null, new bn0((byte) 19));
                    break;
                } else {
                    hm.c3(new qi6((byte) 6));
                    break;
                }
        }
    }

    @Override // uo4
    public final Cursor t(Uri uri, String[] strArr, String[] strArr2) {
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

    @Override // hd1
    public final md1 v() {
        hz7 hz7Var = ((wdb) this.b).H0;
        for (int i = 0; i < hz7Var.getChildCount(); i++) {
            if (hz7Var.getChildAt(i) instanceof md1) {
                return (md1) hz7Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // hd1
    public final long w() {
        heb hebVar = ((wdb) this.b).W1;
        if (hebVar != null) {
            return hebVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // t96
    public final void x0(int i, int i2) {
        ((aa9) this.b).q(i, i2);
    }

    @Override // hd1
    public final FrameLayout y() {
        return (wdb) this.b;
    }

    @Override // kic
    public final void onRenderedFirstFrame() {
    }

    private final void T() {
    }

    private final void U() {
    }

    @Override // shb
    public final void reset() {
    }

    @Override // tga
    public final void u() {
    }

    @Override // m1a
    public final void x() {
    }

    @Override // o7
    public final void z() {
    }

    private final void N(jk7 jk7Var) {
    }

    private final void O(String str) {
    }

    @Override // kic
    public final void onRenderedFirstFrame(uk ukVar) {
    }

    @Override // kic
    public final void onSeekFinished(uk ukVar) {
    }

    @Override // kic
    public final void onSeekStarted(uk ukVar) {
    }

    @Override // kic
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public dj4(MediaInfo mediaInfo) {
        this.a = (byte) 17;
        cw6 cw6Var = new cw6(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = cw6Var;
        } else {
            no5.i("media cannot be null.");
            throw null;
        }
    }

    public dj4(JSONObject jSONObject) {
        this.a = (byte) 17;
        this.b = new cw6(jSONObject);
    }

    @Override // kic
    public final void onError(mic micVar, Exception exc) {
    }

    public dj4(byte b) {
        this.a = b;
        switch (b) {
            case 19:
                this.b = new n08();
                break;
        }
    }

    public dj4(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 3;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public dj4(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 8;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new cs5(uri, clipDescription, uri2);
        } else {
            this.b = new wn3((Object) uri, (Object) clipDescription, (Object) uri2, (byte) 12);
        }
    }

    public dj4(Context context, Uri uri) {
        this.a = (byte) 1;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public /* synthetic */ dj4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
