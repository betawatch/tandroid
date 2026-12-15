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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class lfa implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ rga b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ bb7 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ Object l;

    public /* synthetic */ lfa(rga rgaVar, String str, List list, boolean z, bb7 bb7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, gw1 gw1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, boolean z2) {
        this.b = rgaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = bb7Var;
        this.c = keyboardButtonProto;
        this.f = gw1Var;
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
                bm.f3(new tfa(this.b, tLObject, (TLRPC.TL_messages_addPollAnswer) obj5, (TLObject) obj4, this.d, this.e, (dga) obj3, this.g, (dga) obj2, this.i, (HashMap) obj, this.k));
                break;
            case 1:
                final TLObject tLObject2 = (TLObject) obj4;
                final dga dgaVar = (dga) obj3;
                final dga dgaVar2 = (dga) obj2;
                final HashMap hashMap = (HashMap) obj;
                TLRPC.Message message = (TLRPC.Message) obj5;
                final rga rgaVar = this.b;
                final bb7 bb7Var = this.d;
                final String str = this.e;
                final boolean z3 = this.g;
                final Object obj6 = this.i;
                boolean z4 = this.k;
                if (tL_error != null && ((((z2 = tLObject2 instanceof TLRPC.TL_messages_sendMedia)) || (tLObject2 instanceof TL_ephemeral.TL_sendMessage) || (tLObject2 instanceof TLRPC.TL_messages_editMessage) || (tLObject2 instanceof TLRPC.TL_messages_addPollAnswer)) && yg4.r(tL_error.text))) {
                    String str2 = tL_error.text;
                    if (str2 == null || !yg4.r(str2) || !str2.endsWith("COVER_EXPIRED")) {
                        z = z4;
                        if (obj6 == null) {
                            if (dgaVar2 != null) {
                                bm.f3(new jh7((Object) rgaVar, (Object) message, z, (Object) tLObject2, (Object) dgaVar2, (byte) 19));
                                break;
                            }
                            if (tL_error != null && (tLObject2 instanceof TLRPC.TL_messages_sendMedia)) {
                                tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject2;
                                if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaStakeDice) {
                                    if ("GAME_HASH_INVALID".equalsIgnoreCase(tL_error.text)) {
                                        final boolean z5 = z;
                                        rgaVar.getConnectionsManager().sendRequestTyped(new TLRPC.TL_messages_getEmojiGameInfo(), new tc((byte) 0), new smc() { // from class: ufa
                                            @Override // smc
                                            public final void a(Object obj7, Object obj8) {
                                                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj7;
                                                if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                                                    String str3 = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).game_hash;
                                                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLObject2;
                                                    TLRPC.InputMedia inputMedia = tL_messages_sendMedia2.media;
                                                    if (inputMedia instanceof TLRPC.TL_inputMediaStakeDice) {
                                                        ((TLRPC.TL_inputMediaStakeDice) inputMedia).game_hash = str3;
                                                    }
                                                    rga.this.N(tL_messages_sendMedia2, bb7Var, str, dgaVar, z3, dgaVar2, obj6, hashMap, z5);
                                                }
                                            }
                                        });
                                        break;
                                    } else if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                                        TLRPC.TL_inputMediaStakeDice tL_inputMediaStakeDice = (TLRPC.TL_inputMediaStakeDice) tL_messages_sendMedia.media;
                                        e S = LaunchActivity.S();
                                        if (S != null) {
                                            bm.f3(new tfa(rgaVar, S, tL_inputMediaStakeDice, tLObject2, bb7Var, str, dgaVar, z3, dgaVar2, obj6, hashMap, z));
                                            break;
                                        } else {
                                            tLObject2 = tLObject2;
                                        }
                                    }
                                }
                            }
                            if (!(tLObject2 instanceof TLRPC.TL_messages_addPollAnswer)) {
                                if (!(tLObject2 instanceof TLRPC.TL_messages_editMessage)) {
                                    bm.f3(new vfa(rgaVar, z, tL_error, message, tLObject, bb7Var, hashMap, str, tLObject2));
                                    break;
                                } else {
                                    bm.f3(new vfa(rgaVar, tL_error, message, tLObject, bb7Var, str, hashMap, z, tLObject2));
                                    break;
                                }
                            } else {
                                bm.f3(new dfa(rgaVar, tL_error, message, tLObject, bb7Var, str, hashMap, z, tLObject2));
                                break;
                            }
                        } else {
                            rgaVar.getFileRefController().u(new Object[]{tLObject2, bb7Var, str, dgaVar, Boolean.valueOf(z3), dgaVar2, Boolean.valueOf(z)}, obj6);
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
                            rgaVar.N(tLObject2, bb7Var, str, dgaVar, z3, dgaVar2, obj6, hashMap, z4);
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
                            rgaVar.N(tLObject2, bb7Var, str, dgaVar, z3, dgaVar2, obj6, hashMap, z4);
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
                            rgaVar.N(tLObject2, bb7Var, str, dgaVar, z3, dgaVar2, obj6, hashMap, z4);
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
                            rgaVar.N(tLObject2, bb7Var, str, dgaVar, z3, dgaVar2, obj6, hashMap, z4);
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
                final gw1 gw1Var = (gw1) obj3;
                final TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                final TLObject[] tLObjectArr = (TLObject[]) this.i;
                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj;
                final rga rgaVar2 = this.b;
                final String str3 = this.e;
                final boolean z6 = this.g;
                final bb7 bb7Var2 = this.d;
                final boolean z7 = this.k;
                bm.f3(new Runnable() { // from class: eea
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str4;
                        d12 d12Var;
                        final rga rgaVar3 = rga.this;
                        String str5 = str3;
                        List list2 = list;
                        boolean z8 = z6;
                        TLObject tLObject3 = tLObject;
                        final bb7 bb7Var3 = bb7Var2;
                        final TL_keyboard.KeyboardButtonProto keyboardButtonProto2 = keyboardButtonProto;
                        final gw1 gw1Var2 = gw1Var;
                        final TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        TLObject[] tLObjectArr2 = tLObjectArr;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                        final boolean z9 = z7;
                        rgaVar3.r.remove(str5);
                        list2.remove(str5);
                        if (z8 && tLObject3 == null) {
                            rgaVar3.m0(false, bb7Var3, keyboardButtonProto2, null, null, gw1Var2);
                            return;
                        }
                        if (tLObject3 == null) {
                            if (tL_error2 == null || gw1Var2.getParentActivity() == null) {
                                return;
                            }
                            if ("PASSWORD_HASH_INVALID".equals(tL_error2.text)) {
                                if (tL_inputCheckPasswordSRP2 == null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gw1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = ii6.M0(2131752997, null);
                                    alertDialog$Builder.a.U = bm.V2(ii6.a0("BotOwnershipTransferReadyAlertText", null, 2131752994, new Object[0]));
                                    alertDialog$Builder.j(ii6.M0(2131752995, null), new mg(rgaVar3, z9, bb7Var3, keyboardButtonProto2, gw1Var2));
                                    alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                                    gw1Var2.showDialog(alertDialog$Builder.a);
                                    return;
                                }
                                return;
                            }
                            if (!"PASSWORD_MISSING".equals(tL_error2.text) && !tL_error2.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error2.text.startsWith("SESSION_TOO_FRESH_")) {
                                if ("SRP_ID_INVALID".equals(tL_error2.text)) {
                                    ConnectionsManager.getInstance(rgaVar3.currentAccount).sendRequest(new TL_account.getPassword(), new RequestDelegate() { // from class: xea
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject4, TLRPC.TL_error tL_error3) {
                                            bm.f3(new uw6(rgaVar3, tL_error3, tLObject4, twoStepVerificationActivity2, z9, bb7Var3, keyboardButtonProto2, gw1Var2));
                                        }
                                    }, 8);
                                    return;
                                } else {
                                    if (twoStepVerificationActivity2 != null) {
                                        twoStepVerificationActivity2.u0();
                                        twoStepVerificationActivity2.finishFragment();
                                        return;
                                    }
                                    return;
                                }
                            }
                            if (twoStepVerificationActivity2 != null) {
                                twoStepVerificationActivity2.u0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gw1Var2.getParentActivity());
                            alertDialog$Builder2.a.S = ii6.M0(2131751256, null);
                            LinearLayout linearLayout = new LinearLayout(gw1Var2.getParentActivity());
                            linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(gw1Var2.getParentActivity());
                            int i = eyb.d5;
                            gzb.X(textView, i, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((ii6.a0 ? 5 : 3) | 48);
                            qs9.q("BotOwnershipTransferAlertText", null, 2131752996, new Object[0], textView);
                            linearLayout.addView(textView, j3f.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(gw1Var2.getParentActivity());
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, j3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(gw1Var2.getParentActivity());
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(ii6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), ii6.a0 ? 0 : bm.M(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            gzb.s(imageView, i, null, mode);
                            TextView textView2 = new TextView(gw1Var2.getParentActivity());
                            gzb.X(textView2, i, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((ii6.a0 ? 5 : 3) | 48);
                            textView2.setText(bm.V2(ii6.M0(2131751259, null)));
                            if (ii6.a0) {
                                linearLayout2.addView(textView2, j3f.o(-1, -2));
                                linearLayout2.addView(imageView, j3f.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, j3f.o(-2, -2));
                                linearLayout2.addView(textView2, j3f.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(gw1Var2.getParentActivity());
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, j3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(gw1Var2.getParentActivity());
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(ii6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), ii6.a0 ? 0 : bm.M(11.0f), 0);
                            gzb.s(imageView2, i, null, mode);
                            TextView textView3 = new TextView(gw1Var2.getParentActivity());
                            gzb.X(textView3, i, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((ii6.a0 ? 5 : 3) | 48);
                            textView3.setText(bm.V2(ii6.M0(2131751258, null)));
                            if (ii6.a0) {
                                linearLayout3.addView(textView3, j3f.o(-1, -2));
                                linearLayout3.addView(imageView2, j3f.r(-2, -2, 5));
                            } else {
                                linearLayout3.addView(imageView2, j3f.o(-2, -2));
                                linearLayout3.addView(textView3, j3f.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error2.text)) {
                                alertDialog$Builder2.j(ii6.M0(2131751250, null), new dq1(gw1Var2, (byte) 5));
                                alertDialog$Builder2.g(ii6.M0(2131752564, null), null);
                            } else {
                                TextView textView4 = new TextView(gw1Var2.getParentActivity());
                                gzb.X(textView4, i, null);
                                textView4.setTextSize(1, 16.0f);
                                qs9.p(textView4, (ii6.a0 ? 5 : 3) | 48, null, 2131751257);
                                linearLayout.addView(textView4, j3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(ii6.M0(2131747473, null), null);
                            }
                            gw1Var2.showDialog(alertDialog$Builder2.a);
                            return;
                        }
                        if (twoStepVerificationActivity2 != null) {
                            twoStepVerificationActivity2.u0();
                            twoStepVerificationActivity2.finishFragment();
                        }
                        long a1 = bb7Var3.a1();
                        long j = bb7Var3.k.via_bot_id;
                        if (j != 0) {
                            a1 = j;
                        }
                        if (a1 > 0) {
                            TLRPC.User X1 = rgaVar3.getMessagesController().X1(Long.valueOf(a1));
                            if (X1 != null) {
                                str4 = by2.m(0, X1.first_name, X1.last_name);
                            }
                            str4 = null;
                        } else {
                            TLRPC.Chat M0 = rgaVar3.getMessagesController().M0(Long.valueOf(-a1));
                            if (M0 != null) {
                                str4 = M0.title;
                            }
                            str4 = null;
                        }
                        if (str4 == null) {
                            str4 = "bot";
                        }
                        TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth = (TL_keyboard.TL_inlineButtonTypeUrlAuth) jrb.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeUrlAuth.class);
                        if (tL_inlineButtonTypeUrlAuth != null) {
                            if (tLObject3 instanceof TLRPC.TL_urlAuthResultRequest) {
                                bz7.b(false, rgaVar3.currentAccount, (TLRPC.TL_messages_requestUrlAuth) tLObjectArr2[0], (TLRPC.TL_urlAuthResultRequest) tLObject3, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                return;
                            } else if (tLObject3 instanceof TLRPC.TL_urlAuthResultAccepted) {
                                bz7.b(false, rgaVar3.currentAccount, (TLRPC.TL_messages_requestUrlAuth) tLObjectArr2[0], (TLRPC.TL_urlAuthResultAccepted) tLObject3, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                return;
                            } else {
                                if (tLObject3 instanceof TLRPC.TL_urlAuthResultDefault) {
                                    dk.n0(gw1Var2, tL_inlineButtonTypeUrlAuth.url, false, true);
                                    return;
                                }
                                return;
                            }
                        }
                        if (jrb.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                            if (tLObject3 instanceof TLRPC.TL_payments_paymentFormStars) {
                                e7b.v(rgaVar3.currentAccount, false).X(bb7Var3, ((TLRPC.TL_payments_getPaymentForm) tLObjectArr2[0]).invoice, (TLRPC.TL_payments_paymentFormStars) tLObject3, new wea(rgaVar3, str5, list2, (byte) 0), new jn0((byte) 26));
                                return;
                            }
                            if (tLObject3 instanceof TLRPC.PaymentForm) {
                                TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject3;
                                rgaVar3.getMessagesController().k4(paymentForm.users, false);
                                gw1Var2.presentFragment(new p(paymentForm, bb7Var3, null, gw1Var2));
                                return;
                            } else if (!(tLObject3 instanceof TLRPC.TL_payments_paymentReceiptStars)) {
                                if (tLObject3 instanceof TLRPC.PaymentReceipt) {
                                    gw1Var2.presentFragment(new p((TLRPC.PaymentReceipt) tLObject3));
                                    return;
                                }
                                return;
                            } else {
                                Context context = LaunchActivity.I1;
                                if (context == null) {
                                    context = a.b;
                                }
                                k9b.o1(context, rgaVar3.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject3, null);
                                return;
                            }
                        }
                        TLRPC.TL_messages_botCallbackAnswer tL_messages_botCallbackAnswer = (TLRPC.TL_messages_botCallbackAnswer) tLObject3;
                        TL_keyboard.TL_inlineButtonTypeCallback tL_inlineButtonTypeCallback = (TL_keyboard.TL_inlineButtonTypeCallback) jrb.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeCallback.class);
                        if (!z8 && tL_messages_botCallbackAnswer.cache_time != 0 && (tL_inlineButtonTypeCallback == null || !tL_inlineButtonTypeCallback.requires_password)) {
                            rgaVar3.getMessagesStorage().z1(str5, tL_messages_botCallbackAnswer);
                        }
                        String str6 = tL_messages_botCallbackAnswer.message;
                        if (str6 == null) {
                            if (tL_messages_botCallbackAnswer.url == null || gw1Var2.getParentActivity() == null) {
                                return;
                            }
                            TLRPC.User X12 = rgaVar3.getMessagesController().X1(Long.valueOf(a1));
                            boolean z10 = X12 != null && X12.verified;
                            if (!jrb.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                dk.n0(gw1Var2, tL_messages_botCallbackAnswer.url, false, false);
                                return;
                            }
                            TLRPC.MessageMedia messageMedia = bb7Var3.k.media;
                            TLRPC.TL_game tL_game = messageMedia instanceof TLRPC.TL_messageMediaGame ? messageMedia.game : null;
                            if (tL_game != null) {
                                gw1Var2.nc(tL_game, bb7Var3, tL_messages_botCallbackAnswer.url, !z10 && e37.v("askgame_", a1, mj7.s1(rgaVar3.currentAccount).Z3, true), a1);
                                return;
                            }
                            return;
                        }
                        if (tL_messages_botCallbackAnswer.alert) {
                            if (gw1Var2.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(gw1Var2.getParentActivity());
                                alertDialog$Builder3.a.S = str4;
                                alertDialog$Builder3.j(ii6.M0(2131747473, null), null);
                                String str7 = tL_messages_botCallbackAnswer.message;
                                de deVar = alertDialog$Builder3.a;
                                deVar.U = str7;
                                gw1Var2.showDialog(deVar);
                                return;
                            }
                            return;
                        }
                        if (gw1Var2.c3 == null && gw1Var2.b1 != null && gw1Var2.getParentActivity() != null) {
                            FrameLayout frameLayout = new FrameLayout(gw1Var2.getParentActivity());
                            gw1Var2.c3 = frameLayout;
                            gw1Var2.b1.addView(frameLayout, j3f.o(-1, 48));
                            gw1Var2.b1.i(11, gw1Var2.c3);
                            gw1Var2.b1.h(gw1Var2.c3);
                            TextView textView5 = new TextView(gw1Var2.getParentActivity());
                            gw1Var2.e3 = textView5;
                            textView5.setTextSize(1, 14.0f);
                            gzb.X(gw1Var2.e3, eyb.Qe, gw1Var2.getResourceProvider());
                            gw1Var2.e3.setTypeface(bm.o());
                            gw1Var2.e3.setSingleLine(true);
                            TextView textView6 = gw1Var2.e3;
                            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                            textView6.setEllipsize(truncateAt);
                            gw1Var2.e3.setMaxLines(1);
                            gw1Var2.c3.addView(gw1Var2.e3, j3f.d(-2, -2.0f, 51, 8.0f, 5.0f, 8.0f, 0.0f));
                            TextView textView7 = new TextView(gw1Var2.getParentActivity());
                            gw1Var2.f3 = textView7;
                            textView7.setTextSize(1, 14.0f);
                            gzb.X(gw1Var2.f3, eyb.Re, gw1Var2.getResourceProvider());
                            gw1Var2.f3.setSingleLine(true);
                            gw1Var2.f3.setEllipsize(truncateAt);
                            gw1Var2.f3.setMaxLines(1);
                            gw1Var2.c3.addView(gw1Var2.f3, j3f.d(-2, -2.0f, 51, 8.0f, 23.0f, 8.0f, 0.0f));
                        }
                        FrameLayout frameLayout2 = gw1Var2.c3;
                        if (frameLayout2 == null || (d12Var = gw1Var2.b1) == null) {
                            return;
                        }
                        d12Var.j(frameLayout2, true, true);
                        gw1Var2.e3.setText(str4);
                        gw1Var2.f3.setText(ry3.m(str6.replace('\n', ' '), gw1Var2.f3.getPaint().getFontMetricsInt(), false, null, 0));
                        jq1 jq1Var = gw1Var2.d3;
                        if (jq1Var != null) {
                            bm.r(jq1Var);
                        }
                        jq1 jq1Var2 = new jq1(gw1Var2, (byte) 0);
                        gw1Var2.d3 = jq1Var2;
                        bm.g3(jq1Var2, 3000L);
                    }
                });
                break;
        }
    }

    public /* synthetic */ lfa(rga rgaVar, TLObject tLObject, bb7 bb7Var, String str, dga dgaVar, boolean z, dga dgaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = rgaVar;
        this.c = tLObject;
        this.d = bb7Var;
        this.e = str;
        this.f = dgaVar;
        this.g = z;
        this.h = dgaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }

    public /* synthetic */ lfa(rga rgaVar, TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer, TLObject tLObject, bb7 bb7Var, String str, dga dgaVar, boolean z, dga dgaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = rgaVar;
        this.l = tL_messages_addPollAnswer;
        this.c = tLObject;
        this.d = bb7Var;
        this.e = str;
        this.f = dgaVar;
        this.g = z;
        this.h = dgaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }
}
