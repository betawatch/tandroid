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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class qoa implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ eqa b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ fi7 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ Object l;

    public /* synthetic */ qoa(eqa eqaVar, String str, List list, boolean z, fi7 fi7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, yx1 yx1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, boolean z2) {
        this.b = eqaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = fi7Var;
        this.c = keyboardButtonProto;
        this.f = yx1Var;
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
                final qpa qpaVar = (qpa) obj3;
                final qpa qpaVar2 = (qpa) obj2;
                final HashMap hashMap = (HashMap) obj;
                final byte b2 = 0;
                final eqa eqaVar = this.b;
                final fi7 fi7Var = this.d;
                final String str = this.e;
                final boolean z3 = this.g;
                final Object obj6 = this.i;
                final boolean z4 = this.k;
                cn.g3(new Runnable() { // from class: epa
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
                                eqa eqaVar2 = eqaVar;
                                TLMethod tLMethod2 = tLMethod;
                                fi7 fi7Var2 = fi7Var;
                                String str2 = str;
                                qpa qpaVar3 = qpaVar;
                                boolean z6 = z3;
                                qpa qpaVar4 = qpaVar2;
                                Object obj8 = obj6;
                                HashMap hashMap2 = hashMap;
                                boolean z7 = z4;
                                if (!z5) {
                                    if (!(tLObject3 instanceof TLRPC.TL_messageMediaPhoto)) {
                                        if (qpaVar4 != null) {
                                            qpaVar4.c();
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
                                        eqaVar2.N(tLMethod2, fi7Var2, str2, qpaVar3, z6, qpaVar4, obj8, hashMap2, z7);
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
                                    eqaVar2.N(tLMethod2, fi7Var2, str2, qpaVar3, z6, qpaVar4, obj8, hashMap2, z7);
                                    break;
                                }
                                break;
                            default:
                                e eVar = (e) obj7;
                                Context context = eVar.getContext();
                                h8c resourceProvider = eVar.getResourceProvider();
                                jl j = jl.j(((TLRPC.TL_inputMediaStakeDice) tLObject2).ton_amount, kl.b);
                                eqa eqaVar3 = eqaVar;
                                TLMethod tLMethod3 = tLMethod;
                                fi7 fi7Var3 = fi7Var;
                                new c2c(context, resourceProvider, j, new vna(eqaVar3, tLMethod3, fi7Var3, str, qpaVar, z3, qpaVar2, obj6, hashMap, z4, (byte) 0)).show();
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(fi7Var3);
                                eqaVar3.g(arrayList);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final TLMethod tLMethod2 = (TLMethod) obj4;
                final qpa qpaVar3 = (qpa) obj3;
                final qpa qpaVar4 = (qpa) obj2;
                final HashMap hashMap2 = (HashMap) obj;
                TLRPC.Message message = (TLRPC.Message) obj5;
                final eqa eqaVar2 = this.b;
                final fi7 fi7Var2 = this.d;
                final String str2 = this.e;
                final boolean z5 = this.g;
                final Object obj7 = this.i;
                boolean z6 = this.k;
                if (tL_error != null && ((((z2 = tLMethod2 instanceof TLRPC.TL_messages_sendMedia)) || (tLMethod2 instanceof TLMethod_ephemeral_sendMessage) || (tLMethod2 instanceof TLMethod_messages_editMessage) || (tLMethod2 instanceof TLMethod_messages_addPollAnswer)) && ql4.r(tL_error.text))) {
                    String str3 = tL_error.text;
                    if (str3 == null || !ql4.r(str3) || !str3.endsWith("COVER_EXPIRED")) {
                        z = z6;
                        if (obj7 == null) {
                            if (qpaVar4 != null) {
                                cn.g3(new oo7((Object) eqaVar2, (Object) message, z, (Object) tLMethod2, (Object) qpaVar4, (byte) 19));
                                break;
                            }
                            if (tL_error != null && (tLMethod2 instanceof TLRPC.TL_messages_sendMedia)) {
                                tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod2;
                                if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaStakeDice) {
                                    if ("GAME_HASH_INVALID".equalsIgnoreCase(tL_error.text)) {
                                        final boolean z7 = z;
                                        eqaVar2.getConnectionsManager().sendRequestTyped(new TLMethod_messages_getEmojiGameInfo(), new oc((byte) 0), new dyc() { // from class: gpa
                                            @Override // dyc
                                            public final void a(Object obj8, Object obj9) {
                                                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj8;
                                                if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                                                    String str4 = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).game_hash;
                                                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod2;
                                                    TLRPC.InputMedia inputMedia = tL_messages_sendMedia2.media;
                                                    if (inputMedia instanceof TLRPC.TL_inputMediaStakeDice) {
                                                        ((TLRPC.TL_inputMediaStakeDice) inputMedia).game_hash = str4;
                                                    }
                                                    eqa.this.N(tL_messages_sendMedia2, fi7Var2, str2, qpaVar3, z5, qpaVar4, obj7, hashMap2, z7);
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
                                            cn.g3(new Runnable() { // from class: epa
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
                                                            eqa eqaVar22 = eqaVar2;
                                                            TLMethod tLMethod22 = tLMethod2;
                                                            fi7 fi7Var22 = fi7Var2;
                                                            String str22 = str2;
                                                            qpa qpaVar32 = qpaVar3;
                                                            boolean z62 = z5;
                                                            qpa qpaVar42 = qpaVar4;
                                                            Object obj8 = obj7;
                                                            HashMap hashMap22 = hashMap2;
                                                            boolean z72 = z8;
                                                            if (!z52) {
                                                                if (!(tLObject3 instanceof TLRPC.TL_messageMediaPhoto)) {
                                                                    if (qpaVar42 != null) {
                                                                        qpaVar42.c();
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
                                                                    eqaVar22.N(tLMethod22, fi7Var22, str22, qpaVar32, z62, qpaVar42, obj8, hashMap22, z72);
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
                                                                eqaVar22.N(tLMethod22, fi7Var22, str22, qpaVar32, z62, qpaVar42, obj8, hashMap22, z72);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e eVar = (e) obj72;
                                                            Context context = eVar.getContext();
                                                            h8c resourceProvider = eVar.getResourceProvider();
                                                            jl j = jl.j(((TLRPC.TL_inputMediaStakeDice) tLObject2).ton_amount, kl.b);
                                                            eqa eqaVar3 = eqaVar2;
                                                            TLMethod tLMethod3 = tLMethod2;
                                                            fi7 fi7Var3 = fi7Var2;
                                                            new c2c(context, resourceProvider, j, new vna(eqaVar3, tLMethod3, fi7Var3, str2, qpaVar3, z5, qpaVar4, obj7, hashMap2, z8, (byte) 0)).show();
                                                            ArrayList arrayList = new ArrayList();
                                                            arrayList.add(fi7Var3);
                                                            eqaVar3.g(arrayList);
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
                                    cn.g3(new hpa(eqaVar2, z, tL_error, message, tLObject, fi7Var2, hashMap2, str2, tLMethod2));
                                    break;
                                } else {
                                    cn.g3(new hpa(eqaVar2, tL_error, message, tLObject, fi7Var2, str2, hashMap2, z, tLMethod2));
                                    break;
                                }
                            } else {
                                cn.g3(new poa(eqaVar2, tL_error, message, tLObject, fi7Var2, str2, hashMap2, z, tLMethod2));
                                break;
                            }
                        } else {
                            eqaVar2.getFileRefController().u(new Object[]{tLMethod2, fi7Var2, str2, qpaVar3, Boolean.valueOf(z5), qpaVar4, Boolean.valueOf(z)}, obj7);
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
                            eqaVar2.N(tLMethod2, fi7Var2, str2, qpaVar3, z5, qpaVar4, obj7, hashMap2, z6);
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
                            eqaVar2.N(tLMethod2, fi7Var2, str2, qpaVar3, z5, qpaVar4, obj7, hashMap2, z6);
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
                            eqaVar2.N(tLMethod2, fi7Var2, str2, qpaVar3, z5, qpaVar4, obj7, hashMap2, z6);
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
                            eqaVar2.N(tLMethod2, fi7Var2, str2, qpaVar3, z5, qpaVar4, obj7, hashMap2, z6);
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
                final yx1 yx1Var = (yx1) obj3;
                final TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                final TLObject[] tLObjectArr = (TLObject[]) this.i;
                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj;
                final eqa eqaVar3 = this.b;
                final String str4 = this.e;
                final boolean z9 = this.g;
                final fi7 fi7Var3 = this.d;
                final boolean z10 = this.k;
                cn.g3(new Runnable() { // from class: sna
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str5;
                        c32 c32Var;
                        final eqa eqaVar4 = eqa.this;
                        String str6 = str4;
                        List list2 = list;
                        boolean z11 = z9;
                        TLObject tLObject2 = tLObject;
                        final fi7 fi7Var4 = fi7Var3;
                        final TL_keyboard.KeyboardButtonProto keyboardButtonProto2 = keyboardButtonProto;
                        final yx1 yx1Var2 = yx1Var;
                        final TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        TLObject[] tLObjectArr2 = tLObjectArr;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                        final boolean z12 = z10;
                        eqaVar4.r.remove(str6);
                        list2.remove(str6);
                        if (z11 && tLObject2 == null) {
                            eqaVar4.m0(false, fi7Var4, keyboardButtonProto2, null, null, yx1Var2);
                            return;
                        }
                        if (tLObject2 == null) {
                            if (tL_error2 == null || yx1Var2.getParentActivity() == null) {
                                return;
                            }
                            if ("PASSWORD_HASH_INVALID".equals(tL_error2.text)) {
                                if (tL_inputCheckPasswordSRP2 == null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yx1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = xo6.M0(2131752965, null);
                                    alertDialog$Builder.a.X = cn.W2(xo6.a0("BotOwnershipTransferReadyAlertText", null, 2131752962, new Object[0]));
                                    alertDialog$Builder.j(xo6.M0(2131752963, null), new nh(eqaVar4, z12, fi7Var4, keyboardButtonProto2, yx1Var2));
                                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                    yx1Var2.showDialog(alertDialog$Builder.a);
                                    return;
                                }
                                return;
                            }
                            if (!"PASSWORD_MISSING".equals(tL_error2.text) && !tL_error2.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error2.text.startsWith("SESSION_TOO_FRESH_")) {
                                if ("SRP_ID_INVALID".equals(tL_error2.text)) {
                                    ConnectionsManager.getInstance(eqaVar4.currentAccount).sendRequest(new TLMethod_account_getPassword(), new RequestDelegate() { // from class: loa
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject3, TLRPC.TL_error tL_error3) {
                                            cn.g3(new x37(eqaVar4, tL_error3, tLObject3, twoStepVerificationActivity2, z12, fi7Var4, keyboardButtonProto2, yx1Var2));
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
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(yx1Var2.getParentActivity());
                            alertDialog$Builder2.a.V = xo6.M0(2131751220, null);
                            LinearLayout linearLayout = new LinearLayout(yx1Var2.getParentActivity());
                            linearLayout.setPadding(cn.M(24.0f), cn.M(2.0f), cn.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(yx1Var2.getParentActivity());
                            int i = l8c.d5;
                            n9c.X(textView, i, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((xo6.a0 ? 5 : 3) | 48);
                            dg9.r("BotOwnershipTransferAlertText", null, 2131752964, new Object[0], textView);
                            linearLayout.addView(textView, mgf.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(yx1Var2.getParentActivity());
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, mgf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(yx1Var2.getParentActivity());
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(xo6.a0 ? cn.M(11.0f) : 0, cn.M(9.0f), xo6.a0 ? 0 : cn.M(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            n9c.s(imageView, i, null, mode);
                            TextView textView2 = new TextView(yx1Var2.getParentActivity());
                            n9c.X(textView2, i, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((xo6.a0 ? 5 : 3) | 48);
                            textView2.setText(cn.W2(xo6.M0(2131751223, null)));
                            if (xo6.a0) {
                                linearLayout2.addView(textView2, mgf.o(-1, -2));
                                linearLayout2.addView(imageView, mgf.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, mgf.o(-2, -2));
                                linearLayout2.addView(textView2, mgf.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(yx1Var2.getParentActivity());
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, mgf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(yx1Var2.getParentActivity());
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(xo6.a0 ? cn.M(11.0f) : 0, cn.M(9.0f), xo6.a0 ? 0 : cn.M(11.0f), 0);
                            n9c.s(imageView2, i, null, mode);
                            TextView textView3 = new TextView(yx1Var2.getParentActivity());
                            n9c.X(textView3, i, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((xo6.a0 ? 5 : 3) | 48);
                            textView3.setText(cn.W2(xo6.M0(2131751222, null)));
                            if (xo6.a0) {
                                linearLayout3.addView(textView3, mgf.o(-1, -2));
                                linearLayout3.addView(imageView2, mgf.r(-2, -2, 5));
                            } else {
                                linearLayout3.addView(imageView2, mgf.o(-2, -2));
                                linearLayout3.addView(textView3, mgf.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error2.text)) {
                                alertDialog$Builder2.j(xo6.M0(2131751214, null), new xr1(yx1Var2, (byte) 6));
                                alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                            } else {
                                TextView textView4 = new TextView(yx1Var2.getParentActivity());
                                n9c.X(textView4, i, null);
                                textView4.setTextSize(1, 16.0f);
                                dg9.q(textView4, (xo6.a0 ? 5 : 3) | 48, null, 2131751221);
                                linearLayout.addView(textView4, mgf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(xo6.M0(2131747393, null), null);
                            }
                            yx1Var2.showDialog(alertDialog$Builder2.a);
                            return;
                        }
                        if (twoStepVerificationActivity2 != null) {
                            twoStepVerificationActivity2.B0();
                            twoStepVerificationActivity2.finishFragment();
                        }
                        long d1 = fi7Var4.d1();
                        long j = fi7Var4.k.via_bot_id;
                        if (j != 0) {
                            d1 = j;
                        }
                        if (d1 > 0) {
                            TLRPC.User a2 = eqaVar4.getMessagesController().a2(Long.valueOf(d1));
                            if (a2 != null) {
                                str5 = j03.m(0, a2.first_name, a2.last_name);
                            }
                            str5 = null;
                        } else {
                            TLRPC.Chat N0 = eqaVar4.getMessagesController().N0(Long.valueOf(-d1));
                            if (N0 != null) {
                                str5 = N0.title;
                            }
                            str5 = null;
                        }
                        if (str5 == null) {
                            str5 = "bot";
                        }
                        TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth = (TL_keyboard.TL_inlineButtonTypeUrlAuth) p1c.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeUrlAuth.class);
                        if (tL_inlineButtonTypeUrlAuth != null) {
                            if (tLObject2 instanceof TLRPC.TL_urlAuthResultRequest) {
                                t68.b(false, eqaVar4.currentAccount, (TLMethod_messages_requestUrlAuth) tLObjectArr2[0], (TLRPC.TL_urlAuthResultRequest) tLObject2, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                return;
                            } else if (tLObject2 instanceof TLRPC.TL_urlAuthResultAccepted) {
                                t68.b(false, eqaVar4.currentAccount, (TLMethod_messages_requestUrlAuth) tLObjectArr2[0], (TLRPC.TL_urlAuthResultAccepted) tLObject2, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                return;
                            } else {
                                if (tLObject2 instanceof TLRPC.TL_urlAuthResultDefault) {
                                    el.n0(yx1Var2, tL_inlineButtonTypeUrlAuth.url, false, true);
                                    return;
                                }
                                return;
                            }
                        }
                        if (p1c.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                            if (tLObject2 instanceof TLRPC.TL_payments_paymentFormStars) {
                                ygb.v(eqaVar4.currentAccount, false).X(fi7Var4, ((TLMethod_payments_getPaymentForm) tLObjectArr2[0]).invoice, (TLRPC.TL_payments_paymentFormStars) tLObject2, new joa(eqaVar4, str6, list2, (byte) 0), new ap0((byte) 26));
                                return;
                            }
                            if (tLObject2 instanceof TLRPC.PaymentForm) {
                                TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                eqaVar4.getMessagesController().o4(paymentForm.users, false);
                                yx1Var2.presentFragment(new p(paymentForm, fi7Var4, null, yx1Var2));
                                return;
                            } else if (!(tLObject2 instanceof TLRPC.TL_payments_paymentReceiptStars)) {
                                if (tLObject2 instanceof TLRPC.PaymentReceipt) {
                                    yx1Var2.presentFragment(new p((TLRPC.PaymentReceipt) tLObject2));
                                    return;
                                }
                                return;
                            } else {
                                Context context = LaunchActivity.O1;
                                if (context == null) {
                                    context = a.b;
                                }
                                djb.v1(context, eqaVar4.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject2, null);
                                return;
                            }
                        }
                        TLRPC.TL_messages_botCallbackAnswer tL_messages_botCallbackAnswer = (TLRPC.TL_messages_botCallbackAnswer) tLObject2;
                        TL_keyboard.TL_inlineButtonTypeCallback tL_inlineButtonTypeCallback = (TL_keyboard.TL_inlineButtonTypeCallback) p1c.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeCallback.class);
                        if (!z11 && tL_messages_botCallbackAnswer.cache_time != 0 && (tL_inlineButtonTypeCallback == null || !tL_inlineButtonTypeCallback.requires_password)) {
                            eqaVar4.getMessagesStorage().z1(str6, tL_messages_botCallbackAnswer);
                        }
                        String str7 = tL_messages_botCallbackAnswer.message;
                        if (str7 == null) {
                            if (tL_messages_botCallbackAnswer.url == null || yx1Var2.getParentActivity() == null) {
                                return;
                            }
                            TLRPC.User a22 = eqaVar4.getMessagesController().a2(Long.valueOf(d1));
                            boolean z13 = a22 != null && a22.verified;
                            if (!p1c.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                el.n0(yx1Var2, tL_messages_botCallbackAnswer.url, false, false);
                                return;
                            }
                            TLRPC.MessageMedia messageMedia = fi7Var4.k.media;
                            TLRPC.TL_game tL_game = messageMedia instanceof TLRPC.TL_messageMediaGame ? messageMedia.game : null;
                            if (tL_game != null) {
                                yx1Var2.zc(tL_game, fi7Var4, tL_messages_botCallbackAnswer.url, !z13 && yz6.w("askgame_", d1, pq7.v1(eqaVar4.currentAccount).c4, true), d1);
                                return;
                            }
                            return;
                        }
                        if (tL_messages_botCallbackAnswer.alert) {
                            if (yx1Var2.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(yx1Var2.getParentActivity());
                                alertDialog$Builder3.a.V = str5;
                                alertDialog$Builder3.j(xo6.M0(2131747393, null), null);
                                String str8 = tL_messages_botCallbackAnswer.message;
                                ef efVar = alertDialog$Builder3.a;
                                efVar.X = str8;
                                yx1Var2.showDialog(efVar);
                                return;
                            }
                            return;
                        }
                        if (yx1Var2.g3 == null && yx1Var2.f1 != null && yx1Var2.getParentActivity() != null) {
                            FrameLayout frameLayout = new FrameLayout(yx1Var2.getParentActivity());
                            yx1Var2.g3 = frameLayout;
                            yx1Var2.f1.addView(frameLayout, mgf.o(-1, 48));
                            yx1Var2.f1.i(11, yx1Var2.g3);
                            yx1Var2.f1.h(yx1Var2.g3);
                            TextView textView5 = new TextView(yx1Var2.getParentActivity());
                            yx1Var2.i3 = textView5;
                            textView5.setTextSize(1, 14.0f);
                            n9c.X(yx1Var2.i3, l8c.Qe, yx1Var2.getResourceProvider());
                            yx1Var2.i3.setTypeface(cn.o());
                            yx1Var2.i3.setSingleLine(true);
                            TextView textView6 = yx1Var2.i3;
                            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                            textView6.setEllipsize(truncateAt);
                            yx1Var2.i3.setMaxLines(1);
                            yx1Var2.g3.addView(yx1Var2.i3, mgf.d(-2, -2.0f, 51, 8.0f, 5.0f, 8.0f, 0.0f));
                            TextView textView7 = new TextView(yx1Var2.getParentActivity());
                            yx1Var2.j3 = textView7;
                            textView7.setTextSize(1, 14.0f);
                            n9c.X(yx1Var2.j3, l8c.Re, yx1Var2.getResourceProvider());
                            yx1Var2.j3.setSingleLine(true);
                            yx1Var2.j3.setEllipsize(truncateAt);
                            yx1Var2.j3.setMaxLines(1);
                            yx1Var2.g3.addView(yx1Var2.j3, mgf.d(-2, -2.0f, 51, 8.0f, 23.0f, 8.0f, 0.0f));
                        }
                        FrameLayout frameLayout2 = yx1Var2.g3;
                        if (frameLayout2 == null || (c32Var = yx1Var2.f1) == null) {
                            return;
                        }
                        c32Var.j(frameLayout2, true, true);
                        yx1Var2.i3.setText(str5);
                        yx1Var2.j3.setText(u24.m(str7.replace('\n', ' '), yx1Var2.j3.getPaint().getFontMetricsInt(), false, null, 0));
                        fs1 fs1Var = yx1Var2.h3;
                        if (fs1Var != null) {
                            cn.r(fs1Var);
                        }
                        fs1 fs1Var2 = new fs1(yx1Var2, (byte) 0);
                        yx1Var2.h3 = fs1Var2;
                        cn.h3(fs1Var2, 3000L);
                    }
                });
                break;
        }
    }

    public /* synthetic */ qoa(eqa eqaVar, TLMethod tLMethod, fi7 fi7Var, String str, qpa qpaVar, boolean z, qpa qpaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = eqaVar;
        this.c = tLMethod;
        this.d = fi7Var;
        this.e = str;
        this.f = qpaVar;
        this.g = z;
        this.h = qpaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }

    public /* synthetic */ qoa(eqa eqaVar, TLMethod_messages_addPollAnswer tLMethod_messages_addPollAnswer, TLMethod tLMethod, fi7 fi7Var, String str, qpa qpaVar, boolean z, qpa qpaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = eqaVar;
        this.l = tLMethod_messages_addPollAnswer;
        this.c = tLMethod;
        this.d = fi7Var;
        this.e = str;
        this.f = qpaVar;
        this.g = z;
        this.h = qpaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }
}
