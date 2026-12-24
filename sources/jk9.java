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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jk9 implements lk9, ko9, iyc, r04, yw9, aq3, we, yga, k3a, xi0, mo0, b06, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, x78, ks9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jk9(ml3 ml3Var, vq9 vq9Var) {
        this.a = (byte) 3;
        this.b = ml3Var;
    }

    @Override // x78
    public final rqd A1(View view, rqd rqdVar) {
        wga wgaVar = (wga) this.b;
        b36 J0 = cn.J0(rqdVar, false);
        wgaVar.setPadding(J0.a, J0.b, J0.c, J0.d);
        return rqd.b;
    }

    @Override // aq3
    public final boolean J() {
        byte b = this.a;
        return false;
    }

    @Override // yga
    public final void Z(float f) {
        fi7 fi7Var = ((o1a) this.b).c0;
        if (fi7Var == null) {
            return;
        }
        fi7Var.b0 = f;
        MediaController.x().f0(fi7Var, f);
    }

    public final void a(int i) {
        mw9 mw9Var = (mw9) this.b;
        mw9Var.c = i;
        mw9Var.e(i);
    }

    public final void b(Canvas canvas) {
        e9a e9aVar = (e9a) this.b;
        Paint paint = e9aVar.N;
        RectF rectF = e9aVar.d;
        e9aVar.d(canvas);
        f9a f9aVar = e9aVar.S;
        FrameLayout frameLayout = f9aVar.h;
        TextureView textureView = f9aVar.n;
        if (frameLayout.getVisibility() != 0 || frameLayout.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
        canvas.concat(frameLayout.getMatrix());
        float M = (1.0f - f9aVar.X) * cn.M(12.0f);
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

    @Override // yw9
    public final g76 c(px9 px9Var) {
        return g76.K((ly9) ((eg9) this.b).b, px9Var);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setParameters$4;
        Boolean lambda$setDirection$5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 22:
                lambda$setParameters$4 = RtpSender.lambda$setParameters$4((RtpParameters) obj, j);
                return lambda$setParameters$4;
            default:
                lambda$setDirection$5 = RtpTransceiver.lambda$setDirection$5((RtpTransceiver.RtpTransceiverDirection) obj, j);
                return lambda$setDirection$5;
        }
    }

    @Override // ko9
    public final boolean d(int i, View view) {
        il9 il9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                jl9 jl9Var = (jl9) obj;
                ArrayList arrayList = jl9Var.n;
                if (jl9Var.f.d(i) == 0 && (il9Var = jl9Var.J) != null) {
                    il9Var.h(fi7.F1(((TLRPC.MessagePeerReaction) arrayList.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList.get(i));
                }
                return true;
            default:
                gea geaVar = (gea) obj;
                j01 j01Var = geaVar.c;
                fi7 E = j01Var.E(i);
                gea geaVar2 = (gea) j01Var.d;
                if (E == null) {
                    return false;
                }
                if (!geaVar.M.r()) {
                    geaVar.M.c();
                    j01Var.m(0, geaVar2.r);
                }
                if (!geaVar.M.r()) {
                    return true;
                }
                geaVar.M.g(E, view, 0);
                if (!geaVar.M.r()) {
                    j01Var.m(0, geaVar2.r);
                }
                op4 op4Var = geaVar.N;
                int i1 = E.i1();
                op4Var.a = fi7.E0(E.k);
                op4Var.b = i1;
                return true;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 23:
                ((RtpSender) obj).lambda$dispose$8(j);
                break;
            default:
                ((RtpTransceiver) obj).lambda$dispose$10(j);
                break;
        }
    }

    @Override // ks9
    public final void k(long j, ye8 ye8Var) {
        ake.a(j, ye8Var, ((yha) this.b).c);
    }

    @Override // iyc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 2:
                ((uo9) obj3).V0(((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), (Canvas) obj, (RectF) obj2);
                break;
            case 3:
            default:
                View view = (View) obj2;
                if (((b0a[]) obj3)[0] != null && (view instanceof w3a)) {
                    ((w3a) view).A();
                    break;
                }
                break;
            case 4:
                ft9 ft9Var = (ft9) obj3;
                htc htcVar = (htc) obj;
                gt9 gt9Var = ft9Var.w;
                if (htcVar.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = ft9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption == null) {
                        TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = ft9Var.c;
                        if (tL_reportResultChooseOption == null) {
                            TLRPC.TL_reportResultAddComment tL_reportResultAddComment = ft9Var.d;
                            if (tL_reportResultAddComment == null) {
                                CharSequence charSequence = htcVar.m;
                                int i = gt9.u1;
                                gt9Var.G0(charSequence, null, null);
                                break;
                            } else {
                                byte[] bArr = tL_reportResultAddComment.option;
                                if (bArr != null) {
                                    int i2 = gt9.u1;
                                    gt9Var.G0(null, bArr, null);
                                    break;
                                }
                            }
                        } else {
                            TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(htcVar.d);
                            if (tL_messageReportOption != null) {
                                String str = tL_messageReportOption.text;
                                byte[] bArr2 = tL_messageReportOption.option;
                                int i3 = gt9.u1;
                                gt9Var.G0(str, bArr2, null);
                                break;
                            }
                        }
                    } else {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(htcVar.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str2 = tL_sponsoredMessageReportOption.text;
                            byte[] bArr3 = tL_sponsoredMessageReportOption.option;
                            int i4 = gt9.u1;
                            gt9Var.G0(str2, bArr3, null);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // mo0
    public final int n(h8c h8cVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 20:
                RtpReceiver.lambda$setFrameDecryptor$5((FrameDecryptor) obj, j);
                break;
            default:
                RtpSender.lambda$setFrameEncryptor$7((FrameEncryptor) obj, j);
                break;
        }
    }

    @Override // b06
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        h9a h9aVar = (h9a) this.b;
        if (!z || z2) {
            return;
        }
        h9aVar.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a2, code lost:
    
        if (pq7.v1(k5.a(r3).a).C(r0, r24, null, null) != false) goto L22;
     */
    @Override // aq3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t(gq3 gq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, qkc qkcVar) {
        long j;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                n0a n0aVar = (n0a) obj;
                if (arrayList.isEmpty() || ((dt7) arrayList.get(0)).a <= 0) {
                    return false;
                }
                n0aVar.run(((dt7) arrayList.get(0)).a);
                gq3Var.finishFragment();
                return true;
            default:
                np3 np3Var = (np3) obj;
                int i3 = np3Var.N0;
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = np3Var.F0;
                Iterator it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((fi7) hashMap.get((op4) it.next()));
                }
                hashMap.clear();
                np3Var.R(false);
                if (arrayList.size() > 1 || ((dt7) arrayList.get(0)).a == hwc.h(k5.a(i3).a).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((dt7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            eqa.B(k5.a(i3).a).q0(cqa.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        eqa.B(k5.a(i3).a).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    gq3Var.finishFragment();
                } else {
                    long j3 = ((dt7) arrayList.get(0)).a;
                    Bundle m = ax2.m("scrollToTopOnResume", true);
                    if (!km3.B(j3)) {
                        if (km3.D(j3)) {
                            m.putLong("user_id", j3);
                        } else {
                            m.putLong("chat_id", -j3);
                        }
                        break;
                    } else {
                        m.putInt("enc_id", (int) (j3 & 4294967295L));
                    }
                    yx1 yx1Var = new yx1(m);
                    gq3Var.presentFragment(yx1Var, true);
                    yx1Var.nc(arrayList2);
                }
                return true;
        }
    }

    @Override // r04
    public final void u() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                dx9 dx9Var = (dx9) obj;
                px9 px9Var = dx9Var.d;
                nn0 nn0Var = dx9Var.f;
                if (nn0Var != null) {
                    nn0Var.s = true;
                    nn0Var.r = px9Var.u2;
                }
                if (nn0Var != null) {
                    TL_iv.PageBlock pageBlock = nn0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = y3a.f(px9Var.getText());
                    }
                }
                kz9 kz9Var = dx9Var.h;
                if (kz9Var != null && dx9Var.f != null) {
                    kz9Var.a.e4();
                    break;
                }
                break;
            case 12:
                ((b3a) obj).h();
                break;
            default:
                j3a j3aVar = (j3a) obj;
                nn0 nn0Var2 = j3aVar.a;
                if (nn0Var2 != null) {
                    nn0Var2.s = true;
                    nn0Var2.r = j3aVar.r.u2;
                }
                j3aVar.w();
                jz9 jz9Var = j3aVar.I;
                if (jz9Var != null && j3aVar.a != null) {
                    jz9Var.a.e4();
                    break;
                }
                break;
        }
    }

    @Override // aq3
    public final boolean v(gq3 gq3Var) {
        byte b = this.a;
        return false;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        ((sp7) this.b).run();
    }

    public /* synthetic */ jk9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // yga
    public final void H0(float f) {
    }

    @Override // b06
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // b06
    public final void A(int i, Drawable drawable) {
    }
}
