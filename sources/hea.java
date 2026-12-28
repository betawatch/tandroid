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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class hea implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ vfa b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ xa7 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ Object l;

    public /* synthetic */ hea(vfa vfaVar, ovd ovdVar, TLMethod tLMethod, xa7 xa7Var, String str, hfa hfaVar, boolean z, hfa hfaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = vfaVar;
        this.l = ovdVar;
        this.c = tLMethod;
        this.d = xa7Var;
        this.e = str;
        this.f = hfaVar;
        this.g = z;
        this.h = hfaVar2;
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
                final ovd ovdVar = (ovd) obj5;
                final TLMethod tLMethod = (TLMethod) obj4;
                final hfa hfaVar = (hfa) obj3;
                final hfa hfaVar2 = (hfa) obj2;
                final HashMap hashMap = (HashMap) obj;
                final byte b3 = 0;
                final vfa vfaVar = this.b;
                final xa7 xa7Var = this.d;
                final String str = this.e;
                final boolean z3 = this.g;
                final Object obj6 = this.i;
                final boolean z4 = this.k;
                nm.h3(new Runnable() { // from class: uea
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = ovdVar;
                        Object obj7 = tLObject;
                        switch (b4) {
                            case 0:
                                TLObject tLObject3 = (TLObject) obj7;
                                ovd ovdVar2 = (ovd) tLObject2;
                                boolean z5 = tLObject3 instanceof TLRPC.TL_messageMediaDocument;
                                vfa vfaVar2 = vfaVar;
                                TLMethod tLMethod2 = tLMethod;
                                xa7 xa7Var2 = xa7Var;
                                String str2 = str;
                                hfa hfaVar3 = hfaVar;
                                boolean z6 = z3;
                                hfa hfaVar4 = hfaVar2;
                                Object obj8 = obj6;
                                HashMap hashMap2 = hashMap;
                                boolean z7 = z4;
                                if (!z5) {
                                    if (!(tLObject3 instanceof TLRPC.TL_messageMediaPhoto)) {
                                        if (hfaVar4 != null) {
                                            hfaVar4.c();
                                            break;
                                        }
                                    } else {
                                        TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) tLObject3).photo;
                                        f6c f6cVar = new f6c((byte) 0);
                                        f6cVar.id = photo.id;
                                        f6cVar.access_hash = photo.access_hash;
                                        f6cVar.file_reference = photo.file_reference;
                                        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
                                        tL_inputMediaPhoto.id = f6cVar;
                                        ovdVar2.answer.input_media = tL_inputMediaPhoto;
                                        vfaVar2.N(tLMethod2, xa7Var2, str2, hfaVar3, z6, hfaVar4, obj8, hashMap2, z7);
                                        break;
                                    }
                                } else {
                                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                                    i3c i3cVar = new i3c((byte) 0);
                                    i3cVar.id = document.id;
                                    i3cVar.access_hash = document.access_hash;
                                    i3cVar.file_reference = document.file_reference;
                                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                                    tL_inputMediaDocument.id = i3cVar;
                                    ovdVar2.answer.input_media = tL_inputMediaDocument;
                                    vfaVar2.N(tLMethod2, xa7Var2, str2, hfaVar3, z6, hfaVar4, obj8, hashMap2, z7);
                                    break;
                                }
                                break;
                            default:
                                e eVar = (e) obj7;
                                Context context = eVar.getContext();
                                wie resourceProvider = eVar.getResourceProvider();
                                uk j = uk.j(((TLRPC.TL_inputMediaStakeDice) tLObject2).ton_amount, vk.b);
                                vfa vfaVar3 = vfaVar;
                                TLMethod tLMethod3 = tLMethod;
                                xa7 xa7Var3 = xa7Var;
                                new zce(context, resourceProvider, j, new lda(vfaVar3, tLMethod3, xa7Var3, str, hfaVar, z3, hfaVar2, obj6, hashMap, z4, (byte) 0)).show();
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(xa7Var3);
                                vfaVar3.g(arrayList);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final TLMethod tLMethod2 = (TLMethod) obj4;
                final hfa hfaVar3 = (hfa) obj3;
                final hfa hfaVar4 = (hfa) obj2;
                final HashMap hashMap2 = (HashMap) obj;
                TLRPC.Message message = (TLRPC.Message) obj5;
                final vfa vfaVar2 = this.b;
                final xa7 xa7Var2 = this.d;
                final String str2 = this.e;
                final boolean z5 = this.g;
                final Object obj7 = this.i;
                boolean z6 = this.k;
                if (tL_error != null && ((((z2 = tLMethod2 instanceof TLRPC.TL_messages_sendMedia)) || (tLMethod2 instanceof bud) || (tLMethod2 instanceof cxd) || (tLMethod2 instanceof ovd)) && qh4.r(tL_error.text))) {
                    String str3 = tL_error.text;
                    if (str3 == null || !qh4.r(str3)) {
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
                            vfaVar2.N(tLMethod2, xa7Var2, str2, hfaVar3, z5, hfaVar4, obj7, hashMap2, z6);
                            break;
                        } else if (tLMethod2 instanceof bud) {
                            TLRPC.InputMedia inputMedia2 = ((bud) tLMethod2).media;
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
                            vfaVar2.N(tLMethod2, xa7Var2, str2, hfaVar3, z5, hfaVar4, obj7, hashMap2, z6);
                        } else if (tLMethod2 instanceof cxd) {
                            TLRPC.InputMedia inputMedia3 = ((cxd) tLMethod2).media;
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
                            vfaVar2.N(tLMethod2, xa7Var2, str2, hfaVar3, z5, hfaVar4, obj7, hashMap2, z6);
                        } else {
                            if (tLMethod2 instanceof ovd) {
                                TLRPC.InputMedia inputMedia4 = ((ovd) tLMethod2).answer.input_media;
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
                                vfaVar2.N(tLMethod2, xa7Var2, str2, hfaVar3, z5, hfaVar4, obj7, hashMap2, z6);
                            }
                            z = z6;
                        }
                    }
                    if (obj7 == null) {
                        if (hfaVar4 != null) {
                            nm.h3(new gh7((Object) vfaVar2, (Object) message, z, (Object) tLMethod2, (Object) hfaVar4, (byte) 19));
                            break;
                        }
                    } else {
                        qh4 fileRefController = vfaVar2.getFileRefController();
                        Boolean valueOf = Boolean.valueOf(z5);
                        Boolean valueOf2 = Boolean.valueOf(z);
                        Object[] objArr = new Object[7];
                        objArr[b] = tLMethod2;
                        objArr[1] = xa7Var2;
                        objArr[2] = str2;
                        objArr[3] = hfaVar3;
                        objArr[4] = valueOf;
                        objArr[5] = hfaVar4;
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
                            vfaVar2.getConnectionsManager().sendRequestTyped(new wxd((byte) 2), new lc(b), new w7f() { // from class: wea
                                @Override // w7f
                                public final void a(Object obj8, Object obj9) {
                                    jbd jbdVar = (jbd) obj8;
                                    if (jbdVar instanceof kbd) {
                                        String str4 = ((kbd) jbdVar).game_hash;
                                        TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod2;
                                        TLRPC.InputMedia inputMedia5 = tL_messages_sendMedia2.media;
                                        if (inputMedia5 instanceof TLRPC.TL_inputMediaStakeDice) {
                                            ((TLRPC.TL_inputMediaStakeDice) inputMedia5).game_hash = str4;
                                        }
                                        vfa.this.N(tL_messages_sendMedia2, xa7Var2, str2, hfaVar3, z5, hfaVar4, obj7, hashMap2, z);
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
                                nm.h3(new Runnable() { // from class: uea
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TLObject tLObject2 = tL_inputMediaStakeDice;
                                        Object obj72 = T;
                                        switch (b42) {
                                            case 0:
                                                TLObject tLObject3 = (TLObject) obj72;
                                                ovd ovdVar2 = (ovd) tLObject2;
                                                boolean z52 = tLObject3 instanceof TLRPC.TL_messageMediaDocument;
                                                vfa vfaVar22 = vfaVar2;
                                                TLMethod tLMethod22 = tLMethod2;
                                                xa7 xa7Var22 = xa7Var2;
                                                String str22 = str2;
                                                hfa hfaVar32 = hfaVar3;
                                                boolean z62 = z5;
                                                hfa hfaVar42 = hfaVar4;
                                                Object obj8 = obj7;
                                                HashMap hashMap22 = hashMap2;
                                                boolean z72 = z7;
                                                if (!z52) {
                                                    if (!(tLObject3 instanceof TLRPC.TL_messageMediaPhoto)) {
                                                        if (hfaVar42 != null) {
                                                            hfaVar42.c();
                                                            break;
                                                        }
                                                    } else {
                                                        TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) tLObject3).photo;
                                                        f6c f6cVar = new f6c((byte) 0);
                                                        f6cVar.id = photo.id;
                                                        f6cVar.access_hash = photo.access_hash;
                                                        f6cVar.file_reference = photo.file_reference;
                                                        TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
                                                        tL_inputMediaPhoto.id = f6cVar;
                                                        ovdVar2.answer.input_media = tL_inputMediaPhoto;
                                                        vfaVar22.N(tLMethod22, xa7Var22, str22, hfaVar32, z62, hfaVar42, obj8, hashMap22, z72);
                                                        break;
                                                    }
                                                } else {
                                                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                                                    i3c i3cVar = new i3c((byte) 0);
                                                    i3cVar.id = document.id;
                                                    i3cVar.access_hash = document.access_hash;
                                                    i3cVar.file_reference = document.file_reference;
                                                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument5 = new TLRPC.TL_inputMediaDocument();
                                                    tL_inputMediaDocument5.id = i3cVar;
                                                    ovdVar2.answer.input_media = tL_inputMediaDocument5;
                                                    vfaVar22.N(tLMethod22, xa7Var22, str22, hfaVar32, z62, hfaVar42, obj8, hashMap22, z72);
                                                    break;
                                                }
                                                break;
                                            default:
                                                e eVar = (e) obj72;
                                                Context context = eVar.getContext();
                                                wie resourceProvider = eVar.getResourceProvider();
                                                uk j = uk.j(((TLRPC.TL_inputMediaStakeDice) tLObject2).ton_amount, vk.b);
                                                vfa vfaVar3 = vfaVar2;
                                                TLMethod tLMethod3 = tLMethod2;
                                                xa7 xa7Var3 = xa7Var2;
                                                new zce(context, resourceProvider, j, new lda(vfaVar3, tLMethod3, xa7Var3, str2, hfaVar3, z5, hfaVar4, obj7, hashMap2, z7, (byte) 0)).show();
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.add(xa7Var3);
                                                vfaVar3.g(arrayList);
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
                if (!(tLMethod2 instanceof ovd)) {
                    if (!(tLMethod2 instanceof cxd)) {
                        nm.h3(new xea(vfaVar2, z, tL_error, message, tLObject, xa7Var2, hashMap2, str2, tLMethod2));
                        break;
                    } else {
                        nm.h3(new xea(vfaVar2, tL_error, message, tLObject, xa7Var2, str2, hashMap2, z, tLMethod2));
                        break;
                    }
                } else {
                    nm.h3(new gea(vfaVar2, tL_error, message, tLObject, xa7Var2, str2, hashMap2, z, tLMethod2));
                    break;
                }
                break;
            default:
                final List list = (List) obj5;
                final TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) obj4;
                final yv1 yv1Var = (yv1) obj3;
                final TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                final TLObject[] tLObjectArr = (TLObject[]) this.i;
                final y2c y2cVar = (y2c) obj;
                final vfa vfaVar3 = this.b;
                final String str4 = this.e;
                final boolean z8 = this.g;
                final xa7 xa7Var3 = this.d;
                final boolean z9 = this.k;
                nm.h3(new Runnable() { // from class: efa
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str5;
                        a12 a12Var;
                        final vfa vfaVar4 = vfa.this;
                        String str6 = str4;
                        List list2 = list;
                        boolean z10 = z8;
                        TLObject tLObject2 = tLObject;
                        final xa7 xa7Var4 = xa7Var3;
                        final TL_keyboard.KeyboardButtonProto keyboardButtonProto2 = keyboardButtonProto;
                        final yv1 yv1Var2 = yv1Var;
                        final TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        TLObject[] tLObjectArr2 = tLObjectArr;
                        TLRPC.TL_error tL_error2 = tL_error;
                        y2c y2cVar2 = y2cVar;
                        final boolean z11 = z9;
                        vfaVar4.r.remove(str6);
                        list2.remove(str6);
                        if (z10 && tLObject2 == null) {
                            vfaVar4.m0(false, xa7Var4, keyboardButtonProto2, null, null, yv1Var2);
                            return;
                        }
                        if (tLObject2 == null) {
                            if (tL_error2 == null || yv1Var2.getParentActivity() == null) {
                                return;
                            }
                            if ("PASSWORD_HASH_INVALID".equals(tL_error2.text)) {
                                if (y2cVar2 == null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yv1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = ki6.M0(2131752965, null);
                                    alertDialog$Builder.a.X = nm.X2(ki6.a0("BotOwnershipTransferReadyAlertText", null, 2131752962, new Object[0]));
                                    alertDialog$Builder.j(ki6.M0(2131752963, null), new kh(vfaVar4, z11, xa7Var4, keyboardButtonProto2, yv1Var2));
                                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                    yv1Var2.showDialog(alertDialog$Builder.a);
                                    return;
                                }
                                return;
                            }
                            if (!"PASSWORD_MISSING".equals(tL_error2.text) && !tL_error2.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error2.text.startsWith("SESSION_TOO_FRESH_")) {
                                if ("SRP_ID_INVALID".equals(tL_error2.text)) {
                                    ConnectionsManager.getInstance(vfaVar4.currentAccount).sendRequest(new wkd(), new RequestDelegate() { // from class: cea
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject3, TLRPC.TL_error tL_error3) {
                                            nm.h3(new uw6(vfaVar4, tL_error3, tLObject3, twoStepVerificationActivity2, z11, xa7Var4, keyboardButtonProto2, yv1Var2));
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
                            alertDialog$Builder2.a.V = ki6.M0(2131751220, null);
                            LinearLayout linearLayout = new LinearLayout(yv1Var2.getParentActivity());
                            linearLayout.setPadding(nm.M(24.0f), nm.M(2.0f), nm.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(yv1Var2.getParentActivity());
                            int i = aje.d5;
                            cke.X(textView, i, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((ki6.a0 ? 5 : 3) | 48);
                            g59.q("BotOwnershipTransferAlertText", null, 2131752964, new Object[0], textView);
                            linearLayout.addView(textView, nqh.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(yv1Var2.getParentActivity());
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, nqh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(yv1Var2.getParentActivity());
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(ki6.a0 ? nm.M(11.0f) : 0, nm.M(9.0f), ki6.a0 ? 0 : nm.M(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            cke.s(imageView, i, null, mode);
                            TextView textView2 = new TextView(yv1Var2.getParentActivity());
                            cke.X(textView2, i, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((ki6.a0 ? 5 : 3) | 48);
                            textView2.setText(nm.X2(ki6.M0(2131751223, null)));
                            if (ki6.a0) {
                                linearLayout2.addView(textView2, nqh.o(-1, -2));
                                linearLayout2.addView(imageView, nqh.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, nqh.o(-2, -2));
                                linearLayout2.addView(textView2, nqh.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(yv1Var2.getParentActivity());
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, nqh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(yv1Var2.getParentActivity());
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(ki6.a0 ? nm.M(11.0f) : 0, nm.M(9.0f), ki6.a0 ? 0 : nm.M(11.0f), 0);
                            cke.s(imageView2, i, null, mode);
                            TextView textView3 = new TextView(yv1Var2.getParentActivity());
                            cke.X(textView3, i, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((ki6.a0 ? 5 : 3) | 48);
                            textView3.setText(nm.X2(ki6.M0(2131751222, null)));
                            if (ki6.a0) {
                                linearLayout3.addView(textView3, nqh.o(-1, -2));
                                linearLayout3.addView(imageView2, nqh.r(-2, -2, 5));
                            } else {
                                linearLayout3.addView(imageView2, nqh.o(-2, -2));
                                linearLayout3.addView(textView3, nqh.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error2.text)) {
                                alertDialog$Builder2.j(ki6.M0(2131751214, null), new gq1(yv1Var2, (byte) 6));
                                alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                            } else {
                                TextView textView4 = new TextView(yv1Var2.getParentActivity());
                                cke.X(textView4, i, null);
                                textView4.setTextSize(1, 16.0f);
                                g59.p(textView4, (ki6.a0 ? 5 : 3) | 48, null, 2131751221);
                                linearLayout.addView(textView4, nqh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                alertDialog$Builder2.g(ki6.M0(2131747396, null), null);
                            }
                            yv1Var2.showDialog(alertDialog$Builder2.a);
                            return;
                        }
                        if (twoStepVerificationActivity2 != null) {
                            twoStepVerificationActivity2.B0();
                            twoStepVerificationActivity2.finishFragment();
                        }
                        long d1 = xa7Var4.d1();
                        long j = xa7Var4.k.via_bot_id;
                        if (j != 0) {
                            d1 = j;
                        }
                        if (d1 > 0) {
                            qzc b22 = vfaVar4.getMessagesController().b2(Long.valueOf(d1));
                            if (b22 != null) {
                                str5 = hx2.m(0, b22.first_name, b22.last_name);
                            }
                            str5 = null;
                        } else {
                            tub O0 = vfaVar4.getMessagesController().O0(Long.valueOf(-d1));
                            if (O0 != null) {
                                str5 = O0.title;
                            }
                            str5 = null;
                        }
                        if (str5 == null) {
                            str5 = "bot";
                        }
                        TL_keyboard.TL_inlineButtonTypeUrlAuth tL_inlineButtonTypeUrlAuth = (TL_keyboard.TL_inlineButtonTypeUrlAuth) njd.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeUrlAuth.class);
                        if (tL_inlineButtonTypeUrlAuth != null) {
                            if (tLObject2 instanceof pzc) {
                                hz7.b(false, vfaVar4.currentAccount, (h2e) tLObjectArr2[0], (pzc) tLObject2, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                return;
                            } else if (tLObject2 instanceof nzc) {
                                hz7.b(false, vfaVar4.currentAccount, (h2e) tLObjectArr2[0], (nzc) tLObject2, tL_inlineButtonTypeUrlAuth.url, null, null, false, null);
                                return;
                            } else {
                                if (tLObject2 instanceof ozc) {
                                    qk.n0(yv1Var2, tL_inlineButtonTypeUrlAuth.url, false, true);
                                    return;
                                }
                                return;
                            }
                        }
                        if (njd.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                            if (tLObject2 instanceof bfd) {
                                o5b.v(vfaVar4.currentAccount, false).X(xa7Var4, ((q5e) tLObjectArr2[0]).invoice, (bfd) tLObject2, new aea(vfaVar4, str6, list2, (byte) 0), new ao0((byte) 26));
                                return;
                            }
                            if (tLObject2 instanceof yed) {
                                yed yedVar = (yed) tLObject2;
                                vfaVar4.getMessagesController().q4(yedVar.users, false);
                                yv1Var2.presentFragment(new m(yedVar, xa7Var4, null, yv1Var2));
                                return;
                            } else if (!(tLObject2 instanceof efd)) {
                                if (tLObject2 instanceof cfd) {
                                    yv1Var2.presentFragment(new m((cfd) tLObject2));
                                    return;
                                }
                                return;
                            } else {
                                Context context = LaunchActivity.N1;
                                if (context == null) {
                                    context = a.b;
                                }
                                s7b.v1(context, vfaVar4.currentAccount, (efd) tLObject2, null);
                                return;
                            }
                        }
                        jad jadVar = (jad) tLObject2;
                        TL_keyboard.TL_inlineButtonTypeCallback tL_inlineButtonTypeCallback = (TL_keyboard.TL_inlineButtonTypeCallback) njd.a(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeCallback.class);
                        if (!z10 && jadVar.cache_time != 0 && (tL_inlineButtonTypeCallback == null || !tL_inlineButtonTypeCallback.requires_password)) {
                            vfaVar4.getMessagesStorage().A1(str6, jadVar);
                        }
                        String str7 = jadVar.message;
                        if (str7 == null) {
                            if (jadVar.url == null || yv1Var2.getParentActivity() == null) {
                                return;
                            }
                            qzc b23 = vfaVar4.getMessagesController().b2(Long.valueOf(d1));
                            boolean z12 = b23 != null && b23.verified;
                            if (!njd.c(keyboardButtonProto2, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                qk.n0(yv1Var2, jadVar.url, false, false);
                                return;
                            }
                            TLRPC.MessageMedia messageMedia = xa7Var4.k.media;
                            s0c s0cVar = messageMedia instanceof TLRPC.TL_messageMediaGame ? messageMedia.game : null;
                            if (s0cVar != null) {
                                yv1Var2.Dc(s0cVar, xa7Var4, jadVar.url, !z12 && ss6.y("askgame_", d1, gj7.w1(vfaVar4.currentAccount).c4, true), d1);
                                return;
                            }
                            return;
                        }
                        if (jadVar.alert) {
                            if (yv1Var2.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(yv1Var2.getParentActivity());
                                alertDialog$Builder3.a.V = str5;
                                alertDialog$Builder3.j(ki6.M0(2131747396, null), null);
                                String str8 = jadVar.message;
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
                            yv1Var2.f1.addView(frameLayout, nqh.o(-1, 48));
                            yv1Var2.f1.i(11, yv1Var2.g3);
                            yv1Var2.f1.h(yv1Var2.g3);
                            TextView textView5 = new TextView(yv1Var2.getParentActivity());
                            yv1Var2.i3 = textView5;
                            textView5.setTextSize(1, 14.0f);
                            cke.X(yv1Var2.i3, aje.Qe, yv1Var2.getResourceProvider());
                            yv1Var2.i3.setTypeface(nm.o());
                            yv1Var2.i3.setSingleLine(true);
                            TextView textView6 = yv1Var2.i3;
                            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                            textView6.setEllipsize(truncateAt);
                            yv1Var2.i3.setMaxLines(1);
                            yv1Var2.g3.addView(yv1Var2.i3, nqh.d(-2, -2.0f, 51, 8.0f, 5.0f, 8.0f, 0.0f));
                            TextView textView7 = new TextView(yv1Var2.getParentActivity());
                            yv1Var2.j3 = textView7;
                            textView7.setTextSize(1, 14.0f);
                            cke.X(yv1Var2.j3, aje.Re, yv1Var2.getResourceProvider());
                            yv1Var2.j3.setSingleLine(true);
                            yv1Var2.j3.setEllipsize(truncateAt);
                            yv1Var2.j3.setMaxLines(1);
                            yv1Var2.g3.addView(yv1Var2.j3, nqh.d(-2, -2.0f, 51, 8.0f, 23.0f, 8.0f, 0.0f));
                        }
                        FrameLayout frameLayout2 = yv1Var2.g3;
                        if (frameLayout2 == null || (a12Var = yv1Var2.f1) == null) {
                            return;
                        }
                        a12Var.j(frameLayout2, true, true);
                        yv1Var2.i3.setText(str5);
                        yv1Var2.j3.setText(nz3.m(str7.replace('\n', ' '), yv1Var2.j3.getPaint().getFontMetricsInt(), false, null, 0));
                        oq1 oq1Var = yv1Var2.h3;
                        if (oq1Var != null) {
                            nm.r(oq1Var);
                        }
                        oq1 oq1Var2 = new oq1(yv1Var2, (byte) 0);
                        yv1Var2.h3 = oq1Var2;
                        nm.i3(oq1Var2, 3000L);
                    }
                });
                break;
        }
    }

    public /* synthetic */ hea(vfa vfaVar, String str, List list, boolean z, xa7 xa7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, yv1 yv1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, y2c y2cVar, boolean z2) {
        this.b = vfaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = xa7Var;
        this.c = keyboardButtonProto;
        this.f = yv1Var;
        this.h = twoStepVerificationActivity;
        this.i = tLObjectArr;
        this.j = y2cVar;
        this.k = z2;
    }

    public /* synthetic */ hea(vfa vfaVar, TLMethod tLMethod, xa7 xa7Var, String str, hfa hfaVar, boolean z, hfa hfaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = vfaVar;
        this.c = tLMethod;
        this.d = xa7Var;
        this.e = str;
        this.f = hfaVar;
        this.g = z;
        this.h = hfaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }
}
