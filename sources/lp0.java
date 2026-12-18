// default package

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lp0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ lp0(n49 n49Var, bk0 bk0Var, rvc rvcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, byte b) {
        this.a = b;
        this.e = n49Var;
        this.c = bk0Var;
        this.f = rvcVar;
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
                cm.f3(new mp0((Object) tL_error, obj6, (Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 0));
                break;
            case 1:
                cm.f3(new mp0((Object) tL_error, obj6, (Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 1));
                break;
            case 2:
                ep7 ep7Var = (ep7) obj6;
                Activity activity = (Activity) obj5;
                ee eeVar = (ee) obj4;
                jr7 jr7Var = (jr7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                ep7Var.getClass();
                if (tL_error != null) {
                    cm.f3(new wm7((Object) ep7Var, (Object) jr7Var, (Object) activity, (Object) eeVar, (Object) tL_error, (Object) eVar, (Object) tL_channels_convertToGigagroup, (byte) 1));
                    break;
                } else {
                    if (activity != null) {
                        cm.f3(new pn7(activity, eeVar, (byte) 0));
                    }
                    ep7Var.Z3((TLRPC.Updates) tLObject, false);
                    cm.f3(new qf(jr7Var, (byte) 2));
                    break;
                }
            case 3:
                e08 e08Var = (e08) obj6;
                e08Var.getClass();
                cm.f3(new mp0((Object) e08Var, tL_error, (TLObject) obj5, tLObject, obj4, obj3, obj2, obj, (byte) 8));
                break;
            case 4:
                cm.f3(new mp0(tLObject, (n49) obj6, (bk0) obj4, (rvc) obj3, (Activity) obj2, (TLRPC.InputStorePaymentPurpose) obj, (List) obj5, tL_error, (byte) 9));
                break;
            case 5:
                cm.f3(new mp0(tLObject, (n49) obj6, (bk0) obj4, (rvc) obj3, (Activity) obj2, (TLRPC.InputStorePaymentPurpose) obj, (List) obj5, tL_error, (byte) 10));
                break;
            case 6:
                final boc bocVar = (boc) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final znc zncVar = (znc) obj3;
                final ju juVar = (ju) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                bocVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_messages_translateResult)) {
                    final byte b2 = 1;
                    cm.f3(new Runnable() { // from class: jnc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            ju juVar2 = juVar;
                            znc zncVar2 = zncVar;
                            String str2 = str;
                            TL_stories.StoryItem storyItem2 = storyItem;
                            boc bocVar2 = bocVar;
                            bocVar2.getClass();
                            switch (b3) {
                                case 0:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    bocVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                    bocVar2.O.remove(zncVar2);
                                    juVar2.run();
                                    break;
                                default:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    bocVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                    bocVar2.O.remove(zncVar2);
                                    juVar2.run();
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        cm.f3(new wm7((Object) bocVar, (Object) storyItem, (Object) str, (Object) tL_textWithEntities, (Object) arrayList.get(0), (Object) zncVar, (Object) juVar, (byte) 22));
                        break;
                    } else {
                        final byte b3 = 0;
                        cm.f3(new Runnable() { // from class: jnc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                ju juVar2 = juVar;
                                znc zncVar2 = zncVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                boc bocVar2 = bocVar;
                                bocVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        bocVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        bocVar2.O.remove(zncVar2);
                                        juVar2.run();
                                        break;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        bocVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        bocVar2.O.remove(zncVar2);
                                        juVar2.run();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
            default:
                cm.f3(new mp0(obj6, tL_error, (TLObject) obj5, (TLObject) obj4, obj3, (Object) tLObject, obj2, obj, (byte) 11));
                break;
        }
    }

    public /* synthetic */ lp0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
