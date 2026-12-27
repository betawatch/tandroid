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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hq0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ hq0(w59 w59Var, yk0 yk0Var, jhe jheVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, byte b) {
        this.a = b;
        this.e = w59Var;
        this.c = yk0Var;
        this.f = jheVar;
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
                kq7 kq7Var = (kq7) obj6;
                Activity activity = (Activity) obj5;
                df dfVar = (df) obj4;
                rs7 rs7Var = (rs7) obj3;
                e eVar = (e) obj2;
                zxc zxcVar = (zxc) obj;
                kq7Var.getClass();
                if (tL_error != null) {
                    an.h3(new bo7((Object) kq7Var, (Object) rs7Var, (Object) activity, (Object) dfVar, (Object) tL_error, (Object) eVar, (Object) zxcVar, (byte) 1));
                    break;
                } else {
                    if (activity != null) {
                        an.h3(new xo7(activity, dfVar, (byte) 0));
                    }
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                    an.h3(new pg(rs7Var, (byte) 2));
                    break;
                }
            case 4:
                m18 m18Var = (m18) obj6;
                m18Var.getClass();
                an.h3(new iq0((Object) m18Var, tL_error, (TLObject) obj5, (Object) tLObject, obj4, obj3, obj2, obj, (byte) 9));
                break;
            case 5:
                an.h3(new iq0(tLObject, (w59) obj6, (yk0) obj4, (jhe) obj3, (Activity) obj2, (TLRPC.InputStorePaymentPurpose) obj, (List) obj5, tL_error, (byte) 10));
                break;
            case 6:
                an.h3(new iq0(tLObject, (w59) obj6, (yk0) obj4, (jhe) obj3, (Activity) obj2, (TLRPC.InputStorePaymentPurpose) obj, (List) obj5, tL_error, (byte) 11));
                break;
            case 7:
                final l9e l9eVar = (l9e) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final j9e j9eVar = (j9e) obj3;
                final hv hvVar = (hv) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                l9eVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_messages_translateResult)) {
                    final byte b2 = 1;
                    an.h3(new Runnable() { // from class: t8e
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            hv hvVar2 = hvVar;
                            j9e j9eVar2 = j9eVar;
                            String str2 = str;
                            TL_stories.StoryItem storyItem2 = storyItem;
                            l9e l9eVar2 = l9eVar;
                            l9eVar2.getClass();
                            switch (b3) {
                                case 0:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    l9eVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                    l9eVar2.P.remove(j9eVar2);
                                    hvVar2.run();
                                    break;
                                default:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    l9eVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                    l9eVar2.P.remove(j9eVar2);
                                    hvVar2.run();
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        an.h3(new bo7((Object) l9eVar, (Object) storyItem, (Object) str, (Object) tL_textWithEntities, (Object) arrayList.get(0), (Object) j9eVar, (Object) hvVar, (byte) 21));
                        break;
                    } else {
                        final byte b3 = 0;
                        an.h3(new Runnable() { // from class: t8e
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                hv hvVar2 = hvVar;
                                j9e j9eVar2 = j9eVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                l9e l9eVar2 = l9eVar;
                                l9eVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        l9eVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                        l9eVar2.P.remove(j9eVar2);
                                        hvVar2.run();
                                        break;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        l9eVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                        l9eVar2.P.remove(j9eVar2);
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
