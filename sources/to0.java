// default package

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_channels_convertToGigagroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class to0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ to0(jz8 jz8Var, pj0 pj0Var, vpc vpcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, byte b) {
        this.a = b;
        this.e = jz8Var;
        this.c = pj0Var;
        this.f = vpcVar;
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
                bm.g3(new uo0((Object) tL_error, obj6, (Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 0));
                break;
            case 1:
                bm.g3(new uo0((Object) tL_error, obj6, (Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 1));
                break;
            case 2:
                bm.g3(new uo0(obj6, tL_error, tLObject, obj5, obj4, obj3, obj2, obj, (byte) 7));
                break;
            case 3:
                pk7 pk7Var = (pk7) obj6;
                Activity activity = (Activity) obj5;
                de deVar = (de) obj4;
                vm7 vm7Var = (vm7) obj3;
                e eVar = (e) obj2;
                TLMethod_channels_convertToGigagroup tLMethod_channels_convertToGigagroup = (TLMethod_channels_convertToGigagroup) obj;
                pk7Var.getClass();
                if (tL_error != null) {
                    bm.g3(new li7((Object) pk7Var, (Object) vm7Var, (Object) activity, (Object) deVar, (Object) tL_error, (Object) eVar, (Object) tLMethod_channels_convertToGigagroup, (byte) 1));
                    break;
                } else {
                    if (activity != null) {
                        bm.g3(new bj7(activity, deVar, (byte) 0));
                    }
                    pk7Var.b4((TLRPC.Updates) tLObject, false);
                    bm.g3(new pf(vm7Var, (byte) 2));
                    break;
                }
            case 4:
                hv7 hv7Var = (hv7) obj6;
                hv7Var.getClass();
                bm.g3(new uo0((Object) hv7Var, tL_error, (TLObject) obj5, (Object) tLObject, obj4, obj3, obj2, obj, (byte) 9));
                break;
            case 5:
                bm.g3(new uo0(tLObject, (jz8) obj6, (pj0) obj4, (vpc) obj3, (Activity) obj2, (TLRPC.InputStorePaymentPurpose) obj, (List) obj5, tL_error, (byte) 10));
                break;
            case 6:
                bm.g3(new uo0(tLObject, (jz8) obj6, (pj0) obj4, (vpc) obj3, (Activity) obj2, (TLRPC.InputStorePaymentPurpose) obj, (List) obj5, tL_error, (byte) 11));
                break;
            case 7:
                final bic bicVar = (bic) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final zhc zhcVar = (zhc) obj3;
                final hu huVar = (hu) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                bicVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_messages_translateResult)) {
                    final byte b2 = 1;
                    bm.g3(new Runnable() { // from class: ihc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            hu huVar2 = huVar;
                            zhc zhcVar2 = zhcVar;
                            String str2 = str;
                            TL_stories.StoryItem storyItem2 = storyItem;
                            bic bicVar2 = bicVar;
                            bicVar2.getClass();
                            switch (b3) {
                                case 0:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    bicVar2.getMessagesController().Q1().k.h(storyItem2.dialogId, storyItem2);
                                    bicVar2.L.remove(zhcVar2);
                                    huVar2.run();
                                    break;
                                default:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    bicVar2.getMessagesController().Q1().k.h(storyItem2.dialogId, storyItem2);
                                    bicVar2.L.remove(zhcVar2);
                                    huVar2.run();
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        bm.g3(new li7((Object) bicVar, (Object) storyItem, (Object) str, (Object) tL_textWithEntities, (Object) arrayList.get(0), (Object) zhcVar, (Object) huVar, (byte) 21));
                        break;
                    } else {
                        final byte b3 = 0;
                        bm.g3(new Runnable() { // from class: ihc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                hu huVar2 = huVar;
                                zhc zhcVar2 = zhcVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                bic bicVar2 = bicVar;
                                bicVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        bicVar2.getMessagesController().Q1().k.h(storyItem2.dialogId, storyItem2);
                                        bicVar2.L.remove(zhcVar2);
                                        huVar2.run();
                                        break;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        bicVar2.getMessagesController().Q1().k.h(storyItem2.dialogId, storyItem2);
                                        bicVar2.L.remove(zhcVar2);
                                        huVar2.run();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
            default:
                bm.g3(new uo0((UserInfoActivity) obj6, tL_error, (TLMethod) obj5, (TL_account.TL_birthday) obj4, (TLRPC.UserFull) obj3, tLObject, (int[]) obj2, (ArrayList) obj));
                break;
        }
    }

    public /* synthetic */ to0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
