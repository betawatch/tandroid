// default package

import android.animation.Animator;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.c;
import org.telegram.ui.Components.f;
import org.telegram.ui.Components.l;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class bz1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bz1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                ((kof) this.b).a((hp3) this.c);
                break;
            case 1:
                c cVar = (c) this.b;
                tof tofVar = (tof) this.c;
                cVar.getClass();
                nm.F2(tofVar);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                chatActivityEnterView.w1 = false;
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
                if (recordCircle != null) {
                    recordCircle.invalidate();
                    break;
                }
                break;
            case 2:
                iof iofVar = (iof) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                iofVar.setPillAlpha(1.0f);
                nm.F2(frameLayout);
                break;
            case 3:
                ((f) this.b).onAnimationEnd((Animator) this.c);
                break;
            case 4:
                l lVar = (l) this.b;
                a02 a02Var = (a02) this.c;
                ChatActivityEnterView chatActivityEnterView2 = lVar.n1;
                chatActivityEnterView2.a2 = chatActivityEnterView2.l1.getAudioRightMs() - lVar.n1.l1.getAudioLeftMs();
                MediaController x = MediaController.x();
                long audioLeftMs = lVar.n1.l1.getAudioLeftMs();
                long audioRightMs = lVar.n1.l1.getAudioRightMs();
                if (x.z1 != null) {
                    j50 j50Var = x.z1.b;
                    j50Var.getClass();
                    j50.s();
                    if (j50Var.G == 5) {
                        long k = j50Var.k();
                        long max = Math.max(0L, Math.min(k, audioLeftMs));
                        long max2 = Math.max(max, Math.min(k, audioRightMs));
                        if (max2 - max >= Math.min(j50Var.c, k)) {
                            j50Var.r = max;
                            j50Var.s = max2;
                            fa4 fa4Var = j50Var.A;
                            if (fa4Var != null) {
                                fa4Var.l1(max);
                            }
                            j50Var.f.getClass();
                            j50Var.n();
                            nm.h3(a02Var);
                            break;
                        }
                    }
                }
                nu8.r(audioRightMs, nu8.o(audioLeftMs, "AudioRecorderV2 trim rejected: ", ".."));
                nm.h3(a02Var);
            case 5:
                ((w22) this.b).d.removeView((an5) this.c);
                break;
            case 6:
                w22 w22Var = (w22) this.b;
                e eVar = (e) this.c;
                w22Var.W(true);
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            case 7:
                w22 w22Var2 = (w22) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                if (!w22Var2.Q && editTextBoldCursor.isFocusable() && editTextBoldCursor.hasFocus() && editTextBoldCursor.isShown()) {
                    w22Var2.v(editTextBoldCursor);
                    break;
                }
                break;
            case 8:
                w22 w22Var3 = (w22) this.b;
                wrb wrbVar = ((l22) this.c).c;
                wrbVar.side_menu_disclaimer_needed = false;
                wrbVar.inactive = false;
                w22Var3.a1(wrbVar.bot_id, null, false, true);
                zz6 e0 = zz6.e0(w22Var3.Q2);
                esb esbVar = e0.b;
                if (esbVar != null) {
                    e0.getMessagesStorage().a.b(new ef7((Object) e0, (Object) esbVar, e0.a, e0.e, (byte) 8));
                    break;
                }
                break;
            case 9:
                w22 w22Var4 = (w22) this.b;
                wrb wrbVar2 = (wrb) this.c;
                zz6.e0(w22Var4.Q2).I0(false, true, null);
                if (w22Var4.K1 == w22Var4.J1.get(wrbVar2.bot_id)) {
                    w22Var4.d1(w22Var4.s1);
                    break;
                }
                break;
            case 10:
                g32 g32Var = (g32) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                g32Var.V = false;
                g32Var.W = arrayList;
                g32Var.h0();
                break;
            case 11:
                q32 q32Var = (q32) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!q32Var.j0) {
                    if (tL_error != null) {
                        q32Var.d.dismiss();
                        break;
                    } else {
                        nm.i3(q32Var.k0, 60000L);
                        break;
                    }
                }
                break;
            case 12:
                q32 q32Var2 = (q32) this.b;
                o41 Q = new v41(q32Var2.d.b, q32Var2.c).Q(R.raw.contact_check, 36, nm.X2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                break;
            case 13:
                nm.h3(new bz1((i42) this.b, ((h42) this.c).run(), (byte) 14));
                break;
            case 14:
                ((i42) this.b).setStatus((CharSequence) this.c);
                break;
            case 15:
                b52 b52Var = (b52) this.b;
                String str = (String) this.c;
                b52Var.getClass();
                ArrayList arrayList2 = new ArrayList(b52Var.b0.P.e);
                if (b52Var.b0.P.f.isEmpty()) {
                    arrayList2.addAll(0, (ArrayList) b52Var.b0.P.h);
                }
                Utilities.g.b(new di((Object) b52Var, (Object) str, !b52Var.V.isEmpty(), (Object) arrayList2, (byte) 8));
                break;
            case 16:
                b52 b52Var2 = (b52) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                c52 c52Var = b52Var2.b0;
                boolean z = c52Var.q0;
                q42 q42Var = c52Var.N;
                if (z) {
                    gh9 adapter = q42Var.getAdapter();
                    b52 b52Var3 = c52Var.S;
                    if (adapter != b52Var3) {
                        q42Var.setAdapter(b52Var3);
                    }
                }
                b52Var2.s = arrayList3;
                b52Var2.f();
                break;
            case 17:
                eu2.v(null, 2131742610, new v41((n52) this.b, (ule) this.c), R.raw.copy, 36);
                break;
            case 18:
                n52 n52Var = (n52) this.b;
                k2d k2dVar = (k2d) this.c;
                w22 w22Var5 = n52Var.d;
                w22Var5.dismiss();
                w22Var5.n1.presentFragment(yv1.ra(k2dVar.id));
                break;
            case 19:
                b62 b62Var = (b62) this.b;
                float[] fArr = (float[]) this.c;
                b62Var.w0(fArr[0], fArr[1]);
                break;
            case 20:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                c72 c72Var = (c72) this.c;
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.d.b.removeView(c72Var);
                break;
            case 21:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = (ChatAttachAlertPhotoLayout) this.b;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c;
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                c72 c72Var2 = chatAttachAlertPhotoLayout2.h0;
                if (c72Var2 != null) {
                    c72Var2.setLayoutParams(layoutParams);
                    break;
                }
                break;
            case 22:
                ma2 ma2Var = (ma2) this.b;
                nn nnVar = (nn) this.c;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ma2Var.h.getText());
                for (nn nnVar2 : (nn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), nn.class)) {
                    if (nnVar2 == nnVar) {
                        int editTextSelectionEnd = ma2Var.h.getEditTextSelectionEnd();
                        int spanEnd = spannableStringBuilder.getSpanEnd(nnVar2);
                        int spanStart = spannableStringBuilder.getSpanStart(nnVar2);
                        ma2Var.h.getText().delete(spanStart, spanEnd);
                        int i = spanEnd - spanStart;
                        ja2 ja2Var = ma2Var.h;
                        if (spanEnd <= editTextSelectionEnd) {
                            editTextSelectionEnd -= i;
                        }
                        ja2Var.setSelection(editTextSelectionEnd);
                        break;
                    }
                }
                break;
            case 23:
                ma2 ma2Var2 = (ma2) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (ma2Var2.a0 == null || !tL_error2.text.equals("BOOSTS_REQUIRED")) {
                    String str2 = tL_error2.text;
                    if (str2.equals("REACTIONS_TOO_MANY")) {
                        str2 = fj6.G(ma2Var2.R, "ReactionMaxCountError", new Object[0]);
                    }
                    v41.b0(ma2Var2).t(str2, null).j();
                    break;
                } else {
                    df9.f(-ma2Var2.W, ma2Var2.b0, ma2Var2.a0);
                    break;
                }
                break;
            case 24:
                ka2 ka2Var = (ka2) this.b;
                nn nnVar3 = (nn) this.c;
                ma2 ma2Var3 = ka2Var.j2;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ma2Var3.h.getText());
                for (nn nnVar4 : (nn[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), nn.class)) {
                    if (nnVar4 == nnVar3) {
                        int editTextSelectionEnd2 = ma2Var3.h.getEditTextSelectionEnd();
                        int spanEnd2 = spannableStringBuilder2.getSpanEnd(nnVar4);
                        int spanStart2 = spannableStringBuilder2.getSpanStart(nnVar4);
                        ma2Var3.h.getText().delete(spanStart2, spanEnd2);
                        int i2 = spanEnd2 - spanStart2;
                        ja2 ja2Var2 = ma2Var3.h;
                        if (spanEnd2 <= editTextSelectionEnd2) {
                            editTextSelectionEnd2 -= i2;
                        }
                        ja2Var2.setSelection(editTextSelectionEnd2);
                        break;
                    }
                }
                break;
            case 25:
                bb2 bb2Var = (bb2) this.b;
                bxb bxbVar = (bxb) this.c;
                bb2Var.getClass();
                bb2Var.presentFragment(sbb.m0(bxbVar, true));
                break;
            case 26:
                ob2 ob2Var = (ob2) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                boolean z4 = tL_error3 == null || !tL_error3.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                ob2Var.g0 = z4;
                if (!z4 && ob2Var.getUserConfig().p() && !ob2Var.h0 && ob2Var.y != null) {
                    ob2Var.h0 = true;
                    ob2Var.q0();
                    ob2Var.getConnectionsManager().sendRequest(new ntd(), new cb2(ob2Var, b));
                    break;
                }
                break;
            case 27:
                ob2 ob2Var2 = (ob2) this.b;
                String str3 = (String) this.c;
                wsd wsdVar = new wsd();
                wsdVar.username = str3;
                wsdVar.channel = ob2Var2.getMessagesController().j1(ob2Var2.d0);
                ob2Var2.l0 = ob2Var2.getConnectionsManager().sendRequest(wsdVar, new dp0((Object) ob2Var2, (Object) str3, (Object) wsdVar, (byte) 18), 2);
                break;
            case 28:
                rb2 rb2Var = (rb2) this.b;
                r51 r51Var = (r51) this.c;
                rb2Var.c.d();
                r51Var.run();
                break;
            default:
                ((ec2) this.b).h0((ze[]) this.c);
                break;
        }
    }
}
