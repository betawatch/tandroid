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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class jna implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ xoa b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ hh7 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ Object l;

    public /* synthetic */ jna(xoa xoaVar, e2d e2dVar, TLMethod tLMethod, hh7 hh7Var, String str, joa joaVar, boolean z, joa joaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = xoaVar;
        this.l = e2dVar;
        this.c = tLMethod;
        this.d = hh7Var;
        this.e = str;
        this.f = joaVar;
        this.g = z;
        this.h = joaVar2;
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
                final e2d e2dVar = (e2d) obj5;
                final TLMethod tLMethod = (TLMethod) obj4;
                final joa joaVar = (joa) obj3;
                final joa joaVar2 = (joa) obj2;
                final HashMap hashMap = (HashMap) obj;
                final byte b2 = 0;
                final xoa xoaVar = this.b;
                final hh7 hh7Var = this.d;
                final String str = this.e;
                final boolean z3 = this.g;
                final Object obj6 = this.i;
                final boolean z4 = this.k;
                an.h3(new Runnable() { // from class: xna
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = e2dVar;
                        Object obj7 = tLObject;
                        switch (b3) {
                            case 0:
                                TLObject tLObject3 = (TLObject) obj7;
                                e2d e2dVar2 = (e2d) tLObject2;
                                boolean z5 = tLObject3 instanceof TLRPC.TL_messageMediaDocument;
                                xoa xoaVar2 = xoaVar;
                                TLMethod tLMethod2 = tLMethod;
                                hh7 hh7Var2 = hh7Var;
                                String str2 = str;
                                joa joaVar3 = joaVar;
                                boolean z6 = z3;
                                joa joaVar4 = joaVar2;
                                Object obj8 = obj6;
                                HashMap hashMap2 = hashMap;
                                boolean z7 = z4;
                                if (!z5) {
                                    if (!(tLObject3 instanceof TLRPC.TL_messageMediaPhoto)) {
                                        if (joaVar4 != null) {
                                            joaVar4.c();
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
                                        e2dVar2.answer.input_media = tL_inputMediaPhoto;
                                        xoaVar2.N(tLMethod2, hh7Var2, str2, joaVar3, z6, joaVar4, obj8, hashMap2, z7);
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
                                    e2dVar2.answer.input_media = tL_inputMediaDocument;
                                    xoaVar2.N(tLMethod2, hh7Var2, str2, joaVar3, z6, joaVar4, obj8, hashMap2, z7);
                                    break;
                                }
                                break;
                            default:
                                e eVar = (e) obj7;
                                Context context = eVar.getContext();
                                bqd resourceProvider = eVar.getResourceProvider();
                                hl j = hl.j(((TLRPC.TL_inputMediaStakeDice) tLObject2).ton_amount, il.b);
                                xoa xoaVar3 = xoaVar;
                                TLMethod tLMethod3 = tLMethod;
                                hh7 hh7Var3 = hh7Var;
                                new yjd(context, resourceProvider, j, new nma(xoaVar3, tLMethod3, hh7Var3, str, joaVar, z3, joaVar2, obj6, hashMap, z4, (byte) 0)).show();
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(hh7Var3);
                                xoaVar3.g(arrayList);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final TLMethod tLMethod2 = (TLMethod) obj4;
                final joa joaVar3 = (joa) obj3;
                final joa joaVar4 = (joa) obj2;
                final HashMap hashMap2 = (HashMap) obj;
                TLRPC.Message message = (TLRPC.Message) obj5;
                final xoa xoaVar2 = this.b;
                final hh7 hh7Var2 = this.d;
                final String str2 = this.e;
                final boolean z5 = this.g;
                final Object obj7 = this.i;
                boolean z6 = this.k;
                if (tL_error != null && ((((z2 = tLMethod2 instanceof TLRPC.TL_messages_sendMedia)) || (tLMethod2 instanceof q0d) || (tLMethod2 instanceof s3d) || (tLMethod2 instanceof e2d)) && il4.r(tL_error.text))) {
                    String str3 = tL_error.text;
                    if (str3 == null || !il4.r(str3) || !str3.endsWith("COVER_EXPIRED")) {
                        z = z6;
                        if (obj7 == null) {
                            if (joaVar4 != null) {
                                an.h3(new un7((Object) xoaVar2, (Object) message, z, (Object) tLMethod2, (Object) joaVar4, (byte) 19));
                                break;
                            }
                            if (tL_error != null && (tLMethod2 instanceof TLRPC.TL_messages_sendMedia)) {
                                tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod2;
                                if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaStakeDice) {
                                    if ("GAME_HASH_INVALID".equalsIgnoreCase(tL_error.text)) {
                                        final boolean z7 = z;
                                        xoaVar2.getConnectionsManager().sendRequestTyped(new s4d(), new oc((byte) 0), new xfe() { // from class: zna
                                            @Override // xfe
                                            public final void a(Object obj8, Object obj9) {
                                                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj8;
                                                if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                                                    String str4 = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).game_hash;
                                                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod2;
                                                    TLRPC.InputMedia inputMedia = tL_messages_sendMedia2.media;
                                                    if (inputMedia instanceof TLRPC.TL_inputMediaStakeDice) {
                                                        ((TLRPC.TL_inputMediaStakeDice) inputMedia).game_hash = str4;
                                                    }
                                                    xoa.this.N(tL_messages_sendMedia2, hh7Var2, str2, joaVar3, z5, joaVar4, obj7, hashMap2, z7);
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
                                            an.h3(new Runnable() { // from class: xna
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b32 = b3;
                                                    TLObject tLObject2 = tL_inputMediaStakeDice;
                                                    Object obj72 = T;
                                                    switch (b32) {
                                                        case 0:
                                                            TLObject tLObject3 = (TLObject) obj72;
                                                            e2d e2dVar2 = (e2d) tLObject2;
                                                            boolean z52 = tLObject3 instanceof TLRPC.TL_messageMediaDocument;
                                                            xoa xoaVar22 = xoaVar2;
                                                            TLMethod tLMethod22 = tLMethod2;
                                                            hh7 hh7Var22 = hh7Var2;
                                                            String str22 = str2;
                                                            joa joaVar32 = joaVar3;
                                                            boolean z62 = z5;
                                                            joa joaVar42 = joaVar4;
                                                            Object obj8 = obj7;
                                                            HashMap hashMap22 = hashMap2;
                                                            boolean z72 = z8;
                                                            if (!z52) {
                                                                if (!(tLObject3 instanceof TLRPC.TL_messageMediaPhoto)) {
                                                                    if (joaVar42 != null) {
                                                                        joaVar42.c();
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
                                                                    e2dVar2.answer.input_media = tL_inputMediaPhoto;
                                                                    xoaVar22.N(tLMethod22, hh7Var22, str22, joaVar32, z62, joaVar42, obj8, hashMap22, z72);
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
                                                                e2dVar2.answer.input_media = tL_inputMediaDocument;
                                                                xoaVar22.N(tLMethod22, hh7Var22, str22, joaVar32, z62, joaVar42, obj8, hashMap22, z72);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            e eVar = (e) obj72;
                                                            Context context = eVar.getContext();
                                                            bqd resourceProvider = eVar.getResourceProvider();
                                                            hl j = hl.j(((TLRPC.TL_inputMediaStakeDice) tLObject2).ton_amount, il.b);
                                                            xoa xoaVar3 = xoaVar2;
                                                            TLMethod tLMethod3 = tLMethod2;
                                                            hh7 hh7Var3 = hh7Var2;
                                                            new yjd(context, resourceProvider, j, new nma(xoaVar3, tLMethod3, hh7Var3, str2, joaVar3, z5, joaVar4, obj7, hashMap2, z8, (byte) 0)).show();
                                                            ArrayList arrayList = new ArrayList();
                                                            arrayList.add(hh7Var3);
                                                            xoaVar3.g(arrayList);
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
                            if (!(tLMethod2 instanceof e2d)) {
                                if (!(tLMethod2 instanceof s3d)) {
                                    an.h3(new aoa(xoaVar2, z, tL_error, message, tLObject, hh7Var2, hashMap2, str2, tLMethod2));
                                    break;
                                } else {
                                    an.h3(new aoa(xoaVar2, tL_error, message, tLObject, hh7Var2, str2, hashMap2, z, tLMethod2));
                                    break;
                                }
                            } else {
                                an.h3(new ina(xoaVar2, tL_error, message, tLObject, hh7Var2, str2, hashMap2, z, tLMethod2));
                                break;
                            }
                        } else {
                            xoaVar2.getFileRefController().u(new Object[]{tLMethod2, hh7Var2, str2, joaVar3, Boolean.valueOf(z5), joaVar4, Boolean.valueOf(z)}, obj7);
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
                            xoaVar2.N(tLMethod2, hh7Var2, str2, joaVar3, z5, joaVar4, obj7, hashMap2, z6);
                            break;
                        } else if (tLMethod2 instanceof q0d) {
                            TLRPC.InputMedia inputMedia2 = ((q0d) tLMethod2).media;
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
                            xoaVar2.N(tLMethod2, hh7Var2, str2, joaVar3, z5, joaVar4, obj7, hashMap2, z6);
                        } else if (tLMethod2 instanceof s3d) {
                            TLRPC.InputMedia inputMedia3 = ((s3d) tLMethod2).media;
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
                            xoaVar2.N(tLMethod2, hh7Var2, str2, joaVar3, z5, joaVar4, obj7, hashMap2, z6);
                        } else if (tLMethod2 instanceof e2d) {
                            TLRPC.InputMedia inputMedia4 = ((e2d) tLMethod2).answer.input_media;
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
                            xoaVar2.N(tLMethod2, hh7Var2, str2, joaVar3, z5, joaVar4, obj7, hashMap2, z6);
                        }
                        if (tL_error != null) {
                            tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod2;
                            if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaStakeDice) {
                            }
                        }
                        if (!(tLMethod2 instanceof e2d)) {
                        }
                    }
                }
                z = z6;
                if (tL_error != null) {
                }
                if (!(tLMethod2 instanceof e2d)) {
                }
                break;
            default:
                final List list = (List) obj5;
                final TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) obj4;
                final qx1 qx1Var = (qx1) obj3;
                final TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                final TLObject[] tLObjectArr = (TLObject[]) this.i;
                final w2c w2cVar = (w2c) obj;
                final xoa xoaVar3 = this.b;
                final String str4 = this.e;
                final boolean z9 = this.g;
                final hh7 hh7Var3 = this.d;
                final boolean z10 = this.k;
                an.h3(new Runnable() { // from class: foa
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str5;
                        u22 u22Var;
                        final xoa xoaVar4 = xoa.this;
                        String str6 = str4;
                        List list2 = list;
                        boolean z11 = z9;
                        TLObject tLObject2 = tLObject;
                        final hh7 hh7Var4 = hh7Var3;
                        final TL_keyboard.KeyboardButtonProto keyboardButtonProto2 = keyboardButtonProto;
                        final qx1 qx1Var2 = qx1Var;
                        final TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        TLObject[] tLObjectArr2 = tLObjectArr;
                        TLRPC.TL_error tL_error2 = tL_error;
                        w2c w2cVar2 = w2cVar;
                        final boolean z12 = z10;
                        xoaVar4.r.remove(str6);
                        list2.remove(str6);
                        if (z11 && tLObject2 == null) {
                            xoaVar4.m0(false, hh7Var4, keyboardButtonProto2, null, null, qx1Var2);
                            return;
                        }
                        if (tLObject2 == null) {
                            if (tL_error2 == null || qx1Var2.getParentActivity() == null) {
                                return;
                            }
                            if ("PASSWORD_HASH_INVALID".equals(tL_error2.text)) {
                                if (w2cVar2 == null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qx1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = oo6.M0(2131752965, null);
                                    alertDialog$Builder.a.X = an.X2(oo6.a0("BotOwnershipTransferReadyAlertText", null, 2131752962, new Object[0]));
                                    alertDialog$Builder.j(oo6.M0(2131752963, null), new mh(xoaVar4, z12, hh7Var4, keyboardButtonProto2, qx1Var2));
                                    alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                                    qx1Var2.showDialog(alertDialog$Builder.a);
                                    return;
                                }
                                return;
                            }
                            if (!"PASSWORD_MISSING".equals(tL_error2.text) && !tL_error2.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error2.text.startsWith("SESSION_TOO_FRESH_")) {
                                if ("SRP_ID_INVALID".equals(tL_error2.text)) {
                                    ConnectionsManager.getInstance(xoaVar4.currentAccount).sendRequest(new hrc(), new RequestDelegate() { // from class: ena
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject3, TLRPC.TL_error tL_error3) {
                                            an.h3(new c37(xoaVar4, tL_error3, tLObject3, twoStepVerificationActivity2, z12, hh7Var4, keyboardButtonProto2, qx1Var2));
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
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(qx1Var2.getParentActivity());
                            alertDialog$Builder2.a.V = oo6.M0(2131751220, null);
                            LinearLayout linearLayout = new LinearLayout(qx1Var2.getParentActivity());
                            linearLayout.setPadding(an.M(24.0f), an.M(2.0f), an.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(qx1Var2.getParentActivity());
                            int i = fqd.d5;
                            hrd.X(textView, i, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((oo6.a0 ? 5 : 3) | 48);
                            dd9.q("BotOwnershipTransferAlertText", null, 2131752964, new Object[0], textView);
                            linearLayout.addView(textView, hyg.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(qx1Var2.getParentActivity());
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, hyg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(qx1Var2.getParentActivity());
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(oo6.a0 ? an.M(11.0f) : 0, an.M(9.0f), oo6.a0 ? 0 : an.M(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            hrd.s(imageView, i, null, mode);
                            TextView textView2 = new TextView(qx1Var2.getParentActivity());
                            hrd.X(textView2, i, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((oo6.a0 ? 5 : 3) | 48);
                            textView2.setText(an.X2(oo6.M0(2131751223, null)));
                            if (oo6.a0) {
                                linearLayout2.addView(textView2, hyg.o(-1, -2));
                                linearLayout2.addView(imageView, hyg.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, hyg.o(-2, -2));
                                linearLayout2.addView(textView2, hyg.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(qx1Var2.getParentActivity());
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, hyg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(qx1Var2.getParentActivity());
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(oo6.a0 ? an.M(11.0f) : 0, an.M(9.0f), oo6.a0 ? 0 : an.M(11.0f), 0);
                            hrd.s(imageView2, i, null, mode);
                            TextView textView3 = new TextView(qx1Var2.getParentActivity());
                            hrd.X(textView3, i, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((oo6.a0 ? 5 : 3) | 48);
                            textView3.setText(an.X2(oo6.M0(2131751222, null)));
                            if (oo6.a0) {
                                linearLayout3.addView(textView3, hyg.o(-1, -2));
                                linearLayout3.addView(imageView2, hyg.r(-2, -2, 5));
                            } else {
                                linearLayout3.addView(imageView2, hyg.o(-2, -2));
                                linearLayout3.addView(textView3, hyg.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error2.text)) {
                                alertDialog$Builder2.j(oo6.M0(2131751214, null), new qr1(qx1Var2, (byte) 6));
                                alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
                            } else {
                                TextView textView4 = new TextView(qx1Var2.getParentActivity());
                                hrd.X(textView4, i, null);
                                textView4.setTextSize(1, 16.0f);
                                dd9.p(textView4, (oo6.a0 ? 5 : 3) | 48, null, 2131751221);
                                linearLayout.addView(textView4, hyg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(oo6.M0(2131747396, null), null);
                            }
                            qx1Var2.showDialog(alertDialog$Builder2.a);
                            return;
                        }
                        if (twoStepVerificationActivity2 != null) {
                            twoStepVerificationActivity2.B0();
                            twoStepVerificationActivity2.finishFragment();
                        }
                        long d1 = hh7Var4.d1();
                        long j = hh7Var4.k.via_bot_id;
                        if (j != 0) {
                            d1 = j;
                        }
                        if (d1 > 0) {
                            TLRPC.User b22 = xoaVar4.getMessagesController().b2(Long.valueOf(d1));
                            if (b22 != null) {
                                str5 = a03.m(0, b22.first_name, b22.last_name);
                            }
                            str5 = null;
                        } else {
                            TLRPC.Chat O0 = xoaVar4.getMessagesController().O0(Long.valueOf(-d1));
                            if (O0 != null) {
                                str5 = O0.title;
                            }
                            str5 = null;
                        }
                        if (str5 == null) {
                            str5 = "bot";
                        }
                        TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth = (TL_keyboard.TL_inlineButtonTypeUrlAuth) wpc.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeUrlAuth.class);
                        if (tL_inlineButtonTypeUrlAuth != null) {
                            if (tLObject2 instanceof TLRPC.TL_urlAuthResultRequest) {
                                a68.b(false, xoaVar4.currentAccount, (z8d) tLObjectArr2[0], (TLRPC.TL_urlAuthResultRequest) tLObject2, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                return;
                            } else if (tLObject2 instanceof TLRPC.TL_urlAuthResultAccepted) {
                                a68.b(false, xoaVar4.currentAccount, (z8d) tLObjectArr2[0], (TLRPC.TL_urlAuthResultAccepted) tLObject2, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                return;
                            } else {
                                if (tLObject2 instanceof TLRPC.TL_urlAuthResultDefault) {
                                    dl.n0(qx1Var2, tL_inlineButtonTypeUrlAuth.url, false, true);
                                    return;
                                }
                                return;
                            }
                        }
                        if (wpc.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                            if (tLObject2 instanceof TLRPC.TL_payments_paymentFormStars) {
                                tfb.v(xoaVar4.currentAccount, false).X(hh7Var4, ((icd) tLObjectArr2[0]).invoice, (TLRPC.TL_payments_paymentFormStars) tLObject2, new cna(xoaVar4, str6, list2, (byte) 0), new wo0((byte) 26));
                                return;
                            }
                            if (tLObject2 instanceof TLRPC.PaymentForm) {
                                TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                xoaVar4.getMessagesController().q4(paymentForm.users, false);
                                qx1Var2.presentFragment(new p(paymentForm, hh7Var4, null, qx1Var2));
                                return;
                            } else if (!(tLObject2 instanceof xmc)) {
                                if (tLObject2 instanceof vmc) {
                                    qx1Var2.presentFragment(new p((vmc) tLObject2));
                                    return;
                                }
                                return;
                            } else {
                                Context context = LaunchActivity.N1;
                                if (context == null) {
                                    context = a.b;
                                }
                                xhb.v1(context, xoaVar4.currentAccount, (xmc) tLObject2, null);
                                return;
                            }
                        }
                        TLRPC.TL_messages_botCallbackAnswer tL_messages_botCallbackAnswer = (TLRPC.TL_messages_botCallbackAnswer) tLObject2;
                        TL_keyboard.TL_inlineButtonTypeCallback tL_inlineButtonTypeCallback = (TL_keyboard.TL_inlineButtonTypeCallback) wpc.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeCallback.class);
                        if (!z11 && tL_messages_botCallbackAnswer.cache_time != 0 && (tL_inlineButtonTypeCallback == null || !tL_inlineButtonTypeCallback.requires_password)) {
                            xoaVar4.getMessagesStorage().A1(str6, tL_messages_botCallbackAnswer);
                        }
                        String str7 = tL_messages_botCallbackAnswer.message;
                        if (str7 == null) {
                            if (tL_messages_botCallbackAnswer.url == null || qx1Var2.getParentActivity() == null) {
                                return;
                            }
                            TLRPC.User b23 = xoaVar4.getMessagesController().b2(Long.valueOf(d1));
                            boolean z13 = b23 != null && b23.verified;
                            if (!wpc.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                dl.n0(qx1Var2, tL_messages_botCallbackAnswer.url, false, false);
                                return;
                            }
                            TLRPC.MessageMedia messageMedia = hh7Var4.k.media;
                            TLRPC.TL_game tL_game = messageMedia instanceof TLRPC.TL_messageMediaGame ? messageMedia.game : null;
                            if (tL_game != null) {
                                qx1Var2.Dc(tL_game, hh7Var4, tL_messages_botCallbackAnswer.url, !z13 && cz6.x("askgame_", d1, wp7.w1(xoaVar4.currentAccount).c4, true), d1);
                                return;
                            }
                            return;
                        }
                        if (tL_messages_botCallbackAnswer.alert) {
                            if (qx1Var2.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(qx1Var2.getParentActivity());
                                alertDialog$Builder3.a.V = str5;
                                alertDialog$Builder3.j(oo6.M0(2131747396, null), null);
                                String str8 = tL_messages_botCallbackAnswer.message;
                                df dfVar = alertDialog$Builder3.a;
                                dfVar.X = str8;
                                qx1Var2.showDialog(dfVar);
                                return;
                            }
                            return;
                        }
                        if (qx1Var2.g3 == null && qx1Var2.f1 != null && qx1Var2.getParentActivity() != null) {
                            FrameLayout frameLayout = new FrameLayout(qx1Var2.getParentActivity());
                            qx1Var2.g3 = frameLayout;
                            qx1Var2.f1.addView(frameLayout, hyg.o(-1, 48));
                            qx1Var2.f1.i(11, qx1Var2.g3);
                            qx1Var2.f1.h(qx1Var2.g3);
                            TextView textView5 = new TextView(qx1Var2.getParentActivity());
                            qx1Var2.i3 = textView5;
                            textView5.setTextSize(1, 14.0f);
                            hrd.X(qx1Var2.i3, fqd.Qe, qx1Var2.getResourceProvider());
                            qx1Var2.i3.setTypeface(an.o());
                            qx1Var2.i3.setSingleLine(true);
                            TextView textView6 = qx1Var2.i3;
                            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                            textView6.setEllipsize(truncateAt);
                            qx1Var2.i3.setMaxLines(1);
                            qx1Var2.g3.addView(qx1Var2.i3, hyg.d(-2, -2.0f, 51, 8.0f, 5.0f, 8.0f, 0.0f));
                            TextView textView7 = new TextView(qx1Var2.getParentActivity());
                            qx1Var2.j3 = textView7;
                            textView7.setTextSize(1, 14.0f);
                            hrd.X(qx1Var2.j3, fqd.Re, qx1Var2.getResourceProvider());
                            qx1Var2.j3.setSingleLine(true);
                            qx1Var2.j3.setEllipsize(truncateAt);
                            qx1Var2.j3.setMaxLines(1);
                            qx1Var2.g3.addView(qx1Var2.j3, hyg.d(-2, -2.0f, 51, 8.0f, 23.0f, 8.0f, 0.0f));
                        }
                        FrameLayout frameLayout2 = qx1Var2.g3;
                        if (frameLayout2 == null || (u22Var = qx1Var2.f1) == null) {
                            return;
                        }
                        u22Var.j(frameLayout2, true, true);
                        qx1Var2.i3.setText(str5);
                        qx1Var2.j3.setText(o24.m(str7.replace('\n', ' '), qx1Var2.j3.getPaint().getFontMetricsInt(), false, null, 0));
                        yr1 yr1Var = qx1Var2.h3;
                        if (yr1Var != null) {
                            an.r(yr1Var);
                        }
                        yr1 yr1Var2 = new yr1(qx1Var2, (byte) 0);
                        qx1Var2.h3 = yr1Var2;
                        an.i3(yr1Var2, 3000L);
                    }
                });
                break;
        }
    }

    public /* synthetic */ jna(xoa xoaVar, String str, List list, boolean z, hh7 hh7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, qx1 qx1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, w2c w2cVar, boolean z2) {
        this.b = xoaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = hh7Var;
        this.c = keyboardButtonProto;
        this.f = qx1Var;
        this.h = twoStepVerificationActivity;
        this.i = tLObjectArr;
        this.j = w2cVar;
        this.k = z2;
    }

    public /* synthetic */ jna(xoa xoaVar, TLMethod tLMethod, hh7 hh7Var, String str, joa joaVar, boolean z, joa joaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = xoaVar;
        this.c = tLMethod;
        this.d = hh7Var;
        this.e = str;
        this.f = joaVar;
        this.g = z;
        this.h = joaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }
}
