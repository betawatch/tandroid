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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class g61 implements tk6, l95, k95, i68, zz6, ake, dh9 {
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;

    public g61(boolean z, boolean z2, boolean z3) {
        this.a = (byte) 10;
        this.b = z || z2 || z3;
    }

    @Override // k95
    public final void C() {
        if (this.b) {
            ((fa7) this.c).C();
        }
    }

    @Override // tk6
    public final void F0(int i, int i2) {
        this.b = true;
        ((un9) this.c).q(i, i2);
    }

    @Override // l95
    public final synchronized void G0(n95 n95Var, long j) {
        if (this.b) {
            ((fa7) this.c).G0(n95Var, j);
        }
    }

    @Override // k95
    public final void M(n95 n95Var) {
        if (this.b) {
            ((fa7) this.c).M(n95Var);
        }
    }

    @Override // k95
    public final synchronized void M0() {
        if (this.b) {
            ((fa7) this.c).M0();
        }
    }

    @Override // i68
    public final void U0(Object obj) {
        this.b = true;
        SignInHubActivity signInHubActivity = (SignInHubActivity) ((hde) this.c).b;
        signInHubActivity.setResult(signInHubActivity.V, signInHubActivity.W);
        signInHubActivity.finish();
    }

    @Override // dh9
    public final void a(ch9 ch9Var, int i) {
        StringBuilder sb = (StringBuilder) this.c;
        if (this.b) {
            this.b = false;
        } else {
            sb.append(", ");
        }
        sb.append(i);
    }

    public final void b(int i) {
        v2h.q(!this.b);
        ((SparseBooleanArray) this.c).append(i, true);
    }

    @Override // zz6
    public final boolean b1() {
        return true;
    }

    public final void c(zs4 zs4Var) {
        for (int i = 0; i < zs4Var.a.size(); i++) {
            b(zs4Var.a(i));
        }
    }

    public final void d(int... iArr) {
        for (int i : iArr) {
            b(i);
        }
    }

    @Override // zz6
    public final MediaCodecInfo e(int i) {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr[i];
    }

    public final zs4 f() {
        v2h.q(!this.b);
        this.b = true;
        return new zs4((SparseBooleanArray) this.c);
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

    @Override // tk6
    public final void g0(int i, int i2) {
        this.b = true;
        ((un9) this.c).p(i, i2);
    }

    @Override // l95
    public final synchronized void h() {
        if (this.b) {
            ((fa7) this.c).h();
        }
    }

    public final boolean i() {
        return this.b;
    }

    @Override // zz6
    public final boolean i0(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    public final boolean j(int i, CharSequence charSequence) {
        if (charSequence == null || i < 0 || charSequence.length() - i < 0) {
            le8.d();
            return false;
        }
        if (((vt7) this.c) == null) {
            return i();
        }
        char c = 2;
        for (int i2 = 0; i2 < i && c == 2; i2++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i2));
            g61 g61Var = knd.a;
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
            return i();
        }
        return false;
    }

    public final void k() {
        this.b = false;
    }

    public final void l(char c) {
        vm1 vm1Var = (vm1) this.c;
        vm1Var.a(vm1Var.c, 1);
        char[] cArr = vm1Var.b;
        int i = vm1Var.c;
        vm1Var.c = i + 1;
        cArr[i] = c;
    }

    public final void m(String str) {
        int i;
        str.getClass();
        vm1 vm1Var = (vm1) this.c;
        vm1Var.a(vm1Var.c, str.length() + 2);
        char[] cArr = vm1Var.b;
        int i2 = vm1Var.c;
        int i3 = i2 + 1;
        cArr[i2] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i3);
        int i4 = length + i3;
        int i5 = i3;
        while (i5 < i4) {
            char c = cArr[i5];
            byte[] bArr = uvb.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i6 = i5 - i3; i6 < length2; i6++) {
                    vm1Var.a(i5, 2);
                    char charAt = str.charAt(i6);
                    byte[] bArr2 = uvb.b;
                    if (charAt < bArr2.length) {
                        byte b = bArr2[charAt];
                        if (b == 0) {
                            i = i5 + 1;
                            vm1Var.b[i5] = charAt;
                        } else {
                            if (b == 1) {
                                String str2 = uvb.a[charAt];
                                str2.getClass();
                                vm1Var.a(i5, str2.length());
                                str2.getChars(0, str2.length(), vm1Var.b, i5);
                                int length3 = str2.length() + i5;
                                vm1Var.c = length3;
                                i5 = length3;
                            } else {
                                char[] cArr2 = vm1Var.b;
                                cArr2[i5] = '\\';
                                cArr2[i5 + 1] = (char) b;
                                i5 += 2;
                                vm1Var.c = i5;
                            }
                        }
                    } else {
                        i = i5 + 1;
                        vm1Var.b[i5] = charAt;
                    }
                    i5 = i;
                }
                vm1Var.a(i5, 1);
                vm1Var.b[i5] = '\"';
                vm1Var.c = i5 + 1;
                return;
            }
            i5++;
        }
        cArr[i4] = '\"';
        vm1Var.c = i4 + 1;
    }

    @Override // tk6
    public final void n1(int i, int i2) {
        ((un9) this.c).n(i, i2, null);
    }

    @Override // ake
    public final void onError(cke ckeVar, Exception exc) {
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.J2 == ckeVar) {
            lk4.g(exc, true);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = photoViewer.s0.b;
            if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                byte b = 10;
                View findViewWithTag = actionBarPopupWindow$ActionBarPopupWindowLayout.findViewWithTag(10);
                if (findViewWithTag == null || findViewWithTag.getVisibility() != 0) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer.z2, photoViewer.H);
                String M0 = oo6.M0(R.string.AppName, "AppName");
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = oo6.M0(2131752505, null);
                alertDialog$Builder.j(oo6.M0(2131747382, "Open"), new yb8(this, b));
                alertDialog$Builder.g(oo6.M0(2131752532, "Cancel"), null);
                photoViewer.c2(alertDialog$Builder);
            }
        }
    }

    @Override // ake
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
            cke ckeVar = photoViewer.J2;
            if (ckeVar == null || !ckeVar.b0) {
                an.i3(new vr8(this, b), 64L);
            }
        }
    }

    @Override // ake
    public final void onStateChanged(boolean z, int i) {
        cke ckeVar;
        int i2;
        die dieVar;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        cke ckeVar2 = photoViewer.J2;
        if (ckeVar2 != null) {
            ckeVar2.s0(fq.w() || photoViewer.r);
        }
        if (this.b && (ckeVar = photoViewer.J2) != null && ckeVar.U() != -9223372036854775807L) {
            this.b = false;
            if (photoViewer.a7.isEmpty() && photoViewer.g7.isEmpty() && photoViewer.c7.isEmpty() && !photoViewer.j7.isEmpty() && (i2 = photoViewer.S4) >= 0 && i2 < photoViewer.j7.size()) {
                Object obj = photoViewer.j7.get(photoViewer.S4);
                if (obj instanceof f17) {
                    f17 f17Var = (f17) obj;
                    if (f17Var.b && (dieVar = f17Var.s) != null) {
                        photoViewer.J2.o0((long) (dieVar.d * r2.U()));
                        er8 er8Var = photoViewer.c8;
                        if (er8Var != null) {
                            er8Var.setProgress(f17Var.s.d);
                        }
                    }
                }
            }
        }
        photoViewer.N2(i, z);
    }

    @Override // ake
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // ake
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        an.h3(new vr8(this, (byte) 0));
    }

    @Override // ake
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.C2 != null) {
            float f2 = i * f;
            int i4 = (int) f2;
            photoViewer.Y = i4;
            float f3 = i2;
            photoViewer.Z = (int) (f * f3);
            photoViewer.J0();
            xr8 xr8Var = photoViewer.C2;
            float f4 = i2 == 0 ? 1.0f : f2 / f3;
            byte b = 0;
            xr8Var.a(f4, 0);
            if (photoViewer.F2 instanceof zhe) {
                ((zhe) photoViewer.F2).setHDRInfo(photoViewer.J2.V(null));
                zhe zheVar = (zhe) photoViewer.F2;
                zheVar.d = i4;
                zheVar.e = i2;
                co4 co4Var = zheVar.b;
                if (co4Var != null) {
                    co4Var.postRunnable(new zn4(co4Var, i4, i2, b));
                }
                if (photoViewer.g2 == 1) {
                    photoViewer.J1();
                }
            }
            photoViewer.L3 = true;
        }
    }

    public final void p(zyg zygVar) {
        if (this.b) {
            grf.h("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((f8e) this.c).a(hc0.a(zygVar), new mvd((byte) 8));
        } catch (Throwable unused) {
            grf.h("BillingLogger", "logging failed.");
        }
    }

    @Override // zz6
    public final int r0() {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr.length;
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                return ((hde) this.c).toString();
            default:
                return super.toString();
        }
    }

    @Override // zz6
    public final boolean v(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    @Override // tk6
    public final void y(int i, int i2) {
        this.b = true;
        ((un9) this.c).j(i, i2);
    }

    public /* synthetic */ g61(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
    }

    public /* synthetic */ g61(Object obj, byte b) {
        this.a = b;
        this.c = obj;
        this.b = true;
    }

    public g61() {
        this.a = (byte) 6;
        this.c = new SparseBooleanArray();
    }

    public final void n() {
    }

    public final void o() {
    }

    public g61(Context context) {
        this.a = (byte) 4;
        this.c = context.getApplicationContext();
        this.b = true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g61(vt7 vt7Var, boolean z) {
        this((byte) 13, (Object) vt7Var, false);
        this.a = (byte) 13;
        this.b = z;
    }

    @Override // ake
    public final void onSeekFinished(nl nlVar) {
    }

    @Override // ake
    public final void onSeekStarted(nl nlVar) {
    }

    public g61(jw6 jw6Var, boolean z) {
        this.a = (byte) 9;
        this.c = jw6Var;
        this.b = z;
    }

    public g61(kef kefVar, hde hdeVar) {
        this.a = (byte) 8;
        this.b = false;
        this.c = hdeVar;
    }

    public g61(g95 g95Var, gi3 gi3Var, m95 m95Var, qie qieVar) {
        this.a = (byte) 7;
        this.c = new fa7(g95Var, gi3Var, m95Var, qieVar);
    }

    public /* synthetic */ g61(byte b) {
        this.a = b;
    }

    @Override // ake
    public final void onRenderedFirstFrame(nl nlVar) {
        long j = nlVar.e;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (j == photoViewer.h8) {
            photoViewer.g8 = j;
            photoViewer.h8 = -1L;
            photoViewer.o();
        }
        if (photoViewer.I2 != null) {
            cke ckeVar = photoViewer.J2;
            if (ckeVar == null || !ckeVar.b0) {
                an.i3(new vr8(this, (byte) 2), 64L);
            }
        }
    }
}
