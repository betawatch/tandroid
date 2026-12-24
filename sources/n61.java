// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.CancellationSignal;
import android.util.SparseBooleanArray;
import android.view.View;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class n61 implements bl6, s95, r95, b78, v07, k2d, ii9 {
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;

    public n61(boolean z, boolean z2, boolean z3) {
        this.a = (byte) 10;
        this.b = z || z2 || z3;
    }

    @Override // v07
    public final boolean B(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    @Override // bl6
    public final void D0(int i, int i2) {
        this.b = true;
        ((zo9) this.c).q(i, i2);
    }

    @Override // s95
    public final synchronized void H0(u95 u95Var, long j) {
        if (this.b) {
            ((bb7) this.c).H0(u95Var, j);
        }
    }

    @Override // r95
    public final void J() {
        if (this.b) {
            ((bb7) this.c).J();
        }
    }

    @Override // bl6
    public final void M(int i, int i2) {
        this.b = true;
        ((zo9) this.c).p(i, i2);
    }

    @Override // r95
    public final synchronized void U0() {
        if (this.b) {
            ((bb7) this.c).U0();
        }
    }

    @Override // bl6
    public final void W0(int i, int i2) {
        ((zo9) this.c).n(i, i2, null);
    }

    @Override // r95
    public final void Z(u95 u95Var) {
        if (this.b) {
            ((bb7) this.c).Z(u95Var);
        }
    }

    @Override // ii9
    public final void a(hi9 hi9Var, int i) {
        StringBuilder sb = (StringBuilder) this.c;
        if (this.b) {
            this.b = false;
        } else {
            sb.append(", ");
        }
        sb.append(i);
    }

    public final void b(int i) {
        alf.q(!this.b);
        ((SparseBooleanArray) this.c).append(i, true);
    }

    @Override // v07
    public final boolean b1() {
        return true;
    }

    public final void c(ht4 ht4Var) {
        for (int i = 0; i < ht4Var.a.size(); i++) {
            b(ht4Var.a(i));
        }
    }

    public final void d(int... iArr) {
        for (int i : iArr) {
            b(i);
        }
    }

    @Override // v07
    public final MediaCodecInfo e(int i) {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr[i];
    }

    public final ht4 f() {
        alf.q(!this.b);
        this.b = true;
        return new ht4((SparseBooleanArray) this.c);
    }

    public final void g() {
        synchronized (this) {
            if (this.b) {
                return;
            }
            this.b = true;
            CancellationSignal cancellationSignal = (CancellationSignal) this.c;
            if (cancellationSignal != null) {
                try {
                    cancellationSignal.cancel();
                } catch (Throwable th) {
                    synchronized (this) {
                        notifyAll();
                        throw th;
                    }
                }
            }
            synchronized (this) {
                notifyAll();
            }
        }
    }

    public final boolean h() {
        return this.b;
    }

    public final boolean i(int i, CharSequence charSequence) {
        if (charSequence == null || i < 0 || charSequence.length() - i < 0) {
            qf8.d();
            return false;
        }
        if (((nu7) this.c) == null) {
            return h();
        }
        char c = 2;
        for (int i2 = 0; i2 < i && c == 2; i2++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i2));
            n61 n61Var = o5c.a;
            if (directionality != 0) {
                if (directionality != 1 && directionality != 2) {
                    switch (directionality) {
                        case 14:
                        case 15:
                            break;
                        case 16:
                        case 17:
                            break;
                        default:
                            c = 2;
                            break;
                    }
                }
                c = 0;
            }
            c = 1;
        }
        if (c == 0) {
            return true;
        }
        if (c != 1) {
            return h();
        }
        return false;
    }

    public final void j() {
        this.b = false;
    }

    public final void k(char c) {
        cn1 cn1Var = (cn1) this.c;
        cn1Var.a(cn1Var.c, 1);
        char[] cArr = cn1Var.b;
        int i = cn1Var.c;
        cn1Var.c = i + 1;
        cArr[i] = c;
    }

    @Override // b78
    public final void k1(Object obj) {
        this.b = true;
        SignInHubActivity signInHubActivity = (SignInHubActivity) ((jxd) this.c).b;
        signInHubActivity.setResult(signInHubActivity.V, signInHubActivity.W);
        signInHubActivity.finish();
    }

    public final void l(String str) {
        int i;
        str.getClass();
        cn1 cn1Var = (cn1) this.c;
        cn1Var.a(cn1Var.c, str.length() + 2);
        char[] cArr = cn1Var.b;
        int i2 = cn1Var.c;
        int i3 = i2 + 1;
        cArr[i2] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i3);
        int i4 = length + i3;
        int i5 = i3;
        while (i5 < i4) {
            char c = cArr[i5];
            byte[] bArr = zwb.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i6 = i5 - i3; i6 < length2; i6++) {
                    cn1Var.a(i5, 2);
                    char charAt = str.charAt(i6);
                    byte[] bArr2 = zwb.b;
                    if (charAt < bArr2.length) {
                        byte b = bArr2[charAt];
                        if (b == 0) {
                            i = i5 + 1;
                            cn1Var.b[i5] = charAt;
                        } else {
                            if (b == 1) {
                                String str2 = zwb.a[charAt];
                                str2.getClass();
                                cn1Var.a(i5, str2.length());
                                str2.getChars(0, str2.length(), cn1Var.b, i5);
                                int length3 = str2.length() + i5;
                                cn1Var.c = length3;
                                i5 = length3;
                            } else {
                                char[] cArr2 = cn1Var.b;
                                cArr2[i5] = '\\';
                                cArr2[i5 + 1] = (char) b;
                                i5 += 2;
                                cn1Var.c = i5;
                            }
                        }
                    } else {
                        i = i5 + 1;
                        cn1Var.b[i5] = charAt;
                    }
                    i5 = i;
                }
                cn1Var.a(i5, 1);
                cn1Var.b[i5] = '\"';
                cn1Var.c = i5 + 1;
                return;
            }
            i5++;
        }
        cArr[i4] = '\"';
        cn1Var.c = i4 + 1;
    }

    @Override // s95
    public final synchronized void m() {
        if (this.b) {
            ((bb7) this.c).m();
        }
    }

    @Override // k2d
    public final void onError(m2d m2dVar, Exception exc) {
        View findViewWithTag;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.J2 == m2dVar) {
            tk4.g(exc, true);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = photoViewer.s0.b;
            if (actionBarPopupWindow$ActionBarPopupWindowLayout == null || (findViewWithTag = actionBarPopupWindow$ActionBarPopupWindowLayout.findViewWithTag(10)) == null || findViewWithTag.getVisibility() != 0) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer.z2, photoViewer.H);
            String M0 = xo6.M0(R.string.AppName, "AppName");
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.M0(2131752505, null);
            alertDialog$Builder.j(xo6.M0(2131747379, "Open"), new xc8(this, (byte) 11));
            alertDialog$Builder.g(xo6.M0(2131752532, "Cancel"), null);
            photoViewer.c2(alertDialog$Builder);
        }
    }

    @Override // k2d
    public final void onRenderedFirstFrame() {
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        byte b = 1;
        if (!photoViewer.K3) {
            photoViewer.K3 = true;
            photoViewer.i0.invalidate();
        }
        if (!photoViewer.H2) {
            photoViewer.E0();
            photoViewer.s(false);
        }
        if (photoViewer.I2 != null) {
            m2d m2dVar = photoViewer.J2;
            if (m2dVar == null || !m2dVar.b0) {
                cn.h3(new zs8(this, b), 64L);
            }
        }
    }

    @Override // k2d
    public final void onStateChanged(boolean z, int i) {
        m2d m2dVar;
        int i2;
        n0d n0dVar;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        m2d m2dVar2 = photoViewer.J2;
        if (m2dVar2 != null) {
            m2dVar2.s0(hq.w() || photoViewer.r);
        }
        if (this.b && (m2dVar = photoViewer.J2) != null && m2dVar.U() != -9223372036854775807L) {
            this.b = false;
            if (photoViewer.a7.isEmpty() && photoViewer.g7.isEmpty() && photoViewer.c7.isEmpty() && !photoViewer.j7.isEmpty() && (i2 = photoViewer.S4) >= 0 && i2 < photoViewer.j7.size()) {
                Object obj = photoViewer.j7.get(photoViewer.S4);
                if (obj instanceof a27) {
                    a27 a27Var = (a27) obj;
                    if (a27Var.b && (n0dVar = a27Var.s) != null) {
                        photoViewer.J2.o0((long) (n0dVar.d * r2.U()));
                        js8 js8Var = photoViewer.c8;
                        if (js8Var != null) {
                            js8Var.setProgress(a27Var.s.d);
                        }
                    }
                }
            }
        }
        photoViewer.N2(i, z);
    }

    @Override // k2d
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // k2d
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        cn.g3(new zs8(this, (byte) 0));
    }

    @Override // k2d
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.C2 != null) {
            float f2 = i * f;
            int i4 = (int) f2;
            photoViewer.Y = i4;
            float f3 = i2;
            photoViewer.Z = (int) (f * f3);
            photoViewer.J0();
            bt8 bt8Var = photoViewer.C2;
            float f4 = i2 == 0 ? 1.0f : f2 / f3;
            byte b = 0;
            bt8Var.a(f4, 0);
            if (photoViewer.F2 instanceof j0d) {
                ((j0d) photoViewer.F2).setHDRInfo(photoViewer.J2.V(null));
                j0d j0dVar = (j0d) photoViewer.F2;
                j0dVar.d = i4;
                j0dVar.e = i2;
                ko4 ko4Var = j0dVar.b;
                if (ko4Var != null) {
                    ko4Var.postRunnable(new ho4(ko4Var, i4, i2, b));
                }
                if (photoViewer.g2 == 1) {
                    photoViewer.J1();
                }
            }
            photoViewer.L3 = true;
        }
    }

    public final void p(ihf ihfVar) {
        if (this.b) {
            o9e.h("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((nqc) this.c).a(jc0.a(ihfVar), new w5c((byte) 12));
        } catch (Throwable unused) {
            o9e.h("BillingLogger", "logging failed.");
        }
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                return ((jxd) this.c).toString();
            default:
                return super.toString();
        }
    }

    @Override // v07
    public final boolean v0(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    @Override // v07
    public final int w0() {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr.length;
    }

    @Override // bl6
    public final void x(int i, int i2) {
        this.b = true;
        ((zo9) this.c).j(i, i2);
    }

    public /* synthetic */ n61(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
    }

    public /* synthetic */ n61(Object obj, byte b) {
        this.a = b;
        this.c = obj;
        this.b = true;
    }

    public final void n() {
    }

    public final void o() {
    }

    public n61() {
        this.a = (byte) 6;
        this.c = new SparseBooleanArray();
    }

    public n61(Context context) {
        this.a = (byte) 4;
        this.c = context.getApplicationContext();
        this.b = true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n61(nu7 nu7Var, boolean z) {
        this((byte) 13, (Object) nu7Var, false);
        this.a = (byte) 13;
        this.b = z;
    }

    @Override // k2d
    public final void onSeekFinished(pl plVar) {
    }

    @Override // k2d
    public final void onSeekStarted(pl plVar) {
    }

    public n61(sw6 sw6Var, boolean z) {
        this.a = (byte) 9;
        this.c = sw6Var;
        this.b = z;
    }

    public n61(swd swdVar, jxd jxdVar) {
        this.a = (byte) 8;
        this.b = false;
        this.c = jxdVar;
    }

    public n61(n95 n95Var, qi3 qi3Var, t95 t95Var, a1d a1dVar) {
        this.a = (byte) 7;
        this.c = new bb7(n95Var, qi3Var, t95Var, a1dVar);
    }

    public /* synthetic */ n61(byte b) {
        this.a = b;
    }

    @Override // k2d
    public final void onRenderedFirstFrame(pl plVar) {
        long j = plVar.e;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (j == photoViewer.h8) {
            photoViewer.g8 = j;
            photoViewer.h8 = -1L;
            photoViewer.p();
        }
        if (photoViewer.I2 != null) {
            m2d m2dVar = photoViewer.J2;
            if (m2dVar == null || !m2dVar.b0) {
                cn.h3(new zs8(this, (byte) 2), 64L);
            }
        }
    }
}
