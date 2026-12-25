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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class kq0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ kq0(c59 c59Var, bl0 bl0Var, vwc vwcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, byte b) {
        this.a = b;
        this.e = c59Var;
        this.c = bl0Var;
        this.f = vwcVar;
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
                cn.g3(new lq0((Object) tL_error, obj6, (Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 0));
                break;
            case 1:
                cn.g3(new lq0((Object) tL_error, obj6, (Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 1));
                break;
            case 2:
                cn.g3(new lq0(obj6, tL_error, tLObject, obj5, obj4, obj3, obj2, obj, (byte) 7));
                break;
            case 3:
                cq7 cq7Var = (cq7) obj6;
                Activity activity = (Activity) obj5;
                ef efVar = (ef) obj4;
                hs7 hs7Var = (hs7) obj3;
                e eVar = (e) obj2;
                TLMethod_channels_convertToGigagroup tLMethod_channels_convertToGigagroup = (TLMethod_channels_convertToGigagroup) obj;
                cq7Var.getClass();
                if (tL_error != null) {
                    cn.g3(new xn7((Object) cq7Var, (Object) hs7Var, (Object) activity, (Object) efVar, (Object) tL_error, (Object) eVar, (Object) tLMethod_channels_convertToGigagroup, (byte) 1));
                    break;
                } else {
                    if (activity != null) {
                        cn.g3(new oo7(activity, efVar, (byte) 0));
                    }
                    cq7Var.e4((TLRPC.Updates) tLObject, false);
                    cn.g3(new qg(hs7Var, (byte) 2));
                    break;
                }
            case 4:
                d18 d18Var = (d18) obj6;
                d18Var.getClass();
                cn.g3(new lq0((Object) d18Var, tL_error, (TLObject) obj5, (Object) tLObject, obj4, obj3, obj2, obj, (byte) 9));
                break;
            case 5:
                cn.g3(new lq0(tLObject, (c59) obj6, (bl0) obj4, (vwc) obj3, (Activity) obj2, (TLRPC.InputStorePaymentPurpose) obj, (List) obj5, tL_error, (byte) 10));
                break;
            case 6:
                cn.g3(new lq0(tLObject, (c59) obj6, (bl0) obj4, (vwc) obj3, (Activity) obj2, (TLRPC.InputStorePaymentPurpose) obj, (List) obj5, tL_error, (byte) 11));
                break;
            case 7:
                final yoc yocVar = (yoc) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final woc wocVar = (woc) obj3;
                final jv jvVar = (jv) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                yocVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_messages_translateResult)) {
                    final byte b2 = 1;
                    cn.g3(new Runnable() { // from class: goc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            jv jvVar2 = jvVar;
                            woc wocVar2 = wocVar;
                            String str2 = str;
                            TL_stories.StoryItem storyItem2 = storyItem;
                            yoc yocVar2 = yocVar;
                            yocVar2.getClass();
                            switch (b3) {
                                case 0:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    yocVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                    yocVar2.O.remove(wocVar2);
                                    jvVar2.run();
                                    break;
                                default:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    yocVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                    yocVar2.O.remove(wocVar2);
                                    jvVar2.run();
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        cn.g3(new xn7((Object) yocVar, (Object) storyItem, (Object) str, (Object) tL_textWithEntities, (Object) arrayList.get(0), (Object) wocVar, (Object) jvVar, (byte) 21));
                        break;
                    } else {
                        final byte b3 = 0;
                        cn.g3(new Runnable() { // from class: goc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                jv jvVar2 = jvVar;
                                woc wocVar2 = wocVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                yoc yocVar2 = yocVar;
                                yocVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        yocVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                        yocVar2.O.remove(wocVar2);
                                        jvVar2.run();
                                        break;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        yocVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                        yocVar2.O.remove(wocVar2);
                                        jvVar2.run();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
            default:
                cn.g3(new lq0((UserInfoActivity) obj6, tL_error, (TLMethod) obj5, (TL_account.TL_birthday) obj4, (TLRPC.UserFull) obj3, tLObject, (int[]) obj2, (ArrayList) obj));
                break;
        }
    }

    public /* synthetic */ kq0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
