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
import org.telegram.ui.m;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class aga implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ oha b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ dc7 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ Object l;

    public /* synthetic */ aga(oha ohaVar, jyd jydVar, TLMethod tLMethod, dc7 dc7Var, String str, aha ahaVar, boolean z, aha ahaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = ohaVar;
        this.l = jydVar;
        this.c = tLMethod;
        this.d = dc7Var;
        this.e = str;
        this.f = ahaVar;
        this.g = z;
        this.h = ahaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        final boolean z;
        byte b;
        boolean z2;
        byte b2 = this.a;
        Object obj = this.j;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.c;
        Object obj5 = this.l;
        switch (b2) {
            case 0:
                final jyd jydVar = (jyd) obj5;
                final TLMethod tLMethod = (TLMethod) obj4;
                final aha ahaVar = (aha) obj3;
                final aha ahaVar2 = (aha) obj2;
                final HashMap hashMap = (HashMap) obj;
                final byte b3 = 0;
                final oha ohaVar = this.b;
                final dc7 dc7Var = this.d;
                final String str = this.e;
                final boolean z3 = this.g;
                final Object obj6 = this.i;
                final boolean z4 = this.k;
                nm.h3(new Runnable() { // from class: nga
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = jydVar;
                        Object obj7 = tLObject;
                        switch (b4) {
                            case 0:
                                TLObject tLObject3 = (TLObject) obj7;
                                jyd jydVar2 = (jyd) tLObject2;
                                boolean z5 = tLObject3 instanceof TLRPC.TL_messageMediaDocument;
                                oha ohaVar2 = ohaVar;
                                TLMethod tLMethod2 = tLMethod;
                                dc7 dc7Var2 = dc7Var;
                                String str2 = str;
                                aha ahaVar3 = ahaVar;
                                boolean z6 = z3;
                                aha ahaVar4 = ahaVar2;
                                Object obj8 = obj6;
                                HashMap hashMap2 = hashMap;
                                boolean z7 = z4;
                                if (!z5) {
                                    if (!(tLObject3 instanceof TLRPC.TL_messageMediaPhoto)) {
                                        if (ahaVar4 != null) {
                                            ahaVar4.c();
                                            break;
                                        }
                                    } else {
                                        TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) tLObject3).photo;
                                        w8c w8cVar = new w8c((byte) 0);
                                        w8cVar.id = photo.id;
                                        w8cVar.access_hash = photo.access_hash;
                                        w8cVar.file_reference = photo.file_reference;
                                        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
                                        tL_inputMediaPhoto.id = w8cVar;
                                        jydVar2.answer.input_media = tL_inputMediaPhoto;
                                        ohaVar2.N(tLMethod2, dc7Var2, str2, ahaVar3, z6, ahaVar4, obj8, hashMap2, z7);
                                        break;
                                    }
                                } else {
                                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                                    z5c z5cVar = new z5c((byte) 0);
                                    z5cVar.id = document.id;
                                    z5cVar.access_hash = document.access_hash;
                                    z5cVar.file_reference = document.file_reference;
                                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                                    tL_inputMediaDocument.id = z5cVar;
                                    jydVar2.answer.input_media = tL_inputMediaDocument;
                                    ohaVar2.N(tLMethod2, dc7Var2, str2, ahaVar3, z6, ahaVar4, obj8, hashMap2, z7);
                                    break;
                                }
                                break;
                            default:
                                e eVar = (e) obj7;
                                Context context = eVar.getContext();
                                ule resourceProvider = eVar.getResourceProvider();
                                uk j = uk.j(((TLRPC.TL_inputMediaStakeDice) tLObject2).ton_amount, vk.b);
                                oha ohaVar3 = ohaVar;
                                TLMethod tLMethod3 = tLMethod;
                                dc7 dc7Var3 = dc7Var;
                                new vfe(context, resourceProvider, j, new ffa(ohaVar3, tLMethod3, dc7Var3, str, ahaVar, z3, ahaVar2, obj6, hashMap, z4, (byte) 0)).show();
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(dc7Var3);
                                ohaVar3.g(arrayList);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final TLMethod tLMethod2 = (TLMethod) obj4;
                final aha ahaVar3 = (aha) obj3;
                final aha ahaVar4 = (aha) obj2;
                final HashMap hashMap2 = (HashMap) obj;
                TLRPC.Message message = (TLRPC.Message) obj5;
                final oha ohaVar2 = this.b;
                final dc7 dc7Var2 = this.d;
                final String str2 = this.e;
                final boolean z5 = this.g;
                final Object obj7 = this.i;
                boolean z6 = this.k;
                if (tL_error != null && ((((z2 = tLMethod2 instanceof TLRPC.TL_messages_sendMedia)) || (tLMethod2 instanceof wwd) || (tLMethod2 instanceof xzd) || (tLMethod2 instanceof jyd)) && rh4.r(tL_error.text))) {
                    String str3 = tL_error.text;
                    if (str3 == null || !rh4.r(str3)) {
                        z = z6;
                        b = 0;
                    } else {
                        b = 0;
                        if (!str3.endsWith("COVER_EXPIRED")) {
                            z = z6;
                        } else if (z2) {
                            TLRPC.InputMedia inputMedia = ((TLRPC.TL_messages_sendMedia) tLMethod2).media;
                            if (inputMedia instanceof TLRPC.TL_inputMediaUploadedDocument) {
                                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = (TLRPC.TL_inputMediaUploadedDocument) inputMedia;
                                tL_inputMediaUploadedDocument.video_cover = null;
                                tL_inputMediaUploadedDocument.flags &= -65;
                            } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                                TLRPC.TL_inputMediaDocument tL_inputMediaDocument = (TLRPC.TL_inputMediaDocument) inputMedia;
                                tL_inputMediaDocument.video_cover = null;
                                tL_inputMediaDocument.flags &= -9;
                            } else {
                                if (inputMedia instanceof TLRPC.TL_inputMediaDocumentExternal) {
                                    TLRPC.TL_inputMediaDocumentExternal tL_inputMediaDocumentExternal = (TLRPC.TL_inputMediaDocumentExternal) inputMedia;
                                    tL_inputMediaDocumentExternal.video_cover = null;
                                    tL_inputMediaDocumentExternal.flags &= -5;
                                }
                                z = z6;
                            }
                            ohaVar2.N(tLMethod2, dc7Var2, str2, ahaVar3, z5, ahaVar4, obj7, hashMap2, z6);
                            break;
                        } else if (tLMethod2 instanceof wwd) {
                            TLRPC.InputMedia inputMedia2 = ((wwd) tLMethod2).media;
                            if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument2 = (TLRPC.TL_inputMediaUploadedDocument) inputMedia2;
                                tL_inputMediaUploadedDocument2.video_cover = null;
                                tL_inputMediaUploadedDocument2.flags &= -65;
                            } else if (inputMedia2 instanceof TLRPC.TL_inputMediaDocument) {
                                TLRPC.TL_inputMediaDocument tL_inputMediaDocument2 = (TLRPC.TL_inputMediaDocument) inputMedia2;
                                tL_inputMediaDocument2.video_cover = null;
                                tL_inputMediaDocument2.flags &= -9;
                            } else {
                                if (inputMedia2 instanceof TLRPC.TL_inputMediaDocumentExternal) {
                                    TLRPC.TL_inputMediaDocumentExternal tL_inputMediaDocumentExternal2 = (TLRPC.TL_inputMediaDocumentExternal) inputMedia2;
                                    tL_inputMediaDocumentExternal2.video_cover = null;
                                    tL_inputMediaDocumentExternal2.flags &= -5;
                                }
                                z = z6;
                            }
                            ohaVar2.N(tLMethod2, dc7Var2, str2, ahaVar3, z5, ahaVar4, obj7, hashMap2, z6);
                        } else if (tLMethod2 instanceof xzd) {
                            TLRPC.InputMedia inputMedia3 = ((xzd) tLMethod2).media;
                            if (inputMedia3 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument3 = (TLRPC.TL_inputMediaUploadedDocument) inputMedia3;
                                tL_inputMediaUploadedDocument3.video_cover = null;
                                tL_inputMediaUploadedDocument3.flags &= -65;
                            } else if (inputMedia3 instanceof TLRPC.TL_inputMediaDocument) {
                                TLRPC.TL_inputMediaDocument tL_inputMediaDocument3 = (TLRPC.TL_inputMediaDocument) inputMedia3;
                                tL_inputMediaDocument3.video_cover = null;
                                tL_inputMediaDocument3.flags &= -9;
                            } else {
                                if (inputMedia3 instanceof TLRPC.TL_inputMediaDocumentExternal) {
                                    TLRPC.TL_inputMediaDocumentExternal tL_inputMediaDocumentExternal3 = (TLRPC.TL_inputMediaDocumentExternal) inputMedia3;
                                    tL_inputMediaDocumentExternal3.video_cover = null;
                                    tL_inputMediaDocumentExternal3.flags &= -5;
                                }
                                z = z6;
                            }
                            ohaVar2.N(tLMethod2, dc7Var2, str2, ahaVar3, z5, ahaVar4, obj7, hashMap2, z6);
                        } else {
                            if (tLMethod2 instanceof jyd) {
                                TLRPC.InputMedia inputMedia4 = ((jyd) tLMethod2).answer.input_media;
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
                                ohaVar2.N(tLMethod2, dc7Var2, str2, ahaVar3, z5, ahaVar4, obj7, hashMap2, z6);
                            }
                            z = z6;
                        }
                    }
                    if (obj7 == null) {
                        if (ahaVar4 != null) {
                            nm.h3(new li7((Object) ohaVar2, (Object) message, z, (Object) tLMethod2, (Object) ahaVar4, (byte) 19));
                            break;
                        }
                    } else {
                        rh4 fileRefController = ohaVar2.getFileRefController();
                        Boolean valueOf = Boolean.valueOf(z5);
                        Boolean valueOf2 = Boolean.valueOf(z);
                        Object[] objArr = new Object[7];
                        objArr[b] = tLMethod2;
                        objArr[1] = dc7Var2;
                        objArr[2] = str2;
                        objArr[3] = ahaVar3;
                        objArr[4] = valueOf;
                        objArr[5] = ahaVar4;
                        objArr[6] = valueOf2;
                        fileRefController.u(objArr, obj7);
                        break;
                    }
                } else {
                    z = z6;
                    b = 0;
                }
                if (tL_error != null && (tLMethod2 instanceof TLRPC.TL_messages_sendMedia)) {
                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod2;
                    if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaStakeDice) {
                        if ("GAME_HASH_INVALID".equalsIgnoreCase(tL_error.text)) {
                            ohaVar2.getConnectionsManager().sendRequestTyped(new r0e((byte) 2), new lc(b), new nbf() { // from class: pga
                                @Override // nbf
                                public final void a(Object obj8, Object obj9) {
                                    ded dedVar = (ded) obj8;
                                    if (dedVar instanceof eed) {
                                        String str4 = ((eed) dedVar).game_hash;
                                        TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod2;
                                        TLRPC.InputMedia inputMedia5 = tL_messages_sendMedia2.media;
                                        if (inputMedia5 instanceof TLRPC.TL_inputMediaStakeDice) {
                                            ((TLRPC.TL_inputMediaStakeDice) inputMedia5).game_hash = str4;
                                        }
                                        oha.this.N(tL_messages_sendMedia2, dc7Var2, str2, ahaVar3, z5, ahaVar4, obj7, hashMap2, z);
                                    }
                                }
                            });
                            break;
                        } else if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                            final TLRPC.TL_inputMediaStakeDice tL_inputMediaStakeDice = (TLRPC.TL_inputMediaStakeDice) tL_messages_sendMedia.media;
                            final e T = LaunchActivity.T();
                            if (T != null) {
                                final byte b4 = 1;
                                final boolean z7 = z;
                                nm.h3(new Runnable() { // from class: nga
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TLObject tLObject2 = tL_inputMediaStakeDice;
                                        Object obj72 = T;
                                        switch (b42) {
                                            case 0:
                                                TLObject tLObject3 = (TLObject) obj72;
                                                jyd jydVar2 = (jyd) tLObject2;
                                                boolean z52 = tLObject3 instanceof TLRPC.TL_messageMediaDocument;
                                                oha ohaVar22 = ohaVar2;
                                                TLMethod tLMethod22 = tLMethod2;
                                                dc7 dc7Var22 = dc7Var2;
                                                String str22 = str2;
                                                aha ahaVar32 = ahaVar3;
                                                boolean z62 = z5;
                                                aha ahaVar42 = ahaVar4;
                                                Object obj8 = obj7;
                                                HashMap hashMap22 = hashMap2;
                                                boolean z72 = z7;
                                                if (!z52) {
                                                    if (!(tLObject3 instanceof TLRPC.TL_messageMediaPhoto)) {
                                                        if (ahaVar42 != null) {
                                                            ahaVar42.c();
                                                            break;
                                                        }
                                                    } else {
                                                        TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) tLObject3).photo;
                                                        w8c w8cVar = new w8c((byte) 0);
                                                        w8cVar.id = photo.id;
                                                        w8cVar.access_hash = photo.access_hash;
                                                        w8cVar.file_reference = photo.file_reference;
                                                        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
                                                        tL_inputMediaPhoto.id = w8cVar;
                                                        jydVar2.answer.input_media = tL_inputMediaPhoto;
                                                        ohaVar22.N(tLMethod22, dc7Var22, str22, ahaVar32, z62, ahaVar42, obj8, hashMap22, z72);
                                                        break;
                                                    }
                                                } else {
                                                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                                                    z5c z5cVar = new z5c((byte) 0);
                                                    z5cVar.id = document.id;
                                                    z5cVar.access_hash = document.access_hash;
                                                    z5cVar.file_reference = document.file_reference;
                                                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument5 = new TLRPC.TL_inputMediaDocument();
                                                    tL_inputMediaDocument5.id = z5cVar;
                                                    jydVar2.answer.input_media = tL_inputMediaDocument5;
                                                    ohaVar22.N(tLMethod22, dc7Var22, str22, ahaVar32, z62, ahaVar42, obj8, hashMap22, z72);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e eVar = (e) obj72;
                                                Context context = eVar.getContext();
                                                ule resourceProvider = eVar.getResourceProvider();
                                                uk j = uk.j(((TLRPC.TL_inputMediaStakeDice) tLObject2).ton_amount, vk.b);
                                                oha ohaVar3 = ohaVar2;
                                                TLMethod tLMethod3 = tLMethod2;
                                                dc7 dc7Var3 = dc7Var2;
                                                new vfe(context, resourceProvider, j, new ffa(ohaVar3, tLMethod3, dc7Var3, str2, ahaVar3, z5, ahaVar4, obj7, hashMap2, z7, (byte) 0)).show();
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add(dc7Var3);
                                                ohaVar3.g(arrayList);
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
                if (!(tLMethod2 instanceof jyd)) {
                    if (!(tLMethod2 instanceof xzd)) {
                        nm.h3(new qga(ohaVar2, z, tL_error, message, tLObject, dc7Var2, hashMap2, str2, tLMethod2));
                        break;
                    } else {
                        nm.h3(new qga(ohaVar2, tL_error, message, tLObject, dc7Var2, str2, hashMap2, z, tLMethod2));
                        break;
                    }
                } else {
                    nm.h3(new zfa(ohaVar2, tL_error, message, tLObject, dc7Var2, str2, hashMap2, z, tLMethod2));
                    break;
                }
                break;
            default:
                final List list = (List) obj5;
                final TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) obj4;
                final yv1 yv1Var = (yv1) obj3;
                final TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                final TLObject[] tLObjectArr = (TLObject[]) this.i;
                final p5c p5cVar = (p5c) obj;
                final oha ohaVar3 = this.b;
                final String str4 = this.e;
                final boolean z8 = this.g;
                final dc7 dc7Var3 = this.d;
                final boolean z9 = this.k;
                nm.h3(new Runnable() { // from class: xga
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str5;
                        b12 b12Var;
                        final oha ohaVar4 = oha.this;
                        String str6 = str4;
                        List list2 = list;
                        boolean z10 = z8;
                        TLObject tLObject2 = tLObject;
                        final dc7 dc7Var4 = dc7Var3;
                        final TL_keyboard.KeyboardButtonProto keyboardButtonProto2 = keyboardButtonProto;
                        final yv1 yv1Var2 = yv1Var;
                        final TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        TLObject[] tLObjectArr2 = tLObjectArr;
                        TLRPC.TL_error tL_error2 = tL_error;
                        p5c p5cVar2 = p5cVar;
                        final boolean z11 = z9;
                        ohaVar4.r.remove(str6);
                        list2.remove(str6);
                        if (z10 && tLObject2 == null) {
                            ohaVar4.m0(false, dc7Var4, keyboardButtonProto2, null, null, yv1Var2);
                            return;
                        }
                        if (tLObject2 == null) {
                            if (tL_error2 == null || yv1Var2.getParentActivity() == null) {
                                return;
                            }
                            if ("PASSWORD_HASH_INVALID".equals(tL_error2.text)) {
                                if (p5cVar2 == null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yv1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = fj6.M0(2131752965, null);
                                    alertDialog$Builder.a.X = nm.X2(fj6.a0("BotOwnershipTransferReadyAlertText", null, 2131752962, new Object[0]));
                                    alertDialog$Builder.j(fj6.M0(2131752963, null), new kh(ohaVar4, z11, dc7Var4, keyboardButtonProto2, yv1Var2));
                                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                    yv1Var2.showDialog(alertDialog$Builder.a);
                                    return;
                                }
                                return;
                            }
                            if (!"PASSWORD_MISSING".equals(tL_error2.text) && !tL_error2.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error2.text.startsWith("SESSION_TOO_FRESH_")) {
                                if ("SRP_ID_INVALID".equals(tL_error2.text)) {
                                    ConnectionsManager.getInstance(ohaVar4.currentAccount).sendRequest(new rnd(), new RequestDelegate() { // from class: vfa
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject3, TLRPC.TL_error tL_error3) {
                                            nm.h3(new ay6(ohaVar4, tL_error3, tLObject3, twoStepVerificationActivity2, z11, dc7Var4, keyboardButtonProto2, yv1Var2));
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
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(yv1Var2.getParentActivity());
                            alertDialog$Builder2.a.V = fj6.M0(2131751220, null);
                            LinearLayout linearLayout = new LinearLayout(yv1Var2.getParentActivity());
                            linearLayout.setPadding(nm.M(24.0f), nm.M(2.0f), nm.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(yv1Var2.getParentActivity());
                            int i = yle.d5;
                            ane.X(textView, i, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((fj6.a0 ? 5 : 3) | 48);
                            y69.q("BotOwnershipTransferAlertText", null, 2131752964, new Object[0], textView);
                            linearLayout.addView(textView, euh.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(yv1Var2.getParentActivity());
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, euh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(yv1Var2.getParentActivity());
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(fj6.a0 ? nm.M(11.0f) : 0, nm.M(9.0f), fj6.a0 ? 0 : nm.M(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            ane.s(imageView, i, null, mode);
                            TextView textView2 = new TextView(yv1Var2.getParentActivity());
                            ane.X(textView2, i, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((fj6.a0 ? 5 : 3) | 48);
                            textView2.setText(nm.X2(fj6.M0(2131751223, null)));
                            if (fj6.a0) {
                                linearLayout2.addView(textView2, euh.o(-1, -2));
                                linearLayout2.addView(imageView, euh.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, euh.o(-2, -2));
                                linearLayout2.addView(textView2, euh.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(yv1Var2.getParentActivity());
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, euh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(yv1Var2.getParentActivity());
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(fj6.a0 ? nm.M(11.0f) : 0, nm.M(9.0f), fj6.a0 ? 0 : nm.M(11.0f), 0);
                            ane.s(imageView2, i, null, mode);
                            TextView textView3 = new TextView(yv1Var2.getParentActivity());
                            ane.X(textView3, i, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((fj6.a0 ? 5 : 3) | 48);
                            textView3.setText(nm.X2(fj6.M0(2131751222, null)));
                            if (fj6.a0) {
                                linearLayout3.addView(textView3, euh.o(-1, -2));
                                linearLayout3.addView(imageView2, euh.r(-2, -2, 5));
                            } else {
                                linearLayout3.addView(imageView2, euh.o(-2, -2));
                                linearLayout3.addView(textView3, euh.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error2.text)) {
                                alertDialog$Builder2.j(fj6.M0(2131751214, null), new iq1(yv1Var2, (byte) 6));
                                alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                            } else {
                                TextView textView4 = new TextView(yv1Var2.getParentActivity());
                                ane.X(textView4, i, null);
                                textView4.setTextSize(1, 16.0f);
                                y69.p(textView4, (fj6.a0 ? 5 : 3) | 48, null, 2131751221);
                                linearLayout.addView(textView4, euh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(fj6.M0(2131747363, null), null);
                            }
                            yv1Var2.showDialog(alertDialog$Builder2.a);
                            return;
                        }
                        if (twoStepVerificationActivity2 != null) {
                            twoStepVerificationActivity2.B0();
                            twoStepVerificationActivity2.finishFragment();
                        }
                        long d1 = dc7Var4.d1();
                        long j = dc7Var4.k.via_bot_id;
                        if (j != 0) {
                            d1 = j;
                        }
                        if (d1 > 0) {
                            k2d b22 = ohaVar4.getMessagesController().b2(Long.valueOf(d1));
                            if (b22 != null) {
                                str5 = jx2.m(0, b22.first_name, b22.last_name);
                            }
                            str5 = null;
                        } else {
                            bxb O0 = ohaVar4.getMessagesController().O0(Long.valueOf(-d1));
                            if (O0 != null) {
                                str5 = O0.title;
                            }
                            str5 = null;
                        }
                        if (str5 == null) {
                            str5 = "bot";
                        }
                        TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth = (TL_keyboard.TL_inlineButtonTypeUrlAuth) hmd.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeUrlAuth.class);
                        if (tL_inlineButtonTypeUrlAuth != null) {
                            if (tLObject2 instanceof j2d) {
                                n08.b(false, ohaVar4.currentAccount, (e5e) tLObjectArr2[0], (j2d) tLObject2, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                return;
                            } else if (tLObject2 instanceof h2d) {
                                n08.b(false, ohaVar4.currentAccount, (e5e) tLObjectArr2[0], (h2d) tLObject2, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                return;
                            } else {
                                if (tLObject2 instanceof i2d) {
                                    qk.n0(yv1Var2, tL_inlineButtonTypeUrlAuth.url, false, true);
                                    return;
                                }
                                return;
                            }
                        }
                        if (hmd.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                            if (tLObject2 instanceof vhd) {
                                h7b.v(ohaVar4.currentAccount, false).X(dc7Var4, ((n8e) tLObjectArr2[0]).invoice, (vhd) tLObject2, new tfa(ohaVar4, str6, list2, (byte) 0), new ao0((byte) 27));
                                return;
                            }
                            if (tLObject2 instanceof shd) {
                                shd shdVar = (shd) tLObject2;
                                ohaVar4.getMessagesController().o4(shdVar.users, false);
                                yv1Var2.presentFragment(new m(shdVar, dc7Var4, null, yv1Var2));
                                return;
                            } else if (!(tLObject2 instanceof yhd)) {
                                if (tLObject2 instanceof whd) {
                                    yv1Var2.presentFragment(new m((whd) tLObject2));
                                    return;
                                }
                                return;
                            } else {
                                Context context = LaunchActivity.N1;
                                if (context == null) {
                                    context = a.b;
                                }
                                l9b.v1(context, ohaVar4.currentAccount, (yhd) tLObject2, null);
                                return;
                            }
                        }
                        ddd dddVar = (ddd) tLObject2;
                        TL_keyboard.TL_inlineButtonTypeCallback tL_inlineButtonTypeCallback = (TL_keyboard.TL_inlineButtonTypeCallback) hmd.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeCallback.class);
                        if (!z10 && dddVar.cache_time != 0 && (tL_inlineButtonTypeCallback == null || !tL_inlineButtonTypeCallback.requires_password)) {
                            ohaVar4.getMessagesStorage().B1(str6, dddVar);
                        }
                        String str7 = dddVar.message;
                        if (str7 == null) {
                            if (dddVar.url == null || yv1Var2.getParentActivity() == null) {
                                return;
                            }
                            k2d b23 = ohaVar4.getMessagesController().b2(Long.valueOf(d1));
                            boolean z12 = b23 != null && b23.verified;
                            if (!hmd.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                qk.n0(yv1Var2, dddVar.url, false, false);
                                return;
                            }
                            TLRPC.MessageMedia messageMedia = dc7Var4.k.media;
                            j3c j3cVar = messageMedia instanceof TLRPC.TL_messageMediaGame ? messageMedia.game : null;
                            if (j3cVar != null) {
                                yv1Var2.Fc(j3cVar, dc7Var4, dddVar.url, !z12 && zt6.y("askgame_", d1, mk7.w1(ohaVar4.currentAccount).c4, true), d1);
                                return;
                            }
                            return;
                        }
                        if (dddVar.alert) {
                            if (yv1Var2.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(yv1Var2.getParentActivity());
                                alertDialog$Builder3.a.V = str5;
                                alertDialog$Builder3.j(fj6.M0(2131747363, null), null);
                                String str8 = dddVar.message;
                                ze zeVar = alertDialog$Builder3.a;
                                zeVar.X = str8;
                                yv1Var2.showDialog(zeVar);
                                return;
                            }
                            return;
                        }
                        if (yv1Var2.g3 == null && yv1Var2.f1 != null && yv1Var2.getParentActivity() != null) {
                            FrameLayout frameLayout = new FrameLayout(yv1Var2.getParentActivity());
                            yv1Var2.g3 = frameLayout;
                            yv1Var2.f1.addView(frameLayout, euh.o(-1, 48));
                            yv1Var2.f1.i(11, yv1Var2.g3);
                            yv1Var2.f1.h(yv1Var2.g3);
                            TextView textView5 = new TextView(yv1Var2.getParentActivity());
                            yv1Var2.i3 = textView5;
                            textView5.setTextSize(1, 14.0f);
                            ane.X(yv1Var2.i3, yle.Qe, yv1Var2.getResourceProvider());
                            yv1Var2.i3.setTypeface(nm.o());
                            yv1Var2.i3.setSingleLine(true);
                            TextView textView6 = yv1Var2.i3;
                            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                            textView6.setEllipsize(truncateAt);
                            yv1Var2.i3.setMaxLines(1);
                            yv1Var2.g3.addView(yv1Var2.i3, euh.d(-2, -2.0f, 51, 8.0f, 5.0f, 8.0f, 0.0f));
                            TextView textView7 = new TextView(yv1Var2.getParentActivity());
                            yv1Var2.j3 = textView7;
                            textView7.setTextSize(1, 14.0f);
                            ane.X(yv1Var2.j3, yle.Re, yv1Var2.getResourceProvider());
                            yv1Var2.j3.setSingleLine(true);
                            yv1Var2.j3.setEllipsize(truncateAt);
                            yv1Var2.j3.setMaxLines(1);
                            yv1Var2.g3.addView(yv1Var2.j3, euh.d(-2, -2.0f, 51, 8.0f, 23.0f, 8.0f, 0.0f));
                        }
                        FrameLayout frameLayout2 = yv1Var2.g3;
                        if (frameLayout2 == null || (b12Var = yv1Var2.f1) == null) {
                            return;
                        }
                        b12Var.j(frameLayout2, true, true);
                        yv1Var2.i3.setText(str5);
                        yv1Var2.j3.setText(oz3.m(str7.replace('\n', ' '), yv1Var2.j3.getPaint().getFontMetricsInt(), false, null, 0));
                        qq1 qq1Var = yv1Var2.h3;
                        if (qq1Var != null) {
                            nm.r(qq1Var);
                        }
                        qq1 qq1Var2 = new qq1(yv1Var2, (byte) 0);
                        yv1Var2.h3 = qq1Var2;
                        nm.i3(qq1Var2, 3000L);
                    }
                });
                break;
        }
    }

    public /* synthetic */ aga(oha ohaVar, String str, List list, boolean z, dc7 dc7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, yv1 yv1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, p5c p5cVar, boolean z2) {
        this.b = ohaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = dc7Var;
        this.c = keyboardButtonProto;
        this.f = yv1Var;
        this.h = twoStepVerificationActivity;
        this.i = tLObjectArr;
        this.j = p5cVar;
        this.k = z2;
    }

    public /* synthetic */ aga(oha ohaVar, TLMethod tLMethod, dc7 dc7Var, String str, aha ahaVar, boolean z, aha ahaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = ohaVar;
        this.c = tLMethod;
        this.d = dc7Var;
        this.e = str;
        this.f = ahaVar;
        this.g = z;
        this.h = ahaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }
}
