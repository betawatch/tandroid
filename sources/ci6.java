// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.media.RemoteControlClient;
import android.opengl.GLES20;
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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ci6 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ ci6(Object obj, byte b) {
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
        hb9 hb9Var = (hb9) this.b;
        if (!hb9Var.f || hb9Var.H.H) {
            return;
        }
        hb9Var.a();
        GLES20.glBindFramebuffer(36160, 0);
        hb9 hb9Var2 = (hb9) this.b;
        GLES20.glViewport(0, 0, hb9Var2.n, hb9Var2.r);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(TLObject.FLAG_14);
        a18 a18Var = ((hb9) this.b).H.c;
        if (a18Var.r != null) {
            if (a18Var.D != null && a18Var.F != null && a18Var.E) {
                GLES20.glBindFramebuffer(36160, 0);
                rba rbaVar = (rba) a18Var.r.get("videoBlur");
                if (rbaVar != null) {
                    GLES20.glUseProgram(rbaVar.a);
                    GLES20.glUniformMatrix4fv(rbaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(a18Var.y));
                    GLES20.glUniform1f(rbaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(rbaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, a18Var.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(rbaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    pn0 pn0Var = a18Var.F.m;
                    GLES20.glBindTexture(3553, pn0Var != null ? pn0Var.s[2] : -1);
                    if (a18Var.b == null || !(a18Var.i instanceof t11)) {
                        GLES20.glUniform1f(rbaVar.d("eraser"), 0.0f);
                    } else {
                        GLES20.glUniform1f(rbaVar.d("eraser"), 1.0f);
                        GLES20.glUniform1i(rbaVar.d("mask"), 2);
                        GLES20.glActiveTexture(33986);
                        GLES20.glBindTexture(3553, a18Var.g());
                    }
                    GLES20.glBlendFunc(1, 0);
                    GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) a18Var.m);
                    GLES20.glEnableVertexAttribArray(0);
                    GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) a18Var.n);
                    GLES20.glEnableVertexAttribArray(1);
                    synchronized (a18Var.F.h) {
                        GLES20.glDrawArrays(5, 0, 4);
                    }
                }
            }
            if (a18Var.b != null) {
                a18Var.n(a18Var.g(), a18Var.b, (1.0f - (a18Var.I * 0.5f)) - (a18Var.J * 0.5f));
            } else if (a18Var.c != null) {
                a18Var.o(a18Var.j(), a18Var.g(), a18Var.c, 1.0f);
            } else {
                int j = a18Var.j();
                f = 0.0f;
                rba rbaVar2 = (rba) a18Var.r.get(a18Var.G ? "maskingBlit" : "blit");
                if (j != 0 && rbaVar2 != null) {
                    GLES20.glUseProgram(rbaVar2.a);
                    f2 = 0.5f;
                    GLES20.glUniformMatrix4fv(rbaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(a18Var.y));
                    GLES20.glUniform1f(rbaVar2.d("alpha"), 1.0f);
                    if (a18Var.G) {
                        GLES20.glUniform1i(rbaVar2.d("texture"), 1);
                        GLES20.glUniform1i(rbaVar2.d("mask"), 0);
                        GLES20.glUniform1f(rbaVar2.d("preview"), 0.4f);
                        GLES20.glActiveTexture(33984);
                        GLES20.glBindTexture(3553, j);
                        GLES20.glActiveTexture(33985);
                        GLES20.glBindTexture(3553, a18Var.l.c());
                    } else {
                        GLES20.glUniform1i(rbaVar2.d("texture"), 0);
                        GLES20.glActiveTexture(33984);
                        GLES20.glBindTexture(3553, j);
                    }
                    GLES20.glBlendFunc(1, 771);
                    GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) a18Var.m);
                    GLES20.glEnableVertexAttribArray(0);
                    GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) a18Var.n);
                    GLES20.glEnableVertexAttribArray(1);
                    GLES20.glDrawArrays(5, 0, 4);
                    bfi.a();
                    i = a18Var.q;
                    if (i != 0 && a18Var.d != null && a18Var.I > f) {
                        a18Var.o(i, a18Var.g(), a18Var.d, (a18Var.J * f2) + (a18Var.I * f2));
                    }
                }
                f2 = 0.5f;
                i = a18Var.q;
                if (i != 0) {
                    a18Var.o(i, a18Var.g(), a18Var.d, (a18Var.J * f2) + (a18Var.I * f2));
                }
            }
            f = 0.0f;
            f2 = 0.5f;
            i = a18Var.q;
            if (i != 0) {
            }
        }
        GLES20.glBlendFunc(1, 771);
        hb9 hb9Var3 = (hb9) this.b;
        hb9Var3.b.eglSwapBuffers(hb9Var3.c, hb9Var3.e);
        jb9 jb9Var = ((hb9) this.b).H;
        if (!jb9Var.s) {
            jb9Var.s = true;
            pm.h3(new xs8(this, (byte) 23));
        }
        if (((hb9) this.b).h) {
            return;
        }
        ((hb9) this.b).h = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:378:0x067f  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x073b  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x077d  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0682  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long j;
        File file;
        int i;
        int i2;
        int i3;
        long j2;
        long j3;
        boolean z;
        boolean z2;
        w8d b2;
        int U;
        View m;
        int M;
        int i4;
        m64 m64Var;
        switch (this.a) {
            case 0:
                di6 di6Var = (di6) this.b;
                if (di6Var.h == this) {
                    di6Var.n();
                    pm.i3(di6Var.h, 1000L);
                    return;
                }
                return;
            case 1:
                ul6 ul6Var = (ul6) this.b;
                if (ul6Var.b != null) {
                    for (int i5 = 0; i5 < ul6Var.b.getChildCount(); i5++) {
                        View childAt = ul6Var.b.getChildAt(i5);
                        if (childAt instanceof tl6) {
                            tl6 tl6Var = (tl6) childAt;
                            if (tl6Var.M) {
                                tl6Var.b(tl6Var.n, tl6Var.r);
                            }
                        }
                    }
                    pm.i3(this, 500L);
                    return;
                }
                return;
            case 2:
                MediaController mediaController = (MediaController) this.b;
                n57 n57Var = mediaController.y0;
                if (n57Var != null) {
                    sc4.I(n57Var.K1).e0(mediaController.y0.I0(), true, false);
                    return;
                }
                return;
            case 3:
                MediaController x = MediaController.x();
                aq6 aq6Var = (aq6) this.b;
                n57 n57Var2 = aq6Var.a;
                bmf bmfVar = aq6Var.b;
                if (n57Var2 == null || bmfVar == null) {
                    return;
                }
                String str = bmfVar.o;
                long j4 = bmfVar.p;
                long j5 = bmfVar.a;
                long j6 = bmfVar.c;
                long j7 = bmfVar.b;
                int i6 = bmfVar.k;
                int i7 = bmfVar.l;
                int i8 = bmfVar.g;
                int i9 = bmfVar.h;
                int i10 = bmfVar.i;
                int i11 = bmfVar.n;
                int i12 = bmfVar.m;
                int i13 = bmfVar.j;
                boolean z3 = pth.B(n57.E0(n57Var2.k)) || bmfVar.V;
                File file2 = new File(n57Var2.k.attachPath);
                if (file2.exists()) {
                    file2.delete();
                }
                if (i21.a) {
                    file = file2;
                    StringBuilder sb = new StringBuilder("begin convert ");
                    sb.append(str);
                    sb.append(" startTime = ");
                    sb.append(j5);
                    sb.append(" avatarStartTime = ");
                    sb.append(j6);
                    sb.append(" endTime ");
                    sb.append(j7);
                    sb.append(" rWidth = ");
                    sb.append(i6);
                    sb.append(" rHeight = ");
                    sb.append(i7);
                    sb.append(" rotation = ");
                    sb.append(i8);
                    sb.append(" oWidth = ");
                    sb.append(i9);
                    sb.append(" oHeight = ");
                    sb.append(i10);
                    sb.append(" framerate = ");
                    sb.append(i11);
                    sb.append(" bitrate = ");
                    i = i12;
                    sb.append(i);
                    j = j7;
                    sb.append(" originalBitrate = ");
                    i2 = i13;
                    sb.append(i2);
                    xc4.b(sb.toString());
                } else {
                    j = j7;
                    file = file2;
                    i = i12;
                    i2 = i13;
                }
                if (str == null) {
                    str = "";
                }
                if (j5 <= 0 || j <= 0) {
                    i3 = i2;
                    if (j > 0) {
                        j2 = j;
                    } else {
                        long j8 = bmfVar.w;
                        if (j5 > 0) {
                            j3 = j8 - j5;
                        } else {
                            j2 = j8;
                        }
                    }
                    if (i11 != 0) {
                        i11 = 25;
                    } else if (i11 > 59) {
                        i11 = 59;
                    }
                    if (i8 != 90 && i8 != 270) {
                        i7 = i6;
                        i6 = i7;
                    }
                    if (!bmfVar.Z && i11 > 40 && Math.min(i6, i7) <= 480) {
                        i11 = 30;
                    }
                    int i14 = i11;
                    boolean z4 = (j6 != -1 && bmfVar.I == null && bmfVar.H == null && bmfVar.C == null && bmfVar.B == null && i7 == i9 && i6 == i10 && i8 == 0 && !bmfVar.s && j5 == -1 && bmfVar.b0.isEmpty()) ? false : true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
                    long currentTimeMillis = System.currentTimeMillis();
                    File file3 = file;
                    w80 w80Var = new w80(x, bmfVar, file3, aq6Var);
                    bmfVar.X = true;
                    MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
                    MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str, file3, j4, i8, z3, i9, i10, i7, i6, i14, i, i3, j5, j, j6, z4, j2, w80Var, bmfVar);
                    of.soundInfos.addAll(bmfVar.b0);
                    boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
                    z = bmfVar.W;
                    if (!z) {
                        synchronized (x.b) {
                            z = bmfVar.W;
                        }
                    }
                    if (i21.a) {
                        xc4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z);
                    }
                    sharedPreferences.edit().putBoolean("isPreviousOk", true).apply();
                    long lastFrameTimestamp = mediaCodecVideoConvertor.getLastFrameTimestamp();
                    long length = file3.length();
                    boolean z5 = !convertVideo || z;
                    bmf bmfVar2 = aq6Var.b;
                    z2 = bmfVar2.X;
                    if (z2) {
                        bmfVar2.X = false;
                    }
                    pm.h3(new hp6(x, z5, true, aq6Var, file3, 1.0f, lastFrameTimestamp, z2, length));
                    return;
                }
                j3 = j - j5;
                i3 = i2;
                j2 = j3;
                if (i11 != 0) {
                }
                if (i8 != 90) {
                    i7 = i6;
                    i6 = i7;
                }
                if (!bmfVar.Z) {
                    i11 = 30;
                }
                int i142 = i11;
                if (j6 != -1) {
                }
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("videoconvert", 0);
                long currentTimeMillis2 = System.currentTimeMillis();
                File file32 = file;
                w80 w80Var2 = new w80(x, bmfVar, file32, aq6Var);
                bmfVar.X = true;
                MediaCodecVideoConvertor mediaCodecVideoConvertor2 = new MediaCodecVideoConvertor();
                MediaCodecVideoConvertor.ConvertVideoParams of2 = MediaCodecVideoConvertor.ConvertVideoParams.of(str, file32, j4, i8, z3, i9, i10, i7, i6, i142, i, i3, j5, j, j6, z4, j2, w80Var2, bmfVar);
                of2.soundInfos.addAll(bmfVar.b0);
                boolean convertVideo2 = mediaCodecVideoConvertor2.convertVideo(of2);
                z = bmfVar.W;
                if (!z) {
                }
                if (i21.a) {
                }
                sharedPreferences2.edit().putBoolean("isPreviousOk", true).apply();
                long lastFrameTimestamp2 = mediaCodecVideoConvertor2.getLastFrameTimestamp();
                long length2 = file32.length();
                if (convertVideo2) {
                }
                bmf bmfVar22 = aq6Var.b;
                z2 = bmfVar22.X;
                if (z2) {
                }
                pm.h3(new hp6(x, z5, true, aq6Var, file32, 1.0f, lastFrameTimestamp2, z2, length2));
                return;
            case 4:
                iw6 iw6Var = (iw6) this.b;
                iw6Var.i(true);
                iw6Var.Y.requestLayout();
                iw6Var.Y.getViewTreeObserver().addOnGlobalLayoutListener(new ir(iw6Var, (byte) 4));
                return;
            case 5:
                iw6 iw6Var2 = ((gw6) this.b).b;
                if (iw6Var2.g0 != null) {
                    iw6Var2.g0 = null;
                    if (iw6Var2.w0) {
                        iw6Var2.q(iw6Var2.x0);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                k67 k67Var = (k67) this.b;
                ValueAnimator valueAnimator = k67Var.h;
                if (valueAnimator == null || valueAnimator.isRunning()) {
                    return;
                }
                k67Var.h.start();
                return;
            case 7:
                ((o77) this.b).X.animate().alpha(1.0f).setDuration(230L);
                return;
            case 8:
                mj7 mj7Var = (mj7) this.b;
                String str2 = mj7Var.d2;
                if (str2 != null) {
                    if (mj7Var.g2 >= 0) {
                        ConnectionsManager.getInstance(mj7Var.a).cancelRequest(mj7Var.g2, true);
                        mj7Var.g2 = -1;
                    }
                    Boolean bool = mj7Var.l2;
                    boolean z6 = bool != null && bool.booleanValue();
                    m55 m55Var = new m55((Object) mj7Var, (Object) str2, (byte) 11);
                    int i15 = yhf.w0;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = wu2.r(i15).i0;
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        wu2.r(i15).A(0L, false);
                    }
                    rd7 w1 = rd7.w1(i15);
                    String lowerCase = str2.toLowerCase();
                    String N3 = pm.N3(lowerCase);
                    if (arrayList2 != null) {
                        for (int i16 = 0; i16 < arrayList2.size(); i16++) {
                            ppb ppbVar = (ppb) arrayList2.get(i16);
                            if (ppbVar != null && (b2 = w1.b2(Long.valueOf(ppbVar.user_id))) != null && ((z6 || !b2.bot) && !hif.C(b2.id) && !hif.D(b2))) {
                                String lowerCase2 = hif.r(b2).toLowerCase();
                                String N32 = pm.N3(lowerCase2);
                                if (lowerCase2.startsWith(lowerCase) || sr2.A(" ", lowerCase, lowerCase2) || N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                    arrayList.add(b2);
                                } else if (b2.usernames != null) {
                                    for (int i17 = 0; i17 < b2.usernames.size(); i17++) {
                                        wad wadVar = b2.usernames.get(i17);
                                        if (wadVar != null && wadVar.active) {
                                            String lowerCase3 = wadVar.username.toLowerCase();
                                            if (lowerCase3.startsWith(lowerCase) || sr2.A("_", lowerCase, lowerCase3) || lowerCase3.startsWith(N3) || lowerCase3.contains(" ".concat(N3))) {
                                                arrayList.add(b2);
                                            }
                                        }
                                    }
                                } else {
                                    String str3 = b2.username;
                                    if (str3 != null) {
                                        String lowerCase4 = str3.toLowerCase();
                                        if (lowerCase4.startsWith(lowerCase) || sr2.A("_", lowerCase, lowerCase4) || lowerCase4.startsWith(N3) || lowerCase4.contains(" ".concat(N3))) {
                                            arrayList.add(b2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    m55Var.a(arrayList);
                    return;
                }
                return;
            case 9:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
                if (musicPlayerService.a == null || MediaController.x().y0 == null) {
                    return;
                }
                if (MediaController.x().y0.j0 == -9223372036854775807L) {
                    pm.i3(this, 500L);
                    return;
                }
                RemoteControlClient.MetadataEditor editMetadata = musicPlayerService.a.editMetadata(false);
                editMetadata.putLong(9, MediaController.x().y0.j0 * 1000);
                editMetadata.apply();
                musicPlayerService.a.setPlaybackState(MediaController.x().G() ? (byte) 2 : (byte) 3, Math.max(MediaController.x().y0.i0 * 1000, 100L), MediaController.x().G() ? 0.0f : 1.0f);
                return;
            case 10:
                a.b.sendBroadcast((Intent) this.b);
                return;
            case 11:
                y34 y34Var = ((j8b) this.b).n0;
                if (y34Var instanceof wse) {
                    ((wse) y34Var).getEditText();
                    return;
                }
                return;
            case 12:
                d18 d18Var = (d18) this.b;
                if (d18Var.n && d18Var.isAttachedToWindow()) {
                    d18Var.d();
                    d18Var.postOnAnimation(this);
                    return;
                }
                return;
            case 13:
                ((q28) this.b).d();
                return;
            case 14:
                f98 f98Var = (f98) this.b;
                if (f98Var.o1 && f98Var.F0) {
                    v9b v9bVar = ((n9b) f98Var.u1).d;
                    v9bVar.o1 = false;
                    v9bVar.U();
                    return;
                }
                return;
            case 15:
                za8 za8Var = (za8) this.b;
                TextView textView = za8Var.b;
                textView.setTag(null);
                AnimatorSet animatorSet = new AnimatorSet();
                za8Var.d = animatorSet;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(za8Var.a, (Property<TextView, Float>) property, 1.0f));
                za8Var.d.setDuration(250L);
                za8Var.d.setInterpolator(new DecelerateInterpolator());
                za8Var.d.addListener(new rr7(this, (byte) 12));
                za8Var.d.start();
                return;
            case 16:
                gk8 gk8Var = (gk8) this.b;
                ci6 ci6Var = gk8Var.C0;
                jk8 jk8Var = gk8Var.f0;
                if (jk8Var != null) {
                    EditTextBoldCursor editField = jk8Var.getEditField();
                    if (gk8Var.Y || editField == null || !gk8Var.X || gk8Var.c0 || pm.D || pm.E || !pm.S1()) {
                        return;
                    }
                    editField.requestFocus();
                    pm.J3(editField);
                    pm.r(ci6Var);
                    pm.i3(ci6Var, 100L);
                    return;
                }
                return;
            case 17:
                an8 an8Var = (an8) this.b;
                ArrayList arrayList3 = an8Var.r3;
                if (an8Var.y3) {
                    if (!arrayList3.isEmpty() && (U = RecyclerView.U((go8) b50.g(1, arrayList3))) >= 0 && (m = an8Var.j3.m(U + 1)) != null) {
                        an8Var.o3 = false;
                        an8Var.I1(m, true);
                        an8Var.C0(0, m.getTop() - ((an8Var.getMeasuredHeight() - m.getMeasuredHeight()) / 2), pm.H);
                    }
                    an8Var.J1();
                    return;
                }
                return;
            case 18:
                vz8 vz8Var = (vz8) this.b;
                vz8Var.y = true;
                ValueAnimator valueAnimator2 = vz8Var.z;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                vz8Var.x = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                vz8Var.z = ofFloat;
                ofFloat.addUpdateListener(vz8Var.b0);
                vz8Var.z.setInterpolator(new LinearInterpolator());
                vz8Var.z.setDuration(150L);
                vz8Var.z.start();
                return;
            case 19:
                a19 a19Var = (a19) this.b;
                CameraView cameraView = a19Var.b;
                if (!a19Var.l0 || cameraView == null) {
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
                    Bitmap bitmap = ((a19) this.b).o0;
                    if (bitmap == null || bitmap.getWidth() != width || ((a19) this.b).o0.getHeight() != height) {
                        ((a19) this.b).o0 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    }
                    try {
                        textureView.getBitmap(((a19) this.b).o0);
                        a19 a19Var2 = (a19) this.b;
                        u38 f3 = a19.f(a19Var2.o0, a19Var2.m0, a19Var2.n0, a19Var2.S);
                        if (f3 != null) {
                            pm.h3(new u09(this, f3, r13));
                            return;
                        }
                    } catch (Throwable th) {
                        xc4.g(th, true);
                    }
                }
                if (((a19) this.b).l0) {
                    ((a19) this.b).k0.postDelayed(this, 150L);
                    return;
                }
                return;
            case 20:
                a89 a89Var = (a89) this.b;
                s24 s24Var = a89Var.j2;
                int[] iArr = a89Var.o2;
                ku1 ku1Var = (ku1) s24Var.e;
                iArr[0] = (int) ku1Var.Y9;
                iArr[1] = ku1Var.kb;
                if (a89Var.l2) {
                    M = -pm.M(12.0f);
                    a89Var.T0(0.0f, a89Var.o2[0]);
                } else {
                    M = pm.M(12.0f);
                    a89Var.T0(0.0f, a89Var.getMeasuredHeight() - a89Var.o2[1]);
                }
                ((ku1) a89Var.j2.e).E0.scrollBy(0, M);
                if (a89Var.k2) {
                    pm.h3(a89Var.G2);
                    return;
                }
                return;
            case 21:
                h79 h79Var = (h79) this.b;
                ci6 ci6Var2 = h79Var.m0;
                if (h79Var.n) {
                    pm.r(ci6Var2);
                    pm.i3(ci6Var2, 4000L);
                    return;
                } else {
                    h79Var.b0 = false;
                    h79Var.invalidate();
                    return;
                }
            case 22:
                d99 d99Var = (d99) this.b;
                RecyclerView recyclerView = d99Var.a;
                if (recyclerView != null) {
                    if (d99Var.g) {
                        recyclerView.scrollBy(0, -d99Var.i);
                        pm.h3(this);
                        return;
                    } else {
                        if (d99Var.h) {
                            recyclerView.scrollBy(0, d99Var.i);
                            pm.h3(this);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 23:
                ((pf3) this.b).c();
                return;
            case 24:
                a();
                return;
            case 25:
                ((qf9) this.b).j();
                return;
            case 26:
                hk9 hk9Var = (hk9) this.b;
                OverScroller overScroller = hk9Var.s0;
                if (overScroller == null || hk9Var.b0 == null || !overScroller.computeScrollOffset()) {
                    return;
                }
                int currX = hk9Var.s0.getCurrX();
                i4 = currX >= 0 ? currX : 0;
                int i18 = hk9Var.i0;
                if (i4 > i18) {
                    i4 = i18;
                }
                if (i4 != hk9Var.j0) {
                    hk9Var.j0 = i4;
                    hk9Var.b0.invalidate();
                }
                if (hk9Var.s0.isFinished()) {
                    return;
                }
                hk9Var.b0.postOnAnimation(this);
                return;
            case 27:
                kk9 kk9Var = (kk9) this.b;
                OverScroller overScroller2 = kk9Var.A0;
                if (overScroller2 == null || kk9Var.b0 == null || !overScroller2.computeScrollOffset()) {
                    return;
                }
                int currX2 = kk9Var.A0.getCurrX();
                i4 = currX2 >= 0 ? currX2 : 0;
                int i19 = kk9Var.g0;
                if (i4 > i19) {
                    i4 = i19;
                }
                if (i4 != kk9Var.h0) {
                    kk9Var.h0 = i4;
                    kk9Var.a0(kk9Var.Y, kk9Var.Z, kk9Var.a0);
                    kk9Var.b0.invalidate();
                }
                if (kk9Var.A0.isFinished()) {
                    return;
                }
                kk9Var.b0.postOnAnimation(this);
                return;
            case 28:
                pk9 pk9Var = (pk9) this.b;
                OverScroller overScroller3 = pk9Var.E0;
                if (overScroller3 == null || pk9Var.b0 == null || !overScroller3.computeScrollOffset()) {
                    return;
                }
                int currX3 = pk9Var.E0.getCurrX();
                i4 = currX3 >= 0 ? currX3 : 0;
                int i20 = pk9Var.n0;
                if (i4 > i20) {
                    i4 = i20;
                }
                if (i4 != pk9Var.o0) {
                    pk9Var.o0 = i4;
                    pk9Var.a0(pk9Var.Y, pk9Var.Z, pk9Var.a0);
                    pk9Var.k0();
                }
                if (pk9Var.E0.isFinished()) {
                    return;
                }
                pk9Var.b0.postOnAnimation(this);
                return;
            default:
                bp9 bp9Var = (bp9) this.b;
                if (bp9Var.l0 == 5 && (m64Var = bp9Var.e0) != null && bp9Var.E) {
                    long l = m64Var.l();
                    long j9 = bp9Var.S;
                    if (l < j9 || l >= bp9Var.T) {
                        bp9Var.e0.l1(j9);
                    }
                    bp9Var.d.getClass();
                    bp9Var.i.postDelayed(this, 33L);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ci6() {
        this.a = (byte) 3;
    }
}
