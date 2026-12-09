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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qj9 implements elc, hw3, hn9, vl3, vd, n6a, st9, kh0, vm0, bt5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, xe9, wi9, we9, yeb, oi2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qj9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // vl3
    public final boolean G() {
        byte b = this.a;
        return false;
    }

    @Override // oi2
    public final void a() {
        qma qmaVar = (qma) this.b;
        float progress = 1.0f - (qmaVar.d.getProgress() * 0.143f);
        lf0 lf0Var = qmaVar.a;
        lf0Var.setScaleX(progress);
        lf0Var.setScaleY(progress);
        qmaVar.invalidate();
    }

    @Override // bt5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        fz9 fz9Var = (fz9) this.b;
        if (!z || z2) {
            return;
        }
        fz9Var.a();
    }

    public final void b(int i) {
        vm9 vm9Var = (vm9) this.b;
        vm9Var.c = i;
        vm9Var.e(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0123  */
    @Override // we9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(float f, float f2, int i, View view) {
        long j;
        raa raaVar = (raa) this.b;
        LinkedHashMap linkedHashMap = raaVar.c2;
        qaa qaaVar = raaVar.P1;
        HashSet hashSet = raaVar.V1;
        byte b = 0;
        if (view instanceof gtb) {
            linkedHashMap.clear();
            raaVar.Y0(true);
        } else if (view instanceof cba) {
            cba cbaVar = (cba) view;
            TLRPC.User user = cbaVar.getUser();
            TLRPC.Chat chat = cbaVar.getChat();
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
            if ((hashSet.size() == 11 && raaVar.i2 == 1) || (hashSet.size() == wo0.g() + 1 && raaVar.i2 == 2)) {
                hashSet.remove(Long.valueOf(j2));
                raaVar.a1();
                return;
            }
            qaaVar.b(true, hashSet, new maa(raaVar, (byte) 1), null);
            raaVar.d1(true, false);
            if (chat == null || we2.t0(chat) || !hashSet.contains(Long.valueOf(j2))) {
                j = 1;
                if (chat != null) {
                    raaVar.T0();
                }
            } else {
                Context context = raaVar.n1.getContext();
                iwb iwbVar = raaVar.H0;
                j = 1;
                gu guVar = new gu((Object) raaVar, j2, (byte) 29);
                maa maaVar = new maa(raaVar, (byte) 2);
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
                boolean V = we2.V(chat);
                String M0 = kh6.M0(V ? 2131753383 : 2131753381, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = kh6.M0(V ? 2131753382 : 2131753380, null);
                alertDialog$Builder.j(kh6.M0(2131754479, "Add"), new o(atomicBoolean, maaVar, (byte) 19));
                alertDialog$Builder.g(kh6.M0(2131752563, "Cancel"), new zma(b));
                alertDialog$Builder.i(new bg(atomicBoolean, guVar, (byte) 4));
                alertDialog$Builder.o();
            }
            if (view instanceof taa) {
                return;
            }
            long hashCode = ((taa) view).getCountry().default_name.hashCode();
            if (hashSet.contains(Long.valueOf(hashCode))) {
                hashSet.remove(Long.valueOf(hashCode));
            } else {
                hashSet.add(Long.valueOf(hashCode));
            }
            if (hashSet.size() == wo0.i() + j && raaVar.i2 == 3) {
                hashSet.remove(Long.valueOf(hashCode));
                raaVar.a1();
                return;
            }
            qaaVar.b(true, hashSet, new maa(raaVar, (byte) 3), raaVar.b2);
            if (TextUtils.isEmpty(raaVar.e2)) {
                raaVar.d1(true, false);
                return;
            }
            raaVar.e2 = null;
            qaaVar.setText("");
            raaVar.d1(false, false);
            raaVar.d1(true, true);
            return;
        }
        j = 1;
        if (view instanceof taa) {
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

    @Override // xe9
    public final boolean d(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 22:
                y3a y3aVar = (y3a) obj;
                wy0 wy0Var = y3aVar.c;
                pa7 E = wy0Var.E(i);
                y3a y3aVar2 = (y3a) wy0Var.d;
                if (E == null) {
                    return false;
                }
                if (!y3aVar.J.x()) {
                    y3aVar.J.j();
                    wy0Var.m(0, y3aVar2.r);
                }
                if (y3aVar.J.x()) {
                    y3aVar.J.n(E, view, 0);
                    if (!y3aVar.J.x()) {
                        wy0Var.m(0, y3aVar2.r);
                    }
                    ck4 ck4Var = y3aVar.K;
                    int f1 = E.f1();
                    ck4Var.a = pa7.B0(E.k);
                    ck4Var.b = f1;
                }
                return true;
            default:
                return ((iaa) obj).U0(i, view);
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

    @Override // hn9
    public final wz5 e(yn9 yn9Var) {
        return wz5.K((so9) ((wl8) this.b).b, yn9Var);
    }

    @Override // n6a
    public final void f(float f) {
        pa7 pa7Var = ((wr9) this.b).Z;
        if (pa7Var == null) {
            return;
        }
        pa7Var.b0 = f;
        MediaController.z().k0(pa7Var, f);
    }

    @Override // yeb
    public final void h(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 27:
                wba wbaVar = (wba) obj;
                if (wbaVar != null) {
                    wbaVar.c();
                    break;
                }
                break;
            default:
                keb kebVar = (keb) obj;
                if (z) {
                    kebVar.p(30, false);
                    break;
                }
                break;
        }
    }

    @Override // elc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                sj9 sj9Var = (sj9) obj3;
                sgc sgcVar = (sgc) obj;
                tj9 tj9Var = sj9Var.w;
                if (sgcVar.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = sj9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption == null) {
                        TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = sj9Var.c;
                        if (tL_reportResultChooseOption == null) {
                            TLRPC.TL_reportResultAddComment tL_reportResultAddComment = sj9Var.d;
                            if (tL_reportResultAddComment == null) {
                                CharSequence charSequence = sgcVar.m;
                                int i = tj9.r1;
                                tj9Var.F0(charSequence, null, null);
                                break;
                            } else {
                                byte[] bArr = tL_reportResultAddComment.option;
                                if (bArr != null) {
                                    int i2 = tj9.r1;
                                    tj9Var.F0(null, bArr, null);
                                    break;
                                }
                            }
                        } else {
                            TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(sgcVar.d);
                            if (tL_messageReportOption != null) {
                                String str = tL_messageReportOption.text;
                                byte[] bArr2 = tL_messageReportOption.option;
                                int i3 = tj9.r1;
                                tj9Var.F0(str, bArr2, null);
                                break;
                            }
                        }
                    } else {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(sgcVar.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str2 = tL_sponsoredMessageReportOption.text;
                            byte[] bArr3 = tL_sponsoredMessageReportOption.option;
                            int i4 = tj9.r1;
                            tj9Var.F0(str2, bArr3, null);
                            break;
                        }
                    }
                }
                break;
            default:
                View view = (View) obj2;
                if (((jq9[]) obj3)[0] != null && (view instanceof fu9)) {
                    ((fu9) view).A();
                    break;
                }
                break;
        }
    }

    public final void j(Canvas canvas) {
        cz9 cz9Var = (cz9) this.b;
        Paint paint = cz9Var.K;
        RectF rectF = cz9Var.d;
        cz9Var.d(canvas);
        dz9 dz9Var = cz9Var.P;
        FrameLayout frameLayout = dz9Var.h;
        TextureView textureView = dz9Var.n;
        if (frameLayout.getVisibility() != 0 || frameLayout.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
        canvas.concat(frameLayout.getMatrix());
        float M = (1.0f - dz9Var.U) * bm.M(12.0f);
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

    @Override // vm0
    public final int l(iwb iwbVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override // vd
    public final void m(de deVar, int i) {
        ((nh7) this.b).run();
    }

    @Override // hw3
    public final void o() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                mn9 mn9Var = (mn9) obj;
                yn9 yn9Var = mn9Var.d;
                vl0 vl0Var = mn9Var.f;
                if (vl0Var != null) {
                    vl0Var.s = true;
                    vl0Var.r = yn9Var.r2;
                }
                if (vl0Var != null) {
                    TL_iv.PageBlock pageBlock = vl0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = hu9.f(yn9Var.getText());
                    }
                }
                sp9 sp9Var = mn9Var.h;
                if (sp9Var != null && mn9Var.f != null) {
                    sp9Var.a.d4();
                    break;
                }
                break;
            case 8:
                ((jt9) obj).g();
                break;
            default:
                rt9 rt9Var = (rt9) obj;
                vl0 vl0Var2 = rt9Var.a;
                if (vl0Var2 != null) {
                    vl0Var2.s = true;
                    vl0Var2.r = rt9Var.r.r2;
                }
                rt9Var.w();
                rp9 rp9Var = rt9Var.F;
                if (rp9Var != null && rt9Var.a != null) {
                    rp9Var.a.d4();
                    break;
                }
                break;
        }
    }

    @Override // we9
    public final boolean p0(View view) {
        return false;
    }

    @Override // wi9
    public final void q(long j, z58 z58Var) {
        t4e.a(j, z58Var, ((l7a) this.b).c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a2, code lost:
    
        if (xi7.s1(k5.a(r3).a).C(r0, r24, null, null) != false) goto L22;
     */
    @Override // vl3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(bm3 bm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f8c f8cVar) {
        long j;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                vq9 vq9Var = (vq9) obj;
                if (arrayList.isEmpty() || ((ll7) arrayList.get(0)).a <= 0) {
                    return false;
                }
                vq9Var.run(((ll7) arrayList.get(0)).a);
                bm3Var.finishFragment();
                return true;
            default:
                il3 il3Var = (il3) obj;
                int i3 = il3Var.K0;
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = il3Var.C0;
                Iterator it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((pa7) hashMap.get((ck4) it.next()));
                }
                hashMap.clear();
                il3Var.R(false);
                if (arrayList.size() > 1 || ((ll7) arrayList.get(0)).a == njc.h(k5.a(i3).a).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((ll7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            qfa.B(k5.a(i3).a).q0(ofa.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        qfa.B(k5.a(i3).a).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    bm3Var.finishFragment();
                } else {
                    long j3 = ((ll7) arrayList.get(0)).a;
                    Bundle k = lu2.k("scrollToTopOnResume", true);
                    if (!gi3.B(j3)) {
                        if (gi3.D(j3)) {
                            k.putLong("user_id", j3);
                        } else {
                            k.putLong("chat_id", -j3);
                        }
                        break;
                    } else {
                        k.putInt("enc_id", (int) (j3 & 4294967295L));
                    }
                    kw1 kw1Var = new kw1(k);
                    bm3Var.presentFragment(kw1Var, true);
                    kw1Var.dc(arrayList2);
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

    @Override // vl3
    public final boolean u(bm3 bm3Var) {
        byte b = this.a;
        return false;
    }

    @Override // bt5
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override // n6a
    public final void g(float f) {
    }

    @Override // bt5
    public final void z0(int i, Drawable drawable) {
    }

    @Override // we9
    public final void Q(View view, float f, float f2) {
    }
}
