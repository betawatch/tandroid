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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class js6 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ js6(Object obj, byte b) {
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
        af9 af9Var = (af9) this.b;
        if (!af9Var.f || af9Var.H.H) {
            return;
        }
        af9Var.a();
        GLES20.glBindFramebuffer(36160, 0);
        af9 af9Var2 = (af9) this.b;
        GLES20.glViewport(0, 0, af9Var2.n, af9Var2.r);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(TLObject.FLAG_14);
        q38 q38Var = ((af9) this.b).H.c;
        if (q38Var.r != null) {
            if (q38Var.D != null && q38Var.F != null && q38Var.E) {
                GLES20.glBindFramebuffer(36160, 0);
                fga fgaVar = (fga) q38Var.r.get("videoBlur");
                if (fgaVar != null) {
                    GLES20.glUseProgram(fgaVar.a);
                    GLES20.glUniformMatrix4fv(fgaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(q38Var.y));
                    GLES20.glUniform1f(fgaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(fgaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, q38Var.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(fgaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    sn0 sn0Var = q38Var.F.m;
                    GLES20.glBindTexture(3553, sn0Var != null ? sn0Var.s[2] : -1);
                    if (q38Var.b == null || !(q38Var.i instanceof y11)) {
                        GLES20.glUniform1f(fgaVar.d("eraser"), 0.0f);
                    } else {
                        GLES20.glUniform1f(fgaVar.d("eraser"), 1.0f);
                        GLES20.glUniform1i(fgaVar.d("mask"), 2);
                        GLES20.glActiveTexture(33986);
                        GLES20.glBindTexture(3553, q38Var.g());
                    }
                    GLES20.glBlendFunc(1, 0);
                    GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) q38Var.m);
                    GLES20.glEnableVertexAttribArray(0);
                    GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) q38Var.n);
                    GLES20.glEnableVertexAttribArray(1);
                    synchronized (q38Var.F.h) {
                        GLES20.glDrawArrays(5, 0, 4);
                    }
                }
            }
            if (q38Var.b != null) {
                q38Var.n(q38Var.g(), q38Var.b, (1.0f - (q38Var.I * 0.5f)) - (q38Var.J * 0.5f));
            } else if (q38Var.c != null) {
                q38Var.o(q38Var.j(), q38Var.g(), q38Var.c, 1.0f);
            } else {
                int j = q38Var.j();
                f = 0.0f;
                fga fgaVar2 = (fga) q38Var.r.get(q38Var.G ? "maskingBlit" : "blit");
                if (j != 0 && fgaVar2 != null) {
                    GLES20.glUseProgram(fgaVar2.a);
                    f2 = 0.5f;
                    GLES20.glUniformMatrix4fv(fgaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(q38Var.y));
                    GLES20.glUniform1f(fgaVar2.d("alpha"), 1.0f);
                    if (q38Var.G) {
                        GLES20.glUniform1i(fgaVar2.d("texture"), 1);
                        GLES20.glUniform1i(fgaVar2.d("mask"), 0);
                        GLES20.glUniform1f(fgaVar2.d("preview"), 0.4f);
                        GLES20.glActiveTexture(33984);
                        GLES20.glBindTexture(3553, j);
                        GLES20.glActiveTexture(33985);
                        GLES20.glBindTexture(3553, q38Var.l.c());
                    } else {
                        GLES20.glUniform1i(fgaVar2.d("texture"), 0);
                        GLES20.glActiveTexture(33984);
                        GLES20.glBindTexture(3553, j);
                    }
                    GLES20.glBlendFunc(1, 771);
                    GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) q38Var.m);
                    GLES20.glEnableVertexAttribArray(0);
                    GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) q38Var.n);
                    GLES20.glEnableVertexAttribArray(1);
                    GLES20.glDrawArrays(5, 0, 4);
                    kei.a();
                    i = q38Var.q;
                    if (i != 0 && q38Var.d != null && q38Var.I > f) {
                        q38Var.o(i, q38Var.g(), q38Var.d, (q38Var.J * f2) + (q38Var.I * f2));
                    }
                }
                f2 = 0.5f;
                i = q38Var.q;
                if (i != 0) {
                    q38Var.o(i, q38Var.g(), q38Var.d, (q38Var.J * f2) + (q38Var.I * f2));
                }
            }
            f = 0.0f;
            f2 = 0.5f;
            i = q38Var.q;
            if (i != 0) {
            }
        }
        GLES20.glBlendFunc(1, 771);
        af9 af9Var3 = (af9) this.b;
        af9Var3.b.eglSwapBuffers(af9Var3.c, af9Var3.e);
        cf9 cf9Var = ((af9) this.b).H;
        if (!cf9Var.s) {
            cf9Var.s = true;
            pm.h3(new nv8(this, (byte) 24));
        }
        if (((af9) this.b).h) {
            return;
        }
        ((af9) this.b).h = true;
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
        s8d b2;
        int U;
        View m;
        int M;
        int i6;
        e84 e84Var;
        switch (this.a) {
            case 0:
                MediaController x = MediaController.x();
                is6 is6Var = (is6) this.b;
                z77 z77Var = is6Var.a;
                bmf bmfVar = is6Var.b;
                if (z77Var == null || bmfVar == null) {
                    return;
                }
                String str2 = bmfVar.o;
                long j2 = bmfVar.p;
                long j3 = bmfVar.a;
                long j4 = bmfVar.c;
                long j5 = bmfVar.b;
                int i7 = bmfVar.k;
                int i8 = bmfVar.l;
                int i9 = bmfVar.g;
                int i10 = bmfVar.h;
                int i11 = bmfVar.i;
                int i12 = bmfVar.n;
                int i13 = bmfVar.m;
                int i14 = bmfVar.j;
                boolean z = nth.B(z77.E0(z77Var.k)) || bmfVar.V;
                File file2 = new File(z77Var.k.attachPath);
                if (file2.exists()) {
                    file2.delete();
                }
                if (n21.a) {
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
                    qe4.b(sb.toString());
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
                        long j6 = bmfVar.w;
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
                if (!bmfVar.Z && i12 > 40 && Math.min(i5, i8) <= 480) {
                    i12 = 30;
                }
                int i15 = i12;
                boolean z2 = (j4 == -1 && bmfVar.I == null && bmfVar.H == null && bmfVar.C == null && bmfVar.B == null && i8 == i10 && i5 == i11 && i9 == 0 && !bmfVar.s && j3 == -1 && bmfVar.b0.isEmpty()) ? false : true;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
                long currentTimeMillis = System.currentTimeMillis();
                x80 x80Var = new x80(x, bmfVar, file, is6Var);
                bmfVar.X = true;
                MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
                MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str, file, j2, i9, z, i10, i11, i8, i5, i15, i, i3, j3, j5, j4, z2, j, x80Var, bmfVar);
                of.soundInfos.addAll(bmfVar.b0);
                boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
                boolean z3 = bmfVar.W;
                if (!z3) {
                    synchronized (x.b) {
                        z3 = bmfVar.W;
                    }
                }
                if (n21.a) {
                    qe4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z3);
                }
                boolean z4 = true;
                sharedPreferences.edit().putBoolean("isPreviousOk", true).apply();
                long lastFrameTimestamp = mediaCodecVideoConvertor.getLastFrameTimestamp();
                long length = file.length();
                if (!convertVideo && !z3) {
                    z4 = false;
                }
                bmf bmfVar2 = is6Var.b;
                boolean z5 = bmfVar2.X;
                if (z5) {
                    bmfVar2.X = false;
                }
                pm.h3(new nr6(x, z4, true, is6Var, file, 1.0f, lastFrameTimestamp, z5, length));
                return;
            case 1:
                qy6 qy6Var = (qy6) this.b;
                qy6Var.i(true);
                qy6Var.Y.requestLayout();
                qy6Var.Y.getViewTreeObserver().addOnGlobalLayoutListener(new ir(qy6Var, (byte) 4));
                return;
            case 2:
                qy6 qy6Var2 = ((oy6) this.b).b;
                if (qy6Var2.g0 != null) {
                    qy6Var2.g0 = null;
                    if (qy6Var2.w0) {
                        qy6Var2.q(qy6Var2.x0);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                y87 y87Var = (y87) this.b;
                ValueAnimator valueAnimator = y87Var.h;
                if (valueAnimator == null || valueAnimator.isRunning()) {
                    return;
                }
                y87Var.h.start();
                return;
            case 4:
                ((da7) this.b).X.animate().alpha(1.0f).setDuration(230L);
                return;
            case 5:
                bm7 bm7Var = (bm7) this.b;
                String str3 = bm7Var.d2;
                if (str3 != null) {
                    if (bm7Var.g2 >= 0) {
                        ConnectionsManager.getInstance(bm7Var.a).cancelRequest(bm7Var.g2, true);
                        bm7Var.g2 = -1;
                    }
                    Boolean bool = bm7Var.l2;
                    boolean z6 = bool != null && bool.booleanValue();
                    i75 i75Var = new i75((Object) bm7Var, (Object) str3, (byte) 11);
                    int i16 = zhf.w0;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = uv2.r(i16).i0;
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        uv2.r(i16).A(0L, false);
                    }
                    gg7 w1 = gg7.w1(i16);
                    String lowerCase = str3.toLowerCase();
                    String N3 = pm.N3(lowerCase);
                    if (arrayList2 != null) {
                        for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                            jub jubVar = (jub) arrayList2.get(i17);
                            if (jubVar != null && (b2 = w1.b2(Long.valueOf(jubVar.user_id))) != null && ((z6 || !b2.bot) && !iif.C(b2.id) && !iif.D(b2))) {
                                String lowerCase2 = iif.r(b2).toLowerCase();
                                String N32 = pm.N3(lowerCase2);
                                if (lowerCase2.startsWith(lowerCase) || dd8.t(" ", lowerCase, lowerCase2) || N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                    arrayList.add(b2);
                                } else if (b2.usernames != null) {
                                    for (int i18 = 0; i18 < b2.usernames.size(); i18++) {
                                        sad sadVar = b2.usernames.get(i18);
                                        if (sadVar != null && sadVar.active) {
                                            String lowerCase3 = sadVar.username.toLowerCase();
                                            if (lowerCase3.startsWith(lowerCase) || dd8.t("_", lowerCase, lowerCase3) || lowerCase3.startsWith(N3) || lowerCase3.contains(" ".concat(N3))) {
                                                arrayList.add(b2);
                                            }
                                        }
                                    }
                                } else {
                                    String str4 = b2.username;
                                    if (str4 != null) {
                                        String lowerCase4 = str4.toLowerCase();
                                        if (lowerCase4.startsWith(lowerCase) || dd8.t("_", lowerCase, lowerCase4) || lowerCase4.startsWith(N3) || lowerCase4.contains(" ".concat(N3))) {
                                            arrayList.add(b2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    i75Var.a(arrayList);
                    return;
                }
                return;
            case 6:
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
            case 7:
                a.b.sendBroadcast((Intent) this.b);
                return;
            case 8:
                p54 p54Var = ((sdb) this.b).n0;
                if (p54Var instanceof rse) {
                    ((rse) p54Var).getEditText();
                    return;
                }
                return;
            case 9:
                t38 t38Var = (t38) this.b;
                if (t38Var.n && t38Var.isAttachedToWindow()) {
                    t38Var.d();
                    t38Var.postOnAnimation(this);
                    return;
                }
                return;
            case 10:
                ((g58) this.b).d();
                return;
            case 11:
                xb8 xb8Var = (xb8) this.b;
                if (xb8Var.o1 && xb8Var.F0) {
                    efb efbVar = ((web) xb8Var.u1).d;
                    efbVar.o1 = false;
                    efbVar.U();
                    return;
                }
                return;
            case 12:
                rd8 rd8Var = (rd8) this.b;
                TextView textView = rd8Var.b;
                textView.setTag(null);
                AnimatorSet animatorSet = new AnimatorSet();
                rd8Var.d = animatorSet;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(rd8Var.a, (Property<TextView, Float>) property, 1.0f));
                rd8Var.d.setDuration(250L);
                rd8Var.d.setInterpolator(new DecelerateInterpolator());
                rd8Var.d.addListener(new eu7(this, (byte) 12));
                rd8Var.d.start();
                return;
            case 13:
                fn8 fn8Var = (fn8) this.b;
                js6 js6Var = fn8Var.C0;
                in8 in8Var = fn8Var.f0;
                if (in8Var != null) {
                    EditTextBoldCursor editField = in8Var.getEditField();
                    if (fn8Var.Y || editField == null || !fn8Var.X || fn8Var.c0 || pm.D || pm.E || !pm.S1()) {
                        return;
                    }
                    editField.requestFocus();
                    pm.J3(editField);
                    pm.r(js6Var);
                    pm.i3(js6Var, 100L);
                    return;
                }
                return;
            case 14:
                aq8 aq8Var = (aq8) this.b;
                ArrayList arrayList3 = aq8Var.r3;
                if (aq8Var.y3) {
                    if (!arrayList3.isEmpty() && (U = RecyclerView.U((jr8) c50.g(1, arrayList3))) >= 0 && (m = aq8Var.j3.m(U + 1)) != null) {
                        aq8Var.o3 = false;
                        aq8Var.I1(m, true);
                        aq8Var.C0(0, m.getTop() - ((aq8Var.getMeasuredHeight() - m.getMeasuredHeight()) / 2), pm.H);
                    }
                    aq8Var.J1();
                    return;
                }
                return;
            case 15:
                e39 e39Var = (e39) this.b;
                e39Var.y = true;
                ValueAnimator valueAnimator2 = e39Var.z;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                e39Var.x = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                e39Var.z = ofFloat;
                ofFloat.addUpdateListener(e39Var.b0);
                e39Var.z.setInterpolator(new LinearInterpolator());
                e39Var.z.setDuration(150L);
                e39Var.z.start();
                return;
            case 16:
                l49 l49Var = (l49) this.b;
                CameraView cameraView = l49Var.b;
                if (!l49Var.l0 || cameraView == null) {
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
                    Bitmap bitmap = ((l49) this.b).o0;
                    if (bitmap == null || bitmap.getWidth() != width || ((l49) this.b).o0.getHeight() != height) {
                        ((l49) this.b).o0 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    }
                    try {
                        textureView.getBitmap(((l49) this.b).o0);
                        l49 l49Var2 = (l49) this.b;
                        k49 f3 = l49.f(l49Var2.o0, l49Var2.m0, l49Var2.n0, l49Var2.S);
                        if (f3 != null) {
                            pm.h3(new e49(this, f3, r9));
                            return;
                        }
                    } catch (Throwable th) {
                        qe4.g(th, true);
                    }
                }
                if (((l49) this.b).l0) {
                    ((l49) this.b).k0.postDelayed(this, 150L);
                    return;
                }
                return;
            case 17:
                rb9 rb9Var = (rb9) this.b;
                k44 k44Var = rb9Var.j2;
                int[] iArr = rb9Var.o2;
                wu1 wu1Var = (wu1) k44Var.e;
                iArr[0] = (int) wu1Var.Y9;
                iArr[1] = wu1Var.kb;
                if (rb9Var.l2) {
                    M = -pm.M(12.0f);
                    rb9Var.T0(0.0f, rb9Var.o2[0]);
                } else {
                    M = pm.M(12.0f);
                    rb9Var.T0(0.0f, rb9Var.getMeasuredHeight() - rb9Var.o2[1]);
                }
                ((wu1) rb9Var.j2.e).E0.scrollBy(0, M);
                if (rb9Var.k2) {
                    pm.h3(rb9Var.G2);
                    return;
                }
                return;
            case 18:
                ya9 ya9Var = (ya9) this.b;
                js6 js6Var2 = ya9Var.m0;
                if (ya9Var.n) {
                    pm.r(js6Var2);
                    pm.i3(js6Var2, 4000L);
                    return;
                } else {
                    ya9Var.b0 = false;
                    ya9Var.invalidate();
                    return;
                }
            case 19:
                vc9 vc9Var = (vc9) this.b;
                RecyclerView recyclerView = vc9Var.a;
                if (recyclerView != null) {
                    if (vc9Var.g) {
                        recyclerView.scrollBy(0, -vc9Var.i);
                        pm.h3(this);
                        return;
                    } else {
                        if (vc9Var.h) {
                            recyclerView.scrollBy(0, vc9Var.i);
                            pm.h3(this);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 20:
                ((rg3) this.b).c();
                return;
            case 21:
                a();
                return;
            case 22:
                ((nj9) this.b).j();
                return;
            case 23:
                mo9 mo9Var = (mo9) this.b;
                OverScroller overScroller = mo9Var.s0;
                if (overScroller == null || mo9Var.b0 == null || !overScroller.computeScrollOffset()) {
                    return;
                }
                int currX = mo9Var.s0.getCurrX();
                i6 = currX >= 0 ? currX : 0;
                int i19 = mo9Var.i0;
                if (i6 > i19) {
                    i6 = i19;
                }
                if (i6 != mo9Var.j0) {
                    mo9Var.j0 = i6;
                    mo9Var.b0.invalidate();
                }
                if (mo9Var.s0.isFinished()) {
                    return;
                }
                mo9Var.b0.postOnAnimation(this);
                return;
            case 24:
                po9 po9Var = (po9) this.b;
                OverScroller overScroller2 = po9Var.A0;
                if (overScroller2 == null || po9Var.b0 == null || !overScroller2.computeScrollOffset()) {
                    return;
                }
                int currX2 = po9Var.A0.getCurrX();
                i6 = currX2 >= 0 ? currX2 : 0;
                int i20 = po9Var.g0;
                if (i6 > i20) {
                    i6 = i20;
                }
                if (i6 != po9Var.h0) {
                    po9Var.h0 = i6;
                    po9Var.a0(po9Var.Y, po9Var.Z, po9Var.a0);
                    po9Var.b0.invalidate();
                }
                if (po9Var.A0.isFinished()) {
                    return;
                }
                po9Var.b0.postOnAnimation(this);
                return;
            case 25:
                uo9 uo9Var = (uo9) this.b;
                OverScroller overScroller3 = uo9Var.E0;
                if (overScroller3 == null || uo9Var.b0 == null || !overScroller3.computeScrollOffset()) {
                    return;
                }
                int currX3 = uo9Var.E0.getCurrX();
                i6 = currX3 >= 0 ? currX3 : 0;
                int i21 = uo9Var.n0;
                if (i6 > i21) {
                    i6 = i21;
                }
                if (i6 != uo9Var.o0) {
                    uo9Var.o0 = i6;
                    uo9Var.a0(uo9Var.Y, uo9Var.Z, uo9Var.a0);
                    uo9Var.k0();
                }
                if (uo9Var.E0.isFinished()) {
                    return;
                }
                uo9Var.b0.postOnAnimation(this);
                return;
            case 26:
                kt9 kt9Var = (kt9) this.b;
                if (kt9Var.l0 == 5 && (e84Var = kt9Var.e0) != null && kt9Var.E) {
                    long k = e84Var.k();
                    long j7 = kt9Var.S;
                    if (k < j7 || k >= kt9Var.T) {
                        kt9Var.e0.l1(j7);
                    }
                    kt9Var.d.getClass();
                    kt9Var.i.postDelayed(this, 33L);
                    return;
                }
                return;
            case 27:
                iv9 iv9Var = (iv9) this.b;
                tj8 tj8Var = iv9Var.e;
                if (tj8Var != null) {
                    if (!iv9Var.b.a(iv9Var.s)) {
                        gv9 gv9Var = iv9Var.h;
                        if (gv9Var == null) {
                            gv9Var = new gv9();
                            iv9Var.h = gv9Var;
                        }
                        VideoFrame videoFrame = gv9Var.b;
                        if (videoFrame != null) {
                            tj8Var.onFrame(videoFrame);
                        }
                    }
                    pm.i3(this, 500L);
                    return;
                }
                return;
            case 28:
                hv9 hv9Var = (hv9) this.b;
                hv9Var.a();
                if (hv9Var.b) {
                    pm.i3(this, 500L);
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
                        pm.h3(scrollSlidingTextTabStrip.h0);
                        return;
                    }
                    scrollSlidingTextTabStrip.L = false;
                    scrollSlidingTextTabStrip.setEnabled(true);
                    cz9 cz9Var = scrollSlidingTextTabStrip.b;
                    if (cz9Var != null) {
                        cz9Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ js6() {
        this.a = (byte) 0;
    }
}
