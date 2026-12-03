// default package

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ko0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ko0(gu8 gu8Var, fj0 fj0Var, jic jicVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, byte b) {
        this.a = b;
        this.e = gu8Var;
        this.c = fj0Var;
        this.f = jicVar;
        this.d = activity;
        this.g = inputStorePaymentPurpose;
        this.b = list;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        Object obj2 = this.d;
        Object obj3 = this.f;
        Object obj4 = this.c;
        Object obj5 = this.b;
        Object obj6 = this.e;
        switch (b) {
            case 0:
                pl.e3(new lo0((Object) tL_error, obj6, (Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 0));
                break;
            case 1:
                pl.e3(new lo0((Object) tL_error, obj6, (Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 1));
                break;
            case 2:
                ah7 ah7Var = (ah7) obj6;
                Activity activity = (Activity) obj5;
                qd qdVar = (qd) obj4;
                gj7 gj7Var = (gj7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                ah7Var.getClass();
                if (tL_error != null) {
                    pl.e3(new we7((Object) ah7Var, (Object) gj7Var, (Object) activity, (Object) qdVar, (Object) tL_error, (Object) eVar, (Object) tL_channels_convertToGigagroup, (byte) 1));
                    break;
                } else {
                    if (activity != null) {
                        pl.e3(new lf7(activity, qdVar, (byte) 0));
                    }
                    ah7Var.Z3((TLRPC.Updates) tLObject, false);
                    pl.e3(new cf(gj7Var, (byte) 2));
                    break;
                }
            case 3:
                gr7 gr7Var = (gr7) obj6;
                gr7Var.getClass();
                pl.e3(new lo0((Object) gr7Var, tL_error, (TLObject) obj5, tLObject, obj4, obj3, obj2, obj, (byte) 8));
                break;
            case 4:
                pl.e3(new lo0(tLObject, (gu8) obj6, (fj0) obj4, (jic) obj3, (Activity) obj2, (TLRPC.InputStorePaymentPurpose) obj, (List) obj5, tL_error, (byte) 9));
                break;
            case 5:
                pl.e3(new lo0(tLObject, (gu8) obj6, (fj0) obj4, (jic) obj3, (Activity) obj2, (TLRPC.InputStorePaymentPurpose) obj, (List) obj5, tL_error, (byte) 10));
                break;
            case 6:
                final zac zacVar = (zac) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final xac xacVar = (xac) obj3;
                final wt wtVar = (wt) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                zacVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_messages_translateResult)) {
                    final byte b2 = 1;
                    pl.e3(new Runnable() { // from class: iac
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            wt wtVar2 = wtVar;
                            xac xacVar2 = xacVar;
                            String str2 = str;
                            TL_stories.StoryItem storyItem2 = storyItem;
                            zac zacVar2 = zacVar;
                            zacVar2.getClass();
                            switch (b3) {
                                case 0:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    zacVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                    zacVar2.K.remove(xacVar2);
                                    wtVar2.run();
                                    break;
                                default:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    zacVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                    zacVar2.K.remove(xacVar2);
                                    wtVar2.run();
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        pl.e3(new we7((Object) zacVar, (Object) storyItem, (Object) str, (Object) tL_textWithEntities, (Object) arrayList.get(0), (Object) xacVar, (Object) wtVar, (byte) 22));
                        break;
                    } else {
                        final byte b3 = 0;
                        pl.e3(new Runnable() { // from class: iac
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                wt wtVar2 = wtVar;
                                xac xacVar2 = xacVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                zac zacVar2 = zacVar;
                                zacVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        zacVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        zacVar2.K.remove(xacVar2);
                                        wtVar2.run();
                                        break;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        zacVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        zacVar2.K.remove(xacVar2);
                                        wtVar2.run();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
            default:
                pl.e3(new lo0(obj6, tL_error, (TLObject) obj5, (TLObject) obj4, obj3, (Object) tLObject, obj2, obj, (byte) 11));
                break;
        }
    }

    public /* synthetic */ ko0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
