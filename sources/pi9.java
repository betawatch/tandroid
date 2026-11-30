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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi9 implements ju3, cj9, lgc, ak3, fd, i2a, op9, cg0, nl0, rp5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, ha9, ie9, ga9, gab, zg2, sh7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pi9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ak3
    public final boolean E() {
        byte b = this.a;
        return false;
    }

    @Override // sh7
    public final void a(String str) {
        z9b storiesController;
        yma ymaVar = ((yja) this.b).d;
        storiesController = ymaVar.getStoriesController();
        storiesController.q(ymaVar.m1, str, new sja(ymaVar, (byte) 1));
    }

    @Override // zg2
    public final void b() {
        gia giaVar = (gia) this.b;
        float progress = 1.0f - (giaVar.d.getProgress() * 0.143f);
        de0 de0Var = giaVar.a;
        de0Var.setScaleX(progress);
        de0Var.setScaleY(progress);
        giaVar.invalidate();
    }

    public final void c(int i) {
        qi9 qi9Var = (qi9) this.b;
        qi9Var.c = i;
        qi9Var.e(i);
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

    @Override // ha9
    public final boolean d(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                rz9 rz9Var = (rz9) obj;
                ox0 ox0Var = rz9Var.c;
                a77 E = ox0Var.E(i);
                rz9 rz9Var2 = (rz9) ox0Var.d;
                if (E == null) {
                    return false;
                }
                if (!rz9Var.J.u()) {
                    rz9Var.J.e();
                    ox0Var.l(0, rz9Var2.r);
                }
                if (rz9Var.J.u()) {
                    rz9Var.J.h(E, view, 0);
                    if (!rz9Var.J.u()) {
                        ox0Var.l(0, rz9Var2.r);
                    }
                    th4 th4Var = rz9Var.K;
                    int e1 = E.e1();
                    th4Var.a = a77.B0(E.k);
                    th4Var.b = e1;
                }
                return true;
            default:
                return ((c6a) obj).a1(i, view);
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

    @Override // cj9
    public final jw5 e(tj9 tj9Var) {
        return jw5.K((nk9) ((eb9) this.b).b, tj9Var);
    }

    @Override // lgc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((em9[]) this.b)[0] == null || !(view instanceof aq9)) {
            return;
        }
        ((aq9) view).A();
    }

    @Override // i2a
    public final void g(float f) {
        a77 a77Var = ((rn9) this.b).Z;
        if (a77Var == null) {
            return;
        }
        a77Var.b0 = f;
        MediaController.z().k0(a77Var, f);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0125  */
    @Override // ga9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(float f, float f2, int i, View view) {
        long j;
        l6a l6aVar = (l6a) this.b;
        LinkedHashMap linkedHashMap = l6aVar.g2;
        k6a k6aVar = l6aVar.T1;
        HashSet hashSet = l6aVar.Z1;
        if (view instanceof pob) {
            linkedHashMap.clear();
            l6aVar.e1(true);
        } else if (view instanceof w6a) {
            w6a w6aVar = (w6a) view;
            TLRPC.User user = w6aVar.getUser();
            TLRPC.Chat chat = w6aVar.getChat();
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
            if ((hashSet.size() == 11 && l6aVar.m2 == 1) || (hashSet.size() == on0.g() + 1 && l6aVar.m2 == 2)) {
                hashSet.remove(Long.valueOf(j2));
                l6aVar.g1();
                return;
            }
            k6aVar.b(true, hashSet, new g6a(l6aVar, (byte) 1), null);
            l6aVar.j1(true, false);
            if (chat == null || gd2.t0(chat) || !hashSet.contains(Long.valueOf(j2))) {
                j = 1;
                if (chat != null) {
                    l6aVar.Z0();
                }
            } else {
                Context context = l6aVar.r1.getContext();
                trb trbVar = l6aVar.J0;
                j = 1;
                jt jtVar = new jt((Object) l6aVar, j2, (byte) 29);
                g6a g6aVar = new g6a(l6aVar, (byte) 2);
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
                boolean V = gd2.V(chat);
                String M0 = xd6.M0(V ? 2131753382 : 2131753380, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = xd6.M0(V ? 2131753381 : 2131753379, null);
                alertDialog$Builder.j(xd6.M0(2131754479, "Add"), new o(atomicBoolean, g6aVar, (byte) 19));
                alertDialog$Builder.g(xd6.M0(2131752562, "Cancel"), new bv9((byte) 27));
                alertDialog$Builder.i(new gf(atomicBoolean, jtVar, (byte) 4));
                alertDialog$Builder.o();
            }
            if (view instanceof n6a) {
                return;
            }
            long hashCode = ((n6a) view).getCountry().default_name.hashCode();
            if (hashSet.contains(Long.valueOf(hashCode))) {
                hashSet.remove(Long.valueOf(hashCode));
            } else {
                hashSet.add(Long.valueOf(hashCode));
            }
            if (hashSet.size() == on0.i() + j && l6aVar.m2 == 3) {
                hashSet.remove(Long.valueOf(hashCode));
                l6aVar.g1();
                return;
            }
            k6aVar.b(true, hashSet, new g6a(l6aVar, (byte) 3), l6aVar.f2);
            if (TextUtils.isEmpty(l6aVar.i2)) {
                l6aVar.j1(true, false);
                return;
            }
            l6aVar.i2 = null;
            k6aVar.setText("");
            l6aVar.j1(false, false);
            l6aVar.j1(true, true);
            return;
        }
        j = 1;
        if (view instanceof n6a) {
        }
    }

    @Override // gab
    public final void j(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 26:
                q7a q7aVar = (q7a) obj;
                if (q7aVar != null) {
                    q7aVar.c();
                    break;
                }
                break;
            default:
                s9b s9bVar = (s9b) obj;
                if (z) {
                    s9bVar.p(30, false);
                    break;
                }
                break;
        }
    }

    @Override // nl0
    public final int k(trb trbVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    public final void l(Canvas canvas) {
        uu9 uu9Var = (uu9) this.b;
        Paint paint = uu9Var.K;
        RectF rectF = uu9Var.d;
        uu9Var.d(canvas);
        vu9 vu9Var = uu9Var.P;
        FrameLayout frameLayout = vu9Var.h;
        TextureView textureView = vu9Var.n;
        if (frameLayout.getVisibility() != 0 || frameLayout.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
        canvas.concat(frameLayout.getMatrix());
        float M = (1.0f - vu9Var.U) * hl.M(12.0f);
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

    @Override // ju3
    public final void n() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                hj9 hj9Var = (hj9) obj;
                tj9 tj9Var = hj9Var.d;
                mk0 mk0Var = hj9Var.f;
                if (mk0Var != null) {
                    mk0Var.s = true;
                    mk0Var.r = tj9Var.r2;
                }
                if (mk0Var != null) {
                    TL_iv.PageBlock pageBlock = mk0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = cq9.f(tj9Var.getText());
                    }
                }
                nl9 nl9Var = hj9Var.h;
                if (nl9Var != null && hj9Var.f != null) {
                    nl9Var.a.Z3();
                    break;
                }
                break;
            case 7:
                ((ep9) obj).g();
                break;
            default:
                np9 np9Var = (np9) obj;
                mk0 mk0Var2 = np9Var.a;
                if (mk0Var2 != null) {
                    mk0Var2.s = true;
                    mk0Var2.r = np9Var.r.r2;
                }
                np9Var.w();
                ml9 ml9Var = np9Var.F;
                if (ml9Var != null && np9Var.a != null) {
                    ml9Var.a.Z3();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a2, code lost:
    
        if (ef7.s1(k5.a(r3).a).C(r0, r24, null, null) != false) goto L22;
     */
    @Override // ak3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean q(gk3 gk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r3c r3cVar) {
        long j;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                qm9 qm9Var = (qm9) obj;
                if (arrayList.isEmpty() || ((th7) arrayList.get(0)).a <= 0) {
                    return false;
                }
                qm9Var.run(((th7) arrayList.get(0)).a);
                gk3Var.finishFragment();
                return true;
            default:
                mj3 mj3Var = (mj3) obj;
                int i3 = mj3Var.K0;
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = mj3Var.C0;
                Iterator it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((a77) hashMap.get((th4) it.next()));
                }
                hashMap.clear();
                mj3Var.S(false);
                if (arrayList.size() > 1 || ((th7) arrayList.get(0)).a == wec.h(k5.a(i3).a).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((th7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            kba.B(k5.a(i3).a).q0(iba.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        kba.B(k5.a(i3).a).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    gk3Var.finishFragment();
                } else {
                    long j3 = ((th7) arrayList.get(0)).a;
                    Bundle l = ls2.l("scrollToTopOnResume", true);
                    if (!ig3.B(j3)) {
                        if (ig3.D(j3)) {
                            l.putLong("user_id", j3);
                        } else {
                            l.putLong("chat_id", -j3);
                        }
                        break;
                    } else {
                        l.putInt("enc_id", (int) (j3 & 4294967295L));
                    }
                    cv1 cv1Var = new cv1(l);
                    gk3Var.presentFragment(cv1Var, true);
                    cv1Var.bc(arrayList2);
                }
                return true;
        }
    }

    @Override // ga9
    public final boolean r(View view) {
        return false;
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

    @Override // ak3
    public final boolean s(gk3 gk3Var) {
        byte b = this.a;
        return false;
    }

    @Override // fd
    public final void u(id idVar, int i) {
        ((vd7) this.b).run();
    }

    @Override // ie9
    public final void v(long j, i18 i18Var) {
        c0e.a(j, i18Var, ((g3a) this.b).c);
    }

    @Override // rp5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        yu9 yu9Var = (yu9) this.b;
        if (!z || z2) {
            return;
        }
        yu9Var.a();
    }

    @Override // i2a
    public final void i(float f) {
    }

    @Override // rp5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // rp5
    public final void G(int i, Drawable drawable) {
    }

    @Override // ga9
    public final void m(View view, float f, float f2) {
    }
}
