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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class qna implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ epa b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ qh7 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ Object l;

    public /* synthetic */ qna(epa epaVar, String str, List list, boolean z, qh7 qh7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, wx1 wx1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, boolean z2) {
        this.b = epaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = qh7Var;
        this.c = keyboardButtonProto;
        this.f = wx1Var;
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
                final qoa qoaVar = (qoa) obj3;
                final qoa qoaVar2 = (qoa) obj2;
                final HashMap hashMap = (HashMap) obj;
                final byte b2 = 0;
                final epa epaVar = this.b;
                final qh7 qh7Var = this.d;
                final String str = this.e;
                final boolean z3 = this.g;
                final Object obj6 = this.i;
                final boolean z4 = this.k;
                cn.g3(new Runnable() { // from class: eoa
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
                                epa epaVar2 = epaVar;
                                TLMethod tLMethod2 = tLMethod;
                                qh7 qh7Var2 = qh7Var;
                                String str2 = str;
                                qoa qoaVar3 = qoaVar;
                                boolean z6 = z3;
                                qoa qoaVar4 = qoaVar2;
                                Object obj8 = obj6;
                                HashMap hashMap2 = hashMap;
                                boolean z7 = z4;
                                if (!z5) {
                                    if (!(tLObject3 instanceof TLRPC.TL_messageMediaPhoto)) {
                                        if (qoaVar4 != null) {
                                            qoaVar4.c();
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
                                        epaVar2.N(tLMethod2, qh7Var2, str2, qoaVar3, z6, qoaVar4, obj8, hashMap2, z7);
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
                                    epaVar2.N(tLMethod2, qh7Var2, str2, qoaVar3, z6, qoaVar4, obj8, hashMap2, z7);
                                    break;
                                }
                                break;
                            default:
                                e eVar = (e) obj7;
                                Context context = eVar.getContext();
                                z6c resourceProvider = eVar.getResourceProvider();
                                jl j = jl.j(((TLRPC.TL_inputMediaStakeDice) tLObject2).ton_amount, kl.b);
                                epa epaVar3 = epaVar;
                                TLMethod tLMethod3 = tLMethod;
                                qh7 qh7Var3 = qh7Var;
                                new w0c(context, resourceProvider, j, new vma(epaVar3, tLMethod3, qh7Var3, str, qoaVar, z3, qoaVar2, obj6, hashMap, z4, (byte) 0)).show();
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(qh7Var3);
                                epaVar3.g(arrayList);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final TLMethod tLMethod2 = (TLMethod) obj4;
                final qoa qoaVar3 = (qoa) obj3;
                final qoa qoaVar4 = (qoa) obj2;
                final HashMap hashMap2 = (HashMap) obj;
                TLRPC.Message message = (TLRPC.Message) obj5;
                final epa epaVar2 = this.b;
                final qh7 qh7Var2 = this.d;
                final String str2 = this.e;
                final boolean z5 = this.g;
                final Object obj7 = this.i;
                boolean z6 = this.k;
                if (tL_error != null && ((((z2 = tLMethod2 instanceof TLRPC.TL_messages_sendMedia)) || (tLMethod2 instanceof TLMethod_ephemeral_sendMessage) || (tLMethod2 instanceof TLMethod_messages_editMessage) || (tLMethod2 instanceof TLMethod_messages_addPollAnswer)) && ol4.r(tL_error.text))) {
                    String str3 = tL_error.text;
                    if (str3 == null || !ol4.r(str3) || !str3.endsWith("COVER_EXPIRED")) {
                        z = z6;
                        if (obj7 == null) {
                            if (qoaVar4 != null) {
                                cn.g3(new bo7((Object) epaVar2, (Object) message, z, (Object) tLMethod2, (Object) qoaVar4, (byte) 19));
                                break;
                            }
                            if (tL_error != null && (tLMethod2 instanceof TLRPC.TL_messages_sendMedia)) {
                                tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod2;
                                if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaStakeDice) {
                                    if ("GAME_HASH_INVALID".equalsIgnoreCase(tL_error.text)) {
                                        final boolean z7 = z;
                                        epaVar2.getConnectionsManager().sendRequestTyped(new TLMethod_messages_getEmojiGameInfo(), new oc((byte) 0), new vwc() { // from class: goa
                                            @Override // vwc
                                            public final void a(Object obj8, Object obj9) {
                                                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj8;
                                                if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                                                    String str4 = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).game_hash;
                                                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod2;
                                                    TLRPC.InputMedia inputMedia = tL_messages_sendMedia2.media;
                                                    if (inputMedia instanceof TLRPC.TL_inputMediaStakeDice) {
                                                        ((TLRPC.TL_inputMediaStakeDice) inputMedia).game_hash = str4;
                                                    }
                                                    epa.this.N(tL_messages_sendMedia2, qh7Var2, str2, qoaVar3, z5, qoaVar4, obj7, hashMap2, z7);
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
                                            cn.g3(new Runnable() { // from class: eoa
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
                                                            epa epaVar22 = epaVar2;
                                                            TLMethod tLMethod22 = tLMethod2;
                                                            qh7 qh7Var22 = qh7Var2;
                                                            String str22 = str2;
                                                            qoa qoaVar32 = qoaVar3;
                                                            boolean z62 = z5;
                                                            qoa qoaVar42 = qoaVar4;
                                                            Object obj8 = obj7;
                                                            HashMap hashMap22 = hashMap2;
                                                            boolean z72 = z8;
                                                            if (!z52) {
                                                                if (!(tLObject3 instanceof TLRPC.TL_messageMediaPhoto)) {
                                                                    if (qoaVar42 != null) {
                                                                        qoaVar42.c();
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
                                                                    epaVar22.N(tLMethod22, qh7Var22, str22, qoaVar32, z62, qoaVar42, obj8, hashMap22, z72);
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
                                                                epaVar22.N(tLMethod22, qh7Var22, str22, qoaVar32, z62, qoaVar42, obj8, hashMap22, z72);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e eVar = (e) obj72;
                                                            Context context = eVar.getContext();
                                                            z6c resourceProvider = eVar.getResourceProvider();
                                                            jl j = jl.j(((TLRPC.TL_inputMediaStakeDice) tLObject2).ton_amount, kl.b);
                                                            epa epaVar3 = epaVar2;
                                                            TLMethod tLMethod3 = tLMethod2;
                                                            qh7 qh7Var3 = qh7Var2;
                                                            new w0c(context, resourceProvider, j, new vma(epaVar3, tLMethod3, qh7Var3, str2, qoaVar3, z5, qoaVar4, obj7, hashMap2, z8, (byte) 0)).show();
                                                            ArrayList arrayList = new ArrayList();
                                                            arrayList.add(qh7Var3);
                                                            epaVar3.g(arrayList);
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
                                    cn.g3(new hoa(epaVar2, z, tL_error, message, tLObject, qh7Var2, hashMap2, str2, tLMethod2));
                                    break;
                                } else {
                                    cn.g3(new hoa(epaVar2, tL_error, message, tLObject, qh7Var2, str2, hashMap2, z, tLMethod2));
                                    break;
                                }
                            } else {
                                cn.g3(new pna(epaVar2, tL_error, message, tLObject, qh7Var2, str2, hashMap2, z, tLMethod2));
                                break;
                            }
                        } else {
                            epaVar2.getFileRefController().u(new Object[]{tLMethod2, qh7Var2, str2, qoaVar3, Boolean.valueOf(z5), qoaVar4, Boolean.valueOf(z)}, obj7);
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
                            epaVar2.N(tLMethod2, qh7Var2, str2, qoaVar3, z5, qoaVar4, obj7, hashMap2, z6);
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
                            epaVar2.N(tLMethod2, qh7Var2, str2, qoaVar3, z5, qoaVar4, obj7, hashMap2, z6);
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
                            epaVar2.N(tLMethod2, qh7Var2, str2, qoaVar3, z5, qoaVar4, obj7, hashMap2, z6);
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
                            epaVar2.N(tLMethod2, qh7Var2, str2, qoaVar3, z5, qoaVar4, obj7, hashMap2, z6);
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
                final wx1 wx1Var = (wx1) obj3;
                final TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                final TLObject[] tLObjectArr = (TLObject[]) this.i;
                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj;
                final epa epaVar3 = this.b;
                final String str4 = this.e;
                final boolean z9 = this.g;
                final qh7 qh7Var3 = this.d;
                final boolean z10 = this.k;
                cn.g3(new Runnable() { // from class: sma
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str5;
                        a32 a32Var;
                        final epa epaVar4 = epa.this;
                        String str6 = str4;
                        List list2 = list;
                        boolean z11 = z9;
                        TLObject tLObject2 = tLObject;
                        final qh7 qh7Var4 = qh7Var3;
                        final TL_keyboard.KeyboardButtonProto keyboardButtonProto2 = keyboardButtonProto;
                        final wx1 wx1Var2 = wx1Var;
                        final TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        TLObject[] tLObjectArr2 = tLObjectArr;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                        final boolean z12 = z10;
                        epaVar4.r.remove(str6);
                        list2.remove(str6);
                        if (z11 && tLObject2 == null) {
                            epaVar4.m0(false, qh7Var4, keyboardButtonProto2, null, null, wx1Var2);
                            return;
                        }
                        if (tLObject2 == null) {
                            if (tL_error2 == null || wx1Var2.getParentActivity() == null) {
                                return;
                            }
                            if ("PASSWORD_HASH_INVALID".equals(tL_error2.text)) {
                                if (tL_inputCheckPasswordSRP2 == null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wx1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = uo6.M0(2131752965, null);
                                    alertDialog$Builder.a.X = cn.W2(uo6.a0("BotOwnershipTransferReadyAlertText", null, 2131752962, new Object[0]));
                                    alertDialog$Builder.j(uo6.M0(2131752963, null), new nh(epaVar4, z12, qh7Var4, keyboardButtonProto2, wx1Var2));
                                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                    wx1Var2.showDialog(alertDialog$Builder.a);
                                    return;
                                }
                                return;
                            }
                            if (!"PASSWORD_MISSING".equals(tL_error2.text) && !tL_error2.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error2.text.startsWith("SESSION_TOO_FRESH_")) {
                                if ("SRP_ID_INVALID".equals(tL_error2.text)) {
                                    ConnectionsManager.getInstance(epaVar4.currentAccount).sendRequest(new TLMethod_account_getPassword(), new RequestDelegate() { // from class: lna
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject3, TLRPC.TL_error tL_error3) {
                                            cn.g3(new j37(epaVar4, tL_error3, tLObject3, twoStepVerificationActivity2, z12, qh7Var4, keyboardButtonProto2, wx1Var2));
                                        }
                                    }, 8);
                                    return;
                                } else {
                                    if (twoStepVerificationActivity2 != null) {
                                        twoStepVerificationActivity2.B0();
                                        twoStepVerificationActivity2.finishFragment();
                                        return;
                                    }
                                    return;
                                }
                            }
                            if (twoStepVerificationActivity2 != null) {
                                twoStepVerificationActivity2.B0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(wx1Var2.getParentActivity());
                            alertDialog$Builder2.a.V = uo6.M0(2131751220, null);
                            LinearLayout linearLayout = new LinearLayout(wx1Var2.getParentActivity());
                            linearLayout.setPadding(cn.M(24.0f), cn.M(2.0f), cn.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(wx1Var2.getParentActivity());
                            int i = d7c.d5;
                            f8c.X(textView, i, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((uo6.a0 ? 5 : 3) | 48);
                            hd9.q("BotOwnershipTransferAlertText", null, 2131752964, new Object[0], textView);
                            linearLayout.addView(textView, eff.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(wx1Var2.getParentActivity());
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, eff.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(wx1Var2.getParentActivity());
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(uo6.a0 ? cn.M(11.0f) : 0, cn.M(9.0f), uo6.a0 ? 0 : cn.M(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            f8c.s(imageView, i, null, mode);
                            TextView textView2 = new TextView(wx1Var2.getParentActivity());
                            f8c.X(textView2, i, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((uo6.a0 ? 5 : 3) | 48);
                            textView2.setText(cn.W2(uo6.M0(2131751223, null)));
                            if (uo6.a0) {
                                linearLayout2.addView(textView2, eff.o(-1, -2));
                                linearLayout2.addView(imageView, eff.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, eff.o(-2, -2));
                                linearLayout2.addView(textView2, eff.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(wx1Var2.getParentActivity());
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, eff.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(wx1Var2.getParentActivity());
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(uo6.a0 ? cn.M(11.0f) : 0, cn.M(9.0f), uo6.a0 ? 0 : cn.M(11.0f), 0);
                            f8c.s(imageView2, i, null, mode);
                            TextView textView3 = new TextView(wx1Var2.getParentActivity());
                            f8c.X(textView3, i, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((uo6.a0 ? 5 : 3) | 48);
                            textView3.setText(cn.W2(uo6.M0(2131751222, null)));
                            if (uo6.a0) {
                                linearLayout3.addView(textView3, eff.o(-1, -2));
                                linearLayout3.addView(imageView2, eff.r(-2, -2, 5));
                            } else {
                                linearLayout3.addView(imageView2, eff.o(-2, -2));
                                linearLayout3.addView(textView3, eff.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error2.text)) {
                                alertDialog$Builder2.j(uo6.M0(2131751214, null), new vr1(wx1Var2, (byte) 6));
                                alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                            } else {
                                TextView textView4 = new TextView(wx1Var2.getParentActivity());
                                f8c.X(textView4, i, null);
                                textView4.setTextSize(1, 16.0f);
                                hd9.p(textView4, (uo6.a0 ? 5 : 3) | 48, null, 2131751221);
                                linearLayout.addView(textView4, eff.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(uo6.M0(2131747396, null), null);
                            }
                            wx1Var2.showDialog(alertDialog$Builder2.a);
                            return;
                        }
                        if (twoStepVerificationActivity2 != null) {
                            twoStepVerificationActivity2.B0();
                            twoStepVerificationActivity2.finishFragment();
                        }
                        long d1 = qh7Var4.d1();
                        long j = qh7Var4.k.via_bot_id;
                        if (j != 0) {
                            d1 = j;
                        }
                        if (d1 > 0) {
                            TLRPC.User b22 = epaVar4.getMessagesController().b2(Long.valueOf(d1));
                            if (b22 != null) {
                                str5 = h03.m(0, b22.first_name, b22.last_name);
                            }
                            str5 = null;
                        } else {
                            TLRPC.Chat O0 = epaVar4.getMessagesController().O0(Long.valueOf(-d1));
                            if (O0 != null) {
                                str5 = O0.title;
                            }
                            str5 = null;
                        }
                        if (str5 == null) {
                            str5 = "bot";
                        }
                        TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth = (TL_keyboard.TL_inlineButtonTypeUrlAuth) i0c.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeUrlAuth.class);
                        if (tL_inlineButtonTypeUrlAuth != null) {
                            if (tLObject2 instanceof TLRPC.TL_urlAuthResultRequest) {
                                f68.b(false, epaVar4.currentAccount, (TLMethod_messages_requestUrlAuth) tLObjectArr2[0], (TLRPC.TL_urlAuthResultRequest) tLObject2, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                return;
                            } else if (tLObject2 instanceof TLRPC.TL_urlAuthResultAccepted) {
                                f68.b(false, epaVar4.currentAccount, (TLMethod_messages_requestUrlAuth) tLObjectArr2[0], (TLRPC.TL_urlAuthResultAccepted) tLObject2, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                return;
                            } else {
                                if (tLObject2 instanceof TLRPC.TL_urlAuthResultDefault) {
                                    el.n0(wx1Var2, tL_inlineButtonTypeUrlAuth.url, false, true);
                                    return;
                                }
                                return;
                            }
                        }
                        if (i0c.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                            if (tLObject2 instanceof TLRPC.TL_payments_paymentFormStars) {
                                zfb.v(epaVar4.currentAccount, false).X(qh7Var4, ((TLMethod_payments_getPaymentForm) tLObjectArr2[0]).invoice, (TLRPC.TL_payments_paymentFormStars) tLObject2, new jna(epaVar4, str6, list2, (byte) 0), new zo0((byte) 26));
                                return;
                            }
                            if (tLObject2 instanceof TLRPC.PaymentForm) {
                                TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                epaVar4.getMessagesController().p4(paymentForm.users, false);
                                wx1Var2.presentFragment(new p(paymentForm, qh7Var4, null, wx1Var2));
                                return;
                            } else if (!(tLObject2 instanceof TLRPC.TL_payments_paymentReceiptStars)) {
                                if (tLObject2 instanceof TLRPC.PaymentReceipt) {
                                    wx1Var2.presentFragment(new p((TLRPC.PaymentReceipt) tLObject2));
                                    return;
                                }
                                return;
                            } else {
                                Context context = LaunchActivity.N1;
                                if (context == null) {
                                    context = a.b;
                                }
                                eib.v1(context, epaVar4.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject2, null);
                                return;
                            }
                        }
                        TLRPC.TL_messages_botCallbackAnswer tL_messages_botCallbackAnswer = (TLRPC.TL_messages_botCallbackAnswer) tLObject2;
                        TL_keyboard.TL_inlineButtonTypeCallback tL_inlineButtonTypeCallback = (TL_keyboard.TL_inlineButtonTypeCallback) i0c.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeCallback.class);
                        if (!z11 && tL_messages_botCallbackAnswer.cache_time != 0 && (tL_inlineButtonTypeCallback == null || !tL_inlineButtonTypeCallback.requires_password)) {
                            epaVar4.getMessagesStorage().z1(str6, tL_messages_botCallbackAnswer);
                        }
                        String str7 = tL_messages_botCallbackAnswer.message;
                        if (str7 == null) {
                            if (tL_messages_botCallbackAnswer.url == null || wx1Var2.getParentActivity() == null) {
                                return;
                            }
                            TLRPC.User b23 = epaVar4.getMessagesController().b2(Long.valueOf(d1));
                            boolean z13 = b23 != null && b23.verified;
                            if (!i0c.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                el.n0(wx1Var2, tL_messages_botCallbackAnswer.url, false, false);
                                return;
                            }
                            TLRPC.MessageMedia messageMedia = qh7Var4.k.media;
                            TLRPC.TL_game tL_game = messageMedia instanceof TLRPC.TL_messageMediaGame ? messageMedia.game : null;
                            if (tL_game != null) {
                                wx1Var2.Ac(tL_game, qh7Var4, tL_messages_botCallbackAnswer.url, !z13 && jz6.x("askgame_", d1, cq7.w1(epaVar4.currentAccount).c4, true), d1);
                                return;
                            }
                            return;
                        }
                        if (tL_messages_botCallbackAnswer.alert) {
                            if (wx1Var2.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(wx1Var2.getParentActivity());
                                alertDialog$Builder3.a.V = str5;
                                alertDialog$Builder3.j(uo6.M0(2131747396, null), null);
                                String str8 = tL_messages_botCallbackAnswer.message;
                                ef efVar = alertDialog$Builder3.a;
                                efVar.X = str8;
                                wx1Var2.showDialog(efVar);
                                return;
                            }
                            return;
                        }
                        if (wx1Var2.g3 == null && wx1Var2.f1 != null && wx1Var2.getParentActivity() != null) {
                            FrameLayout frameLayout = new FrameLayout(wx1Var2.getParentActivity());
                            wx1Var2.g3 = frameLayout;
                            wx1Var2.f1.addView(frameLayout, eff.o(-1, 48));
                            wx1Var2.f1.i(11, wx1Var2.g3);
                            wx1Var2.f1.h(wx1Var2.g3);
                            TextView textView5 = new TextView(wx1Var2.getParentActivity());
                            wx1Var2.i3 = textView5;
                            textView5.setTextSize(1, 14.0f);
                            f8c.X(wx1Var2.i3, d7c.Qe, wx1Var2.getResourceProvider());
                            wx1Var2.i3.setTypeface(cn.o());
                            wx1Var2.i3.setSingleLine(true);
                            TextView textView6 = wx1Var2.i3;
                            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                            textView6.setEllipsize(truncateAt);
                            wx1Var2.i3.setMaxLines(1);
                            wx1Var2.g3.addView(wx1Var2.i3, eff.d(-2, -2.0f, 51, 8.0f, 5.0f, 8.0f, 0.0f));
                            TextView textView7 = new TextView(wx1Var2.getParentActivity());
                            wx1Var2.j3 = textView7;
                            textView7.setTextSize(1, 14.0f);
                            f8c.X(wx1Var2.j3, d7c.Re, wx1Var2.getResourceProvider());
                            wx1Var2.j3.setSingleLine(true);
                            wx1Var2.j3.setEllipsize(truncateAt);
                            wx1Var2.j3.setMaxLines(1);
                            wx1Var2.g3.addView(wx1Var2.j3, eff.d(-2, -2.0f, 51, 8.0f, 23.0f, 8.0f, 0.0f));
                        }
                        FrameLayout frameLayout2 = wx1Var2.g3;
                        if (frameLayout2 == null || (a32Var = wx1Var2.f1) == null) {
                            return;
                        }
                        a32Var.j(frameLayout2, true, true);
                        wx1Var2.i3.setText(str5);
                        wx1Var2.j3.setText(s24.m(str7.replace('\n', ' '), wx1Var2.j3.getPaint().getFontMetricsInt(), false, null, 0));
                        ds1 ds1Var = wx1Var2.h3;
                        if (ds1Var != null) {
                            cn.r(ds1Var);
                        }
                        ds1 ds1Var2 = new ds1(wx1Var2, (byte) 0);
                        wx1Var2.h3 = ds1Var2;
                        cn.h3(ds1Var2, 3000L);
                    }
                });
                break;
        }
    }

    public /* synthetic */ qna(epa epaVar, TLMethod tLMethod, qh7 qh7Var, String str, qoa qoaVar, boolean z, qoa qoaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = epaVar;
        this.c = tLMethod;
        this.d = qh7Var;
        this.e = str;
        this.f = qoaVar;
        this.g = z;
        this.h = qoaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }

    public /* synthetic */ qna(epa epaVar, TLMethod_messages_addPollAnswer tLMethod_messages_addPollAnswer, TLMethod tLMethod, qh7 qh7Var, String str, qoa qoaVar, boolean z, qoa qoaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = epaVar;
        this.l = tLMethod_messages_addPollAnswer;
        this.c = tLMethod;
        this.d = qh7Var;
        this.e = str;
        this.f = qoaVar;
        this.g = z;
        this.h = qoaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }
}
