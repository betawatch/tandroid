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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class am9 implements dw3, nm9, kkc, rl3, td, t5a, xs9, fh0, qm0, xr5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, sd9, th9, rd9, ceb, ki2, ek7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ am9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // rl3
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override // ek7
    public final void a(String str) {
        vdb storiesController;
        oqa oqaVar = ((ona) this.b).d;
        storiesController = oqaVar.getStoriesController();
        storiesController.q(oqaVar.m1, str, new hna(oqaVar, (byte) 1));
    }

    @Override // ki2
    public final void b() {
        tla tlaVar = (tla) this.b;
        float progress = 1.0f - (tlaVar.d.getProgress() * 0.143f);
        gf0 gf0Var = tlaVar.a;
        gf0Var.setScaleX(progress);
        gf0Var.setScaleY(progress);
        tlaVar.invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0123  */
    @Override // rd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(float f, float f2, int i, View view) {
        long j;
        w9a w9aVar = (w9a) this.b;
        LinkedHashMap linkedHashMap = w9aVar.c2;
        v9a v9aVar = w9aVar.P1;
        HashSet hashSet = w9aVar.V1;
        byte b = 0;
        if (view instanceof ksb) {
            linkedHashMap.clear();
            w9aVar.Y0(true);
        } else if (view instanceof haa) {
            haa haaVar = (haa) view;
            TLRPC.User user = haaVar.getUser();
            TLRPC.Chat chat = haaVar.getChat();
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
            if ((hashSet.size() == 11 && w9aVar.i2 == 1) || (hashSet.size() == ro0.g() + 1 && w9aVar.i2 == 2)) {
                hashSet.remove(Long.valueOf(j2));
                w9aVar.a1();
                return;
            }
            v9aVar.b(true, hashSet, new r9a(w9aVar, (byte) 1), null);
            w9aVar.d1(true, false);
            if (chat == null || se2.t0(chat) || !hashSet.contains(Long.valueOf(j2))) {
                j = 1;
                if (chat != null) {
                    w9aVar.T0();
                }
            } else {
                Context context = w9aVar.n1.getContext();
                nvb nvbVar = w9aVar.H0;
                j = 1;
                bu buVar = new bu((Object) w9aVar, j2, (byte) 29);
                r9a r9aVar = new r9a(w9aVar, (byte) 2);
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
                boolean V = se2.V(chat);
                String M0 = fg6.M0(V ? 2131753383 : 2131753381, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = fg6.M0(V ? 2131753382 : 2131753380, null);
                alertDialog$Builder.j(fg6.M0(2131754479, "Add"), new o(atomicBoolean, r9aVar, (byte) 19));
                alertDialog$Builder.g(fg6.M0(2131752563, "Cancel"), new dma(b));
                alertDialog$Builder.i(new vf(atomicBoolean, buVar, (byte) 4));
                alertDialog$Builder.o();
            }
            if (view instanceof y9a) {
                return;
            }
            long hashCode = ((y9a) view).getCountry().default_name.hashCode();
            if (hashSet.contains(Long.valueOf(hashCode))) {
                hashSet.remove(Long.valueOf(hashCode));
            } else {
                hashSet.add(Long.valueOf(hashCode));
            }
            if (hashSet.size() == ro0.i() + j && w9aVar.i2 == 3) {
                hashSet.remove(Long.valueOf(hashCode));
                w9aVar.a1();
                return;
            }
            v9aVar.b(true, hashSet, new r9a(w9aVar, (byte) 3), w9aVar.b2);
            if (TextUtils.isEmpty(w9aVar.e2)) {
                w9aVar.d1(true, false);
                return;
            }
            w9aVar.e2 = null;
            v9aVar.setText("");
            w9aVar.d1(false, false);
            w9aVar.d1(true, true);
            return;
        }
        j = 1;
        if (view instanceof y9a) {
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

    @Override // sd9
    public final boolean d(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                c3a c3aVar = (c3a) obj;
                ry0 ry0Var = c3aVar.c;
                k97 E = ry0Var.E(i);
                c3a c3aVar2 = (c3a) ry0Var.d;
                if (E == null) {
                    return false;
                }
                if (!c3aVar.J.v()) {
                    c3aVar.J.i();
                    ry0Var.m(0, c3aVar2.r);
                }
                if (c3aVar.J.v()) {
                    c3aVar.J.o(E, view, 0);
                    if (!c3aVar.J.v()) {
                        ry0Var.m(0, c3aVar2.r);
                    }
                    yj4 yj4Var = c3aVar.K;
                    int f1 = E.f1();
                    yj4Var.a = k97.B0(E.k);
                    yj4Var.b = f1;
                }
                return true;
            default:
                return ((n9a) obj).U0(i, view);
        }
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

    @Override // nm9
    public final sy5 e(en9 en9Var) {
        return sy5.K((yn9) ((n59) this.b).b, en9Var);
    }

    @Override // t5a
    public final void f(float f) {
        k97 k97Var = ((br9) this.b).Z;
        if (k97Var == null) {
            return;
        }
        k97Var.b0 = f;
        MediaController.z().k0(k97Var, f);
    }

    @Override // ceb
    public final void h(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 26:
                bba bbaVar = (bba) obj;
                if (bbaVar != null) {
                    bbaVar.c();
                    break;
                }
                break;
            default:
                odb odbVar = (odb) obj;
                if (z) {
                    odbVar.p(30, false);
                    break;
                }
                break;
        }
    }

    public final void i(int i) {
        bm9 bm9Var = (bm9) this.b;
        bm9Var.c = i;
        bm9Var.e(i);
    }

    public final void j(Canvas canvas) {
        gy9 gy9Var = (gy9) this.b;
        Paint paint = gy9Var.K;
        RectF rectF = gy9Var.d;
        gy9Var.d(canvas);
        hy9 hy9Var = gy9Var.P;
        FrameLayout frameLayout = hy9Var.h;
        TextureView textureView = hy9Var.n;
        if (frameLayout.getVisibility() != 0 || frameLayout.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
        canvas.concat(frameLayout.getMatrix());
        float M = (1.0f - hy9Var.U) * ul.M(12.0f);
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

    @Override // kkc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((op9[]) this.b)[0] == null || !(view instanceof kt9)) {
            return;
        }
        ((kt9) view).A();
    }

    @Override // qm0
    public final int l(nvb nvbVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override // th9
    public final void m(long j, r48 r48Var) {
        a4e.a(j, r48Var, ((r6a) this.b).c);
    }

    @Override // dw3
    public final void n() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                sm9 sm9Var = (sm9) obj;
                en9 en9Var = sm9Var.d;
                ql0 ql0Var = sm9Var.f;
                if (ql0Var != null) {
                    ql0Var.s = true;
                    ql0Var.r = en9Var.r2;
                }
                if (ql0Var != null) {
                    TL_iv.PageBlock pageBlock = ql0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = mt9.f(en9Var.getText());
                    }
                }
                xo9 xo9Var = sm9Var.h;
                if (xo9Var != null && sm9Var.f != null) {
                    xo9Var.a.d4();
                    break;
                }
                break;
            case 7:
                ((os9) obj).g();
                break;
            default:
                ws9 ws9Var = (ws9) obj;
                ql0 ql0Var2 = ws9Var.a;
                if (ql0Var2 != null) {
                    ql0Var2.s = true;
                    ql0Var2.r = ws9Var.r.r2;
                }
                ws9Var.w();
                wo9 wo9Var = ws9Var.F;
                if (wo9Var != null && ws9Var.a != null) {
                    wo9Var.a.d4();
                    break;
                }
                break;
        }
    }

    @Override // rd9
    public final boolean o0(View view) {
        return false;
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        ((hg7) this.b).run();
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

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a2, code lost:
    
        if (qh7.s1(k5.a(r3).a).C(r0, r24, null, null) != false) goto L22;
     */
    @Override // rl3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(xl3 xl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l7c l7cVar) {
        long j;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                aq9 aq9Var = (aq9) obj;
                if (arrayList.isEmpty() || ((fk7) arrayList.get(0)).a <= 0) {
                    return false;
                }
                aq9Var.run(((fk7) arrayList.get(0)).a);
                xl3Var.finishFragment();
                return true;
            default:
                el3 el3Var = (el3) obj;
                int i3 = el3Var.K0;
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = el3Var.C0;
                Iterator it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((k97) hashMap.get((yj4) it.next()));
                }
                hashMap.clear();
                el3Var.R(false);
                if (arrayList.size() > 1 || ((fk7) arrayList.get(0)).a == uic.h(k5.a(i3).a).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((fk7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            vea.B(k5.a(i3).a).q0(tea.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        vea.B(k5.a(i3).a).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    xl3Var.finishFragment();
                } else {
                    long j3 = ((fk7) arrayList.get(0)).a;
                    Bundle k = gu2.k("scrollToTopOnResume", true);
                    if (!ai3.B(j3)) {
                        if (ai3.D(j3)) {
                            k.putLong("user_id", j3);
                        } else {
                            k.putLong("chat_id", -j3);
                        }
                        break;
                    } else {
                        k.putInt("enc_id", (int) (j3 & 4294967295L));
                    }
                    gw1 gw1Var = new gw1(k);
                    xl3Var.presentFragment(gw1Var, true);
                    gw1Var.dc(arrayList2);
                }
                return true;
        }
    }

    @Override // rl3
    public final boolean u(xl3 xl3Var) {
        byte b = this.a;
        return false;
    }

    @Override // xr5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ky9 ky9Var = (ky9) this.b;
        if (!z || z2) {
            return;
        }
        ky9Var.a();
    }

    @Override // t5a
    public final void g(float f) {
    }

    @Override // xr5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // xr5
    public final void D(int i, Drawable drawable) {
    }

    @Override // rd9
    public final void Q(View view, float f, float f2) {
    }
}
