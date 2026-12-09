// default package

import android.animation.Animator;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import java.io.Serializable;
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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kz1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kz1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                dwc dwcVar = (dwc) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                dwcVar.setPillAlpha(1.0f);
                bm.E2(frameLayout);
                break;
            case 1:
                ((fwc) this.b).a((io3) this.c);
                break;
            case 2:
                c cVar = (c) this.b;
                nwc nwcVar = (nwc) this.c;
                cVar.getClass();
                bm.E2(nwcVar);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                chatActivityEnterView.t1 = false;
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
                if (recordCircle != null) {
                    recordCircle.invalidate();
                    break;
                }
                break;
            case 3:
                ((f) this.b).onAnimationEnd((Animator) this.c);
                break;
            case 4:
                l lVar = (l) this.b;
                wj1 wj1Var = (wj1) this.c;
                ChatActivityEnterView chatActivityEnterView2 = lVar.W0;
                chatActivityEnterView2.X1 = chatActivityEnterView2.i1.getAudioRightMs() - chatActivityEnterView2.i1.getAudioLeftMs();
                MediaController z = MediaController.z();
                long audioLeftMs = chatActivityEnterView2.i1.getAudioLeftMs();
                long audioRightMs = chatActivityEnterView2.i1.getAudioRightMs();
                if (z.I1) {
                    c40 c40Var = z.G1;
                    if (c40Var != null) {
                        p40 p40Var = c40Var.b;
                        p40Var.getClass();
                        p40.q();
                        if (p40Var.G == 5) {
                            long j = p40Var.j();
                            long max = Math.max(0L, Math.min(j, audioLeftMs));
                            long max2 = Math.max(max, Math.min(j, audioRightMs));
                            if (max2 - max >= Math.min(p40Var.c, j)) {
                                p40Var.r = max;
                                p40Var.s = max2;
                                b94 b94Var = p40Var.A;
                                if (b94Var != null) {
                                    b94Var.k1(max);
                                }
                                p40Var.f.getClass();
                                p40Var.m();
                                bm.f3(wj1Var);
                                break;
                            }
                        }
                    }
                    js8.q(audioRightMs, js8.o(audioLeftMs, "AudioRecorderV2 trim rejected: ", ".."));
                    bm.f3(wj1Var);
                } else if (z.k1 == null) {
                    bm.f3(wj1Var);
                    break;
                } else {
                    z.N1.b(new jz4((Object) z, (Serializable) new qt6(hf4.A(1), System.currentTimeMillis() + "_" + hf4.s(null, z.g1), (byte) 0), audioLeftMs, audioRightMs, (Object) wj1Var, (byte) 5));
                    break;
                }
            case 5:
                ((f32) this.b).d.removeView((yl5) this.c);
                break;
            case 6:
                f32 f32Var = (f32) this.b;
                e eVar = (e) this.c;
                f32Var.W(true);
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            case 7:
                f32 f32Var2 = (f32) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                if (!f32Var2.N && editTextBoldCursor.isFocusable() && editTextBoldCursor.hasFocus() && editTextBoldCursor.isShown()) {
                    f32Var2.w(editTextBoldCursor);
                    break;
                }
                break;
            case 8:
                f32 f32Var3 = (f32) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = ((u22) this.c).c;
                tL_attachMenuBot.side_menu_disclaimer_needed = false;
                tL_attachMenuBot.inactive = false;
                f32Var3.a1(tL_attachMenuBot.bot_id, null, false, true);
                dy6 d0 = dy6.d0(f32Var3.N2);
                TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
                if (tL_attachMenuBots != null) {
                    d0.getMessagesStorage().a.b(new sd7((Object) d0, (Object) tL_attachMenuBots, d0.a, d0.e, (byte) 7));
                    break;
                }
                break;
            case 9:
                f32 f32Var4 = (f32) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = (TLRPC.TL_attachMenuBot) this.c;
                dy6.d0(f32Var4.N2).H0(false, true, null);
                if (f32Var4.H1 == f32Var4.G1.get(tL_attachMenuBot2.bot_id)) {
                    f32Var4.d1(f32Var4.p1);
                    break;
                }
                break;
            case 10:
                p32 p32Var = (p32) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                p32Var.S = false;
                p32Var.T = arrayList;
                p32Var.g0();
                break;
            case 11:
                a42 a42Var = (a42) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!a42Var.g0) {
                    if (tL_error != null) {
                        a42Var.d.dismiss();
                        break;
                    } else {
                        bm.g3(a42Var.h0, 60000L);
                        break;
                    }
                }
                break;
            case 12:
                a42 a42Var2 = (a42) this.b;
                e41 Q = new m41(a42Var2.d.b, a42Var2.c).Q(R.raw.contact_check, 36, bm.V2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                break;
            case 13:
                bm.f3(new kz1((r42) this.b, ((q42) this.c).run(), (byte) 14));
                break;
            case 14:
                ((r42) this.b).setStatus((CharSequence) this.c);
                break;
            case 15:
                k52 k52Var = (k52) this.b;
                String str = (String) this.c;
                k52Var.getClass();
                ArrayList arrayList2 = new ArrayList(k52Var.Y.M.e);
                if (k52Var.Y.M.f.isEmpty()) {
                    arrayList2.addAll(0, (ArrayList) k52Var.Y.M.h);
                }
                Utilities.g.b(new fh((Object) k52Var, (Object) str, !k52Var.S.isEmpty(), (Object) arrayList2, (byte) 8));
                break;
            case 16:
                k52 k52Var2 = (k52) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                l52 l52Var = k52Var2.Y;
                boolean z2 = l52Var.n0;
                z42 z42Var = l52Var.K;
                if (z2) {
                    mf9 adapter = z42Var.getAdapter();
                    k52 k52Var3 = l52Var.P;
                    if (adapter != k52Var3) {
                        z42Var.setAdapter(k52Var3);
                    }
                }
                k52Var2.s = arrayList3;
                k52Var2.f();
                break;
            case 17:
                y52 y52Var = (y52) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                f32 f32Var5 = y52Var.d;
                f32Var5.dismiss();
                f32Var5.k1.presentFragment(kw1.ga(user.id));
                break;
            case 18:
                lu2.u(null, 2131742785, new m41((y52) this.b, (iwb) this.c), R.raw.copy, 36);
                break;
            case 19:
                l62 l62Var = (l62) this.b;
                float[] fArr = (float[]) this.c;
                l62Var.v0(fArr[0], fArr[1]);
                break;
            case 20:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                l72 l72Var = (l72) this.c;
                boolean z3 = ChatAttachAlertPhotoLayout.J1;
                chatAttachAlertPhotoLayout.d.b.removeView(l72Var);
                break;
            case 21:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = (ChatAttachAlertPhotoLayout) this.b;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c;
                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                l72 l72Var2 = chatAttachAlertPhotoLayout2.e0;
                if (l72Var2 != null) {
                    l72Var2.setLayoutParams(layoutParams);
                    break;
                }
                break;
            case 22:
                qa2 qa2Var = (qa2) this.b;
                bn bnVar = (bn) this.c;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qa2Var.h.getText());
                for (bn bnVar2 : (bn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bn.class)) {
                    if (bnVar2 == bnVar) {
                        int editTextSelectionEnd = qa2Var.h.getEditTextSelectionEnd();
                        int spanEnd = spannableStringBuilder.getSpanEnd(bnVar2);
                        int spanStart = spannableStringBuilder.getSpanStart(bnVar2);
                        qa2Var.h.getText().delete(spanStart, spanEnd);
                        int i = spanEnd - spanStart;
                        na2 na2Var = qa2Var.h;
                        if (spanEnd <= editTextSelectionEnd) {
                            editTextSelectionEnd -= i;
                        }
                        na2Var.setSelection(editTextSelectionEnd);
                        break;
                    }
                }
                break;
            case 23:
                qa2 qa2Var2 = (qa2) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (qa2Var2.X == null || !tL_error2.text.equals("BOOSTS_REQUIRED")) {
                    String str2 = tL_error2.text;
                    if (str2.equals("REACTIONS_TOO_MANY")) {
                        str2 = kh6.G(qa2Var2.O, "ReactionMaxCountError", new Object[0]);
                    }
                    m41.b0(qa2Var2).t(str2, null).j();
                    break;
                } else {
                    ed9.f(-qa2Var2.T, qa2Var2.Y, qa2Var2.X);
                    break;
                }
                break;
            case 24:
                oa2 oa2Var = (oa2) this.b;
                bn bnVar3 = (bn) this.c;
                qa2 qa2Var3 = oa2Var.g2;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(qa2Var3.h.getText());
                for (bn bnVar4 : (bn[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), bn.class)) {
                    if (bnVar4 == bnVar3) {
                        int editTextSelectionEnd2 = qa2Var3.h.getEditTextSelectionEnd();
                        int spanEnd2 = spannableStringBuilder2.getSpanEnd(bnVar4);
                        int spanStart2 = spannableStringBuilder2.getSpanStart(bnVar4);
                        qa2Var3.h.getText().delete(spanStart2, spanEnd2);
                        int i2 = spanEnd2 - spanStart2;
                        na2 na2Var2 = qa2Var3.h;
                        if (spanEnd2 <= editTextSelectionEnd2) {
                            editTextSelectionEnd2 -= i2;
                        }
                        na2Var2.setSelection(editTextSelectionEnd2);
                        break;
                    }
                }
                break;
            case 25:
                eb2 eb2Var = (eb2) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                eb2Var.getClass();
                eb2Var.presentFragment(hab.e0(chat, true));
                break;
            case 26:
                tb2 tb2Var = (tb2) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                boolean z5 = tL_error3 == null || !tL_error3.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                tb2Var.d0 = z5;
                if (!z5 && tb2Var.getUserConfig().p() && !tb2Var.e0 && tb2Var.y != null) {
                    tb2Var.e0 = true;
                    tb2Var.h0();
                    tb2Var.getConnectionsManager().sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new fb2(tb2Var, b));
                    break;
                }
                break;
            case 27:
                tb2 tb2Var2 = (tb2) this.b;
                String str3 = (String) this.c;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
                tL_channels_checkUsername.username = str3;
                tL_channels_checkUsername.channel = tb2Var2.getMessagesController().h1(tb2Var2.a0);
                tb2Var2.i0 = tb2Var2.getConnectionsManager().sendRequest(tL_channels_checkUsername, new no0((Object) tb2Var2, (Object) str3, (Object) tL_channels_checkUsername, (byte) 18), 2);
                break;
            case 28:
                vb2 vb2Var = (vb2) this.b;
                i51 i51Var = (i51) this.c;
                vb2Var.c.d();
                i51Var.run();
                break;
            default:
                ((mc2) this.b).Z((de[]) this.c);
                break;
        }
    }
}
