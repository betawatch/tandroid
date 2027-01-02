// default package

import android.animation.Animator;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.c;
import org.telegram.ui.Components.f;
import org.telegram.ui.Components.l;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nx1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nx1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                ((lwf) this.b).a((jm3) this.c);
                break;
            case 1:
                c cVar = (c) this.b;
                uwf uwfVar = (uwf) this.c;
                cVar.getClass();
                pm.F2(uwfVar);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                chatActivityEnterView.w1 = false;
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
                if (recordCircle != null) {
                    recordCircle.invalidate();
                    break;
                }
                break;
            case 2:
                jwf jwfVar = (jwf) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                jwfVar.setPillAlpha(1.0f);
                pm.F2(frameLayout);
                break;
            case 3:
                ((f) this.b).onAnimationEnd((Animator) this.c);
                break;
            case 4:
                l lVar = (l) this.b;
                jy1 jy1Var = (jy1) this.c;
                ChatActivityEnterView chatActivityEnterView2 = lVar.n1;
                chatActivityEnterView2.a2 = chatActivityEnterView2.l1.getAudioRightMs() - lVar.n1.l1.getAudioLeftMs();
                MediaController x = MediaController.x();
                long audioLeftMs = lVar.n1.l1.getAudioLeftMs();
                long audioRightMs = lVar.n1.l1.getAudioRightMs();
                if (x.z1 != null) {
                    d50 d50Var = x.z1.b;
                    d50Var.getClass();
                    d50.s();
                    if (d50Var.G == 5) {
                        long k = d50Var.k();
                        long max = Math.max(0L, Math.min(k, audioLeftMs));
                        long max2 = Math.max(max, Math.min(k, audioRightMs));
                        if (max2 - max >= Math.min(d50Var.c, k)) {
                            d50Var.r = max;
                            d50Var.s = max2;
                            m64 m64Var = d50Var.A;
                            if (m64Var != null) {
                                m64Var.l1(max);
                            }
                            d50Var.f.getClass();
                            d50Var.n();
                            pm.h3(jy1Var);
                            break;
                        }
                    }
                }
                qm8.r(audioRightMs, qm8.o(audioLeftMs, "AudioRecorderV2 trim rejected: ", ".."));
                pm.h3(jy1Var);
            case 5:
                ((f12) this.b).d.removeView((yh5) this.c);
                break;
            case 6:
                f12 f12Var = (f12) this.b;
                e eVar = (e) this.c;
                f12Var.V(true);
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            case 7:
                f12 f12Var2 = (f12) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                if (!f12Var2.Q && editTextBoldCursor.isFocusable() && editTextBoldCursor.hasFocus() && editTextBoldCursor.isShown()) {
                    f12Var2.v(editTextBoldCursor);
                    break;
                }
                break;
            case 8:
                f12 f12Var3 = (f12) this.b;
                efb efbVar = ((u02) this.c).c;
                efbVar.side_menu_disclaimer_needed = false;
                efbVar.inactive = false;
                f12Var3.a1(efbVar.bot_id, null, false, true);
                ut6 e0 = ut6.e0(f12Var3.Q2);
                mfb mfbVar = e0.b;
                if (mfbVar != null) {
                    e0.getMessagesStorage().a.b(new o87((Object) e0, (Object) mfbVar, e0.a, e0.e, (byte) 8));
                    break;
                }
                break;
            case 9:
                f12 f12Var4 = (f12) this.b;
                efb efbVar2 = (efb) this.c;
                ut6.e0(f12Var4.Q2).I0(false, true, null);
                if (f12Var4.K1 == f12Var4.J1.get(efbVar2.bot_id)) {
                    f12Var4.d1(f12Var4.s1);
                    break;
                }
                break;
            case 10:
                p12 p12Var = (p12) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                p12Var.V = false;
                p12Var.W = arrayList;
                p12Var.h0();
                break;
            case 11:
                z12 z12Var = (z12) this.b;
                bvb bvbVar = (bvb) this.c;
                if (!z12Var.j0) {
                    if (bvbVar != null) {
                        z12Var.d.dismiss();
                        break;
                    } else {
                        pm.i3(z12Var.k0, 60000L);
                        break;
                    }
                }
                break;
            case 12:
                z12 z12Var2 = (z12) this.b;
                w31 Q = new d41(z12Var2.d.b, z12Var2.c).Q(R.raw.contact_check, 36, pm.X2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                break;
            case 13:
                pm.h3(new nx1((r22) this.b, ((q22) this.c).run(), (byte) 14));
                break;
            case 14:
                ((r22) this.b).setStatus((CharSequence) this.c);
                break;
            case 15:
                k32 k32Var = (k32) this.b;
                String str = (String) this.c;
                k32Var.getClass();
                ArrayList arrayList2 = new ArrayList(k32Var.b0.P.e);
                if (k32Var.b0.P.f.isEmpty()) {
                    arrayList2.addAll(0, (ArrayList) k32Var.b0.P.h);
                }
                Utilities.g.b(new hi((Object) k32Var, (Object) str, !k32Var.V.isEmpty(), (Object) arrayList2, (byte) 8));
                break;
            case 16:
                k32 k32Var2 = (k32) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                l32 l32Var = k32Var2.b0;
                boolean z = l32Var.q0;
                z22 z22Var = l32Var.N;
                if (z) {
                    d89 adapter = z22Var.getAdapter();
                    k32 k32Var3 = l32Var.S;
                    if (adapter != k32Var3) {
                        z22Var.setAdapter(k32Var3);
                    }
                }
                k32Var2.s = arrayList3;
                k32Var2.f();
                break;
            case 17:
                sr2.u(null, 2131742546, new d41((w32) this.b, (ave) this.c), R.raw.copy, 36);
                break;
            case 18:
                w32 w32Var = (w32) this.b;
                w8d w8dVar = (w8d) this.c;
                f12 f12Var5 = w32Var.d;
                f12Var5.dismiss();
                f12Var5.n1.presentFragment(ku1.ra(w8dVar.id));
                break;
            case 19:
                k42 k42Var = (k42) this.b;
                float[] fArr = (float[]) this.c;
                k42Var.w0(fArr[0], fArr[1]);
                break;
            case 20:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                k52 k52Var = (k52) this.c;
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.d.b.removeView(k52Var);
                break;
            case 21:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = (ChatAttachAlertPhotoLayout) this.b;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c;
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                k52 k52Var2 = chatAttachAlertPhotoLayout2.h0;
                if (k52Var2 != null) {
                    k52Var2.setLayoutParams(layoutParams);
                    break;
                }
                break;
            case 22:
                m82 m82Var = (m82) this.b;
                pn pnVar = (pn) this.c;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m82Var.h.getText());
                for (pn pnVar2 : (pn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pn.class)) {
                    if (pnVar2 == pnVar) {
                        int editTextSelectionEnd = m82Var.h.getEditTextSelectionEnd();
                        int spanEnd = spannableStringBuilder.getSpanEnd(pnVar2);
                        int spanStart = spannableStringBuilder.getSpanStart(pnVar2);
                        m82Var.h.getText().delete(spanStart, spanEnd);
                        int i = spanEnd - spanStart;
                        l82 l82Var = m82Var.h;
                        if (spanEnd <= editTextSelectionEnd) {
                            editTextSelectionEnd -= i;
                        }
                        l82Var.setSelection(editTextSelectionEnd);
                        break;
                    }
                }
                break;
            case 23:
                m82 m82Var2 = (m82) this.b;
                bvb bvbVar2 = (bvb) this.c;
                if (m82Var2.a0 == null || !bvbVar2.text.equals("BOOSTS_REQUIRED")) {
                    String str2 = bvbVar2.text;
                    if (str2.equals("REACTIONS_TOO_MANY")) {
                        str2 = md6.G(m82Var2.R, "ReactionMaxCountError", new Object[0]);
                    }
                    d41.b0(m82Var2).t(str2, null).j();
                    break;
                } else {
                    w7i.f(-m82Var2.W, m82Var2.b0, m82Var2.a0);
                    break;
                }
            case 24:
                dd0 dd0Var = (dd0) this.b;
                pn pnVar3 = (pn) this.c;
                m82 m82Var3 = (m82) dd0Var.k2;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m82Var3.h.getText());
                for (pn pnVar4 : (pn[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), pn.class)) {
                    if (pnVar4 == pnVar3) {
                        int editTextSelectionEnd2 = m82Var3.h.getEditTextSelectionEnd();
                        int spanEnd2 = spannableStringBuilder2.getSpanEnd(pnVar4);
                        int spanStart2 = spannableStringBuilder2.getSpanStart(pnVar4);
                        m82Var3.h.getText().delete(spanStart2, spanEnd2);
                        int i2 = spanEnd2 - spanStart2;
                        l82 l82Var2 = m82Var3.h;
                        if (spanEnd2 <= editTextSelectionEnd2) {
                            editTextSelectionEnd2 -= i2;
                        }
                        l82Var2.setSelection(editTextSelectionEnd2);
                        break;
                    }
                }
                break;
            case 25:
                b92 b92Var = (b92) this.b;
                jlb jlbVar = (jlb) this.c;
                b92Var.getClass();
                b92Var.presentFragment(tza.k0(true, jlbVar));
                break;
            case 26:
                m92 m92Var = (m92) this.b;
                bvb bvbVar3 = (bvb) this.c;
                boolean z4 = bvbVar3 == null || !bvbVar3.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                m92Var.g0 = z4;
                if (!z4 && m92Var.getUserConfig().p() && !m92Var.h0 && m92Var.y != null) {
                    m92Var.h0 = true;
                    m92Var.p0();
                    m92Var.getConnectionsManager().sendRequest(new u2e(), new c92(m92Var, b));
                    break;
                }
                break;
            case 27:
                m92 m92Var2 = (m92) this.b;
                String str3 = (String) this.c;
                d2e d2eVar = new d2e();
                d2eVar.username = str3;
                d2eVar.channel = m92Var2.getMessagesController().j1(m92Var2.d0);
                m92Var2.l0 = m92Var2.getConnectionsManager().sendRequest(d2eVar, new to0((Object) m92Var2, (Object) str3, (Object) d2eVar, (byte) 18), 2);
                break;
            case 28:
                xy xyVar = (xy) this.b;
                z41 z41Var = (z41) this.c;
                ((b51) xyVar.d).d();
                z41Var.run();
                break;
            default:
                ((ba2) this.b).e0((bf[]) this.c);
                break;
        }
    }
}
