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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class hd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hd7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.User X1;
        int T;
        View m;
        int M;
        float f;
        int i;
        int i2;
        r94 r94Var;
        byte b = 4;
        switch (this.a) {
            case 0:
                ((md7) this.b).U.animate().alpha(1.0f).setDuration(230L);
                return;
            case 1:
                cp7 cp7Var = (cp7) this.b;
                String str = cp7Var.a2;
                if (str != null) {
                    if (cp7Var.d2 >= 0) {
                        ConnectionsManager.getInstance(cp7Var.a).cancelRequest(cp7Var.d2, true);
                        cp7Var.d2 = -1;
                    }
                    Boolean bool = cp7Var.i2;
                    boolean z = bool != null && bool.booleanValue();
                    m85 m85Var = new m85(cp7Var, str, (byte) 11);
                    int i3 = glc.t0;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = by2.r(i3).f0;
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        by2.r(i3).A(0L, false);
                    }
                    mj7 s1 = mj7.s1(i3);
                    String lowerCase = str.toLowerCase();
                    String L3 = bm.L3(lowerCase);
                    if (arrayList2 != null) {
                        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                            TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i4);
                            if (tL_contact != null && (X1 = s1.X1(Long.valueOf(tL_contact.user_id))) != null && ((z || !X1.bot) && !tlc.C(X1.id) && !tlc.D(X1))) {
                                String lowerCase2 = tlc.r(X1).toLowerCase();
                                String L32 = bm.L3(lowerCase2);
                                if (lowerCase2.startsWith(lowerCase) || qs9.s(" ", lowerCase, lowerCase2) || L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                                    arrayList.add(X1);
                                } else if (X1.usernames != null) {
                                    for (int i5 = 0; i5 < X1.usernames.size(); i5++) {
                                        TLRPC.TL_username tL_username = X1.usernames.get(i5);
                                        if (tL_username != null && tL_username.active) {
                                            String lowerCase3 = tL_username.username.toLowerCase();
                                            if (lowerCase3.startsWith(lowerCase) || qs9.s("_", lowerCase, lowerCase3) || lowerCase3.startsWith(L3) || lowerCase3.contains(" ".concat(L3))) {
                                                arrayList.add(X1);
                                            }
                                        }
                                    }
                                } else {
                                    String str2 = X1.username;
                                    if (str2 != null) {
                                        String lowerCase4 = str2.toLowerCase();
                                        if (lowerCase4.startsWith(lowerCase) || qs9.s("_", lowerCase, lowerCase4) || lowerCase4.startsWith(L3) || lowerCase4.contains(" ".concat(L3))) {
                                            arrayList.add(X1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    m85Var.a(arrayList);
                    return;
                }
                return;
            case 2:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
                if (musicPlayerService.a == null || MediaController.y().v0 == null) {
                    return;
                }
                if (MediaController.y().v0.j0 == -9223372036854775807L) {
                    bm.g3(this, 500L);
                    return;
                }
                RemoteControlClient.MetadataEditor editMetadata = musicPlayerService.a.editMetadata(false);
                editMetadata.putLong(9, MediaController.y().v0.j0 * 1000);
                editMetadata.apply();
                musicPlayerService.a.setPlaybackState(MediaController.y().G() ? 2 : 3, Math.max(MediaController.y().v0.i0 * 1000, 100L), MediaController.y().G() ? 0.0f : 1.0f);
                return;
            case 3:
                a.b.sendBroadcast((Intent) this.b);
                return;
            case 4:
                h74 h74Var = ((blb) this.b).k0;
                if (h74Var instanceof yvb) {
                    ((yvb) h74Var).getEditText();
                    return;
                }
                return;
            case 5:
                f68 f68Var = (f68) this.b;
                if (f68Var.n && f68Var.isAttachedToWindow()) {
                    f68Var.d();
                    f68Var.postOnAnimation(this);
                    return;
                }
                return;
            case 6:
                ((u78) this.b).d();
                return;
            case 7:
                ff8 ff8Var = (ff8) this.b;
                if (ff8Var.l1 && ff8Var.C0) {
                    qmb qmbVar = ((hmb) ff8Var.r1).d;
                    qmbVar.l1 = false;
                    qmbVar.U();
                    return;
                }
                return;
            case 8:
                dh8 dh8Var = (dh8) this.b;
                TextView textView = dh8Var.b;
                textView.setTag(null);
                AnimatorSet animatorSet = new AnimatorSet();
                dh8Var.d = animatorSet;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(dh8Var.a, (Property<TextView, Float>) property, 1.0f));
                dh8Var.d.setDuration(250L);
                dh8Var.d.setInterpolator(new DecelerateInterpolator());
                dh8Var.d.addListener(new c48(this, (byte) 9));
                dh8Var.d.start();
                return;
            case 9:
                rq8 rq8Var = (rq8) this.b;
                hd7 hd7Var = rq8Var.z0;
                uq8 uq8Var = rq8Var.c0;
                if (uq8Var != null) {
                    EditTextBoldCursor editField = uq8Var.getEditField();
                    if (rq8Var.V || editField == null || !rq8Var.U || rq8Var.Z || bm.D || bm.E || !bm.R1()) {
                        return;
                    }
                    editField.requestFocus();
                    bm.H3(editField);
                    bm.r(hd7Var);
                    bm.g3(hd7Var, 100L);
                    return;
                }
                return;
            case 10:
                mt8 mt8Var = (mt8) this.b;
                ArrayList arrayList3 = mt8Var.p3;
                if (mt8Var.w3) {
                    if (!arrayList3.isEmpty() && (T = RecyclerView.T((zu8) o40.h(1, arrayList3))) >= 0 && (m = mt8Var.h3.m(T + 1)) != null) {
                        mt8Var.m3 = false;
                        mt8Var.G1(m, true);
                        mt8Var.B0(0, m.getTop() - ((mt8Var.getMeasuredHeight() - m.getMeasuredHeight()) / 2), bm.H);
                    }
                    mt8Var.H1();
                    return;
                }
                return;
            case 11:
                l79 l79Var = (l79) this.b;
                l79Var.y = true;
                ValueAnimator valueAnimator = l79Var.z;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                l79Var.x = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                l79Var.z = ofFloat;
                ofFloat.addUpdateListener(l79Var.b0);
                l79Var.z.setInterpolator(new LinearInterpolator());
                l79Var.z.setDuration(150L);
                l79Var.z.start();
                return;
            case 12:
                n89 n89Var = (n89) this.b;
                CameraView cameraView = n89Var.b;
                if (!n89Var.i0 || cameraView == null) {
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
                    Bitmap bitmap = ((n89) this.b).l0;
                    if (bitmap == null || bitmap.getWidth() != width || ((n89) this.b).l0.getHeight() != height) {
                        ((n89) this.b).l0 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    }
                    try {
                        textureView.getBitmap(((n89) this.b).l0);
                        n89 n89Var2 = (n89) this.b;
                        yt4 f4 = n89.f(n89Var2.l0, n89Var2.j0, n89Var2.k0, n89Var2.P);
                        if (f4 != null) {
                            bm.f3(new xz8((Object) this, (Object) f4, (byte) 14));
                            return;
                        }
                    } catch (Throwable th) {
                        cg4.g(th, true);
                    }
                }
                if (((n89) this.b).i0) {
                    ((n89) this.b).h0.postDelayed(this, 150L);
                    return;
                }
                return;
            case 13:
                eg9 eg9Var = (eg9) this.b;
                d64 d64Var = eg9Var.g2;
                int[] iArr = eg9Var.l2;
                gw1 gw1Var = (gw1) d64Var.d;
                iArr[0] = (int) gw1Var.R9;
                iArr[1] = gw1Var.db;
                if (eg9Var.i2) {
                    M = -bm.M(12.0f);
                    eg9Var.S0(0.0f, eg9Var.l2[0]);
                } else {
                    M = bm.M(12.0f);
                    eg9Var.S0(0.0f, eg9Var.getMeasuredHeight() - eg9Var.l2[1]);
                }
                ((gw1) eg9Var.g2.d).A0.scrollBy(0, M);
                if (eg9Var.h2) {
                    bm.f3(eg9Var.D2);
                    return;
                }
                return;
            case 14:
                lf9 lf9Var = (lf9) this.b;
                hd7 hd7Var2 = lf9Var.j0;
                if (lf9Var.n) {
                    bm.r(hd7Var2);
                    bm.g3(hd7Var2, 4000L);
                    return;
                } else {
                    lf9Var.V = false;
                    lf9Var.invalidate();
                    return;
                }
            case 15:
                jh9 jh9Var = (jh9) this.b;
                RecyclerView recyclerView = jh9Var.a;
                if (recyclerView != null) {
                    if (jh9Var.g) {
                        recyclerView.scrollBy(0, -jh9Var.i);
                        bm.f3(this);
                        return;
                    } else {
                        if (jh9Var.h) {
                            recyclerView.scrollBy(0, jh9Var.i);
                            bm.f3(this);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 16:
                ((sh3) this.b).c();
                return;
            case 17:
                nj9 nj9Var = (nj9) this.b;
                if (!nj9Var.f || nj9Var.E.E) {
                    return;
                }
                nj9Var.a();
                GLES20.glBindFramebuffer(36160, 0);
                nj9 nj9Var2 = (nj9) this.b;
                GLES20.glViewport(0, 0, nj9Var2.n, nj9Var2.r);
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                c68 c68Var = ((nj9) this.b).E.c;
                if (c68Var.r != null) {
                    if (c68Var.D != null && c68Var.F != null && c68Var.E) {
                        GLES20.glBindFramebuffer(36160, 0);
                        xla xlaVar = (xla) c68Var.r.get("videoBlur");
                        if (xlaVar != null) {
                            GLES20.glUseProgram(xlaVar.a);
                            GLES20.glUniformMatrix4fv(xlaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c68Var.y));
                            GLES20.glUniform1f(xlaVar.d("flipy"), 0.0f);
                            GLES20.glUniform1i(xlaVar.d("texture"), 0);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(3553, c68Var.D.c());
                            GLES20.glTexParameteri(3553, 10241, 9729);
                            GLES20.glUniform1i(xlaVar.d("blured"), 1);
                            GLES20.glActiveTexture(33985);
                            hn0 hn0Var = c68Var.F.m;
                            GLES20.glBindTexture(3553, hn0Var != null ? hn0Var.s[2] : -1);
                            if (c68Var.b == null || !(c68Var.i instanceof a21)) {
                                GLES20.glUniform1f(xlaVar.d("eraser"), 0.0f);
                            } else {
                                GLES20.glUniform1f(xlaVar.d("eraser"), 1.0f);
                                GLES20.glUniform1i(xlaVar.d("mask"), 2);
                                GLES20.glActiveTexture(33986);
                                GLES20.glBindTexture(3553, c68Var.g());
                            }
                            GLES20.glBlendFunc(1, 0);
                            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) c68Var.m);
                            GLES20.glEnableVertexAttribArray(0);
                            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) c68Var.n);
                            GLES20.glEnableVertexAttribArray(1);
                            synchronized (c68Var.F.h) {
                                GLES20.glDrawArrays(5, 0, 4);
                            }
                        }
                    }
                    if (c68Var.b != null) {
                        c68Var.n(c68Var.g(), c68Var.b, (1.0f - (c68Var.I * 0.5f)) - (c68Var.J * 0.5f));
                    } else if (c68Var.c != null) {
                        c68Var.o(c68Var.j(), c68Var.g(), c68Var.c, 1.0f);
                    } else {
                        int j = c68Var.j();
                        f = 0.5f;
                        xla xlaVar2 = (xla) c68Var.r.get(c68Var.G ? "maskingBlit" : "blit");
                        if (j != 0 && xlaVar2 != null) {
                            GLES20.glUseProgram(xlaVar2.a);
                            GLES20.glUniformMatrix4fv(xlaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c68Var.y));
                            GLES20.glUniform1f(xlaVar2.d("alpha"), 1.0f);
                            if (c68Var.G) {
                                GLES20.glUniform1i(xlaVar2.d("texture"), 1);
                                GLES20.glUniform1i(xlaVar2.d("mask"), 0);
                                GLES20.glUniform1f(xlaVar2.d("preview"), 0.4f);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, j);
                                GLES20.glActiveTexture(33985);
                                GLES20.glBindTexture(3553, c68Var.l.c());
                            } else {
                                GLES20.glUniform1i(xlaVar2.d("texture"), 0);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, j);
                            }
                            GLES20.glBlendFunc(1, 771);
                            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) c68Var.m);
                            GLES20.glEnableVertexAttribArray(0);
                            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) c68Var.n);
                            GLES20.glEnableVertexAttribArray(1);
                            GLES20.glDrawArrays(5, 0, 4);
                            wdf.a();
                        }
                        i = c68Var.q;
                        if (i != 0 && c68Var.d != null && c68Var.I > 0.0f) {
                            c68Var.o(i, c68Var.g(), c68Var.d, (c68Var.J * f) + (c68Var.I * f));
                        }
                    }
                    f = 0.5f;
                    i = c68Var.q;
                    if (i != 0) {
                        c68Var.o(i, c68Var.g(), c68Var.d, (c68Var.J * f) + (c68Var.I * f));
                    }
                }
                GLES20.glBlendFunc(1, 771);
                nj9 nj9Var3 = (nj9) this.b;
                nj9Var3.b.eglSwapBuffers(nj9Var3.c, nj9Var3.e);
                pj9 pj9Var = ((nj9) this.b).E;
                if (!pj9Var.s) {
                    pj9Var.s = true;
                    bm.f3(new j49(this, (byte) 16));
                }
                if (((nj9) this.b).h) {
                    return;
                }
                ((nj9) this.b).h = true;
                return;
            case 18:
                ((bo9) this.b).h();
                return;
            case 19:
                kt9 kt9Var = (kt9) this.b;
                OverScroller overScroller = kt9Var.p0;
                if (overScroller == null || kt9Var.Y == null || !overScroller.computeScrollOffset()) {
                    return;
                }
                int currX = kt9Var.p0.getCurrX();
                i2 = currX >= 0 ? currX : 0;
                int i6 = kt9Var.f0;
                if (i2 > i6) {
                    i2 = i6;
                }
                if (i2 != kt9Var.g0) {
                    kt9Var.g0 = i2;
                    kt9Var.Y.invalidate();
                }
                if (kt9Var.p0.isFinished()) {
                    return;
                }
                kt9Var.Y.postOnAnimation(this);
                return;
            case 20:
                nt9 nt9Var = (nt9) this.b;
                OverScroller overScroller2 = nt9Var.x0;
                if (overScroller2 == null || nt9Var.Y == null || !overScroller2.computeScrollOffset()) {
                    return;
                }
                int currX2 = nt9Var.x0.getCurrX();
                i2 = currX2 >= 0 ? currX2 : 0;
                int i7 = nt9Var.d0;
                if (i2 > i7) {
                    i2 = i7;
                }
                if (i2 != nt9Var.e0) {
                    nt9Var.e0 = i2;
                    nt9Var.a0(nt9Var.V, nt9Var.W, nt9Var.X);
                    nt9Var.Y.invalidate();
                }
                if (nt9Var.x0.isFinished()) {
                    return;
                }
                nt9Var.Y.postOnAnimation(this);
                return;
            case 21:
                st9 st9Var = (st9) this.b;
                OverScroller overScroller3 = st9Var.B0;
                if (overScroller3 == null || st9Var.Y == null || !overScroller3.computeScrollOffset()) {
                    return;
                }
                int currX3 = st9Var.B0.getCurrX();
                i2 = currX3 >= 0 ? currX3 : 0;
                int i8 = st9Var.k0;
                if (i2 > i8) {
                    i2 = i8;
                }
                if (i2 != st9Var.l0) {
                    st9Var.l0 = i2;
                    st9Var.a0(st9Var.V, st9Var.W, st9Var.X);
                    st9Var.Y.invalidate();
                }
                if (st9Var.B0.isFinished()) {
                    return;
                }
                st9Var.Y.postOnAnimation(this);
                return;
            case 22:
                gy9 gy9Var = (gy9) this.b;
                if (gy9Var.b0 == 5 && (r94Var = gy9Var.X) != null && gy9Var.A) {
                    long n = r94Var.n();
                    long j2 = gy9Var.L;
                    if (n < j2 || n >= gy9Var.M) {
                        gy9Var.X.k1(j2);
                    }
                    gy9Var.d.getClass();
                    gy9Var.i.postDelayed(this, 33L);
                    return;
                }
                return;
            case 23:
                h0a h0aVar = (h0a) this.b;
                fn8 fn8Var = h0aVar.e;
                if (fn8Var != null) {
                    if (!h0aVar.b.a(h0aVar.s)) {
                        f0a f0aVar = h0aVar.h;
                        if (f0aVar == null) {
                            f0aVar = new f0a();
                            h0aVar.h = f0aVar;
                        }
                        VideoFrame videoFrame = f0aVar.b;
                        if (videoFrame != null) {
                            fn8Var.onFrame(videoFrame);
                        }
                    }
                    bm.g3(this, 500L);
                    return;
                }
                return;
            case 24:
                g0a g0aVar = (g0a) this.b;
                g0aVar.a();
                if (g0aVar.b) {
                    bm.g3(this, 500L);
                    return;
                }
                return;
            case 25:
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
                        bm.f3(scrollSlidingTextTabStrip.e0);
                        return;
                    }
                    scrollSlidingTextTabStrip.I = false;
                    scrollSlidingTextTabStrip.setEnabled(true);
                    z3a z3aVar = scrollSlidingTextTabStrip.b;
                    if (z3aVar != null) {
                        z3aVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                sba sbaVar = (sba) this.b;
                String str3 = sbaVar.e2;
                if (str3 != null) {
                    sbaVar.V0(sbaVar.i2, str3, false);
                    return;
                }
                return;
            case 27:
                aea aeaVar = (aea) this.b;
                aeaVar.a();
                RectF rectF = aeaVar.r;
                aeaVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                bm.g3(aeaVar.E, 1000L);
                return;
            case 28:
                moa moaVar = (moa) this.b;
                pg0 pg0Var = moaVar.b;
                if (pg0Var == null) {
                    pg0Var = new pg0(moaVar, b);
                    moaVar.b = pg0Var;
                }
                int i9 = moaVar.c + 1;
                moaVar.c = i9;
                pg0Var.b = i9;
                moaVar.postDelayed(pg0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            default:
                lta ltaVar = (lta) this.b;
                RectF rectF2 = ltaVar.s;
                ltaVar.invalidate(((int) rectF2.left) - 5, ((int) rectF2.top) - 5, ((int) rectF2.right) + 5, ((int) rectF2.bottom) + 5);
                bm.g3(ltaVar.G, 1000L);
                return;
        }
    }
}
