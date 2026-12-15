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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class un9 implements ww3, ho9, xmc, im3, vd, p7a, uu9, lh0, wm0, yt5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, uf9, wz7, tj9, tf9, jgb, aj2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ un9(Object obj, byte b) {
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
        xna xnaVar = (xna) this.b;
        float progress = 1.0f - (xnaVar.d.getProgress() * 0.143f);
        mf0 mf0Var = xnaVar.a;
        mf0Var.setScaleX(progress);
        mf0Var.setScaleY(progress);
        xnaVar.invalidate();
    }

    public final void b(int i) {
        vn9 vn9Var = (vn9) this.b;
        vn9Var.c = i;
        vn9Var.e(i);
    }

    @Override // uf9
    public final boolean c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                y4a y4aVar = (y4a) obj;
                wy0 wy0Var = y4aVar.c;
                bb7 E = wy0Var.E(i);
                y4a y4aVar2 = (y4a) wy0Var.d;
                if (E == null) {
                    return false;
                }
                if (!y4aVar.J.u()) {
                    y4aVar.J.h();
                    wy0Var.m(0, y4aVar2.r);
                }
                if (y4aVar.J.u()) {
                    y4aVar.J.i(E, view, 0);
                    if (!y4aVar.J.u()) {
                        wy0Var.m(0, y4aVar2.r);
                    }
                    rk4 rk4Var = y4aVar.K;
                    int f1 = E.f1();
                    rk4Var.a = bb7.B0(E.k);
                    rk4Var.b = f1;
                }
                return true;
            default:
                return ((jba) obj).U0(i, view);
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

    @Override // ho9
    public final t06 d(zo9 zo9Var) {
        return t06.K((up9) ((lx8) this.b).b, zo9Var);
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

    @Override // ww3
    public final void e() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                mo9 mo9Var = (mo9) obj;
                zo9 zo9Var = mo9Var.d;
                wl0 wl0Var = mo9Var.f;
                if (wl0Var != null) {
                    wl0Var.s = true;
                    wl0Var.r = zo9Var.r2;
                }
                if (wl0Var != null) {
                    TL_iv.PageBlock pageBlock = wl0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = iv9.f(zo9Var.getText());
                    }
                }
                tq9 tq9Var = mo9Var.h;
                if (tq9Var != null && mo9Var.f != null) {
                    tq9Var.a.d4();
                    break;
                }
                break;
            case 7:
                ((lu9) obj).g();
                break;
            default:
                tu9 tu9Var = (tu9) obj;
                wl0 wl0Var2 = tu9Var.a;
                if (wl0Var2 != null) {
                    wl0Var2.s = true;
                    wl0Var2.r = tu9Var.r.r2;
                }
                tu9Var.w();
                sq9 sq9Var = tu9Var.F;
                if (sq9Var != null && tu9Var.a != null) {
                    sq9Var.a.d4();
                    break;
                }
                break;
        }
    }

    @Override // p7a
    public final void f(float f) {
        bb7 bb7Var = ((ys9) this.b).Z;
        if (bb7Var == null) {
            return;
        }
        bb7Var.b0 = f;
        MediaController.y().f0(bb7Var, f);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0120  */
    @Override // tf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(float f, float f2, int i, View view) {
        long j;
        sba sbaVar = (sba) this.b;
        LinkedHashMap linkedHashMap = sbaVar.c2;
        rba rbaVar = sbaVar.P1;
        HashSet hashSet = sbaVar.V1;
        byte b = 3;
        if (view instanceof yub) {
            linkedHashMap.clear();
            sbaVar.Y0(true);
        } else if (view instanceof dca) {
            dca dcaVar = (dca) view;
            TLRPC.User user = dcaVar.getUser();
            TLRPC.Chat chat = dcaVar.getChat();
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
            if (hashSet.size() != 11 || sbaVar.i2 != 1) {
                j = 1;
                if (hashSet.size() != xo0.g() + 1 || sbaVar.i2 != 2) {
                    rbaVar.b(true, hashSet, new nba(sbaVar, (byte) 1), null);
                    sbaVar.d1(true, false);
                    if (chat != null && !bf2.t0(chat) && hashSet.contains(Long.valueOf(j2))) {
                        Context context = sbaVar.n1.getContext();
                        ayb aybVar = sbaVar.H0;
                        hu huVar = new hu((Object) sbaVar, j2, (byte) 29);
                        nba nbaVar = new nba(sbaVar, (byte) 2);
                        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context);
                        boolean V = bf2.V(chat);
                        String M0 = ii6.M0(V ? 2131753384 : 2131753382, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = ii6.M0(V ? 2131753383 : 2131753381, null);
                        alertDialog$Builder.j(ii6.M0(2131754479, "Add"), new o(atomicBoolean, nbaVar, (byte) 19));
                        alertDialog$Builder.g(ii6.M0(2131752564, "Cancel"), new kja(b));
                        alertDialog$Builder.i(new bg(atomicBoolean, huVar, (byte) 4));
                        alertDialog$Builder.o();
                    } else if (chat != null) {
                        sbaVar.T0();
                    }
                    if (view instanceof uba) {
                        return;
                    }
                    long hashCode = ((uba) view).getCountry().default_name.hashCode();
                    if (hashSet.contains(Long.valueOf(hashCode))) {
                        hashSet.remove(Long.valueOf(hashCode));
                    } else {
                        hashSet.add(Long.valueOf(hashCode));
                    }
                    if (hashSet.size() == xo0.i() + j && sbaVar.i2 == 3) {
                        hashSet.remove(Long.valueOf(hashCode));
                        sbaVar.a1();
                        return;
                    }
                    rbaVar.b(true, hashSet, new nba(sbaVar, (byte) 3), sbaVar.b2);
                    if (TextUtils.isEmpty(sbaVar.e2)) {
                        sbaVar.d1(true, false);
                        return;
                    }
                    sbaVar.e2 = null;
                    rbaVar.setText("");
                    sbaVar.d1(false, false);
                    sbaVar.d1(true, true);
                    return;
                }
            }
            hashSet.remove(Long.valueOf(j2));
            sbaVar.a1();
            return;
        }
        j = 1;
        if (view instanceof uba) {
        }
    }

    @Override // jgb
    public final void i(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 27:
                xca xcaVar = (xca) obj;
                if (xcaVar != null) {
                    xcaVar.c();
                    break;
                }
                break;
            default:
                vfb vfbVar = (vfb) obj;
                if (z) {
                    vfbVar.p(30, false);
                    break;
                }
                break;
        }
    }

    @Override // xmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((kr9[]) this.b)[0] == null || !(view instanceof gv9)) {
            return;
        }
        ((gv9) view).A();
    }

    public final void k(Canvas canvas) {
        c0a c0aVar = (c0a) this.b;
        Paint paint = c0aVar.K;
        RectF rectF = c0aVar.d;
        c0aVar.d(canvas);
        d0a d0aVar = c0aVar.P;
        FrameLayout frameLayout = d0aVar.h;
        TextureView textureView = d0aVar.n;
        if (frameLayout.getVisibility() != 0 || frameLayout.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
        canvas.concat(frameLayout.getMatrix());
        float M = (1.0f - d0aVar.U) * bm.M(12.0f);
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
    public final int m(ayb aybVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override // vd
    public final void o(de deVar, int i) {
        ((oi7) this.b).run();
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a2, code lost:
    
        if (mj7.s1(k5.a(r3).a).C(r0, r24, null, null) != false) goto L22;
     */
    @Override // im3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, bac bacVar) {
        long j;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                wr9 wr9Var = (wr9) obj;
                if (arrayList.isEmpty() || ((zl7) arrayList.get(0)).a <= 0) {
                    return false;
                }
                wr9Var.run(((zl7) arrayList.get(0)).a);
                om3Var.finishFragment();
                return true;
            default:
                vl3 vl3Var = (vl3) obj;
                int i3 = vl3Var.K0;
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = vl3Var.C0;
                Iterator it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((bb7) hashMap.get((rk4) it.next()));
                }
                hashMap.clear();
                vl3Var.R(false);
                if (arrayList.size() > 1 || ((zl7) arrayList.get(0)).a == glc.h(k5.a(i3).a).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((zl7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            rga.B(k5.a(i3).a).q0(pga.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        rga.B(k5.a(i3).a).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    om3Var.finishFragment();
                } else {
                    long j3 = ((zl7) arrayList.get(0)).a;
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

    @Override // wz7
    public final pdd r1(View view, pdd pddVar) {
        n7a n7aVar = (n7a) this.b;
        vw5 I0 = bm.I0(pddVar, false);
        n7aVar.setPadding(I0.a, I0.b, I0.c, I0.d);
        return pdd.b;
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

    @Override // yt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        f0a f0aVar = (f0a) this.b;
        if (!z || z2) {
            return;
        }
        f0aVar.a();
    }

    @Override // tj9
    public final void u(long j, t68 t68Var) {
        q6e.a(j, t68Var, ((n8a) this.b).c);
    }

    @Override // im3
    public final boolean v(om3 om3Var) {
        byte b = this.a;
        return false;
    }

    @Override // tf9
    public final boolean z(View view) {
        return false;
    }

    @Override // p7a
    public final void h(float f) {
    }

    @Override // yt5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // yt5
    public final void x(int i, Drawable drawable) {
    }

    @Override // tf9
    public final void l(View view, float f, float f2) {
    }
}
