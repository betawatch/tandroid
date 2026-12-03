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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ik9 implements xv3, vk9, nic, ll3, md, a4a, hr9, zg0, km0, hr5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, bc9, cg9, ac9, dcb, fi2, mj7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ik9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // hr5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        qw9 qw9Var = (qw9) this.b;
        if (!z || z2) {
            return;
        }
        qw9Var.a();
    }

    @Override // ll3
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override // mj7
    public final void a(String str) {
        wbb storiesController;
        toa toaVar = ((sla) this.b).d;
        storiesController = toaVar.getStoriesController();
        storiesController.q(toaVar.m1, str, new mla(toaVar, (byte) 1));
    }

    @Override // fi2
    public final void b() {
        bka bkaVar = (bka) this.b;
        float progress = 1.0f - (bkaVar.d.getProgress() * 0.143f);
        af0 af0Var = bkaVar.a;
        af0Var.setScaleX(progress);
        af0Var.setScaleY(progress);
        bkaVar.invalidate();
    }

    @Override // bc9
    public final boolean c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                k1a k1aVar = (k1a) obj;
                ly0 ly0Var = k1aVar.c;
                s87 E = ly0Var.E(i);
                k1a k1aVar2 = (k1a) ly0Var.d;
                if (E == null) {
                    return false;
                }
                if (!k1aVar.J.x0()) {
                    k1aVar.J.i();
                    ly0Var.m(0, k1aVar2.r);
                }
                if (k1aVar.J.x0()) {
                    k1aVar.J.s(E, view, 0);
                    if (!k1aVar.J.x0()) {
                        ly0Var.m(0, k1aVar2.r);
                    }
                    lj4 lj4Var = k1aVar.K;
                    int e1 = E.e1();
                    lj4Var.a = s87.B0(E.k);
                    lj4Var.b = e1;
                }
                return true;
            default:
                return ((u7a) obj).U0(i, view);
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

    public final void d(int i) {
        jk9 jk9Var = (jk9) this.b;
        jk9Var.c = i;
        jk9Var.e(i);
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

    @Override // vk9
    public final by5 e(ml9 ml9Var) {
        return by5.K((gm9) ((fw8) this.b).b, ml9Var);
    }

    @Override // nic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((xn9[]) this.b)[0] == null || !(view instanceof tr9)) {
            return;
        }
        ((tr9) view).A();
    }

    @Override // ac9
    public final boolean f0(View view) {
        return false;
    }

    @Override // a4a
    public final void g(float f) {
        s87 s87Var = ((lp9) this.b).Z;
        if (s87Var == null) {
            return;
        }
        s87Var.b0 = f;
        MediaController.y().j0(s87Var, f);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0125  */
    @Override // ac9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(float f, float f2, int i, View view) {
        long j;
        d8a d8aVar = (d8a) this.b;
        LinkedHashMap linkedHashMap = d8aVar.c2;
        c8a c8aVar = d8aVar.P1;
        HashSet hashSet = d8aVar.V1;
        if (view instanceof pqb) {
            linkedHashMap.clear();
            d8aVar.Y0(true);
        } else if (view instanceof o8a) {
            o8a o8aVar = (o8a) view;
            TLRPC.User user = o8aVar.getUser();
            TLRPC.Chat chat = o8aVar.getChat();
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
            if ((hashSet.size() == 11 && d8aVar.i2 == 1) || (hashSet.size() == lo0.g() + 1 && d8aVar.i2 == 2)) {
                hashSet.remove(Long.valueOf(j2));
                d8aVar.a1();
                return;
            }
            c8aVar.b(true, hashSet, new y7a(d8aVar, (byte) 1), null);
            d8aVar.d1(true, false);
            if (chat == null || ne2.t0(chat) || !hashSet.contains(Long.valueOf(j2))) {
                j = 1;
                if (chat != null) {
                    d8aVar.T0();
                }
            } else {
                Context context = d8aVar.n1.getContext();
                rtb rtbVar = d8aVar.H0;
                j = 1;
                vt vtVar = new vt((Object) d8aVar, j2, (byte) 29);
                y7a y7aVar = new y7a(d8aVar, (byte) 2);
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
                boolean V = ne2.V(chat);
                String M0 = of6.M0(V ? 2131753382 : 2131753380, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = of6.M0(V ? 2131753381 : 2131753379, null);
                alertDialog$Builder.j(of6.M0(2131754479, "Add"), new o(atomicBoolean, y7aVar, (byte) 19));
                alertDialog$Builder.g(of6.M0(2131752562, "Cancel"), new cx9((byte) 26));
                alertDialog$Builder.i(new of(atomicBoolean, vtVar, (byte) 4));
                alertDialog$Builder.o();
            }
            if (view instanceof f8a) {
                return;
            }
            long hashCode = ((f8a) view).getCountry().default_name.hashCode();
            if (hashSet.contains(Long.valueOf(hashCode))) {
                hashSet.remove(Long.valueOf(hashCode));
            } else {
                hashSet.add(Long.valueOf(hashCode));
            }
            if (hashSet.size() == lo0.i() + j && d8aVar.i2 == 3) {
                hashSet.remove(Long.valueOf(hashCode));
                d8aVar.a1();
                return;
            }
            c8aVar.b(true, hashSet, new y7a(d8aVar, (byte) 3), d8aVar.b2);
            if (TextUtils.isEmpty(d8aVar.e2)) {
                d8aVar.d1(true, false);
                return;
            }
            d8aVar.e2 = null;
            c8aVar.setText("");
            d8aVar.d1(false, false);
            d8aVar.d1(true, true);
            return;
        }
        j = 1;
        if (view instanceof f8a) {
        }
    }

    @Override // dcb
    public final void j(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 26:
                i9a i9aVar = (i9a) obj;
                if (i9aVar != null) {
                    i9aVar.c();
                    break;
                }
                break;
            default:
                pbb pbbVar = (pbb) obj;
                if (z) {
                    pbbVar.p(30, false);
                    break;
                }
                break;
        }
    }

    public final void k(Canvas canvas) {
        mw9 mw9Var = (mw9) this.b;
        Paint paint = mw9Var.K;
        RectF rectF = mw9Var.d;
        mw9Var.d(canvas);
        nw9 nw9Var = mw9Var.P;
        FrameLayout frameLayout = nw9Var.h;
        TextureView textureView = nw9Var.n;
        if (frameLayout.getVisibility() != 0 || frameLayout.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
        canvas.concat(frameLayout.getMatrix());
        float M = (1.0f - nw9Var.U) * ol.M(12.0f);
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

    @Override // km0
    public final int l(rtb rtbVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        ((pf7) this.b).run();
    }

    @Override // xv3
    public final void o() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                al9 al9Var = (al9) obj;
                ml9 ml9Var = al9Var.d;
                jl0 jl0Var = al9Var.f;
                if (jl0Var != null) {
                    jl0Var.s = true;
                    jl0Var.r = ml9Var.r2;
                }
                if (jl0Var != null) {
                    TL_iv.PageBlock pageBlock = jl0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = vr9.f(ml9Var.getText());
                    }
                }
                gn9 gn9Var = al9Var.h;
                if (gn9Var != null && al9Var.f != null) {
                    gn9Var.a.d4();
                    break;
                }
                break;
            case 7:
                ((yq9) obj).g();
                break;
            default:
                gr9 gr9Var = (gr9) obj;
                jl0 jl0Var2 = gr9Var.a;
                if (jl0Var2 != null) {
                    jl0Var2.s = true;
                    jl0Var2.r = gr9Var.r.r2;
                }
                gr9Var.w();
                fn9 fn9Var = gr9Var.F;
                if (fn9Var != null && gr9Var.a != null) {
                    fn9Var.a.d4();
                    break;
                }
                break;
        }
    }

    @Override // cg9
    public final void q(long j, c38 c38Var) {
        f2e.a(j, c38Var, ((y4a) this.b).c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a2, code lost:
    
        if (yg7.s1(k5.a(r3).a).C(r0, r24, null, null) != false) goto L22;
     */
    @Override // ll3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, q5c q5cVar) {
        long j;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                jo9 jo9Var = (jo9) obj;
                if (arrayList.isEmpty() || ((nj7) arrayList.get(0)).a <= 0) {
                    return false;
                }
                jo9Var.run(((nj7) arrayList.get(0)).a);
                rl3Var.finishFragment();
                return true;
            default:
                yk3 yk3Var = (yk3) obj;
                int i3 = yk3Var.K0;
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = yk3Var.C0;
                Iterator it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((s87) hashMap.get((lj4) it.next()));
                }
                hashMap.clear();
                yk3Var.Q(false);
                if (arrayList.size() > 1 || ((nj7) arrayList.get(0)).a == xgc.h(k5.a(i3).a).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((nj7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            cda.B(k5.a(i3).a).q0(ada.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        cda.B(k5.a(i3).a).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    rl3Var.finishFragment();
                } else {
                    long j3 = ((nj7) arrayList.get(0)).a;
                    Bundle l = wt2.l("scrollToTopOnResume", true);
                    if (!uh3.B(j3)) {
                        if (uh3.D(j3)) {
                            l.putLong("user_id", j3);
                        } else {
                            l.putLong("chat_id", -j3);
                        }
                        break;
                    } else {
                        l.putInt("enc_id", (int) (j3 & 4294967295L));
                    }
                    bw1 bw1Var = new bw1(l);
                    rl3Var.presentFragment(bw1Var, true);
                    bw1Var.cc(arrayList2);
                }
                return true;
        }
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

    @Override // ll3
    public final boolean t(rl3 rl3Var) {
        byte b = this.a;
        return false;
    }

    @Override // a4a
    public final void i(float f) {
    }

    @Override // hr5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // hr5
    public final void H(int i, Drawable drawable) {
    }

    @Override // ac9
    public final void J(View view, float f, float f2) {
    }
}
