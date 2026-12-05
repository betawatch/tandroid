// default package

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ko0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ko0(nv8 nv8Var, fj0 fj0Var, yjc yjcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, byte b) {
        this.a = b;
        this.e = nv8Var;
        this.c = fj0Var;
        this.f = yjcVar;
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
                kh7 kh7Var = (kh7) obj6;
                Activity activity = (Activity) obj5;
                qd qdVar = (qd) obj4;
                rj7 rj7Var = (rj7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                kh7Var.getClass();
                if (tL_error != null) {
                    pl.e3(new gf7((Object) kh7Var, (Object) rj7Var, (Object) activity, (Object) qdVar, (Object) tL_error, (Object) eVar, (Object) tL_channels_convertToGigagroup, (byte) 1));
                    break;
                } else {
                    if (activity != null) {
                        pl.e3(new wf7(activity, qdVar, (byte) 0));
                    }
                    kh7Var.Z3((TLRPC.Updates) tLObject, false);
                    pl.e3(new cf(rj7Var, (byte) 2));
                    break;
                }
            case 3:
                bs7 bs7Var = (bs7) obj6;
                bs7Var.getClass();
                pl.e3(new lo0((Object) bs7Var, tL_error, (TLObject) obj5, tLObject, obj4, obj3, obj2, obj, (byte) 8));
                break;
            case 4:
                pl.e3(new lo0(tLObject, (nv8) obj6, (fj0) obj4, (yjc) obj3, (Activity) obj2, (TLRPC.InputStorePaymentPurpose) obj, (List) obj5, tL_error, (byte) 9));
                break;
            case 5:
                pl.e3(new lo0(tLObject, (nv8) obj6, (fj0) obj4, (yjc) obj3, (Activity) obj2, (TLRPC.InputStorePaymentPurpose) obj, (List) obj5, tL_error, (byte) 10));
                break;
            case 6:
                final ncc nccVar = (ncc) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final lcc lccVar = (lcc) obj3;
                final wt wtVar = (wt) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                nccVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_messages_translateResult)) {
                    final byte b2 = 1;
                    pl.e3(new Runnable() { // from class: vbc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            wt wtVar2 = wtVar;
                            lcc lccVar2 = lccVar;
                            String str2 = str;
                            TL_stories.StoryItem storyItem2 = storyItem;
                            ncc nccVar2 = nccVar;
                            nccVar2.getClass();
                            switch (b3) {
                                case 0:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    nccVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                    nccVar2.L.remove(lccVar2);
                                    wtVar2.run();
                                    break;
                                default:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    nccVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                    nccVar2.L.remove(lccVar2);
                                    wtVar2.run();
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        pl.e3(new gf7((Object) nccVar, (Object) storyItem, (Object) str, (Object) tL_textWithEntities, (Object) arrayList.get(0), (Object) lccVar, (Object) wtVar, (byte) 22));
                        break;
                    } else {
                        final byte b3 = 0;
                        pl.e3(new Runnable() { // from class: vbc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                wt wtVar2 = wtVar;
                                lcc lccVar2 = lccVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                ncc nccVar2 = nccVar;
                                nccVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        nccVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        nccVar2.L.remove(lccVar2);
                                        wtVar2.run();
                                        break;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        nccVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        nccVar2.L.remove(lccVar2);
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
