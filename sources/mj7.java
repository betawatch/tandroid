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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mj7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.User b2;
        int U;
        View m;
        int M;
        float f;
        int i;
        int i2;
        sd4 sd4Var;
        byte b = 4;
        switch (this.a) {
            case 0:
                ((sj7) this.b).X.animate().alpha(1.0f).setDuration(230L);
                return;
            case 1:
                sv7 sv7Var = (sv7) this.b;
                String str = sv7Var.d2;
                if (str != null) {
                    if (sv7Var.g2 >= 0) {
                        ConnectionsManager.getInstance(sv7Var.a).cancelRequest(sv7Var.g2, true);
                        sv7Var.g2 = -1;
                    }
                    Boolean bool = sv7Var.l2;
                    boolean z = bool != null && bool.booleanValue();
                    de5 de5Var = new de5((Object) sv7Var, (Object) str, (byte) 12);
                    int i3 = aee.w0;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = a03.r(i3).i0;
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        a03.r(i3).A(0L, false);
                    }
                    wp7 w1 = wp7.w1(i3);
                    String lowerCase = str.toLowerCase();
                    String N3 = an.N3(lowerCase);
                    if (arrayList2 != null) {
                        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                            TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i4);
                            if (tL_contact != null && (b2 = w1.b2(Long.valueOf(tL_contact.user_id))) != null && ((z || !b2.bot) && !nee.C(b2.id) && !nee.D(b2))) {
                                String lowerCase2 = nee.r(b2).toLowerCase();
                                String N32 = an.N3(lowerCase2);
                                if (lowerCase2.startsWith(lowerCase) || dd9.s(" ", lowerCase, lowerCase2) || N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                    arrayList.add(b2);
                                } else if (b2.usernames != null) {
                                    for (int i5 = 0; i5 < b2.usernames.size(); i5++) {
                                        uec uecVar = b2.usernames.get(i5);
                                        if (uecVar != null && uecVar.active) {
                                            String lowerCase3 = uecVar.username.toLowerCase();
                                            if (lowerCase3.startsWith(lowerCase) || dd9.s("_", lowerCase, lowerCase3) || lowerCase3.startsWith(N3) || lowerCase3.contains(" ".concat(N3))) {
                                                arrayList.add(b2);
                                            }
                                        }
                                    }
                                } else {
                                    String str2 = b2.username;
                                    if (str2 != null) {
                                        String lowerCase4 = str2.toLowerCase();
                                        if (lowerCase4.startsWith(lowerCase) || dd9.s("_", lowerCase, lowerCase4) || lowerCase4.startsWith(N3) || lowerCase4.contains(" ".concat(N3))) {
                                            arrayList.add(b2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    de5Var.a(arrayList);
                    return;
                }
                return;
            case 2:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
                if (musicPlayerService.a == null || MediaController.x().y0 == null) {
                    return;
                }
                if (MediaController.x().y0.j0 == -9223372036854775807L) {
                    an.i3(this, 500L);
                    return;
                }
                RemoteControlClient.MetadataEditor editMetadata = musicPlayerService.a.editMetadata(false);
                editMetadata.putLong(9, MediaController.x().y0.j0 * 1000);
                editMetadata.apply();
                musicPlayerService.a.setPlaybackState(MediaController.x().G() ? 2 : 3, Math.max(MediaController.x().y0.i0 * 1000, 100L), MediaController.x().G() ? 0.0f : 1.0f);
                return;
            case 3:
                a.b.sendBroadcast((Intent) this.b);
                return;
            case 4:
                cb4 cb4Var = ((rtb) this.b).n0;
                if (cb4Var instanceof ynd) {
                    ((ynd) cb4Var).getEditText();
                    return;
                }
                return;
            case 5:
                fd8 fd8Var = (fd8) this.b;
                if (fd8Var.n && fd8Var.isAttachedToWindow()) {
                    fd8Var.d();
                    fd8Var.postOnAnimation(this);
                    return;
                }
                return;
            case 6:
                ((ve8) this.b).d();
                return;
            case 7:
                fm8 fm8Var = (fm8) this.b;
                if (fm8Var.o1 && fm8Var.F0) {
                    gvb gvbVar = ((xub) fm8Var.u1).d;
                    gvbVar.o1 = false;
                    gvbVar.U();
                    return;
                }
                return;
            case 8:
                do8 do8Var = (do8) this.b;
                TextView textView = do8Var.b;
                textView.setTag(null);
                AnimatorSet animatorSet = new AnimatorSet();
                do8Var.d = animatorSet;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(do8Var.a, (Property<TextView, Float>) property, 1.0f));
                do8Var.d.setDuration(250L);
                do8Var.d.setInterpolator(new DecelerateInterpolator());
                do8Var.d.addListener(new v48(this, (byte) 11));
                do8Var.d.start();
                return;
            case 9:
                sx8 sx8Var = (sx8) this.b;
                mj7 mj7Var = sx8Var.C0;
                vx8 vx8Var = sx8Var.f0;
                if (vx8Var != null) {
                    EditTextBoldCursor editField = vx8Var.getEditField();
                    if (sx8Var.Y || editField == null || !sx8Var.X || sx8Var.c0 || an.D || an.E || !an.S1()) {
                        return;
                    }
                    editField.requestFocus();
                    an.J3(editField);
                    an.r(mj7Var);
                    an.i3(mj7Var, 100L);
                    return;
                }
                return;
            case 10:
                q09 q09Var = (q09) this.b;
                ArrayList arrayList3 = q09Var.r3;
                if (q09Var.y3) {
                    if (!arrayList3.isEmpty() && (U = RecyclerView.U((c29) w50.g(1, arrayList3))) >= 0 && (m = q09Var.j3.m(U + 1)) != null) {
                        q09Var.o3 = false;
                        q09Var.I1(m, true);
                        q09Var.C0(0, m.getTop() - ((q09Var.getMeasuredHeight() - m.getMeasuredHeight()) / 2), an.H);
                    }
                    q09Var.J1();
                    return;
                }
                return;
            case 11:
                ue9 ue9Var = (ue9) this.b;
                ue9Var.y = true;
                ValueAnimator valueAnimator = ue9Var.z;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ue9Var.x = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ue9Var.z = ofFloat;
                ofFloat.addUpdateListener(ue9Var.b0);
                ue9Var.z.setInterpolator(new LinearInterpolator());
                ue9Var.z.setDuration(150L);
                ue9Var.z.start();
                return;
            case 12:
                yf9 yf9Var = (yf9) this.b;
                CameraView cameraView = yf9Var.b;
                if (!yf9Var.l0 || cameraView == null) {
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
                    Bitmap bitmap = ((yf9) this.b).o0;
                    if (bitmap == null || bitmap.getWidth() != width || ((yf9) this.b).o0.getHeight() != height) {
                        ((yf9) this.b).o0 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    }
                    try {
                        textureView.getBitmap(((yf9) this.b).o0);
                        yf9 yf9Var2 = (yf9) this.b;
                        si4 f4 = yf9.f(yf9Var2.o0, yf9Var2.m0, yf9Var2.n0, yf9Var2.S);
                        if (f4 != null) {
                            an.h3(new s39(this, f4, (byte) 28));
                            return;
                        }
                    } catch (Throwable th) {
                        lk4.g(th, true);
                    }
                }
                if (((yf9) this.b).l0) {
                    ((yf9) this.b).k0.postDelayed(this, 150L);
                    return;
                }
                return;
            case 13:
                pn9 pn9Var = (pn9) this.b;
                w94 w94Var = pn9Var.j2;
                int[] iArr = pn9Var.o2;
                qx1 qx1Var = (qx1) w94Var.e;
                iArr[0] = (int) qx1Var.Y9;
                iArr[1] = qx1Var.kb;
                if (pn9Var.l2) {
                    M = -an.M(12.0f);
                    pn9Var.T0(0.0f, pn9Var.o2[0]);
                } else {
                    M = an.M(12.0f);
                    pn9Var.T0(0.0f, pn9Var.getMeasuredHeight() - pn9Var.o2[1]);
                }
                ((qx1) pn9Var.j2.e).E0.scrollBy(0, M);
                if (pn9Var.k2) {
                    an.h3(pn9Var.G2);
                    return;
                }
                return;
            case 14:
                wm9 wm9Var = (wm9) this.b;
                mj7 mj7Var2 = wm9Var.m0;
                if (wm9Var.n) {
                    an.r(mj7Var2);
                    an.i3(mj7Var2, 4000L);
                    return;
                } else {
                    wm9Var.b0 = false;
                    wm9Var.invalidate();
                    return;
                }
            case 15:
                uo9 uo9Var = (uo9) this.b;
                RecyclerView recyclerView = uo9Var.a;
                if (recyclerView != null) {
                    if (uo9Var.g) {
                        recyclerView.scrollBy(0, -uo9Var.i);
                        an.h3(this);
                        return;
                    } else {
                        if (uo9Var.h) {
                            recyclerView.scrollBy(0, uo9Var.i);
                            an.h3(this);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 16:
                ((el3) this.b).c();
                return;
            case 17:
                yq9 yq9Var = (yq9) this.b;
                if (!yq9Var.f || yq9Var.H.H) {
                    return;
                }
                yq9Var.a();
                GLES20.glBindFramebuffer(36160, 0);
                yq9 yq9Var2 = (yq9) this.b;
                GLES20.glViewport(0, 0, yq9Var2.n, yq9Var2.r);
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                cd8 cd8Var = ((yq9) this.b).H.c;
                if (cd8Var.r != null) {
                    if (cd8Var.D != null && cd8Var.F != null && cd8Var.E) {
                        GLES20.glBindFramebuffer(36160, 0);
                        fua fuaVar = (fua) cd8Var.r.get("videoBlur");
                        if (fuaVar != null) {
                            GLES20.glUseProgram(fuaVar.a);
                            GLES20.glUniformMatrix4fv(fuaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(cd8Var.y));
                            GLES20.glUniform1f(fuaVar.d("flipy"), 0.0f);
                            GLES20.glUniform1i(fuaVar.d("texture"), 0);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(3553, cd8Var.D.c());
                            GLES20.glTexParameteri(3553, 10241, 9729);
                            GLES20.glUniform1i(fuaVar.d("blured"), 1);
                            GLES20.glActiveTexture(33985);
                            uo0 uo0Var = cd8Var.F.m;
                            GLES20.glBindTexture(3553, uo0Var != null ? uo0Var.s[2] : -1);
                            if (cd8Var.b == null || !(cd8Var.i instanceof k31)) {
                                GLES20.glUniform1f(fuaVar.d("eraser"), 0.0f);
                            } else {
                                GLES20.glUniform1f(fuaVar.d("eraser"), 1.0f);
                                GLES20.glUniform1i(fuaVar.d("mask"), 2);
                                GLES20.glActiveTexture(33986);
                                GLES20.glBindTexture(3553, cd8Var.g());
                            }
                            GLES20.glBlendFunc(1, 0);
                            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) cd8Var.m);
                            GLES20.glEnableVertexAttribArray(0);
                            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) cd8Var.n);
                            GLES20.glEnableVertexAttribArray(1);
                            synchronized (cd8Var.F.h) {
                                GLES20.glDrawArrays(5, 0, 4);
                            }
                        }
                    }
                    if (cd8Var.b != null) {
                        cd8Var.n(cd8Var.g(), cd8Var.b, (1.0f - (cd8Var.I * 0.5f)) - (cd8Var.J * 0.5f));
                    } else if (cd8Var.c != null) {
                        cd8Var.o(cd8Var.j(), cd8Var.g(), cd8Var.c, 1.0f);
                    } else {
                        int j = cd8Var.j();
                        f = 0.5f;
                        fua fuaVar2 = (fua) cd8Var.r.get(cd8Var.G ? "maskingBlit" : "blit");
                        if (j != 0 && fuaVar2 != null) {
                            GLES20.glUseProgram(fuaVar2.a);
                            GLES20.glUniformMatrix4fv(fuaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(cd8Var.y));
                            GLES20.glUniform1f(fuaVar2.d("alpha"), 1.0f);
                            if (cd8Var.G) {
                                GLES20.glUniform1i(fuaVar2.d("texture"), 1);
                                GLES20.glUniform1i(fuaVar2.d("mask"), 0);
                                GLES20.glUniform1f(fuaVar2.d("preview"), 0.4f);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, j);
                                GLES20.glActiveTexture(33985);
                                GLES20.glBindTexture(3553, cd8Var.l.c());
                            } else {
                                GLES20.glUniform1i(fuaVar2.d("texture"), 0);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, j);
                            }
                            GLES20.glBlendFunc(1, 771);
                            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) cd8Var.m);
                            GLES20.glEnableVertexAttribArray(0);
                            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) cd8Var.n);
                            GLES20.glEnableVertexAttribArray(1);
                            GLES20.glDrawArrays(5, 0, 4);
                            g9h.a();
                        }
                        i = cd8Var.q;
                        if (i != 0 && cd8Var.d != null && cd8Var.I > 0.0f) {
                            cd8Var.o(i, cd8Var.g(), cd8Var.d, (cd8Var.J * f) + (cd8Var.I * f));
                        }
                    }
                    f = 0.5f;
                    i = cd8Var.q;
                    if (i != 0) {
                        cd8Var.o(i, cd8Var.g(), cd8Var.d, (cd8Var.J * f) + (cd8Var.I * f));
                    }
                }
                GLES20.glBlendFunc(1, 771);
                yq9 yq9Var3 = (yq9) this.b;
                yq9Var3.b.eglSwapBuffers(yq9Var3.c, yq9Var3.e);
                ar9 ar9Var = ((yq9) this.b).H;
                if (!ar9Var.s) {
                    ar9Var.s = true;
                    an.h3(new e89(this, (byte) 22));
                }
                if (((yq9) this.b).h) {
                    return;
                }
                ((yq9) this.b).h = true;
                return;
            case 18:
                ((mv9) this.b).j();
                return;
            case 19:
                u0a u0aVar = (u0a) this.b;
                OverScroller overScroller = u0aVar.s0;
                if (overScroller == null || u0aVar.b0 == null || !overScroller.computeScrollOffset()) {
                    return;
                }
                int currX = u0aVar.s0.getCurrX();
                i2 = currX >= 0 ? currX : 0;
                int i6 = u0aVar.i0;
                if (i2 > i6) {
                    i2 = i6;
                }
                if (i2 != u0aVar.j0) {
                    u0aVar.j0 = i2;
                    u0aVar.b0.invalidate();
                }
                if (u0aVar.s0.isFinished()) {
                    return;
                }
                u0aVar.b0.postOnAnimation(this);
                return;
            case 20:
                x0a x0aVar = (x0a) this.b;
                OverScroller overScroller2 = x0aVar.A0;
                if (overScroller2 == null || x0aVar.b0 == null || !overScroller2.computeScrollOffset()) {
                    return;
                }
                int currX2 = x0aVar.A0.getCurrX();
                i2 = currX2 >= 0 ? currX2 : 0;
                int i7 = x0aVar.g0;
                if (i2 > i7) {
                    i2 = i7;
                }
                if (i2 != x0aVar.h0) {
                    x0aVar.h0 = i2;
                    x0aVar.a0(x0aVar.Y, x0aVar.Z, x0aVar.a0);
                    x0aVar.b0.invalidate();
                }
                if (x0aVar.A0.isFinished()) {
                    return;
                }
                x0aVar.b0.postOnAnimation(this);
                return;
            case 21:
                c1a c1aVar = (c1a) this.b;
                OverScroller overScroller3 = c1aVar.E0;
                if (overScroller3 == null || c1aVar.b0 == null || !overScroller3.computeScrollOffset()) {
                    return;
                }
                int currX3 = c1aVar.E0.getCurrX();
                i2 = currX3 >= 0 ? currX3 : 0;
                int i8 = c1aVar.n0;
                if (i2 > i8) {
                    i2 = i8;
                }
                if (i2 != c1aVar.o0) {
                    c1aVar.o0 = i2;
                    c1aVar.a0(c1aVar.Y, c1aVar.Z, c1aVar.a0);
                    c1aVar.k0();
                }
                if (c1aVar.E0.isFinished()) {
                    return;
                }
                c1aVar.b0.postOnAnimation(this);
                return;
            case 22:
                y5a y5aVar = (y5a) this.b;
                if (y5aVar.l0 == 5 && (sd4Var = y5aVar.e0) != null && y5aVar.E) {
                    long j2 = sd4Var.j();
                    long j3 = y5aVar.S;
                    if (j2 < j3 || j2 >= y5aVar.T) {
                        y5aVar.e0.l1(j3);
                    }
                    y5aVar.d.getClass();
                    y5aVar.i.postDelayed(this, 33L);
                    return;
                }
                return;
            case 23:
                d8a d8aVar = (d8a) this.b;
                fu8 fu8Var = d8aVar.e;
                if (fu8Var != null) {
                    if (!d8aVar.b.a(d8aVar.s)) {
                        b8a b8aVar = d8aVar.h;
                        if (b8aVar == null) {
                            b8aVar = new b8a();
                            d8aVar.h = b8aVar;
                        }
                        VideoFrame videoFrame = b8aVar.b;
                        if (videoFrame != null) {
                            fu8Var.onFrame(videoFrame);
                        }
                    }
                    an.i3(this, 500L);
                    return;
                }
                return;
            case 24:
                c8a c8aVar = (c8a) this.b;
                c8aVar.a();
                if (c8aVar.b) {
                    an.i3(this, 500L);
                    return;
                }
                return;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) this.b;
                if (scrollSlidingTextTabStrip.L) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f5 = (elapsedRealtime / scrollSlidingTextTabStrip.f0) + scrollSlidingTextTabStrip.W;
                    scrollSlidingTextTabStrip.W = f5;
                    scrollSlidingTextTabStrip.setAnimationIdicatorProgress(scrollSlidingTextTabStrip.R.getInterpolation(f5));
                    float f6 = scrollSlidingTextTabStrip.W;
                    if (f6 > 1.0f) {
                        scrollSlidingTextTabStrip.W = 1.0f;
                        f6 = 1.0f;
                    }
                    if (f6 < 1.0f) {
                        an.h3(scrollSlidingTextTabStrip.h0);
                        return;
                    }
                    scrollSlidingTextTabStrip.L = false;
                    scrollSlidingTextTabStrip.setEnabled(true);
                    yba ybaVar = scrollSlidingTextTabStrip.b;
                    if (ybaVar != null) {
                        ybaVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                yja yjaVar = (yja) this.b;
                String str3 = yjaVar.h2;
                if (str3 != null) {
                    yjaVar.W0(yjaVar.l2, str3, false);
                    return;
                }
                return;
            case 27:
                gma gmaVar = (gma) this.b;
                gmaVar.a();
                RectF rectF = gmaVar.r;
                gmaVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                an.i3(gmaVar.H, 1000L);
                return;
            case 28:
                uwa uwaVar = (uwa) this.b;
                yh0 yh0Var = uwaVar.b;
                if (yh0Var == null) {
                    yh0Var = new yh0(uwaVar, b);
                    uwaVar.b = yh0Var;
                }
                int i9 = uwaVar.c + 1;
                uwaVar.c = i9;
                yh0Var.b = i9;
                uwaVar.postDelayed(yh0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            default:
                n1b n1bVar = (n1b) this.b;
                RectF rectF2 = n1bVar.s;
                n1bVar.invalidate(((int) rectF2.left) - 5, ((int) rectF2.top) - 5, ((int) rectF2.right) + 5, ((int) rectF2.bottom) + 5);
                an.i3(n1bVar.J, 1000L);
                return;
        }
    }
}
