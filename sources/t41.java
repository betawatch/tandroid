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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class t41 implements ni7, gb6, r25, q25, ow7, zq6, znf, p59, gxe {
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;

    public t41(boolean z, boolean z2, boolean z3) {
        this.a = (byte) 11;
        this.b = z || z2 || z3;
    }

    @Override // q25
    public final void C() {
        if (this.b) {
            ((f17) this.c).C();
        }
    }

    @Override // gb6
    public final void C1(int i, int i2) {
        ((vb9) this.c).n(i, i2, null);
    }

    @Override // q25
    public final void E(t25 t25Var) {
        if (this.b) {
            ((f17) this.c).E(t25Var);
        }
    }

    @Override // r25
    public final synchronized void F(t25 t25Var, long j) {
        if (this.b) {
            ((f17) this.c).F(t25Var, j);
        }
    }

    @Override // gb6
    public final void J0(int i, int i2) {
        this.b = true;
        ((vb9) this.c).q(i, i2);
    }

    @Override // zq6
    public final boolean Y1() {
        return true;
    }

    @Override // gxe
    public final boolean a() {
        return this.b;
    }

    @Override // zq6
    public final boolean a0(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    @Override // p59
    public final void b(o59 o59Var, int i) {
        StringBuilder sb = (StringBuilder) this.c;
        if (this.b) {
            this.b = false;
        } else {
            sb.append(", ");
        }
        sb.append(i);
    }

    public final void c(int i) {
        a7i.q(!this.b);
        ((SparseBooleanArray) this.c).append(i, true);
    }

    @Override // zq6
    public final MediaCodecInfo d(int i) {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr[i];
    }

    public final void e(rm4 rm4Var) {
        for (int i = 0; i < rm4Var.a.size(); i++) {
            c(rm4Var.a(i));
        }
    }

    public final void f(int... iArr) {
        for (int i : iArr) {
            c(i);
        }
    }

    public final rm4 g() {
        a7i.q(!this.b);
        this.b = true;
        return new rm4((SparseBooleanArray) this.c);
    }

    @Override // gb6
    public final void g0(int i, int i2) {
        this.b = true;
        ((vb9) this.c).p(i, i2);
    }

    @Override // gxe
    public final boolean h() {
        return true;
    }

    @Override // gxe
    public final void i(boolean z) {
        boolean z2 = !this.b;
        this.b = z2;
        uu1 uu1Var = ((wu1) this.c).Na;
        uu1Var.s(uu1Var.f, uu1Var.g, z, Boolean.valueOf(z2), false);
    }

    public final void j() {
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

    @Override // r25
    public final synchronized void k() {
        if (this.b) {
            ((f17) this.c).k();
        }
    }

    public final boolean l() {
        return this.b;
    }

    public final boolean m(int i, CharSequence charSequence) {
        if (charSequence == null || i < 0 || charSequence.length() - i < 0) {
            h58.d();
            return false;
        }
        if (((fk7) this.c) == null) {
            return l();
        }
        char c = 2;
        for (int i2 = 0; i2 < i && c == 2; i2++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i2));
            t41 t41Var = dse.a;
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
            return l();
        }
        return false;
    }

    public final void n() {
        this.b = false;
    }

    public final void o(char c) {
        tk1 tk1Var = (tk1) this.c;
        tk1Var.a(tk1Var.c, 1);
        char[] cArr = tk1Var.b;
        int i = tk1Var.c;
        tk1Var.c = i + 1;
        cArr[i] = c;
    }

    @Override // znf
    public final void onError(bof bofVar, Exception exc) {
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.J2 == bofVar) {
            qe4.g(exc, true);
            if (photoViewer.s0.y(10)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer.z2, photoViewer.H);
                String M0 = rf6.M0(R.string.AppName, "AppName");
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131752505, null);
                alertDialog$Builder.j(rf6.M0(2131747349, "Open"), new kv7(this, (byte) 16));
                alertDialog$Builder.g(rf6.M0(2131752532, "Cancel"), null);
                photoViewer.c2(alertDialog$Builder);
            }
        }
    }

    @Override // znf
    public final void onRenderedFirstFrame() {
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        byte b = 1;
        if (!photoViewer.K3) {
            photoViewer.K3 = true;
            photoViewer.i0.invalidate();
        }
        if (!photoViewer.H2) {
            photoViewer.C0();
            photoViewer.r(false);
        }
        if (photoViewer.I2 != null) {
            bof bofVar = photoViewer.J2;
            if (bofVar == null || !bofVar.b0) {
                pm.i3(new ih8(this, b), 64L);
            }
        }
    }

    @Override // znf
    public final void onStateChanged(boolean z, int i) {
        bof bofVar;
        int i2;
        bmf bmfVar;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        bof bofVar2 = photoViewer.J2;
        if (bofVar2 != null) {
            bofVar2.s0(up.x() || photoViewer.r);
        }
        if (this.b && (bofVar = photoViewer.J2) != null && bofVar.U() != -9223372036854775807L) {
            this.b = false;
            if (photoViewer.a7.isEmpty() && photoViewer.g7.isEmpty() && photoViewer.c7.isEmpty() && !photoViewer.j7.isEmpty() && (i2 = photoViewer.S4) >= 0 && i2 < photoViewer.j7.size()) {
                Object obj = photoViewer.j7.get(photoViewer.S4);
                if (obj instanceof ds6) {
                    ds6 ds6Var = (ds6) obj;
                    if (ds6Var.b && (bmfVar = ds6Var.s) != null) {
                        photoViewer.J2.o0((long) (bmfVar.d * r2.U()));
                        sg8 sg8Var = photoViewer.g8;
                        if (sg8Var != null) {
                            sg8Var.setProgress(ds6Var.s.d);
                        }
                    }
                }
            }
        }
        photoViewer.O2(i, z);
    }

    @Override // znf
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // znf
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        pm.h3(new ih8(this, (byte) 0));
    }

    @Override // znf
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.C2 != null) {
            float f2 = i * f;
            int i4 = (int) f2;
            photoViewer.Y = i4;
            float f3 = i2;
            photoViewer.Z = (int) (f * f3);
            photoViewer.I0();
            kh8 kh8Var = photoViewer.C2;
            float f4 = i2 == 0 ? 1.0f : f2 / f3;
            byte b = 0;
            kh8Var.a(f4, 0);
            if (photoViewer.F2 instanceof xlf) {
                ((xlf) photoViewer.F2).setHDRInfo(photoViewer.J2.V(null));
                xlf xlfVar = (xlf) photoViewer.F2;
                xlfVar.d = i4;
                xlfVar.e = i2;
                ci4 ci4Var = xlfVar.b;
                if (ci4Var != null) {
                    ci4Var.postRunnable(new zh4(ci4Var, i4, i2, b));
                }
                if (photoViewer.g2 == 1) {
                    photoViewer.J1();
                }
            }
            photoViewer.L3 = true;
        }
    }

    public final void p(String str) {
        int i;
        str.getClass();
        tk1 tk1Var = (tk1) this.c;
        tk1Var.a(tk1Var.c, str.length() + 2);
        char[] cArr = tk1Var.b;
        int i2 = tk1Var.c;
        int i3 = i2 + 1;
        cArr[i2] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i3);
        int i4 = length + i3;
        int i5 = i3;
        while (i5 < i4) {
            char c = cArr[i5];
            byte[] bArr = vfb.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i6 = i5 - i3; i6 < length2; i6++) {
                    tk1Var.a(i5, 2);
                    char charAt = str.charAt(i6);
                    byte[] bArr2 = vfb.b;
                    if (charAt < bArr2.length) {
                        byte b = bArr2[charAt];
                        if (b == 0) {
                            i = i5 + 1;
                            tk1Var.b[i5] = charAt;
                        } else {
                            if (b == 1) {
                                String str2 = vfb.a[charAt];
                                str2.getClass();
                                tk1Var.a(i5, str2.length());
                                str2.getChars(0, str2.length(), tk1Var.b, i5);
                                int length3 = str2.length() + i5;
                                tk1Var.c = length3;
                                i5 = length3;
                            } else {
                                char[] cArr2 = tk1Var.b;
                                cArr2[i5] = '\\';
                                cArr2[i5 + 1] = (char) b;
                                i5 += 2;
                                tk1Var.c = i5;
                            }
                        }
                    } else {
                        i = i5 + 1;
                        tk1Var.b[i5] = charAt;
                    }
                    i5 = i;
                }
                tk1Var.a(i5, 1);
                tk1Var.b[i5] = '\"';
                tk1Var.c = i5 + 1;
                return;
            }
            i5++;
        }
        cArr[i4] = '\"';
        tk1Var.c = i4 + 1;
    }

    @Override // ni7
    public final void s(boolean z) {
        boolean z2 = this.b;
        wu1 wu1Var = ((dr1) this.c).b;
        if (!z || (wu1Var.f == null && !z2)) {
            wu1Var.Sa(wu1Var.w4, z);
            return;
        }
        wi7 messagesStorage = wu1Var.getMessagesStorage();
        messagesStorage.a.b(new xh7(messagesStorage, wu1Var.q6, new cr1(this, z2, (byte) 1), (byte) 0));
    }

    public final void t(d2i d2iVar) {
        if (this.b) {
            mug.h("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((ncf) this.c).a(mb0.a(d2iVar), new v8f((byte) 8));
        } catch (Throwable unused) {
            mug.h("BillingLogger", "logging failed.");
        }
    }

    @Override // q25
    public final synchronized void t0() {
        if (this.b) {
            ((f17) this.c).t0();
        }
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                return ((ina) this.c).toString();
            default:
                return super.toString();
        }
    }

    @Override // ow7
    public final void x0(Object obj) {
        this.b = true;
        SignInHubActivity signInHubActivity = (SignInHubActivity) ((ina) this.c).b;
        signInHubActivity.setResult(signInHubActivity.V, signInHubActivity.W);
        signInHubActivity.finish();
    }

    @Override // zq6
    public final boolean x1(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    @Override // gb6
    public final void z(int i, int i2) {
        this.b = true;
        ((vb9) this.c).j(i, i2);
    }

    @Override // zq6
    public final int z1() {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr.length;
    }

    public /* synthetic */ t41(Object obj, byte b) {
        this.a = b;
        this.c = obj;
        this.b = true;
    }

    public /* synthetic */ t41(Object obj, byte b, boolean z) {
        this.a = b;
        this.c = obj;
    }

    public /* synthetic */ t41(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public final void q() {
    }

    public final void r() {
    }

    public t41() {
        this.a = (byte) 7;
        this.c = new SparseBooleanArray();
    }

    public t41(Context context) {
        this.a = (byte) 5;
        this.c = context.getApplicationContext();
        this.b = true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t41(fk7 fk7Var, boolean z) {
        this((Object) fk7Var, (byte) 15, false);
        this.a = (byte) 15;
        this.b = z;
    }

    @Override // znf
    public final void onSeekFinished(cl clVar) {
    }

    @Override // znf
    public final void onSeekStarted(cl clVar) {
    }

    public t41(qhg qhgVar, ina inaVar) {
        this.a = (byte) 9;
        this.b = false;
        this.c = inaVar;
    }

    public t41(m25 m25Var, wd3 wd3Var, s25 s25Var, pmf pmfVar) {
        this.a = (byte) 8;
        this.c = new f17(m25Var, wd3Var, s25Var, pmfVar);
    }

    public t41(wu1 wu1Var, boolean z) {
        this.a = (byte) 16;
        this.c = wu1Var;
        this.b = z;
    }

    public /* synthetic */ t41(byte b) {
        this.a = b;
    }

    @Override // znf
    public final void onRenderedFirstFrame(cl clVar) {
        long j = clVar.e;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (j == photoViewer.l8) {
            photoViewer.k8 = j;
            photoViewer.l8 = -1L;
            photoViewer.o();
        }
        if (photoViewer.I2 != null) {
            bof bofVar = photoViewer.J2;
            if (bofVar == null || !bofVar.b0) {
                pm.i3(new ih8(this, (byte) 2), 64L);
            }
        }
    }
}
