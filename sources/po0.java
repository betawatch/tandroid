// default package

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class po0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ po0(sv8 sv8Var, kj0 kj0Var, fkc fkcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, byte b) {
        this.a = b;
        this.e = sv8Var;
        this.c = kj0Var;
        this.f = fkcVar;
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
                ul.e3(new qo0((Object) tL_error, obj6, (Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 0));
                break;
            case 1:
                ul.e3(new qo0((Object) tL_error, obj6, (Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 1));
                break;
            case 2:
                qh7 qh7Var = (qh7) obj6;
                Activity activity = (Activity) obj5;
                wd wdVar = (wd) obj4;
                xj7 xj7Var = (xj7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                qh7Var.getClass();
                if (tL_error != null) {
                    ul.e3(new lf7((Object) qh7Var, (Object) xj7Var, (Object) activity, (Object) wdVar, (Object) tL_error, (Object) eVar, (Object) tL_channels_convertToGigagroup, (byte) 1));
                    break;
                } else {
                    if (activity != null) {
                        ul.e3(new cg7(activity, wdVar, (byte) 0));
                    }
                    qh7Var.Z3((TLRPC.Updates) tLObject, false);
                    ul.e3(new jf(xj7Var, (byte) 2));
                    break;
                }
            case 3:
                hs7 hs7Var = (hs7) obj6;
                hs7Var.getClass();
                ul.e3(new qo0((Object) hs7Var, tL_error, (TLObject) obj5, tLObject, obj4, obj3, obj2, obj, (byte) 8));
                break;
            case 4:
                ul.e3(new qo0(tLObject, (sv8) obj6, (kj0) obj4, (fkc) obj3, (Activity) obj2, (TLRPC.InputStorePaymentPurpose) obj, (List) obj5, tL_error, (byte) 9));
                break;
            case 5:
                ul.e3(new qo0(tLObject, (sv8) obj6, (kj0) obj4, (fkc) obj3, (Activity) obj2, (TLRPC.InputStorePaymentPurpose) obj, (List) obj5, tL_error, (byte) 10));
                break;
            case 6:
                final tcc tccVar = (tcc) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final rcc rccVar = (rcc) obj3;
                final bu buVar = (bu) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                tccVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_messages_translateResult)) {
                    final byte b2 = 1;
                    ul.e3(new Runnable() { // from class: bcc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            bu buVar2 = buVar;
                            rcc rccVar2 = rccVar;
                            String str2 = str;
                            TL_stories.StoryItem storyItem2 = storyItem;
                            tcc tccVar2 = tccVar;
                            tccVar2.getClass();
                            switch (b3) {
                                case 0:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    tccVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                    tccVar2.L.remove(rccVar2);
                                    buVar2.run();
                                    break;
                                default:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    tccVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                    tccVar2.L.remove(rccVar2);
                                    buVar2.run();
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        ul.e3(new lf7((Object) tccVar, (Object) storyItem, (Object) str, (Object) tL_textWithEntities, (Object) arrayList.get(0), (Object) rccVar, (Object) buVar, (byte) 22));
                        break;
                    } else {
                        final byte b3 = 0;
                        ul.e3(new Runnable() { // from class: bcc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                bu buVar2 = buVar;
                                rcc rccVar2 = rccVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                tcc tccVar2 = tccVar;
                                tccVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        tccVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        tccVar2.L.remove(rccVar2);
                                        buVar2.run();
                                        break;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        tccVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        tccVar2.L.remove(rccVar2);
                                        buVar2.run();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
            default:
                ul.e3(new qo0(obj6, tL_error, (TLObject) obj5, (TLObject) obj4, obj3, (Object) tLObject, obj2, obj, (byte) 11));
                break;
        }
    }

    public /* synthetic */ po0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
