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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class d9a implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ jaa b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ s67 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ Object l;

    public /* synthetic */ d9a(jaa jaaVar, String str, List list, boolean z, s67 s67Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, zv1 zv1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, boolean z2) {
        this.b = jaaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = s67Var;
        this.c = keyboardButtonProto;
        this.f = zv1Var;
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
                hm.c3(new l9a(this.b, tLObject, (TLRPC.TL_messages_addPollAnswer) obj5, (TLObject) obj4, this.d, this.e, (v9a) obj3, this.g, (v9a) obj2, this.i, (HashMap) obj, this.k));
                break;
            case 1:
                final TLObject tLObject2 = (TLObject) obj4;
                final v9a v9aVar = (v9a) obj3;
                final v9a v9aVar2 = (v9a) obj2;
                final HashMap hashMap = (HashMap) obj;
                TLRPC.Message message = (TLRPC.Message) obj5;
                final jaa jaaVar = this.b;
                final s67 s67Var = this.d;
                final String str = this.e;
                final boolean z3 = this.g;
                final Object obj6 = this.i;
                boolean z4 = this.k;
                if (tL_error != null && ((((z2 = tLObject2 instanceof TLRPC.TL_messages_sendMedia)) || (tLObject2 instanceof TL_ephemeral.TL_sendMessage) || (tLObject2 instanceof TLRPC.TL_messages_editMessage) || (tLObject2 instanceof TLRPC.TL_messages_addPollAnswer)) && ae4.r(tL_error.text))) {
                    String str2 = tL_error.text;
                    if (str2 == null || !ae4.r(str2) || !str2.endsWith("COVER_EXPIRED")) {
                        z = z4;
                        if (obj6 == null) {
                            if (v9aVar2 != null) {
                                hm.c3(new zc7((Object) jaaVar, (Object) message, z, (Object) tLObject2, (Object) v9aVar2, (byte) 19));
                                break;
                            }
                            if (tL_error != null && (tLObject2 instanceof TLRPC.TL_messages_sendMedia)) {
                                tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject2;
                                if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaStakeDice) {
                                    if ("GAME_HASH_INVALID".equalsIgnoreCase(tL_error.text)) {
                                        final boolean z5 = z;
                                        jaaVar.getConnectionsManager().sendRequestTyped(new TLRPC.TL_messages_getEmojiGameInfo(), new lc((byte) 0), new kfc() { // from class: m9a
                                            @Override // kfc
                                            public final void a(Object obj7, Object obj8) {
                                                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj7;
                                                if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                                                    String str3 = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).game_hash;
                                                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLObject2;
                                                    TLRPC.InputMedia inputMedia = tL_messages_sendMedia2.media;
                                                    if (inputMedia instanceof TLRPC.TL_inputMediaStakeDice) {
                                                        ((TLRPC.TL_inputMediaStakeDice) inputMedia).game_hash = str3;
                                                    }
                                                    jaa.this.N(tL_messages_sendMedia2, s67Var, str, v9aVar, z3, v9aVar2, obj6, hashMap, z5);
                                                }
                                            }
                                        });
                                        break;
                                    } else if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                                        TLRPC.TL_inputMediaStakeDice tL_inputMediaStakeDice = (TLRPC.TL_inputMediaStakeDice) tL_messages_sendMedia.media;
                                        e S = LaunchActivity.S();
                                        if (S != null) {
                                            hm.c3(new l9a(jaaVar, S, tL_inputMediaStakeDice, tLObject2, s67Var, str, v9aVar, z3, v9aVar2, obj6, hashMap, z));
                                            break;
                                        } else {
                                            tLObject2 = tLObject2;
                                        }
                                    }
                                }
                            }
                            if (!(tLObject2 instanceof TLRPC.TL_messages_addPollAnswer)) {
                                if (!(tLObject2 instanceof TLRPC.TL_messages_editMessage)) {
                                    hm.c3(new n9a(jaaVar, z, tL_error, message, tLObject, s67Var, hashMap, str, tLObject2));
                                    break;
                                } else {
                                    hm.c3(new n9a(jaaVar, tL_error, message, tLObject, s67Var, str, hashMap, z, tLObject2));
                                    break;
                                }
                            } else {
                                hm.c3(new v8a(jaaVar, tL_error, message, tLObject, s67Var, str, hashMap, z, tLObject2));
                                break;
                            }
                        } else {
                            jaaVar.getFileRefController().u(new Object[]{tLObject2, s67Var, str, v9aVar, Boolean.valueOf(z3), v9aVar2, Boolean.valueOf(z)}, obj6);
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
                            jaaVar.N(tLObject2, s67Var, str, v9aVar, z3, v9aVar2, obj6, hashMap, z4);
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
                            jaaVar.N(tLObject2, s67Var, str, v9aVar, z3, v9aVar2, obj6, hashMap, z4);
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
                            jaaVar.N(tLObject2, s67Var, str, v9aVar, z3, v9aVar2, obj6, hashMap, z4);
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
                            jaaVar.N(tLObject2, s67Var, str, v9aVar, z3, v9aVar2, obj6, hashMap, z4);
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
                final zv1 zv1Var = (zv1) obj3;
                final TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                final TLObject[] tLObjectArr = (TLObject[]) this.i;
                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj;
                final jaa jaaVar2 = this.b;
                final String str3 = this.e;
                final boolean z6 = this.g;
                final s67 s67Var2 = this.d;
                final boolean z7 = this.k;
                hm.c3(new Runnable() { // from class: x7a
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str4;
                        v02 v02Var;
                        final jaa jaaVar3 = jaa.this;
                        String str5 = str3;
                        List list2 = list;
                        boolean z8 = z6;
                        TLObject tLObject3 = tLObject;
                        final s67 s67Var3 = s67Var2;
                        final TL_keyboard.KeyboardButtonProto keyboardButtonProto2 = keyboardButtonProto;
                        final zv1 zv1Var2 = zv1Var;
                        final TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        TLObject[] tLObjectArr2 = tLObjectArr;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                        final boolean z9 = z7;
                        jaaVar3.r.remove(str5);
                        list2.remove(str5);
                        if (z8 && tLObject3 == null) {
                            jaaVar3.m0(false, s67Var3, keyboardButtonProto2, null, null, zv1Var2);
                            return;
                        }
                        if (tLObject3 == null) {
                            if (tL_error2 == null || zv1Var2.getParentActivity() == null) {
                                return;
                            }
                            if ("PASSWORD_HASH_INVALID".equals(tL_error2.text)) {
                                if (tL_inputCheckPasswordSRP2 == null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zv1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = nd6.M0(2131752971, null);
                                    alertDialog$Builder.a.U = hm.S2(nd6.a0("BotOwnershipTransferReadyAlertText", null, 2131752968, new Object[0]));
                                    alertDialog$Builder.j(nd6.M0(2131752969, null), new sg(jaaVar3, z9, s67Var3, keyboardButtonProto2, zv1Var2));
                                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                    zv1Var2.showDialog(alertDialog$Builder.a);
                                    return;
                                }
                                return;
                            }
                            if (!"PASSWORD_MISSING".equals(tL_error2.text) && !tL_error2.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error2.text.startsWith("SESSION_TOO_FRESH_")) {
                                if ("SRP_ID_INVALID".equals(tL_error2.text)) {
                                    ConnectionsManager.getInstance(jaaVar3.currentAccount).sendRequest(new TL_account.getPassword(), new RequestDelegate() { // from class: q8a
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject4, TLRPC.TL_error tL_error3) {
                                            hm.c3(new ms6(jaaVar3, tL_error3, tLObject4, twoStepVerificationActivity2, z9, s67Var3, keyboardButtonProto2, zv1Var2));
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
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(zv1Var2.getParentActivity());
                            alertDialog$Builder2.a.S = nd6.M0(2131751230, null);
                            LinearLayout linearLayout = new LinearLayout(zv1Var2.getParentActivity());
                            linearLayout.setPadding(hm.L(24.0f), hm.L(2.0f), hm.L(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(zv1Var2.getParentActivity());
                            int i = brb.j5;
                            asb.X(textView, i, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((nd6.a0 ? 5 : 3) | 48);
                            mk9.r("BotOwnershipTransferAlertText", null, 2131752970, new Object[0], textView);
                            linearLayout.addView(textView, dve.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(zv1Var2.getParentActivity());
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, dve.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(zv1Var2.getParentActivity());
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(nd6.a0 ? hm.L(11.0f) : 0, hm.L(9.0f), nd6.a0 ? 0 : hm.L(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            asb.s(imageView, i, null, mode);
                            TextView textView2 = new TextView(zv1Var2.getParentActivity());
                            asb.X(textView2, i, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((nd6.a0 ? 5 : 3) | 48);
                            textView2.setText(hm.S2(nd6.M0(2131751233, null)));
                            if (nd6.a0) {
                                linearLayout2.addView(textView2, dve.o(-1, -2));
                                linearLayout2.addView(imageView, dve.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, dve.o(-2, -2));
                                linearLayout2.addView(textView2, dve.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(zv1Var2.getParentActivity());
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, dve.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(zv1Var2.getParentActivity());
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(nd6.a0 ? hm.L(11.0f) : 0, hm.L(9.0f), nd6.a0 ? 0 : hm.L(11.0f), 0);
                            asb.s(imageView2, i, null, mode);
                            TextView textView3 = new TextView(zv1Var2.getParentActivity());
                            asb.X(textView3, i, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((nd6.a0 ? 5 : 3) | 48);
                            textView3.setText(hm.S2(nd6.M0(2131751232, null)));
                            if (nd6.a0) {
                                linearLayout3.addView(textView3, dve.o(-1, -2));
                                linearLayout3.addView(imageView2, dve.r(-2, -2, 5));
                            } else {
                                linearLayout3.addView(imageView2, dve.o(-2, -2));
                                linearLayout3.addView(textView3, dve.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error2.text)) {
                                alertDialog$Builder2.j(nd6.M0(2131751224, null), new up1(zv1Var2, (byte) 5));
                                alertDialog$Builder2.g(nd6.M0(2131752538, null), null);
                            } else {
                                TextView textView4 = new TextView(zv1Var2.getParentActivity());
                                asb.X(textView4, i, null);
                                textView4.setTextSize(1, 16.0f);
                                mk9.q(textView4, (nd6.a0 ? 5 : 3) | 48, null, 2131751231);
                                linearLayout.addView(textView4, dve.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(nd6.M0(2131747526, null), null);
                            }
                            zv1Var2.showDialog(alertDialog$Builder2.a);
                            return;
                        }
                        if (twoStepVerificationActivity2 != null) {
                            twoStepVerificationActivity2.t0();
                            twoStepVerificationActivity2.finishFragment();
                        }
                        long Z0 = s67Var3.Z0();
                        long j = s67Var3.k.via_bot_id;
                        if (j != 0) {
                            Z0 = j;
                        }
                        if (Z0 > 0) {
                            TLRPC.User Y1 = jaaVar3.getMessagesController().Y1(Long.valueOf(Z0));
                            if (Y1 != null) {
                                str4 = rw2.m(0, Y1.first_name, Y1.last_name);
                            }
                            str4 = null;
                        } else {
                            TLRPC.Chat N0 = jaaVar3.getMessagesController().N0(Long.valueOf(-Z0));
                            if (N0 != null) {
                                str4 = N0.title;
                            }
                            str4 = null;
                        }
                        if (str4 == null) {
                            str4 = "bot";
                        }
                        TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth = (TL_keyboard.TL_inlineButtonTypeUrlAuth) ekb.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeUrlAuth.class);
                        if (tL_inlineButtonTypeUrlAuth != null) {
                            if (tLObject3 instanceof TLRPC.TL_urlAuthResultRequest) {
                                zs7.b(false, jaaVar3.currentAccount, (TLRPC.TL_messages_requestUrlAuth) tLObjectArr2[0], (TLRPC.TL_urlAuthResultRequest) tLObject3, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                return;
                            } else if (tLObject3 instanceof TLRPC.TL_urlAuthResultAccepted) {
                                zs7.b(false, jaaVar3.currentAccount, (TLRPC.TL_messages_requestUrlAuth) tLObjectArr2[0], (TLRPC.TL_urlAuthResultAccepted) tLObject3, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                return;
                            } else {
                                if (tLObject3 instanceof TLRPC.TL_urlAuthResultDefault) {
                                    jk.n0(zv1Var2, tL_inlineButtonTypeUrlAuth.url, false, true);
                                    return;
                                }
                                return;
                            }
                        }
                        if (ekb.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                            if (tLObject3 instanceof TLRPC.TL_payments_paymentFormStars) {
                                e0b.v(jaaVar3.currentAccount, false).X(s67Var3, ((TLRPC.TL_payments_getPaymentForm) tLObjectArr2[0]).invoice, (TLRPC.TL_payments_paymentFormStars) tLObject3, new p8a(jaaVar3, str5, list2, (byte) 0), new bn0((byte) 27));
                                return;
                            }
                            if (tLObject3 instanceof TLRPC.PaymentForm) {
                                TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject3;
                                jaaVar3.getMessagesController().k4(paymentForm.users, false);
                                zv1Var2.presentFragment(new p(paymentForm, s67Var3, null, zv1Var2));
                                return;
                            } else if (!(tLObject3 instanceof TLRPC.TL_payments_paymentReceiptStars)) {
                                if (tLObject3 instanceof TLRPC.PaymentReceipt) {
                                    zv1Var2.presentFragment(new p((TLRPC.PaymentReceipt) tLObject3));
                                    return;
                                }
                                return;
                            } else {
                                Context context = LaunchActivity.H1;
                                if (context == null) {
                                    context = a.b;
                                }
                                h2b.n1(context, jaaVar3.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject3, null);
                                return;
                            }
                        }
                        TLRPC.TL_messages_botCallbackAnswer tL_messages_botCallbackAnswer = (TLRPC.TL_messages_botCallbackAnswer) tLObject3;
                        TL_keyboard.TL_inlineButtonTypeCallback tL_inlineButtonTypeCallback = (TL_keyboard.TL_inlineButtonTypeCallback) ekb.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeCallback.class);
                        if (!z8 && tL_messages_botCallbackAnswer.cache_time != 0 && (tL_inlineButtonTypeCallback == null || !tL_inlineButtonTypeCallback.requires_password)) {
                            jaaVar3.getMessagesStorage().w1(str5, tL_messages_botCallbackAnswer);
                        }
                        String str6 = tL_messages_botCallbackAnswer.message;
                        if (str6 == null) {
                            if (tL_messages_botCallbackAnswer.url == null || zv1Var2.getParentActivity() == null) {
                                return;
                            }
                            TLRPC.User Y12 = jaaVar3.getMessagesController().Y1(Long.valueOf(Z0));
                            boolean z10 = Y12 != null && Y12.verified;
                            if (!ekb.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                jk.n0(zv1Var2, tL_messages_botCallbackAnswer.url, false, false);
                                return;
                            }
                            TLRPC.MessageMedia messageMedia = s67Var3.k.media;
                            TLRPC.TL_game tL_game = messageMedia instanceof TLRPC.TL_messageMediaGame ? messageMedia.game : null;
                            if (tL_game != null) {
                                zv1Var2.pc(tL_game, s67Var3, tL_messages_botCallbackAnswer.url, !z10 && ow6.v("askgame_", Z0, ye7.t1(jaaVar3.currentAccount).X3, true), Z0);
                                return;
                            }
                            return;
                        }
                        if (tL_messages_botCallbackAnswer.alert) {
                            if (zv1Var2.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(zv1Var2.getParentActivity());
                                alertDialog$Builder3.a.S = str4;
                                alertDialog$Builder3.j(nd6.M0(2131747526, null), null);
                                String str7 = tL_messages_botCallbackAnswer.message;
                                ie ieVar = alertDialog$Builder3.a;
                                ieVar.U = str7;
                                zv1Var2.showDialog(ieVar);
                                return;
                            }
                            return;
                        }
                        if (zv1Var2.c3 == null && zv1Var2.b1 != null && zv1Var2.getParentActivity() != null) {
                            FrameLayout frameLayout = new FrameLayout(zv1Var2.getParentActivity());
                            zv1Var2.c3 = frameLayout;
                            zv1Var2.b1.addView(frameLayout, dve.o(-1, 48));
                            zv1Var2.b1.i(11, zv1Var2.c3);
                            zv1Var2.b1.h(zv1Var2.c3);
                            TextView textView5 = new TextView(zv1Var2.getParentActivity());
                            zv1Var2.e3 = textView5;
                            textView5.setTextSize(1, 14.0f);
                            asb.X(zv1Var2.e3, brb.We, zv1Var2.getResourceProvider());
                            zv1Var2.e3.setTypeface(hm.o());
                            zv1Var2.e3.setSingleLine(true);
                            TextView textView6 = zv1Var2.e3;
                            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                            textView6.setEllipsize(truncateAt);
                            zv1Var2.e3.setMaxLines(1);
                            zv1Var2.c3.addView(zv1Var2.e3, dve.d(-2, -2.0f, 51, 8.0f, 5.0f, 8.0f, 0.0f));
                            TextView textView7 = new TextView(zv1Var2.getParentActivity());
                            zv1Var2.f3 = textView7;
                            textView7.setTextSize(1, 14.0f);
                            asb.X(zv1Var2.f3, brb.Xe, zv1Var2.getResourceProvider());
                            zv1Var2.f3.setSingleLine(true);
                            zv1Var2.f3.setEllipsize(truncateAt);
                            zv1Var2.f3.setMaxLines(1);
                            zv1Var2.c3.addView(zv1Var2.f3, dve.d(-2, -2.0f, 51, 8.0f, 23.0f, 8.0f, 0.0f));
                        }
                        FrameLayout frameLayout2 = zv1Var2.c3;
                        if (frameLayout2 == null || (v02Var = zv1Var2.b1) == null) {
                            return;
                        }
                        v02Var.j(frameLayout2, true, true);
                        zv1Var2.e3.setText(str4);
                        zv1Var2.f3.setText(uw3.m(str6.replace('\n', ' '), zv1Var2.f3.getPaint().getFontMetricsInt(), false, null, 0));
                        vs1 vs1Var = zv1Var2.d3;
                        if (vs1Var != null) {
                            hm.r(vs1Var);
                        }
                        vs1 vs1Var2 = new vs1(zv1Var2, (byte) 1);
                        zv1Var2.d3 = vs1Var2;
                        hm.d3(vs1Var2, 3000L);
                    }
                });
                break;
        }
    }

    public /* synthetic */ d9a(jaa jaaVar, TLObject tLObject, s67 s67Var, String str, v9a v9aVar, boolean z, v9a v9aVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = jaaVar;
        this.c = tLObject;
        this.d = s67Var;
        this.e = str;
        this.f = v9aVar;
        this.g = z;
        this.h = v9aVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }

    public /* synthetic */ d9a(jaa jaaVar, TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer, TLObject tLObject, s67 s67Var, String str, v9a v9aVar, boolean z, v9a v9aVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = jaaVar;
        this.l = tL_messages_addPollAnswer;
        this.c = tLObject;
        this.d = s67Var;
        this.e = str;
        this.f = v9aVar;
        this.g = z;
        this.h = v9aVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }
}
