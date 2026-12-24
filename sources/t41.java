// default package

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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class t41 implements af6, p08, qu6, atc, ob9 {
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;

    public t41(boolean z, boolean z2, boolean z3) {
        this.a = (byte) 8;
        this.b = z || z2 || z3;
    }

    @Override // qu6
    public final boolean D(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    @Override // qu6
    public final int F() {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr.length;
    }

    @Override // af6
    public final void K(int i, int i2) {
        this.b = true;
        ((gi9) this.c).p(i, i2);
    }

    @Override // af6
    public final void K0(int i, int i2) {
        ((gi9) this.c).n(i, i2, null);
    }

    @Override // p08
    public final void P0(Object obj) {
        this.b = true;
        SignInHubActivity signInHubActivity = (SignInHubActivity) ((rdd) this.c).b;
        signInHubActivity.setResult(signInHubActivity.S, signInHubActivity.T);
        signInHubActivity.finish();
    }

    @Override // qu6
    public final boolean T() {
        return true;
    }

    @Override // ob9
    public final void a(nb9 nb9Var, int i) {
        StringBuilder sb = (StringBuilder) this.c;
        if (this.b) {
            this.b = false;
        } else {
            sb.append(", ");
        }
        sb.append(i);
    }

    public final void b(int i) {
        vaf.p(!this.b);
        ((SparseBooleanArray) this.c).append(i, true);
    }

    public final void c(go4 go4Var) {
        for (int i = 0; i < go4Var.a.size(); i++) {
            b(go4Var.a(i));
        }
    }

    @Override // qu6
    public final MediaCodecInfo d(int i) {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr[i];
    }

    public final void e(int... iArr) {
        for (int i : iArr) {
            b(i);
        }
    }

    public final go4 f() {
        vaf.p(!this.b);
        this.b = true;
        return new go4((SparseBooleanArray) this.c);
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
            ze8.h();
            return false;
        }
        if (((bm2) this.c) == null) {
            return h();
        }
        char c = 2;
        for (int i2 = 0; i2 < i && c == 2; i2++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i2));
            t41 t41Var = sxb.a;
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
        fl1 fl1Var = (fl1) this.c;
        fl1Var.a(fl1Var.c, 1);
        char[] cArr = fl1Var.b;
        int i = fl1Var.c;
        fl1Var.c = i + 1;
        cArr[i] = c;
    }

    public final void l(String str) {
        int i;
        str.getClass();
        fl1 fl1Var = (fl1) this.c;
        fl1Var.a(fl1Var.c, str.length() + 2);
        char[] cArr = fl1Var.b;
        int i2 = fl1Var.c;
        int i3 = i2 + 1;
        cArr[i2] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i3);
        int i4 = length + i3;
        int i5 = i3;
        while (i5 < i4) {
            char c = cArr[i5];
            byte[] bArr = fpb.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i6 = i5 - i3; i6 < length2; i6++) {
                    fl1Var.a(i5, 2);
                    char charAt = str.charAt(i6);
                    byte[] bArr2 = fpb.b;
                    if (charAt < bArr2.length) {
                        byte b = bArr2[charAt];
                        if (b == 0) {
                            i = i5 + 1;
                            fl1Var.b[i5] = charAt;
                        } else {
                            if (b == 1) {
                                String str2 = fpb.a[charAt];
                                str2.getClass();
                                fl1Var.a(i5, str2.length());
                                str2.getChars(0, str2.length(), fl1Var.b, i5);
                                int length3 = str2.length() + i5;
                                fl1Var.c = length3;
                                i5 = length3;
                            } else {
                                char[] cArr2 = fl1Var.b;
                                cArr2[i5] = '\\';
                                cArr2[i5 + 1] = (char) b;
                                i5 += 2;
                                fl1Var.c = i5;
                            }
                        }
                    } else {
                        i = i5 + 1;
                        fl1Var.b[i5] = charAt;
                    }
                    i5 = i;
                }
                fl1Var.a(i5, 1);
                fl1Var.b[i5] = '\"';
                fl1Var.c = i5 + 1;
                return;
            }
            i5++;
        }
        cArr[i4] = '\"';
        fl1Var.c = i4 + 1;
    }

    public final void o(w7f w7fVar) {
        if (this.b) {
            d0e.h("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((hic) this.c).a(ya0.a(w7fVar), new xhc((byte) 1));
        } catch (Throwable unused) {
            d0e.h("BillingLogger", "logging failed.");
        }
    }

    @Override // atc
    public final void onError(ctc ctcVar, Exception exc) {
        View findViewWithTag;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.G2 == ctcVar) {
            zf4.g(exc, true);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = photoViewer.p0.b;
            if (actionBarPopupWindow$ActionBarPopupWindowLayout == null || (findViewWithTag = actionBarPopupWindow$ActionBarPopupWindowLayout.findViewWithTag(10)) == null || findViewWithTag.getVisibility() != 0) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer.w2, photoViewer.E);
            String M0 = wi6.M0(R.string.AppName, "AppName");
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = wi6.M0(2131752537, null);
            alertDialog$Builder.j(wi6.M0(2131747410, "Open"), new e78(this, (byte) 9));
            alertDialog$Builder.g(wi6.M0(2131752564, "Cancel"), null);
            photoViewer.c2(alertDialog$Builder);
        }
    }

    @Override // atc
    public final void onRenderedFirstFrame() {
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        byte b = 1;
        if (!photoViewer.H3) {
            photoViewer.H3 = true;
            photoViewer.f0.invalidate();
        }
        if (!photoViewer.E2) {
            photoViewer.E0();
            photoViewer.r(false);
        }
        if (photoViewer.F2 != null) {
            ctc ctcVar = photoViewer.G2;
            if (ctcVar == null || !ctcVar.Y) {
                bm.h3(new mm8(this, b), 64L);
            }
        }
    }

    @Override // atc
    public final void onStateChanged(boolean z, int i) {
        ctc ctcVar;
        int i2;
        fsc fscVar;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        ctc ctcVar2 = photoViewer.G2;
        if (ctcVar2 != null) {
            ctcVar2.s0(gp.w() || photoViewer.r);
        }
        if (this.b && (ctcVar = photoViewer.G2) != null && ctcVar.U() != -9223372036854775807L) {
            this.b = false;
            if (photoViewer.X6.isEmpty() && photoViewer.d7.isEmpty() && photoViewer.Z6.isEmpty() && !photoViewer.g7.isEmpty() && (i2 = photoViewer.P4) >= 0 && i2 < photoViewer.g7.size()) {
                Object obj = photoViewer.g7.get(photoViewer.P4);
                if (obj instanceof xv6) {
                    xv6 xv6Var = (xv6) obj;
                    if (xv6Var.b && (fscVar = xv6Var.s) != null) {
                        photoViewer.G2.o0((long) (fscVar.d * r2.U()));
                        vl8 vl8Var = photoViewer.Z7;
                        if (vl8Var != null) {
                            vl8Var.setProgress(xv6Var.s.d);
                        }
                    }
                }
            }
        }
        photoViewer.N2(i, z);
    }

    @Override // atc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // atc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        bm.g3(new mm8(this, (byte) 0));
    }

    @Override // atc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.z2 != null) {
            float f2 = i * f;
            int i4 = (int) f2;
            photoViewer.V = i4;
            float f3 = i2;
            photoViewer.W = (int) (f * f3);
            photoViewer.J0();
            om8 om8Var = photoViewer.z2;
            float f4 = i2 == 0 ? 1.0f : f2 / f3;
            byte b = 0;
            om8Var.a(f4, 0);
            if (photoViewer.C2 instanceof bsc) {
                ((bsc) photoViewer.C2).setHDRInfo(photoViewer.G2.V(null));
                bsc bscVar = (bsc) photoViewer.C2;
                bscVar.d = i4;
                bscVar.e = i2;
                oj4 oj4Var = bscVar.b;
                if (oj4Var != null) {
                    oj4Var.postRunnable(new lj4(oj4Var, i4, i2, b));
                }
                if (photoViewer.d2 == 1) {
                    photoViewer.J1();
                }
            }
            photoViewer.I3 = true;
        }
    }

    @Override // qu6
    public final boolean p(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                return ((rdd) this.c).toString();
            default:
                return super.toString();
        }
    }

    @Override // af6
    public final void u(int i, int i2) {
        this.b = true;
        ((gi9) this.c).j(i, i2);
    }

    @Override // af6
    public final void y0(int i, int i2) {
        this.b = true;
        ((gi9) this.c).q(i, i2);
    }

    public /* synthetic */ t41(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
    }

    public /* synthetic */ t41(Object obj, byte b) {
        this.a = b;
        this.c = obj;
        this.b = true;
    }

    public t41() {
        this.a = (byte) 5;
        this.c = new SparseBooleanArray();
    }

    public final void m() {
    }

    public final void n() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t41(bm2 bm2Var, boolean z) {
        this((byte) 11, (Object) bm2Var, false);
        this.a = (byte) 11;
        this.b = z;
    }

    public t41(qq6 qq6Var, boolean z) {
        this.a = (byte) 7;
        this.c = qq6Var;
        this.b = z;
    }

    public t41(zmd zmdVar, rdd rddVar) {
        this.a = (byte) 6;
        this.b = false;
        this.c = rddVar;
    }

    @Override // atc
    public final void onSeekFinished(ok okVar) {
    }

    @Override // atc
    public final void onSeekStarted(ok okVar) {
    }

    public /* synthetic */ t41(byte b) {
        this.a = b;
    }

    @Override // atc
    public final void onRenderedFirstFrame(ok okVar) {
        long j = okVar.e;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (j == photoViewer.e8) {
            photoViewer.d8 = j;
            photoViewer.e8 = -1L;
            photoViewer.o();
        }
        if (photoViewer.F2 != null) {
            ctc ctcVar = photoViewer.G2;
            if (ctcVar == null || !ctcVar.Y) {
                bm.h3(new mm8(this, (byte) 2), 64L);
            }
        }
    }
}
