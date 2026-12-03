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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class l41 implements sb6, zv7, sq6, jlc, x59 {
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;

    public l41(boolean z, boolean z2, boolean z3) {
        this.a = (byte) 8;
        this.b = z || z2 || z3;
    }

    @Override // sb6
    public final void B(int i, int i2) {
        this.b = true;
        ((rc9) this.c).p(i, i2);
    }

    @Override // zv7
    public final void E0(Object obj) {
        this.b = true;
        SignInHubActivity signInHubActivity = (SignInHubActivity) ((u59) this.c).b;
        signInHubActivity.setResult(signInHubActivity.S, signInHubActivity.T);
        signInHubActivity.finish();
    }

    @Override // sq6
    public final boolean R(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    @Override // sq6
    public final int V() {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr.length;
    }

    @Override // sb6
    public final void X(int i, int i2) {
        this.b = true;
        ((rc9) this.c).q(i, i2);
    }

    @Override // x59
    public final void a(w59 w59Var, int i) {
        StringBuilder sb = (StringBuilder) this.c;
        if (this.b) {
            this.b = false;
        } else {
            sb.append(", ");
        }
        sb.append(i);
    }

    public final void b(int i) {
        v2f.p(!this.b);
        ((SparseBooleanArray) this.c).append(i, true);
    }

    public final void c(cn4 cn4Var) {
        for (int i = 0; i < cn4Var.a.size(); i++) {
            b(cn4Var.a(i));
        }
    }

    public final void d(int... iArr) {
        for (int i : iArr) {
            b(i);
        }
    }

    @Override // sq6
    public final MediaCodecInfo e(int i) {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr[i];
    }

    public final cn4 f() {
        v2f.p(!this.b);
        this.b = true;
        return new cn4((SparseBooleanArray) this.c);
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
            yf8.d();
            return false;
        }
        if (((gl2) this.c) == null) {
            return h();
        }
        char c = 2;
        for (int i2 = 0; i2 < i && c == 2; i2++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i2));
            l41 l41Var = brb.a;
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
            byte[] bArr = vib.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i6 = i5 - i3; i6 < length2; i6++) {
                    xk1Var.a(i5, 2);
                    char charAt = str.charAt(i6);
                    byte[] bArr2 = vib.b;
                    if (charAt < bArr2.length) {
                        byte b = bArr2[charAt];
                        if (b == 0) {
                            i = i5 + 1;
                            xk1Var.b[i5] = charAt;
                        } else {
                            if (b == 1) {
                                String str2 = vib.a[charAt];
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

    @Override // sb6
    public final void m0(int i, int i2) {
        ((rc9) this.c).n(i, i2, null);
    }

    public final void o(a0f a0fVar) {
        if (this.b) {
            gsd.h("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((ebc) this.c).a(ma0.a(a0fVar), new jnb((byte) 20));
        } catch (Throwable unused) {
            gsd.h("BillingLogger", "logging failed.");
        }
    }

    @Override // jlc
    public final void onError(llc llcVar, Exception exc) {
        View findViewWithTag;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.G2 == llcVar) {
            ue4.g(exc, true);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = photoViewer.p0.b;
            if (actionBarPopupWindow$ActionBarPopupWindowLayout == null || (findViewWithTag = actionBarPopupWindow$ActionBarPopupWindowLayout.findViewWithTag(10)) == null || findViewWithTag.getVisibility() != 0) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer.w2, photoViewer.E);
            String M0 = of6.M0(R.string.AppName, "AppName");
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = of6.M0(2131752535, null);
            alertDialog$Builder.j(of6.M0(2131747531, "Open"), new h48((Object) this, (byte) 6));
            alertDialog$Builder.g(of6.M0(2131752562, "Cancel"), null);
            photoViewer.b2(alertDialog$Builder);
        }
    }

    @Override // jlc
    public final void onRenderedFirstFrame() {
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        byte b = 1;
        if (!photoViewer.H3) {
            photoViewer.H3 = true;
            photoViewer.f0.invalidate();
        }
        if (!photoViewer.E2) {
            photoViewer.D0();
            photoViewer.q(false);
        }
        if (photoViewer.F2 != null) {
            llc llcVar = photoViewer.G2;
            if (llcVar == null || !llcVar.X) {
                ol.e3(new dh8(this, b), 64L);
            }
        }
    }

    @Override // jlc
    public final void onStateChanged(boolean z, int i) {
        llc llcVar;
        int i2;
        okc okcVar;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        llc llcVar2 = photoViewer.G2;
        if (llcVar2 != null) {
            llcVar2.s0(so.w() || photoViewer.r);
        }
        if (this.b && (llcVar = photoViewer.G2) != null && llcVar.U() != -9223372036854775807L) {
            this.b = false;
            if (photoViewer.X6.isEmpty() && photoViewer.d7.isEmpty() && photoViewer.Z6.isEmpty() && !photoViewer.g7.isEmpty() && (i2 = photoViewer.P4) >= 0 && i2 < photoViewer.g7.size()) {
                Object obj = photoViewer.g7.get(photoViewer.P4);
                if (obj instanceof ks6) {
                    ks6 ks6Var = (ks6) obj;
                    if (ks6Var.b && (okcVar = ks6Var.s) != null) {
                        photoViewer.G2.o0((long) (okcVar.d * r2.U()));
                        ng8 ng8Var = photoViewer.Y7;
                        if (ng8Var != null) {
                            ng8Var.setProgress(ks6Var.s.d);
                        }
                    }
                }
            }
        }
        photoViewer.M2(i, z);
    }

    @Override // jlc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // jlc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ol.d3(new dh8(this, (byte) 0));
    }

    @Override // jlc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.z2 != null) {
            float f2 = i * f;
            int i4 = (int) f2;
            photoViewer.V = i4;
            float f3 = i2;
            photoViewer.W = (int) (f * f3);
            photoViewer.I0();
            fh8 fh8Var = photoViewer.z2;
            float f4 = i2 == 0 ? 1.0f : f2 / f3;
            byte b = 0;
            fh8Var.a(f4, 0);
            if (photoViewer.C2 instanceof kkc) {
                ((kkc) photoViewer.C2).setHDRInfo(photoViewer.G2.V(null));
                kkc kkcVar = (kkc) photoViewer.C2;
                kkcVar.d = i4;
                kkcVar.e = i2;
                li4 li4Var = kkcVar.b;
                if (li4Var != null) {
                    li4Var.postRunnable(new hi4(li4Var, i4, i2, b));
                }
                if (photoViewer.d2 == 1) {
                    photoViewer.I1();
                }
            }
            photoViewer.I3 = true;
        }
    }

    @Override // sb6
    public final void q(int i, int i2) {
        this.b = true;
        ((rc9) this.c).j(i, i2);
    }

    @Override // sq6
    public final boolean t(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                return ((u59) this.c).toString();
            default:
                return super.toString();
        }
    }

    @Override // sq6
    public final boolean v0() {
        return true;
    }

    public /* synthetic */ l41(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
    }

    public /* synthetic */ l41(Object obj, byte b) {
        this.a = b;
        this.c = obj;
        this.b = true;
    }

    public final void m() {
    }

    public final void n() {
    }

    public l41() {
        this.a = (byte) 5;
        this.c = new SparseBooleanArray();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l41(gl2 gl2Var, boolean z) {
        this((byte) 11, (Object) gl2Var, false);
        this.a = (byte) 11;
        this.b = z;
    }

    public l41(en6 en6Var, boolean z) {
        this.a = (byte) 7;
        this.c = en6Var;
        this.b = z;
    }

    public l41(efd efdVar, u59 u59Var) {
        this.a = (byte) 6;
        this.b = false;
        this.c = u59Var;
    }

    @Override // jlc
    public final void onSeekFinished(bk bkVar) {
    }

    @Override // jlc
    public final void onSeekStarted(bk bkVar) {
    }

    public /* synthetic */ l41(byte b) {
        this.a = b;
    }

    @Override // jlc
    public final void onRenderedFirstFrame(bk bkVar) {
        long j = bkVar.e;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (j == photoViewer.d8) {
            photoViewer.c8 = j;
            photoViewer.d8 = -1L;
            photoViewer.n();
        }
        if (photoViewer.F2 != null) {
            llc llcVar = photoViewer.G2;
            if (llcVar == null || !llcVar.X) {
                ol.e3(new dh8(this, (byte) 2), 64L);
            }
        }
    }
}
