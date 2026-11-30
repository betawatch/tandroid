// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class daa implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ kba b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ a77 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ Object l;

    public /* synthetic */ daa(kba kbaVar, String str, List list, boolean z, a77 a77Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, cv1 cv1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, boolean z2) {
        this.b = kbaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = a77Var;
        this.c = keyboardButtonProto;
        this.f = cv1Var;
        this.h = twoStepVerificationActivity;
        this.i = tLObjectArr;
        this.j = tL_inputCheckPasswordSRP;
        this.k = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0236  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        boolean z;
        TLRPC.TL_messages_sendMedia tL_messages_sendMedia;
        boolean z2;
        byte b = this.a;
        Object obj = this.j;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.c;
        Object obj5 = this.l;
        switch (b) {
            case 0:
                hl.d3(new laa(this.b, tLObject, (TLRPC.TL_messages_addPollAnswer) obj5, (TLObject) obj4, this.d, this.e, (vaa) obj3, this.g, (vaa) obj2, this.i, (HashMap) obj, this.k));
                break;
            case 1:
                final TLObject tLObject2 = (TLObject) obj4;
                final vaa vaaVar = (vaa) obj3;
                final vaa vaaVar2 = (vaa) obj2;
                final HashMap hashMap = (HashMap) obj;
                TLRPC.Message message = (TLRPC.Message) obj5;
                final kba kbaVar = this.b;
                final a77 a77Var = this.d;
                final String str = this.e;
                final boolean z3 = this.g;
                final Object obj6 = this.i;
                boolean z4 = this.k;
                if (tL_error != null && ((((z2 = tLObject2 instanceof TLRPC.TL_messages_sendMedia)) || (tLObject2 instanceof TL_ephemeral.TL_sendMessage) || (tLObject2 instanceof TLRPC.TL_messages_editMessage) || (tLObject2 instanceof TLRPC.TL_messages_addPollAnswer)) && zd4.r(tL_error.text))) {
                    String str2 = tL_error.text;
                    if (str2 == null || !zd4.r(str2) || !str2.endsWith("COVER_EXPIRED")) {
                        z = z4;
                        if (obj6 == null) {
                            if (vaaVar2 != null) {
                                hl.d3(new fd7((Object) kbaVar, (Object) message, z, (Object) tLObject2, (Object) vaaVar2, (byte) 19));
                                break;
                            }
                            if (tL_error != null && (tLObject2 instanceof TLRPC.TL_messages_sendMedia)) {
                                tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject2;
                                if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaStakeDice) {
                                    if ("GAME_HASH_INVALID".equalsIgnoreCase(tL_error.text)) {
                                        final boolean z5 = z;
                                        kbaVar.getConnectionsManager().sendRequestTyped(new TLRPC.TL_messages_getEmojiGameInfo(), new ic((byte) 0), new ggc() { // from class: maa
                                            @Override // ggc
                                            public final void a(Object obj7, Object obj8) {
                                                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj7;
                                                if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                                                    String str3 = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).game_hash;
                                                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLObject2;
                                                    TLRPC.InputMedia inputMedia = tL_messages_sendMedia2.media;
                                                    if (inputMedia instanceof TLRPC.TL_inputMediaStakeDice) {
                                                        ((TLRPC.TL_inputMediaStakeDice) inputMedia).game_hash = str3;
                                                    }
                                                    kba.this.N(tL_messages_sendMedia2, a77Var, str, vaaVar, z3, vaaVar2, obj6, hashMap, z5);
                                                }
                                            }
                                        });
                                        break;
                                    } else if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                                        TLRPC.TL_inputMediaStakeDice tL_inputMediaStakeDice = (TLRPC.TL_inputMediaStakeDice) tL_messages_sendMedia.media;
                                        e S = LaunchActivity.S();
                                        if (S != null) {
                                            hl.d3(new laa(kbaVar, S, tL_inputMediaStakeDice, tLObject2, a77Var, str, vaaVar, z3, vaaVar2, obj6, hashMap, z));
                                            break;
                                        } else {
                                            tLObject2 = tLObject2;
                                        }
                                    }
                                }
                            }
                            if (!(tLObject2 instanceof TLRPC.TL_messages_addPollAnswer)) {
                                if (!(tLObject2 instanceof TLRPC.TL_messages_editMessage)) {
                                    hl.d3(new naa(kbaVar, z, tL_error, message, tLObject, a77Var, hashMap, str, tLObject2));
                                    break;
                                } else {
                                    hl.d3(new naa(kbaVar, tL_error, message, tLObject, a77Var, str, hashMap, z, tLObject2));
                                    break;
                                }
                            } else {
                                hl.d3(new v9a(kbaVar, tL_error, message, tLObject, a77Var, str, hashMap, z, tLObject2));
                                break;
                            }
                        } else {
                            kbaVar.getFileRefController().u(new Object[]{tLObject2, a77Var, str, vaaVar, Boolean.valueOf(z3), vaaVar2, Boolean.valueOf(z)}, obj6);
                            break;
                        }
                    } else {
                        if (z2) {
                            TLRPC.InputMedia inputMedia = ((TLRPC.TL_messages_sendMedia) tLObject2).media;
                            if (inputMedia instanceof TLRPC.TL_inputMediaUploadedDocument) {
                                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = (TLRPC.TL_inputMediaUploadedDocument) inputMedia;
                                tL_inputMediaUploadedDocument.video_cover = null;
                                tL_inputMediaUploadedDocument.flags &= -65;
                            } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                                TLRPC.TL_inputMediaDocument tL_inputMediaDocument = (TLRPC.TL_inputMediaDocument) inputMedia;
                                tL_inputMediaDocument.video_cover = null;
                                tL_inputMediaDocument.flags &= -9;
                            } else if (inputMedia instanceof TLRPC.TL_inputMediaDocumentExternal) {
                                TLRPC.TL_inputMediaDocumentExternal tL_inputMediaDocumentExternal = (TLRPC.TL_inputMediaDocumentExternal) inputMedia;
                                tL_inputMediaDocumentExternal.video_cover = null;
                                tL_inputMediaDocumentExternal.flags &= -5;
                            }
                            kbaVar.N(tLObject2, a77Var, str, vaaVar, z3, vaaVar2, obj6, hashMap, z4);
                            break;
                        } else if (tLObject2 instanceof TL_ephemeral.TL_sendMessage) {
                            TLRPC.InputMedia inputMedia2 = ((TL_ephemeral.TL_sendMessage) tLObject2).media;
                            if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument2 = (TLRPC.TL_inputMediaUploadedDocument) inputMedia2;
                                tL_inputMediaUploadedDocument2.video_cover = null;
                                tL_inputMediaUploadedDocument2.flags &= -65;
                            } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                                TLRPC.TL_inputMediaDocument tL_inputMediaDocument2 = (TLRPC.TL_inputMediaDocument) inputMedia2;
                                tL_inputMediaDocument2.video_cover = null;
                                tL_inputMediaDocument2.flags &= -9;
                            } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocumentExternal) {
                                TLRPC.TL_inputMediaDocumentExternal tL_inputMediaDocumentExternal2 = (TLRPC.TL_inputMediaDocumentExternal) inputMedia2;
                                tL_inputMediaDocumentExternal2.video_cover = null;
                                tL_inputMediaDocumentExternal2.flags &= -5;
                            }
                            kbaVar.N(tLObject2, a77Var, str, vaaVar, z3, vaaVar2, obj6, hashMap, z4);
                        } else if (tLObject2 instanceof TLRPC.TL_messages_editMessage) {
                            TLRPC.InputMedia inputMedia3 = ((TLRPC.TL_messages_editMessage) tLObject2).media;
                            if (inputMedia3 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument3 = (TLRPC.TL_inputMediaUploadedDocument) inputMedia3;
                                tL_inputMediaUploadedDocument3.video_cover = null;
                                tL_inputMediaUploadedDocument3.flags &= -65;
                            } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                                TLRPC.TL_inputMediaDocument tL_inputMediaDocument3 = (TLRPC.TL_inputMediaDocument) inputMedia3;
                                tL_inputMediaDocument3.video_cover = null;
                                tL_inputMediaDocument3.flags &= -9;
                            } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocumentExternal) {
                                TLRPC.TL_inputMediaDocumentExternal tL_inputMediaDocumentExternal3 = (TLRPC.TL_inputMediaDocumentExternal) inputMedia3;
                                tL_inputMediaDocumentExternal3.video_cover = null;
                                tL_inputMediaDocumentExternal3.flags &= -5;
                            }
                            kbaVar.N(tLObject2, a77Var, str, vaaVar, z3, vaaVar2, obj6, hashMap, z4);
                        } else if (tLObject2 instanceof TLRPC.TL_messages_addPollAnswer) {
                            TLRPC.InputMedia inputMedia4 = ((TLRPC.TL_messages_addPollAnswer) tLObject2).answer.input_media;
                            if (inputMedia4 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument4 = (TLRPC.TL_inputMediaUploadedDocument) inputMedia4;
                                tL_inputMediaUploadedDocument4.video_cover = null;
                                tL_inputMediaUploadedDocument4.flags &= -65;
                            } else if (inputMedia4 instanceof TLRPC.TL_inputMediaDocument) {
                                TLRPC.TL_inputMediaDocument tL_inputMediaDocument4 = (TLRPC.TL_inputMediaDocument) inputMedia4;
                                tL_inputMediaDocument4.video_cover = null;
                                tL_inputMediaDocument4.flags &= -9;
                            } else if (inputMedia4 instanceof TLRPC.TL_inputMediaDocumentExternal) {
                                TLRPC.TL_inputMediaDocumentExternal tL_inputMediaDocumentExternal4 = (TLRPC.TL_inputMediaDocumentExternal) inputMedia4;
                                tL_inputMediaDocumentExternal4.video_cover = null;
                                tL_inputMediaDocumentExternal4.flags &= -5;
                            }
                            kbaVar.N(tLObject2, a77Var, str, vaaVar, z3, vaaVar2, obj6, hashMap, z4);
                        }
                        if (tL_error != null) {
                            tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject2;
                            if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaStakeDice) {
                            }
                        }
                        if (!(tLObject2 instanceof TLRPC.TL_messages_addPollAnswer)) {
                        }
                    }
                }
                z = z4;
                if (tL_error != null) {
                }
                if (!(tLObject2 instanceof TLRPC.TL_messages_addPollAnswer)) {
                }
                break;
            default:
                final List list = (List) obj5;
                final TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) obj4;
                final cv1 cv1Var = (cv1) obj3;
                final TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                final TLObject[] tLObjectArr = (TLObject[]) this.i;
                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj;
                final kba kbaVar2 = this.b;
                final String str3 = this.e;
                final boolean z6 = this.g;
                final a77 a77Var2 = this.d;
                final boolean z7 = this.k;
                hl.d3(new Runnable() { // from class: x8a
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str4;
                        zz1 zz1Var;
                        final kba kbaVar3 = kba.this;
                        String str5 = str3;
                        List list2 = list;
                        boolean z8 = z6;
                        TLObject tLObject3 = tLObject;
                        final a77 a77Var3 = a77Var2;
                        final TL_keyboard.KeyboardButtonProto keyboardButtonProto2 = keyboardButtonProto;
                        final cv1 cv1Var2 = cv1Var;
                        final TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        TLObject[] tLObjectArr2 = tLObjectArr;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                        final boolean z9 = z7;
                        kbaVar3.r.remove(str5);
                        list2.remove(str5);
                        if (z8 && tLObject3 == null) {
                            kbaVar3.m0(false, a77Var3, keyboardButtonProto2, null, null, cv1Var2);
                            return;
                        }
                        if (tLObject3 == null) {
                            if (tL_error2 == null || cv1Var2.getParentActivity() == null) {
                                return;
                            }
                            if ("PASSWORD_HASH_INVALID".equals(tL_error2.text)) {
                                if (tL_inputCheckPasswordSRP2 == null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cv1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = xd6.M0(2131752995, null);
                                    alertDialog$Builder.a.U = hl.T2(xd6.a0("BotOwnershipTransferReadyAlertText", null, 2131752992, new Object[0]));
                                    alertDialog$Builder.j(xd6.M0(2131752993, null), new sf(kbaVar3, z9, a77Var3, keyboardButtonProto2, cv1Var2));
                                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                                    cv1Var2.showDialog(alertDialog$Builder.a);
                                    return;
                                }
                                return;
                            }
                            if (!"PASSWORD_MISSING".equals(tL_error2.text) && !tL_error2.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error2.text.startsWith("SESSION_TOO_FRESH_")) {
                                if ("SRP_ID_INVALID".equals(tL_error2.text)) {
                                    ConnectionsManager.getInstance(kbaVar3.currentAccount).sendRequest(new TL_account.getPassword(), new RequestDelegate() { // from class: q9a
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject4, TLRPC.TL_error tL_error3) {
                                            hl.d3(new us6(kbaVar3, tL_error3, tLObject4, twoStepVerificationActivity2, z9, a77Var3, keyboardButtonProto2, cv1Var2));
                                        }
                                    }, 8);
                                    return;
                                } else {
                                    if (twoStepVerificationActivity2 != null) {
                                        twoStepVerificationActivity2.s0();
                                        twoStepVerificationActivity2.finishFragment();
                                        return;
                                    }
                                    return;
                                }
                            }
                            if (twoStepVerificationActivity2 != null) {
                                twoStepVerificationActivity2.s0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(cv1Var2.getParentActivity());
                            alertDialog$Builder2.a.S = xd6.M0(2131751254, null);
                            LinearLayout linearLayout = new LinearLayout(cv1Var2.getParentActivity());
                            linearLayout.setPadding(hl.M(24.0f), hl.M(2.0f), hl.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(cv1Var2.getParentActivity());
                            int i = xrb.j5;
                            vsb.X(textView, i, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((xd6.a0 ? 5 : 3) | 48);
                            jl9.q("BotOwnershipTransferAlertText", null, 2131752994, new Object[0], textView);
                            linearLayout.addView(textView, rwe.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(cv1Var2.getParentActivity());
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, rwe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(cv1Var2.getParentActivity());
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(xd6.a0 ? hl.M(11.0f) : 0, hl.M(9.0f), xd6.a0 ? 0 : hl.M(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            vsb.s(imageView, i, null, mode);
                            TextView textView2 = new TextView(cv1Var2.getParentActivity());
                            vsb.X(textView2, i, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((xd6.a0 ? 5 : 3) | 48);
                            textView2.setText(hl.T2(xd6.M0(2131751257, null)));
                            if (xd6.a0) {
                                linearLayout2.addView(textView2, rwe.o(-1, -2));
                                linearLayout2.addView(imageView, rwe.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, rwe.o(-2, -2));
                                linearLayout2.addView(textView2, rwe.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(cv1Var2.getParentActivity());
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, rwe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(cv1Var2.getParentActivity());
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(xd6.a0 ? hl.M(11.0f) : 0, hl.M(9.0f), xd6.a0 ? 0 : hl.M(11.0f), 0);
                            vsb.s(imageView2, i, null, mode);
                            TextView textView3 = new TextView(cv1Var2.getParentActivity());
                            vsb.X(textView3, i, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((xd6.a0 ? 5 : 3) | 48);
                            textView3.setText(hl.T2(xd6.M0(2131751256, null)));
                            if (xd6.a0) {
                                linearLayout3.addView(textView3, rwe.o(-1, -2));
                                linearLayout3.addView(imageView2, rwe.r(-2, -2, 5));
                            } else {
                                linearLayout3.addView(imageView2, rwe.o(-2, -2));
                                linearLayout3.addView(textView3, rwe.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error2.text)) {
                                alertDialog$Builder2.j(xd6.M0(2131751248, null), new wo1(cv1Var2, (byte) 5));
                                alertDialog$Builder2.g(xd6.M0(2131752562, null), null);
                            } else {
                                TextView textView4 = new TextView(cv1Var2.getParentActivity());
                                vsb.X(textView4, i, null);
                                textView4.setTextSize(1, 16.0f);
                                jl9.p(textView4, (xd6.a0 ? 5 : 3) | 48, null, 2131751255);
                                linearLayout.addView(textView4, rwe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(xd6.M0(2131747550, null), null);
                            }
                            cv1Var2.showDialog(alertDialog$Builder2.a);
                            return;
                        }
                        if (twoStepVerificationActivity2 != null) {
                            twoStepVerificationActivity2.s0();
                            twoStepVerificationActivity2.finishFragment();
                        }
                        long Z0 = a77Var3.Z0();
                        long j = a77Var3.k.via_bot_id;
                        if (j != 0) {
                            Z0 = j;
                        }
                        if (Z0 > 0) {
                            TLRPC.User X1 = kbaVar3.getMessagesController().X1(Long.valueOf(Z0));
                            if (X1 != null) {
                                str4 = wv2.m(0, X1.first_name, X1.last_name);
                            }
                            str4 = null;
                        } else {
                            TLRPC.Chat M0 = kbaVar3.getMessagesController().M0(Long.valueOf(-Z0));
                            if (M0 != null) {
                                str4 = M0.title;
                            }
                            str4 = null;
                        }
                        if (str4 == null) {
                            str4 = "bot";
                        }
                        TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth = (TL_keyboard.TL_inlineButtonTypeUrlAuth) blb.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeUrlAuth.class);
                        if (tL_inlineButtonTypeUrlAuth != null) {
                            if (tLObject3 instanceof TLRPC.TL_urlAuthResultRequest) {
                                xt7.b(false, kbaVar3.currentAccount, (TLRPC.TL_messages_requestUrlAuth) tLObjectArr2[0], (TLRPC.TL_urlAuthResultRequest) tLObject3, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                return;
                            } else if (tLObject3 instanceof TLRPC.TL_urlAuthResultAccepted) {
                                xt7.b(false, kbaVar3.currentAccount, (TLRPC.TL_messages_requestUrlAuth) tLObjectArr2[0], (TLRPC.TL_urlAuthResultAccepted) tLObject3, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                return;
                            } else {
                                if (tLObject3 instanceof TLRPC.TL_urlAuthResultDefault) {
                                    jj.n0(cv1Var2, tL_inlineButtonTypeUrlAuth.url, false, true);
                                    return;
                                }
                                return;
                            }
                        }
                        if (blb.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                            if (tLObject3 instanceof TLRPC.TL_payments_paymentFormStars) {
                                e1b.v(kbaVar3.currentAccount, false).X(a77Var3, ((TLRPC.TL_payments_getPaymentForm) tLObjectArr2[0]).invoice, (TLRPC.TL_payments_paymentFormStars) tLObject3, new p9a(kbaVar3, str5, list2, (byte) 0), new bm0((byte) 27));
                                return;
                            }
                            if (tLObject3 instanceof TLRPC.PaymentForm) {
                                TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject3;
                                kbaVar3.getMessagesController().j4(paymentForm.users, false);
                                cv1Var2.presentFragment(new p(paymentForm, a77Var3, null, cv1Var2));
                                return;
                            } else if (!(tLObject3 instanceof TLRPC.TL_payments_paymentReceiptStars)) {
                                if (tLObject3 instanceof TLRPC.PaymentReceipt) {
                                    cv1Var2.presentFragment(new p((TLRPC.PaymentReceipt) tLObject3));
                                    return;
                                }
                                return;
                            } else {
                                Context context = LaunchActivity.H1;
                                if (context == null) {
                                    context = a.b;
                                }
                                h3b.m1(context, kbaVar3.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject3, null);
                                return;
                            }
                        }
                        TLRPC.TL_messages_botCallbackAnswer tL_messages_botCallbackAnswer = (TLRPC.TL_messages_botCallbackAnswer) tLObject3;
                        TL_keyboard.TL_inlineButtonTypeCallback tL_inlineButtonTypeCallback = (TL_keyboard.TL_inlineButtonTypeCallback) blb.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeCallback.class);
                        if (!z8 && tL_messages_botCallbackAnswer.cache_time != 0 && (tL_inlineButtonTypeCallback == null || !tL_inlineButtonTypeCallback.requires_password)) {
                            kbaVar3.getMessagesStorage().w1(str5, tL_messages_botCallbackAnswer);
                        }
                        String str6 = tL_messages_botCallbackAnswer.message;
                        if (str6 == null) {
                            if (tL_messages_botCallbackAnswer.url == null || cv1Var2.getParentActivity() == null) {
                                return;
                            }
                            TLRPC.User X12 = kbaVar3.getMessagesController().X1(Long.valueOf(Z0));
                            boolean z10 = X12 != null && X12.verified;
                            if (!blb.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                jj.n0(cv1Var2, tL_messages_botCallbackAnswer.url, false, false);
                                return;
                            }
                            TLRPC.MessageMedia messageMedia = a77Var3.k.media;
                            TLRPC.TL_game tL_game = messageMedia instanceof TLRPC.TL_messageMediaGame ? messageMedia.game : null;
                            if (tL_game != null) {
                                cv1Var2.nc(tL_game, a77Var3, tL_messages_botCallbackAnswer.url, !z10 && uv6.w("askgame_", Z0, ef7.s1(kbaVar3.currentAccount).X3, true), Z0);
                                return;
                            }
                            return;
                        }
                        if (tL_messages_botCallbackAnswer.alert) {
                            if (cv1Var2.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(cv1Var2.getParentActivity());
                                alertDialog$Builder3.a.S = str4;
                                alertDialog$Builder3.j(xd6.M0(2131747550, null), null);
                                String str7 = tL_messages_botCallbackAnswer.message;
                                id idVar = alertDialog$Builder3.a;
                                idVar.U = str7;
                                cv1Var2.showDialog(idVar);
                                return;
                            }
                            return;
                        }
                        if (cv1Var2.c3 == null && cv1Var2.b1 != null && cv1Var2.getParentActivity() != null) {
                            FrameLayout frameLayout = new FrameLayout(cv1Var2.getParentActivity());
                            cv1Var2.c3 = frameLayout;
                            cv1Var2.b1.addView(frameLayout, rwe.o(-1, 48));
                            cv1Var2.b1.i(11, cv1Var2.c3);
                            cv1Var2.b1.h(cv1Var2.c3);
                            TextView textView5 = new TextView(cv1Var2.getParentActivity());
                            cv1Var2.e3 = textView5;
                            textView5.setTextSize(1, 14.0f);
                            vsb.X(cv1Var2.e3, xrb.We, cv1Var2.getResourceProvider());
                            cv1Var2.e3.setTypeface(hl.o());
                            cv1Var2.e3.setSingleLine(true);
                            TextView textView6 = cv1Var2.e3;
                            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                            textView6.setEllipsize(truncateAt);
                            cv1Var2.e3.setMaxLines(1);
                            cv1Var2.c3.addView(cv1Var2.e3, rwe.d(-2, -2.0f, 51, 8.0f, 5.0f, 8.0f, 0.0f));
                            TextView textView7 = new TextView(cv1Var2.getParentActivity());
                            cv1Var2.f3 = textView7;
                            textView7.setTextSize(1, 14.0f);
                            vsb.X(cv1Var2.f3, xrb.Xe, cv1Var2.getResourceProvider());
                            cv1Var2.f3.setSingleLine(true);
                            cv1Var2.f3.setEllipsize(truncateAt);
                            cv1Var2.f3.setMaxLines(1);
                            cv1Var2.c3.addView(cv1Var2.f3, rwe.d(-2, -2.0f, 51, 8.0f, 23.0f, 8.0f, 0.0f));
                        }
                        FrameLayout frameLayout2 = cv1Var2.c3;
                        if (frameLayout2 == null || (zz1Var = cv1Var2.b1) == null) {
                            return;
                        }
                        zz1Var.j(frameLayout2, true, true);
                        cv1Var2.e3.setText(str4);
                        cv1Var2.f3.setText(bw3.m(str6.replace('\n', ' '), cv1Var2.f3.getPaint().getFontMetricsInt(), false, null, 0));
                        xr1 xr1Var = cv1Var2.d3;
                        if (xr1Var != null) {
                            hl.r(xr1Var);
                        }
                        xr1 xr1Var2 = new xr1(cv1Var2, (byte) 1);
                        cv1Var2.d3 = xr1Var2;
                        hl.e3(xr1Var2, 3000L);
                    }
                });
                break;
        }
    }

    public /* synthetic */ daa(kba kbaVar, TLObject tLObject, a77 a77Var, String str, vaa vaaVar, boolean z, vaa vaaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = kbaVar;
        this.c = tLObject;
        this.d = a77Var;
        this.e = str;
        this.f = vaaVar;
        this.g = z;
        this.h = vaaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }

    public /* synthetic */ daa(kba kbaVar, TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer, TLObject tLObject, a77 a77Var, String str, vaa vaaVar, boolean z, vaa vaaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = kbaVar;
        this.l = tL_messages_addPollAnswer;
        this.c = tLObject;
        this.d = a77Var;
        this.e = str;
        this.f = vaaVar;
        this.g = z;
        this.h = vaaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }
}
