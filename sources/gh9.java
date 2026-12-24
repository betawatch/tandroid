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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gh9 implements aqc, xw3, eq9, im3, vd, m9a, rw9, lh0, um0, ku5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, rh9, l18, ql9, qh9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gh9(qh3 qh3Var, ck9 ck9Var) {
        this.a = (byte) 1;
        this.b = qh3Var;
    }

    @Override // im3
    public final boolean H() {
        byte b = this.a;
        return false;
    }

    @Override // l18
    public final bhd N1(View view, bhd bhdVar) {
        k9a k9aVar = (k9a) this.b;
        hx5 J0 = bm.J0(bhdVar, false);
        k9aVar.setPadding(J0.a, J0.b, J0.c, J0.d);
        return bhd.b;
    }

    public final void a(int i) {
        sp9 sp9Var = (sp9) this.b;
        sp9Var.c = i;
        sp9Var.e(i);
    }

    public final void b(Canvas canvas) {
        x1a x1aVar = (x1a) this.b;
        Paint paint = x1aVar.K;
        RectF rectF = x1aVar.d;
        x1aVar.d(canvas);
        y1a y1aVar = x1aVar.P;
        FrameLayout frameLayout = y1aVar.h;
        TextureView textureView = y1aVar.n;
        if (frameLayout.getVisibility() != 0 || frameLayout.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
        canvas.concat(frameLayout.getMatrix());
        float M = (1.0f - y1aVar.U) * bm.M(12.0f);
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

    @Override // m9a
    public final void c(float f) {
        fc7 fc7Var = ((vu9) this.b).Z;
        if (fc7Var == null) {
            return;
        }
        fc7Var.b0 = f;
        MediaController.y().f0(fc7Var, f);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setParameters$4;
        Boolean lambda$setDirection$5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 20:
                lambda$setParameters$4 = RtpSender.lambda$setParameters$4((RtpParameters) obj, j);
                return lambda$setParameters$4;
            default:
                lambda$setDirection$5 = RtpTransceiver.lambda$setDirection$5((RtpTransceiver.RtpTransceiverDirection) obj, j);
                return lambda$setDirection$5;
        }
    }

    @Override // eq9
    public final g16 d(wq9 wq9Var) {
        return g16.K((sr9) ((wh8) this.b).b, wq9Var);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                ((RtpSender) obj).lambda$dispose$8(j);
                break;
            default:
                ((RtpTransceiver) obj).lambda$dispose$10(j);
                break;
        }
    }

    @Override // rh9
    public final boolean e(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 24:
                w6a w6aVar = (w6a) obj;
                sy0 sy0Var = w6aVar.c;
                fc7 E = sy0Var.E(i);
                w6a w6aVar2 = (w6a) sy0Var.d;
                if (E == null) {
                    return false;
                }
                if (!w6aVar.J.m()) {
                    w6aVar.J.c();
                    sy0Var.m(0, w6aVar2.r);
                }
                if (w6aVar.J.m()) {
                    w6aVar.J.f(E, view, 0);
                    if (!w6aVar.J.m()) {
                        sy0Var.m(0, w6aVar2.r);
                    }
                    nk4 nk4Var = w6aVar.K;
                    int i1 = E.i1();
                    nk4Var.a = fc7.E0(E.k);
                    nk4Var.b = i1;
                }
                return true;
            default:
                return ((gda) obj).V0(i, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x011e  */
    @Override // qh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(float f, float f2, int i, View view) {
        long j;
        pda pdaVar = (pda) this.b;
        LinkedHashMap linkedHashMap = pdaVar.c2;
        oda odaVar = pdaVar.P1;
        HashSet hashSet = pdaVar.V1;
        byte b = 3;
        byte b2 = 1;
        if (view instanceof gxb) {
            linkedHashMap.clear();
            pdaVar.Z0(true);
        } else if (view instanceof aea) {
            aea aeaVar = (aea) view;
            TLRPC.User user = aeaVar.getUser();
            TLRPC.Chat chat = aeaVar.getChat();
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
            if (hashSet.size() != 11 || pdaVar.i2 != 1) {
                j = 1;
                if (hashSet.size() != vo0.g() + 1 || pdaVar.i2 != 2) {
                    odaVar.b(true, hashSet, new kda(pdaVar, (byte) 1), null);
                    pdaVar.e1(true, false);
                    if (chat != null && !bf2.t0(chat) && hashSet.contains(Long.valueOf(j2))) {
                        Context context = pdaVar.n1.getContext();
                        k0c k0cVar = pdaVar.H0;
                        fr9 fr9Var = new fr9(pdaVar, j2, b2);
                        kda kdaVar = new kda(pdaVar, (byte) 2);
                        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
                        boolean V = bf2.V(chat);
                        String M0 = wi6.M0(V ? 2131753384 : 2131753382, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = wi6.M0(V ? 2131753383 : 2131753381, null);
                        alertDialog$Builder.j(wi6.M0(2131754479, "Add"), new o(atomicBoolean, kdaVar, (byte) 19));
                        alertDialog$Builder.g(wi6.M0(2131752564, "Cancel"), new ila(b));
                        alertDialog$Builder.i(new bg(atomicBoolean, fr9Var, (byte) 4));
                        alertDialog$Builder.o();
                    } else if (chat != null) {
                        pdaVar.U0();
                    }
                    if (view instanceof rda) {
                        return;
                    }
                    long hashCode = ((rda) view).getCountry().default_name.hashCode();
                    if (hashSet.contains(Long.valueOf(hashCode))) {
                        hashSet.remove(Long.valueOf(hashCode));
                    } else {
                        hashSet.add(Long.valueOf(hashCode));
                    }
                    if (hashSet.size() == vo0.i() + j && pdaVar.i2 == 3) {
                        hashSet.remove(Long.valueOf(hashCode));
                        pdaVar.b1();
                        return;
                    }
                    odaVar.b(true, hashSet, new kda(pdaVar, (byte) 3), pdaVar.b2);
                    if (TextUtils.isEmpty(pdaVar.e2)) {
                        pdaVar.e1(true, false);
                        return;
                    }
                    pdaVar.e2 = null;
                    odaVar.setText("");
                    pdaVar.e1(false, false);
                    pdaVar.e1(true, true);
                    return;
                }
            }
            hashSet.remove(Long.valueOf(j2));
            pdaVar.b1();
            return;
        }
        j = 1;
        if (view instanceof rda) {
        }
    }

    @Override // aqc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((bi9) obj3).V0(((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), (Canvas) obj, (RectF) obj2);
                break;
            case 1:
            default:
                View view = (View) obj2;
                if (((ht9[]) obj3)[0] != null && (view instanceof dx9)) {
                    ((dx9) view).A();
                    break;
                }
                break;
            case 2:
                lm9 lm9Var = (lm9) obj3;
                ykc ykcVar = (ykc) obj;
                mm9 mm9Var = lm9Var.w;
                if (ykcVar.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = lm9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption == null) {
                        TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = lm9Var.c;
                        if (tL_reportResultChooseOption == null) {
                            TLRPC.TL_reportResultAddComment tL_reportResultAddComment = lm9Var.d;
                            if (tL_reportResultAddComment == null) {
                                CharSequence charSequence = ykcVar.m;
                                int i = mm9.r1;
                                mm9Var.G0(charSequence, null, null);
                                break;
                            } else {
                                byte[] bArr = tL_reportResultAddComment.option;
                                if (bArr != null) {
                                    int i2 = mm9.r1;
                                    mm9Var.G0(null, bArr, null);
                                    break;
                                }
                            }
                        } else {
                            TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(ykcVar.d);
                            if (tL_messageReportOption != null) {
                                String str = tL_messageReportOption.text;
                                byte[] bArr2 = tL_messageReportOption.option;
                                int i3 = mm9.r1;
                                mm9Var.G0(str, bArr2, null);
                                break;
                            }
                        }
                    } else {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(ykcVar.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str2 = tL_sponsoredMessageReportOption.text;
                            byte[] bArr3 = tL_sponsoredMessageReportOption.option;
                            int i4 = mm9.r1;
                            mm9Var.G0(str2, bArr3, null);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // um0
    public final int m(k0c k0cVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override // xw3
    public final void p() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                jq9 jq9Var = (jq9) obj;
                wq9 wq9Var = jq9Var.d;
                vl0 vl0Var = jq9Var.f;
                if (vl0Var != null) {
                    vl0Var.s = true;
                    vl0Var.r = wq9Var.r2;
                }
                if (vl0Var != null) {
                    TL_iv.PageBlock pageBlock = vl0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = fx9.f(wq9Var.getText());
                    }
                }
                qs9 qs9Var = jq9Var.h;
                if (qs9Var != null && jq9Var.f != null) {
                    qs9Var.a.e4();
                    break;
                }
                break;
            case 10:
                ((iw9) obj).g();
                break;
            default:
                qw9 qw9Var = (qw9) obj;
                vl0 vl0Var2 = qw9Var.a;
                if (vl0Var2 != null) {
                    vl0Var2.s = true;
                    vl0Var2.r = qw9Var.r.r2;
                }
                qw9Var.w();
                ps9 ps9Var = qw9Var.F;
                if (ps9Var != null && qw9Var.a != null) {
                    ps9Var.a.e4();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a2, code lost:
    
        if (pk7.u1(k5.a(r3).a).C(r0, r24, null, null) != false) goto L22;
     */
    @Override // im3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, scc sccVar) {
        long j;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                tt9 tt9Var = (tt9) obj;
                if (arrayList.isEmpty() || ((dn7) arrayList.get(0)).a <= 0) {
                    return false;
                }
                tt9Var.run(((dn7) arrayList.get(0)).a);
                om3Var.finishFragment();
                return true;
            default:
                ul3 ul3Var = (ul3) obj;
                int i3 = ul3Var.K0;
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = ul3Var.C0;
                Iterator it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((fc7) hashMap.get((nk4) it.next()));
                }
                hashMap.clear();
                ul3Var.R(false);
                if (arrayList.size() > 1 || ((dn7) arrayList.get(0)).a == znc.h(k5.a(i3).a).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((dn7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            pia.B(k5.a(i3).a).q0(nia.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        pia.B(k5.a(i3).a).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    om3Var.finishFragment();
                } else {
                    long j3 = ((dn7) arrayList.get(0)).a;
                    Bundle j4 = xu2.j("scrollToTopOnResume", true);
                    if (!qi3.B(j3)) {
                        if (qi3.D(j3)) {
                            j4.putLong("user_id", j3);
                        } else {
                            j4.putLong("chat_id", -j3);
                        }
                        break;
                    } else {
                        j4.putInt("enc_id", (int) (j3 & 4294967295L));
                    }
                    zv1 zv1Var = new zv1(j4);
                    om3Var.presentFragment(zv1Var, true);
                    zv1Var.ec(arrayList2);
                }
                return true;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                RtpReceiver.lambda$setFrameDecryptor$5((FrameDecryptor) obj, j);
                break;
            default:
                RtpSender.lambda$setFrameEncryptor$7((FrameEncryptor) obj, j);
                break;
        }
    }

    @Override // im3
    public final boolean t(om3 om3Var) {
        byte b = this.a;
        return false;
    }

    @Override // vd
    public final void u(de deVar, int i) {
        ((sj7) this.b).run();
    }

    @Override // qh9
    public final boolean v(View view) {
        return false;
    }

    @Override // ku5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        a2a a2aVar = (a2a) this.b;
        if (!z || z2) {
            return;
        }
        a2aVar.a();
    }

    @Override // ql9
    public final void x(long j, m88 m88Var) {
        w9e.a(j, m88Var, ((kaa) this.b).c);
    }

    public /* synthetic */ gh9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // m9a
    public final void g(float f) {
    }

    @Override // ku5
    public final void o(ImageReceiver imageReceiver) {
    }

    @Override // ku5
    public final void G(int i, Drawable drawable) {
    }

    @Override // qh9
    public final void s(View view, float f, float f2) {
    }
}
