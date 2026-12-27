// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.function.IntSupplier;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.webrtc.FrameDecryptor;
import org.webrtc.FrameEncryptor;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpParameters;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ui9 implements un0, fk9, eo9, ohe, m04, rw9, tp3, ve, rga, d3a, ui0, io0, tz5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, s78 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ui9(fl3 fl3Var, pq9 pq9Var) {
        this.a = (byte) 4;
        this.b = fl3Var;
    }

    @Override // s78
    public final w9f D1(View view, w9f w9fVar) {
        pga pgaVar = (pga) this.b;
        t26 J0 = an.J0(w9fVar, false);
        pgaVar.setPadding(J0.a, J0.b, J0.c, J0.d);
        return w9f.b;
    }

    @Override // tp3
    public final boolean I() {
        byte b = this.a;
        return false;
    }

    @Override // rga
    public final void Y(float f) {
        vh7 vh7Var = ((h1a) this.b).c0;
        if (vh7Var == null) {
            return;
        }
        vh7Var.b0 = f;
        MediaController.x().f0(vh7Var, f);
    }

    public final void a(int i) {
        fw9 fw9Var = (fw9) this.b;
        fw9Var.c = i;
        fw9Var.e(i);
    }

    public final void b(Canvas canvas) {
        x8a x8aVar = (x8a) this.b;
        Paint paint = x8aVar.N;
        RectF rectF = x8aVar.d;
        x8aVar.d(canvas);
        y8a y8aVar = x8aVar.S;
        FrameLayout frameLayout = y8aVar.h;
        TextureView textureView = y8aVar.n;
        if (frameLayout.getVisibility() != 0 || frameLayout.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
        canvas.concat(frameLayout.getMatrix());
        float M = (1.0f - y8aVar.X) * an.M(12.0f);
        rectF.set(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight());
        canvas.clipRect(rectF);
        paint.setColor(-16777216);
        canvas.drawRoundRect(rectF, M, M, paint);
        if (textureView.isAvailable() && textureView.isAttachedToWindow()) {
            canvas.translate(textureView.getLeft(), textureView.getTop());
            canvas.concat(textureView.getMatrix());
            textureView.draw(canvas);
        }
        canvas.restore();
    }

    @Override // rw9
    public final y66 c(ix9 ix9Var) {
        return y66.K((ey9) ((kc5) this.b).b, ix9Var);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setParameters$4;
        Boolean lambda$setDirection$5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 23:
                lambda$setParameters$4 = RtpSender.lambda$setParameters$4((RtpParameters) obj, j);
                return lambda$setParameters$4;
            default:
                lambda$setDirection$5 = RtpTransceiver.lambda$setDirection$5((RtpTransceiver.RtpTransceiverDirection) obj, j);
                return lambda$setDirection$5;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 24:
                ((RtpSender) obj).lambda$dispose$8(j);
                break;
            default:
                ((RtpTransceiver) obj).lambda$dispose$10(j);
                break;
        }
    }

    @Override // eo9
    public final boolean e(int i, View view) {
        cl9 cl9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                dl9 dl9Var = (dl9) obj;
                ArrayList arrayList = dl9Var.n;
                if (dl9Var.f.d(i) == 0 && (cl9Var = dl9Var.J) != null) {
                    cl9Var.i(vh7.F1(((TLRPC.MessagePeerReaction) arrayList.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList.get(i));
                }
                return true;
            default:
                yda ydaVar = (yda) obj;
                zc zcVar = ydaVar.c;
                vh7 E = zcVar.E(i);
                yda ydaVar2 = (yda) zcVar.d;
                if (E == null) {
                    return false;
                }
                if (!ydaVar.M.z()) {
                    ydaVar.M.c();
                    zcVar.m(0, ydaVar2.r);
                }
                if (!ydaVar.M.z()) {
                    return true;
                }
                ydaVar.M.l(E, view, 0);
                if (!ydaVar.M.z()) {
                    zcVar.m(0, ydaVar2.r);
                }
                gp4 gp4Var = ydaVar.N;
                int i1 = E.i1();
                gp4Var.a = vh7.E0(E.k);
                gp4Var.b = i1;
                return true;
        }
    }

    @Override // io0
    public final int f(krd krdVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override // m04
    public final void h() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                ww9 ww9Var = (ww9) obj;
                ix9 ix9Var = ww9Var.d;
                jn0 jn0Var = ww9Var.f;
                if (jn0Var != null) {
                    jn0Var.s = true;
                    jn0Var.r = ix9Var.u2;
                }
                if (jn0Var != null) {
                    TL_iv.PageBlock pageBlock = jn0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = r3a.f(ix9Var.getText());
                    }
                }
                dz9 dz9Var = ww9Var.h;
                if (dz9Var != null && ww9Var.f != null) {
                    dz9Var.a.f4();
                    break;
                }
                break;
            case 13:
                ((u2a) obj).h();
                break;
            default:
                c3a c3aVar = (c3a) obj;
                jn0 jn0Var2 = c3aVar.a;
                if (jn0Var2 != null) {
                    jn0Var2.s = true;
                    jn0Var2.r = c3aVar.r.u2;
                }
                c3aVar.w();
                cz9 cz9Var = c3aVar.I;
                if (cz9Var != null && c3aVar.a != null) {
                    cz9Var.a.f4();
                    break;
                }
                break;
        }
    }

    @Override // ohe
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                ((oo9) obj3).V0(((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), (Canvas) obj, (RectF) obj2);
                break;
            case 4:
            default:
                View view = (View) obj2;
                if (((uz9[]) obj3)[0] != null && (view instanceof p3a)) {
                    ((p3a) view).A();
                    break;
                }
                break;
            case 5:
                ys9 ys9Var = (ys9) obj3;
                lce lceVar = (lce) obj;
                zs9 zs9Var = ys9Var.w;
                if (lceVar.a == 30) {
                    tic ticVar = ys9Var.b;
                    if (ticVar == null) {
                        p7c p7cVar = ys9Var.c;
                        if (p7cVar == null) {
                            o7c o7cVar = ys9Var.d;
                            if (o7cVar == null) {
                                CharSequence charSequence = lceVar.m;
                                int i = zs9.u1;
                                zs9Var.G0(charSequence, null, null);
                                break;
                            } else {
                                byte[] bArr = o7cVar.option;
                                if (bArr != null) {
                                    int i2 = zs9.u1;
                                    zs9Var.G0(null, bArr, null);
                                    break;
                                }
                            }
                        } else {
                            z5c z5cVar = p7cVar.options.get(lceVar.d);
                            if (z5cVar != null) {
                                String str = z5cVar.text;
                                byte[] bArr2 = z5cVar.option;
                                int i3 = zs9.u1;
                                zs9Var.G0(str, bArr2, null);
                                break;
                            }
                        }
                    } else {
                        x8c x8cVar = ticVar.options.get(lceVar.d);
                        if (x8cVar != null) {
                            String str2 = x8cVar.text;
                            byte[] bArr3 = x8cVar.option;
                            int i4 = zs9.u1;
                            zs9Var.G0(str2, bArr3, null);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // un0
    public final void l(Canvas canvas, int i) {
        xi9 xi9Var = (xi9) this.b;
        canvas.save();
        RectF rectF = xi9Var.r;
        canvas.translate(-rectF.left, (-rectF.top) + an.M(30.0f));
        xi9Var.f(canvas, true, i);
        canvas.restore();
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        ((np7) this.b).run();
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                RtpReceiver.lambda$setFrameDecryptor$5((FrameDecryptor) obj, j);
                break;
            default:
                RtpSender.lambda$setFrameEncryptor$7((FrameEncryptor) obj, j);
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a2, code lost:
    
        if (kq7.w1(k5.a(r3).a).C(r0, r24, null, null) != false) goto L22;
     */
    @Override // tp3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(zp3 zp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u3e u3eVar) {
        long j;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                g0a g0aVar = (g0a) obj;
                if (arrayList.isEmpty() || ((zs7) arrayList.get(0)).a <= 0) {
                    return false;
                }
                g0aVar.run(((zs7) arrayList.get(0)).a);
                zp3Var.finishFragment();
                return true;
            default:
                gp3 gp3Var = (gp3) obj;
                int i3 = gp3Var.N0;
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = gp3Var.F0;
                Iterator it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((vh7) hashMap.get((gp4) it.next()));
                }
                hashMap.clear();
                gp3Var.R(false);
                if (arrayList.size() > 1 || ((zs7) arrayList.get(0)).a == mfe.h(k5.a(i3).a).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((zs7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            wpa.B(k5.a(i3).a).q0(upa.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        wpa.B(k5.a(i3).a).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    zp3Var.finishFragment();
                } else {
                    long j3 = ((zs7) arrayList.get(0)).a;
                    Bundle m = sw2.m("scrollToTopOnResume", true);
                    if (!dm3.B(j3)) {
                        if (dm3.D(j3)) {
                            m.putLong("user_id", j3);
                        } else {
                            m.putLong("chat_id", -j3);
                        }
                        break;
                    } else {
                        m.putInt("enc_id", (int) (j3 & 4294967295L));
                    }
                    rx1 rx1Var = new rx1(m);
                    zp3Var.presentFragment(rx1Var, true);
                    rx1Var.rc(arrayList2);
                }
                return true;
        }
    }

    @Override // tp3
    public final boolean w(zp3 zp3Var) {
        byte b = this.a;
        return false;
    }

    @Override // tz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        a9a a9aVar = (a9a) this.b;
        if (!z || z2) {
            return;
        }
        a9aVar.a();
    }

    public /* synthetic */ ui9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // rga
    public final void H0(float f) {
    }

    @Override // tz5
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override // tz5
    public final void N(int i, Drawable drawable) {
    }
}
