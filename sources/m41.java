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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class m41 implements ec6, jx7, fr6, zmc, g79 {
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;

    public m41(boolean z, boolean z2, boolean z3) {
        this.a = (byte) 8;
        this.b = z || z2 || z3;
    }

    @Override // jx7
    public final void C0(Object obj) {
        this.b = true;
        SignInHubActivity signInHubActivity = (SignInHubActivity) ((ct8) this.c).b;
        signInHubActivity.setResult(signInHubActivity.S, signInHubActivity.T);
        signInHubActivity.finish();
    }

    @Override // ec6
    public final void I(int i, int i2) {
        this.b = true;
        ((yd9) this.c).p(i, i2);
    }

    @Override // fr6
    public final boolean L(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    @Override // fr6
    public final int V() {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr.length;
    }

    @Override // ec6
    public final void X(int i, int i2) {
        this.b = true;
        ((yd9) this.c).q(i, i2);
    }

    @Override // g79
    public final void a(f79 f79Var, int i) {
        StringBuilder sb = (StringBuilder) this.c;
        if (this.b) {
            this.b = false;
        } else {
            sb.append(", ");
        }
        sb.append(i);
    }

    public final void b(int i) {
        q4f.p(!this.b);
        ((SparseBooleanArray) this.c).append(i, true);
    }

    public final void c(nn4 nn4Var) {
        for (int i = 0; i < nn4Var.a.size(); i++) {
            b(nn4Var.a(i));
        }
    }

    public final void d(int... iArr) {
        for (int i : iArr) {
            b(i);
        }
    }

    @Override // fr6
    public final MediaCodecInfo e(int i) {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr[i];
    }

    public final nn4 f() {
        q4f.p(!this.b);
        this.b = true;
        return new nn4((SparseBooleanArray) this.c);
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
            ab8.i();
            return false;
        }
        if (((gl2) this.c) == null) {
            return h();
        }
        char c = 2;
        for (int i2 = 0; i2 < i && c == 2; i2++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i2));
            m41 m41Var = psb.a;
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
        xk1 xk1Var = (xk1) this.c;
        xk1Var.a(xk1Var.c, 1);
        char[] cArr = xk1Var.b;
        int i = xk1Var.c;
        xk1Var.c = i + 1;
        cArr[i] = c;
    }

    public final void l(String str) {
        int i;
        str.getClass();
        xk1 xk1Var = (xk1) this.c;
        xk1Var.a(xk1Var.c, str.length() + 2);
        char[] cArr = xk1Var.b;
        int i2 = xk1Var.c;
        int i3 = i2 + 1;
        cArr[i2] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i3);
        int i4 = length + i3;
        int i5 = i3;
        while (i5 < i4) {
            char c = cArr[i5];
            byte[] bArr = jkb.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i6 = i5 - i3; i6 < length2; i6++) {
                    xk1Var.a(i5, 2);
                    char charAt = str.charAt(i6);
                    byte[] bArr2 = jkb.b;
                    if (charAt < bArr2.length) {
                        byte b = bArr2[charAt];
                        if (b == 0) {
                            i = i5 + 1;
                            xk1Var.b[i5] = charAt;
                        } else {
                            if (b == 1) {
                                String str2 = jkb.a[charAt];
                                str2.getClass();
                                xk1Var.a(i5, str2.length());
                                str2.getChars(0, str2.length(), xk1Var.b, i5);
                                int length3 = str2.length() + i5;
                                xk1Var.c = length3;
                                i5 = length3;
                            } else {
                                char[] cArr2 = xk1Var.b;
                                cArr2[i5] = '\\';
                                cArr2[i5 + 1] = (char) b;
                                i5 += 2;
                                xk1Var.c = i5;
                            }
                        }
                    } else {
                        i = i5 + 1;
                        xk1Var.b[i5] = charAt;
                    }
                    i5 = i;
                }
                xk1Var.a(i5, 1);
                xk1Var.b[i5] = '\"';
                xk1Var.c = i5 + 1;
                return;
            }
            i5++;
        }
        cArr[i4] = '\"';
        xk1Var.c = i4 + 1;
    }

    public final void o(r1f r1fVar) {
        if (this.b) {
            wtd.h("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((tcc) this.c).a(na0.a(r1fVar), new xob((byte) 27));
        } catch (Throwable unused) {
            wtd.h("BillingLogger", "logging failed.");
        }
    }

    @Override // zmc
    public final void onError(bnc bncVar, Exception exc) {
        View findViewWithTag;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.G2 == bncVar) {
            ef4.g(exc, true);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = photoViewer.p0.b;
            if (actionBarPopupWindow$ActionBarPopupWindowLayout == null || (findViewWithTag = actionBarPopupWindow$ActionBarPopupWindowLayout.findViewWithTag(10)) == null || findViewWithTag.getVisibility() != 0) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer.w2, photoViewer.E);
            String M0 = ag6.M0(R.string.AppName, "AppName");
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = ag6.M0(2131752535, null);
            alertDialog$Builder.j(ag6.M0(2131747491, "Open"), new r58((Object) this, (byte) 6));
            alertDialog$Builder.g(ag6.M0(2131752562, "Cancel"), null);
            photoViewer.b2(alertDialog$Builder);
        }
    }

    @Override // zmc
    public final void onRenderedFirstFrame() {
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        byte b = 1;
        if (!photoViewer.H3) {
            photoViewer.H3 = true;
            photoViewer.f0.invalidate();
        }
        if (!photoViewer.E2) {
            photoViewer.D0();
            photoViewer.r(false);
        }
        if (photoViewer.F2 != null) {
            bnc bncVar = photoViewer.G2;
            if (bncVar == null || !bncVar.X) {
                pl.f3(new li8(this, b), 64L);
            }
        }
    }

    @Override // zmc
    public final void onStateChanged(boolean z, int i) {
        bnc bncVar;
        int i2;
        emc emcVar;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        bnc bncVar2 = photoViewer.G2;
        if (bncVar2 != null) {
            bncVar2.s0(to.w() || photoViewer.r);
        }
        if (this.b && (bncVar = photoViewer.G2) != null && bncVar.U() != -9223372036854775807L) {
            this.b = false;
            if (photoViewer.X6.isEmpty() && photoViewer.d7.isEmpty() && photoViewer.Z6.isEmpty() && !photoViewer.g7.isEmpty() && (i2 = photoViewer.P4) >= 0 && i2 < photoViewer.g7.size()) {
                Object obj = photoViewer.g7.get(photoViewer.P4);
                if (obj instanceof ws6) {
                    ws6 ws6Var = (ws6) obj;
                    if (ws6Var.b && (emcVar = ws6Var.s) != null) {
                        photoViewer.G2.o0((long) (emcVar.d * r2.U()));
                        vh8 vh8Var = photoViewer.Y7;
                        if (vh8Var != null) {
                            vh8Var.setProgress(ws6Var.s.d);
                        }
                    }
                }
            }
        }
        photoViewer.M2(i, z);
    }

    @Override // zmc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // zmc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        pl.e3(new li8(this, (byte) 0));
    }

    @Override // zmc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.z2 != null) {
            float f2 = i * f;
            int i4 = (int) f2;
            photoViewer.V = i4;
            float f3 = i2;
            photoViewer.W = (int) (f * f3);
            photoViewer.I0();
            ni8 ni8Var = photoViewer.z2;
            float f4 = i2 == 0 ? 1.0f : f2 / f3;
            byte b = 0;
            ni8Var.a(f4, 0);
            if (photoViewer.C2 instanceof amc) {
                ((amc) photoViewer.C2).setHDRInfo(photoViewer.G2.V(null));
                amc amcVar = (amc) photoViewer.C2;
                amcVar.d = i4;
                amcVar.e = i2;
                vi4 vi4Var = amcVar.b;
                if (vi4Var != null) {
                    vi4Var.postRunnable(new si4(vi4Var, i4, i2, b));
                }
                if (photoViewer.d2 == 1) {
                    photoViewer.I1();
                }
            }
            photoViewer.I3 = true;
        }
    }

    @Override // ec6
    public final void s(int i, int i2) {
        this.b = true;
        ((yd9) this.c).j(i, i2);
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                return ((ct8) this.c).toString();
            default:
                return super.toString();
        }
    }

    @Override // fr6
    public final boolean v(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    @Override // ec6
    public final void w0(int i, int i2) {
        ((yd9) this.c).n(i, i2, null);
    }

    @Override // fr6
    public final boolean x0() {
        return true;
    }

    public /* synthetic */ m41(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
    }

    public /* synthetic */ m41(Object obj, byte b) {
        this.a = b;
        this.c = obj;
        this.b = true;
    }

    public final void m() {
    }

    public final void n() {
    }

    public m41() {
        this.a = (byte) 5;
        this.c = new SparseBooleanArray();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m41(gl2 gl2Var, boolean z) {
        this((byte) 11, (Object) gl2Var, false);
        this.a = (byte) 11;
        this.b = z;
    }

    public m41(qn6 qn6Var, boolean z) {
        this.a = (byte) 7;
        this.c = qn6Var;
        this.b = z;
    }

    public m41(tgd tgdVar, ct8 ct8Var) {
        this.a = (byte) 6;
        this.b = false;
        this.c = ct8Var;
    }

    @Override // zmc
    public final void onSeekFinished(ck ckVar) {
    }

    @Override // zmc
    public final void onSeekStarted(ck ckVar) {
    }

    public /* synthetic */ m41(byte b) {
        this.a = b;
    }

    @Override // zmc
    public final void onRenderedFirstFrame(ck ckVar) {
        long j = ckVar.e;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (j == photoViewer.d8) {
            photoViewer.c8 = j;
            photoViewer.d8 = -1L;
            photoViewer.o();
        }
        if (photoViewer.F2 != null) {
            bnc bncVar = photoViewer.G2;
            if (bncVar == null || !bncVar.X) {
                pl.f3(new li8(this, (byte) 2), 64L);
            }
        }
    }
}
