// default package

import android.animation.Animator;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.c;
import org.telegram.ui.Components.f;
import org.telegram.ui.Components.l;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
                ((mvc) this.b).a((fo3) this.c);
                break;
            case 1:
                c cVar = (c) this.b;
                tvc tvcVar = (tvc) this.c;
                cVar.getClass();
                ul.D2(tvcVar);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                chatActivityEnterView.t1 = false;
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
                if (recordCircle != null) {
                    recordCircle.invalidate();
                    break;
                }
                break;
            case 2:
                ((f) this.b).onAnimationEnd((Animator) this.c);
                break;
            case 3:
                l lVar = (l) this.b;
                hp1 hp1Var = (hp1) this.c;
                ChatActivityEnterView chatActivityEnterView2 = lVar.W0;
                chatActivityEnterView2.X1 = chatActivityEnterView2.i1.getAudioRightMs() - chatActivityEnterView2.i1.getAudioLeftMs();
                MediaController z = MediaController.z();
                long audioLeftMs = chatActivityEnterView2.i1.getAudioLeftMs();
                long audioRightMs = chatActivityEnterView2.i1.getAudioRightMs();
                if (z.I1) {
                    x30 x30Var = z.G1;
                    if (x30Var != null) {
                        k40 k40Var = x30Var.b;
                        k40Var.getClass();
                        k40.q();
                        if (k40Var.G == 5) {
                            long j = k40Var.j();
                            long max = Math.max(0L, Math.min(j, audioLeftMs));
                            long max2 = Math.max(max, Math.min(j, audioRightMs));
                            if (max2 - max >= Math.min(k40Var.c, j)) {
                                k40Var.r = max;
                                k40Var.s = max2;
                                x84 x84Var = k40Var.A;
                                if (x84Var != null) {
                                    x84Var.k1(max);
                                }
                                k40Var.f.getClass();
                                k40Var.m();
                                ul.e3(hp1Var);
                                break;
                            }
                        }
                    }
                    er8.q(audioRightMs, er8.o(audioLeftMs, "AudioRecorderV2 trim rejected: ", ".."));
                    ul.e3(hp1Var);
                } else if (z.k1 == null) {
                    ul.e3(hp1Var);
                    break;
                } else {
                    z.N1.b(new fz4((Object) z, (Serializable) new ls6(df4.A(1), System.currentTimeMillis() + "_" + df4.s(null, z.g1), (byte) 0), audioLeftMs, audioRightMs, (Object) hp1Var, (byte) 5));
                    break;
                }
            case 4:
                ((b32) this.b).d.removeView((uk5) this.c);
                break;
            case 5:
                b32 b32Var = (b32) this.b;
                e eVar = (e) this.c;
                b32Var.W(true);
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            case 6:
                b32 b32Var2 = (b32) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                if (!b32Var2.N && editTextBoldCursor.isFocusable() && editTextBoldCursor.hasFocus() && editTextBoldCursor.isShown()) {
                    b32Var2.w(editTextBoldCursor);
                    break;
                }
                break;
            case 7:
                b32 b32Var3 = (b32) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = ((q22) this.c).c;
                tL_attachMenuBot.side_menu_disclaimer_needed = false;
                tL_attachMenuBot.inactive = false;
                b32Var3.a1(tL_attachMenuBot.bot_id, null, false, true);
                yw6 d0 = yw6.d0(b32Var3.N2);
                TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
                if (tL_attachMenuBots != null) {
                    d0.getMessagesStorage().a.b(new nc7((Object) d0, (Object) tL_attachMenuBots, d0.a, d0.e, (byte) 7));
                    break;
                }
                break;
            case 8:
                b32 b32Var4 = (b32) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = (TLRPC.TL_attachMenuBot) this.c;
                yw6.d0(b32Var4.N2).H0(false, true, null);
                if (b32Var4.H1 == b32Var4.G1.get(tL_attachMenuBot2.bot_id)) {
                    b32Var4.d1(b32Var4.p1);
                    break;
                }
                break;
            case 9:
                l32 l32Var = (l32) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                l32Var.S = false;
                l32Var.T = arrayList;
                l32Var.g0();
                break;
            case 10:
                w32 w32Var = (w32) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!w32Var.g0) {
                    if (tL_error != null) {
                        w32Var.d.dismiss();
                        break;
                    } else {
                        ul.f3(w32Var.h0, 60000L);
                        break;
                    }
                }
                break;
            case 11:
                w32 w32Var2 = (w32) this.b;
                z31 Q = new h41(w32Var2.d.b, w32Var2.c).Q(R.raw.contact_check, 36, ul.U2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                break;
            case 12:
                ul.e3(new kz1((n42) this.b, ((m42) this.c).run(), (byte) 13));
                break;
            case 13:
                ((n42) this.b).setStatus((CharSequence) this.c);
                break;
            case 14:
                g52 g52Var = (g52) this.b;
                String str = (String) this.c;
                g52Var.getClass();
                ArrayList arrayList2 = new ArrayList(g52Var.Y.M.e);
                if (g52Var.Y.M.f.isEmpty()) {
                    arrayList2.addAll(0, (ArrayList) g52Var.Y.M.h);
                }
                Utilities.g.b(new zg((Object) g52Var, (Object) str, !g52Var.S.isEmpty(), (Object) arrayList2, (byte) 8));
                break;
            case 15:
                g52 g52Var2 = (g52) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                h52 h52Var = g52Var2.Y;
                boolean z2 = h52Var.n0;
                v42 v42Var = h52Var.K;
                if (z2) {
                    ie9 adapter = v42Var.getAdapter();
                    g52 g52Var3 = h52Var.P;
                    if (adapter != g52Var3) {
                        v42Var.setAdapter(g52Var3);
                    }
                }
                g52Var2.s = arrayList3;
                g52Var2.f();
                break;
            case 16:
                u52 u52Var = (u52) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                b32 b32Var5 = u52Var.d;
                b32Var5.dismiss();
                b32Var5.k1.presentFragment(gw1.ga(user.id));
                break;
            case 17:
                gu2.u(null, 2131742794, new h41((u52) this.b, (nvb) this.c), R.raw.copy, 36);
                break;
            case 18:
                h62 h62Var = (h62) this.b;
                float[] fArr = (float[]) this.c;
                h62Var.v0(fArr[0], fArr[1]);
                break;
            case 19:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                h72 h72Var = (h72) this.c;
                boolean z3 = ChatAttachAlertPhotoLayout.J1;
                chatAttachAlertPhotoLayout.d.b.removeView(h72Var);
                break;
            case 20:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = (ChatAttachAlertPhotoLayout) this.b;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c;
                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                h72 h72Var2 = chatAttachAlertPhotoLayout2.e0;
                if (h72Var2 != null) {
                    h72Var2.setLayoutParams(layoutParams);
                    break;
                }
                break;
            case 21:
                ma2 ma2Var = (ma2) this.b;
                um umVar = (um) this.c;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ma2Var.h.getText());
                for (um umVar2 : (um[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), um.class)) {
                    if (umVar2 == umVar) {
                        int editTextSelectionEnd = ma2Var.h.getEditTextSelectionEnd();
                        int spanEnd = spannableStringBuilder.getSpanEnd(umVar2);
                        int spanStart = spannableStringBuilder.getSpanStart(umVar2);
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
            case 22:
                ma2 ma2Var2 = (ma2) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (ma2Var2.X == null || !tL_error2.text.equals("BOOSTS_REQUIRED")) {
                    String str2 = tL_error2.text;
                    if (str2.equals("REACTIONS_TOO_MANY")) {
                        str2 = fg6.G(ma2Var2.O, "ReactionMaxCountError", new Object[0]);
                    }
                    h41.b0(ma2Var2).t(str2, null).j();
                    break;
                } else {
                    zb9.f(-ma2Var2.T, ma2Var2.Y, ma2Var2.X);
                    break;
                }
            case 23:
                ka2 ka2Var = (ka2) this.b;
                um umVar3 = (um) this.c;
                ma2 ma2Var3 = ka2Var.g2;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ma2Var3.h.getText());
                for (um umVar4 : (um[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), um.class)) {
                    if (umVar4 == umVar3) {
                        int editTextSelectionEnd2 = ma2Var3.h.getEditTextSelectionEnd();
                        int spanEnd2 = spannableStringBuilder2.getSpanEnd(umVar4);
                        int spanStart2 = spannableStringBuilder2.getSpanStart(umVar4);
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
            case 24:
                za2 za2Var = (za2) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                za2Var.getClass();
                za2Var.presentFragment(l9b.e0(chat, true));
                break;
            case 25:
                ob2 ob2Var = (ob2) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                boolean z5 = tL_error3 == null || !tL_error3.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                ob2Var.d0 = z5;
                if (!z5 && ob2Var.getUserConfig().p() && !ob2Var.e0 && ob2Var.y != null) {
                    ob2Var.e0 = true;
                    ob2Var.h0();
                    ob2Var.getConnectionsManager().sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new ab2(ob2Var, b));
                    break;
                }
                break;
            case 26:
                ob2 ob2Var2 = (ob2) this.b;
                String str3 = (String) this.c;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
                tL_channels_checkUsername.username = str3;
                tL_channels_checkUsername.channel = ob2Var2.getMessagesController().h1(ob2Var2.a0);
                ob2Var2.i0 = ob2Var2.getConnectionsManager().sendRequest(tL_channels_checkUsername, new io0((Object) ob2Var2, (Object) str3, (Object) tL_channels_checkUsername, (byte) 18), 2);
                break;
            case 27:
                qb2 qb2Var = (qb2) this.b;
                d51 d51Var = (d51) this.c;
                qb2Var.c.d();
                d51Var.run();
                break;
            case 28:
                ((hc2) this.b).Z((wd[]) this.c);
                break;
            default:
                hc2 hc2Var = (hc2) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject instanceof TLRPC.messages_Chats) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                    hc2Var.getMessagesController().d4(messages_chats.chats, false);
                    ArrayList<TLRPC.Chat> arrayList4 = messages_chats.chats;
                    hc2Var.w = arrayList4;
                    Iterator<TLRPC.Chat> it = arrayList4.iterator();
                    while (it.hasNext()) {
                        TLRPC.Chat next = it.next();
                        if (se2.c0(next) || se2.p0(next)) {
                            it.remove();
                        }
                    }
                }
                hc2Var.x = false;
                hc2Var.y = true;
                hc2Var.g0();
                break;
        }
    }
}
