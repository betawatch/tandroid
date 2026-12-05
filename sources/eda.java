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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class eda implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ kea b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ e97 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ Object l;

    public /* synthetic */ eda(kea keaVar, String str, List list, boolean z, e97 e97Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, bw1 bw1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, boolean z2) {
        this.b = keaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = e97Var;
        this.c = keyboardButtonProto;
        this.f = bw1Var;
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
                pl.e3(new mda(this.b, tLObject, (TLRPC.TL_messages_addPollAnswer) obj5, (TLObject) obj4, this.d, this.e, (wda) obj3, this.g, (wda) obj2, this.i, (HashMap) obj, this.k));
                break;
            case 1:
                final TLObject tLObject2 = (TLObject) obj4;
                final wda wdaVar = (wda) obj3;
                final wda wdaVar2 = (wda) obj2;
                final HashMap hashMap = (HashMap) obj;
                TLRPC.Message message = (TLRPC.Message) obj5;
                final kea keaVar = this.b;
                final e97 e97Var = this.d;
                final String str = this.e;
                final boolean z3 = this.g;
                final Object obj6 = this.i;
                boolean z4 = this.k;
                if (tL_error != null && ((((z2 = tLObject2 instanceof TLRPC.TL_messages_sendMedia)) || (tLObject2 instanceof TL_ephemeral.TL_sendMessage) || (tLObject2 instanceof TLRPC.TL_messages_editMessage) || (tLObject2 instanceof TLRPC.TL_messages_addPollAnswer)) && ag4.r(tL_error.text))) {
                    String str2 = tL_error.text;
                    if (str2 == null || !ag4.r(str2) || !str2.endsWith("COVER_EXPIRED")) {
                        z = z4;
                        if (obj6 == null) {
                            if (wdaVar2 != null) {
                                pl.e3(new kf7((Object) keaVar, (Object) message, z, (Object) tLObject2, (Object) wdaVar2, (byte) 19));
                                break;
                            }
                            if (tL_error != null && (tLObject2 instanceof TLRPC.TL_messages_sendMedia)) {
                                tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject2;
                                if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaStakeDice) {
                                    if ("GAME_HASH_INVALID".equalsIgnoreCase(tL_error.text)) {
                                        final boolean z5 = z;
                                        keaVar.getConnectionsManager().sendRequestTyped(new TLRPC.TL_messages_getEmojiGameInfo(), new qc((byte) 0), new yjc() { // from class: nda
                                            @Override // yjc
                                            public final void a(Object obj7, Object obj8) {
                                                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj7;
                                                if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                                                    String str3 = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).game_hash;
                                                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLObject2;
                                                    TLRPC.InputMedia inputMedia = tL_messages_sendMedia2.media;
                                                    if (inputMedia instanceof TLRPC.TL_inputMediaStakeDice) {
                                                        ((TLRPC.TL_inputMediaStakeDice) inputMedia).game_hash = str3;
                                                    }
                                                    kea.this.N(tL_messages_sendMedia2, e97Var, str, wdaVar, z3, wdaVar2, obj6, hashMap, z5);
                                                }
                                            }
                                        });
                                        break;
                                    } else if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                                        TLRPC.TL_inputMediaStakeDice tL_inputMediaStakeDice = (TLRPC.TL_inputMediaStakeDice) tL_messages_sendMedia.media;
                                        e S = LaunchActivity.S();
                                        if (S != null) {
                                            pl.e3(new mda(keaVar, S, tL_inputMediaStakeDice, tLObject2, e97Var, str, wdaVar, z3, wdaVar2, obj6, hashMap, z));
                                            break;
                                        } else {
                                            tLObject2 = tLObject2;
                                        }
                                    }
                                }
                            }
                            if (!(tLObject2 instanceof TLRPC.TL_messages_addPollAnswer)) {
                                if (!(tLObject2 instanceof TLRPC.TL_messages_editMessage)) {
                                    pl.e3(new oda(keaVar, z, tL_error, message, tLObject, e97Var, hashMap, str, tLObject2));
                                    break;
                                } else {
                                    pl.e3(new oda(keaVar, tL_error, message, tLObject, e97Var, str, hashMap, z, tLObject2));
                                    break;
                                }
                            } else {
                                pl.e3(new wca(keaVar, tL_error, message, tLObject, e97Var, str, hashMap, z, tLObject2));
                                break;
                            }
                        } else {
                            keaVar.getFileRefController().u(new Object[]{tLObject2, e97Var, str, wdaVar, Boolean.valueOf(z3), wdaVar2, Boolean.valueOf(z)}, obj6);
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
                            keaVar.N(tLObject2, e97Var, str, wdaVar, z3, wdaVar2, obj6, hashMap, z4);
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
                            keaVar.N(tLObject2, e97Var, str, wdaVar, z3, wdaVar2, obj6, hashMap, z4);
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
                            keaVar.N(tLObject2, e97Var, str, wdaVar, z3, wdaVar2, obj6, hashMap, z4);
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
                            keaVar.N(tLObject2, e97Var, str, wdaVar, z3, wdaVar2, obj6, hashMap, z4);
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
                final bw1 bw1Var = (bw1) obj3;
                final TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                final TLObject[] tLObjectArr = (TLObject[]) this.i;
                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj;
                final kea keaVar2 = this.b;
                final String str3 = this.e;
                final boolean z6 = this.g;
                final e97 e97Var2 = this.d;
                final boolean z7 = this.k;
                pl.e3(new Runnable() { // from class: yba
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str4;
                        x02 x02Var;
                        final kea keaVar3 = kea.this;
                        String str5 = str3;
                        List list2 = list;
                        boolean z8 = z6;
                        TLObject tLObject3 = tLObject;
                        final e97 e97Var3 = e97Var2;
                        final TL_keyboard.KeyboardButtonProto keyboardButtonProto2 = keyboardButtonProto;
                        final bw1 bw1Var2 = bw1Var;
                        final TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        TLObject[] tLObjectArr2 = tLObjectArr;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                        final boolean z9 = z7;
                        keaVar3.r.remove(str5);
                        list2.remove(str5);
                        if (z8 && tLObject3 == null) {
                            keaVar3.m0(false, e97Var3, keyboardButtonProto2, null, null, bw1Var2);
                            return;
                        }
                        if (tLObject3 == null) {
                            if (tL_error2 == null || bw1Var2.getParentActivity() == null) {
                                return;
                            }
                            if ("PASSWORD_HASH_INVALID".equals(tL_error2.text)) {
                                if (tL_inputCheckPasswordSRP2 == null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bw1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = ag6.M0(2131752995, null);
                                    alertDialog$Builder.a.U = pl.U2(ag6.a0("BotOwnershipTransferReadyAlertText", null, 2131752992, new Object[0]));
                                    alertDialog$Builder.j(ag6.M0(2131752993, null), new ag(keaVar3, z9, e97Var3, keyboardButtonProto2, bw1Var2));
                                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                    bw1Var2.showDialog(alertDialog$Builder.a);
                                    return;
                                }
                                return;
                            }
                            if (!"PASSWORD_MISSING".equals(tL_error2.text) && !tL_error2.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error2.text.startsWith("SESSION_TOO_FRESH_")) {
                                if ("SRP_ID_INVALID".equals(tL_error2.text)) {
                                    ConnectionsManager.getInstance(keaVar3.currentAccount).sendRequest(new TL_account.getPassword(), new RequestDelegate() { // from class: rca
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject4, TLRPC.TL_error tL_error3) {
                                            pl.e3(new wu6(keaVar3, tL_error3, tLObject4, twoStepVerificationActivity2, z9, e97Var3, keyboardButtonProto2, bw1Var2));
                                        }
                                    }, 8);
                                    return;
                                } else {
                                    if (twoStepVerificationActivity2 != null) {
                                        twoStepVerificationActivity2.t0();
                                        twoStepVerificationActivity2.finishFragment();
                                        return;
                                    }
                                    return;
                                }
                            }
                            if (twoStepVerificationActivity2 != null) {
                                twoStepVerificationActivity2.t0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(bw1Var2.getParentActivity());
                            alertDialog$Builder2.a.S = ag6.M0(2131751254, null);
                            LinearLayout linearLayout = new LinearLayout(bw1Var2.getParentActivity());
                            linearLayout.setPadding(pl.M(24.0f), pl.M(2.0f), pl.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(bw1Var2.getParentActivity());
                            int i = lvb.j5;
                            jwb.X(textView, i, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((ag6.a0 ? 5 : 3) | 48);
                            io9.q("BotOwnershipTransferAlertText", null, 2131752994, new Object[0], textView);
                            linearLayout.addView(textView, j0f.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(bw1Var2.getParentActivity());
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, j0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(bw1Var2.getParentActivity());
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(ag6.a0 ? pl.M(11.0f) : 0, pl.M(9.0f), ag6.a0 ? 0 : pl.M(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            jwb.s(imageView, i, null, mode);
                            TextView textView2 = new TextView(bw1Var2.getParentActivity());
                            jwb.X(textView2, i, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((ag6.a0 ? 5 : 3) | 48);
                            textView2.setText(pl.U2(ag6.M0(2131751257, null)));
                            if (ag6.a0) {
                                linearLayout2.addView(textView2, j0f.o(-1, -2));
                                linearLayout2.addView(imageView, j0f.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, j0f.o(-2, -2));
                                linearLayout2.addView(textView2, j0f.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(bw1Var2.getParentActivity());
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, j0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(bw1Var2.getParentActivity());
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(ag6.a0 ? pl.M(11.0f) : 0, pl.M(9.0f), ag6.a0 ? 0 : pl.M(11.0f), 0);
                            jwb.s(imageView2, i, null, mode);
                            TextView textView3 = new TextView(bw1Var2.getParentActivity());
                            jwb.X(textView3, i, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((ag6.a0 ? 5 : 3) | 48);
                            textView3.setText(pl.U2(ag6.M0(2131751256, null)));
                            if (ag6.a0) {
                                linearLayout3.addView(textView3, j0f.o(-1, -2));
                                linearLayout3.addView(imageView2, j0f.r(-2, -2, 5));
                            } else {
                                linearLayout3.addView(imageView2, j0f.o(-2, -2));
                                linearLayout3.addView(textView3, j0f.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error2.text)) {
                                alertDialog$Builder2.j(ag6.M0(2131751248, null), new wp1(bw1Var2, (byte) 5));
                                alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                            } else {
                                TextView textView4 = new TextView(bw1Var2.getParentActivity());
                                jwb.X(textView4, i, null);
                                textView4.setTextSize(1, 16.0f);
                                io9.p(textView4, (ag6.a0 ? 5 : 3) | 48, null, 2131751255);
                                linearLayout.addView(textView4, j0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(ag6.M0(2131747505, null), null);
                            }
                            bw1Var2.showDialog(alertDialog$Builder2.a);
                            return;
                        }
                        if (twoStepVerificationActivity2 != null) {
                            twoStepVerificationActivity2.t0();
                            twoStepVerificationActivity2.finishFragment();
                        }
                        long a1 = e97Var3.a1();
                        long j = e97Var3.k.via_bot_id;
                        if (j != 0) {
                            a1 = j;
                        }
                        if (a1 > 0) {
                            TLRPC.User X1 = keaVar3.getMessagesController().X1(Long.valueOf(a1));
                            if (X1 != null) {
                                str4 = ix2.m(0, X1.first_name, X1.last_name);
                            }
                            str4 = null;
                        } else {
                            TLRPC.Chat M0 = keaVar3.getMessagesController().M0(Long.valueOf(-a1));
                            if (M0 != null) {
                                str4 = M0.title;
                            }
                            str4 = null;
                        }
                        if (str4 == null) {
                            str4 = "bot";
                        }
                        TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth = (TL_keyboard.TL_inlineButtonTypeUrlAuth) nob.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeUrlAuth.class);
                        if (tL_inlineButtonTypeUrlAuth != null) {
                            if (tLObject3 instanceof TLRPC.TL_urlAuthResultRequest) {
                                bx7.b(false, keaVar3.currentAccount, (TLRPC.TL_messages_requestUrlAuth) tLObjectArr2[0], (TLRPC.TL_urlAuthResultRequest) tLObject3, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                return;
                            } else if (tLObject3 instanceof TLRPC.TL_urlAuthResultAccepted) {
                                bx7.b(false, keaVar3.currentAccount, (TLRPC.TL_messages_requestUrlAuth) tLObjectArr2[0], (TLRPC.TL_urlAuthResultAccepted) tLObject3, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                return;
                            } else {
                                if (tLObject3 instanceof TLRPC.TL_urlAuthResultDefault) {
                                    rj.n0(bw1Var2, tL_inlineButtonTypeUrlAuth.url, false, true);
                                    return;
                                }
                                return;
                            }
                        }
                        if (nob.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                            if (tLObject3 instanceof TLRPC.TL_payments_paymentFormStars) {
                                o4b.v(keaVar3.currentAccount, false).X(e97Var3, ((TLRPC.TL_payments_getPaymentForm) tLObjectArr2[0]).invoice, (TLRPC.TL_payments_paymentFormStars) tLObject3, new qca(keaVar3, str5, list2, (byte) 0), new zm0((byte) 27));
                                return;
                            }
                            if (tLObject3 instanceof TLRPC.PaymentForm) {
                                TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject3;
                                keaVar3.getMessagesController().k4(paymentForm.users, false);
                                bw1Var2.presentFragment(new p(paymentForm, e97Var3, null, bw1Var2));
                                return;
                            } else if (!(tLObject3 instanceof TLRPC.TL_payments_paymentReceiptStars)) {
                                if (tLObject3 instanceof TLRPC.PaymentReceipt) {
                                    bw1Var2.presentFragment(new p((TLRPC.PaymentReceipt) tLObject3));
                                    return;
                                }
                                return;
                            } else {
                                Context context = LaunchActivity.H1;
                                if (context == null) {
                                    context = a.b;
                                }
                                t6b.n1(context, keaVar3.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject3, null);
                                return;
                            }
                        }
                        TLRPC.TL_messages_botCallbackAnswer tL_messages_botCallbackAnswer = (TLRPC.TL_messages_botCallbackAnswer) tLObject3;
                        TL_keyboard.TL_inlineButtonTypeCallback tL_inlineButtonTypeCallback = (TL_keyboard.TL_inlineButtonTypeCallback) nob.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeCallback.class);
                        if (!z8 && tL_messages_botCallbackAnswer.cache_time != 0 && (tL_inlineButtonTypeCallback == null || !tL_inlineButtonTypeCallback.requires_password)) {
                            keaVar3.getMessagesStorage().x1(str5, tL_messages_botCallbackAnswer);
                        }
                        String str6 = tL_messages_botCallbackAnswer.message;
                        if (str6 == null) {
                            if (tL_messages_botCallbackAnswer.url == null || bw1Var2.getParentActivity() == null) {
                                return;
                            }
                            TLRPC.User X12 = keaVar3.getMessagesController().X1(Long.valueOf(a1));
                            boolean z10 = X12 != null && X12.verified;
                            if (!nob.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                rj.n0(bw1Var2, tL_messages_botCallbackAnswer.url, false, false);
                                return;
                            }
                            TLRPC.MessageMedia messageMedia = e97Var3.k.media;
                            TLRPC.TL_game tL_game = messageMedia instanceof TLRPC.TL_messageMediaGame ? messageMedia.game : null;
                            if (tL_game != null) {
                                bw1Var2.oc(tL_game, e97Var3, tL_messages_botCallbackAnswer.url, !z10 && wx6.w("askgame_", a1, kh7.s1(keaVar3.currentAccount).Z3, true), a1);
                                return;
                            }
                            return;
                        }
                        if (tL_messages_botCallbackAnswer.alert) {
                            if (bw1Var2.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(bw1Var2.getParentActivity());
                                alertDialog$Builder3.a.S = str4;
                                alertDialog$Builder3.j(ag6.M0(2131747505, null), null);
                                String str7 = tL_messages_botCallbackAnswer.message;
                                qd qdVar = alertDialog$Builder3.a;
                                qdVar.U = str7;
                                bw1Var2.showDialog(qdVar);
                                return;
                            }
                            return;
                        }
                        if (bw1Var2.c3 == null && bw1Var2.b1 != null && bw1Var2.getParentActivity() != null) {
                            FrameLayout frameLayout = new FrameLayout(bw1Var2.getParentActivity());
                            bw1Var2.c3 = frameLayout;
                            bw1Var2.b1.addView(frameLayout, j0f.o(-1, 48));
                            bw1Var2.b1.i(11, bw1Var2.c3);
                            bw1Var2.b1.h(bw1Var2.c3);
                            TextView textView5 = new TextView(bw1Var2.getParentActivity());
                            bw1Var2.e3 = textView5;
                            textView5.setTextSize(1, 14.0f);
                            jwb.X(bw1Var2.e3, lvb.We, bw1Var2.getResourceProvider());
                            bw1Var2.e3.setTypeface(pl.o());
                            bw1Var2.e3.setSingleLine(true);
                            TextView textView6 = bw1Var2.e3;
                            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                            textView6.setEllipsize(truncateAt);
                            bw1Var2.e3.setMaxLines(1);
                            bw1Var2.c3.addView(bw1Var2.e3, j0f.d(-2, -2.0f, 51, 8.0f, 5.0f, 8.0f, 0.0f));
                            TextView textView7 = new TextView(bw1Var2.getParentActivity());
                            bw1Var2.f3 = textView7;
                            textView7.setTextSize(1, 14.0f);
                            jwb.X(bw1Var2.f3, lvb.Xe, bw1Var2.getResourceProvider());
                            bw1Var2.f3.setSingleLine(true);
                            bw1Var2.f3.setEllipsize(truncateAt);
                            bw1Var2.f3.setMaxLines(1);
                            bw1Var2.c3.addView(bw1Var2.f3, j0f.d(-2, -2.0f, 51, 8.0f, 23.0f, 8.0f, 0.0f));
                        }
                        FrameLayout frameLayout2 = bw1Var2.c3;
                        if (frameLayout2 == null || (x02Var = bw1Var2.b1) == null) {
                            return;
                        }
                        x02Var.j(frameLayout2, true, true);
                        bw1Var2.e3.setText(str4);
                        bw1Var2.f3.setText(ux3.m(str6.replace('\n', ' '), bw1Var2.f3.getPaint().getFontMetricsInt(), false, null, 0));
                        vs1 vs1Var = bw1Var2.d3;
                        if (vs1Var != null) {
                            pl.r(vs1Var);
                        }
                        vs1 vs1Var2 = new vs1(bw1Var2, (byte) 1);
                        bw1Var2.d3 = vs1Var2;
                        pl.f3(vs1Var2, 3000L);
                    }
                });
                break;
        }
    }

    public /* synthetic */ eda(kea keaVar, TLObject tLObject, e97 e97Var, String str, wda wdaVar, boolean z, wda wdaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = keaVar;
        this.c = tLObject;
        this.d = e97Var;
        this.e = str;
        this.f = wdaVar;
        this.g = z;
        this.h = wdaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }

    public /* synthetic */ eda(kea keaVar, TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer, TLObject tLObject, e97 e97Var, String str, wda wdaVar, boolean z, wda wdaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = keaVar;
        this.l = tL_messages_addPollAnswer;
        this.c = tLObject;
        this.d = e97Var;
        this.e = str;
        this.f = wdaVar;
        this.g = z;
        this.h = wdaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }
}
