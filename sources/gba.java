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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class gba implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ nca b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ a87 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ Object l;

    public /* synthetic */ gba(nca ncaVar, String str, List list, boolean z, a87 a87Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, ov1 ov1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, boolean z2) {
        this.b = ncaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = a87Var;
        this.c = keyboardButtonProto;
        this.f = ov1Var;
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
                gl.d3(new oba(this.b, tLObject, (TLRPC.TL_messages_addPollAnswer) obj5, (TLObject) obj4, this.d, this.e, (yba) obj3, this.g, (yba) obj2, this.i, (HashMap) obj, this.k));
                break;
            case 1:
                final TLObject tLObject2 = (TLObject) obj4;
                final yba ybaVar = (yba) obj3;
                final yba ybaVar2 = (yba) obj2;
                final HashMap hashMap = (HashMap) obj;
                TLRPC.Message message = (TLRPC.Message) obj5;
                final nca ncaVar = this.b;
                final a87 a87Var = this.d;
                final String str = this.e;
                final boolean z3 = this.g;
                final Object obj6 = this.i;
                boolean z4 = this.k;
                if (tL_error != null && ((((z2 = tLObject2 instanceof TLRPC.TL_messages_sendMedia)) || (tLObject2 instanceof TL_ephemeral.TL_sendMessage) || (tLObject2 instanceof TLRPC.TL_messages_editMessage) || (tLObject2 instanceof TLRPC.TL_messages_addPollAnswer)) && ve4.r(tL_error.text))) {
                    String str2 = tL_error.text;
                    if (str2 == null || !ve4.r(str2) || !str2.endsWith("COVER_EXPIRED")) {
                        z = z4;
                        if (obj6 == null) {
                            if (ybaVar2 != null) {
                                gl.d3(new ge7((Object) ncaVar, (Object) message, z, (Object) tLObject2, (Object) ybaVar2, (byte) 19));
                                break;
                            }
                            if (tL_error != null && (tLObject2 instanceof TLRPC.TL_messages_sendMedia)) {
                                tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject2;
                                if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaStakeDice) {
                                    if ("GAME_HASH_INVALID".equalsIgnoreCase(tL_error.text)) {
                                        final boolean z5 = z;
                                        ncaVar.getConnectionsManager().sendRequestTyped(new TLRPC.TL_messages_getEmojiGameInfo(), new hc((byte) 0), new lhc() { // from class: pba
                                            @Override // lhc
                                            public final void a(Object obj7, Object obj8) {
                                                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj7;
                                                if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                                                    String str3 = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).game_hash;
                                                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLObject2;
                                                    TLRPC.InputMedia inputMedia = tL_messages_sendMedia2.media;
                                                    if (inputMedia instanceof TLRPC.TL_inputMediaStakeDice) {
                                                        ((TLRPC.TL_inputMediaStakeDice) inputMedia).game_hash = str3;
                                                    }
                                                    nca.this.N(tL_messages_sendMedia2, a87Var, str, ybaVar, z3, ybaVar2, obj6, hashMap, z5);
                                                }
                                            }
                                        });
                                        break;
                                    } else if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                                        TLRPC.TL_inputMediaStakeDice tL_inputMediaStakeDice = (TLRPC.TL_inputMediaStakeDice) tL_messages_sendMedia.media;
                                        e S = LaunchActivity.S();
                                        if (S != null) {
                                            gl.d3(new oba(ncaVar, S, tL_inputMediaStakeDice, tLObject2, a87Var, str, ybaVar, z3, ybaVar2, obj6, hashMap, z));
                                            break;
                                        } else {
                                            tLObject2 = tLObject2;
                                        }
                                    }
                                }
                            }
                            if (!(tLObject2 instanceof TLRPC.TL_messages_addPollAnswer)) {
                                if (!(tLObject2 instanceof TLRPC.TL_messages_editMessage)) {
                                    gl.d3(new qba(ncaVar, z, tL_error, message, tLObject, a87Var, hashMap, str, tLObject2));
                                    break;
                                } else {
                                    gl.d3(new qba(ncaVar, tL_error, message, tLObject, a87Var, str, hashMap, z, tLObject2));
                                    break;
                                }
                            } else {
                                gl.d3(new yaa(ncaVar, tL_error, message, tLObject, a87Var, str, hashMap, z, tLObject2));
                                break;
                            }
                        } else {
                            ncaVar.getFileRefController().u(new Object[]{tLObject2, a87Var, str, ybaVar, Boolean.valueOf(z3), ybaVar2, Boolean.valueOf(z)}, obj6);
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
                            ncaVar.N(tLObject2, a87Var, str, ybaVar, z3, ybaVar2, obj6, hashMap, z4);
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
                            ncaVar.N(tLObject2, a87Var, str, ybaVar, z3, ybaVar2, obj6, hashMap, z4);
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
                            ncaVar.N(tLObject2, a87Var, str, ybaVar, z3, ybaVar2, obj6, hashMap, z4);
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
                            ncaVar.N(tLObject2, a87Var, str, ybaVar, z3, ybaVar2, obj6, hashMap, z4);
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
                final ov1 ov1Var = (ov1) obj3;
                final TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                final TLObject[] tLObjectArr = (TLObject[]) this.i;
                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj;
                final nca ncaVar2 = this.b;
                final String str3 = this.e;
                final boolean z6 = this.g;
                final a87 a87Var2 = this.d;
                final boolean z7 = this.k;
                gl.d3(new Runnable() { // from class: aaa
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str4;
                        k02 k02Var;
                        final nca ncaVar3 = nca.this;
                        String str5 = str3;
                        List list2 = list;
                        boolean z8 = z6;
                        TLObject tLObject3 = tLObject;
                        final a87 a87Var3 = a87Var2;
                        final TL_keyboard.KeyboardButtonProto keyboardButtonProto2 = keyboardButtonProto;
                        final ov1 ov1Var2 = ov1Var;
                        final TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        TLObject[] tLObjectArr2 = tLObjectArr;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                        final boolean z9 = z7;
                        ncaVar3.r.remove(str5);
                        list2.remove(str5);
                        if (z8 && tLObject3 == null) {
                            ncaVar3.m0(false, a87Var3, keyboardButtonProto2, null, null, ov1Var2);
                            return;
                        }
                        if (tLObject3 == null) {
                            if (tL_error2 == null || ov1Var2.getParentActivity() == null) {
                                return;
                            }
                            if ("PASSWORD_HASH_INVALID".equals(tL_error2.text)) {
                                if (tL_inputCheckPasswordSRP2 == null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ov1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = ve6.M0(2131752995, null);
                                    alertDialog$Builder.a.U = gl.T2(ve6.a0("BotOwnershipTransferReadyAlertText", null, 2131752992, new Object[0]));
                                    alertDialog$Builder.j(ve6.M0(2131752993, null), new rf(ncaVar3, z9, a87Var3, keyboardButtonProto2, ov1Var2));
                                    alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                                    ov1Var2.showDialog(alertDialog$Builder.a);
                                    return;
                                }
                                return;
                            }
                            if (!"PASSWORD_MISSING".equals(tL_error2.text) && !tL_error2.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error2.text.startsWith("SESSION_TOO_FRESH_")) {
                                if ("SRP_ID_INVALID".equals(tL_error2.text)) {
                                    ConnectionsManager.getInstance(ncaVar3.currentAccount).sendRequest(new TL_account.getPassword(), new RequestDelegate() { // from class: taa
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject4, TLRPC.TL_error tL_error3) {
                                            gl.d3(new st6(ncaVar3, tL_error3, tLObject4, twoStepVerificationActivity2, z9, a87Var3, keyboardButtonProto2, ov1Var2));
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
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ov1Var2.getParentActivity());
                            alertDialog$Builder2.a.S = ve6.M0(2131751254, null);
                            LinearLayout linearLayout = new LinearLayout(ov1Var2.getParentActivity());
                            linearLayout.setPadding(gl.M(24.0f), gl.M(2.0f), gl.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(ov1Var2.getParentActivity());
                            int i = ctb.j5;
                            aub.X(textView, i, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((ve6.a0 ? 5 : 3) | 48);
                            mm9.q("BotOwnershipTransferAlertText", null, 2131752994, new Object[0], textView);
                            linearLayout.addView(textView, uxe.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(ov1Var2.getParentActivity());
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, uxe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(ov1Var2.getParentActivity());
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(ve6.a0 ? gl.M(11.0f) : 0, gl.M(9.0f), ve6.a0 ? 0 : gl.M(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            aub.s(imageView, i, null, mode);
                            TextView textView2 = new TextView(ov1Var2.getParentActivity());
                            aub.X(textView2, i, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((ve6.a0 ? 5 : 3) | 48);
                            textView2.setText(gl.T2(ve6.M0(2131751257, null)));
                            if (ve6.a0) {
                                linearLayout2.addView(textView2, uxe.o(-1, -2));
                                linearLayout2.addView(imageView, uxe.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, uxe.o(-2, -2));
                                linearLayout2.addView(textView2, uxe.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(ov1Var2.getParentActivity());
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, uxe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(ov1Var2.getParentActivity());
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(ve6.a0 ? gl.M(11.0f) : 0, gl.M(9.0f), ve6.a0 ? 0 : gl.M(11.0f), 0);
                            aub.s(imageView2, i, null, mode);
                            TextView textView3 = new TextView(ov1Var2.getParentActivity());
                            aub.X(textView3, i, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((ve6.a0 ? 5 : 3) | 48);
                            textView3.setText(gl.T2(ve6.M0(2131751256, null)));
                            if (ve6.a0) {
                                linearLayout3.addView(textView3, uxe.o(-1, -2));
                                linearLayout3.addView(imageView2, uxe.r(-2, -2, 5));
                            } else {
                                linearLayout3.addView(imageView2, uxe.o(-2, -2));
                                linearLayout3.addView(textView3, uxe.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error2.text)) {
                                alertDialog$Builder2.j(ve6.M0(2131751248, null), new ip1(ov1Var2, (byte) 5));
                                alertDialog$Builder2.g(ve6.M0(2131752562, null), null);
                            } else {
                                TextView textView4 = new TextView(ov1Var2.getParentActivity());
                                aub.X(textView4, i, null);
                                textView4.setTextSize(1, 16.0f);
                                mm9.p(textView4, (ve6.a0 ? 5 : 3) | 48, null, 2131751255);
                                linearLayout.addView(textView4, uxe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(ve6.M0(2131747550, null), null);
                            }
                            ov1Var2.showDialog(alertDialog$Builder2.a);
                            return;
                        }
                        if (twoStepVerificationActivity2 != null) {
                            twoStepVerificationActivity2.s0();
                            twoStepVerificationActivity2.finishFragment();
                        }
                        long Z0 = a87Var3.Z0();
                        long j = a87Var3.k.via_bot_id;
                        if (j != 0) {
                            Z0 = j;
                        }
                        if (Z0 > 0) {
                            TLRPC.User X1 = ncaVar3.getMessagesController().X1(Long.valueOf(Z0));
                            if (X1 != null) {
                                str4 = pw2.m(0, X1.first_name, X1.last_name);
                            }
                            str4 = null;
                        } else {
                            TLRPC.Chat M0 = ncaVar3.getMessagesController().M0(Long.valueOf(-Z0));
                            if (M0 != null) {
                                str4 = M0.title;
                            }
                            str4 = null;
                        }
                        if (str4 == null) {
                            str4 = "bot";
                        }
                        TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth = (TL_keyboard.TL_inlineButtonTypeUrlAuth) gmb.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeUrlAuth.class);
                        if (tL_inlineButtonTypeUrlAuth != null) {
                            if (tLObject3 instanceof TLRPC.TL_urlAuthResultRequest) {
                                bv7.b(false, ncaVar3.currentAccount, (TLRPC.TL_messages_requestUrlAuth) tLObjectArr2[0], (TLRPC.TL_urlAuthResultRequest) tLObject3, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                return;
                            } else if (tLObject3 instanceof TLRPC.TL_urlAuthResultAccepted) {
                                bv7.b(false, ncaVar3.currentAccount, (TLRPC.TL_messages_requestUrlAuth) tLObjectArr2[0], (TLRPC.TL_urlAuthResultAccepted) tLObject3, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                return;
                            } else {
                                if (tLObject3 instanceof TLRPC.TL_urlAuthResultDefault) {
                                    ij.n0(ov1Var2, tL_inlineButtonTypeUrlAuth.url, false, true);
                                    return;
                                }
                                return;
                            }
                        }
                        if (gmb.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                            if (tLObject3 instanceof TLRPC.TL_payments_paymentFormStars) {
                                i2b.v(ncaVar3.currentAccount, false).X(a87Var3, ((TLRPC.TL_payments_getPaymentForm) tLObjectArr2[0]).invoice, (TLRPC.TL_payments_paymentFormStars) tLObject3, new saa(ncaVar3, str5, list2, (byte) 0), new mm0((byte) 27));
                                return;
                            }
                            if (tLObject3 instanceof TLRPC.PaymentForm) {
                                TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject3;
                                ncaVar3.getMessagesController().j4(paymentForm.users, false);
                                ov1Var2.presentFragment(new p(paymentForm, a87Var3, null, ov1Var2));
                                return;
                            } else if (!(tLObject3 instanceof TLRPC.TL_payments_paymentReceiptStars)) {
                                if (tLObject3 instanceof TLRPC.PaymentReceipt) {
                                    ov1Var2.presentFragment(new p((TLRPC.PaymentReceipt) tLObject3));
                                    return;
                                }
                                return;
                            } else {
                                Context context = LaunchActivity.H1;
                                if (context == null) {
                                    context = a.b;
                                }
                                l4b.m1(context, ncaVar3.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject3, null);
                                return;
                            }
                        }
                        TLRPC.TL_messages_botCallbackAnswer tL_messages_botCallbackAnswer = (TLRPC.TL_messages_botCallbackAnswer) tLObject3;
                        TL_keyboard.TL_inlineButtonTypeCallback tL_inlineButtonTypeCallback = (TL_keyboard.TL_inlineButtonTypeCallback) gmb.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeCallback.class);
                        if (!z8 && tL_messages_botCallbackAnswer.cache_time != 0 && (tL_inlineButtonTypeCallback == null || !tL_inlineButtonTypeCallback.requires_password)) {
                            ncaVar3.getMessagesStorage().w1(str5, tL_messages_botCallbackAnswer);
                        }
                        String str6 = tL_messages_botCallbackAnswer.message;
                        if (str6 == null) {
                            if (tL_messages_botCallbackAnswer.url == null || ov1Var2.getParentActivity() == null) {
                                return;
                            }
                            TLRPC.User X12 = ncaVar3.getMessagesController().X1(Long.valueOf(Z0));
                            boolean z10 = X12 != null && X12.verified;
                            if (!gmb.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                ij.n0(ov1Var2, tL_messages_botCallbackAnswer.url, false, false);
                                return;
                            }
                            TLRPC.MessageMedia messageMedia = a87Var3.k.media;
                            TLRPC.TL_game tL_game = messageMedia instanceof TLRPC.TL_messageMediaGame ? messageMedia.game : null;
                            if (tL_game != null) {
                                ov1Var2.mc(tL_game, a87Var3, tL_messages_botCallbackAnswer.url, !z10 && sw6.w("askgame_", Z0, fg7.s1(ncaVar3.currentAccount).X3, true), Z0);
                                return;
                            }
                            return;
                        }
                        if (tL_messages_botCallbackAnswer.alert) {
                            if (ov1Var2.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(ov1Var2.getParentActivity());
                                alertDialog$Builder3.a.S = str4;
                                alertDialog$Builder3.j(ve6.M0(2131747550, null), null);
                                String str7 = tL_messages_botCallbackAnswer.message;
                                hd hdVar = alertDialog$Builder3.a;
                                hdVar.U = str7;
                                ov1Var2.showDialog(hdVar);
                                return;
                            }
                            return;
                        }
                        if (ov1Var2.c3 == null && ov1Var2.b1 != null && ov1Var2.getParentActivity() != null) {
                            FrameLayout frameLayout = new FrameLayout(ov1Var2.getParentActivity());
                            ov1Var2.c3 = frameLayout;
                            ov1Var2.b1.addView(frameLayout, uxe.o(-1, 48));
                            ov1Var2.b1.i(11, ov1Var2.c3);
                            ov1Var2.b1.h(ov1Var2.c3);
                            TextView textView5 = new TextView(ov1Var2.getParentActivity());
                            ov1Var2.e3 = textView5;
                            textView5.setTextSize(1, 14.0f);
                            aub.X(ov1Var2.e3, ctb.We, ov1Var2.getResourceProvider());
                            ov1Var2.e3.setTypeface(gl.o());
                            ov1Var2.e3.setSingleLine(true);
                            TextView textView6 = ov1Var2.e3;
                            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                            textView6.setEllipsize(truncateAt);
                            ov1Var2.e3.setMaxLines(1);
                            ov1Var2.c3.addView(ov1Var2.e3, uxe.d(-2, -2.0f, 51, 8.0f, 5.0f, 8.0f, 0.0f));
                            TextView textView7 = new TextView(ov1Var2.getParentActivity());
                            ov1Var2.f3 = textView7;
                            textView7.setTextSize(1, 14.0f);
                            aub.X(ov1Var2.f3, ctb.Xe, ov1Var2.getResourceProvider());
                            ov1Var2.f3.setSingleLine(true);
                            ov1Var2.f3.setEllipsize(truncateAt);
                            ov1Var2.f3.setMaxLines(1);
                            ov1Var2.c3.addView(ov1Var2.f3, uxe.d(-2, -2.0f, 51, 8.0f, 23.0f, 8.0f, 0.0f));
                        }
                        FrameLayout frameLayout2 = ov1Var2.c3;
                        if (frameLayout2 == null || (k02Var = ov1Var2.b1) == null) {
                            return;
                        }
                        k02Var.j(frameLayout2, true, true);
                        ov1Var2.e3.setText(str4);
                        ov1Var2.f3.setText(zw3.m(str6.replace('\n', ' '), ov1Var2.f3.getPaint().getFontMetricsInt(), false, null, 0));
                        is1 is1Var = ov1Var2.d3;
                        if (is1Var != null) {
                            gl.r(is1Var);
                        }
                        is1 is1Var2 = new is1(ov1Var2, (byte) 1);
                        ov1Var2.d3 = is1Var2;
                        gl.e3(is1Var2, 3000L);
                    }
                });
                break;
        }
    }

    public /* synthetic */ gba(nca ncaVar, TLObject tLObject, a87 a87Var, String str, yba ybaVar, boolean z, yba ybaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = ncaVar;
        this.c = tLObject;
        this.d = a87Var;
        this.e = str;
        this.f = ybaVar;
        this.g = z;
        this.h = ybaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }

    public /* synthetic */ gba(nca ncaVar, TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer, TLObject tLObject, a87 a87Var, String str, yba ybaVar, boolean z, yba ybaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = ncaVar;
        this.l = tL_messages_addPollAnswer;
        this.c = tLObject;
        this.d = a87Var;
        this.e = str;
        this.f = ybaVar;
        this.g = z;
        this.h = ybaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }
}
