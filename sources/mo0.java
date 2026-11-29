// default package

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mo0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ mo0(kr8 kr8Var, gj0 gj0Var, kfc kfcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, byte b) {
        this.a = b;
        this.e = kr8Var;
        this.c = gj0Var;
        this.f = kfcVar;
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
                hm.c3(new no0((Object) tL_error, obj6, (Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 0));
                break;
            case 1:
                hm.c3(new no0((Object) tL_error, obj6, (Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 1));
                break;
            case 2:
                ye7 ye7Var = (ye7) obj6;
                Activity activity = (Activity) obj5;
                ie ieVar = (ie) obj4;
                fh7 fh7Var = (fh7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                ye7Var.getClass();
                if (tL_error != null) {
                    hm.c3(new vc7((Object) ye7Var, (Object) fh7Var, (Object) activity, (Object) ieVar, (Object) tL_error, (Object) eVar, (Object) tL_channels_convertToGigagroup, (byte) 1));
                    break;
                } else {
                    if (activity != null) {
                        hm.c3(new kd7(activity, ieVar, (byte) 0));
                    }
                    ye7Var.Z3((TLRPC.Updates) tLObject, false);
                    hm.c3(new vf(fh7Var, (byte) 2));
                    break;
                }
            case 3:
                hm.c3(new no0(tLObject, (kr8) obj6, (gj0) obj4, (kfc) obj3, (Activity) obj2, (TLRPC.InputStorePaymentPurpose) obj, (List) obj5, tL_error, (byte) 8));
                break;
            case 4:
                hm.c3(new no0(tLObject, (kr8) obj6, (gj0) obj4, (kfc) obj3, (Activity) obj2, (TLRPC.InputStorePaymentPurpose) obj, (List) obj5, tL_error, (byte) 9));
                break;
            case 5:
                final b8c b8cVar = (b8c) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final z7c z7cVar = (z7c) obj3;
                final ju juVar = (ju) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                b8cVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_messages_translateResult)) {
                    final byte b2 = 1;
                    hm.c3(new Runnable() { // from class: k7c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            ju juVar2 = juVar;
                            z7c z7cVar2 = z7cVar;
                            String str2 = str;
                            TL_stories.StoryItem storyItem2 = storyItem;
                            b8c b8cVar2 = b8cVar;
                            b8cVar2.getClass();
                            switch (b3) {
                                case 0:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    b8cVar2.getMessagesController().P1().k.h(storyItem2.dialogId, storyItem2);
                                    b8cVar2.K.remove(z7cVar2);
                                    juVar2.run();
                                    break;
                                default:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    b8cVar2.getMessagesController().P1().k.h(storyItem2.dialogId, storyItem2);
                                    b8cVar2.K.remove(z7cVar2);
                                    juVar2.run();
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        hm.c3(new vc7((Object) b8cVar, (Object) storyItem, (Object) str, (Object) tL_textWithEntities, (Object) arrayList.get(0), (Object) z7cVar, (Object) juVar, (byte) 22));
                        break;
                    } else {
                        final byte b3 = 0;
                        hm.c3(new Runnable() { // from class: k7c
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                ju juVar2 = juVar;
                                z7c z7cVar2 = z7cVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                b8c b8cVar2 = b8cVar;
                                b8cVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        b8cVar2.getMessagesController().P1().k.h(storyItem2.dialogId, storyItem2);
                                        b8cVar2.K.remove(z7cVar2);
                                        juVar2.run();
                                        break;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        b8cVar2.getMessagesController().P1().k.h(storyItem2.dialogId, storyItem2);
                                        b8cVar2.K.remove(z7cVar2);
                                        juVar2.run();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
            default:
                hm.c3(new no0((UserInfoActivity) obj6, tL_error, (TLObject) obj5, (TL_account.TL_birthday) obj4, (TLRPC.UserFull) obj3, tLObject, (int[]) obj2, (ArrayList) obj));
                break;
        }
    }

    public /* synthetic */ mo0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
