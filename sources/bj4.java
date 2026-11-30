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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bj4 implements fu7, uo4, r9, yl5, ba6, aca, l44, iw4, an6, l2a, iz9, pib, ma1, hc1, tha, o7, pc8, qjc, qu7, hjc {
    public final /* synthetic */ byte a;
    public Object b;

    public bj4(Context context, vz6 vz6Var) {
        this.a = (byte) 16;
        uz6 uz6Var = ((lz6) vz6Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new fr6(context, uz6Var);
        } else {
            this.b = new er6(context, uz6Var);
        }
    }

    @Override // pc8
    public final void A(String str) {
        ((yc8) this.b).l0(str);
    }

    @Override // tha
    public final boolean B() {
        ((t98) this.b).I0();
        return true;
    }

    @Override // ma1
    public final boolean C(String str, fa1 fa1Var) {
        byte b = this.a;
        return false;
    }

    @Override // iz9
    public final boolean C1(int i) {
        return true;
    }

    @Override // hc1
    public final long D() {
        zbb zbbVar = ((ueb) this.b).b2;
        if (zbbVar == null) {
            return 0L;
        }
        return (long) (zbbVar.a0 * zbbVar.h0);
    }

    @Override // iz9
    public final ik6 D0() {
        return null;
    }

    @Override // hc1
    public final long E() {
        zbb zbbVar = ((ueb) this.b).b2;
        if (zbbVar == null) {
            return 0L;
        }
        return (long) (zbbVar.Z * zbbVar.h0);
    }

    @Override // hc1
    public final void F(nc1 nc1Var) {
        ((ueb) this.b).a0(nc1Var);
    }

    public final m25 G() {
        u16 u16Var = (u16) this.b;
        r0f.j("no included points", !Double.isNaN(u16Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(u16Var.b, u16Var.d), new LatLng(u16Var.c, u16Var.e));
        m25 m25Var = new m25();
        m25Var.a = latLngBounds;
        return m25Var;
    }

    @Override // iw4
    public final void H() {
        rq1 rq1Var = (rq1) this.b;
        View view = rq1Var.a;
        if (view != null) {
            view.setPressed(false);
            rq1Var.a.setSelected(false);
        }
        View view2 = rq1Var.n;
        if (view2 == null || rq1Var.d) {
            return;
        }
        view2.callOnClick();
        rq1Var.d = true;
    }

    @Override // ba6
    public final void I(int i, int i2) {
        ((xa9) this.b).p(i, i2);
    }

    @Override // l44
    public final t44 J() {
        return ((pf8) this.b).I0;
    }

    @Override // hc1
    public final void K(long j) {
        d74 d74Var;
        ffb ffbVar = ((ueb) this.b).W1;
        if (ffbVar != null) {
            jjc jjcVar = ffbVar.e;
            if (jjcVar == null || ((d74Var = jjcVar.d) != null && d74Var.c0())) {
                ffbVar.m(j);
            }
        }
    }

    @Override // o7
    public final void L() {
        qc8 qc8Var = (qc8) this.b;
        qc8Var.R.setText(xd6.M0(qc8Var.Z ? 2131745066 : 2131745065, null));
        qc8Var.R.setIcon(qc8Var.Z ? R.drawable.msg_media : R.drawable.msg_list);
    }

    @Override // ma1
    public final void L0(qk7 qk7Var) {
        switch (this.a) {
            case 20:
                break;
            default:
                g48 g48Var = (g48) this.b;
                if (!TextUtils.isEmpty(qk7Var.b)) {
                    g48Var.Z[0].setText(qk7Var.b);
                }
                if (!TextUtils.isEmpty(qk7Var.d)) {
                    g48Var.Z[1].setText(qk7Var.d);
                }
                if (!TextUtils.isEmpty(qk7Var.c)) {
                    g48Var.Z[2].setText(qk7Var.c);
                }
                int i = qk7Var.n;
                if (i != 0) {
                    if (i == 1) {
                        g48Var.x = "male";
                        g48Var.Z[4].setText(xd6.M0(2131747227, null));
                    } else if (i == 2) {
                        g48Var.x = "female";
                        g48Var.Z[4].setText(xd6.M0(2131747288, null));
                    }
                }
                if (!TextUtils.isEmpty(qk7Var.m)) {
                    String str = qk7Var.m;
                    g48Var.s = str;
                    String str2 = (String) g48Var.Z0.get(str);
                    if (str2 != null) {
                        g48Var.Z[5].setText(str2);
                    }
                }
                if (!TextUtils.isEmpty(qk7Var.l)) {
                    String str3 = qk7Var.l;
                    g48Var.w = str3;
                    String str4 = (String) g48Var.Z0.get(str3);
                    if (str4 != null) {
                        g48Var.Z[6].setText(str4);
                    }
                }
                int i2 = qk7Var.k;
                if (i2 > 0 && qk7Var.j > 0 && qk7Var.i > 0) {
                    g48Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(qk7Var.j), Integer.valueOf(qk7Var.i)));
                    break;
                }
                break;
        }
    }

    @Override // hc1
    public final void M(t44 t44Var) {
        ((ueb) this.b).B0(t44Var);
    }

    public final lw6 N() {
        lw6 lw6Var = (lw6) this.b;
        if (lw6Var.a == null) {
            wd6.i("media cannot be null.");
            return null;
        }
        if (!Double.isNaN(lw6Var.d) && lw6Var.d < 0.0d) {
            wd6.i("startTime cannot be negative or NaN.");
            return null;
        }
        if (Double.isNaN(lw6Var.e)) {
            wd6.i("playbackDuration cannot be NaN.");
            return null;
        }
        if (!Double.isNaN(lw6Var.f) && lw6Var.f >= 0.0d) {
            return lw6Var;
        }
        wd6.i("preloadTime cannot be negative or Nan.");
        return null;
    }

    @Override // qu7
    public final a7d O(View view, a7d a7dVar) {
        ul8 ul8Var = (ul8) this.b;
        os5 g = a7dVar.a.g(519);
        ul8Var.r = g;
        ul8Var.d.setPadding(g.a, g.b, g.c, g.d);
        ul8Var.c.requestLayout();
        return a7d.b;
    }

    public final String R(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            zy5 zy5Var = (zy5) this.b;
            fz5 fz5Var = new fz5(stringWriter, zy5Var.a, zy5Var.b, zy5Var.c, zy5Var.d);
            fz5Var.h(obj);
            fz5Var.j();
            fz5Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    @Override // ba6
    public final void R0(int i, int i2) {
        ((xa9) this.b).n(i, i2, null);
    }

    public final ClipDescription S() {
        return ((ls5) this.b).getDescription();
    }

    public final bj4 T(dm5 dm5Var) {
        u16 u16Var = (u16) this.b;
        LatLng latLng = new LatLng(dm5Var.a, dm5Var.b);
        u16Var.getClass();
        double d = u16Var.b;
        double d2 = latLng.a;
        u16Var.b = Math.min(d, d2);
        u16Var.c = Math.max(u16Var.c, d2);
        boolean isNaN = Double.isNaN(u16Var.d);
        double d3 = latLng.b;
        if (isNaN) {
            u16Var.d = d3;
            u16Var.e = d3;
            return this;
        }
        double d4 = u16Var.d;
        double d5 = u16Var.e;
        if (d4 > d5 ? !(d4 <= d3 || d3 <= d5) : !(d4 <= d3 && d3 <= d5)) {
            if (((d4 - d3) + 360.0d) % 360.0d < ((d3 - d5) + 360.0d) % 360.0d) {
                u16Var.d = d3;
                return this;
            }
            u16Var.e = d3;
        }
        return this;
    }

    public final void W() {
        zi5 zi5Var = (zi5) this.b;
        int i = zi5Var.I - 1;
        zi5Var.I = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (yj5 yj5Var : zi5Var.K) {
            yj5Var.g();
            i2 += yj5Var.Z.a;
        }
        r5c[] r5cVarArr = new r5c[i2];
        int i3 = 0;
        for (yj5 yj5Var2 : zi5Var.K) {
            yj5Var2.g();
            int i4 = yj5Var2.Z.a;
            int i5 = 0;
            while (i5 < i4) {
                yj5Var2.g();
                r5cVarArr[i3] = yj5Var2.Z.a(i5);
                i5++;
                i3++;
            }
        }
        zi5Var.J = new s5c(r5cVarArr);
        zi5Var.H.a(zi5Var);
    }

    @Override // iz9
    public final void X1(ArrayList arrayList) {
        x37 x37Var = (x37) this.b;
        String str = x37Var.a0;
        if (str != null) {
            x37Var.U(str, x37Var.d0, x37Var.e0, x37Var.c0, x37Var.b0);
        }
    }

    @Override // iz9
    public final ik6 Z0() {
        return null;
    }

    @Override // pc8
    public final void b() {
        yc8 yc8Var = (yc8) this.b;
        yc8Var.a.b0();
        yc8Var.b.b0();
    }

    @Override // an6
    public final Object c(Object obj, Object obj2) {
        return ((gt4) this.b).apply(obj2);
    }

    @Override // uo4
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override // l44
    public final void d() {
        ((pf8) this.b).t0(null, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x003b, code lost:
    
        if (r2 == 1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0040, code lost:
    
        if (r2 == 3) goto L18;
     */
    @Override // fu7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d1(Object obj) {
        Integer num = (Integer) obj;
        ej4 ej4Var = (ej4) this.b;
        Handler handler = ej4Var.B0;
        l04 l04Var = ej4Var.C0;
        handler.removeCallbacks(l04Var);
        int intValue = num.intValue();
        if (ej4Var.G0 != null) {
            int i = ej4Var.D0.w;
            Context n = ej4Var.n();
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
                ej4Var.G0.setImageDrawable(drawable);
                if ((i != 0 || intValue != 1) && ((i == 1 && intValue == 2) || (i == 2 && intValue == 1))) {
                    cj4.a(drawable);
                }
                ej4Var.D0.w = intValue;
            }
        }
        int intValue2 = num.intValue();
        TextView textView = ej4Var.H0;
        if (textView != null) {
            textView.setTextColor(intValue2 == 2 ? ej4Var.E0 : ej4Var.F0);
        }
        handler.postDelayed(l04Var, 2000L);
    }

    @Override // pib
    public final /* synthetic */ fib e(int i, int i2, byte[] bArr) {
        return jl9.c(this, bArr, i2);
    }

    @Override // ma1
    public final String e0() {
        byte b = this.a;
        return null;
    }

    @Override // ba6
    public final void f(int i, int i2) {
        ((xa9) this.b).j(i, i2);
    }

    @Override // qjc
    public final void g(float f) {
        vf8 vf8Var;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        if (photoViewer.G2 != null || ((vf8Var = photoViewer.g0) != null && vf8Var.y)) {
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

    @Override // l2a
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        z63 z63Var = (z63) this.b;
        sb.append((Object) z63Var.a.getText());
        sb.append(" ");
        sb.append((Object) z63Var.b.getText());
        return sb.toString();
    }

    @Override // aca
    public final void h(bca bcaVar) {
        zi5 zi5Var = (zi5) this.b;
        zi5Var.H.h(zi5Var);
    }

    @Override // qjc
    public final void i(float f) {
        hf8 hf8Var;
        hf8 hf8Var2;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        vf8 vf8Var = photoViewer.g0;
        if (vf8Var != null && vf8Var.y && (hf8Var2 = photoViewer.s3) != null) {
            int i = photoViewer.q3.h - rjc.S;
            hf8Var2.O = vf8Var;
            if (hf8Var2.a0 != 0) {
                hf8Var2.a0 = 0L;
                hf8Var2.g0 = null;
                hf8Var2.f0 = null;
                hf8Var2.e0 = null;
                hf8Var2.b(-1);
            }
            if (i != 0) {
                hf8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (hf8Var2.n != i2) {
                    hf8Var2.n = i2;
                }
            }
            hf8Var2.E = hl.h0((int) (((long) (vf8Var.getVideoDuration() * f)) / 1000), false, false);
            hf8Var2.F = (int) Math.ceil(hf8Var2.G.measureText(r0));
            hf8Var2.invalidate();
            if (hf8Var2.f != null) {
                Utilities.e.a(hf8Var2.f);
            }
            double videoDuration = (f * vf8Var.getVideoDuration()) / 1000.0d;
            hf8Var2.P = videoDuration;
            String b = vf8Var.b((int) videoDuration);
            if (b != null) {
                hf8Var2.R.e0(b, null, null, null, 0L);
            }
        } else if (photoViewer.G2 != null && (hf8Var = photoViewer.s3) != null) {
            hf8Var.e(photoViewer.S4, f, photoViewer.q3.h - rjc.S);
        }
        ((PhotoViewer) this.b).l2(true);
        ((PhotoViewer) this.b).R2();
    }

    @Override // l2a
    public final int i0() {
        return 0;
    }

    @Override // hc1
    public final void j(boolean z) {
        ffb ffbVar = ((ueb) this.b).W1;
        if (ffbVar != null) {
            ffbVar.x(-8713, z);
        }
    }

    @Override // r9
    public final void k(Object obj) {
        q9 q9Var = (q9) obj;
        mr4 mr4Var = (mr4) this.b;
        ir4 ir4Var = (ir4) mr4Var.F.pollLast();
        if (ir4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = ir4Var.a;
        int i = ir4Var.b;
        jq4 p = mr4Var.c.p(str);
        if (p != null) {
            p.x(i, q9Var.a, q9Var.b);
            return;
        }
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }

    @Override // pib
    public final void l(byte[] bArr, int i, int i2, oib oibVar, xt2 xt2Var) {
        x43 a;
        i18 i18Var = (i18) this.b;
        i18Var.L(i2 + i, bArr);
        i18Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (i18Var.a() > 0) {
            u0f.e("Incomplete Mp4Webvtt Top Level box header found.", i18Var.a() >= 8);
            int m = i18Var.m() - 8;
            if (i18Var.m() == 1987343459) {
                CharSequence charSequence = null;
                w43 w43Var = null;
                while (m > 0) {
                    u0f.e("Incomplete vtt cue box header found.", m >= 8);
                    int m2 = i18Var.m();
                    int m3 = i18Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = i18Var.a;
                    int i4 = i18Var.b;
                    String str = egc.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    i18Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        e4d e4dVar = new e4d();
                        f4d.e(str2, e4dVar);
                        w43Var = e4dVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = f4d.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (w43Var != null) {
                    w43Var.a = charSequence;
                    w43Var.b = null;
                    a = w43Var.a();
                } else {
                    Pattern pattern = f4d.a;
                    e4d e4dVar2 = new e4d();
                    e4dVar2.c = charSequence;
                    a = e4dVar2.a().a();
                }
                arrayList.add(a);
            } else {
                i18Var.O(m);
            }
        }
        xt2Var.accept(new a53(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // hc1
    public final FrameLayout m() {
        return ((ueb) this.b).C1;
    }

    @Override // hc1
    public final trb n() {
        return ((ueb) this.b).w1;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0064  */
    @Override // l2a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(boolean z, float f) {
        int i;
        float B;
        int i2;
        int i3;
        z63 z63Var = (z63) this.b;
        if (f <= 0.25f) {
            B = b00.B(f, 0.25f, 536576.0f, 512000.0f);
        } else {
            float f2 = f - 0.25f;
            if (f2 < 0.25f) {
                B = b00.B(f2, 0.25f, 9437184.0f, 1048576.0f);
            } else {
                float f3 = f2 - 0.25f;
                if (f3 > 0.25f) {
                    i = (int) ((((f3 - 0.25f) / 0.25f) * 1.9922944E9f) + 1.048576E8f);
                    long j = i;
                    z63Var.b.setText(xd6.a0("AutodownloadSizeLimitUpTo", null, 2131753757, hl.j0(j, false, false)));
                    z63Var.d = j;
                    tob[] tobVarArr = z63Var.h;
                    AnimatorSet[] animatorSetArr = z63Var.n;
                    i2 = z63Var.e;
                    i3 = z63Var.r.videosRow;
                    if (i2 != i3) {
                        z63Var.f.setText(xd6.a0("AutoDownloadPreloadVideoInfo", null, 2131753795, hl.j0(j, false, false)));
                        boolean z2 = i > 2097152;
                        if (z2 != tobVarArr[0].isEnabled()) {
                            ArrayList arrayList = new ArrayList();
                            tobVarArr[0].e(arrayList, z2);
                            AnimatorSet animatorSet = animatorSetArr[0];
                            if (animatorSet != null) {
                                animatorSet.cancel();
                                animatorSetArr[0] = null;
                            }
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            animatorSetArr[0] = animatorSet2;
                            animatorSet2.playTogether(arrayList);
                            animatorSetArr[0].addListener(new mn2(z63Var, (byte) 4));
                            animatorSetArr[0].setDuration(150L);
                            animatorSetArr[0].start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                B = b00.B(f3, 0.25f, 9.437184E7f, 1.048576E7f);
            }
        }
        i = (int) B;
        long j2 = i;
        z63Var.b.setText(xd6.a0("AutodownloadSizeLimitUpTo", null, 2131753757, hl.j0(j2, false, false)));
        z63Var.d = j2;
        tob[] tobVarArr2 = z63Var.h;
        AnimatorSet[] animatorSetArr2 = z63Var.n;
        i2 = z63Var.e;
        i3 = z63Var.r.videosRow;
        if (i2 != i3) {
        }
    }

    @Override // ma1
    public final void onDismiss() {
        byte b = this.a;
    }

    @Override // iw4
    public final boolean onDown(MotionEvent motionEvent) {
        rq1 rq1Var = (rq1) this.b;
        View view = rq1Var.a;
        if (view != null) {
            view.setPressed(true);
            rq1Var.a.setSelected(true);
            rq1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        }
        return true;
    }

    @Override // iw4
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // iw4
    public final void onLongPress(MotionEvent motionEvent) {
        rq1 rq1Var = (rq1) this.b;
        cv1 cv1Var = rq1Var.x;
        if (rq1Var.a != null) {
            cv1Var.i9 = fd0.b(cv1Var, rq1Var.w, cv1Var.l6, cv1Var.c(), cv1Var.Da);
            m8 m8Var = cv1Var.i9;
            if (m8Var != null) {
                rq1Var.b = m8Var;
                m8Var.setOnDismissListener(new x6(rq1Var, (byte) 3));
                cv1Var.A0.F0();
                cv1Var.C0.R = false;
                ImageView imageView = rq1Var.w;
                cv1Var.Mb(imageView);
                cv1Var.x6(false, imageView != cv1Var.y1, 0.3f);
                cv1Var.F7(false);
                ns1 ns1Var = cv1Var.O3;
                if (ns1Var != null) {
                    ns1Var.d(1, true);
                }
                UndoView undoView = cv1Var.N3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                pr1 pr1Var = cv1Var.a0;
                if (pr1Var == null || pr1Var.getEditField() == null) {
                    return;
                }
                cv1Var.a0.getEditField().setAllowDrawCursor(false);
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
        rq1 rq1Var = (rq1) this.b;
        if (rq1Var.e || (view = rq1Var.a) == null) {
            return false;
        }
        view.callOnClick();
        rq1Var.e = true;
        return true;
    }

    @Override // hjc
    public final void onStateChanged(boolean z, int i) {
        zp8 zp8Var = (zp8) this.b;
        jjc jjcVar = zp8Var.y;
        if (jjcVar == null) {
            return;
        }
        boolean c0 = jjcVar.c0();
        yp8 yp8Var = zp8Var.N;
        if (c0) {
            hl.d3(yp8Var);
        } else {
            hl.r(yp8Var);
        }
    }

    @Override // hjc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // hjc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        gt9 gt9Var = ((zp8) this.b).x;
        if (gt9Var != null) {
            float f2 = i / i2;
            if (Math.abs(gt9Var.A0 - f2) >= 1.0E-4f) {
                gt9Var.A0 = f2;
                gt9Var.requestLayout();
            }
        }
    }

    @Override // iz9
    public final void p(int i) {
        ((x37) this.b).f();
    }

    @Override // hc1
    public final nc1 q() {
        ueb uebVar = (ueb) this.b;
        uebVar.f2 = true;
        return uebVar.e0();
    }

    @Override // pib
    public final int r() {
        return 2;
    }

    @Override // ma1
    public final void s(String str) {
        switch (this.a) {
            case 20:
                String c = n01.c(str);
                if (!TextUtils.isEmpty(c)) {
                    ef7.s1(((eo7) this.b).a).a2().a(c, null, new bm0((byte) 19));
                    break;
                } else {
                    hl.d3(new zi6((byte) 6));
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

    @Override // hc1
    public final nc1 v() {
        c08 c08Var = ((ueb) this.b).H0;
        for (int i = 0; i < c08Var.getChildCount(); i++) {
            if (c08Var.getChildAt(i) instanceof nc1) {
                return (nc1) c08Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // hc1
    public final long w() {
        ffb ffbVar = ((ueb) this.b).W1;
        if (ffbVar != null) {
            return ffbVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // ba6
    public final void x0(int i, int i2) {
        ((xa9) this.b).q(i, i2);
    }

    @Override // hc1
    public final FrameLayout y() {
        return (ueb) this.b;
    }

    @Override // hjc
    public final void onRenderedFirstFrame() {
    }

    private final void P(qk7 qk7Var) {
    }

    private final void Q(String str) {
    }

    private final void U() {
    }

    private final void V() {
    }

    @Override // hjc
    public final void onRenderedFirstFrame(uj ujVar) {
    }

    @Override // hjc
    public final void onSeekFinished(uj ujVar) {
    }

    @Override // hjc
    public final void onSeekStarted(uj ujVar) {
    }

    @Override // hjc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // pib
    public final void reset() {
    }

    @Override // tha
    public final void u() {
    }

    @Override // l2a
    public final void x() {
    }

    @Override // o7
    public final void z() {
    }

    public bj4(MediaInfo mediaInfo) {
        this.a = (byte) 17;
        lw6 lw6Var = new lw6(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = lw6Var;
        } else {
            wd6.i("media cannot be null.");
            throw null;
        }
    }

    public bj4(JSONObject jSONObject) {
        this.a = (byte) 17;
        this.b = new lw6(jSONObject);
    }

    @Override // hjc
    public final void onError(jjc jjcVar, Exception exc) {
    }

    public bj4(byte b) {
        this.a = b;
        switch (b) {
            case 19:
                this.b = new i18();
                break;
        }
    }

    public bj4(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 3;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public bj4(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 8;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new ks5(uri, clipDescription, uri2);
        } else {
            this.b = new cn3((Object) uri, (Object) clipDescription, (Object) uri2, (byte) 12);
        }
    }

    public bj4(Context context, Uri uri) {
        this.a = (byte) 1;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public /* synthetic */ bj4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
