// default package

import android.content.ComponentName;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qj4 implements kd9, gmc, kqc, un5, bo5, x70, sa4, k39, l38, s40, fd1, lb1, vka, p7, rf8, inc, v3d, zmc {
    public final /* synthetic */ byte a;
    public Object b;

    public qj4(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = rs5.p();
                break;
            case 13:
                this.b = new LinkedHashMap(0, 0.75f, true);
                break;
            case 27:
                this.b = new Paint();
                break;
            default:
                this.b = new su4(5, 1.0f, false, (byte) 0);
                break;
        }
    }

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        ((kb6) this.b).h(f);
    }

    @Override // fd1
    public final long B() {
        qib qibVar = ((fib) this.b).a2;
        if (qibVar != null) {
            return qibVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // lb1
    public final boolean C(String str, eb1 eb1Var) {
        return false;
    }

    @Override // v3d
    public final void D(Canvas canvas, j3d j3dVar) {
        Paint paint = (Paint) this.b;
        paint.setColor(j3dVar.j);
        paint.setAlpha(j3dVar.a);
        canvas.drawRect(j3dVar.b, paint);
    }

    @Override // vka
    public final boolean E() {
        ((wc8) this.b).K0();
        return true;
    }

    @Override // fd1
    public final FrameLayout F() {
        return (fib) this.b;
    }

    @Override // fd1
    public final long G() {
        lfb lfbVar = ((fib) this.b).f2;
        if (lfbVar == null) {
            return 0L;
        }
        return (long) (lfbVar.a0 * lfbVar.h0);
    }

    @Override // fd1
    public final long H() {
        lfb lfbVar = ((fib) this.b).f2;
        if (lfbVar == null) {
            return 0L;
        }
        return (long) (lfbVar.Z * lfbVar.h0);
    }

    @Override // s40
    public final void I(tj5 tj5Var) {
        aj2 aj2Var = ((vq6) this.b).b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new k40(aj2Var, tj5Var, (byte) 1));
        }
    }

    @Override // sa4
    public final void J(float f, int i) {
        ((kb6) this.b).h(f);
    }

    @Override // x70
    public final void L() {
        switch (this.a) {
            case 7:
                break;
            default:
                ((ProfileActivity) this.b).presentFragment(new u70());
                dismiss();
                break;
        }
    }

    @Override // fd1
    public final void M(ld1 ld1Var) {
        ((fib) this.b).c0(ld1Var);
    }

    @Override // l38
    public final void N(float f) {
        qi8 qi8Var = (qi8) this.b;
        id8.e(qi8Var.a).k("-1", f);
        qi8Var.e.setBrushSize(f);
    }

    @Override // fd1
    public final void O(long j) {
        t84 t84Var;
        qib qibVar = ((fib) this.b).a2;
        if (qibVar != null) {
            bnc bncVar = qibVar.e;
            if (bncVar == null || ((t84Var = bncVar.d) != null && t84Var.c0())) {
                qibVar.m(j);
            }
        }
    }

    @Override // fd1
    public final void P(j64 j64Var) {
        ((fib) this.b).D0(j64Var);
    }

    public final void Q() {
        ((ks4) this.b).d.R();
    }

    public final byte R() {
        int read = ((h61) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    public final int S() {
        return ((R() & 255) << 24) | ((R() & 255) << 16) | ((R() & 255) << 8) | (R() & 255);
    }

    public final int T() {
        return ((R() & Byte.MAX_VALUE) << 21) | ((R() & Byte.MAX_VALUE) << 14) | ((R() & Byte.MAX_VALUE) << 7) | (R() & Byte.MAX_VALUE);
    }

    @Override // lb1
    public final String V() {
        return null;
    }

    @Override // s40
    public final void W() {
        ((vq6) this.b).u();
    }

    public final void Y(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((h61) this.b).skip(j - j2);
            if (skip <= 0) {
                throw new EOFException();
            }
            j2 += skip;
        }
    }

    @Override // kqc
    public final boolean b() {
        return true;
    }

    @Override // kqc
    public final void c(int i, boolean z) {
        q15 q15Var = (q15) this.b;
        if (q15Var.h2 == i) {
            return;
        }
        q15Var.h2 = i;
        q15Var.Z1.g();
        q15Var.P1.O(true);
    }

    @Override // s40
    public final void d0(Exception exc) {
        qnd.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        aj2 aj2Var = ((vq6) this.b).b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new h40(aj2Var, exc, (byte) 1));
        }
    }

    @Override // x70
    public final void dismiss() {
        switch (this.a) {
            case 7:
                ((ah5) this.b).x.d(true);
                break;
            default:
                ((ProfileActivity) this.b).T0.U(null, null);
                break;
        }
    }

    @Override // s40
    public final void e(int i) {
        rm6 rm6Var;
        vq6 vq6Var = (vq6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (rm6Var = vq6Var.d1) != null) {
            rm6Var.d(i);
        }
        aj2 aj2Var = vq6Var.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new he((Object) aj2Var, i, (byte) 4));
        }
    }

    @Override // kd9
    public final boolean f(float f, float f2, int i, View view) {
        ek4 ek4Var = (ek4) this.b;
        if (view instanceof vla) {
            ek4Var.f(((vla) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof yla) {
            ek4Var.f(((yla) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof qla) {
            ek4Var.f(((qla) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof sy2) {
            ek4Var.f(((sy2) view).getMessageObject(), view, 0);
            return true;
        }
        if (view instanceof mh3) {
            if (!ek4Var.p0.A0()) {
                mh3 mh3Var = (mh3) view;
                if (mh3Var.Z(f)) {
                    ek4Var.j0.C(mh3Var);
                    return true;
                }
            }
            ek4Var.f(((mh3) view).getMessage(), view, 0);
        }
        return true;
    }

    @Override // s40
    public final void f0() {
        ((vq6) this.b).l1 = true;
    }

    @Override // p7
    public final void f2() {
        sf8 sf8Var = (sf8) this.b;
        sf8Var.R.setText(ag6.M0(sf8Var.Z ? 2131745018 : 2131745017, null));
        sf8Var.R.setIcon(sf8Var.Z ? R.drawable.msg_media : R.drawable.msg_list);
    }

    @Override // inc
    public final void g(float f) {
        xi8 xi8Var;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        if (photoViewer.G2 != null || ((xi8Var = photoViewer.g0) != null && xi8Var.y)) {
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

    @Override // l38
    public final float get() {
        qi8 qi8Var = (qi8) this.b;
        u11 currentBrush = qi8Var.e.getCurrentBrush();
        int i = qi8Var.a;
        return currentBrush == null ? id8.e(i).i : id8.e(i).f("-1", currentBrush.c());
    }

    @Override // inc
    public final void h(float f) {
        ji8 ji8Var;
        ji8 ji8Var2;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        xi8 xi8Var = photoViewer.g0;
        if (xi8Var != null && xi8Var.y && (ji8Var2 = photoViewer.s3) != null) {
            int i = photoViewer.q3.h - jnc.S;
            ji8Var2.O = xi8Var;
            if (ji8Var2.a0 != 0) {
                ji8Var2.a0 = 0L;
                ji8Var2.g0 = null;
                ji8Var2.f0 = null;
                ji8Var2.e0 = null;
                ji8Var2.b(-1);
            }
            if (i != 0) {
                ji8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (ji8Var2.n != i2) {
                    ji8Var2.n = i2;
                }
            }
            ji8Var2.E = pl.h0((int) (((long) (xi8Var.getVideoDuration() * f)) / 1000), false, false);
            ji8Var2.F = (int) Math.ceil(ji8Var2.G.measureText(r0));
            ji8Var2.invalidate();
            if (ji8Var2.f != null) {
                Utilities.e.a(ji8Var2.f);
            }
            double videoDuration = (f * xi8Var.getVideoDuration()) / 1000.0d;
            ji8Var2.P = videoDuration;
            String b = xi8Var.b((int) videoDuration);
            if (b != null) {
                ji8Var2.R.e0(b, null, null, null, 0L);
            }
        } else if (photoViewer.G2 != null && (ji8Var = photoViewer.s3) != null) {
            ji8Var.e(photoViewer.S4, f, photoViewer.q3.h - jnc.S);
        }
        ((PhotoViewer) this.b).l2(true);
        ((PhotoViewer) this.b).R2();
    }

    @Override // s40
    public final void i(boolean z) {
        aj2 aj2Var = ((vq6) this.b).b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new mic((byte) 3, aj2Var, z));
        }
    }

    @Override // gmc
    public final void invalidate() {
        ((zo4) this.b).o.invalidate();
    }

    @Override // rf8
    public final void j() {
        ag8 ag8Var = (ag8) this.b;
        ag8Var.a.c0();
        ag8Var.b.c0();
    }

    @Override // kd9
    public final void k() {
        ((ek4) this.b).j0.finish();
    }

    @Override // kd9
    public final void l(float f) {
        ((ek4) this.b).j0.v(f);
    }

    @Override // s40
    public final void m(long j) {
        vq6 vq6Var = (vq6) this.b;
        vq6Var.o1 = true;
        aj2 aj2Var = vq6Var.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new wt((Object) aj2Var, j, (byte) 2));
        }
    }

    @Override // lb1
    public final void m0(sm7 sm7Var) {
        k78 k78Var = (k78) this.b;
        if (!TextUtils.isEmpty(sm7Var.b)) {
            k78Var.Z[0].setText(sm7Var.b);
        }
        if (!TextUtils.isEmpty(sm7Var.d)) {
            k78Var.Z[1].setText(sm7Var.d);
        }
        if (!TextUtils.isEmpty(sm7Var.c)) {
            k78Var.Z[2].setText(sm7Var.c);
        }
        int i = sm7Var.n;
        if (i != 0) {
            if (i == 1) {
                k78Var.x = "male";
                k78Var.Z[4].setText(ag6.M0(2131747182, null));
            } else if (i == 2) {
                k78Var.x = "female";
                k78Var.Z[4].setText(ag6.M0(2131747243, null));
            }
        }
        if (!TextUtils.isEmpty(sm7Var.m)) {
            String str = sm7Var.m;
            k78Var.s = str;
            String str2 = (String) k78Var.Z0.get(str);
            if (str2 != null) {
                k78Var.Z[5].setText(str2);
            }
        }
        if (!TextUtils.isEmpty(sm7Var.l)) {
            String str3 = sm7Var.l;
            k78Var.w = str3;
            String str4 = (String) k78Var.Z0.get(str3);
            if (str4 != null) {
                k78Var.Z[6].setText(str4);
            }
        }
        int i2 = sm7Var.k;
        if (i2 <= 0 || sm7Var.j <= 0 || sm7Var.i <= 0) {
            return;
        }
        k78Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(sm7Var.j), Integer.valueOf(sm7Var.i)));
    }

    @Override // fd1
    public final void n(boolean z) {
        qib qibVar = ((fib) this.b).a2;
        if (qibVar != null) {
            qibVar.x(-8713, z);
        }
    }

    @Override // zmc
    public final void onStateChanged(boolean z, int i) {
        dt8 dt8Var = (dt8) this.b;
        bt8 bt8Var = dt8Var.M;
        pl.r(bt8Var);
        bnc bncVar = dt8Var.E;
        if (bncVar == null || !bncVar.c0()) {
            return;
        }
        pl.e3(bt8Var);
    }

    @Override // zmc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // zmc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((dt8) this.b).h();
    }

    @Override // fd1
    public final FrameLayout p() {
        return ((fib) this.b).G1;
    }

    @Override // fd1
    public final hvb q() {
        return ((fib) this.b).A1;
    }

    @Override // s40
    public final void r(tj5 tj5Var) {
        aj2 aj2Var = ((vq6) this.b).b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new k40(aj2Var, tj5Var, (byte) 0));
        }
    }

    @Override // fd1
    public final ld1 s() {
        fib fibVar = (fib) this.b;
        fibVar.j2 = true;
        return fibVar.g0();
    }

    @Override // rf8
    public final void t(String str) {
        ((ag8) this.b).m0(str);
    }

    @Override // s40
    public final void t0() {
        x84 x84Var = ((vq6) this.b).Y;
        if (x84Var != null) {
            x84Var.a();
        }
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                ikb ikbVar = ikb.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((ia) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            case 17:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override // s40
    public final void u() {
        ((vq6) this.b).n1 = true;
    }

    @Override // fd1
    public final ld1 w() {
        e38 e38Var = ((fib) this.b).L0;
        for (int i = 0; i < e38Var.getChildCount(); i++) {
            if (e38Var.getChildAt(i) instanceof ld1) {
                return (ld1) e38Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // x70
    public final void x(int i, int i2) {
        switch (this.a) {
            case 7:
                ah5 ah5Var = (ah5) this.b;
                ah5Var.X = i;
                pl.X3(ah5Var.b);
                break;
            default:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                RectF rectF = ProfileActivity.a7;
                long a = profileActivity.a();
                profileActivity.getMessagesController().W4(i, a);
                if (profileActivity.w2 != null || profileActivity.v2 != null) {
                    UndoView undoView = profileActivity.M;
                    TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(a));
                    TLRPC.UserFull userFull = profileActivity.w2;
                    undoView.k(a, i2, X1, Integer.valueOf(userFull != null ? userFull.ttl_period : profileActivity.v2.ttl_period), null, null);
                    break;
                }
                break;
        }
    }

    @Override // s40
    public final void y() {
        x84 x84Var = ((vq6) this.b).Y;
        if (x84Var != null) {
            x84Var.a.j0 = true;
        }
    }

    @Override // kqc
    public final boolean z(int i) {
        return false;
    }

    @Override // s40
    public final void z0(long j, int i, long j2) {
        aj2 aj2Var = ((vq6) this.b).b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new j40((Object) aj2Var, i, j, j2, (byte) 0));
        }
    }

    @Override // zmc
    public final void onRenderedFirstFrame() {
    }

    private final void X() {
    }

    @Override // kqc
    public final void K(ArrayList arrayList) {
    }

    @Override // kqc
    public final void U() {
    }

    @Override // kqc
    public final void a(float f) {
    }

    @Override // kqc
    public final void d() {
    }

    @Override // vka
    public final void o() {
    }

    @Override // lb1
    public final void onDismiss() {
    }

    @Override // zmc
    public final void onRenderedFirstFrame(ck ckVar) {
    }

    @Override // zmc
    public final void onSeekFinished(ck ckVar) {
    }

    @Override // zmc
    public final void onSeekStarted(ck ckVar) {
    }

    @Override // lb1
    public final void v(String str) {
    }

    @Override // p7
    public final void x0() {
    }

    @Override // l39
    public final Object get() {
        return new lf6((Context) ((ru5) this.b).a);
    }

    @Override // zmc
    public final void onError(bnc bncVar, Exception exc) {
    }

    public /* synthetic */ qj4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ qj4(byte b, boolean z) {
        this.a = b;
    }

    @Override // zmc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
