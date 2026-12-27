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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hq0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ hq0(x49 x49Var, yk0 yk0Var, xfe xfeVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, byte b) {
        this.a = b;
        this.e = x49Var;
        this.c = yk0Var;
        this.f = xfeVar;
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
                an.h3(new iq0((Object) tL_error, obj6, (Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 0));
                break;
            case 1:
                an.h3(new iq0((Object) tL_error, obj6, (Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 1));
                break;
            case 2:
                an.h3(new iq0(obj6, tL_error, tLObject, obj5, obj4, obj3, obj2, obj, (byte) 7));
                break;
            case 3:
                wp7 wp7Var = (wp7) obj6;
                Activity activity = (Activity) obj5;
                df dfVar = (df) obj4;
                ds7 ds7Var = (ds7) obj3;
                e eVar = (e) obj2;
                rwc rwcVar = (rwc) obj;
                wp7Var.getClass();
                if (tL_error != null) {
                    an.h3(new mn7((Object) wp7Var, (Object) ds7Var, (Object) activity, (Object) dfVar, (Object) tL_error, (Object) eVar, (Object) rwcVar, (byte) 1));
                    break;
                } else {
                    if (activity != null) {
                        an.h3(new jo7(activity, dfVar, (byte) 0));
                    }
                    wp7Var.f4((TLRPC.Updates) tLObject, false);
                    an.h3(new pg(ds7Var, (byte) 2));
                    break;
                }
            case 4:
                y08 y08Var = (y08) obj6;
                y08Var.getClass();
                an.h3(new iq0((Object) y08Var, tL_error, (TLObject) obj5, (Object) tLObject, obj4, obj3, obj2, obj, (byte) 9));
                break;
            case 5:
                an.h3(new iq0(tLObject, (x49) obj6, (yk0) obj4, (xfe) obj3, (Activity) obj2, (TLRPC.InputStorePaymentPurpose) obj, (List) obj5, tL_error, (byte) 10));
                break;
            case 6:
                an.h3(new iq0(tLObject, (x49) obj6, (yk0) obj4, (xfe) obj3, (Activity) obj2, (TLRPC.InputStorePaymentPurpose) obj, (List) obj5, tL_error, (byte) 11));
                break;
            case 7:
                final z7e z7eVar = (z7e) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final x7e x7eVar = (x7e) obj3;
                final hv hvVar = (hv) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                z7eVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_messages_translateResult)) {
                    final byte b2 = 1;
                    an.h3(new Runnable() { // from class: h7e
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            hv hvVar2 = hvVar;
                            x7e x7eVar2 = x7eVar;
                            String str2 = str;
                            TL_stories.StoryItem storyItem2 = storyItem;
                            z7e z7eVar2 = z7eVar;
                            z7eVar2.getClass();
                            switch (b3) {
                                case 0:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    z7eVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                    z7eVar2.P.remove(x7eVar2);
                                    hvVar2.run();
                                    break;
                                default:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    z7eVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                    z7eVar2.P.remove(x7eVar2);
                                    hvVar2.run();
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        an.h3(new mn7((Object) z7eVar, (Object) storyItem, (Object) str, (Object) tL_textWithEntities, (Object) arrayList.get(0), (Object) x7eVar, (Object) hvVar, (byte) 21));
                        break;
                    } else {
                        final byte b3 = 0;
                        an.h3(new Runnable() { // from class: h7e
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                hv hvVar2 = hvVar;
                                x7e x7eVar2 = x7eVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                z7e z7eVar2 = z7eVar;
                                z7eVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        z7eVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                        z7eVar2.P.remove(x7eVar2);
                                        hvVar2.run();
                                        break;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        z7eVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                        z7eVar2.P.remove(x7eVar2);
                                        hvVar2.run();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
            default:
                an.h3(new iq0((UserInfoActivity) obj6, tL_error, (TLMethod) obj5, (TL_account.TL_birthday) obj4, (TLRPC.UserFull) obj3, tLObject, (int[]) obj2, (ArrayList) obj));
                break;
        }
    }

    public /* synthetic */ hq0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
