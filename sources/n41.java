// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.CancellationSignal;
import android.util.SparseBooleanArray;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class n41 implements yf7, d96, v05, u05, yt7, to6, ynf, c29, kxe {
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;

    public n41(boolean z, boolean z2, boolean z3) {
        this.a = (byte) 11;
        this.b = z || z2 || z3;
    }

    public final void C(w1i w1iVar) {
        if (this.b) {
            fug.h("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((ocf) this.c).a(lb0.a(w1iVar), new o7f((byte) 10));
        } catch (Throwable unused) {
            fug.h("BillingLogger", "logging failed.");
        }
    }

    @Override // yt7
    public final void D1(Object obj) {
        this.b = true;
        SignInHubActivity signInHubActivity = (SignInHubActivity) ((abb) this.c).b;
        signInHubActivity.setResult(signInHubActivity.V, signInHubActivity.W);
        signInHubActivity.finish();
    }

    @Override // u05
    public final synchronized void N() {
        if (this.b) {
            ((yy6) this.c).N();
        }
    }

    @Override // d96
    public final void P(int i, int i2) {
        this.b = true;
        ((d89) this.c).q(i, i2);
    }

    @Override // d96
    public final void S(int i, int i2) {
        ((d89) this.c).o(i, i2, null);
    }

    @Override // kxe
    public final boolean a() {
        return this.b;
    }

    @Override // c29
    public final void b(b29 b29Var, int i) {
        StringBuilder sb = (StringBuilder) this.c;
        if (this.b) {
            this.b = false;
        } else {
            sb.append(", ");
        }
        sb.append(i);
    }

    public final void c(int i) {
        d7i.q(!this.b);
        ((SparseBooleanArray) this.c).append(i, true);
    }

    @Override // to6
    public final MediaCodecInfo d(int i) {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr[i];
    }

    public final void e(xk4 xk4Var) {
        for (int i = 0; i < xk4Var.a.size(); i++) {
            c(xk4Var.a(i));
        }
    }

    @Override // v05
    public final synchronized void f() {
        if (this.b) {
            ((yy6) this.c).f();
        }
    }

    public final void g(int... iArr) {
        for (int i : iArr) {
            c(i);
        }
    }

    @Override // to6
    public final boolean h(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    @Override // kxe
    public final boolean i() {
        return true;
    }

    @Override // u05
    public final void j() {
        if (this.b) {
            ((yy6) this.c).j();
        }
    }

    @Override // kxe
    public final void k(boolean z) {
        boolean z2 = !this.b;
        this.b = z2;
        iu1 iu1Var = ((ku1) this.c).Na;
        iu1Var.s(iu1Var.f, iu1Var.g, z, Boolean.valueOf(z2), false);
    }

    @Override // d96
    public final void l(int i, int i2) {
        this.b = true;
        ((d89) this.c).j(i, i2);
    }

    @Override // to6
    public final boolean m(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    @Override // to6
    public final int n() {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr.length;
    }

    @Override // yf7
    public final void o(boolean z) {
        boolean z2 = this.b;
        ku1 ku1Var = (ku1) ((wq1) this.c).c;
        if (!z || (ku1Var.f == null && !z2)) {
            ku1Var.Sa(ku1Var.w4, z);
            return;
        }
        hg7 messagesStorage = ku1Var.getMessagesStorage();
        messagesStorage.a.b(new if7(messagesStorage, ku1Var.q6, new vq1(this, z2, (byte) 1), (byte) 0));
    }

    @Override // ynf
    public final void onError(aof aofVar, Exception exc) {
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.J2 == aofVar) {
            xc4.g(exc, true);
            if (photoViewer.s0.y(10)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer.z2, photoViewer.H);
                String M0 = md6.M0(R.string.AppName, "AppName");
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = md6.M0(2131752505, null);
                alertDialog$Builder.j(md6.M0(2131747349, "Open"), new ws7(this, (byte) 16));
                alertDialog$Builder.g(md6.M0(2131752532, "Cancel"), null);
                photoViewer.c2(alertDialog$Builder);
            }
        }
    }

    @Override // ynf
    public final void onRenderedFirstFrame() {
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        byte b = 1;
        if (!photoViewer.K3) {
            photoViewer.K3 = true;
            photoViewer.i0.invalidate();
        }
        if (!photoViewer.H2) {
            photoViewer.E0();
            photoViewer.r(false);
        }
        if (photoViewer.I2 != null) {
            aof aofVar = photoViewer.J2;
            if (aofVar == null || !aofVar.b0) {
                pm.i3(new oe8(this, b), 64L);
            }
        }
    }

    @Override // ynf
    public final void onStateChanged(boolean z, int i) {
        aof aofVar;
        int i2;
        bmf bmfVar;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        aof aofVar2 = photoViewer.J2;
        if (aofVar2 != null) {
            aofVar2.s0(up.x() || photoViewer.r);
        }
        if (this.b && (aofVar = photoViewer.J2) != null && aofVar.U() != -9223372036854775807L) {
            this.b = false;
            if (photoViewer.a7.isEmpty() && photoViewer.g7.isEmpty() && photoViewer.c7.isEmpty() && !photoViewer.j7.isEmpty() && (i2 = photoViewer.S4) >= 0 && i2 < photoViewer.j7.size()) {
                Object obj = photoViewer.j7.get(photoViewer.S4);
                if (obj instanceof vp6) {
                    vp6 vp6Var = (vp6) obj;
                    if (vp6Var.b && (bmfVar = vp6Var.s) != null) {
                        photoViewer.J2.o0((long) (bmfVar.d * r2.U()));
                        zd8 zd8Var = photoViewer.g8;
                        if (zd8Var != null) {
                            zd8Var.setProgress(vp6Var.s.d);
                        }
                    }
                }
            }
        }
        photoViewer.O2(i, z);
    }

    @Override // ynf
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // ynf
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        pm.h3(new oe8(this, (byte) 0));
    }

    @Override // ynf
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.C2 != null) {
            float f2 = i * f;
            int i4 = (int) f2;
            photoViewer.Y = i4;
            float f3 = i2;
            photoViewer.Z = (int) (f * f3);
            photoViewer.J0();
            qe8 qe8Var = photoViewer.C2;
            float f4 = i2 == 0 ? 1.0f : f2 / f3;
            byte b = 0;
            qe8Var.a(f4, 0);
            if (photoViewer.F2 instanceof xlf) {
                ((xlf) photoViewer.F2).setHDRInfo(photoViewer.J2.V(null));
                xlf xlfVar = (xlf) photoViewer.F2;
                xlfVar.d = i4;
                xlfVar.e = i2;
                jg4 jg4Var = xlfVar.b;
                if (jg4Var != null) {
                    jg4Var.postRunnable(new gg4(jg4Var, i4, i2, b));
                }
                if (photoViewer.g2 == 1) {
                    photoViewer.J1();
                }
            }
            photoViewer.L3 = true;
        }
    }

    public final xk4 p() {
        d7i.q(!this.b);
        this.b = true;
        return new xk4((SparseBooleanArray) this.c);
    }

    public final void q() {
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

    public final boolean r() {
        return this.b;
    }

    public final boolean s(int i, CharSequence charSequence) {
        if (charSequence == null || i < 0 || charSequence.length() - i < 0) {
            r28.d();
            return false;
        }
        if (((qh7) this.c) == null) {
            return r();
        }
        char c = 2;
        for (int i2 = 0; i2 < i && c == 2; i2++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i2));
            n41 n41Var = ise.a;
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
            return r();
        }
        return false;
    }

    public final void t() {
        this.b = false;
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                return ((abb) this.c).toString();
            default:
                return super.toString();
        }
    }

    public final void u(char c) {
        mk1 mk1Var = (mk1) this.c;
        mk1Var.a(mk1Var.c, 1);
        char[] cArr = mk1Var.b;
        int i = mk1Var.c;
        mk1Var.c = i + 1;
        cArr[i] = c;
    }

    public final void v(String str) {
        int i;
        str.getClass();
        mk1 mk1Var = (mk1) this.c;
        mk1Var.a(mk1Var.c, str.length() + 2);
        char[] cArr = mk1Var.b;
        int i2 = mk1Var.c;
        int i3 = i2 + 1;
        cArr[i2] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i3);
        int i4 = length + i3;
        int i5 = i3;
        while (i5 < i4) {
            char c = cArr[i5];
            byte[] bArr = mab.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i6 = i5 - i3; i6 < length2; i6++) {
                    mk1Var.a(i5, 2);
                    char charAt = str.charAt(i6);
                    byte[] bArr2 = mab.b;
                    if (charAt < bArr2.length) {
                        byte b = bArr2[charAt];
                        if (b == 0) {
                            i = i5 + 1;
                            mk1Var.b[i5] = charAt;
                        } else {
                            if (b == 1) {
                                String str2 = mab.a[charAt];
                                str2.getClass();
                                mk1Var.a(i5, str2.length());
                                str2.getChars(0, str2.length(), mk1Var.b, i5);
                                int length3 = str2.length() + i5;
                                mk1Var.c = length3;
                                i5 = length3;
                            } else {
                                char[] cArr2 = mk1Var.b;
                                cArr2[i5] = '\\';
                                cArr2[i5 + 1] = (char) b;
                                i5 += 2;
                                mk1Var.c = i5;
                            }
                        }
                    } else {
                        i = i5 + 1;
                        mk1Var.b[i5] = charAt;
                    }
                    i5 = i;
                }
                mk1Var.a(i5, 1);
                mk1Var.b[i5] = '\"';
                mk1Var.c = i5 + 1;
                return;
            }
            i5++;
        }
        cArr[i4] = '\"';
        mk1Var.c = i4 + 1;
    }

    @Override // to6
    public final boolean w() {
        return true;
    }

    @Override // v05
    public final synchronized void x(x05 x05Var, long j) {
        if (this.b) {
            ((yy6) this.c).x(x05Var, j);
        }
    }

    @Override // u05
    public final void y(x05 x05Var) {
        if (this.b) {
            ((yy6) this.c).y(x05Var);
        }
    }

    @Override // d96
    public final void z(int i, int i2) {
        this.b = true;
        ((d89) this.c).p(i, i2);
    }

    public /* synthetic */ n41(Object obj, byte b) {
        this.a = b;
        this.c = obj;
        this.b = true;
    }

    public /* synthetic */ n41(Object obj, byte b, boolean z) {
        this.a = b;
        this.c = obj;
    }

    public /* synthetic */ n41(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public n41() {
        this.a = (byte) 7;
        this.c = new SparseBooleanArray();
    }

    public final void A() {
    }

    public final void B() {
    }

    public n41(Context context) {
        this.a = (byte) 5;
        this.c = context.getApplicationContext();
        this.b = true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n41(qh7 qh7Var, boolean z) {
        this((Object) qh7Var, (byte) 15, false);
        this.a = (byte) 15;
        this.b = z;
    }

    @Override // ynf
    public final void onSeekFinished(cl clVar) {
    }

    @Override // ynf
    public final void onSeekStarted(cl clVar) {
    }

    public n41(lhg lhgVar, abb abbVar) {
        this.a = (byte) 9;
        this.b = false;
        this.c = abbVar;
    }

    public n41(q05 q05Var, sc3 sc3Var, w05 w05Var, pmf pmfVar) {
        this.a = (byte) 8;
        this.c = new yy6(q05Var, sc3Var, w05Var, pmfVar);
    }

    public n41(ku1 ku1Var, boolean z) {
        this.a = (byte) 16;
        this.c = ku1Var;
        this.b = z;
    }

    public /* synthetic */ n41(byte b) {
        this.a = b;
    }

    @Override // ynf
    public final void onRenderedFirstFrame(cl clVar) {
        long j = clVar.e;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (j == photoViewer.l8) {
            photoViewer.k8 = j;
            photoViewer.l8 = -1L;
            photoViewer.o();
        }
        if (photoViewer.I2 != null) {
            aof aofVar = photoViewer.J2;
            if (aofVar == null || !aofVar.b0) {
                pm.i3(new oe8(this, (byte) 2), 64L);
            }
        }
    }
}
