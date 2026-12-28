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
import org.telegram.tgnet.tl.TL_iv;
import org.webrtc.FrameDecryptor;
import org.webrtc.FrameEncryptor;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpParameters;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tb9 implements af9, b8f, lx3, mn9, tm3, re, w6a, vt9, bi0, mn0, du5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, c08, zi9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tb9(ii3 ii3Var, kh9 kh9Var) {
        this.a = (byte) 2;
        this.b = ii3Var;
    }

    @Override // du5
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        mz9 mz9Var = (mz9) this.b;
        if (!z || z2) {
            return;
        }
        mz9Var.a();
    }

    @Override // tm3
    public final boolean K() {
        byte b = this.a;
        return false;
    }

    public final void a(int i) {
        an9 an9Var = (an9) this.b;
        an9Var.c = i;
        an9Var.e(i);
    }

    @Override // mn9
    public final g16 b(do9 do9Var) {
        return g16.K((xo9) ((q19) this.b).b, do9Var);
    }

    public final void c(Canvas canvas) {
        jz9 jz9Var = (jz9) this.b;
        Paint paint = jz9Var.N;
        RectF rectF = jz9Var.d;
        jz9Var.d(canvas);
        kz9 kz9Var = jz9Var.S;
        FrameLayout frameLayout = kz9Var.h;
        TextureView textureView = kz9Var.n;
        if (frameLayout.getVisibility() != 0 || frameLayout.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
        canvas.concat(frameLayout.getMatrix());
        float M = (1.0f - kz9Var.X) * nm.M(12.0f);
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

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setParameters$4;
        Boolean lambda$setDirection$5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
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
            case 22:
                ((RtpSender) obj).lambda$dispose$8(j);
                break;
            default:
                ((RtpTransceiver) obj).lambda$dispose$10(j);
                break;
        }
    }

    @Override // mn0
    public final int e(wie wieVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override // af9
    public final boolean f(int i, View view) {
        cc9 cc9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                dc9 dc9Var = (dc9) obj;
                ArrayList arrayList = dc9Var.n;
                if (dc9Var.f.d(i) == 0 && (cc9Var = dc9Var.J) != null) {
                    cc9Var.e(xa7.G1(((kfc) arrayList.get(i)).peer_id), (kfc) arrayList.get(i));
                }
                return true;
            case 25:
                e4a e4aVar = (e4a) obj;
                vc vcVar = e4aVar.c;
                xa7 E = vcVar.E(i);
                e4a e4aVar2 = (e4a) vcVar.d;
                if (E == null) {
                    return false;
                }
                if (!e4aVar.M.q()) {
                    e4aVar.M.g();
                    vcVar.m(0, e4aVar2.r);
                }
                if (!e4aVar.M.q()) {
                    return true;
                }
                e4aVar.M.i(E, view, 0);
                if (!e4aVar.M.q()) {
                    vcVar.m(0, e4aVar2.r);
                }
                nl4 nl4Var = e4aVar.N;
                int j1 = E.j1();
                nl4Var.a = xa7.E0(E.k);
                nl4Var.b = j1;
                return true;
            default:
                return ((laa) obj).V0(i, view);
        }
    }

    @Override // w6a
    public final void g(float f) {
        xa7 xa7Var = ((as9) this.b).c0;
        if (xa7Var == null) {
            return;
        }
        xa7Var.b0 = f;
        MediaController.x().f0(xa7Var, f);
    }

    @Override // b8f
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                ((kf9) obj3).V0(((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), (Canvas) obj, (RectF) obj2);
                break;
            case 2:
            default:
                View view = (View) obj2;
                if (((mq9[]) obj3)[0] != null && (view instanceof hu9)) {
                    ((hu9) view).A();
                    break;
                }
                break;
            case 3:
                tj9 tj9Var = (tj9) obj3;
                d3f d3fVar = (d3f) obj;
                uj9 uj9Var = tj9Var.w;
                if (d3fVar.a == 30) {
                    r6d r6dVar = tj9Var.b;
                    if (r6dVar == null) {
                        qlc qlcVar = tj9Var.c;
                        if (qlcVar == null) {
                            plc plcVar = tj9Var.d;
                            if (plcVar == null) {
                                CharSequence charSequence = d3fVar.m;
                                int i = uj9.u1;
                                uj9Var.G0(charSequence, null, null);
                                break;
                            } else {
                                byte[] bArr = plcVar.option;
                                if (bArr != null) {
                                    int i2 = uj9.u1;
                                    uj9Var.G0(null, bArr, null);
                                    break;
                                }
                            }
                        } else {
                            yfc yfcVar = qlcVar.options.get(d3fVar.d);
                            if (yfcVar != null) {
                                String str = yfcVar.text;
                                byte[] bArr2 = yfcVar.option;
                                int i3 = uj9.u1;
                                uj9Var.G0(str, bArr2, null);
                                break;
                            }
                        }
                    } else {
                        cpc cpcVar = r6dVar.options.get(d3fVar.d);
                        if (cpcVar != null) {
                            String str2 = cpcVar.text;
                            byte[] bArr3 = cpcVar.option;
                            int i4 = uj9.u1;
                            uj9Var.G0(str2, bArr3, null);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // lx3
    public final void l() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                rn9 rn9Var = (rn9) obj;
                do9 do9Var = rn9Var.d;
                nm0 nm0Var = rn9Var.f;
                if (nm0Var != null) {
                    nm0Var.s = true;
                    nm0Var.r = do9Var.u2;
                }
                if (nm0Var != null) {
                    TL_iv.PageBlock pageBlock = nm0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = ju9.f(do9Var.getText());
                    }
                }
                vp9 vp9Var = rn9Var.h;
                if (vp9Var != null && rn9Var.f != null) {
                    vp9Var.a.f4();
                    break;
                }
                break;
            case 11:
                ((nt9) obj).g();
                break;
            default:
                ut9 ut9Var = (ut9) obj;
                nm0 nm0Var2 = ut9Var.a;
                if (nm0Var2 != null) {
                    nm0Var2.s = true;
                    nm0Var2.r = ut9Var.r.u2;
                }
                ut9Var.w();
                up9 up9Var = ut9Var.I;
                if (up9Var != null && ut9Var.a != null) {
                    up9Var.a.f4();
                    break;
                }
                break;
        }
    }

    @Override // c08
    public final g0g q1(View view, g0g g0gVar) {
        u6a u6aVar = (u6a) this.b;
        dx5 J0 = nm.J0(g0gVar, false);
        u6aVar.setPadding(J0.a, J0.b, J0.c, J0.d);
        return g0g.b;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 19:
                RtpReceiver.lambda$setFrameDecryptor$5((FrameDecryptor) obj, j);
                break;
            default:
                RtpSender.lambda$setFrameEncryptor$7((FrameEncryptor) obj, j);
                break;
        }
    }

    @Override // zi9
    public final void s(long j, z68 z68Var) {
        lug.a(j, z68Var, ((w7a) this.b).c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a2, code lost:
    
        if (gj7.w1(j5.a(r3).a).C(r0, r24, null, null) != false) goto L22;
     */
    @Override // tm3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t(zm3 zm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, uue uueVar) {
        long j;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                yq9 yq9Var = (yq9) obj;
                if (arrayList.isEmpty() || ((wl7) arrayList.get(0)).a <= 0) {
                    return false;
                }
                yq9Var.run(((wl7) arrayList.get(0)).a);
                zm3Var.finishFragment();
                return true;
            default:
                hm3 hm3Var = (hm3) obj;
                int i3 = hm3Var.N0;
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = hm3Var.F0;
                Iterator it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((xa7) hashMap.get((nl4) it.next()));
                }
                hashMap.clear();
                hm3Var.R(false);
                if (arrayList.size() > 1 || ((wl7) arrayList.get(0)).a == b6f.h(j5.a(i3).a).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((wl7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            vfa.B(j5.a(i3).a).q0(tfa.c(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        vfa.B(j5.a(i3).a).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    zm3Var.finishFragment();
                } else {
                    long j3 = ((wl7) arrayList.get(0)).a;
                    Bundle m = du2.m("scrollToTopOnResume", true);
                    if (!fj3.B(j3)) {
                        if (fj3.D(j3)) {
                            m.putLong("user_id", j3);
                        } else {
                            m.putLong("chat_id", -j3);
                        }
                        break;
                    } else {
                        m.putInt("enc_id", (int) (j3 & 4294967295L));
                    }
                    yv1 yv1Var = new yv1(m);
                    zm3Var.presentFragment(yv1Var, true);
                    yv1Var.rc(arrayList2);
                }
                return true;
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        ((ki7) this.b).run();
    }

    @Override // tm3
    public final boolean w(zm3 zm3Var) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ tb9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // w6a
    public final void i(float f) {
    }

    @Override // du5
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override // du5
    public final void J(int i, Drawable drawable) {
    }
}
