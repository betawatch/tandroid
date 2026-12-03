// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class eca implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ dda b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ u87 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ pca f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ pca n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ HashMap s;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ TLObject y;

    public /* synthetic */ eca(dda ddaVar, TLObject tLObject, TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer, TLObject tLObject2, u87 u87Var, String str, pca pcaVar, boolean z, pca pcaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = ddaVar;
        this.c = tLObject;
        this.y = tL_messages_addPollAnswer;
        this.x = tLObject2;
        this.d = u87Var;
        this.e = str;
        this.f = pcaVar;
        this.h = z;
        this.n = pcaVar2;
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
                dda ddaVar = this.b;
                u87 u87Var = this.d;
                String str = this.e;
                pca pcaVar = this.f;
                boolean z2 = this.h;
                pca pcaVar2 = this.n;
                Object obj2 = this.r;
                HashMap hashMap = this.s;
                boolean z3 = this.w;
                if (!z) {
                    if (!(tLObject3 instanceof TLRPC.TL_messageMediaPhoto)) {
                        if (pcaVar2 != null) {
                            pcaVar2.c();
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
                        ddaVar.N(tLObject2, u87Var, str, pcaVar, z2, pcaVar2, obj2, hashMap, z3);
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
                    ddaVar.N(tLObject2, u87Var, str, pcaVar, z2, pcaVar2, obj2, hashMap, z3);
                    break;
                }
                break;
            default:
                e eVar = (e) obj;
                Context context = eVar.getContext();
                stb resourceProvider = eVar.getResourceProvider();
                wj j = wj.j(((TLRPC.TL_inputMediaStakeDice) tLObject).ton_amount, xj.b);
                dda ddaVar2 = this.b;
                TLObject tLObject4 = this.c;
                u87 u87Var2 = this.d;
                new onb(context, resourceProvider, j, new yaa(ddaVar2, tLObject4, u87Var2, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 0)).show();
                ArrayList arrayList = new ArrayList();
                arrayList.add(u87Var2);
                ddaVar2.g(arrayList);
                break;
        }
    }

    public /* synthetic */ eca(dda ddaVar, e eVar, TLRPC.TL_inputMediaStakeDice tL_inputMediaStakeDice, TLObject tLObject, u87 u87Var, String str, pca pcaVar, boolean z, pca pcaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = ddaVar;
        this.x = eVar;
        this.y = tL_inputMediaStakeDice;
        this.c = tLObject;
        this.d = u87Var;
        this.e = str;
        this.f = pcaVar;
        this.h = z;
        this.n = pcaVar2;
        this.r = obj;
        this.s = hashMap;
        this.w = z2;
    }
}
