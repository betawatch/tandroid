// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.media.RemoteControlClient;
import android.opengl.GLES20;
import android.os.SystemClock;
import android.util.Property;
import android.view.TextureView;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.OverScroller;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraView;
import org.telegram.messenger.video.MediaCodecVideoConvertor;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hw6 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ hw6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x01fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        float f;
        float f2;
        int i;
        kk9 kk9Var = (kk9) this.b;
        if (!kk9Var.f || kk9Var.H.H) {
            return;
        }
        kk9Var.a();
        GLES20.glBindFramebuffer(36160, 0);
        kk9 kk9Var2 = (kk9) this.b;
        GLES20.glViewport(0, 0, kk9Var2.n, kk9Var2.r);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(TLObject.FLAG_14);
        a88 a88Var = ((kk9) this.b).H.c;
        if (a88Var.r != null) {
            if (a88Var.D != null && a88Var.F != null && a88Var.E) {
                GLES20.glBindFramebuffer(36160, 0);
                qma qmaVar = (qma) a88Var.r.get("videoBlur");
                if (qmaVar != null) {
                    GLES20.glUseProgram(qmaVar.a);
                    GLES20.glUniformMatrix4fv(qmaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(a88Var.y));
                    GLES20.glUniform1f(qmaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(qmaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, a88Var.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(qmaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    yn0 yn0Var = a88Var.F.m;
                    GLES20.glBindTexture(3553, yn0Var != null ? yn0Var.s[2] : -1);
                    if (a88Var.b == null || !(a88Var.i instanceof k21)) {
                        GLES20.glUniform1f(qmaVar.d("eraser"), 0.0f);
                    } else {
                        GLES20.glUniform1f(qmaVar.d("eraser"), 1.0f);
                        GLES20.glUniform1i(qmaVar.d("mask"), 2);
                        GLES20.glActiveTexture(33986);
                        GLES20.glBindTexture(3553, a88Var.g());
                    }
                    GLES20.glBlendFunc(1, 0);
                    GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) a88Var.m);
                    GLES20.glEnableVertexAttribArray(0);
                    GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) a88Var.n);
                    GLES20.glEnableVertexAttribArray(1);
                    synchronized (a88Var.F.h) {
                        GLES20.glDrawArrays(5, 0, 4);
                    }
                }
            }
            if (a88Var.b != null) {
                a88Var.n(a88Var.g(), a88Var.b, (1.0f - (a88Var.I * 0.5f)) - (a88Var.J * 0.5f));
            } else if (a88Var.c != null) {
                a88Var.o(a88Var.j(), a88Var.g(), a88Var.c, 1.0f);
            } else {
                int j = a88Var.j();
                f = 0.0f;
                qma qmaVar2 = (qma) a88Var.r.get(a88Var.G ? "maskingBlit" : "blit");
                if (j != 0 && qmaVar2 != null) {
                    GLES20.glUseProgram(qmaVar2.a);
                    f2 = 0.5f;
                    GLES20.glUniformMatrix4fv(qmaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(a88Var.y));
                    GLES20.glUniform1f(qmaVar2.d("alpha"), 1.0f);
                    if (a88Var.G) {
                        GLES20.glUniform1i(qmaVar2.d("texture"), 1);
                        GLES20.glUniform1i(qmaVar2.d("mask"), 0);
                        GLES20.glUniform1f(qmaVar2.d("preview"), 0.4f);
                        GLES20.glActiveTexture(33984);
                        GLES20.glBindTexture(3553, j);
                        GLES20.glActiveTexture(33985);
                        GLES20.glBindTexture(3553, a88Var.l.c());
                    } else {
                        GLES20.glUniform1i(qmaVar2.d("texture"), 0);
                        GLES20.glActiveTexture(33984);
                        GLES20.glBindTexture(3553, j);
                    }
                    GLES20.glBlendFunc(1, 771);
                    GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) a88Var.m);
                    GLES20.glEnableVertexAttribArray(0);
                    GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) a88Var.n);
                    GLES20.glEnableVertexAttribArray(1);
                    GLES20.glDrawArrays(5, 0, 4);
                    j5i.a();
                    i = a88Var.q;
                    if (i != 0 && a88Var.d != null && a88Var.I > f) {
                        a88Var.o(i, a88Var.g(), a88Var.d, (a88Var.J * f2) + (a88Var.I * f2));
                    }
                }
                f2 = 0.5f;
                i = a88Var.q;
                if (i != 0) {
                    a88Var.o(i, a88Var.g(), a88Var.d, (a88Var.J * f2) + (a88Var.I * f2));
                }
            }
            f = 0.0f;
            f2 = 0.5f;
            i = a88Var.q;
            if (i != 0) {
            }
        }
        GLES20.glBlendFunc(1, 771);
        kk9 kk9Var3 = (kk9) this.b;
        kk9Var3.b.eglSwapBuffers(kk9Var3.c, kk9Var3.e);
        mk9 mk9Var = ((kk9) this.b).H;
        if (!mk9Var.s) {
            mk9Var.s = true;
            nm.h3(new gz8(this, (byte) 27));
        }
        if (((kk9) this.b).h) {
            return;
        }
        ((kk9) this.b).h = true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        File file;
        int i;
        int i2;
        int i3;
        int i4;
        long j;
        int i5;
        k2d b2;
        int U;
        View m;
        int M;
        int i6;
        fa4 fa4Var;
        switch (this.a) {
            case 0:
                MediaController x = MediaController.x();
                gw6 gw6Var = (gw6) this.b;
                dc7 dc7Var = gw6Var.a;
                ydf ydfVar = gw6Var.b;
                if (dc7Var == null || ydfVar == null) {
                    return;
                }
                String str2 = ydfVar.o;
                long j2 = ydfVar.p;
                long j3 = ydfVar.a;
                long j4 = ydfVar.c;
                long j5 = ydfVar.b;
                int i7 = ydfVar.k;
                int i8 = ydfVar.l;
                int i9 = ydfVar.g;
                int i10 = ydfVar.h;
                int i11 = ydfVar.i;
                int i12 = ydfVar.n;
                int i13 = ydfVar.m;
                int i14 = ydfVar.j;
                boolean z = gj3.B(dc7.E0(dc7Var.k)) || ydfVar.V;
                File file2 = new File(dc7Var.k.attachPath);
                if (file2.exists()) {
                    file2.delete();
                }
                if (z21.a) {
                    file = file2;
                    StringBuilder sb = new StringBuilder("begin convert ");
                    sb.append(str2);
                    sb.append(" startTime = ");
                    sb.append(j3);
                    sb.append(" avatarStartTime = ");
                    sb.append(j4);
                    sb.append(" endTime ");
                    sb.append(j5);
                    sb.append(" rWidth = ");
                    sb.append(i7);
                    sb.append(" rHeight = ");
                    sb.append(i8);
                    sb.append(" rotation = ");
                    sb.append(i9);
                    sb.append(" oWidth = ");
                    sb.append(i10);
                    sb.append(" oHeight = ");
                    sb.append(i11);
                    sb.append(" framerate = ");
                    sb.append(i12);
                    sb.append(" bitrate = ");
                    i = i13;
                    sb.append(i);
                    str = str2;
                    sb.append(" originalBitrate = ");
                    i2 = i14;
                    sb.append(i2);
                    ug4.b(sb.toString());
                } else {
                    str = str2;
                    file = file2;
                    i = i13;
                    i2 = i14;
                }
                if (str == null) {
                    str = "";
                }
                if (j3 <= 0 || j5 <= 0) {
                    i3 = i2;
                    if (j5 > 0) {
                        i4 = i7;
                        j = j5;
                    } else {
                        i4 = i7;
                        long j6 = ydfVar.w;
                        if (j3 > 0) {
                            j6 -= j3;
                        }
                        j = j6;
                    }
                } else {
                    i3 = i2;
                    j = j5 - j3;
                    i4 = i7;
                }
                if (i12 == 0) {
                    i12 = 25;
                } else if (i12 > 59) {
                    i12 = 59;
                }
                if (i9 == 90 || i9 == 270) {
                    i5 = i4;
                } else {
                    i5 = i8;
                    i8 = i4;
                }
                if (!ydfVar.Z && i12 > 40 && Math.min(i5, i8) <= 480) {
                    i12 = 30;
                }
                int i15 = i12;
                boolean z2 = (j4 == -1 && ydfVar.I == null && ydfVar.H == null && ydfVar.C == null && ydfVar.B == null && i8 == i10 && i5 == i11 && i9 == 0 && !ydfVar.s && j3 == -1 && ydfVar.b0.isEmpty()) ? false : true;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
                long currentTimeMillis = System.currentTimeMillis();
                c90 c90Var = new c90(x, ydfVar, file, gw6Var);
                ydfVar.X = true;
                MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
                MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str, file, j2, i9, z, i10, i11, i8, i5, i15, i, i3, j3, j5, j4, z2, j, c90Var, ydfVar);
                of.soundInfos.addAll(ydfVar.b0);
                boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
                boolean z3 = ydfVar.W;
                if (!z3) {
                    synchronized (x.b) {
                        z3 = ydfVar.W;
                    }
                }
                if (z21.a) {
                    ug4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z3);
                }
                boolean z4 = true;
                sharedPreferences.edit().putBoolean("isPreviousOk", true).apply();
                long lastFrameTimestamp = mediaCodecVideoConvertor.getLastFrameTimestamp();
                long length = file.length();
                if (!convertVideo && !z3) {
                    z4 = false;
                }
                ydf ydfVar2 = gw6Var.b;
                boolean z5 = ydfVar2.X;
                if (z5) {
                    ydfVar2.X = false;
                }
                nm.h3(new kv6(x, z4, true, gw6Var, file, 1.0f, lastFrameTimestamp, z5, length));
                return;
            case 1:
                n27 n27Var = (n27) this.b;
                n27Var.i(true);
                n27Var.Y.requestLayout();
                n27Var.Y.getViewTreeObserver().addOnGlobalLayoutListener(new gr(n27Var, (byte) 4));
                return;
            case 2:
                n27 n27Var2 = ((l27) this.b).b;
                if (n27Var2.g0 != null) {
                    n27Var2.g0 = null;
                    if (n27Var2.w0) {
                        n27Var2.q(n27Var2.x0);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                cd7 cd7Var = (cd7) this.b;
                ValueAnimator valueAnimator = cd7Var.h;
                if (valueAnimator == null || valueAnimator.isRunning()) {
                    return;
                }
                cd7Var.h.start();
                return;
            case 4:
                ((je7) this.b).X.animate().alpha(1.0f).setDuration(230L);
                return;
            case 5:
                hq7 hq7Var = (hq7) this.b;
                String str3 = hq7Var.d2;
                if (str3 != null) {
                    if (hq7Var.g2 >= 0) {
                        ConnectionsManager.getInstance(hq7Var.a).cancelRequest(hq7Var.g2, true);
                        hq7Var.g2 = -1;
                    }
                    Boolean bool = hq7Var.l2;
                    boolean z6 = bool != null && bool.booleanValue();
                    ca5 ca5Var = new ca5((Object) hq7Var, (Object) str3, (byte) 11);
                    int i16 = t9f.w0;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = jx2.r(i16).i0;
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        jx2.r(i16).A(0L, false);
                    }
                    mk7 w1 = mk7.w1(i16);
                    String lowerCase = str3.toLowerCase();
                    String N3 = nm.N3(lowerCase);
                    if (arrayList2 != null) {
                        for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                            zzb zzbVar = (zzb) arrayList2.get(i17);
                            if (zzbVar != null && (b2 = w1.b2(Long.valueOf(zzbVar.user_id))) != null && ((z6 || !b2.bot) && !faf.C(b2.id) && !faf.D(b2))) {
                                String lowerCase2 = faf.r(b2).toLowerCase();
                                String N32 = nm.N3(lowerCase2);
                                if (lowerCase2.startsWith(lowerCase) || y69.s(" ", lowerCase, lowerCase2) || N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                    arrayList.add(b2);
                                } else if (b2.usernames != null) {
                                    for (int i18 = 0; i18 < b2.usernames.size(); i18++) {
                                        a4d a4dVar = b2.usernames.get(i18);
                                        if (a4dVar != null && a4dVar.active) {
                                            String lowerCase3 = a4dVar.username.toLowerCase();
                                            if (lowerCase3.startsWith(lowerCase) || y69.s("_", lowerCase, lowerCase3) || lowerCase3.startsWith(N3) || lowerCase3.contains(" ".concat(N3))) {
                                                arrayList.add(b2);
                                            }
                                        }
                                    }
                                } else {
                                    String str4 = b2.username;
                                    if (str4 != null) {
                                        String lowerCase4 = str4.toLowerCase();
                                        if (lowerCase4.startsWith(lowerCase) || y69.s("_", lowerCase, lowerCase4) || lowerCase4.startsWith(N3) || lowerCase4.contains(" ".concat(N3))) {
                                            arrayList.add(b2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    ca5Var.a(arrayList);
                    return;
                }
                return;
            case 6:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
                if (musicPlayerService.a == null || MediaController.x().y0 == null) {
                    return;
                }
                if (MediaController.x().y0.j0 == -9223372036854775807L) {
                    nm.i3(this, 500L);
                    return;
                }
                RemoteControlClient.MetadataEditor editMetadata = musicPlayerService.a.editMetadata(false);
                editMetadata.putLong(9, MediaController.x().y0.j0 * 1000);
                editMetadata.apply();
                musicPlayerService.a.setPlaybackState(MediaController.x().G() ? (byte) 2 : (byte) 3, Math.max(MediaController.x().y0.i0 * 1000, 100L), MediaController.x().G() ? 0.0f : 1.0f);
                return;
            case 7:
                a.b.sendBroadcast((Intent) this.b);
                return;
            case 8:
                o74 o74Var = ((wkb) this.b).n0;
                if (o74Var instanceof pje) {
                    ((pje) o74Var).getEditText();
                    return;
                }
                return;
            case 9:
                d88 d88Var = (d88) this.b;
                if (d88Var.n && d88Var.isAttachedToWindow()) {
                    d88Var.d();
                    d88Var.postOnAnimation(this);
                    return;
                }
                return;
            case 10:
                ((r98) this.b).d();
                return;
            case 11:
                tg8 tg8Var = (tg8) this.b;
                if (tg8Var.o1 && tg8Var.F0) {
                    lmb lmbVar = ((cmb) tg8Var.u1).d;
                    lmbVar.o1 = false;
                    lmbVar.U();
                    return;
                }
                return;
            case 12:
                ni8 ni8Var = (ni8) this.b;
                TextView textView = ni8Var.b;
                textView.setTag(null);
                AnimatorSet animatorSet = new AnimatorSet();
                ni8Var.d = animatorSet;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(ni8Var.a, (Property<TextView, Float>) property, 1.0f));
                ni8Var.d.setDuration(250L);
                ni8Var.d.setInterpolator(new DecelerateInterpolator());
                ni8Var.d.addListener(new my7(this, (byte) 12));
                ni8Var.d.start();
                return;
            case 13:
                as8 as8Var = (as8) this.b;
                hw6 hw6Var = as8Var.C0;
                ds8 ds8Var = as8Var.f0;
                if (ds8Var != null) {
                    EditTextBoldCursor editField = ds8Var.getEditField();
                    if (as8Var.Y || editField == null || !as8Var.X || as8Var.c0 || nm.D || nm.E || !nm.S1()) {
                        return;
                    }
                    editField.requestFocus();
                    nm.J3(editField);
                    nm.r(hw6Var);
                    nm.i3(hw6Var, 100L);
                    return;
                }
                return;
            case 14:
                xu8 xu8Var = (xu8) this.b;
                ArrayList arrayList3 = xu8Var.r3;
                if (xu8Var.y3) {
                    if (!arrayList3.isEmpty() && (U = RecyclerView.U((iw8) h50.g(1, arrayList3))) >= 0 && (m = xu8Var.j3.m(U + 1)) != null) {
                        xu8Var.o3 = false;
                        xu8Var.I1(m, true);
                        xu8Var.C0(0, m.getTop() - ((xu8Var.getMeasuredHeight() - m.getMeasuredHeight()) / 2), nm.H);
                    }
                    xu8Var.J1();
                    return;
                }
                return;
            case 15:
                n89 n89Var = (n89) this.b;
                n89Var.y = true;
                ValueAnimator valueAnimator2 = n89Var.z;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                n89Var.x = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                n89Var.z = ofFloat;
                ofFloat.addUpdateListener(n89Var.b0);
                n89Var.z.setInterpolator(new LinearInterpolator());
                n89Var.z.setDuration(150L);
                n89Var.z.start();
                return;
            case 16:
                t99 t99Var = (t99) this.b;
                CameraView cameraView = t99Var.b;
                if (!t99Var.l0 || cameraView == null) {
                    return;
                }
                TextureView textureView = cameraView.getTextureView();
                int width = textureView.getWidth();
                int height = textureView.getHeight();
                if (width > 0 && height > 0) {
                    if (width > 720 || height > 720) {
                        float f = width;
                        float f2 = height;
                        float min = Math.min(720.0f / f, 720.0f / f2);
                        width = Math.max(1, (int) (f * min));
                        height = Math.max(1, (int) (f2 * min));
                    }
                    Bitmap bitmap = ((t99) this.b).o0;
                    if (bitmap == null || bitmap.getWidth() != width || ((t99) this.b).o0.getHeight() != height) {
                        ((t99) this.b).o0 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    }
                    try {
                        textureView.getBitmap(((t99) this.b).o0);
                        t99 t99Var2 = (t99) this.b;
                        kf4 f3 = t99.f(t99Var2.o0, t99Var2.m0, t99Var2.n0, t99Var2.S);
                        if (f3 != null) {
                            nm.h3(new n99(this, f3, r9));
                            return;
                        }
                    } catch (Throwable th) {
                        ug4.g(th, true);
                    }
                }
                if (((t99) this.b).l0) {
                    ((t99) this.b).k0.postDelayed(this, 150L);
                    return;
                }
                return;
            case 17:
                ch9 ch9Var = (ch9) this.b;
                i64 i64Var = ch9Var.j2;
                int[] iArr = ch9Var.o2;
                yv1 yv1Var = (yv1) i64Var.e;
                iArr[0] = (int) yv1Var.Y9;
                iArr[1] = yv1Var.kb;
                if (ch9Var.l2) {
                    M = -nm.M(12.0f);
                    ch9Var.T0(0.0f, ch9Var.o2[0]);
                } else {
                    M = nm.M(12.0f);
                    ch9Var.T0(0.0f, ch9Var.getMeasuredHeight() - ch9Var.o2[1]);
                }
                ((yv1) ch9Var.j2.e).E0.scrollBy(0, M);
                if (ch9Var.k2) {
                    nm.h3(ch9Var.G2);
                    return;
                }
                return;
            case 18:
                jg9 jg9Var = (jg9) this.b;
                hw6 hw6Var2 = jg9Var.m0;
                if (jg9Var.n) {
                    nm.r(hw6Var2);
                    nm.i3(hw6Var2, 4000L);
                    return;
                } else {
                    jg9Var.b0 = false;
                    jg9Var.invalidate();
                    return;
                }
            case 19:
                gi9 gi9Var = (gi9) this.b;
                RecyclerView recyclerView = gi9Var.a;
                if (recyclerView != null) {
                    if (gi9Var.g) {
                        recyclerView.scrollBy(0, -gi9Var.i);
                        nm.h3(this);
                        return;
                    } else {
                        if (gi9Var.h) {
                            recyclerView.scrollBy(0, gi9Var.i);
                            nm.h3(this);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 20:
                ((ji3) this.b).c();
                return;
            case 21:
                a();
                return;
            case 22:
                ((zo9) this.b).i();
                return;
            case 23:
                eu9 eu9Var = (eu9) this.b;
                OverScroller overScroller = eu9Var.s0;
                if (overScroller == null || eu9Var.b0 == null || !overScroller.computeScrollOffset()) {
                    return;
                }
                int currX = eu9Var.s0.getCurrX();
                i6 = currX >= 0 ? currX : 0;
                int i19 = eu9Var.i0;
                if (i6 > i19) {
                    i6 = i19;
                }
                if (i6 != eu9Var.j0) {
                    eu9Var.j0 = i6;
                    eu9Var.b0.invalidate();
                }
                if (eu9Var.s0.isFinished()) {
                    return;
                }
                eu9Var.b0.postOnAnimation(this);
                return;
            case 24:
                hu9 hu9Var = (hu9) this.b;
                OverScroller overScroller2 = hu9Var.A0;
                if (overScroller2 == null || hu9Var.b0 == null || !overScroller2.computeScrollOffset()) {
                    return;
                }
                int currX2 = hu9Var.A0.getCurrX();
                i6 = currX2 >= 0 ? currX2 : 0;
                int i20 = hu9Var.g0;
                if (i6 > i20) {
                    i6 = i20;
                }
                if (i6 != hu9Var.h0) {
                    hu9Var.h0 = i6;
                    hu9Var.a0(hu9Var.Y, hu9Var.Z, hu9Var.a0);
                    hu9Var.b0.invalidate();
                }
                if (hu9Var.A0.isFinished()) {
                    return;
                }
                hu9Var.b0.postOnAnimation(this);
                return;
            case 25:
                mu9 mu9Var = (mu9) this.b;
                OverScroller overScroller3 = mu9Var.E0;
                if (overScroller3 == null || mu9Var.b0 == null || !overScroller3.computeScrollOffset()) {
                    return;
                }
                int currX3 = mu9Var.E0.getCurrX();
                i6 = currX3 >= 0 ? currX3 : 0;
                int i21 = mu9Var.n0;
                if (i6 > i21) {
                    i6 = i21;
                }
                if (i6 != mu9Var.o0) {
                    mu9Var.o0 = i6;
                    mu9Var.a0(mu9Var.Y, mu9Var.Z, mu9Var.a0);
                    mu9Var.k0();
                }
                if (mu9Var.E0.isFinished()) {
                    return;
                }
                mu9Var.b0.postOnAnimation(this);
                return;
            case 26:
                iz9 iz9Var = (iz9) this.b;
                if (iz9Var.l0 == 5 && (fa4Var = iz9Var.e0) != null && iz9Var.E) {
                    long k = fa4Var.k();
                    long j7 = iz9Var.S;
                    if (k < j7 || k >= iz9Var.T) {
                        iz9Var.e0.l1(j7);
                    }
                    iz9Var.d.getClass();
                    iz9Var.i.postDelayed(this, 33L);
                    return;
                }
                return;
            case 27:
                h1a h1aVar = (h1a) this.b;
                no8 no8Var = h1aVar.e;
                if (no8Var != null) {
                    if (!h1aVar.b.a(h1aVar.s)) {
                        f1a f1aVar = h1aVar.h;
                        if (f1aVar == null) {
                            f1aVar = new f1a();
                            h1aVar.h = f1aVar;
                        }
                        VideoFrame videoFrame = f1aVar.b;
                        if (videoFrame != null) {
                            no8Var.onFrame(videoFrame);
                        }
                    }
                    nm.i3(this, 500L);
                    return;
                }
                return;
            case 28:
                g1a g1aVar = (g1a) this.b;
                g1aVar.a();
                if (g1aVar.b) {
                    nm.i3(this, 500L);
                    return;
                }
                return;
            default:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) this.b;
                if (scrollSlidingTextTabStrip.L) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f4 = (elapsedRealtime / scrollSlidingTextTabStrip.f0) + scrollSlidingTextTabStrip.W;
                    scrollSlidingTextTabStrip.W = f4;
                    scrollSlidingTextTabStrip.setAnimationIdicatorProgress(scrollSlidingTextTabStrip.R.getInterpolation(f4));
                    float f5 = scrollSlidingTextTabStrip.W;
                    if (f5 > 1.0f) {
                        scrollSlidingTextTabStrip.W = 1.0f;
                        f5 = 1.0f;
                    }
                    if (f5 < 1.0f) {
                        nm.h3(scrollSlidingTextTabStrip.h0);
                        return;
                    }
                    scrollSlidingTextTabStrip.L = false;
                    scrollSlidingTextTabStrip.setEnabled(true);
                    a5a a5aVar = scrollSlidingTextTabStrip.b;
                    if (a5aVar != null) {
                        a5aVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ hw6() {
        this.a = (byte) 0;
    }
}
