// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class dca implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ cda b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ s87 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ oca f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ oca n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ HashMap s;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ TLObject y;

    public /* synthetic */ dca(cda cdaVar, TLObject tLObject, TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer, TLObject tLObject2, s87 s87Var, String str, oca ocaVar, boolean z, oca ocaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = cdaVar;
        this.c = tLObject;
        this.y = tL_messages_addPollAnswer;
        this.x = tLObject2;
        this.d = s87Var;
        this.e = str;
        this.f = ocaVar;
        this.h = z;
        this.n = ocaVar2;
        this.r = obj;
        this.s = hashMap;
        this.w = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.y;
        Object obj = this.x;
        switch (b) {
            case 0:
                TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer = (TLRPC.TL_messages_addPollAnswer) tLObject;
                TLObject tLObject2 = (TLObject) obj;
                TLObject tLObject3 = this.c;
                boolean z = tLObject3 instanceof TLRPC.TL_messageMediaDocument;
                cda cdaVar = this.b;
                s87 s87Var = this.d;
                String str = this.e;
                oca ocaVar = this.f;
                boolean z2 = this.h;
                oca ocaVar2 = this.n;
                Object obj2 = this.r;
                HashMap hashMap = this.s;
                boolean z3 = this.w;
                if (!z) {
                    if (!(tLObject3 instanceof TLRPC.TL_messageMediaPhoto)) {
                        if (ocaVar2 != null) {
                            ocaVar2.c();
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
                        tL_messages_addPollAnswer.answer.input_media = tL_inputMediaPhoto;
                        cdaVar.N(tLObject2, s87Var, str, ocaVar, z2, ocaVar2, obj2, hashMap, z3);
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
                    tL_messages_addPollAnswer.answer.input_media = tL_inputMediaDocument;
                    cdaVar.N(tLObject2, s87Var, str, ocaVar, z2, ocaVar2, obj2, hashMap, z3);
                    break;
                }
                break;
            default:
                e eVar = (e) obj;
                Context context = eVar.getContext();
                rtb resourceProvider = eVar.getResourceProvider();
                vj j = vj.j(((TLRPC.TL_inputMediaStakeDice) tLObject).ton_amount, wj.b);
                cda cdaVar2 = this.b;
                TLObject tLObject4 = this.c;
                s87 s87Var2 = this.d;
                new nnb(context, resourceProvider, j, new xaa(cdaVar2, tLObject4, s87Var2, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 0)).show();
                ArrayList arrayList = new ArrayList();
                arrayList.add(s87Var2);
                cdaVar2.g(arrayList);
                break;
        }
    }

    public /* synthetic */ dca(cda cdaVar, e eVar, TLRPC.TL_inputMediaStakeDice tL_inputMediaStakeDice, TLObject tLObject, s87 s87Var, String str, oca ocaVar, boolean z, oca ocaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = cdaVar;
        this.x = eVar;
        this.y = tL_inputMediaStakeDice;
        this.c = tLObject;
        this.d = s87Var;
        this.e = str;
        this.f = ocaVar;
        this.h = z;
        this.n = ocaVar2;
        this.r = obj;
        this.s = hashMap;
        this.w = z2;
    }
}
