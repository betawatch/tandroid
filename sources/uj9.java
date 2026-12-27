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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uj9 implements fn9, cge, l04, sv9, sp3, ve, sfa, e2a, ui0, io0, rz5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, v68, fr9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uj9(el3 el3Var, qp9 qp9Var) {
        this.a = (byte) 2;
        this.b = el3Var;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        qfa qfaVar = (qfa) this.b;
        r26 J0 = an.J0(h8fVar, false);
        qfaVar.setPadding(J0.a, J0.b, J0.c, J0.d);
        return h8f.b;
    }

    @Override // sp3
    public final boolean I() {
        byte b = this.a;
        return false;
    }

    @Override // sfa
    public final void X(float f) {
        hh7 hh7Var = ((i0a) this.b).c0;
        if (hh7Var == null) {
            return;
        }
        hh7Var.b0 = f;
        MediaController.x().f0(hh7Var, f);
    }

    public final void a(int i) {
        gv9 gv9Var = (gv9) this.b;
        gv9Var.c = i;
        gv9Var.e(i);
    }

    public final void b(Canvas canvas) {
        y7a y7aVar = (y7a) this.b;
        Paint paint = y7aVar.N;
        RectF rectF = y7aVar.d;
        y7aVar.d(canvas);
        z7a z7aVar = y7aVar.S;
        FrameLayout frameLayout = z7aVar.h;
        TextureView textureView = z7aVar.n;
        if (frameLayout.getVisibility() != 0 || frameLayout.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
        canvas.concat(frameLayout.getMatrix());
        float M = (1.0f - z7aVar.X) * an.M(12.0f);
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

    @Override // sv9
    public final w66 c(jw9 jw9Var) {
        return w66.K((fx9) ((jc5) this.b).b, jw9Var);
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

    @Override // fn9
    public final boolean e(int i, View view) {
        dk9 dk9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ek9 ek9Var = (ek9) obj;
                ArrayList arrayList = ek9Var.n;
                if (ek9Var.f.d(i) == 0 && (dk9Var = ek9Var.J) != null) {
                    dk9Var.i(hh7.F1(((TLRPC.MessagePeerReaction) arrayList.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList.get(i));
                }
                return true;
            case 25:
                zca zcaVar = (zca) obj;
                zc zcVar = zcaVar.c;
                hh7 E = zcVar.E(i);
                zca zcaVar2 = (zca) zcVar.d;
                if (E == null) {
                    return false;
                }
                if (!zcaVar.M.z()) {
                    zcaVar.M.c();
                    zcVar.m(0, zcaVar2.r);
                }
                if (!zcaVar.M.z()) {
                    return true;
                }
                zcaVar.M.l(E, view, 0);
                if (!zcaVar.M.z()) {
                    zcVar.m(0, zcaVar2.r);
                }
                fp4 fp4Var = zcaVar.N;
                int i1 = E.i1();
                fp4Var.a = hh7.E0(E.k);
                fp4Var.b = i1;
                return true;
            default:
                return ((oja) obj).V0(i, view);
        }
    }

    @Override // io0
    public final int f(bqd bqdVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override // l04
    public final void h() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                xv9 xv9Var = (xv9) obj;
                jw9 jw9Var = xv9Var.d;
                jn0 jn0Var = xv9Var.f;
                if (jn0Var != null) {
                    jn0Var.s = true;
                    jn0Var.r = jw9Var.u2;
                }
                if (jn0Var != null) {
                    TL_iv.PageBlock pageBlock = jn0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = s2a.f(jw9Var.getText());
                    }
                }
                dy9 dy9Var = xv9Var.h;
                if (dy9Var != null && xv9Var.f != null) {
                    dy9Var.a.f4();
                    break;
                }
                break;
            case 11:
                ((v1a) obj).h();
                break;
            default:
                d2a d2aVar = (d2a) obj;
                jn0 jn0Var2 = d2aVar.a;
                if (jn0Var2 != null) {
                    jn0Var2.s = true;
                    jn0Var2.r = d2aVar.r.u2;
                }
                d2aVar.w();
                cy9 cy9Var = d2aVar.I;
                if (cy9Var != null && d2aVar.a != null) {
                    cy9Var.a.f4();
                    break;
                }
                break;
        }
    }

    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                ((pn9) obj3).V0(((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), (Canvas) obj, (RectF) obj2);
                break;
            case 2:
            default:
                View view = (View) obj2;
                if (((uy9[]) obj3)[0] != null && (view instanceof q2a)) {
                    ((q2a) view).A();
                    break;
                }
                break;
            case 3:
                zr9 zr9Var = (zr9) obj3;
                zae zaeVar = (zae) obj;
                as9 as9Var = zr9Var.w;
                if (zaeVar.a == 30) {
                    lhc lhcVar = zr9Var.b;
                    if (lhcVar == null) {
                        h6c h6cVar = zr9Var.c;
                        if (h6cVar == null) {
                            g6c g6cVar = zr9Var.d;
                            if (g6cVar == null) {
                                CharSequence charSequence = zaeVar.m;
                                int i = as9.u1;
                                as9Var.G0(charSequence, null, null);
                                break;
                            } else {
                                byte[] bArr = g6cVar.option;
                                if (bArr != null) {
                                    int i2 = as9.u1;
                                    as9Var.G0(null, bArr, null);
                                    break;
                                }
                            }
                        } else {
                            r4c r4cVar = h6cVar.options.get(zaeVar.d);
                            if (r4cVar != null) {
                                String str = r4cVar.text;
                                byte[] bArr2 = r4cVar.option;
                                int i3 = as9.u1;
                                as9Var.G0(str, bArr2, null);
                                break;
                            }
                        }
                    } else {
                        p7c p7cVar = lhcVar.options.get(zaeVar.d);
                        if (p7cVar != null) {
                            String str2 = p7cVar.text;
                            byte[] bArr3 = p7cVar.option;
                            int i4 = as9.u1;
                            as9Var.G0(str2, bArr3, null);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        ((zo7) this.b).run();
    }

    @Override // fr9
    public final void r(long j, td8 td8Var) {
        y1g.a(j, td8Var, ((rga) this.b).c);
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

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a2, code lost:
    
        if (wp7.w1(k5.a(r3).a).C(r0, r24, null, null) != false) goto L22;
     */
    @Override // sp3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(yp3 yp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, h2e h2eVar) {
        long j;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                gz9 gz9Var = (gz9) obj;
                if (arrayList.isEmpty() || ((ls7) arrayList.get(0)).a <= 0) {
                    return false;
                }
                gz9Var.run(((ls7) arrayList.get(0)).a);
                yp3Var.finishFragment();
                return true;
            default:
                fp3 fp3Var = (fp3) obj;
                int i3 = fp3Var.N0;
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = fp3Var.F0;
                Iterator it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((hh7) hashMap.get((fp4) it.next()));
                }
                hashMap.clear();
                fp3Var.R(false);
                if (arrayList.size() > 1 || ((ls7) arrayList.get(0)).a == aee.h(k5.a(i3).a).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((ls7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            xoa.B(k5.a(i3).a).q0(voa.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        xoa.B(k5.a(i3).a).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    yp3Var.finishFragment();
                } else {
                    long j3 = ((ls7) arrayList.get(0)).a;
                    Bundle m = rw2.m("scrollToTopOnResume", true);
                    if (!cm3.B(j3)) {
                        if (cm3.D(j3)) {
                            m.putLong("user_id", j3);
                        } else {
                            m.putLong("chat_id", -j3);
                        }
                        break;
                    } else {
                        m.putInt("enc_id", (int) (j3 & 4294967295L));
                    }
                    qx1 qx1Var = new qx1(m);
                    yp3Var.presentFragment(qx1Var, true);
                    qx1Var.rc(arrayList2);
                }
                return true;
        }
    }

    @Override // sp3
    public final boolean w(yp3 yp3Var) {
        byte b = this.a;
        return false;
    }

    @Override // rz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        b8a b8aVar = (b8a) this.b;
        if (!z || z2) {
            return;
        }
        b8aVar.a();
    }

    public /* synthetic */ uj9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // sfa
    public final void G0(float f) {
    }

    @Override // rz5
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override // rz5
    public final void N(int i, Drawable drawable) {
    }
}
