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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ioa implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ wpa b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ vh7 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ Object l;

    public /* synthetic */ ioa(wpa wpaVar, m3d m3dVar, TLMethod tLMethod, vh7 vh7Var, String str, ipa ipaVar, boolean z, ipa ipaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = wpaVar;
        this.l = m3dVar;
        this.c = tLMethod;
        this.d = vh7Var;
        this.e = str;
        this.f = ipaVar;
        this.g = z;
        this.h = ipaVar2;
        this.i = obj;
        this.j = hashMap;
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
                final m3d m3dVar = (m3d) obj5;
                final TLMethod tLMethod = (TLMethod) obj4;
                final ipa ipaVar = (ipa) obj3;
                final ipa ipaVar2 = (ipa) obj2;
                final HashMap hashMap = (HashMap) obj;
                final byte b2 = 0;
                final wpa wpaVar = this.b;
                final vh7 vh7Var = this.d;
                final String str = this.e;
                final boolean z3 = this.g;
                final Object obj6 = this.i;
                final boolean z4 = this.k;
                an.h3(new Runnable() { // from class: woa
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = m3dVar;
                        Object obj7 = tLObject;
                        switch (b3) {
                            case 0:
                                TLObject tLObject3 = (TLObject) obj7;
                                m3d m3dVar2 = (m3d) tLObject2;
                                boolean z5 = tLObject3 instanceof TLRPC.TL_messageMediaDocument;
                                wpa wpaVar2 = wpaVar;
                                TLMethod tLMethod2 = tLMethod;
                                vh7 vh7Var2 = vh7Var;
                                String str2 = str;
                                ipa ipaVar3 = ipaVar;
                                boolean z6 = z3;
                                ipa ipaVar4 = ipaVar2;
                                Object obj8 = obj6;
                                HashMap hashMap2 = hashMap;
                                boolean z7 = z4;
                                if (!z5) {
                                    if (!(tLObject3 instanceof TLRPC.TL_messageMediaPhoto)) {
                                        if (ipaVar4 != null) {
                                            ipaVar4.c();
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
                                        m3dVar2.answer.input_media = tL_inputMediaPhoto;
                                        wpaVar2.N(tLMethod2, vh7Var2, str2, ipaVar3, z6, ipaVar4, obj8, hashMap2, z7);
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
                                    m3dVar2.answer.input_media = tL_inputMediaDocument;
                                    wpaVar2.N(tLMethod2, vh7Var2, str2, ipaVar3, z6, ipaVar4, obj8, hashMap2, z7);
                                    break;
                                }
                                break;
                            default:
                                e eVar = (e) obj7;
                                Context context = eVar.getContext();
                                krd resourceProvider = eVar.getResourceProvider();
                                hl j = hl.j(((TLRPC.TL_inputMediaStakeDice) tLObject2).ton_amount, il.b);
                                wpa wpaVar3 = wpaVar;
                                TLMethod tLMethod3 = tLMethod;
                                vh7 vh7Var3 = vh7Var;
                                new hld(context, resourceProvider, j, new nna(wpaVar3, tLMethod3, vh7Var3, str, ipaVar, z3, ipaVar2, obj6, hashMap, z4, (byte) 0)).show();
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(vh7Var3);
                                wpaVar3.g(arrayList);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final TLMethod tLMethod2 = (TLMethod) obj4;
                final ipa ipaVar3 = (ipa) obj3;
                final ipa ipaVar4 = (ipa) obj2;
                final HashMap hashMap2 = (HashMap) obj;
                TLRPC.Message message = (TLRPC.Message) obj5;
                final wpa wpaVar2 = this.b;
                final vh7 vh7Var2 = this.d;
                final String str2 = this.e;
                final boolean z5 = this.g;
                final Object obj7 = this.i;
                boolean z6 = this.k;
                if (tL_error != null && ((((z2 = tLMethod2 instanceof TLRPC.TL_messages_sendMedia)) || (tLMethod2 instanceof y1d) || (tLMethod2 instanceof a5d) || (tLMethod2 instanceof m3d)) && jl4.r(tL_error.text))) {
                    String str3 = tL_error.text;
                    if (str3 == null || !jl4.r(str3) || !str3.endsWith("COVER_EXPIRED")) {
                        z = z6;
                        if (obj7 == null) {
                            if (ipaVar4 != null) {
                                an.h3(new io7((Object) wpaVar2, (Object) message, z, (Object) tLMethod2, (Object) ipaVar4, (byte) 19));
                                break;
                            }
                            if (tL_error != null && (tLMethod2 instanceof TLRPC.TL_messages_sendMedia)) {
                                tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod2;
                                if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaStakeDice) {
                                    if ("GAME_HASH_INVALID".equalsIgnoreCase(tL_error.text)) {
                                        final boolean z7 = z;
                                        wpaVar2.getConnectionsManager().sendRequestTyped(new a6d(), new oc((byte) 0), new jhe() { // from class: yoa
                                            @Override // jhe
                                            public final void a(Object obj8, Object obj9) {
                                                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj8;
                                                if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                                                    String str4 = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).game_hash;
                                                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod2;
                                                    TLRPC.InputMedia inputMedia = tL_messages_sendMedia2.media;
                                                    if (inputMedia instanceof TLRPC.TL_inputMediaStakeDice) {
                                                        ((TLRPC.TL_inputMediaStakeDice) inputMedia).game_hash = str4;
                                                    }
                                                    wpa.this.N(tL_messages_sendMedia2, vh7Var2, str2, ipaVar3, z5, ipaVar4, obj7, hashMap2, z7);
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
                                            an.h3(new Runnable() { // from class: woa
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b32 = b3;
                                                    TLObject tLObject2 = tL_inputMediaStakeDice;
                                                    Object obj72 = T;
                                                    switch (b32) {
                                                        case 0:
                                                            TLObject tLObject3 = (TLObject) obj72;
                                                            m3d m3dVar2 = (m3d) tLObject2;
                                                            boolean z52 = tLObject3 instanceof TLRPC.TL_messageMediaDocument;
                                                            wpa wpaVar22 = wpaVar2;
                                                            TLMethod tLMethod22 = tLMethod2;
                                                            vh7 vh7Var22 = vh7Var2;
                                                            String str22 = str2;
                                                            ipa ipaVar32 = ipaVar3;
                                                            boolean z62 = z5;
                                                            ipa ipaVar42 = ipaVar4;
                                                            Object obj8 = obj7;
                                                            HashMap hashMap22 = hashMap2;
                                                            boolean z72 = z8;
                                                            if (!z52) {
                                                                if (!(tLObject3 instanceof TLRPC.TL_messageMediaPhoto)) {
                                                                    if (ipaVar42 != null) {
                                                                        ipaVar42.c();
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
                                                                    m3dVar2.answer.input_media = tL_inputMediaPhoto;
                                                                    wpaVar22.N(tLMethod22, vh7Var22, str22, ipaVar32, z62, ipaVar42, obj8, hashMap22, z72);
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
                                                                m3dVar2.answer.input_media = tL_inputMediaDocument;
                                                                wpaVar22.N(tLMethod22, vh7Var22, str22, ipaVar32, z62, ipaVar42, obj8, hashMap22, z72);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e eVar = (e) obj72;
                                                            Context context = eVar.getContext();
                                                            krd resourceProvider = eVar.getResourceProvider();
                                                            hl j = hl.j(((TLRPC.TL_inputMediaStakeDice) tLObject2).ton_amount, il.b);
                                                            wpa wpaVar3 = wpaVar2;
                                                            TLMethod tLMethod3 = tLMethod2;
                                                            vh7 vh7Var3 = vh7Var2;
                                                            new hld(context, resourceProvider, j, new nna(wpaVar3, tLMethod3, vh7Var3, str2, ipaVar3, z5, ipaVar4, obj7, hashMap2, z8, (byte) 0)).show();
                                                            ArrayList arrayList = new ArrayList();
                                                            arrayList.add(vh7Var3);
                                                            wpaVar3.g(arrayList);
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
                            if (!(tLMethod2 instanceof m3d)) {
                                if (!(tLMethod2 instanceof a5d)) {
                                    an.h3(new zoa(wpaVar2, z, tL_error, message, tLObject, vh7Var2, hashMap2, str2, tLMethod2));
                                    break;
                                } else {
                                    an.h3(new zoa(wpaVar2, tL_error, message, tLObject, vh7Var2, str2, hashMap2, z, tLMethod2));
                                    break;
                                }
                            } else {
                                an.h3(new hoa(wpaVar2, tL_error, message, tLObject, vh7Var2, str2, hashMap2, z, tLMethod2));
                                break;
                            }
                        } else {
                            wpaVar2.getFileRefController().u(new Object[]{tLMethod2, vh7Var2, str2, ipaVar3, Boolean.valueOf(z5), ipaVar4, Boolean.valueOf(z)}, obj7);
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
                            wpaVar2.N(tLMethod2, vh7Var2, str2, ipaVar3, z5, ipaVar4, obj7, hashMap2, z6);
                            break;
                        } else if (tLMethod2 instanceof y1d) {
                            TLRPC.InputMedia inputMedia2 = ((y1d) tLMethod2).media;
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
                            wpaVar2.N(tLMethod2, vh7Var2, str2, ipaVar3, z5, ipaVar4, obj7, hashMap2, z6);
                        } else if (tLMethod2 instanceof a5d) {
                            TLRPC.InputMedia inputMedia3 = ((a5d) tLMethod2).media;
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
                            wpaVar2.N(tLMethod2, vh7Var2, str2, ipaVar3, z5, ipaVar4, obj7, hashMap2, z6);
                        } else if (tLMethod2 instanceof m3d) {
                            TLRPC.InputMedia inputMedia4 = ((m3d) tLMethod2).answer.input_media;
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
                            wpaVar2.N(tLMethod2, vh7Var2, str2, ipaVar3, z5, ipaVar4, obj7, hashMap2, z6);
                        }
                        if (tL_error != null) {
                            tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod2;
                            if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaStakeDice) {
                            }
                        }
                        if (!(tLMethod2 instanceof m3d)) {
                        }
                    }
                }
                z = z6;
                if (tL_error != null) {
                }
                if (!(tLMethod2 instanceof m3d)) {
                }
                break;
            default:
                final List list = (List) obj5;
                final TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) obj4;
                final rx1 rx1Var = (rx1) obj3;
                final TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                final TLObject[] tLObjectArr = (TLObject[]) this.i;
                final d4c d4cVar = (d4c) obj;
                final wpa wpaVar3 = this.b;
                final String str4 = this.e;
                final boolean z9 = this.g;
                final vh7 vh7Var3 = this.d;
                final boolean z10 = this.k;
                an.h3(new Runnable() { // from class: epa
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str5;
                        v22 v22Var;
                        final wpa wpaVar4 = wpa.this;
                        String str6 = str4;
                        List list2 = list;
                        boolean z11 = z9;
                        TLObject tLObject2 = tLObject;
                        final vh7 vh7Var4 = vh7Var3;
                        final TL_keyboard.KeyboardButtonProto keyboardButtonProto2 = keyboardButtonProto;
                        final rx1 rx1Var2 = rx1Var;
                        final TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        TLObject[] tLObjectArr2 = tLObjectArr;
                        TLRPC.TL_error tL_error2 = tL_error;
                        d4c d4cVar2 = d4cVar;
                        final boolean z12 = z10;
                        wpaVar4.r.remove(str6);
                        list2.remove(str6);
                        if (z11 && tLObject2 == null) {
                            wpaVar4.m0(false, vh7Var4, keyboardButtonProto2, null, null, rx1Var2);
                            return;
                        }
                        if (tLObject2 == null) {
                            if (tL_error2 == null || rx1Var2.getParentActivity() == null) {
                                return;
                            }
                            if ("PASSWORD_HASH_INVALID".equals(tL_error2.text)) {
                                if (d4cVar2 == null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rx1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = qo6.M0(2131752965, null);
                                    alertDialog$Builder.a.X = an.X2(qo6.a0("BotOwnershipTransferReadyAlertText", null, 2131752962, new Object[0]));
                                    alertDialog$Builder.j(qo6.M0(2131752963, null), new mh(wpaVar4, z12, vh7Var4, keyboardButtonProto2, rx1Var2));
                                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                    rx1Var2.showDialog(alertDialog$Builder.a);
                                    return;
                                }
                                return;
                            }
                            if (!"PASSWORD_MISSING".equals(tL_error2.text) && !tL_error2.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error2.text.startsWith("SESSION_TOO_FRESH_")) {
                                if ("SRP_ID_INVALID".equals(tL_error2.text)) {
                                    ConnectionsManager.getInstance(wpaVar4.currentAccount).sendRequest(new psc(), new RequestDelegate() { // from class: doa
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject3, TLRPC.TL_error tL_error3) {
                                            an.h3(new q37(wpaVar4, tL_error3, tLObject3, twoStepVerificationActivity2, z12, vh7Var4, keyboardButtonProto2, rx1Var2));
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
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(rx1Var2.getParentActivity());
                            alertDialog$Builder2.a.V = qo6.M0(2131751220, null);
                            LinearLayout linearLayout = new LinearLayout(rx1Var2.getParentActivity());
                            linearLayout.setPadding(an.M(24.0f), an.M(2.0f), an.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(rx1Var2.getParentActivity());
                            int i = ord.d5;
                            qsd.X(textView, i, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((qo6.a0 ? 5 : 3) | 48);
                            de9.q("BotOwnershipTransferAlertText", null, 2131752964, new Object[0], textView);
                            linearLayout.addView(textView, tzg.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(rx1Var2.getParentActivity());
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, tzg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(rx1Var2.getParentActivity());
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(qo6.a0 ? an.M(11.0f) : 0, an.M(9.0f), qo6.a0 ? 0 : an.M(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            qsd.s(imageView, i, null, mode);
                            TextView textView2 = new TextView(rx1Var2.getParentActivity());
                            qsd.X(textView2, i, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((qo6.a0 ? 5 : 3) | 48);
                            textView2.setText(an.X2(qo6.M0(2131751223, null)));
                            if (qo6.a0) {
                                linearLayout2.addView(textView2, tzg.o(-1, -2));
                                linearLayout2.addView(imageView, tzg.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, tzg.o(-2, -2));
                                linearLayout2.addView(textView2, tzg.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(rx1Var2.getParentActivity());
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, tzg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(rx1Var2.getParentActivity());
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(qo6.a0 ? an.M(11.0f) : 0, an.M(9.0f), qo6.a0 ? 0 : an.M(11.0f), 0);
                            qsd.s(imageView2, i, null, mode);
                            TextView textView3 = new TextView(rx1Var2.getParentActivity());
                            qsd.X(textView3, i, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((qo6.a0 ? 5 : 3) | 48);
                            textView3.setText(an.X2(qo6.M0(2131751222, null)));
                            if (qo6.a0) {
                                linearLayout3.addView(textView3, tzg.o(-1, -2));
                                linearLayout3.addView(imageView2, tzg.r(-2, -2, 5));
                            } else {
                                linearLayout3.addView(imageView2, tzg.o(-2, -2));
                                linearLayout3.addView(textView3, tzg.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error2.text)) {
                                alertDialog$Builder2.j(qo6.M0(2131751214, null), new rr1(rx1Var2, (byte) 6));
                                alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                            } else {
                                TextView textView4 = new TextView(rx1Var2.getParentActivity());
                                qsd.X(textView4, i, null);
                                textView4.setTextSize(1, 16.0f);
                                de9.p(textView4, (qo6.a0 ? 5 : 3) | 48, null, 2131751221);
                                linearLayout.addView(textView4, tzg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(qo6.M0(2131747396, null), null);
                            }
                            rx1Var2.showDialog(alertDialog$Builder2.a);
                            return;
                        }
                        if (twoStepVerificationActivity2 != null) {
                            twoStepVerificationActivity2.B0();
                            twoStepVerificationActivity2.finishFragment();
                        }
                        long d1 = vh7Var4.d1();
                        long j = vh7Var4.k.via_bot_id;
                        if (j != 0) {
                            d1 = j;
                        }
                        if (d1 > 0) {
                            TLRPC.User b22 = wpaVar4.getMessagesController().b2(Long.valueOf(d1));
                            if (b22 != null) {
                                str5 = b03.m(0, b22.first_name, b22.last_name);
                            }
                            str5 = null;
                        } else {
                            TLRPC.Chat O0 = wpaVar4.getMessagesController().O0(Long.valueOf(-d1));
                            if (O0 != null) {
                                str5 = O0.title;
                            }
                            str5 = null;
                        }
                        if (str5 == null) {
                            str5 = "bot";
                        }
                        TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth = (TL_keyboard.TL_inlineButtonTypeUrlAuth) erc.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeUrlAuth.class);
                        if (tL_inlineButtonTypeUrlAuth != null) {
                            if (tLObject2 instanceof TLRPC.TL_urlAuthResultRequest) {
                                o68.b(false, wpaVar4.currentAccount, (jad) tLObjectArr2[0], (TLRPC.TL_urlAuthResultRequest) tLObject2, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                return;
                            } else if (tLObject2 instanceof TLRPC.TL_urlAuthResultAccepted) {
                                o68.b(false, wpaVar4.currentAccount, (jad) tLObjectArr2[0], (TLRPC.TL_urlAuthResultAccepted) tLObject2, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                return;
                            } else {
                                if (tLObject2 instanceof TLRPC.TL_urlAuthResultDefault) {
                                    dl.n0(rx1Var2, tL_inlineButtonTypeUrlAuth.url, false, true);
                                    return;
                                }
                                return;
                            }
                        }
                        if (erc.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                            if (tLObject2 instanceof TLRPC.TL_payments_paymentFormStars) {
                                sgb.v(wpaVar4.currentAccount, false).X(vh7Var4, ((sdd) tLObjectArr2[0]).invoice, (TLRPC.TL_payments_paymentFormStars) tLObject2, new boa(wpaVar4, str6, list2, (byte) 0), new wo0((byte) 26));
                                return;
                            }
                            if (tLObject2 instanceof TLRPC.PaymentForm) {
                                TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                wpaVar4.getMessagesController().q4(paymentForm.users, false);
                                rx1Var2.presentFragment(new p(paymentForm, vh7Var4, null, rx1Var2));
                                return;
                            } else if (!(tLObject2 instanceof foc)) {
                                if (tLObject2 instanceof doc) {
                                    rx1Var2.presentFragment(new p((doc) tLObject2));
                                    return;
                                }
                                return;
                            } else {
                                Context context = LaunchActivity.N1;
                                if (context == null) {
                                    context = a.b;
                                }
                                wib.v1(context, wpaVar4.currentAccount, (foc) tLObject2, null);
                                return;
                            }
                        }
                        TLRPC.TL_messages_botCallbackAnswer tL_messages_botCallbackAnswer = (TLRPC.TL_messages_botCallbackAnswer) tLObject2;
                        TL_keyboard.TL_inlineButtonTypeCallback tL_inlineButtonTypeCallback = (TL_keyboard.TL_inlineButtonTypeCallback) erc.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeCallback.class);
                        if (!z11 && tL_messages_botCallbackAnswer.cache_time != 0 && (tL_inlineButtonTypeCallback == null || !tL_inlineButtonTypeCallback.requires_password)) {
                            wpaVar4.getMessagesStorage().A1(str6, tL_messages_botCallbackAnswer);
                        }
                        String str7 = tL_messages_botCallbackAnswer.message;
                        if (str7 == null) {
                            if (tL_messages_botCallbackAnswer.url == null || rx1Var2.getParentActivity() == null) {
                                return;
                            }
                            TLRPC.User b23 = wpaVar4.getMessagesController().b2(Long.valueOf(d1));
                            boolean z13 = b23 != null && b23.verified;
                            if (!erc.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                dl.n0(rx1Var2, tL_messages_botCallbackAnswer.url, false, false);
                                return;
                            }
                            TLRPC.MessageMedia messageMedia = vh7Var4.k.media;
                            TLRPC.TL_game tL_game = messageMedia instanceof TLRPC.TL_messageMediaGame ? messageMedia.game : null;
                            if (tL_game != null) {
                                rx1Var2.Dc(tL_game, vh7Var4, tL_messages_botCallbackAnswer.url, !z13 && qz6.x("askgame_", d1, kq7.w1(wpaVar4.currentAccount).c4, true), d1);
                                return;
                            }
                            return;
                        }
                        if (tL_messages_botCallbackAnswer.alert) {
                            if (rx1Var2.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(rx1Var2.getParentActivity());
                                alertDialog$Builder3.a.V = str5;
                                alertDialog$Builder3.j(qo6.M0(2131747396, null), null);
                                String str8 = tL_messages_botCallbackAnswer.message;
                                df dfVar = alertDialog$Builder3.a;
                                dfVar.X = str8;
                                rx1Var2.showDialog(dfVar);
                                return;
                            }
                            return;
                        }
                        if (rx1Var2.g3 == null && rx1Var2.f1 != null && rx1Var2.getParentActivity() != null) {
                            FrameLayout frameLayout = new FrameLayout(rx1Var2.getParentActivity());
                            rx1Var2.g3 = frameLayout;
                            rx1Var2.f1.addView(frameLayout, tzg.o(-1, 48));
                            rx1Var2.f1.i(11, rx1Var2.g3);
                            rx1Var2.f1.h(rx1Var2.g3);
                            TextView textView5 = new TextView(rx1Var2.getParentActivity());
                            rx1Var2.i3 = textView5;
                            textView5.setTextSize(1, 14.0f);
                            qsd.X(rx1Var2.i3, ord.Qe, rx1Var2.getResourceProvider());
                            rx1Var2.i3.setTypeface(an.o());
                            rx1Var2.i3.setSingleLine(true);
                            TextView textView6 = rx1Var2.i3;
                            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                            textView6.setEllipsize(truncateAt);
                            rx1Var2.i3.setMaxLines(1);
                            rx1Var2.g3.addView(rx1Var2.i3, tzg.d(-2, -2.0f, 51, 8.0f, 5.0f, 8.0f, 0.0f));
                            TextView textView7 = new TextView(rx1Var2.getParentActivity());
                            rx1Var2.j3 = textView7;
                            textView7.setTextSize(1, 14.0f);
                            qsd.X(rx1Var2.j3, ord.Re, rx1Var2.getResourceProvider());
                            rx1Var2.j3.setSingleLine(true);
                            rx1Var2.j3.setEllipsize(truncateAt);
                            rx1Var2.j3.setMaxLines(1);
                            rx1Var2.g3.addView(rx1Var2.j3, tzg.d(-2, -2.0f, 51, 8.0f, 23.0f, 8.0f, 0.0f));
                        }
                        FrameLayout frameLayout2 = rx1Var2.g3;
                        if (frameLayout2 == null || (v22Var = rx1Var2.f1) == null) {
                            return;
                        }
                        v22Var.j(frameLayout2, true, true);
                        rx1Var2.i3.setText(str5);
                        rx1Var2.j3.setText(p24.m(str7.replace('\n', ' '), rx1Var2.j3.getPaint().getFontMetricsInt(), false, null, 0));
                        zr1 zr1Var = rx1Var2.h3;
                        if (zr1Var != null) {
                            an.r(zr1Var);
                        }
                        zr1 zr1Var2 = new zr1(rx1Var2, (byte) 0);
                        rx1Var2.h3 = zr1Var2;
                        an.i3(zr1Var2, 3000L);
                    }
                });
                break;
        }
    }

    public /* synthetic */ ioa(wpa wpaVar, String str, List list, boolean z, vh7 vh7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, rx1 rx1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, d4c d4cVar, boolean z2) {
        this.b = wpaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = vh7Var;
        this.c = keyboardButtonProto;
        this.f = rx1Var;
        this.h = twoStepVerificationActivity;
        this.i = tLObjectArr;
        this.j = d4cVar;
        this.k = z2;
    }

    public /* synthetic */ ioa(wpa wpaVar, TLMethod tLMethod, vh7 vh7Var, String str, ipa ipaVar, boolean z, ipa ipaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = wpaVar;
        this.c = tLMethod;
        this.d = vh7Var;
        this.e = str;
        this.f = ipaVar;
        this.g = z;
        this.h = ipaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }
}
