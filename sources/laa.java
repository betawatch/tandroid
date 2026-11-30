// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class laa implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ kba b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ a77 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ vaa f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ vaa n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ HashMap s;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ TLObject y;

    public /* synthetic */ laa(kba kbaVar, TLObject tLObject, TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer, TLObject tLObject2, a77 a77Var, String str, vaa vaaVar, boolean z, vaa vaaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = kbaVar;
        this.c = tLObject;
        this.y = tL_messages_addPollAnswer;
        this.x = tLObject2;
        this.d = a77Var;
        this.e = str;
        this.f = vaaVar;
        this.h = z;
        this.n = vaaVar2;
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
                kba kbaVar = this.b;
                a77 a77Var = this.d;
                String str = this.e;
                vaa vaaVar = this.f;
                boolean z2 = this.h;
                vaa vaaVar2 = this.n;
                Object obj2 = this.r;
                HashMap hashMap = this.s;
                boolean z3 = this.w;
                if (!z) {
                    if (!(tLObject3 instanceof TLRPC.TL_messageMediaPhoto)) {
                        if (vaaVar2 != null) {
                            vaaVar2.c();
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
                        kbaVar.N(tLObject2, a77Var, str, vaaVar, z2, vaaVar2, obj2, hashMap, z3);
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
                    kbaVar.N(tLObject2, a77Var, str, vaaVar, z2, vaaVar2, obj2, hashMap, z3);
                    break;
                }
                break;
            default:
                e eVar = (e) obj;
                Context context = eVar.getContext();
                trb resourceProvider = eVar.getResourceProvider();
                oj j = oj.j(((TLRPC.TL_inputMediaStakeDice) tLObject).ton_amount, pj.b);
                kba kbaVar2 = this.b;
                TLObject tLObject4 = this.c;
                a77 a77Var2 = this.d;
                new plb(context, resourceProvider, j, new f9a(kbaVar2, tLObject4, a77Var2, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 0)).show();
                ArrayList arrayList = new ArrayList();
                arrayList.add(a77Var2);
                kbaVar2.g(arrayList);
                break;
        }
    }

    public /* synthetic */ laa(kba kbaVar, e eVar, TLRPC.TL_inputMediaStakeDice tL_inputMediaStakeDice, TLObject tLObject, a77 a77Var, String str, vaa vaaVar, boolean z, vaa vaaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = kbaVar;
        this.x = eVar;
        this.y = tL_inputMediaStakeDice;
        this.c = tLObject;
        this.d = a77Var;
        this.e = str;
        this.f = vaaVar;
        this.h = z;
        this.n = vaaVar2;
        this.r = obj;
        this.s = hashMap;
        this.w = z2;
    }
}
