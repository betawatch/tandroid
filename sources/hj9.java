// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.IntSupplier;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.webrtc.FrameDecryptor;
import org.webrtc.FrameEncryptor;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpParameters;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hj9 implements vkc, fw3, ym9, ul3, ud, h6a, lt9, lh0, wm0, at5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, oe9, ty7, ni9, ne9, teb, oi2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hj9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ul3
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override // ty7
    public final kbd F0(View view, kbd kbdVar) {
        f6a f6aVar = (f6a) this.b;
        xv5 I0 = am.I0(kbdVar, false);
        f6aVar.setPadding(I0.a, I0.b, I0.c, I0.d);
        return kbd.b;
    }

    @Override // oi2
    public final void a() {
        jma jmaVar = (jma) this.b;
        float progress = 1.0f - (jmaVar.d.getProgress() * 0.143f);
        lf0 lf0Var = jmaVar.a;
        lf0Var.setScaleX(progress);
        lf0Var.setScaleY(progress);
        jmaVar.invalidate();
    }

    @Override // at5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        wy9 wy9Var = (wy9) this.b;
        if (!z || z2) {
            return;
        }
        wy9Var.a();
    }

    public final void b(int i) {
        mm9 mm9Var = (mm9) this.b;
        mm9Var.c = i;
        mm9Var.e(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0123  */
    @Override // ne9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(float f, float f2, int i, View view) {
        long j;
        jaa jaaVar = (jaa) this.b;
        LinkedHashMap linkedHashMap = jaaVar.c2;
        iaa iaaVar = jaaVar.P1;
        HashSet hashSet = jaaVar.V1;
        byte b = 1;
        if (view instanceof btb) {
            linkedHashMap.clear();
            jaaVar.Y0(true);
        } else if (view instanceof vaa) {
            vaa vaaVar = (vaa) view;
            TLRPC.User user = vaaVar.getUser();
            TLRPC.Chat chat = vaaVar.getChat();
            long j2 = user != null ? user.id : -chat.id;
            if (hashSet.contains(Long.valueOf(j2))) {
                hashSet.remove(Long.valueOf(j2));
            } else {
                hashSet.add(Long.valueOf(j2));
                Long valueOf = Long.valueOf(j2);
                if (user == null) {
                    user = chat;
                }
                linkedHashMap.put(valueOf, user);
            }
            if ((hashSet.size() == 11 && jaaVar.i2 == 1) || (hashSet.size() == xo0.g() + 1 && jaaVar.i2 == 2)) {
                hashSet.remove(Long.valueOf(j2));
                jaaVar.a1();
                return;
            }
            iaaVar.b(true, hashSet, new eaa(jaaVar, (byte) 1), null);
            jaaVar.d1(true, false);
            if (chat == null || ve2.t0(chat) || !hashSet.contains(Long.valueOf(j2))) {
                j = 1;
                if (chat != null) {
                    jaaVar.T0();
                }
            } else {
                Context context = jaaVar.n1.getContext();
                ewb ewbVar = jaaVar.H0;
                j = 1;
                gu guVar = new gu((Object) jaaVar, j2, (byte) 29);
                eaa eaaVar = new eaa(jaaVar, (byte) 2);
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
                boolean V = ve2.V(chat);
                String M0 = jh6.M0(V ? 2131753384 : 2131753382, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = jh6.M0(V ? 2131753383 : 2131753381, null);
                alertDialog$Builder.j(jh6.M0(2131754479, "Add"), new o(atomicBoolean, eaaVar, (byte) 19));
                alertDialog$Builder.g(jh6.M0(2131752564, "Cancel"), new sma(b));
                alertDialog$Builder.i(new ag(atomicBoolean, guVar, (byte) 4));
                alertDialog$Builder.o();
            }
            if (view instanceof laa) {
                return;
            }
            long hashCode = ((laa) view).getCountry().default_name.hashCode();
            if (hashSet.contains(Long.valueOf(hashCode))) {
                hashSet.remove(Long.valueOf(hashCode));
            } else {
                hashSet.add(Long.valueOf(hashCode));
            }
            if (hashSet.size() == xo0.i() + j && jaaVar.i2 == 3) {
                hashSet.remove(Long.valueOf(hashCode));
                jaaVar.a1();
                return;
            }
            iaaVar.b(true, hashSet, new eaa(jaaVar, (byte) 3), jaaVar.b2);
            if (TextUtils.isEmpty(jaaVar.e2)) {
                jaaVar.d1(true, false);
                return;
            }
            jaaVar.e2 = null;
            iaaVar.setText("");
            jaaVar.d1(false, false);
            jaaVar.d1(true, true);
            return;
        }
        j = 1;
        if (view instanceof laa) {
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setParameters$4;
        Boolean lambda$setDirection$5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                lambda$setParameters$4 = RtpSender.lambda$setParameters$4((RtpParameters) obj, j);
                return lambda$setParameters$4;
            default:
                lambda$setDirection$5 = RtpTransceiver.lambda$setDirection$5((RtpTransceiver.RtpTransceiverDirection) obj, j);
                return lambda$setDirection$5;
        }
    }

    @Override // oe9
    public final boolean d(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 22:
                p3a p3aVar = (p3a) obj;
                wy0 wy0Var = p3aVar.c;
                ca7 E = wy0Var.E(i);
                p3a p3aVar2 = (p3a) wy0Var.d;
                if (E == null) {
                    return false;
                }
                if (!p3aVar.J.U()) {
                    p3aVar.J.j();
                    wy0Var.m(0, p3aVar2.r);
                }
                if (p3aVar.J.U()) {
                    p3aVar.J.r(E, view, 0);
                    if (!p3aVar.J.U()) {
                        wy0Var.m(0, p3aVar2.r);
                    }
                    ck4 ck4Var = p3aVar.K;
                    int f1 = E.f1();
                    ck4Var.a = ca7.B0(E.k);
                    ck4Var.b = f1;
                }
                return true;
            default:
                return ((aaa) obj).U0(i, view);
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 19:
                ((RtpSender) obj).lambda$dispose$8(j);
                break;
            default:
                ((RtpTransceiver) obj).lambda$dispose$10(j);
                break;
        }
    }

    @Override // ym9
    public final uz5 e(pn9 pn9Var) {
        return uz5.K((ko9) ((tf8) this.b).b, pn9Var);
    }

    @Override // h6a
    public final void f(float f) {
        ca7 ca7Var = ((pr9) this.b).Z;
        if (ca7Var == null) {
            return;
        }
        ca7Var.b0 = f;
        MediaController.y().g0(ca7Var, f);
    }

    @Override // teb
    public final void h(boolean z) {
        pba pbaVar = (pba) this.b;
        if (pbaVar != null) {
            pbaVar.c();
        }
    }

    @Override // vkc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                jj9 jj9Var = (jj9) obj3;
                ggc ggcVar = (ggc) obj;
                kj9 kj9Var = jj9Var.w;
                if (ggcVar.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = jj9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption == null) {
                        TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = jj9Var.c;
                        if (tL_reportResultChooseOption == null) {
                            TLRPC.TL_reportResultAddComment tL_reportResultAddComment = jj9Var.d;
                            if (tL_reportResultAddComment == null) {
                                CharSequence charSequence = ggcVar.m;
                                int i = kj9.r1;
                                kj9Var.F0(charSequence, null, null);
                                break;
                            } else {
                                byte[] bArr = tL_reportResultAddComment.option;
                                if (bArr != null) {
                                    int i2 = kj9.r1;
                                    kj9Var.F0(null, bArr, null);
                                    break;
                                }
                            }
                        } else {
                            TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(ggcVar.d);
                            if (tL_messageReportOption != null) {
                                String str = tL_messageReportOption.text;
                                byte[] bArr2 = tL_messageReportOption.option;
                                int i3 = kj9.r1;
                                kj9Var.F0(str, bArr2, null);
                                break;
                            }
                        }
                    } else {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(ggcVar.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str2 = tL_sponsoredMessageReportOption.text;
                            byte[] bArr3 = tL_sponsoredMessageReportOption.option;
                            int i4 = kj9.r1;
                            kj9Var.F0(str2, bArr3, null);
                            break;
                        }
                    }
                }
                break;
            default:
                View view = (View) obj2;
                if (((cq9[]) obj3)[0] != null && (view instanceof xt9)) {
                    ((xt9) view).A();
                    break;
                }
                break;
        }
    }

    public final void j(Canvas canvas) {
        ty9 ty9Var = (ty9) this.b;
        Paint paint = ty9Var.K;
        RectF rectF = ty9Var.d;
        ty9Var.d(canvas);
        uy9 uy9Var = ty9Var.P;
        FrameLayout frameLayout = uy9Var.h;
        TextureView textureView = uy9Var.n;
        if (frameLayout.getVisibility() != 0 || frameLayout.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
        canvas.concat(frameLayout.getMatrix());
        float M = (1.0f - uy9Var.U) * am.M(12.0f);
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

    @Override // fw3
    public final void l() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                dn9 dn9Var = (dn9) obj;
                pn9 pn9Var = dn9Var.d;
                wl0 wl0Var = dn9Var.f;
                if (wl0Var != null) {
                    wl0Var.s = true;
                    wl0Var.r = pn9Var.r2;
                }
                if (wl0Var != null) {
                    TL_iv.PageBlock pageBlock = wl0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = zt9.f(pn9Var.getText());
                    }
                }
                kp9 kp9Var = dn9Var.h;
                if (kp9Var != null && dn9Var.f != null) {
                    kp9Var.a.d4();
                    break;
                }
                break;
            case 8:
                ((ct9) obj).g();
                break;
            default:
                kt9 kt9Var = (kt9) obj;
                wl0 wl0Var2 = kt9Var.a;
                if (wl0Var2 != null) {
                    wl0Var2.s = true;
                    wl0Var2.r = kt9Var.r.r2;
                }
                kt9Var.w();
                jp9 jp9Var = kt9Var.F;
                if (jp9Var != null && kt9Var.a != null) {
                    jp9Var.a.d4();
                    break;
                }
                break;
        }
    }

    @Override // wm0
    public final int m(ewb ewbVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override // ne9
    public final boolean o0(View view) {
        return false;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        ((nh7) this.b).run();
    }

    @Override // ni9
    public final void q(long j, o58 o58Var) {
        m4e.a(j, o58Var, ((f7a) this.b).c);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 16:
                RtpReceiver.lambda$setFrameDecryptor$5((FrameDecryptor) obj, j);
                break;
            default:
                RtpSender.lambda$setFrameEncryptor$7((FrameEncryptor) obj, j);
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a2, code lost:
    
        if (li7.s1(k5.a(r3).a).C(r0, r24, null, null) != false) goto L22;
     */
    @Override // ul3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t(am3 am3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, z7c z7cVar) {
        long j;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                oq9 oq9Var = (oq9) obj;
                if (arrayList.isEmpty() || ((yk7) arrayList.get(0)).a <= 0) {
                    return false;
                }
                oq9Var.run(((yk7) arrayList.get(0)).a);
                am3Var.finishFragment();
                return true;
            default:
                hl3 hl3Var = (hl3) obj;
                int i3 = hl3Var.K0;
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = hl3Var.C0;
                Iterator it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((ca7) hashMap.get((ck4) it.next()));
                }
                hashMap.clear();
                hl3Var.Q(false);
                if (arrayList.size() > 1 || ((yk7) arrayList.get(0)).a == djc.h(k5.a(i3).a).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((yk7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            ifa.B(k5.a(i3).a).q0(gfa.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        ifa.B(k5.a(i3).a).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    am3Var.finishFragment();
                } else {
                    long j3 = ((yk7) arrayList.get(0)).a;
                    Bundle k = ku2.k("scrollToTopOnResume", true);
                    if (!fi3.B(j3)) {
                        if (fi3.D(j3)) {
                            k.putLong("user_id", j3);
                        } else {
                            k.putLong("chat_id", -j3);
                        }
                        break;
                    } else {
                        k.putInt("enc_id", (int) (j3 & 4294967295L));
                    }
                    hw1 hw1Var = new hw1(k);
                    am3Var.presentFragment(hw1Var, true);
                    hw1Var.ec(arrayList2);
                }
                return true;
        }
    }

    @Override // ul3
    public final boolean u(am3 am3Var) {
        byte b = this.a;
        return false;
    }

    @Override // at5
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override // h6a
    public final void g(float f) {
    }

    @Override // at5
    public final void y0(int i, Drawable drawable) {
    }

    @Override // ne9
    public final void O(View view, float f, float f2) {
    }
}
