// default package

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mn0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ mn0(ls8 ls8Var, gi0 gi0Var, ggc ggcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, byte b) {
        this.a = b;
        this.e = ls8Var;
        this.c = gi0Var;
        this.f = ggcVar;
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
                hl.d3(new nn0((Object) tL_error, obj6, (Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 0));
                break;
            case 1:
                hl.d3(new nn0((Object) tL_error, obj6, (Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 1));
                break;
            case 2:
                ef7 ef7Var = (ef7) obj6;
                Activity activity = (Activity) obj5;
                id idVar = (id) obj4;
                mh7 mh7Var = (mh7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                ef7Var.getClass();
                if (tL_error != null) {
                    hl.d3(new bd7((Object) ef7Var, (Object) mh7Var, (Object) activity, (Object) idVar, (Object) tL_error, (Object) eVar, (Object) tL_channels_convertToGigagroup, (byte) 1));
                    break;
                } else {
                    if (activity != null) {
                        hl.d3(new qd7(activity, idVar, (byte) 0));
                    }
                    ef7Var.Y3((TLRPC.Updates) tLObject, false);
                    hl.d3(new ue(mh7Var, (byte) 2));
                    break;
                }
            case 3:
                np7 np7Var = (np7) obj6;
                np7Var.getClass();
                hl.d3(new nn0((Object) np7Var, tL_error, (TLObject) obj5, tLObject, obj4, obj3, obj2, obj, (byte) 8));
                break;
            case 4:
                hl.d3(new nn0(tLObject, (ls8) obj6, (gi0) obj4, (ggc) obj3, (Activity) obj2, (TLRPC.InputStorePaymentPurpose) obj, (List) obj5, tL_error, (byte) 9));
                break;
            case 5:
                hl.d3(new nn0(tLObject, (ls8) obj6, (gi0) obj4, (ggc) obj3, (Activity) obj2, (TLRPC.InputStorePaymentPurpose) obj, (List) obj5, tL_error, (byte) 10));
                break;
            case 6:
                final y8c y8cVar = (y8c) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final w8c w8cVar = (w8c) obj3;
                final jt jtVar = (jt) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                y8cVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_messages_translateResult)) {
                    final byte b2 = 1;
                    hl.d3(new Runnable() { // from class: h8c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            jt jtVar2 = jtVar;
                            w8c w8cVar2 = w8cVar;
                            String str2 = str;
                            TL_stories.StoryItem storyItem2 = storyItem;
                            y8c y8cVar2 = y8cVar;
                            y8cVar2.getClass();
                            switch (b3) {
                                case 0:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    y8cVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                    y8cVar2.K.remove(w8cVar2);
                                    jtVar2.run();
                                    break;
                                default:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    y8cVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                    y8cVar2.K.remove(w8cVar2);
                                    jtVar2.run();
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        hl.d3(new bd7((Object) y8cVar, (Object) storyItem, (Object) str, (Object) tL_textWithEntities, (Object) arrayList.get(0), (Object) w8cVar, (Object) jtVar, (byte) 22));
                        break;
                    } else {
                        final byte b3 = 0;
                        hl.d3(new Runnable() { // from class: h8c
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                jt jtVar2 = jtVar;
                                w8c w8cVar2 = w8cVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                y8c y8cVar2 = y8cVar;
                                y8cVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        y8cVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        y8cVar2.K.remove(w8cVar2);
                                        jtVar2.run();
                                        break;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        y8cVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        y8cVar2.K.remove(w8cVar2);
                                        jtVar2.run();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
            default:
                hl.d3(new nn0(obj6, tL_error, (TLObject) obj5, (TLObject) obj4, obj3, (Object) tLObject, obj2, obj, (byte) 11));
                break;
        }
    }

    public /* synthetic */ mn0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
