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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tn9 implements vw3, go9, vmc, im3, vd, o7a, tu9, lh0, wm0, xt5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, tf9, vz7, sj9, sf9, igb, aj2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tn9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // im3
    public final boolean G() {
        byte b = this.a;
        return false;
    }

    @Override // aj2
    public final void a() {
        wna wnaVar = (wna) this.b;
        float progress = 1.0f - (wnaVar.d.getProgress() * 0.143f);
        mf0 mf0Var = wnaVar.a;
        mf0Var.setScaleX(progress);
        mf0Var.setScaleY(progress);
        wnaVar.invalidate();
    }

    public final void b(int i) {
        un9 un9Var = (un9) this.b;
        un9Var.c = i;
        un9Var.e(i);
    }

    @Override // tf9
    public final boolean c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                x4a x4aVar = (x4a) obj;
                wy0 wy0Var = x4aVar.c;
                ab7 E = wy0Var.E(i);
                x4a x4aVar2 = (x4a) wy0Var.d;
                if (E == null) {
                    return false;
                }
                if (!x4aVar.J.u()) {
                    x4aVar.J.h();
                    wy0Var.m(0, x4aVar2.r);
                }
                if (x4aVar.J.u()) {
                    x4aVar.J.i(E, view, 0);
                    if (!x4aVar.J.u()) {
                        wy0Var.m(0, x4aVar2.r);
                    }
                    qk4 qk4Var = x4aVar.K;
                    int f1 = E.f1();
                    qk4Var.a = ab7.B0(E.k);
                    qk4Var.b = f1;
                }
                return true;
            default:
                return ((iba) obj).U0(i, view);
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setParameters$4;
        Boolean lambda$setDirection$5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 17:
                lambda$setParameters$4 = RtpSender.lambda$setParameters$4((RtpParameters) obj, j);
                return lambda$setParameters$4;
            default:
                lambda$setDirection$5 = RtpTransceiver.lambda$setDirection$5((RtpTransceiver.RtpTransceiverDirection) obj, j);
                return lambda$setDirection$5;
        }
    }

    @Override // go9
    public final s06 d(yo9 yo9Var) {
        return s06.K((tp9) ((kx8) this.b).b, yo9Var);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                ((RtpSender) obj).lambda$dispose$8(j);
                break;
            default:
                ((RtpTransceiver) obj).lambda$dispose$10(j);
                break;
        }
    }

    @Override // vw3
    public final void e() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                lo9 lo9Var = (lo9) obj;
                yo9 yo9Var = lo9Var.d;
                wl0 wl0Var = lo9Var.f;
                if (wl0Var != null) {
                    wl0Var.s = true;
                    wl0Var.r = yo9Var.r2;
                }
                if (wl0Var != null) {
                    TL_iv.PageBlock pageBlock = wl0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = hv9.f(yo9Var.getText());
                    }
                }
                sq9 sq9Var = lo9Var.h;
                if (sq9Var != null && lo9Var.f != null) {
                    sq9Var.a.d4();
                    break;
                }
                break;
            case 7:
                ((ku9) obj).g();
                break;
            default:
                su9 su9Var = (su9) obj;
                wl0 wl0Var2 = su9Var.a;
                if (wl0Var2 != null) {
                    wl0Var2.s = true;
                    wl0Var2.r = su9Var.r.r2;
                }
                su9Var.w();
                rq9 rq9Var = su9Var.F;
                if (rq9Var != null && su9Var.a != null) {
                    rq9Var.a.d4();
                    break;
                }
                break;
        }
    }

    @Override // o7a
    public final void f(float f) {
        ab7 ab7Var = ((xs9) this.b).Z;
        if (ab7Var == null) {
            return;
        }
        ab7Var.b0 = f;
        MediaController.y().f0(ab7Var, f);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0120  */
    @Override // sf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(float f, float f2, int i, View view) {
        long j;
        rba rbaVar = (rba) this.b;
        LinkedHashMap linkedHashMap = rbaVar.c2;
        qba qbaVar = rbaVar.P1;
        HashSet hashSet = rbaVar.V1;
        byte b = 3;
        if (view instanceof wub) {
            linkedHashMap.clear();
            rbaVar.Y0(true);
        } else if (view instanceof cca) {
            cca ccaVar = (cca) view;
            TLRPC.User user = ccaVar.getUser();
            TLRPC.Chat chat = ccaVar.getChat();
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
            if (hashSet.size() != 11 || rbaVar.i2 != 1) {
                j = 1;
                if (hashSet.size() != xo0.g() + 1 || rbaVar.i2 != 2) {
                    qbaVar.b(true, hashSet, new mba(rbaVar, (byte) 1), null);
                    rbaVar.d1(true, false);
                    if (chat != null && !bf2.t0(chat) && hashSet.contains(Long.valueOf(j2))) {
                        Context context = rbaVar.n1.getContext();
                        yxb yxbVar = rbaVar.H0;
                        hu huVar = new hu((Object) rbaVar, j2, (byte) 29);
                        mba mbaVar = new mba(rbaVar, (byte) 2);
                        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, context);
                        boolean V = bf2.V(chat);
                        String M0 = hi6.M0(V ? 2131753384 : 2131753382, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = hi6.M0(V ? 2131753383 : 2131753381, null);
                        alertDialog$Builder.j(hi6.M0(2131754479, "Add"), new o(atomicBoolean, mbaVar, (byte) 19));
                        alertDialog$Builder.g(hi6.M0(2131752564, "Cancel"), new jja(b));
                        alertDialog$Builder.i(new bg(atomicBoolean, huVar, (byte) 4));
                        alertDialog$Builder.o();
                    } else if (chat != null) {
                        rbaVar.T0();
                    }
                    if (view instanceof tba) {
                        return;
                    }
                    long hashCode = ((tba) view).getCountry().default_name.hashCode();
                    if (hashSet.contains(Long.valueOf(hashCode))) {
                        hashSet.remove(Long.valueOf(hashCode));
                    } else {
                        hashSet.add(Long.valueOf(hashCode));
                    }
                    if (hashSet.size() == xo0.i() + j && rbaVar.i2 == 3) {
                        hashSet.remove(Long.valueOf(hashCode));
                        rbaVar.a1();
                        return;
                    }
                    qbaVar.b(true, hashSet, new mba(rbaVar, (byte) 3), rbaVar.b2);
                    if (TextUtils.isEmpty(rbaVar.e2)) {
                        rbaVar.d1(true, false);
                        return;
                    }
                    rbaVar.e2 = null;
                    qbaVar.setText("");
                    rbaVar.d1(false, false);
                    rbaVar.d1(true, true);
                    return;
                }
            }
            hashSet.remove(Long.valueOf(j2));
            rbaVar.a1();
            return;
        }
        j = 1;
        if (view instanceof tba) {
        }
    }

    @Override // igb
    public final void i(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 27:
                wca wcaVar = (wca) obj;
                if (wcaVar != null) {
                    wcaVar.c();
                    break;
                }
                break;
            default:
                ufb ufbVar = (ufb) obj;
                if (z) {
                    ufbVar.p(30, false);
                    break;
                }
                break;
        }
    }

    @Override // vmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((jr9[]) this.b)[0] == null || !(view instanceof fv9)) {
            return;
        }
        ((fv9) view).A();
    }

    public final void k(Canvas canvas) {
        b0a b0aVar = (b0a) this.b;
        Paint paint = b0aVar.K;
        RectF rectF = b0aVar.d;
        b0aVar.d(canvas);
        c0a c0aVar = b0aVar.P;
        FrameLayout frameLayout = c0aVar.h;
        TextureView textureView = c0aVar.n;
        if (frameLayout.getVisibility() != 0 || frameLayout.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
        canvas.concat(frameLayout.getMatrix());
        float M = (1.0f - c0aVar.U) * bm.M(12.0f);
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

    @Override // wm0
    public final int m(yxb yxbVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override // vd
    public final void o(de deVar, int i) {
        ((ni7) this.b).run();
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a2, code lost:
    
        if (lj7.s1(k5.a(r3).a).C(r0, r24, null, null) != false) goto L22;
     */
    @Override // im3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, z9c z9cVar) {
        long j;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                vr9 vr9Var = (vr9) obj;
                if (arrayList.isEmpty() || ((yl7) arrayList.get(0)).a <= 0) {
                    return false;
                }
                vr9Var.run(((yl7) arrayList.get(0)).a);
                om3Var.finishFragment();
                return true;
            default:
                vl3 vl3Var = (vl3) obj;
                int i3 = vl3Var.K0;
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = vl3Var.C0;
                Iterator it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((ab7) hashMap.get((qk4) it.next()));
                }
                hashMap.clear();
                vl3Var.R(false);
                if (arrayList.size() > 1 || ((yl7) arrayList.get(0)).a == dlc.h(k5.a(i3).a).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((yl7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            qga.B(k5.a(i3).a).q0(oga.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        qga.B(k5.a(i3).a).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    om3Var.finishFragment();
                } else {
                    long j3 = ((yl7) arrayList.get(0)).a;
                    Bundle j4 = zu2.j("scrollToTopOnResume", true);
                    if (!si3.B(j3)) {
                        if (si3.D(j3)) {
                            j4.putLong("user_id", j3);
                        } else {
                            j4.putLong("chat_id", -j3);
                        }
                        break;
                    } else {
                        j4.putInt("enc_id", (int) (j3 & 4294967295L));
                    }
                    gw1 gw1Var = new gw1(j4);
                    om3Var.presentFragment(gw1Var, true);
                    gw1Var.bc(arrayList2);
                }
                return true;
        }
    }

    @Override // vz7
    public final ndd r1(View view, ndd nddVar) {
        m7a m7aVar = (m7a) this.b;
        uw5 I0 = bm.I0(nddVar, false);
        m7aVar.setPadding(I0.a, I0.b, I0.c, I0.d);
        return ndd.b;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                RtpReceiver.lambda$setFrameDecryptor$5((FrameDecryptor) obj, j);
                break;
            default:
                RtpSender.lambda$setFrameEncryptor$7((FrameEncryptor) obj, j);
                break;
        }
    }

    @Override // xt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        e0a e0aVar = (e0a) this.b;
        if (!z || z2) {
            return;
        }
        e0aVar.a();
    }

    @Override // sj9
    public final void u(long j, s68 s68Var) {
        o6e.a(j, s68Var, ((m8a) this.b).c);
    }

    @Override // im3
    public final boolean v(om3 om3Var) {
        byte b = this.a;
        return false;
    }

    @Override // sf9
    public final boolean z(View view) {
        return false;
    }

    @Override // o7a
    public final void h(float f) {
    }

    @Override // xt5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // xt5
    public final void x(int i, Drawable drawable) {
    }

    @Override // sf9
    public final void l(View view, float f, float f2) {
    }
}
