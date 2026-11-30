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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ud9 implements efc, fu3, vh9, xj3, ed, b1a, go9, cg0, nl0, no5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, b99, bd9, a99, z8b, yg2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ud9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // a99
    public final boolean C(View view) {
        return false;
    }

    @Override // xj3
    public final boolean E() {
        byte b = this.a;
        return false;
    }

    @Override // vh9
    public final gv5 a(mi9 mi9Var) {
        return gv5.K((gj9) ((r29) this.b).b, mi9Var);
    }

    @Override // yg2
    public final void b() {
        aha ahaVar = (aha) this.b;
        float progress = 1.0f - (ahaVar.d.getProgress() * 0.143f);
        de0 de0Var = ahaVar.a;
        de0Var.setScaleX(progress);
        de0Var.setScaleY(progress);
        ahaVar.invalidate();
    }

    @Override // fu3
    public final void c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ai9 ai9Var = (ai9) obj;
                mi9 mi9Var = ai9Var.d;
                mk0 mk0Var = ai9Var.f;
                if (mk0Var != null) {
                    mk0Var.s = true;
                    mk0Var.r = mi9Var.r2;
                }
                if (mk0Var != null) {
                    TL_iv.PageBlock pageBlock = mk0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = uo9.f(mi9Var.getText());
                    }
                }
                gk9 gk9Var = ai9Var.h;
                if (gk9Var != null && ai9Var.f != null) {
                    gk9Var.a.Z3();
                    break;
                }
                break;
            case 8:
                ((xn9) obj).g();
                break;
            default:
                fo9 fo9Var = (fo9) obj;
                mk0 mk0Var2 = fo9Var.a;
                if (mk0Var2 != null) {
                    mk0Var2.s = true;
                    mk0Var2.r = fo9Var.r.r2;
                }
                fo9Var.w();
                fk9 fk9Var = fo9Var.F;
                if (fk9Var != null && fo9Var.a != null) {
                    fk9Var.a.Z3();
                    break;
                }
                break;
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

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0125  */
    @Override // a99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(float f, float f2, int i, View view) {
        long j;
        e5a e5aVar = (e5a) this.b;
        LinkedHashMap linkedHashMap = e5aVar.g2;
        d5a d5aVar = e5aVar.T1;
        HashSet hashSet = e5aVar.Z1;
        if (view instanceof hnb) {
            linkedHashMap.clear();
            e5aVar.e1(true);
        } else if (view instanceof p5a) {
            p5a p5aVar = (p5a) view;
            TLRPC.User user = p5aVar.getUser();
            TLRPC.Chat chat = p5aVar.getChat();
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
            if ((hashSet.size() == 11 && e5aVar.m2 == 1) || (hashSet.size() == on0.g() + 1 && e5aVar.m2 == 2)) {
                hashSet.remove(Long.valueOf(j2));
                e5aVar.g1();
                return;
            }
            d5aVar.b(true, hashSet, new z4a(e5aVar, (byte) 1), null);
            e5aVar.j1(true, false);
            if (chat == null || fd2.t0(chat) || !hashSet.contains(Long.valueOf(j2))) {
                j = 1;
                if (chat != null) {
                    e5aVar.Z0();
                }
            } else {
                Context context = e5aVar.r1.getContext();
                kqb kqbVar = e5aVar.J0;
                j = 1;
                jt jtVar = new jt((Object) e5aVar, j2, (byte) 29);
                z4a z4aVar = new z4a(e5aVar, (byte) 2);
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
                boolean V = fd2.V(chat);
                String M0 = sc6.M0(V ? 2131753382 : 2131753380, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.M0(V ? 2131753381 : 2131753379, null);
                alertDialog$Builder.j(sc6.M0(2131754479, "Add"), new o(atomicBoolean, z4aVar, (byte) 19));
                alertDialog$Builder.g(sc6.M0(2131752562, "Cancel"), new eu9((byte) 16));
                alertDialog$Builder.i(new ff(atomicBoolean, jtVar, (byte) 4));
                alertDialog$Builder.o();
            }
            if (view instanceof g5a) {
                return;
            }
            long hashCode = ((g5a) view).getCountry().default_name.hashCode();
            if (hashSet.contains(Long.valueOf(hashCode))) {
                hashSet.remove(Long.valueOf(hashCode));
            } else {
                hashSet.add(Long.valueOf(hashCode));
            }
            if (hashSet.size() == on0.i() + j && e5aVar.m2 == 3) {
                hashSet.remove(Long.valueOf(hashCode));
                e5aVar.g1();
                return;
            }
            d5aVar.b(true, hashSet, new z4a(e5aVar, (byte) 3), e5aVar.f2);
            if (TextUtils.isEmpty(e5aVar.i2)) {
                e5aVar.j1(true, false);
                return;
            }
            e5aVar.i2 = null;
            d5aVar.setText("");
            e5aVar.j1(false, false);
            e5aVar.j1(true, true);
            return;
        }
        j = 1;
        if (view instanceof g5a) {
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

    @Override // b99
    public final boolean e(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 22:
                ky9 ky9Var = (ky9) obj;
                ox0 ox0Var = ky9Var.c;
                y57 E = ox0Var.E(i);
                ky9 ky9Var2 = (ky9) ox0Var.d;
                if (E == null) {
                    return false;
                }
                if (!ky9Var.J.u()) {
                    ky9Var.J.e();
                    ox0Var.l(0, ky9Var2.r);
                }
                if (ky9Var.J.u()) {
                    ky9Var.J.h(E, view, 0);
                    if (!ky9Var.J.u()) {
                        ox0Var.l(0, ky9Var2.r);
                    }
                    nh4 nh4Var = ky9Var.K;
                    int e1 = E.e1();
                    nh4Var.a = y57.B0(E.k);
                    nh4Var.b = e1;
                }
                return true;
            default:
                return ((v4a) obj).a1(i, view);
        }
    }

    @Override // z8b
    public final void f(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 27:
                j6a j6aVar = (j6a) obj;
                if (j6aVar != null) {
                    j6aVar.c();
                    break;
                }
                break;
            default:
                l8b l8bVar = (l8b) obj;
                if (z) {
                    l8bVar.p(30, false);
                    break;
                }
                break;
        }
    }

    @Override // b1a
    public final void g(float f) {
        y57 y57Var = ((km9) this.b).X;
        if (y57Var == null) {
            return;
        }
        y57Var.b0 = f;
        MediaController.z().l0(y57Var, f);
    }

    @Override // efc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                wd9 wd9Var = (wd9) obj3;
                tac tacVar = (tac) obj;
                xd9 xd9Var = wd9Var.w;
                if (tacVar.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = wd9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption == null) {
                        TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = wd9Var.c;
                        if (tL_reportResultChooseOption == null) {
                            TLRPC.TL_reportResultAddComment tL_reportResultAddComment = wd9Var.d;
                            if (tL_reportResultAddComment == null) {
                                CharSequence charSequence = tacVar.m;
                                int i = xd9.v1;
                                xd9Var.L0(charSequence, null, null);
                                break;
                            } else {
                                byte[] bArr = tL_reportResultAddComment.option;
                                if (bArr != null) {
                                    int i2 = xd9.v1;
                                    xd9Var.L0(null, bArr, null);
                                    break;
                                }
                            }
                        } else {
                            TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(tacVar.d);
                            if (tL_messageReportOption != null) {
                                String str = tL_messageReportOption.text;
                                byte[] bArr2 = tL_messageReportOption.option;
                                int i3 = xd9.v1;
                                xd9Var.L0(str, bArr2, null);
                                break;
                            }
                        }
                    } else {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(tacVar.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str2 = tL_sponsoredMessageReportOption.text;
                            byte[] bArr3 = tL_sponsoredMessageReportOption.option;
                            int i4 = xd9.v1;
                            xd9Var.L0(str2, bArr3, null);
                            break;
                        }
                    }
                }
                break;
            default:
                View view = (View) obj2;
                if (((xk9[]) obj3)[0] != null && (view instanceof so9)) {
                    ((so9) view).A();
                    break;
                }
                break;
        }
    }

    public final void j(int i) {
        jh9 jh9Var = (jh9) this.b;
        jh9Var.c = i;
        jh9Var.e(i);
    }

    @Override // nl0
    public final int k(kqb kqbVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    public final void l(Canvas canvas) {
        nt9 nt9Var = (nt9) this.b;
        Paint paint = nt9Var.K;
        RectF rectF = nt9Var.d;
        nt9Var.d(canvas);
        ot9 ot9Var = nt9Var.P;
        FrameLayout frameLayout = ot9Var.h;
        TextureView textureView = ot9Var.n;
        if (frameLayout.getVisibility() != 0 || frameLayout.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
        canvas.concat(frameLayout.getMatrix());
        float M = (1.0f - ot9Var.U) * gl.M(12.0f);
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

    @Override // bd9
    public final void m(long j, b08 b08Var) {
        fyd.a(j, b08Var, ((z1a) this.b).c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a2, code lost:
    
        if (ce7.s1(k5.a(r3).a).C(r0, r24, null, null) != false) goto L22;
     */
    @Override // xj3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean q(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, k2c k2cVar) {
        long j;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                jl9 jl9Var = (jl9) obj;
                if (arrayList.isEmpty() || ((qg7) arrayList.get(0)).a <= 0) {
                    return false;
                }
                jl9Var.run(((qg7) arrayList.get(0)).a);
                dk3Var.finishFragment();
                return true;
            default:
                kj3 kj3Var = (kj3) obj;
                int i3 = kj3Var.K0;
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = kj3Var.C0;
                Iterator it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((y57) hashMap.get((nh4) it.next()));
                }
                hashMap.clear();
                kj3Var.S(false);
                if (arrayList.size() > 1 || ((qg7) arrayList.get(0)).a == pdc.h(k5.a(i3).a).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((qg7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            eaa.B(k5.a(i3).a).q0(caa.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        eaa.B(k5.a(i3).a).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    dk3Var.finishFragment();
                } else {
                    long j3 = ((qg7) arrayList.get(0)).a;
                    Bundle l = ks2.l("scrollToTopOnResume", true);
                    if (!fg3.B(j3)) {
                        if (fg3.D(j3)) {
                            l.putLong("user_id", j3);
                        } else {
                            l.putLong("chat_id", -j3);
                        }
                        break;
                    } else {
                        l.putInt("enc_id", (int) (j3 & 4294967295L));
                    }
                    cv1 cv1Var = new cv1(l);
                    dk3Var.presentFragment(cv1Var, true);
                    cv1Var.bc(arrayList2);
                }
                return true;
        }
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

    @Override // xj3
    public final boolean s(dk3 dk3Var) {
        byte b = this.a;
        return false;
    }

    @Override // no5
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        qt9 qt9Var = (qt9) this.b;
        if (!z || z2) {
            return;
        }
        qt9Var.a();
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        ((tc7) this.b).run();
    }

    @Override // b1a
    public final void h(float f) {
    }

    @Override // no5
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // no5
    public final void z(int i, Drawable drawable) {
    }

    @Override // a99
    public final void u(View view, float f, float f2) {
    }
}
