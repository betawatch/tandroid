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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qn9 implements tw3, do9, omc, hm3, vd, l7a, qu9, lh0, wm0, vt5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, qf9, sz7, pj9, pf9, fgb, aj2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qn9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // hm3
    public final boolean G() {
        byte b = this.a;
        return false;
    }

    @Override // aj2
    public final void a() {
        tna tnaVar = (tna) this.b;
        float progress = 1.0f - (tnaVar.d.getProgress() * 0.143f);
        mf0 mf0Var = tnaVar.a;
        mf0Var.setScaleX(progress);
        mf0Var.setScaleY(progress);
        tnaVar.invalidate();
    }

    public final void b(int i) {
        rn9 rn9Var = (rn9) this.b;
        rn9Var.c = i;
        rn9Var.e(i);
    }

    @Override // qf9
    public final boolean c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                u4a u4aVar = (u4a) obj;
                wy0 wy0Var = u4aVar.c;
                xa7 E = wy0Var.E(i);
                u4a u4aVar2 = (u4a) wy0Var.d;
                if (E == null) {
                    return false;
                }
                if (!u4aVar.J.u()) {
                    u4aVar.J.h();
                    wy0Var.m(0, u4aVar2.r);
                }
                if (u4aVar.J.u()) {
                    u4aVar.J.i(E, view, 0);
                    if (!u4aVar.J.u()) {
                        wy0Var.m(0, u4aVar2.r);
                    }
                    ok4 ok4Var = u4aVar.K;
                    int f1 = E.f1();
                    ok4Var.a = xa7.B0(E.k);
                    ok4Var.b = f1;
                }
                return true;
            default:
                return ((fba) obj).U0(i, view);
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

    @Override // do9
    public final q06 d(vo9 vo9Var) {
        return q06.K((pp9) ((hx8) this.b).b, vo9Var);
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

    @Override // tw3
    public final void e() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                io9 io9Var = (io9) obj;
                vo9 vo9Var = io9Var.d;
                wl0 wl0Var = io9Var.f;
                if (wl0Var != null) {
                    wl0Var.s = true;
                    wl0Var.r = vo9Var.r2;
                }
                if (wl0Var != null) {
                    TL_iv.PageBlock pageBlock = wl0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = ev9.f(vo9Var.getText());
                    }
                }
                pq9 pq9Var = io9Var.h;
                if (pq9Var != null && io9Var.f != null) {
                    pq9Var.a.d4();
                    break;
                }
                break;
            case 7:
                ((hu9) obj).g();
                break;
            default:
                pu9 pu9Var = (pu9) obj;
                wl0 wl0Var2 = pu9Var.a;
                if (wl0Var2 != null) {
                    wl0Var2.s = true;
                    wl0Var2.r = pu9Var.r.r2;
                }
                pu9Var.w();
                oq9 oq9Var = pu9Var.F;
                if (oq9Var != null && pu9Var.a != null) {
                    oq9Var.a.d4();
                    break;
                }
                break;
        }
    }

    @Override // l7a
    public final void f(float f) {
        xa7 xa7Var = ((us9) this.b).Z;
        if (xa7Var == null) {
            return;
        }
        xa7Var.b0 = f;
        MediaController.y().f0(xa7Var, f);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0120  */
    @Override // pf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(float f, float f2, int i, View view) {
        long j;
        oba obaVar = (oba) this.b;
        LinkedHashMap linkedHashMap = obaVar.c2;
        nba nbaVar = obaVar.P1;
        HashSet hashSet = obaVar.V1;
        byte b = 3;
        if (view instanceof pub) {
            linkedHashMap.clear();
            obaVar.Y0(true);
        } else if (view instanceof zba) {
            zba zbaVar = (zba) view;
            TLRPC.User user = zbaVar.getUser();
            TLRPC.Chat chat = zbaVar.getChat();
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
            if (hashSet.size() != 11 || obaVar.i2 != 1) {
                j = 1;
                if (hashSet.size() != xo0.g() + 1 || obaVar.i2 != 2) {
                    nbaVar.b(true, hashSet, new jba(obaVar, (byte) 1), null);
                    obaVar.d1(true, false);
                    if (chat != null && !bf2.t0(chat) && hashSet.contains(Long.valueOf(j2))) {
                        Context context = obaVar.n1.getContext();
                        rxb rxbVar = obaVar.H0;
                        hu huVar = new hu((Object) obaVar, j2, (byte) 29);
                        jba jbaVar = new jba(obaVar, (byte) 2);
                        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
                        boolean V = bf2.V(chat);
                        String M0 = fi6.M0(V ? 2131753384 : 2131753382, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = fi6.M0(V ? 2131753383 : 2131753381, null);
                        alertDialog$Builder.j(fi6.M0(2131754479, "Add"), new o(atomicBoolean, jbaVar, (byte) 19));
                        alertDialog$Builder.g(fi6.M0(2131752564, "Cancel"), new gja(b));
                        alertDialog$Builder.i(new bg(atomicBoolean, huVar, (byte) 4));
                        alertDialog$Builder.o();
                    } else if (chat != null) {
                        obaVar.T0();
                    }
                    if (view instanceof qba) {
                        return;
                    }
                    long hashCode = ((qba) view).getCountry().default_name.hashCode();
                    if (hashSet.contains(Long.valueOf(hashCode))) {
                        hashSet.remove(Long.valueOf(hashCode));
                    } else {
                        hashSet.add(Long.valueOf(hashCode));
                    }
                    if (hashSet.size() == xo0.i() + j && obaVar.i2 == 3) {
                        hashSet.remove(Long.valueOf(hashCode));
                        obaVar.a1();
                        return;
                    }
                    nbaVar.b(true, hashSet, new jba(obaVar, (byte) 3), obaVar.b2);
                    if (TextUtils.isEmpty(obaVar.e2)) {
                        obaVar.d1(true, false);
                        return;
                    }
                    obaVar.e2 = null;
                    nbaVar.setText("");
                    obaVar.d1(false, false);
                    obaVar.d1(true, true);
                    return;
                }
            }
            hashSet.remove(Long.valueOf(j2));
            obaVar.a1();
            return;
        }
        j = 1;
        if (view instanceof qba) {
        }
    }

    @Override // fgb
    public final void i(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 27:
                tca tcaVar = (tca) obj;
                if (tcaVar != null) {
                    tcaVar.c();
                    break;
                }
                break;
            default:
                rfb rfbVar = (rfb) obj;
                if (z) {
                    rfbVar.p(30, false);
                    break;
                }
                break;
        }
    }

    @Override // omc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((gr9[]) this.b)[0] == null || !(view instanceof cv9)) {
            return;
        }
        ((cv9) view).A();
    }

    public final void k(Canvas canvas) {
        yz9 yz9Var = (yz9) this.b;
        Paint paint = yz9Var.K;
        RectF rectF = yz9Var.d;
        yz9Var.d(canvas);
        zz9 zz9Var = yz9Var.P;
        FrameLayout frameLayout = zz9Var.h;
        TextureView textureView = zz9Var.n;
        if (frameLayout.getVisibility() != 0 || frameLayout.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
        canvas.concat(frameLayout.getMatrix());
        float M = (1.0f - zz9Var.U) * bm.M(12.0f);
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
    public final int m(rxb rxbVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override // vd
    public final void o(de deVar, int i) {
        ((ki7) this.b).run();
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a2, code lost:
    
        if (ij7.s1(k5.a(r3).a).C(r0, r24, null, null) != false) goto L22;
     */
    @Override // hm3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(nm3 nm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, s9c s9cVar) {
        long j;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                sr9 sr9Var = (sr9) obj;
                if (arrayList.isEmpty() || ((vl7) arrayList.get(0)).a <= 0) {
                    return false;
                }
                sr9Var.run(((vl7) arrayList.get(0)).a);
                nm3Var.finishFragment();
                return true;
            default:
                ul3 ul3Var = (ul3) obj;
                int i3 = ul3Var.K0;
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = ul3Var.C0;
                Iterator it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((xa7) hashMap.get((ok4) it.next()));
                }
                hashMap.clear();
                ul3Var.R(false);
                if (arrayList.size() > 1 || ((vl7) arrayList.get(0)).a == wkc.h(k5.a(i3).a).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((vl7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            nga.B(k5.a(i3).a).q0(lga.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        nga.B(k5.a(i3).a).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    nm3Var.finishFragment();
                } else {
                    long j3 = ((vl7) arrayList.get(0)).a;
                    Bundle j4 = zu2.j("scrollToTopOnResume", true);
                    if (!ri3.B(j3)) {
                        if (ri3.D(j3)) {
                            j4.putLong("user_id", j3);
                        } else {
                            j4.putLong("chat_id", -j3);
                        }
                        break;
                    } else {
                        j4.putInt("enc_id", (int) (j3 & 4294967295L));
                    }
                    gw1 gw1Var = new gw1(j4);
                    nm3Var.presentFragment(gw1Var, true);
                    gw1Var.bc(arrayList2);
                }
                return true;
        }
    }

    @Override // sz7
    public final edd r1(View view, edd eddVar) {
        j7a j7aVar = (j7a) this.b;
        sw5 I0 = bm.I0(eddVar, false);
        j7aVar.setPadding(I0.a, I0.b, I0.c, I0.d);
        return edd.b;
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

    @Override // vt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        b0a b0aVar = (b0a) this.b;
        if (!z || z2) {
            return;
        }
        b0aVar.a();
    }

    @Override // hm3
    public final boolean u(nm3 nm3Var) {
        byte b = this.a;
        return false;
    }

    @Override // pj9
    public final void v(long j, p68 p68Var) {
        e6e.a(j, p68Var, ((j8a) this.b).c);
    }

    @Override // pf9
    public final boolean z(View view) {
        return false;
    }

    @Override // l7a
    public final void h(float f) {
    }

    @Override // vt5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // vt5
    public final void x(int i, Drawable drawable) {
    }

    @Override // pf9
    public final void l(View view, float f, float f2) {
    }
}
