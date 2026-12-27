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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ak7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ak7(Object obj, byte b) {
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
        td4 td4Var;
        byte b = 4;
        switch (this.a) {
            case 0:
                ((gk7) this.b).X.animate().alpha(1.0f).setDuration(230L);
                return;
            case 1:
                gw7 gw7Var = (gw7) this.b;
                String str = gw7Var.d2;
                if (str != null) {
                    if (gw7Var.g2 >= 0) {
                        ConnectionsManager.getInstance(gw7Var.a).cancelRequest(gw7Var.g2, true);
                        gw7Var.g2 = -1;
                    }
                    Boolean bool = gw7Var.l2;
                    r6 = (bool == null || !bool.booleanValue()) ? (byte) 0 : (byte) 1;
                    ee5 ee5Var = new ee5((Object) gw7Var, (Object) str, (byte) 12);
                    int i3 = mfe.w0;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = b03.r(i3).i0;
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        b03.r(i3).A(0L, false);
                    }
                    kq7 w1 = kq7.w1(i3);
                    String lowerCase = str.toLowerCase();
                    String N3 = an.N3(lowerCase);
                    if (arrayList2 != null) {
                        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                            TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i4);
                            if (tL_contact != null && (b2 = w1.b2(Long.valueOf(tL_contact.user_id))) != null && ((r6 != 0 || !b2.bot) && !zfe.C(b2.id) && !zfe.D(b2))) {
                                String lowerCase2 = zfe.r(b2).toLowerCase();
                                String N32 = an.N3(lowerCase2);
                                if (lowerCase2.startsWith(lowerCase) || de9.s(" ", lowerCase, lowerCase2) || N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                    arrayList.add(b2);
                                } else if (b2.usernames != null) {
                                    for (int i5 = 0; i5 < b2.usernames.size(); i5++) {
                                        cgc cgcVar = b2.usernames.get(i5);
                                        if (cgcVar != null && cgcVar.active) {
                                            String lowerCase3 = cgcVar.username.toLowerCase();
                                            if (lowerCase3.startsWith(lowerCase) || de9.s("_", lowerCase, lowerCase3) || lowerCase3.startsWith(N3) || lowerCase3.contains(" ".concat(N3))) {
                                                arrayList.add(b2);
                                            }
                                        }
                                    }
                                } else {
                                    String str2 = b2.username;
                                    if (str2 != null) {
                                        String lowerCase4 = str2.toLowerCase();
                                        if (lowerCase4.startsWith(lowerCase) || de9.s("_", lowerCase, lowerCase4) || lowerCase4.startsWith(N3) || lowerCase4.contains(" ".concat(N3))) {
                                            arrayList.add(b2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    ee5Var.a(arrayList);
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
                db4 db4Var = ((qub) this.b).n0;
                if (db4Var instanceof hpd) {
                    ((hpd) db4Var).getEditText();
                    return;
                }
                return;
            case 5:
                fe8 fe8Var = (fe8) this.b;
                if (fe8Var.n && fe8Var.isAttachedToWindow()) {
                    fe8Var.d();
                    fe8Var.postOnAnimation(this);
                    return;
                }
                return;
            case 6:
                ((vf8) this.b).d();
                return;
            case 7:
                fn8 fn8Var = (fn8) this.b;
                if (fn8Var.o1 && fn8Var.F0) {
                    ewb ewbVar = ((vvb) fn8Var.u1).d;
                    ewbVar.o1 = false;
                    ewbVar.U();
                    return;
                }
                return;
            case 8:
                dp8 dp8Var = (dp8) this.b;
                TextView textView = dp8Var.b;
                textView.setTag(null);
                AnimatorSet animatorSet = new AnimatorSet();
                dp8Var.d = animatorSet;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.0f), ObjectAnimator.ofFloat(dp8Var.a, (Property<TextView, Float>) property, 1.0f));
                dp8Var.d.setDuration(250L);
                dp8Var.d.setInterpolator(new DecelerateInterpolator());
                dp8Var.d.addListener(new j58(this, (byte) 11));
                dp8Var.d.start();
                return;
            case 9:
                sy8 sy8Var = (sy8) this.b;
                ak7 ak7Var = sy8Var.C0;
                vy8 vy8Var = sy8Var.f0;
                if (vy8Var != null) {
                    EditTextBoldCursor editField = vy8Var.getEditField();
                    if (sy8Var.Y || editField == null || !sy8Var.X || sy8Var.c0 || an.D || an.E || !an.S1()) {
                        return;
                    }
                    editField.requestFocus();
                    an.J3(editField);
                    an.r(ak7Var);
                    an.i3(ak7Var, 100L);
                    return;
                }
                return;
            case 10:
                q19 q19Var = (q19) this.b;
                ArrayList arrayList3 = q19Var.r3;
                if (q19Var.y3) {
                    if (!arrayList3.isEmpty() && (U = RecyclerView.U((c39) w50.g(1, arrayList3))) >= 0 && (m = q19Var.j3.m(U + 1)) != null) {
                        q19Var.o3 = false;
                        q19Var.I1(m, true);
                        q19Var.C0(0, m.getTop() - ((q19Var.getMeasuredHeight() - m.getMeasuredHeight()) / 2), an.H);
                    }
                    q19Var.J1();
                    return;
                }
                return;
            case 11:
                uf9 uf9Var = (uf9) this.b;
                uf9Var.y = true;
                ValueAnimator valueAnimator = uf9Var.z;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                uf9Var.x = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                uf9Var.z = ofFloat;
                ofFloat.addUpdateListener(uf9Var.b0);
                uf9Var.z.setInterpolator(new LinearInterpolator());
                uf9Var.z.setDuration(150L);
                uf9Var.z.start();
                return;
            case 12:
                zg9 zg9Var = (zg9) this.b;
                CameraView cameraView = zg9Var.b;
                if (!zg9Var.l0 || cameraView == null) {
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
                    Bitmap bitmap = ((zg9) this.b).o0;
                    if (bitmap == null || bitmap.getWidth() != width || ((zg9) this.b).o0.getHeight() != height) {
                        ((zg9) this.b).o0 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    }
                    try {
                        textureView.getBitmap(((zg9) this.b).o0);
                        zg9 zg9Var2 = (zg9) this.b;
                        ti4 f4 = zg9.f(zg9Var2.o0, zg9Var2.m0, zg9Var2.n0, zg9Var2.S);
                        if (f4 != null) {
                            an.h3(new wg9(this, f4, r6));
                            return;
                        }
                    } catch (Throwable th) {
                        mk4.g(th, true);
                    }
                }
                if (((zg9) this.b).l0) {
                    ((zg9) this.b).k0.postDelayed(this, 150L);
                    return;
                }
                return;
            case 13:
                oo9 oo9Var = (oo9) this.b;
                x94 x94Var = oo9Var.j2;
                int[] iArr = oo9Var.o2;
                rx1 rx1Var = (rx1) x94Var.e;
                iArr[0] = (int) rx1Var.Y9;
                iArr[1] = rx1Var.kb;
                if (oo9Var.l2) {
                    M = -an.M(12.0f);
                    oo9Var.T0(0.0f, oo9Var.o2[0]);
                } else {
                    M = an.M(12.0f);
                    oo9Var.T0(0.0f, oo9Var.getMeasuredHeight() - oo9Var.o2[1]);
                }
                ((rx1) oo9Var.j2.e).E0.scrollBy(0, M);
                if (oo9Var.k2) {
                    an.h3(oo9Var.G2);
                    return;
                }
                return;
            case 14:
                vn9 vn9Var = (vn9) this.b;
                ak7 ak7Var2 = vn9Var.m0;
                if (vn9Var.n) {
                    an.r(ak7Var2);
                    an.i3(ak7Var2, 4000L);
                    return;
                } else {
                    vn9Var.b0 = false;
                    vn9Var.invalidate();
                    return;
                }
            case 15:
                tp9 tp9Var = (tp9) this.b;
                RecyclerView recyclerView = tp9Var.a;
                if (recyclerView != null) {
                    if (tp9Var.g) {
                        recyclerView.scrollBy(0, -tp9Var.i);
                        an.h3(this);
                        return;
                    } else {
                        if (tp9Var.h) {
                            recyclerView.scrollBy(0, tp9Var.i);
                            an.h3(this);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 16:
                ((fl3) this.b).c();
                return;
            case 17:
                xr9 xr9Var = (xr9) this.b;
                if (!xr9Var.f || xr9Var.H.H) {
                    return;
                }
                xr9Var.a();
                GLES20.glBindFramebuffer(36160, 0);
                xr9 xr9Var2 = (xr9) this.b;
                GLES20.glViewport(0, 0, xr9Var2.n, xr9Var2.r);
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                ce8 ce8Var = ((xr9) this.b).H.c;
                if (ce8Var.r != null) {
                    if (ce8Var.D != null && ce8Var.F != null && ce8Var.E) {
                        GLES20.glBindFramebuffer(36160, 0);
                        fva fvaVar = (fva) ce8Var.r.get("videoBlur");
                        if (fvaVar != null) {
                            GLES20.glUseProgram(fvaVar.a);
                            GLES20.glUniformMatrix4fv(fvaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(ce8Var.y));
                            GLES20.glUniform1f(fvaVar.d("flipy"), 0.0f);
                            GLES20.glUniform1i(fvaVar.d("texture"), 0);
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(3553, ce8Var.D.c());
                            GLES20.glTexParameteri(3553, 10241, 9729);
                            GLES20.glUniform1i(fvaVar.d("blured"), 1);
                            GLES20.glActiveTexture(33985);
                            uo0 uo0Var = ce8Var.F.m;
                            GLES20.glBindTexture(3553, uo0Var != null ? uo0Var.s[2] : -1);
                            if (ce8Var.b == null || !(ce8Var.i instanceof l31)) {
                                GLES20.glUniform1f(fvaVar.d("eraser"), 0.0f);
                            } else {
                                GLES20.glUniform1f(fvaVar.d("eraser"), 1.0f);
                                GLES20.glUniform1i(fvaVar.d("mask"), 2);
                                GLES20.glActiveTexture(33986);
                                GLES20.glBindTexture(3553, ce8Var.g());
                            }
                            GLES20.glBlendFunc(1, 0);
                            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) ce8Var.m);
                            GLES20.glEnableVertexAttribArray(0);
                            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) ce8Var.n);
                            GLES20.glEnableVertexAttribArray(1);
                            synchronized (ce8Var.F.h) {
                                GLES20.glDrawArrays(5, 0, 4);
                            }
                        }
                    }
                    if (ce8Var.b != null) {
                        ce8Var.n(ce8Var.g(), ce8Var.b, (1.0f - (ce8Var.I * 0.5f)) - (ce8Var.J * 0.5f));
                    } else if (ce8Var.c != null) {
                        ce8Var.o(ce8Var.j(), ce8Var.g(), ce8Var.c, 1.0f);
                    } else {
                        int j = ce8Var.j();
                        f = 0.5f;
                        fva fvaVar2 = (fva) ce8Var.r.get(ce8Var.G ? "maskingBlit" : "blit");
                        if (j != 0 && fvaVar2 != null) {
                            GLES20.glUseProgram(fvaVar2.a);
                            GLES20.glUniformMatrix4fv(fvaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(ce8Var.y));
                            GLES20.glUniform1f(fvaVar2.d("alpha"), 1.0f);
                            if (ce8Var.G) {
                                GLES20.glUniform1i(fvaVar2.d("texture"), 1);
                                GLES20.glUniform1i(fvaVar2.d("mask"), 0);
                                GLES20.glUniform1f(fvaVar2.d("preview"), 0.4f);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, j);
                                GLES20.glActiveTexture(33985);
                                GLES20.glBindTexture(3553, ce8Var.l.c());
                            } else {
                                GLES20.glUniform1i(fvaVar2.d("texture"), 0);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, j);
                            }
                            GLES20.glBlendFunc(1, 771);
                            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) ce8Var.m);
                            GLES20.glEnableVertexAttribArray(0);
                            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) ce8Var.n);
                            GLES20.glEnableVertexAttribArray(1);
                            GLES20.glDrawArrays(5, 0, 4);
                            uah.a();
                        }
                        i = ce8Var.q;
                        if (i != 0 && ce8Var.d != null && ce8Var.I > 0.0f) {
                            ce8Var.o(i, ce8Var.g(), ce8Var.d, (ce8Var.J * f) + (ce8Var.I * f));
                        }
                    }
                    f = 0.5f;
                    i = ce8Var.q;
                    if (i != 0) {
                        ce8Var.o(i, ce8Var.g(), ce8Var.d, (ce8Var.J * f) + (ce8Var.I * f));
                    }
                }
                GLES20.glBlendFunc(1, 771);
                xr9 xr9Var3 = (xr9) this.b;
                xr9Var3.b.eglSwapBuffers(xr9Var3.c, xr9Var3.e);
                zr9 zr9Var = ((xr9) this.b).H;
                if (!zr9Var.s) {
                    zr9Var.s = true;
                    an.h3(new d99(this, (byte) 22));
                }
                if (((xr9) this.b).h) {
                    return;
                }
                ((xr9) this.b).h = true;
                return;
            case 18:
                ((lw9) this.b).j();
                return;
            case 19:
                t1a t1aVar = (t1a) this.b;
                OverScroller overScroller = t1aVar.s0;
                if (overScroller == null || t1aVar.b0 == null || !overScroller.computeScrollOffset()) {
                    return;
                }
                int currX = t1aVar.s0.getCurrX();
                i2 = currX >= 0 ? currX : 0;
                int i6 = t1aVar.i0;
                if (i2 > i6) {
                    i2 = i6;
                }
                if (i2 != t1aVar.j0) {
                    t1aVar.j0 = i2;
                    t1aVar.b0.invalidate();
                }
                if (t1aVar.s0.isFinished()) {
                    return;
                }
                t1aVar.b0.postOnAnimation(this);
                return;
            case 20:
                w1a w1aVar = (w1a) this.b;
                OverScroller overScroller2 = w1aVar.A0;
                if (overScroller2 == null || w1aVar.b0 == null || !overScroller2.computeScrollOffset()) {
                    return;
                }
                int currX2 = w1aVar.A0.getCurrX();
                i2 = currX2 >= 0 ? currX2 : 0;
                int i7 = w1aVar.g0;
                if (i2 > i7) {
                    i2 = i7;
                }
                if (i2 != w1aVar.h0) {
                    w1aVar.h0 = i2;
                    w1aVar.a0(w1aVar.Y, w1aVar.Z, w1aVar.a0);
                    w1aVar.b0.invalidate();
                }
                if (w1aVar.A0.isFinished()) {
                    return;
                }
                w1aVar.b0.postOnAnimation(this);
                return;
            case 21:
                b2a b2aVar = (b2a) this.b;
                OverScroller overScroller3 = b2aVar.E0;
                if (overScroller3 == null || b2aVar.b0 == null || !overScroller3.computeScrollOffset()) {
                    return;
                }
                int currX3 = b2aVar.E0.getCurrX();
                i2 = currX3 >= 0 ? currX3 : 0;
                int i8 = b2aVar.n0;
                if (i2 > i8) {
                    i2 = i8;
                }
                if (i2 != b2aVar.o0) {
                    b2aVar.o0 = i2;
                    b2aVar.a0(b2aVar.Y, b2aVar.Z, b2aVar.a0);
                    b2aVar.k0();
                }
                if (b2aVar.E0.isFinished()) {
                    return;
                }
                b2aVar.b0.postOnAnimation(this);
                return;
            case 22:
                y6a y6aVar = (y6a) this.b;
                if (y6aVar.l0 == 5 && (td4Var = y6aVar.e0) != null && y6aVar.E) {
                    long j2 = td4Var.j();
                    long j3 = y6aVar.S;
                    if (j2 < j3 || j2 >= y6aVar.T) {
                        y6aVar.e0.l1(j3);
                    }
                    y6aVar.d.getClass();
                    y6aVar.i.postDelayed(this, 33L);
                    return;
                }
                return;
            case 23:
                c9a c9aVar = (c9a) this.b;
                fv8 fv8Var = c9aVar.e;
                if (fv8Var != null) {
                    if (!c9aVar.b.a(c9aVar.s)) {
                        a9a a9aVar = c9aVar.h;
                        if (a9aVar == null) {
                            a9aVar = new a9a();
                            c9aVar.h = a9aVar;
                        }
                        VideoFrame videoFrame = a9aVar.b;
                        if (videoFrame != null) {
                            fv8Var.onFrame(videoFrame);
                        }
                    }
                    an.i3(this, 500L);
                    return;
                }
                return;
            case 24:
                b9a b9aVar = (b9a) this.b;
                b9aVar.a();
                if (b9aVar.b) {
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
                    xca xcaVar = scrollSlidingTextTabStrip.b;
                    if (xcaVar != null) {
                        xcaVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                yka ykaVar = (yka) this.b;
                String str3 = ykaVar.h2;
                if (str3 != null) {
                    ykaVar.W0(ykaVar.l2, str3, false);
                    return;
                }
                return;
            case 27:
                gna gnaVar = (gna) this.b;
                gnaVar.a();
                RectF rectF = gnaVar.r;
                gnaVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                an.i3(gnaVar.H, 1000L);
                return;
            case 28:
                uxa uxaVar = (uxa) this.b;
                yh0 yh0Var = uxaVar.b;
                if (yh0Var == null) {
                    yh0Var = new yh0(uxaVar, b);
                    uxaVar.b = yh0Var;
                }
                int i9 = uxaVar.c + 1;
                uxaVar.c = i9;
                yh0Var.b = i9;
                uxaVar.postDelayed(yh0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            default:
                m2b m2bVar = (m2b) this.b;
                RectF rectF2 = m2bVar.s;
                m2bVar.invalidate(((int) rectF2.left) - 5, ((int) rectF2.top) - 5, ((int) rectF2.right) + 5, ((int) rectF2.bottom) + 5);
                an.i3(m2bVar.J, 1000L);
                return;
        }
    }
}
