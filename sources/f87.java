// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.media.RemoteControlClient;
import android.opengl.GLES20;
import android.os.SystemClock;
import android.util.Property;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.OverScroller;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class f87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f87(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.User X1;
        int S;
        View m;
        int M;
        float f;
        int i;
        y74 y74Var;
        byte b = 4;
        switch (this.a) {
            case 0:
                b97 b97Var = (b97) this.b;
                ValueAnimator valueAnimator = b97Var.h;
                if (valueAnimator == null || valueAnimator.isRunning()) {
                    return;
                }
                b97Var.h.start();
                return;
            case 1:
                ((ia7) this.b).U.animate().alpha(1.0f).setDuration(230L);
                return;
            case 2:
                bm7 bm7Var = (bm7) this.b;
                String str = bm7Var.a2;
                if (str != null) {
                    if (bm7Var.d2 >= 0) {
                        ConnectionsManager.getInstance(bm7Var.a).cancelRequest(bm7Var.d2, true);
                        bm7Var.d2 = -1;
                    }
                    Boolean bool = bm7Var.i2;
                    boolean z = bool != null && bool.booleanValue();
                    z55 z55Var = new z55(bm7Var, str, (byte) 9);
                    int i2 = dgc.t0;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = pw2.r(i2).f0;
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        pw2.r(i2).A(0L, false);
                    }
                    fg7 s1 = fg7.s1(i2);
                    String lowerCase = str.toLowerCase();
                    String J3 = gl.J3(lowerCase);
                    if (arrayList2 != null) {
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i3);
                            if (tL_contact != null && (X1 = s1.X1(Long.valueOf(tL_contact.user_id))) != null && ((z || !X1.bot) && !rgc.C(X1.id) && !rgc.D(X1))) {
                                String lowerCase2 = rgc.r(X1).toLowerCase();
                                String J32 = gl.J3(lowerCase2);
                                if (lowerCase2.startsWith(lowerCase) || nm9.s(" ", lowerCase, lowerCase2) || J32.startsWith(J3) || J32.contains(" ".concat(J3))) {
                                    arrayList.add(X1);
                                } else if (X1.usernames != null) {
                                    for (int i4 = 0; i4 < X1.usernames.size(); i4++) {
                                        TLRPC.TL_username tL_username = X1.usernames.get(i4);
                                        if (tL_username != null && tL_username.active) {
                                            String lowerCase3 = tL_username.username.toLowerCase();
                                            if (lowerCase3.startsWith(lowerCase) || nm9.s("_", lowerCase, lowerCase3) || lowerCase3.startsWith(J3) || lowerCase3.contains(" ".concat(J3))) {
                                                arrayList.add(X1);
                                            }
                                        }
                                    }
                                } else {
                                    String str2 = X1.username;
                                    if (str2 != null) {
                                        String lowerCase4 = str2.toLowerCase();
                                        if (lowerCase4.startsWith(lowerCase) || nm9.s("_", lowerCase, lowerCase4) || lowerCase4.startsWith(J3) || lowerCase4.contains(" ".concat(J3))) {
                                            arrayList.add(X1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    z55Var.a(arrayList);
                    return;
                }
                return;
            case 3:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
                if (musicPlayerService.a == null || MediaController.z().v0 == null) {
                    return;
                }
                if (MediaController.z().v0.j0 == -9223372036854775807L) {
                    gl.e3(this, 500L);
                    return;
                }
                RemoteControlClient.MetadataEditor editMetadata = musicPlayerService.a.editMetadata(false);
                editMetadata.putLong(9, MediaController.z().v0.j0 * 1000);
                editMetadata.apply();
                musicPlayerService.a.setPlaybackState(MediaController.z().G() ? (byte) 2 : (byte) 3, Math.max(MediaController.z().v0.i0 * 1000, 100L), MediaController.z().G() ? 0.0f : 1.0f);
                return;
            case 4:
                a.b.sendBroadcast((Intent) this.b);
                return;
            case 5:
                o54 o54Var = ((zfb) this.b).z0;
                if (o54Var instanceof xqb) {
                    ((xqb) o54Var).getEditText();
                    return;
                }
                return;
            case 6:
                z18 z18Var = (z18) this.b;
                if (z18Var.n && z18Var.isAttachedToWindow()) {
                    z18Var.d();
                    z18Var.postOnAnimation(this);
                    return;
                }
                return;
            case 7:
                ((o38) this.b).d();
                return;
            case 8:
                ya8 ya8Var = (ya8) this.b;
                if (ya8Var.A1 && ya8Var.R0) {
                    ohb ohbVar = ((fhb) ya8Var.G1).d;
                    ohbVar.l1 = false;
                    ohbVar.U();
                    return;
                }
                return;
            case 9:
                xc8 xc8Var = (xc8) this.b;
                TextView textView = xc8Var.b;
                textView.setTag(null);
                AnimatorSet animatorSet = new AnimatorSet();
                xc8Var.d = animatorSet;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(xc8Var.a, (Property<TextView, Float>) property, 1.0f));
                xc8Var.d.setDuration(250L);
                xc8Var.d.setInterpolator(new DecelerateInterpolator());
                xc8Var.d.addListener(new ua8(this, r15));
                xc8Var.d.start();
                return;
            case 10:
                mm8 mm8Var = (mm8) this.b;
                f87 f87Var = mm8Var.z0;
                pm8 pm8Var = mm8Var.c0;
                if (pm8Var != null) {
                    EditTextBoldCursor editField = pm8Var.getEditField();
                    if (mm8Var.V || editField == null || !mm8Var.U || mm8Var.Z || gl.D || gl.E || !gl.P1()) {
                        return;
                    }
                    editField.requestFocus();
                    gl.F3(editField);
                    gl.r(f87Var);
                    gl.e3(f87Var, 100L);
                    return;
                }
                return;
            case 11:
                ip8 ip8Var = (ip8) this.b;
                ArrayList arrayList3 = ip8Var.o3;
                if (ip8Var.v3) {
                    if (!arrayList3.isEmpty() && (S = RecyclerView.S((uq8) m00.g(1, arrayList3))) >= 0 && (m = ip8Var.g3.m(S + 1)) != null) {
                        ip8Var.l3 = false;
                        ip8Var.F1(m, true);
                        ip8Var.A0(0, m.getTop() - ((ip8Var.getMeasuredHeight() - m.getMeasuredHeight()) / 2), gl.H);
                    }
                    ip8Var.G1();
                    return;
                }
                return;
            case 12:
                z29 z29Var = (z29) this.b;
                z29Var.y = true;
                ValueAnimator valueAnimator2 = z29Var.z;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                z29Var.x = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                z29Var.z = ofFloat;
                ofFloat.addUpdateListener(z29Var.b0);
                z29Var.z.setInterpolator(new LinearInterpolator());
                z29Var.z.setDuration(150L);
                z29Var.z.start();
                return;
            case 13:
                d49 d49Var = (d49) this.b;
                CameraView cameraView = d49Var.b;
                if (!d49Var.i0 || cameraView == null) {
                    return;
                }
                TextureView textureView = cameraView.getTextureView();
                int width = textureView.getWidth();
                int height = textureView.getHeight();
                if (width > 0 && height > 0) {
                    if (width > 720 || height > 720) {
                        float f2 = width;
                        float f3 = height;
                        float min = Math.min(720.0f / f2, 720.0f / f3);
                        width = Math.max(1, (int) (f2 * min));
                        height = Math.max(1, (int) (f3 * min));
                    }
                    Bitmap bitmap = ((d49) this.b).l0;
                    if (bitmap == null || bitmap.getWidth() != width || ((d49) this.b).l0.getHeight() != height) {
                        ((d49) this.b).l0 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    }
                    try {
                        textureView.getBitmap(((d49) this.b).l0);
                        d49 d49Var2 = (d49) this.b;
                        jl4 f4 = d49.f(d49Var2.l0, d49Var2.j0, d49Var2.k0, d49Var2.P);
                        if (f4 != null) {
                            gl.d3(new b49(this, f4, r3));
                            return;
                        }
                    } catch (Throwable th) {
                        zd4.g(th, true);
                    }
                }
                if (((d49) this.b).i0) {
                    ((d49) this.b).h0.postDelayed(this, 150L);
                    return;
                }
                return;
            case 14:
                ub9 ub9Var = (ub9) this.b;
                k44 k44Var = ub9Var.g2;
                int[] iArr = ub9Var.l2;
                ov1 ov1Var = (ov1) k44Var.d;
                iArr[0] = (int) ov1Var.R9;
                iArr[1] = ov1Var.ab;
                if (ub9Var.i2) {
                    M = -gl.M(12.0f);
                    ub9Var.Q0(0.0f, ub9Var.l2[0]);
                } else {
                    M = gl.M(12.0f);
                    ub9Var.Q0(0.0f, ub9Var.getMeasuredHeight() - ub9Var.l2[1]);
                }
                ((ov1) ub9Var.g2.d).A0.scrollBy(0, M);
                if (ub9Var.h2) {
                    gl.d3(ub9Var.D2);
                    return;
                }
                return;
            case 15:
                bb9 bb9Var = (bb9) this.b;
                f87 f87Var2 = bb9Var.j0;
                if (bb9Var.n) {
                    gl.r(f87Var2);
                    gl.e3(f87Var2, 4000L);
                    return;
                } else {
                    bb9Var.V = false;
                    bb9Var.invalidate();
                    return;
                }
            case 16:
                dd9 dd9Var = (dd9) this.b;
                RecyclerView recyclerView = dd9Var.a;
                if (recyclerView != null) {
                    if (dd9Var.g) {
                        recyclerView.scrollBy(0, -dd9Var.i);
                        gl.d3(this);
                        return;
                    } else {
                        if (dd9Var.h) {
                            recyclerView.scrollBy(0, dd9Var.i);
                            gl.d3(this);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 17:
                ((dg3) this.b).c();
                return;
            case 18:
                hf9 hf9Var = (hf9) this.b;
                if (!hf9Var.f || hf9Var.E.E) {
                    return;
                }
                hf9Var.a();
                GLES20.glBindFramebuffer(36160, 0);
                hf9 hf9Var2 = (hf9) this.b;
                GLES20.glViewport(0, 0, hf9Var2.n, hf9Var2.r);
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                w18 w18Var = ((hf9) this.b).E.c;
                if (w18Var.r != null) {
                    if (w18Var.D != null && w18Var.F != null && w18Var.E) {
                        GLES20.glBindFramebuffer(36160, 0);
                        nha nhaVar = (nha) w18Var.r.get("videoBlur");
                        if (nhaVar != null) {
                            GLES20.glUseProgram(nhaVar.a);
                            GLES20.glUniformMatrix4fv(nhaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(w18Var.y));
                            GLES20.glUniform1f(nhaVar.d("flipy"), 0.0f);
                            GLES20.glUniform1i(nhaVar.d("texture"), 0);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(3553, w18Var.D.c());
                            GLES20.glTexParameteri(3553, 10241, 9729);
                            GLES20.glUniform1i(nhaVar.d("blured"), 1);
                            GLES20.glActiveTexture(33985);
                            jm0 jm0Var = w18Var.F.m;
                            GLES20.glBindTexture(3553, jm0Var != null ? jm0Var.s[2] : -1);
                            if (w18Var.b == null || !(w18Var.i instanceof d11)) {
                                GLES20.glUniform1f(nhaVar.d("eraser"), 0.0f);
                            } else {
                                GLES20.glUniform1f(nhaVar.d("eraser"), 1.0f);
                                GLES20.glUniform1i(nhaVar.d("mask"), 2);
                                GLES20.glActiveTexture(33986);
                                GLES20.glBindTexture(3553, w18Var.g());
                            }
                            GLES20.glBlendFunc(1, 0);
                            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) w18Var.m);
                            GLES20.glEnableVertexAttribArray(0);
                            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) w18Var.n);
                            GLES20.glEnableVertexAttribArray(1);
                            synchronized (w18Var.F.h) {
                                GLES20.glDrawArrays(5, 0, 4);
                            }
                        }
                    }
                    if (w18Var.b != null) {
                        w18Var.n(w18Var.g(), w18Var.b, (1.0f - (w18Var.I * 0.5f)) - (w18Var.J * 0.5f));
                    } else if (w18Var.c != null) {
                        w18Var.o(w18Var.j(), w18Var.g(), w18Var.c, 1.0f);
                    } else {
                        int j = w18Var.j();
                        f = 0.5f;
                        nha nhaVar2 = (nha) w18Var.r.get(w18Var.G ? "maskingBlit" : "blit");
                        if (j != 0 && nhaVar2 != null) {
                            GLES20.glUseProgram(nhaVar2.a);
                            GLES20.glUniformMatrix4fv(nhaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(w18Var.y));
                            GLES20.glUniform1f(nhaVar2.d("alpha"), 1.0f);
                            if (w18Var.G) {
                                GLES20.glUniform1i(nhaVar2.d("texture"), 1);
                                GLES20.glUniform1i(nhaVar2.d("mask"), 0);
                                GLES20.glUniform1f(nhaVar2.d("preview"), 0.4f);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, j);
                                GLES20.glActiveTexture(33985);
                                GLES20.glBindTexture(3553, w18Var.l.c());
                            } else {
                                GLES20.glUniform1i(nhaVar2.d("texture"), 0);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, j);
                            }
                            GLES20.glBlendFunc(1, 771);
                            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) w18Var.m);
                            GLES20.glEnableVertexAttribArray(0);
                            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) w18Var.n);
                            GLES20.glEnableVertexAttribArray(1);
                            GLES20.glDrawArrays(5, 0, 4);
                            g8f.a();
                        }
                        i = w18Var.q;
                        if (i != 0 && w18Var.d != null && w18Var.I > 0.0f) {
                            w18Var.o(i, w18Var.g(), w18Var.d, (w18Var.J * f) + (w18Var.I * f));
                        }
                    }
                    f = 0.5f;
                    i = w18Var.q;
                    if (i != 0) {
                        w18Var.o(i, w18Var.g(), w18Var.d, (w18Var.J * f) + (w18Var.I * f));
                    }
                }
                GLES20.glBlendFunc(1, 771);
                hf9 hf9Var3 = (hf9) this.b;
                hf9Var3.b.eglSwapBuffers(hf9Var3.c, hf9Var3.e);
                jf9 jf9Var = ((hf9) this.b).E;
                if (!jf9Var.s) {
                    jf9Var.s = true;
                    gl.d3(new v89(this, (byte) 7));
                }
                if (((hf9) this.b).h) {
                    return;
                }
                ((hf9) this.b).h = true;
                return;
            case 19:
                ((ak9) this.b).i();
                return;
            case 20:
                ip9 ip9Var = (ip9) this.b;
                OverScroller overScroller = ip9Var.p0;
                if (overScroller == null || ip9Var.Y == null || !overScroller.computeScrollOffset()) {
                    return;
                }
                int currX = ip9Var.p0.getCurrX();
                r3 = currX >= 0 ? currX : (byte) 0;
                int i5 = ip9Var.f0;
                if (r3 > i5) {
                    r3 = i5;
                }
                if (r3 != ip9Var.g0) {
                    ip9Var.g0 = r3;
                    ip9Var.Y.invalidate();
                }
                if (ip9Var.p0.isFinished()) {
                    return;
                }
                ip9Var.Y.postOnAnimation(this);
                return;
            case 21:
                lp9 lp9Var = (lp9) this.b;
                OverScroller overScroller2 = lp9Var.x0;
                if (overScroller2 == null || lp9Var.Y == null || !overScroller2.computeScrollOffset()) {
                    return;
                }
                int currX2 = lp9Var.x0.getCurrX();
                r3 = currX2 >= 0 ? currX2 : (byte) 0;
                int i6 = lp9Var.d0;
                if (r3 > i6) {
                    r3 = i6;
                }
                if (r3 != lp9Var.e0) {
                    lp9Var.e0 = r3;
                    lp9Var.a0(lp9Var.V, lp9Var.W, lp9Var.X);
                    lp9Var.Y.invalidate();
                }
                if (lp9Var.x0.isFinished()) {
                    return;
                }
                lp9Var.Y.postOnAnimation(this);
                return;
            case 22:
                qp9 qp9Var = (qp9) this.b;
                OverScroller overScroller3 = qp9Var.B0;
                if (overScroller3 == null || qp9Var.Y == null || !overScroller3.computeScrollOffset()) {
                    return;
                }
                int currX3 = qp9Var.B0.getCurrX();
                r3 = currX3 >= 0 ? currX3 : (byte) 0;
                int i7 = qp9Var.k0;
                if (r3 > i7) {
                    r3 = i7;
                }
                if (r3 != qp9Var.l0) {
                    qp9Var.l0 = r3;
                    qp9Var.a0(qp9Var.V, qp9Var.W, qp9Var.X);
                    qp9Var.Y.invalidate();
                }
                if (qp9Var.B0.isFinished()) {
                    return;
                }
                qp9Var.Y.postOnAnimation(this);
                return;
            case 23:
                du9 du9Var = (du9) this.b;
                if (du9Var.b0 == 5 && (y74Var = du9Var.X) != null && du9Var.A) {
                    long k = y74Var.k();
                    long j2 = du9Var.L;
                    if (k < j2 || k >= du9Var.M) {
                        du9Var.X.k1(j2);
                    }
                    du9Var.d.getClass();
                    du9Var.i.postDelayed(this, 33L);
                    return;
                }
                return;
            case 24:
                dw9 dw9Var = (dw9) this.b;
                zi8 zi8Var = dw9Var.e;
                if (zi8Var != null) {
                    if (!dw9Var.b.a(dw9Var.s)) {
                        bw9 bw9Var = dw9Var.h;
                        if (bw9Var == null) {
                            bw9Var = new bw9();
                            dw9Var.h = bw9Var;
                        }
                        VideoFrame videoFrame = bw9Var.b;
                        if (videoFrame != null) {
                            zi8Var.onFrame(videoFrame);
                        }
                    }
                    gl.e3(this, 500L);
                    return;
                }
                return;
            case 25:
                cw9 cw9Var = (cw9) this.b;
                cw9Var.a();
                if (cw9Var.b) {
                    gl.e3(this, 500L);
                    return;
                }
                return;
            case 26:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) this.b;
                if (scrollSlidingTextTabStrip.I) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f5 = (elapsedRealtime / scrollSlidingTextTabStrip.c0) + scrollSlidingTextTabStrip.T;
                    scrollSlidingTextTabStrip.T = f5;
                    scrollSlidingTextTabStrip.setAnimationIdicatorProgress(scrollSlidingTextTabStrip.O.getInterpolation(f5));
                    float f6 = scrollSlidingTextTabStrip.T;
                    if (f6 > 1.0f) {
                        scrollSlidingTextTabStrip.T = 1.0f;
                        f6 = 1.0f;
                    }
                    if (f6 < 1.0f) {
                        gl.d3(scrollSlidingTextTabStrip.e0);
                        return;
                    }
                    scrollSlidingTextTabStrip.I = false;
                    scrollSlidingTextTabStrip.setEnabled(true);
                    vz9 vz9Var = scrollSlidingTextTabStrip.b;
                    if (vz9Var != null) {
                        vz9Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                p7a p7aVar = (p7a) this.b;
                String str3 = p7aVar.e2;
                if (str3 != null) {
                    p7aVar.V0(p7aVar.i2, str3, false);
                    return;
                }
                return;
            case 28:
                x9a x9aVar = (x9a) this.b;
                x9aVar.a();
                RectF rectF = x9aVar.r;
                x9aVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                gl.e3(x9aVar.E, 1000L);
                return;
            default:
                bka bkaVar = (bka) this.b;
                qf0 qf0Var = bkaVar.b;
                if (qf0Var == null) {
                    qf0Var = new qf0(bkaVar, b);
                    bkaVar.b = qf0Var;
                }
                int i8 = bkaVar.c + 1;
                bkaVar.c = i8;
                qf0Var.b = i8;
                bkaVar.postDelayed(qf0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
        }
    }
}
