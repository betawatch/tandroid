// default package

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mn0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ mn0(cr8 cr8Var, gi0 gi0Var, zec zecVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, byte b) {
        this.a = b;
        this.e = cr8Var;
        this.c = gi0Var;
        this.f = zecVar;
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
                gl.d3(new nn0((Object) tL_error, obj6, (Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 0));
                break;
            case 1:
                gl.d3(new nn0((Object) tL_error, obj6, (Object) tLObject, obj5, obj4, obj3, obj2, obj, (byte) 1));
                break;
            case 2:
                ce7 ce7Var = (ce7) obj6;
                Activity activity = (Activity) obj5;
                hd hdVar = (hd) obj4;
                jg7 jg7Var = (jg7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_channels_convertToGigagroup tL_channels_convertToGigagroup = (TLRPC.TL_channels_convertToGigagroup) obj;
                ce7Var.getClass();
                if (tL_error != null) {
                    gl.d3(new zb7((Object) ce7Var, (Object) jg7Var, (Object) activity, (Object) hdVar, (Object) tL_error, (Object) eVar, (Object) tL_channels_convertToGigagroup, (byte) 1));
                    break;
                } else {
                    if (activity != null) {
                        gl.d3(new oc7(activity, hdVar, (byte) 0));
                    }
                    ce7Var.Y3((TLRPC.Updates) tLObject, false);
                    gl.d3(new te(jg7Var, (byte) 2));
                    break;
                }
            case 3:
                go7 go7Var = (go7) obj6;
                go7Var.getClass();
                gl.d3(new nn0((Object) go7Var, tL_error, (TLObject) obj5, tLObject, obj4, obj3, obj2, obj, (byte) 8));
                break;
            case 4:
                gl.d3(new nn0(tLObject, (cr8) obj6, (gi0) obj4, (zec) obj3, (Activity) obj2, (TLRPC.InputStorePaymentPurpose) obj, (List) obj5, tL_error, (byte) 9));
                break;
            case 5:
                gl.d3(new nn0(tLObject, (cr8) obj6, (gi0) obj4, (zec) obj3, (Activity) obj2, (TLRPC.InputStorePaymentPurpose) obj, (List) obj5, tL_error, (byte) 10));
                break;
            case 6:
                final r7c r7cVar = (r7c) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final p7c p7cVar = (p7c) obj3;
                final jt jtVar = (jt) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                r7cVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_messages_translateResult)) {
                    final byte b2 = 1;
                    gl.d3(new Runnable() { // from class: a7c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            jt jtVar2 = jtVar;
                            p7c p7cVar2 = p7cVar;
                            String str2 = str;
                            TL_stories.StoryItem storyItem2 = storyItem;
                            r7c r7cVar2 = r7cVar;
                            r7cVar2.getClass();
                            switch (b3) {
                                case 0:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    r7cVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                    r7cVar2.K.remove(p7cVar2);
                                    jtVar2.run();
                                    break;
                                default:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    r7cVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                    r7cVar2.K.remove(p7cVar2);
                                    jtVar2.run();
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        gl.d3(new zb7((Object) r7cVar, (Object) storyItem, (Object) str, (Object) tL_textWithEntities, (Object) arrayList.get(0), (Object) p7cVar, (Object) jtVar, (byte) 22));
                        break;
                    } else {
                        final byte b3 = 0;
                        gl.d3(new Runnable() { // from class: a7c
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                jt jtVar2 = jtVar;
                                p7c p7cVar2 = p7cVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                r7c r7cVar2 = r7cVar;
                                r7cVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        r7cVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        r7cVar2.K.remove(p7cVar2);
                                        jtVar2.run();
                                        break;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        r7cVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                                        r7cVar2.K.remove(p7cVar2);
                                        jtVar2.run();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
            default:
                gl.d3(new nn0(obj6, tL_error, (TLObject) obj5, (TLObject) obj4, obj3, (Object) tLObject, obj2, obj, (byte) 11));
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
