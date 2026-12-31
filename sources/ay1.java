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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ay1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ay1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                ((nwf) this.b).a((rn3) this.c);
                break;
            case 1:
                c cVar = (c) this.b;
                wwf wwfVar = (wwf) this.c;
                cVar.getClass();
                pm.F2(wwfVar);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                chatActivityEnterView.w1 = false;
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
                if (recordCircle != null) {
                    recordCircle.invalidate();
                    break;
                }
                break;
            case 2:
                lwf lwfVar = (lwf) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                lwfVar.setPillAlpha(1.0f);
                pm.F2(frameLayout);
                break;
            case 3:
                ((f) this.b).onAnimationEnd((Animator) this.c);
                break;
            case 4:
                l lVar = (l) this.b;
                wy1 wy1Var = (wy1) this.c;
                ChatActivityEnterView chatActivityEnterView2 = lVar.n1;
                chatActivityEnterView2.a2 = chatActivityEnterView2.l1.getAudioRightMs() - lVar.n1.l1.getAudioLeftMs();
                MediaController x = MediaController.x();
                long audioLeftMs = lVar.n1.l1.getAudioLeftMs();
                long audioRightMs = lVar.n1.l1.getAudioRightMs();
                if (x.z1 != null) {
                    e50 e50Var = x.z1.b;
                    e50Var.getClass();
                    e50.s();
                    if (e50Var.G == 5) {
                        long k = e50Var.k();
                        long max = Math.max(0L, Math.min(k, audioLeftMs));
                        long max2 = Math.max(max, Math.min(k, audioRightMs));
                        if (max2 - max >= Math.min(e50Var.c, k)) {
                            e50Var.r = max;
                            e50Var.s = max2;
                            e84 e84Var = e50Var.A;
                            if (e84Var != null) {
                                e84Var.l1(max);
                            }
                            e50Var.f.getClass();
                            e50Var.n();
                            pm.h3(wy1Var);
                            break;
                        }
                    }
                }
                qp8.r(audioRightMs, qp8.o(audioLeftMs, "AudioRecorderV2 trim rejected: ", ".."));
                pm.h3(wy1Var);
            case 5:
                ((s12) this.b).d.removeView((wj5) this.c);
                break;
            case 6:
                s12 s12Var = (s12) this.b;
                e eVar = (e) this.c;
                s12Var.V(true);
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            case 7:
                s12 s12Var2 = (s12) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                if (!s12Var2.Q && editTextBoldCursor.isFocusable() && editTextBoldCursor.hasFocus() && editTextBoldCursor.isShown()) {
                    s12Var2.v(editTextBoldCursor);
                    break;
                }
                break;
            case 8:
                s12 s12Var3 = (s12) this.b;
                mkb mkbVar = ((h12) this.c).c;
                mkbVar.side_menu_disclaimer_needed = false;
                mkbVar.inactive = false;
                s12Var3.a1(mkbVar.bot_id, null, false, true);
                cw6 e0 = cw6.e0(s12Var3.Q2);
                ukb ukbVar = e0.b;
                if (ukbVar != null) {
                    e0.getMessagesStorage().a.b(new bb7((Object) e0, (Object) ukbVar, e0.a, e0.e, (byte) 8));
                    break;
                }
                break;
            case 9:
                s12 s12Var4 = (s12) this.b;
                mkb mkbVar2 = (mkb) this.c;
                cw6.e0(s12Var4.Q2).I0(false, true, null);
                if (s12Var4.K1 == s12Var4.J1.get(mkbVar2.bot_id)) {
                    s12Var4.d1(s12Var4.s1);
                    break;
                }
                break;
            case 10:
                c22 c22Var = (c22) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                c22Var.V = false;
                c22Var.W = arrayList;
                c22Var.g0();
                break;
            case 11:
                m22 m22Var = (m22) this.b;
                jxb jxbVar = (jxb) this.c;
                if (!m22Var.j0) {
                    if (jxbVar != null) {
                        m22Var.d.dismiss();
                        break;
                    } else {
                        pm.i3(m22Var.k0, 60000L);
                        break;
                    }
                }
                break;
            case 12:
                m22 m22Var2 = (m22) this.b;
                c41 Q = new j41(m22Var2.d.b, m22Var2.c).Q(R.raw.contact_check, 36, pm.X2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                break;
            case 13:
                pm.h3(new ay1((e32) this.b, ((d32) this.c).run(), (byte) 14));
                break;
            case 14:
                ((e32) this.b).setStatus((CharSequence) this.c);
                break;
            case 15:
                x32 x32Var = (x32) this.b;
                String str = (String) this.c;
                x32Var.getClass();
                ArrayList arrayList2 = new ArrayList(x32Var.b0.P.e);
                if (x32Var.b0.P.f.isEmpty()) {
                    arrayList2.addAll(0, (ArrayList) x32Var.b0.P.h);
                }
                Utilities.g.b(new gi((Object) x32Var, (Object) str, !x32Var.V.isEmpty(), (Object) arrayList2, (byte) 8));
                break;
            case 16:
                x32 x32Var2 = (x32) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                y32 y32Var = x32Var2.b0;
                boolean z = y32Var.q0;
                m32 m32Var = y32Var.N;
                if (z) {
                    vb9 adapter = m32Var.getAdapter();
                    x32 x32Var3 = y32Var.S;
                    if (adapter != x32Var3) {
                        m32Var.setAdapter(x32Var3);
                    }
                }
                x32Var2.s = arrayList3;
                x32Var2.f();
                break;
            case 17:
                os2.v(null, 2131742608, new j41((j42) this.b, (wue) this.c), R.raw.copy, 36);
                break;
            case 18:
                j42 j42Var = (j42) this.b;
                s8d s8dVar = (s8d) this.c;
                s12 s12Var5 = j42Var.d;
                s12Var5.dismiss();
                s12Var5.n1.presentFragment(wu1.ra(s8dVar.id));
                break;
            case 19:
                x42 x42Var = (x42) this.b;
                float[] fArr = (float[]) this.c;
                x42Var.v0(fArr[0], fArr[1]);
                break;
            case 20:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                x52 x52Var = (x52) this.c;
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.d.b.removeView(x52Var);
                break;
            case 21:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = (ChatAttachAlertPhotoLayout) this.b;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c;
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                x52 x52Var2 = chatAttachAlertPhotoLayout2.h0;
                if (x52Var2 != null) {
                    x52Var2.setLayoutParams(layoutParams);
                    break;
                }
                break;
            case 22:
                f92 f92Var = (f92) this.b;
                pn pnVar = (pn) this.c;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(f92Var.h.getText());
                for (pn pnVar2 : (pn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pn.class)) {
                    if (pnVar2 == pnVar) {
                        int editTextSelectionEnd = f92Var.h.getEditTextSelectionEnd();
                        int spanEnd = spannableStringBuilder.getSpanEnd(pnVar2);
                        int spanStart = spannableStringBuilder.getSpanStart(pnVar2);
                        f92Var.h.getText().delete(spanStart, spanEnd);
                        int i = spanEnd - spanStart;
                        c92 c92Var = f92Var.h;
                        if (spanEnd <= editTextSelectionEnd) {
                            editTextSelectionEnd -= i;
                        }
                        c92Var.setSelection(editTextSelectionEnd);
                        break;
                    }
                }
                break;
            case 23:
                f92 f92Var2 = (f92) this.b;
                jxb jxbVar2 = (jxb) this.c;
                if (f92Var2.a0 == null || !jxbVar2.text.equals("BOOSTS_REQUIRED")) {
                    String str2 = jxbVar2.text;
                    if (str2.equals("REACTIONS_TOO_MANY")) {
                        str2 = rf6.G(f92Var2.R, "ReactionMaxCountError", new Object[0]);
                    }
                    j41.b0(f92Var2).t(str2, null).j();
                    break;
                } else {
                    s99.f(-f92Var2.W, f92Var2.b0, f92Var2.a0);
                    break;
                }
                break;
            case 24:
                d92 d92Var = (d92) this.b;
                pn pnVar3 = (pn) this.c;
                f92 f92Var3 = d92Var.j2;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(f92Var3.h.getText());
                for (pn pnVar4 : (pn[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), pn.class)) {
                    if (pnVar4 == pnVar3) {
                        int editTextSelectionEnd2 = f92Var3.h.getEditTextSelectionEnd();
                        int spanEnd2 = spannableStringBuilder2.getSpanEnd(pnVar4);
                        int spanStart2 = spannableStringBuilder2.getSpanStart(pnVar4);
                        f92Var3.h.getText().delete(spanStart2, spanEnd2);
                        int i2 = spanEnd2 - spanStart2;
                        c92 c92Var2 = f92Var3.h;
                        if (spanEnd2 <= editTextSelectionEnd2) {
                            editTextSelectionEnd2 -= i2;
                        }
                        c92Var2.setSelection(editTextSelectionEnd2);
                        break;
                    }
                }
                break;
            case 25:
                u92 u92Var = (u92) this.b;
                iqb iqbVar = (iqb) this.c;
                u92Var.getClass();
                u92Var.presentFragment(t4b.l0(true, iqbVar));
                break;
            case 26:
                ga2 ga2Var = (ga2) this.b;
                jxb jxbVar3 = (jxb) this.c;
                boolean z4 = jxbVar3 == null || !jxbVar3.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                ga2Var.g0 = z4;
                if (!z4 && ga2Var.getUserConfig().p() && !ga2Var.h0 && ga2Var.y != null) {
                    ga2Var.h0 = true;
                    ga2Var.p0();
                    ga2Var.getConnectionsManager().sendRequest(new p2e(), new v92(ga2Var, b));
                    break;
                }
                break;
            case 27:
                ga2 ga2Var2 = (ga2) this.b;
                String str3 = (String) this.c;
                y1e y1eVar = new y1e();
                y1eVar.username = str3;
                y1eVar.channel = ga2Var2.getMessagesController().j1(ga2Var2.d0);
                ga2Var2.l0 = ga2Var2.getConnectionsManager().sendRequest(y1eVar, new wo0((Object) ga2Var2, (Object) str3, (Object) y1eVar, (byte) 18), 2);
                break;
            case 28:
                ja2 ja2Var = (ja2) this.b;
                f51 f51Var = (f51) this.c;
                ja2Var.c.d();
                f51Var.run();
                break;
            default:
                ((wa2) this.b).e0((bf[]) this.c);
                break;
        }
    }
}
