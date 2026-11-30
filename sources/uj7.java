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
import android.view.ViewPropertyAnimator;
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
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.Components.ShutterButton;
import org.telegram.ui.LaunchActivity;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class uj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uj7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v152, types: [l52] */
    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.User X1;
        int S;
        View m;
        int M;
        float f;
        int i;
        b74 b74Var;
        byte b = 4;
        switch (this.a) {
            case 0:
                zj7 zj7Var = (zj7) this.b;
                String str = zj7Var.e2;
                if (str != null) {
                    if (zj7Var.h2 >= 0) {
                        ConnectionsManager.getInstance(zj7Var.a).cancelRequest(zj7Var.h2, true);
                        zj7Var.h2 = -1;
                    }
                    Boolean bool = zj7Var.m2;
                    r3 = (bool == null || !bool.booleanValue()) ? (byte) 0 : (byte) 1;
                    s45 s45Var = new s45(zj7Var, str, (byte) 8);
                    int i2 = pdc.t0;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = uv2.r(i2).f0;
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        uv2.r(i2).A(0L, false);
                    }
                    ce7 s1 = ce7.s1(i2);
                    String lowerCase = str.toLowerCase();
                    String J3 = gl.J3(lowerCase);
                    if (arrayList2 != null) {
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i3);
                            if (tL_contact != null && (X1 = s1.X1(Long.valueOf(tL_contact.user_id))) != null && ((r3 != 0 || !X1.bot) && !cec.C(X1.id) && !cec.D(X1))) {
                                String lowerCase2 = cec.r(X1).toLowerCase();
                                String J32 = gl.J3(lowerCase2);
                                if (lowerCase2.startsWith(lowerCase) || ck9.t(" ", lowerCase, lowerCase2) || J32.startsWith(J3) || J32.contains(" ".concat(J3))) {
                                    arrayList.add(X1);
                                } else if (X1.usernames != null) {
                                    for (int i4 = 0; i4 < X1.usernames.size(); i4++) {
                                        TLRPC.TL_username tL_username = X1.usernames.get(i4);
                                        if (tL_username != null && tL_username.active) {
                                            String lowerCase3 = tL_username.username.toLowerCase();
                                            if (lowerCase3.startsWith(lowerCase) || ck9.t("_", lowerCase, lowerCase3) || lowerCase3.startsWith(J3) || lowerCase3.contains(" ".concat(J3))) {
                                                arrayList.add(X1);
                                            }
                                        }
                                    }
                                } else {
                                    String str2 = X1.username;
                                    if (str2 != null) {
                                        String lowerCase4 = str2.toLowerCase();
                                        if (lowerCase4.startsWith(lowerCase) || ck9.t("_", lowerCase, lowerCase4) || lowerCase4.startsWith(J3) || lowerCase4.contains(" ".concat(J3))) {
                                            arrayList.add(X1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    s45Var.a(arrayList);
                    return;
                }
                return;
            case 1:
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
                musicPlayerService.a.setPlaybackState(MediaController.z().G() ? 2 : 3, Math.max(MediaController.z().v0.i0 * 1000, 100L), MediaController.z().G() ? 0.0f : 1.0f);
                return;
            case 2:
                a.b.sendBroadcast((Intent) this.b);
                return;
            case 3:
                q44 q44Var = ((ndb) this.b).t0;
                if (q44Var instanceof hob) {
                    ((hob) q44Var).getEditText();
                    return;
                }
                return;
            case 4:
                nz7 nz7Var = (nz7) this.b;
                if (nz7Var.n && nz7Var.isAttachedToWindow()) {
                    nz7Var.d();
                    nz7Var.postOnAnimation(this);
                    return;
                }
                return;
            case 5:
                ((e18) this.b).d();
                return;
            case 6:
                m88 m88Var = (m88) this.b;
                if (m88Var.u1 && m88Var.L0) {
                    cfb cfbVar = ((teb) m88Var.A1).d;
                    cfbVar.l1 = false;
                    cfbVar.U();
                    return;
                }
                return;
            case 7:
                ma8 ma8Var = (ma8) this.b;
                TextView textView = ma8Var.b;
                textView.setTag(null);
                AnimatorSet animatorSet = new AnimatorSet();
                ma8Var.d = animatorSet;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(ma8Var.a, (Property<TextView, Float>) property, 1.0f));
                ma8Var.d.setDuration(250L);
                ma8Var.d.setInterpolator(new DecelerateInterpolator());
                ma8Var.d.addListener(new la8(this, r4));
                ma8Var.d.start();
                return;
            case 8:
                yj8 yj8Var = (yj8) this.b;
                uj7 uj7Var = yj8Var.z0;
                bk8 bk8Var = yj8Var.c0;
                if (bk8Var != null) {
                    EditTextBoldCursor editField = bk8Var.getEditField();
                    if (yj8Var.V || editField == null || !yj8Var.U || yj8Var.Z || gl.D || gl.E || !gl.P1()) {
                        return;
                    }
                    editField.requestFocus();
                    gl.F3(editField);
                    gl.r(uj7Var);
                    gl.e3(uj7Var, 100L);
                    return;
                }
                return;
            case 9:
                um8 um8Var = (um8) this.b;
                ArrayList arrayList3 = um8Var.o3;
                if (um8Var.v3) {
                    if (!arrayList3.isEmpty() && (S = RecyclerView.S((ho8) b00.g(1, arrayList3))) >= 0 && (m = um8Var.g3.m(S + 1)) != null) {
                        um8Var.l3 = false;
                        um8Var.C1(m, true);
                        um8Var.z0(0, m.getTop() - ((um8Var.getMeasuredHeight() - m.getMeasuredHeight()) / 2), gl.H);
                    }
                    um8Var.D1();
                    return;
                }
                return;
            case 10:
                m09 m09Var = (m09) this.b;
                m09Var.y = true;
                ValueAnimator valueAnimator = m09Var.z;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                m09Var.x = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                m09Var.z = ofFloat;
                ofFloat.addUpdateListener(m09Var.b0);
                m09Var.z.setInterpolator(new LinearInterpolator());
                m09Var.z.setDuration(150L);
                m09Var.z.start();
                return;
            case 11:
                q19 q19Var = (q19) this.b;
                CameraView cameraView = q19Var.b;
                if (!q19Var.i0 || cameraView == null) {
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
                    Bitmap bitmap = ((q19) this.b).l0;
                    if (bitmap == null || bitmap.getWidth() != width || ((q19) this.b).l0.getHeight() != height) {
                        ((q19) this.b).l0 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    }
                    try {
                        textureView.getBitmap(((q19) this.b).l0);
                        q19 q19Var2 = (q19) this.b;
                        vn4 f4 = q19.f(q19Var2.l0, q19Var2.j0, q19Var2.k0, q19Var2.P);
                        if (f4 != null) {
                            gl.d3(new wp8(this, f4, (byte) 28));
                            return;
                        }
                    } catch (Throwable th) {
                        yc4.g(th, true);
                    }
                }
                if (((q19) this.b).i0) {
                    ((q19) this.b).h0.postDelayed(this, 150L);
                    return;
                }
                return;
            case 12:
                l99 l99Var = (l99) this.b;
                l34 l34Var = l99Var.g2;
                int[] iArr = l99Var.l2;
                cv1 cv1Var = (cv1) l34Var.d;
                iArr[0] = (int) cv1Var.Q9;
                iArr[1] = cv1Var.Za;
                if (l99Var.i2) {
                    M = -gl.M(12.0f);
                    l99Var.P0(0.0f, l99Var.l2[0]);
                } else {
                    M = gl.M(12.0f);
                    l99Var.P0(0.0f, l99Var.getMeasuredHeight() - l99Var.l2[1]);
                }
                ((cv1) l99Var.g2.d).A0.scrollBy(0, M);
                if (l99Var.h2) {
                    gl.d3(l99Var.D2);
                    return;
                }
                return;
            case 13:
                s89 s89Var = (s89) this.b;
                uj7 uj7Var2 = s89Var.j0;
                if (s89Var.n) {
                    gl.r(uj7Var2);
                    gl.e3(uj7Var2, 4000L);
                    return;
                } else {
                    s89Var.V = false;
                    s89Var.invalidate();
                    return;
                }
            case 14:
                ra9 ra9Var = (ra9) this.b;
                RecyclerView recyclerView = ra9Var.a;
                if (recyclerView != null) {
                    if (ra9Var.g) {
                        recyclerView.scrollBy(0, -ra9Var.i);
                        gl.d3(this);
                        return;
                    } else {
                        if (ra9Var.h) {
                            recyclerView.scrollBy(0, ra9Var.i);
                            gl.d3(this);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 15:
                ((hf3) this.b).c();
                return;
            case 16:
                vc9 vc9Var = (vc9) this.b;
                if (!vc9Var.f || vc9Var.E.E) {
                    return;
                }
                vc9Var.a();
                GLES20.glBindFramebuffer(36160, 0);
                vc9 vc9Var2 = (vc9) this.b;
                GLES20.glViewport(0, 0, vc9Var2.n, vc9Var2.r);
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                kz7 kz7Var = ((vc9) this.b).E.c;
                if (kz7Var.r != null) {
                    if (kz7Var.D != null && kz7Var.F != null && kz7Var.E) {
                        GLES20.glBindFramebuffer(36160, 0);
                        cfa cfaVar = (cfa) kz7Var.r.get("videoBlur");
                        if (cfaVar != null) {
                            GLES20.glUseProgram(cfaVar.a);
                            GLES20.glUniformMatrix4fv(cfaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(kz7Var.y));
                            GLES20.glUniform1f(cfaVar.d("flipy"), 0.0f);
                            GLES20.glUniform1i(cfaVar.d("texture"), 0);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(3553, kz7Var.D.c());
                            GLES20.glTexParameteri(3553, 10241, 9729);
                            GLES20.glUniform1i(cfaVar.d("blured"), 1);
                            GLES20.glActiveTexture(33985);
                            yl0 yl0Var = kz7Var.F.m;
                            GLES20.glBindTexture(3553, yl0Var != null ? yl0Var.s[2] : -1);
                            if (kz7Var.b == null || !(kz7Var.i instanceof s01)) {
                                GLES20.glUniform1f(cfaVar.d("eraser"), 0.0f);
                            } else {
                                GLES20.glUniform1f(cfaVar.d("eraser"), 1.0f);
                                GLES20.glUniform1i(cfaVar.d("mask"), 2);
                                GLES20.glActiveTexture(33986);
                                GLES20.glBindTexture(3553, kz7Var.g());
                            }
                            GLES20.glBlendFunc(1, 0);
                            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) kz7Var.m);
                            GLES20.glEnableVertexAttribArray(0);
                            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) kz7Var.n);
                            GLES20.glEnableVertexAttribArray(1);
                            synchronized (kz7Var.F.h) {
                                GLES20.glDrawArrays(5, 0, 4);
                            }
                        }
                    }
                    if (kz7Var.b != null) {
                        kz7Var.n(kz7Var.g(), kz7Var.b, (1.0f - (kz7Var.I * 0.5f)) - (kz7Var.J * 0.5f));
                    } else if (kz7Var.c != null) {
                        kz7Var.o(kz7Var.j(), kz7Var.g(), kz7Var.c, 1.0f);
                    } else {
                        int j = kz7Var.j();
                        f = 0.5f;
                        cfa cfaVar2 = (cfa) kz7Var.r.get(kz7Var.G ? "maskingBlit" : "blit");
                        if (j != 0 && cfaVar2 != null) {
                            GLES20.glUseProgram(cfaVar2.a);
                            GLES20.glUniformMatrix4fv(cfaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(kz7Var.y));
                            GLES20.glUniform1f(cfaVar2.d("alpha"), 1.0f);
                            if (kz7Var.G) {
                                GLES20.glUniform1i(cfaVar2.d("texture"), 1);
                                GLES20.glUniform1i(cfaVar2.d("mask"), 0);
                                GLES20.glUniform1f(cfaVar2.d("preview"), 0.4f);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, j);
                                GLES20.glActiveTexture(33985);
                                GLES20.glBindTexture(3553, kz7Var.l.c());
                            } else {
                                GLES20.glUniform1i(cfaVar2.d("texture"), 0);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, j);
                            }
                            GLES20.glBlendFunc(1, 771);
                            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) kz7Var.m);
                            GLES20.glEnableVertexAttribArray(0);
                            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) kz7Var.n);
                            GLES20.glEnableVertexAttribArray(1);
                            GLES20.glDrawArrays(5, 0, 4);
                            i5f.a();
                        }
                        i = kz7Var.q;
                        if (i != 0 && kz7Var.d != null && kz7Var.I > 0.0f) {
                            kz7Var.o(i, kz7Var.g(), kz7Var.d, (kz7Var.J * f) + (kz7Var.I * f));
                        }
                    }
                    f = 0.5f;
                    i = kz7Var.q;
                    if (i != 0) {
                        kz7Var.o(i, kz7Var.g(), kz7Var.d, (kz7Var.J * f) + (kz7Var.I * f));
                    }
                }
                GLES20.glBlendFunc(1, 771);
                vc9 vc9Var3 = (vc9) this.b;
                vc9Var3.b.eglSwapBuffers(vc9Var3.c, vc9Var3.e);
                xc9 xc9Var = ((vc9) this.b).E;
                if (!xc9Var.s) {
                    xc9Var.s = true;
                    gl.d3(new d89(this, (byte) 3));
                }
                if (((vc9) this.b).h) {
                    return;
                }
                ((vc9) this.b).h = true;
                return;
            case 17:
                ((ph9) this.b).h();
                return;
            case 18:
                wm9 wm9Var = (wm9) this.b;
                OverScroller overScroller = wm9Var.n0;
                if (overScroller == null || wm9Var.W == null || !overScroller.computeScrollOffset()) {
                    return;
                }
                int currX = wm9Var.n0.getCurrX();
                r4 = currX >= 0 ? currX : (byte) 0;
                int i5 = wm9Var.d0;
                if (r4 > i5) {
                    r4 = i5;
                }
                if (r4 != wm9Var.e0) {
                    wm9Var.e0 = r4;
                    wm9Var.W.invalidate();
                }
                if (wm9Var.n0.isFinished()) {
                    return;
                }
                wm9Var.W.postOnAnimation(this);
                return;
            case 19:
                zm9 zm9Var = (zm9) this.b;
                OverScroller overScroller2 = zm9Var.v0;
                if (overScroller2 == null || zm9Var.W == null || !overScroller2.computeScrollOffset()) {
                    return;
                }
                int currX2 = zm9Var.v0.getCurrX();
                r4 = currX2 >= 0 ? currX2 : (byte) 0;
                int i6 = zm9Var.b0;
                if (r4 > i6) {
                    r4 = i6;
                }
                if (r4 != zm9Var.c0) {
                    zm9Var.c0 = r4;
                    zm9Var.Y(zm9Var.T, zm9Var.U, zm9Var.V);
                    zm9Var.W.invalidate();
                }
                if (zm9Var.v0.isFinished()) {
                    return;
                }
                zm9Var.W.postOnAnimation(this);
                return;
            case 20:
                en9 en9Var = (en9) this.b;
                OverScroller overScroller3 = en9Var.z0;
                if (overScroller3 == null || en9Var.W == null || !overScroller3.computeScrollOffset()) {
                    return;
                }
                int currX3 = en9Var.z0.getCurrX();
                r4 = currX3 >= 0 ? currX3 : (byte) 0;
                int i7 = en9Var.i0;
                if (r4 > i7) {
                    r4 = i7;
                }
                if (r4 != en9Var.j0) {
                    en9Var.j0 = r4;
                    en9Var.Y(en9Var.T, en9Var.U, en9Var.V);
                    en9Var.W.invalidate();
                }
                if (en9Var.z0.isFinished()) {
                    return;
                }
                en9Var.W.postOnAnimation(this);
                return;
            case 21:
                tr9 tr9Var = (tr9) this.b;
                if (tr9Var.b0 == 5 && (b74Var = tr9Var.X) != null && tr9Var.A) {
                    long k = b74Var.k();
                    long j2 = tr9Var.L;
                    if (k < j2 || k >= tr9Var.M) {
                        tr9Var.X.k1(j2);
                    }
                    tr9Var.d.getClass();
                    tr9Var.i.postDelayed(this, 33L);
                    return;
                }
                return;
            case 22:
                st9 st9Var = (st9) this.b;
                mg8 mg8Var = st9Var.e;
                if (mg8Var != null) {
                    if (!st9Var.b.a(st9Var.s)) {
                        qt9 qt9Var = st9Var.h;
                        if (qt9Var == null) {
                            qt9Var = new qt9();
                            st9Var.h = qt9Var;
                        }
                        VideoFrame videoFrame = qt9Var.b;
                        if (videoFrame != null) {
                            mg8Var.onFrame(videoFrame);
                        }
                    }
                    gl.e3(this, 500L);
                    return;
                }
                return;
            case 23:
                rt9 rt9Var = (rt9) this.b;
                rt9Var.a();
                if (rt9Var.b) {
                    gl.e3(this, 500L);
                    return;
                }
                return;
            case 24:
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
                    lx9 lx9Var = scrollSlidingTextTabStrip.b;
                    if (lx9Var != null) {
                        lx9Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                e5a e5aVar = (e5a) this.b;
                String str3 = e5aVar.i2;
                if (str3 != null) {
                    e5aVar.b1(e5aVar.m2, str3, false);
                    return;
                }
                return;
            case 26:
                m7a m7aVar = (m7a) this.b;
                m7aVar.a();
                RectF rectF = m7aVar.r;
                m7aVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                gl.e3(m7aVar.E, 1000L);
                return;
            case 27:
                pha phaVar = (pha) this.b;
                gf0 gf0Var = phaVar.b;
                if (gf0Var == null) {
                    gf0Var = new gf0(phaVar, b);
                    phaVar.b = gf0Var;
                }
                int i8 = phaVar.c + 1;
                phaVar.c = i8;
                gf0Var.b = i8;
                phaVar.postDelayed(gf0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            case 28:
                mma mmaVar = (mma) this.b;
                RectF rectF2 = mmaVar.s;
                mmaVar.invalidate(((int) rectF2.left) - 5, ((int) rectF2.top) - 5, ((int) rectF2.right) + 5, ((int) rectF2.bottom) + 5);
                gl.e3(mmaVar.G, 1000L);
                return;
            default:
                ShutterButton shutterButton = (ShutterButton) this.b;
                cna cnaVar = shutterButton.e;
                if (cnaVar != null) {
                    final m52 m52Var = (m52) cnaVar;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = m52Var.e;
                    s12 s12Var = chatAttachAlertPhotoLayout.b;
                    v52 v52Var = chatAttachAlertPhotoLayout.S;
                    byte b2 = s12Var.N2;
                    e eVar = s12Var.Z1;
                    if ((b2 == 2 || (eVar instanceof cv1)) && !chatAttachAlertPhotoLayout.t0 && !s12Var.P1 && chatAttachAlertPhotoLayout.Q != null && !s12Var.A1) {
                        if (eVar == null) {
                            eVar = LaunchActivity.Q();
                        }
                        if (eVar != null && eVar.getParentActivity() != null) {
                            if (!chatAttachAlertPhotoLayout.x0) {
                                mqb.x(null, 2131749301, new e31(chatAttachAlertPhotoLayout.Q, m52Var.c), null);
                            } else {
                                if (chatAttachAlertPhotoLayout.getContext().checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
                                    for (int i9 = 0; i9 < 2; i9++) {
                                        chatAttachAlertPhotoLayout.T[i9].animate().alpha(0.0f).translationX(gl.M(30.0f)).setDuration(150L).setInterpolator(t43.f).start();
                                    }
                                    ViewPropertyAnimator duration = chatAttachAlertPhotoLayout.s0.animate().alpha(0.0f).translationX(-gl.M(30.0f)).setDuration(150L);
                                    t43 t43Var = t43.f;
                                    duration.setInterpolator(t43Var).start();
                                    chatAttachAlertPhotoLayout.r0.animate().alpha(0.0f).setDuration(150L).setInterpolator(t43Var).start();
                                    e eVar2 = s12Var.Z1;
                                    m52Var.a = gl.t0((eVar2 instanceof cv1) && ((cv1) eVar2).y());
                                    gl.S3(v52Var, true);
                                    v52Var.setText(gl.h0(0, true, false));
                                    chatAttachAlertPhotoLayout.h0 = 0;
                                    chatAttachAlertPhotoLayout.i0 = new Runnable() { // from class: l52
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = r2;
                                            m52 m52Var2 = m52Var;
                                            switch (b3) {
                                                case 0:
                                                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = m52Var2.e;
                                                    if (chatAttachAlertPhotoLayout2.i0 != null) {
                                                        int i10 = chatAttachAlertPhotoLayout2.h0 + 1;
                                                        chatAttachAlertPhotoLayout2.h0 = i10;
                                                        chatAttachAlertPhotoLayout2.S.setText(gl.h0(i10, true, false));
                                                        gl.e3(chatAttachAlertPhotoLayout2.i0, 1000L);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    gl.e3(m52Var2.e.i0, 1000L);
                                                    break;
                                            }
                                        }
                                    };
                                    gl.e2(eVar.getParentActivity());
                                    CameraController.getInstance().recordVideo(chatAttachAlertPhotoLayout.Q.getCameraSessionObject(), m52Var.a, s12Var.N2 != 0, new td1((Object) m52Var, (byte) 17), new Runnable() { // from class: l52
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = r2;
                                            m52 m52Var2 = m52Var;
                                            switch (b3) {
                                                case 0:
                                                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = m52Var2.e;
                                                    if (chatAttachAlertPhotoLayout2.i0 != null) {
                                                        int i10 = chatAttachAlertPhotoLayout2.h0 + 1;
                                                        chatAttachAlertPhotoLayout2.h0 = i10;
                                                        chatAttachAlertPhotoLayout2.S.setText(gl.h0(i10, true, false));
                                                        gl.e3(chatAttachAlertPhotoLayout2.i0, 1000L);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    gl.e3(m52Var2.e.i0, 1000L);
                                                    break;
                                            }
                                        }
                                    }, chatAttachAlertPhotoLayout.Q);
                                    chatAttachAlertPhotoLayout.l0.a(dna.b);
                                    chatAttachAlertPhotoLayout.Q.runHaptic();
                                    return;
                                }
                                chatAttachAlertPhotoLayout.R0 = true;
                                eVar.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 21);
                            }
                        }
                    }
                    shutterButton.w = false;
                    return;
                }
                return;
        }
    }
}
