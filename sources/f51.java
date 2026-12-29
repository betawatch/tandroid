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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class f51 implements tm7, ue6, l55, k55, v08, wu6, wff, wa9, hoe {
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;

    public f51(boolean z, boolean z2, boolean z3) {
        this.a = (byte) 11;
        this.b = z || z2 || z3;
    }

    @Override // k55
    public final void C() {
        if (this.b) {
            ((d57) this.c).C();
        }
    }

    @Override // k55
    public final synchronized void F0() {
        if (this.b) {
            ((d57) this.c).F0();
        }
    }

    @Override // v08
    public final void G0(Object obj) {
        this.b = true;
        SignInHubActivity signInHubActivity = (SignInHubActivity) ((q8b) this.c).b;
        signInHubActivity.setResult(signInHubActivity.V, signInHubActivity.W);
        signInHubActivity.finish();
    }

    @Override // k55
    public final void I(n55 n55Var) {
        if (this.b) {
            ((d57) this.c).I(n55Var);
        }
    }

    @Override // wu6
    public final boolean N0() {
        return true;
    }

    @Override // ue6
    public final void O0(int i, int i2) {
        ((gh9) this.c).n(i, i2, null);
    }

    @Override // ue6
    public final void Z(int i, int i2) {
        this.b = true;
        ((gh9) this.c).p(i, i2);
    }

    @Override // hoe
    public final boolean a() {
        return this.b;
    }

    @Override // wa9
    public final void b(va9 va9Var, int i) {
        StringBuilder sb = (StringBuilder) this.c;
        if (this.b) {
            this.b = false;
        } else {
            sb.append(", ");
        }
        sb.append(i);
    }

    public final void c(int i) {
        wyh.q(!this.b);
        ((SparseBooleanArray) this.c).append(i, true);
    }

    @Override // wu6
    public final MediaCodecInfo d(int i) {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr[i];
    }

    public final void e(dp4 dp4Var) {
        for (int i = 0; i < dp4Var.a.size(); i++) {
            c(dp4Var.a(i));
        }
    }

    @Override // ue6
    public final void f(int i, int i2) {
        this.b = true;
        ((gh9) this.c).j(i, i2);
    }

    public final void g(int... iArr) {
        for (int i : iArr) {
            c(i);
        }
    }

    public final dp4 h() {
        wyh.q(!this.b);
        this.b = true;
        return new dp4((SparseBooleanArray) this.c);
    }

    public final void i() {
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

    public final boolean j() {
        return this.b;
    }

    public final boolean k(int i, CharSequence charSequence) {
        if (charSequence == null || i < 0 || charSequence.length() - i < 0) {
            s98.d();
            return false;
        }
        if (((lo7) this.c) == null) {
            return j();
        }
        char c = 2;
        for (int i2 = 0; i2 < i && c == 2; i2++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i2));
            f51 f51Var = bje.a;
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
            return j();
        }
        return false;
    }

    public final void l() {
        this.b = false;
    }

    @Override // l55
    public final synchronized void l1(n55 n55Var, long j) {
        if (this.b) {
            ((d57) this.c).l1(n55Var, j);
        }
    }

    public final void m(char c) {
        ml1 ml1Var = (ml1) this.c;
        ml1Var.a(ml1Var.c, 1);
        char[] cArr = ml1Var.b;
        int i = ml1Var.c;
        ml1Var.c = i + 1;
        cArr[i] = c;
    }

    @Override // wu6
    public final boolean m0(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    @Override // tm7
    public final void n(boolean z) {
        boolean z2 = this.b;
        yv1 yv1Var = ((xr1) this.c).b;
        if (!z || (yv1Var.f == null && !z2)) {
            yv1Var.Sa(yv1Var.w4, z);
            return;
        }
        cn7 messagesStorage = yv1Var.getMessagesStorage();
        messagesStorage.a.b(new bm7(messagesStorage, yv1Var.q6, new wr1(this, z2, (byte) 1), (byte) 0));
    }

    public final void o(String str) {
        int i;
        str.getClass();
        ml1 ml1Var = (ml1) this.c;
        ml1Var.a(ml1Var.c, str.length() + 2);
        char[] cArr = ml1Var.b;
        int i2 = ml1Var.c;
        int i3 = i2 + 1;
        cArr[i2] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i3);
        int i4 = length + i3;
        int i5 = i3;
        while (i5 < i4) {
            char c = cArr[i5];
            byte[] bArr = enb.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i6 = i5 - i3; i6 < length2; i6++) {
                    ml1Var.a(i5, 2);
                    char charAt = str.charAt(i6);
                    byte[] bArr2 = enb.b;
                    if (charAt < bArr2.length) {
                        byte b = bArr2[charAt];
                        if (b == 0) {
                            i = i5 + 1;
                            ml1Var.b[i5] = charAt;
                        } else {
                            if (b == 1) {
                                String str2 = enb.a[charAt];
                                str2.getClass();
                                ml1Var.a(i5, str2.length());
                                str2.getChars(0, str2.length(), ml1Var.b, i5);
                                int length3 = str2.length() + i5;
                                ml1Var.c = length3;
                                i5 = length3;
                            } else {
                                char[] cArr2 = ml1Var.b;
                                cArr2[i5] = '\\';
                                cArr2[i5 + 1] = (char) b;
                                i5 += 2;
                                ml1Var.c = i5;
                            }
                        }
                    } else {
                        i = i5 + 1;
                        ml1Var.b[i5] = charAt;
                    }
                    i5 = i;
                }
                ml1Var.a(i5, 1);
                ml1Var.b[i5] = '\"';
                ml1Var.c = i5 + 1;
                return;
            }
            i5++;
        }
        cArr[i4] = '\"';
        ml1Var.c = i4 + 1;
    }

    @Override // wu6
    public final int o0() {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr.length;
    }

    @Override // wff
    public final void onError(yff yffVar, Exception exc) {
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.J2 == yffVar) {
            ug4.g(exc, true);
            if (photoViewer.s0.y(10)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer.z2, photoViewer.H);
                String M0 = fj6.M0(R.string.AppName, "AppName");
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.M0(2131752505, null);
                alertDialog$Builder.j(fj6.M0(2131747349, "Open"), new c18(this, (byte) 14));
                alertDialog$Builder.g(fj6.M0(2131752532, "Cancel"), null);
                photoViewer.c2(alertDialog$Builder);
            }
        }
    }

    @Override // wff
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
            yff yffVar = photoViewer.J2;
            if (yffVar == null || !yffVar.b0) {
                nm.i3(new dm8(this, b), 64L);
            }
        }
    }

    @Override // wff
    public final void onStateChanged(boolean z, int i) {
        yff yffVar;
        int i2;
        ydf ydfVar;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        yff yffVar2 = photoViewer.J2;
        if (yffVar2 != null) {
            yffVar2.s0(sp.w() || photoViewer.r);
        }
        if (this.b && (yffVar = photoViewer.J2) != null && yffVar.U() != -9223372036854775807L) {
            this.b = false;
            if (photoViewer.a7.isEmpty() && photoViewer.g7.isEmpty() && photoViewer.c7.isEmpty() && !photoViewer.j7.isEmpty() && (i2 = photoViewer.S4) >= 0 && i2 < photoViewer.j7.size()) {
                Object obj = photoViewer.j7.get(photoViewer.S4);
                if (obj instanceof bw6) {
                    bw6 bw6Var = (bw6) obj;
                    if (bw6Var.b && (ydfVar = bw6Var.s) != null) {
                        photoViewer.J2.o0((long) (ydfVar.d * r2.U()));
                        nl8 nl8Var = photoViewer.g8;
                        if (nl8Var != null) {
                            nl8Var.setProgress(bw6Var.s.d);
                        }
                    }
                }
            }
        }
        photoViewer.O2(i, z);
    }

    @Override // wff
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // wff
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        nm.h3(new dm8(this, (byte) 0));
    }

    @Override // wff
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.C2 != null) {
            float f2 = i * f;
            int i4 = (int) f2;
            photoViewer.Y = i4;
            float f3 = i2;
            photoViewer.Z = (int) (f * f3);
            photoViewer.J0();
            fm8 fm8Var = photoViewer.C2;
            float f4 = i2 == 0 ? 1.0f : f2 / f3;
            byte b = 0;
            fm8Var.a(f4, 0);
            if (photoViewer.F2 instanceof udf) {
                ((udf) photoViewer.F2).setHDRInfo(photoViewer.J2.V(null));
                udf udfVar = (udf) photoViewer.F2;
                udfVar.d = i4;
                udfVar.e = i2;
                mk4 mk4Var = udfVar.b;
                if (mk4Var != null) {
                    mk4Var.postRunnable(new jk4(mk4Var, i4, i2, b));
                }
                if (photoViewer.g2 == 1) {
                    photoViewer.J1();
                }
            }
            photoViewer.L3 = true;
        }
    }

    @Override // hoe
    public final boolean p() {
        return true;
    }

    @Override // l55
    public final synchronized void s() {
        if (this.b) {
            ((d57) this.c).s();
        }
    }

    @Override // hoe
    public final void t(boolean z) {
        boolean z2 = !this.b;
        this.b = z2;
        wv1 wv1Var = ((yv1) this.c).Na;
        wv1Var.s(wv1Var.f, wv1Var.g, z, Boolean.valueOf(z2), false);
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                return ((q8b) this.c).toString();
            default:
                return super.toString();
        }
    }

    public final void u(puh puhVar) {
        if (this.b) {
            xmg.h("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((g4f) this.c).a(rb0.a(puhVar), new cze((byte) 10));
        } catch (Throwable unused) {
            xmg.h("BillingLogger", "logging failed.");
        }
    }

    @Override // wu6
    public final boolean v(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    @Override // ue6
    public final void z0(int i, int i2) {
        this.b = true;
        ((gh9) this.c).q(i, i2);
    }

    public /* synthetic */ f51(Object obj, byte b) {
        this.a = b;
        this.c = obj;
        this.b = true;
    }

    public /* synthetic */ f51(Object obj, byte b, boolean z) {
        this.a = b;
        this.c = obj;
    }

    public /* synthetic */ f51(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public final void q() {
    }

    public final void r() {
    }

    public f51() {
        this.a = (byte) 7;
        this.c = new SparseBooleanArray();
    }

    public f51(Context context) {
        this.a = (byte) 5;
        this.c = context.getApplicationContext();
        this.b = true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f51(lo7 lo7Var, boolean z) {
        this((Object) lo7Var, (byte) 15, false);
        this.a = (byte) 15;
        this.b = z;
    }

    @Override // wff
    public final void onSeekFinished(al alVar) {
    }

    @Override // wff
    public final void onSeekStarted(al alVar) {
    }

    public f51(bag bagVar, q8b q8bVar) {
        this.a = (byte) 9;
        this.b = false;
        this.c = q8bVar;
    }

    public f51(g55 g55Var, nf3 nf3Var, m55 m55Var, mef mefVar) {
        this.a = (byte) 8;
        this.c = new d57(g55Var, nf3Var, m55Var, mefVar);
    }

    public f51(yv1 yv1Var, boolean z) {
        this.a = (byte) 16;
        this.c = yv1Var;
        this.b = z;
    }

    public /* synthetic */ f51(byte b) {
        this.a = b;
    }

    @Override // wff
    public final void onRenderedFirstFrame(al alVar) {
        long j = alVar.e;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (j == photoViewer.l8) {
            photoViewer.k8 = j;
            photoViewer.l8 = -1L;
            photoViewer.o();
        }
        if (photoViewer.I2 != null) {
            yff yffVar = photoViewer.J2;
            if (yffVar == null || !yffVar.b0) {
                nm.i3(new dm8(this, (byte) 2), 64L);
            }
        }
    }
}
