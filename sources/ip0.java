// default package

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ip0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ip0(ix8 ix8Var, fk0 fk0Var, w7f w7fVar, Activity activity, m8c m8cVar, List list, byte b) {
        this.a = b;
        this.e = ix8Var;
        this.c = fk0Var;
        this.f = w7fVar;
        this.d = activity;
        this.g = m8cVar;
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
                nm.h3(new lp0(tL_error, (d8f) obj6, tLObject, (List) obj5, (fk0) obj4, (d8f) obj3, (e) obj2, (m8c) obj, (byte) 1));
                break;
            case 1:
                nm.h3(new lp0(tL_error, (d8f) obj6, tLObject, (List) obj5, (fk0) obj4, (d8f) obj3, (e) obj2, (m8c) obj, (byte) 0));
                break;
            case 2:
                nm.h3(new lp0(obj6, tL_error, tLObject, obj5, obj4, obj3, obj2, obj, (byte) 7));
                break;
            case 3:
                gj7 gj7Var = (gj7) obj6;
                Activity activity = (Activity) obj5;
                ze zeVar = (ze) obj4;
                ol7 ol7Var = (ol7) obj3;
                e eVar = (e) obj2;
                cqd cqdVar = (cqd) obj;
                gj7Var.getClass();
                if (tL_error != null) {
                    nm.h3(new xg7((Object) gj7Var, (Object) ol7Var, (Object) activity, (Object) zeVar, (Object) tL_error, (Object) eVar, (Object) cqdVar, (byte) 1));
                    break;
                } else {
                    if (activity != null) {
                        nm.h3(new th7(activity, zeVar, (byte) 0));
                    }
                    gj7Var.f4((ezc) tLObject, false);
                    nm.h3(new rg(ol7Var, (byte) 2));
                    break;
                }
            case 4:
                gu7 gu7Var = (gu7) obj6;
                gu7Var.getClass();
                nm.h3(new lp0((Object) gu7Var, tL_error, (TLObject) obj5, (Object) tLObject, obj4, obj3, obj2, obj, (byte) 9));
                break;
            case 5:
                nm.h3(new lp0(tLObject, (ix8) obj6, (fk0) obj4, (w7f) obj3, (Activity) obj2, (m8c) obj, (List) obj5, tL_error, (byte) 11));
                break;
            case 6:
                nm.h3(new lp0(tLObject, (ix8) obj6, (fk0) obj4, (w7f) obj3, (Activity) obj2, (m8c) obj, (List) obj5, tL_error, (byte) 10));
                break;
            case 7:
                final i0f i0fVar = (i0f) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final g0f g0fVar = (g0f) obj3;
                final tu tuVar = (tu) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                i0fVar.getClass();
                if (!(tLObject instanceof ied)) {
                    final byte b2 = 1;
                    nm.h3(new Runnable() { // from class: qze
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            tu tuVar2 = tuVar;
                            g0f g0fVar2 = g0fVar;
                            String str2 = str;
                            TL_stories.StoryItem storyItem2 = storyItem;
                            i0f i0fVar2 = i0fVar;
                            i0fVar2.getClass();
                            switch (b3) {
                                case 0:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    i0fVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                    i0fVar2.P.remove(g0fVar2);
                                    tuVar2.run();
                                    break;
                                default:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    i0fVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                    i0fVar2.P.remove(g0fVar2);
                                    tuVar2.run();
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((ied) tLObject).result;
                    if (arrayList.size() > 0) {
                        nm.h3(new xg7((Object) i0fVar, (Object) storyItem, (Object) str, (Object) tL_textWithEntities, (Object) arrayList.get(0), (Object) g0fVar, (Object) tuVar, (byte) 21));
                        break;
                    } else {
                        final byte b3 = 0;
                        nm.h3(new Runnable() { // from class: qze
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                tu tuVar2 = tuVar;
                                g0f g0fVar2 = g0fVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                i0f i0fVar2 = i0fVar;
                                i0fVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        i0fVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                        i0fVar2.P.remove(g0fVar2);
                                        tuVar2.run();
                                        break;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        i0fVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                        i0fVar2.P.remove(g0fVar2);
                                        tuVar2.run();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
            default:
                nm.h3(new lp0((UserInfoActivity) obj6, tL_error, (TLMethod) obj5, (gqb) obj4, (rzc) obj3, tLObject, (int[]) obj2, (ArrayList) obj));
                break;
        }
    }

    public /* synthetic */ ip0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
