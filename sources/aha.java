// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_ephemeral_sendMessage;
import org.telegram.tlgen.TLMethod_messages_addPollAnswer;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_messages_getEmojiGameInfo;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
import org.telegram.tlgen.TLMethod_payments_getPaymentForm;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class aha implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ pia b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ fc7 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ Object l;

    public /* synthetic */ aha(pia piaVar, String str, List list, boolean z, fc7 fc7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, zv1 zv1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, boolean z2) {
        this.b = piaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = fc7Var;
        this.c = keyboardButtonProto;
        this.f = zv1Var;
        this.h = twoStepVerificationActivity;
        this.i = tLObjectArr;
        this.j = tL_inputCheckPasswordSRP;
        this.k = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0238  */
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
                final TLMethod_messages_addPollAnswer tLMethod_messages_addPollAnswer = (TLMethod_messages_addPollAnswer) obj5;
                final TLMethod tLMethod = (TLMethod) obj4;
                final bia biaVar = (bia) obj3;
                final bia biaVar2 = (bia) obj2;
                final HashMap hashMap = (HashMap) obj;
                final byte b2 = 0;
                final pia piaVar = this.b;
                final fc7 fc7Var = this.d;
                final String str = this.e;
                final boolean z3 = this.g;
                final Object obj6 = this.i;
                final boolean z4 = this.k;
                bm.g3(new Runnable() { // from class: pha
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLMethod_messages_addPollAnswer;
                        Object obj7 = tLObject;
                        switch (b3) {
                            case 0:
                                TLObject tLObject3 = (TLObject) obj7;
                                TLMethod_messages_addPollAnswer tLMethod_messages_addPollAnswer2 = (TLMethod_messages_addPollAnswer) tLObject2;
                                boolean z5 = tLObject3 instanceof TLRPC.TL_messageMediaDocument;
                                pia piaVar2 = piaVar;
                                TLMethod tLMethod2 = tLMethod;
                                fc7 fc7Var2 = fc7Var;
                                String str2 = str;
                                bia biaVar3 = biaVar;
                                boolean z6 = z3;
                                bia biaVar4 = biaVar2;
                                Object obj8 = obj6;
                                HashMap hashMap2 = hashMap;
                                boolean z7 = z4;
                                if (!z5) {
                                    if (!(tLObject3 instanceof TLRPC.TL_messageMediaPhoto)) {
                                        if (biaVar4 != null) {
                                            biaVar4.c();
                                            break;
                                        }
                                    } else {
                                        TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) tLObject3).photo;
                                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                        tL_inputPhoto.id = photo.id;
                                        tL_inputPhoto.access_hash = photo.access_hash;
                                        tL_inputPhoto.file_reference = photo.file_reference;
                                        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
                                        tL_inputMediaPhoto.id = tL_inputPhoto;
                                        tLMethod_messages_addPollAnswer2.answer.input_media = tL_inputMediaPhoto;
                                        piaVar2.N(tLMethod2, fc7Var2, str2, biaVar3, z6, biaVar4, obj8, hashMap2, z7);
                                        break;
                                    }
                                } else {
                                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                                    tL_inputDocument.id = document.id;
                                    tL_inputDocument.access_hash = document.access_hash;
                                    tL_inputDocument.file_reference = document.file_reference;
                                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                                    tL_inputMediaDocument.id = tL_inputDocument;
                                    tLMethod_messages_addPollAnswer2.answer.input_media = tL_inputMediaDocument;
                                    piaVar2.N(tLMethod2, fc7Var2, str2, biaVar3, z6, biaVar4, obj8, hashMap2, z7);
                                    break;
                                }
                                break;
                            default:
                                e eVar = (e) obj7;
                                Context context = eVar.getContext();
                                k0c resourceProvider = eVar.getResourceProvider();
                                ik j = ik.j(((TLRPC.TL_inputMediaStakeDice) tLObject2).ton_amount, jk.b);
                                pia piaVar3 = piaVar;
                                TLMethod tLMethod3 = tLMethod;
                                fc7 fc7Var3 = fc7Var;
                                new gub(context, resourceProvider, j, new fga(piaVar3, tLMethod3, fc7Var3, str, biaVar, z3, biaVar2, obj6, hashMap, z4, (byte) 0)).show();
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(fc7Var3);
                                piaVar3.g(arrayList);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final TLMethod tLMethod2 = (TLMethod) obj4;
                final bia biaVar3 = (bia) obj3;
                final bia biaVar4 = (bia) obj2;
                final HashMap hashMap2 = (HashMap) obj;
                TLRPC.Message message = (TLRPC.Message) obj5;
                final pia piaVar2 = this.b;
                final fc7 fc7Var2 = this.d;
                final String str2 = this.e;
                final boolean z5 = this.g;
                final Object obj7 = this.i;
                boolean z6 = this.k;
                if (tL_error != null && ((((z2 = tLMethod2 instanceof TLRPC.TL_messages_sendMedia)) || (tLMethod2 instanceof TLMethod_ephemeral_sendMessage) || (tLMethod2 instanceof TLMethod_messages_editMessage) || (tLMethod2 instanceof TLMethod_messages_addPollAnswer)) && vg4.r(tL_error.text))) {
                    String str3 = tL_error.text;
                    if (str3 == null || !vg4.r(str3) || !str3.endsWith("COVER_EXPIRED")) {
                        z = z6;
                        if (obj7 == null) {
                            if (biaVar4 != null) {
                                bm.g3(new oi7((Object) piaVar2, (Object) message, z, (Object) tLMethod2, (Object) biaVar4, (byte) 19));
                                break;
                            }
                            if (tL_error != null && (tLMethod2 instanceof TLRPC.TL_messages_sendMedia)) {
                                tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod2;
                                if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaStakeDice) {
                                    if ("GAME_HASH_INVALID".equalsIgnoreCase(tL_error.text)) {
                                        final boolean z7 = z;
                                        piaVar2.getConnectionsManager().sendRequestTyped(new TLMethod_messages_getEmojiGameInfo(), new tc((byte) 0), new vpc() { // from class: rha
                                            @Override // vpc
                                            public final void a(Object obj8, Object obj9) {
                                                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj8;
                                                if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                                                    String str4 = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).game_hash;
                                                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod2;
                                                    TLRPC.InputMedia inputMedia = tL_messages_sendMedia2.media;
                                                    if (inputMedia instanceof TLRPC.TL_inputMediaStakeDice) {
                                                        ((TLRPC.TL_inputMediaStakeDice) inputMedia).game_hash = str4;
                                                    }
                                                    pia.this.N(tL_messages_sendMedia2, fc7Var2, str2, biaVar3, z5, biaVar4, obj7, hashMap2, z7);
                                                }
                                            }
                                        });
                                        break;
                                    } else if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                                        final TLRPC.TL_inputMediaStakeDice tL_inputMediaStakeDice = (TLRPC.TL_inputMediaStakeDice) tL_messages_sendMedia.media;
                                        final e T = LaunchActivity.T();
                                        if (T != null) {
                                            final byte b3 = 1;
                                            final boolean z8 = z;
                                            bm.g3(new Runnable() { // from class: pha
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b32 = b3;
                                                    TLObject tLObject2 = tL_inputMediaStakeDice;
                                                    Object obj72 = T;
                                                    switch (b32) {
                                                        case 0:
                                                            TLObject tLObject3 = (TLObject) obj72;
                                                            TLMethod_messages_addPollAnswer tLMethod_messages_addPollAnswer2 = (TLMethod_messages_addPollAnswer) tLObject2;
                                                            boolean z52 = tLObject3 instanceof TLRPC.TL_messageMediaDocument;
                                                            pia piaVar22 = piaVar2;
                                                            TLMethod tLMethod22 = tLMethod2;
                                                            fc7 fc7Var22 = fc7Var2;
                                                            String str22 = str2;
                                                            bia biaVar32 = biaVar3;
                                                            boolean z62 = z5;
                                                            bia biaVar42 = biaVar4;
                                                            Object obj8 = obj7;
                                                            HashMap hashMap22 = hashMap2;
                                                            boolean z72 = z8;
                                                            if (!z52) {
                                                                if (!(tLObject3 instanceof TLRPC.TL_messageMediaPhoto)) {
                                                                    if (biaVar42 != null) {
                                                                        biaVar42.c();
                                                                        break;
                                                                    }
                                                                } else {
                                                                    TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) tLObject3).photo;
                                                                    TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                                                    tL_inputPhoto.id = photo.id;
                                                                    tL_inputPhoto.access_hash = photo.access_hash;
                                                                    tL_inputPhoto.file_reference = photo.file_reference;
                                                                    TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
                                                                    tL_inputMediaPhoto.id = tL_inputPhoto;
                                                                    tLMethod_messages_addPollAnswer2.answer.input_media = tL_inputMediaPhoto;
                                                                    piaVar22.N(tLMethod22, fc7Var22, str22, biaVar32, z62, biaVar42, obj8, hashMap22, z72);
                                                                    break;
                                                                }
                                                            } else {
                                                                TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                                                                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                                                                tL_inputDocument.id = document.id;
                                                                tL_inputDocument.access_hash = document.access_hash;
                                                                tL_inputDocument.file_reference = document.file_reference;
                                                                TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                                                                tL_inputMediaDocument.id = tL_inputDocument;
                                                                tLMethod_messages_addPollAnswer2.answer.input_media = tL_inputMediaDocument;
                                                                piaVar22.N(tLMethod22, fc7Var22, str22, biaVar32, z62, biaVar42, obj8, hashMap22, z72);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e eVar = (e) obj72;
                                                            Context context = eVar.getContext();
                                                            k0c resourceProvider = eVar.getResourceProvider();
                                                            ik j = ik.j(((TLRPC.TL_inputMediaStakeDice) tLObject2).ton_amount, jk.b);
                                                            pia piaVar3 = piaVar2;
                                                            TLMethod tLMethod3 = tLMethod2;
                                                            fc7 fc7Var3 = fc7Var2;
                                                            new gub(context, resourceProvider, j, new fga(piaVar3, tLMethod3, fc7Var3, str2, biaVar3, z5, biaVar4, obj7, hashMap2, z8, (byte) 0)).show();
                                                            ArrayList arrayList = new ArrayList();
                                                            arrayList.add(fc7Var3);
                                                            piaVar3.g(arrayList);
                                                            break;
                                                    }
                                                }
                                            });
                                            break;
                                        } else {
                                            tLMethod2 = tLMethod2;
                                        }
                                    }
                                }
                            }
                            if (!(tLMethod2 instanceof TLMethod_messages_addPollAnswer)) {
                                if (!(tLMethod2 instanceof TLMethod_messages_editMessage)) {
                                    bm.g3(new sha(piaVar2, z, tL_error, message, tLObject, fc7Var2, hashMap2, str2, tLMethod2));
                                    break;
                                } else {
                                    bm.g3(new sha(piaVar2, tL_error, message, tLObject, fc7Var2, str2, hashMap2, z, tLMethod2));
                                    break;
                                }
                            } else {
                                bm.g3(new zga(piaVar2, tL_error, message, tLObject, fc7Var2, str2, hashMap2, z, tLMethod2));
                                break;
                            }
                        } else {
                            piaVar2.getFileRefController().u(new Object[]{tLMethod2, fc7Var2, str2, biaVar3, Boolean.valueOf(z5), biaVar4, Boolean.valueOf(z)}, obj7);
                            break;
                        }
                    } else {
                        if (z2) {
                            TLRPC.InputMedia inputMedia = ((TLRPC.TL_messages_sendMedia) tLMethod2).media;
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
                            piaVar2.N(tLMethod2, fc7Var2, str2, biaVar3, z5, biaVar4, obj7, hashMap2, z6);
                            break;
                        } else if (tLMethod2 instanceof TLMethod_ephemeral_sendMessage) {
                            TLRPC.InputMedia inputMedia2 = ((TLMethod_ephemeral_sendMessage) tLMethod2).media;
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
                            piaVar2.N(tLMethod2, fc7Var2, str2, biaVar3, z5, biaVar4, obj7, hashMap2, z6);
                        } else if (tLMethod2 instanceof TLMethod_messages_editMessage) {
                            TLRPC.InputMedia inputMedia3 = ((TLMethod_messages_editMessage) tLMethod2).media;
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
                            piaVar2.N(tLMethod2, fc7Var2, str2, biaVar3, z5, biaVar4, obj7, hashMap2, z6);
                        } else if (tLMethod2 instanceof TLMethod_messages_addPollAnswer) {
                            TLRPC.InputMedia inputMedia4 = ((TLMethod_messages_addPollAnswer) tLMethod2).answer.input_media;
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
                            piaVar2.N(tLMethod2, fc7Var2, str2, biaVar3, z5, biaVar4, obj7, hashMap2, z6);
                        }
                        if (tL_error != null) {
                            tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod2;
                            if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaStakeDice) {
                            }
                        }
                        if (!(tLMethod2 instanceof TLMethod_messages_addPollAnswer)) {
                        }
                    }
                }
                z = z6;
                if (tL_error != null) {
                }
                if (!(tLMethod2 instanceof TLMethod_messages_addPollAnswer)) {
                }
                break;
            default:
                final List list = (List) obj5;
                final TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) obj4;
                final zv1 zv1Var = (zv1) obj3;
                final TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                final TLObject[] tLObjectArr = (TLObject[]) this.i;
                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj;
                final pia piaVar3 = this.b;
                final String str4 = this.e;
                final boolean z9 = this.g;
                final fc7 fc7Var3 = this.d;
                final boolean z10 = this.k;
                bm.g3(new Runnable() { // from class: cga
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str5;
                        w02 w02Var;
                        final pia piaVar4 = pia.this;
                        String str6 = str4;
                        List list2 = list;
                        boolean z11 = z9;
                        TLObject tLObject2 = tLObject;
                        final fc7 fc7Var4 = fc7Var3;
                        final TL_keyboard.KeyboardButtonProto keyboardButtonProto2 = keyboardButtonProto;
                        final zv1 zv1Var2 = zv1Var;
                        final TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        TLObject[] tLObjectArr2 = tLObjectArr;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                        final boolean z12 = z10;
                        piaVar4.r.remove(str6);
                        list2.remove(str6);
                        if (z11 && tLObject2 == null) {
                            piaVar4.m0(false, fc7Var4, keyboardButtonProto2, null, null, zv1Var2);
                            return;
                        }
                        if (tLObject2 == null) {
                            if (tL_error2 == null || zv1Var2.getParentActivity() == null) {
                                return;
                            }
                            if ("PASSWORD_HASH_INVALID".equals(tL_error2.text)) {
                                if (tL_inputCheckPasswordSRP2 == null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zv1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = wi6.M0(2131752997, null);
                                    alertDialog$Builder.a.U = bm.W2(wi6.a0("BotOwnershipTransferReadyAlertText", null, 2131752994, new Object[0]));
                                    alertDialog$Builder.j(wi6.M0(2131752995, null), new mg(piaVar4, z12, fc7Var4, keyboardButtonProto2, zv1Var2));
                                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                    zv1Var2.showDialog(alertDialog$Builder.a);
                                    return;
                                }
                                return;
                            }
                            if (!"PASSWORD_MISSING".equals(tL_error2.text) && !tL_error2.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error2.text.startsWith("SESSION_TOO_FRESH_")) {
                                if ("SRP_ID_INVALID".equals(tL_error2.text)) {
                                    ConnectionsManager.getInstance(piaVar4.currentAccount).sendRequest(new TLMethod_account_getPassword(), new RequestDelegate() { // from class: vga
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject3, TLRPC.TL_error tL_error3) {
                                            bm.g3(new vx6(piaVar4, tL_error3, tLObject3, twoStepVerificationActivity2, z12, fc7Var4, keyboardButtonProto2, zv1Var2));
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
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(zv1Var2.getParentActivity());
                            alertDialog$Builder2.a.S = wi6.M0(2131751253, null);
                            LinearLayout linearLayout = new LinearLayout(zv1Var2.getParentActivity());
                            linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(zv1Var2.getParentActivity());
                            int i = p0c.d5;
                            r1c.X(textView, i, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((wi6.a0 ? 5 : 3) | 48);
                            nu9.r("BotOwnershipTransferAlertText", null, 2131752996, new Object[0], textView);
                            linearLayout.addView(textView, o6f.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(zv1Var2.getParentActivity());
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, o6f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(zv1Var2.getParentActivity());
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(wi6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), wi6.a0 ? 0 : bm.M(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            r1c.s(imageView, i, null, mode);
                            TextView textView2 = new TextView(zv1Var2.getParentActivity());
                            r1c.X(textView2, i, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((wi6.a0 ? 5 : 3) | 48);
                            textView2.setText(bm.W2(wi6.M0(2131751256, null)));
                            if (wi6.a0) {
                                linearLayout2.addView(textView2, o6f.o(-1, -2));
                                linearLayout2.addView(imageView, o6f.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, o6f.o(-2, -2));
                                linearLayout2.addView(textView2, o6f.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(zv1Var2.getParentActivity());
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, o6f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(zv1Var2.getParentActivity());
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(wi6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), wi6.a0 ? 0 : bm.M(11.0f), 0);
                            r1c.s(imageView2, i, null, mode);
                            TextView textView3 = new TextView(zv1Var2.getParentActivity());
                            r1c.X(textView3, i, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((wi6.a0 ? 5 : 3) | 48);
                            textView3.setText(bm.W2(wi6.M0(2131751255, null)));
                            if (wi6.a0) {
                                linearLayout3.addView(textView3, o6f.o(-1, -2));
                                linearLayout3.addView(imageView2, o6f.r(-2, -2, 5));
                            } else {
                                linearLayout3.addView(imageView2, o6f.o(-2, -2));
                                linearLayout3.addView(textView3, o6f.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error2.text)) {
                                alertDialog$Builder2.j(wi6.M0(2131751247, null), new aq1(zv1Var2, (byte) 6));
                                alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                            } else {
                                TextView textView4 = new TextView(zv1Var2.getParentActivity());
                                r1c.X(textView4, i, null);
                                textView4.setTextSize(1, 16.0f);
                                nu9.q(textView4, (wi6.a0 ? 5 : 3) | 48, null, 2131751254);
                                linearLayout.addView(textView4, o6f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(wi6.M0(2131747424, null), null);
                            }
                            zv1Var2.showDialog(alertDialog$Builder2.a);
                            return;
                        }
                        if (twoStepVerificationActivity2 != null) {
                            twoStepVerificationActivity2.u0();
                            twoStepVerificationActivity2.finishFragment();
                        }
                        long d1 = fc7Var4.d1();
                        long j = fc7Var4.k.via_bot_id;
                        if (j != 0) {
                            d1 = j;
                        }
                        if (d1 > 0) {
                            TLRPC.User Z1 = piaVar4.getMessagesController().Z1(Long.valueOf(d1));
                            if (Z1 != null) {
                                str5 = yx2.m(0, Z1.first_name, Z1.last_name);
                            }
                            str5 = null;
                        } else {
                            TLRPC.Chat M0 = piaVar4.getMessagesController().M0(Long.valueOf(-d1));
                            if (M0 != null) {
                                str5 = M0.title;
                            }
                            str5 = null;
                        }
                        if (str5 == null) {
                            str5 = "bot";
                        }
                        TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth = (TL_keyboard.TL_inlineButtonTypeUrlAuth) rtb.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeUrlAuth.class);
                        if (tL_inlineButtonTypeUrlAuth != null) {
                            if (tLObject2 instanceof TLRPC.TL_urlAuthResultRequest) {
                                h08.b(false, piaVar4.currentAccount, (TLMethod_messages_requestUrlAuth) tLObjectArr2[0], (TLRPC.TL_urlAuthResultRequest) tLObject2, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                return;
                            } else if (tLObject2 instanceof TLRPC.TL_urlAuthResultAccepted) {
                                h08.b(false, piaVar4.currentAccount, (TLMethod_messages_requestUrlAuth) tLObjectArr2[0], (TLRPC.TL_urlAuthResultAccepted) tLObject2, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                return;
                            } else {
                                if (tLObject2 instanceof TLRPC.TL_urlAuthResultDefault) {
                                    dk.n0(zv1Var2, tL_inlineButtonTypeUrlAuth.url, false, true);
                                    return;
                                }
                                return;
                            }
                        }
                        if (rtb.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                            if (tLObject2 instanceof TLRPC.TL_payments_paymentFormStars) {
                                a9b.v(piaVar4.currentAccount, false).X(fc7Var4, ((TLMethod_payments_getPaymentForm) tLObjectArr2[0]).invoice, (TLRPC.TL_payments_paymentFormStars) tLObject2, new tga(piaVar4, str6, list2, (byte) 0), new hn0((byte) 26));
                                return;
                            }
                            if (tLObject2 instanceof TLRPC.PaymentForm) {
                                TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                piaVar4.getMessagesController().m4(paymentForm.users, false);
                                zv1Var2.presentFragment(new p(paymentForm, fc7Var4, null, zv1Var2));
                                return;
                            } else if (!(tLObject2 instanceof TLRPC.TL_payments_paymentReceiptStars)) {
                                if (tLObject2 instanceof TLRPC.PaymentReceipt) {
                                    zv1Var2.presentFragment(new p((TLRPC.PaymentReceipt) tLObject2));
                                    return;
                                }
                                return;
                            } else {
                                Context context = LaunchActivity.L1;
                                if (context == null) {
                                    context = a.b;
                                }
                                fbb.o1(context, piaVar4.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject2, null);
                                return;
                            }
                        }
                        TLRPC.TL_messages_botCallbackAnswer tL_messages_botCallbackAnswer = (TLRPC.TL_messages_botCallbackAnswer) tLObject2;
                        TL_keyboard.TL_inlineButtonTypeCallback tL_inlineButtonTypeCallback = (TL_keyboard.TL_inlineButtonTypeCallback) rtb.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeCallback.class);
                        if (!z11 && tL_messages_botCallbackAnswer.cache_time != 0 && (tL_inlineButtonTypeCallback == null || !tL_inlineButtonTypeCallback.requires_password)) {
                            piaVar4.getMessagesStorage().z1(str6, tL_messages_botCallbackAnswer);
                        }
                        String str7 = tL_messages_botCallbackAnswer.message;
                        if (str7 == null) {
                            if (tL_messages_botCallbackAnswer.url == null || zv1Var2.getParentActivity() == null) {
                                return;
                            }
                            TLRPC.User Z12 = piaVar4.getMessagesController().Z1(Long.valueOf(d1));
                            boolean z13 = Z12 != null && Z12.verified;
                            if (!rtb.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                dk.n0(zv1Var2, tL_messages_botCallbackAnswer.url, false, false);
                                return;
                            }
                            TLRPC.MessageMedia messageMedia = fc7Var4.k.media;
                            TLRPC.TL_game tL_game = messageMedia instanceof TLRPC.TL_messageMediaGame ? messageMedia.game : null;
                            if (tL_game != null) {
                                zv1Var2.qc(tL_game, fc7Var4, tL_messages_botCallbackAnswer.url, !z13 && j47.v("askgame_", d1, pk7.u1(piaVar4.currentAccount).Z3, true), d1);
                                return;
                            }
                            return;
                        }
                        if (tL_messages_botCallbackAnswer.alert) {
                            if (zv1Var2.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(zv1Var2.getParentActivity());
                                alertDialog$Builder3.a.S = str5;
                                alertDialog$Builder3.j(wi6.M0(2131747424, null), null);
                                String str8 = tL_messages_botCallbackAnswer.message;
                                de deVar = alertDialog$Builder3.a;
                                deVar.U = str8;
                                zv1Var2.showDialog(deVar);
                                return;
                            }
                            return;
                        }
                        if (zv1Var2.d3 == null && zv1Var2.c1 != null && zv1Var2.getParentActivity() != null) {
                            FrameLayout frameLayout = new FrameLayout(zv1Var2.getParentActivity());
                            zv1Var2.d3 = frameLayout;
                            zv1Var2.c1.addView(frameLayout, o6f.o(-1, 48));
                            zv1Var2.c1.i(11, zv1Var2.d3);
                            zv1Var2.c1.h(zv1Var2.d3);
                            TextView textView5 = new TextView(zv1Var2.getParentActivity());
                            zv1Var2.f3 = textView5;
                            textView5.setTextSize(1, 14.0f);
                            r1c.X(zv1Var2.f3, p0c.Qe, zv1Var2.getResourceProvider());
                            zv1Var2.f3.setTypeface(bm.o());
                            zv1Var2.f3.setSingleLine(true);
                            TextView textView6 = zv1Var2.f3;
                            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                            textView6.setEllipsize(truncateAt);
                            zv1Var2.f3.setMaxLines(1);
                            zv1Var2.d3.addView(zv1Var2.f3, o6f.d(-2, -2.0f, 51, 8.0f, 5.0f, 8.0f, 0.0f));
                            TextView textView7 = new TextView(zv1Var2.getParentActivity());
                            zv1Var2.g3 = textView7;
                            textView7.setTextSize(1, 14.0f);
                            r1c.X(zv1Var2.g3, p0c.Re, zv1Var2.getResourceProvider());
                            zv1Var2.g3.setSingleLine(true);
                            zv1Var2.g3.setEllipsize(truncateAt);
                            zv1Var2.g3.setMaxLines(1);
                            zv1Var2.d3.addView(zv1Var2.g3, o6f.d(-2, -2.0f, 51, 8.0f, 23.0f, 8.0f, 0.0f));
                        }
                        FrameLayout frameLayout2 = zv1Var2.d3;
                        if (frameLayout2 == null || (w02Var = zv1Var2.c1) == null) {
                            return;
                        }
                        w02Var.j(frameLayout2, true, true);
                        zv1Var2.f3.setText(str5);
                        zv1Var2.g3.setText(sy3.m(str7.replace('\n', ' '), zv1Var2.g3.getPaint().getFontMetricsInt(), false, null, 0));
                        hq1 hq1Var = zv1Var2.e3;
                        if (hq1Var != null) {
                            bm.r(hq1Var);
                        }
                        hq1 hq1Var2 = new hq1(zv1Var2, (byte) 0);
                        zv1Var2.e3 = hq1Var2;
                        bm.h3(hq1Var2, 3000L);
                    }
                });
                break;
        }
    }

    public /* synthetic */ aha(pia piaVar, TLMethod tLMethod, fc7 fc7Var, String str, bia biaVar, boolean z, bia biaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = piaVar;
        this.c = tLMethod;
        this.d = fc7Var;
        this.e = str;
        this.f = biaVar;
        this.g = z;
        this.h = biaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }

    public /* synthetic */ aha(pia piaVar, TLMethod_messages_addPollAnswer tLMethod_messages_addPollAnswer, TLMethod tLMethod, fc7 fc7Var, String str, bia biaVar, boolean z, bia biaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = piaVar;
        this.l = tLMethod_messages_addPollAnswer;
        this.c = tLMethod;
        this.d = fc7Var;
        this.e = str;
        this.f = biaVar;
        this.g = z;
        this.h = biaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }
}
