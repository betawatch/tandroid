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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ip0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ip0(zy8 zy8Var, fk0 fk0Var, nbf nbfVar, Activity activity, dbc dbcVar, List list, byte b) {
        this.a = b;
        this.e = zy8Var;
        this.c = fk0Var;
        this.f = nbfVar;
        this.d = activity;
        this.g = dbcVar;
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
                nm.h3(new lp0(tL_error, (ubf) obj6, tLObject, (List) obj5, (fk0) obj4, (ubf) obj3, (e) obj2, (dbc) obj, (byte) 1));
                break;
            case 1:
                nm.h3(new lp0(tL_error, (ubf) obj6, tLObject, (List) obj5, (fk0) obj4, (ubf) obj3, (e) obj2, (dbc) obj, (byte) 0));
                break;
            case 2:
                nm.h3(new lp0(obj6, tL_error, tLObject, obj5, obj4, obj3, obj2, obj, (byte) 7));
                break;
            case 3:
                mk7 mk7Var = (mk7) obj6;
                Activity activity = (Activity) obj5;
                ze zeVar = (ze) obj4;
                tm7 tm7Var = (tm7) obj3;
                e eVar = (e) obj2;
                xsd xsdVar = (xsd) obj;
                mk7Var.getClass();
                if (tL_error != null) {
                    nm.h3(new di7((Object) mk7Var, (Object) tm7Var, (Object) activity, (Object) zeVar, (Object) tL_error, (Object) eVar, (Object) xsdVar, (byte) 1));
                    break;
                } else {
                    if (activity != null) {
                        nm.h3(new yi7(activity, zeVar, (byte) 0));
                    }
                    mk7Var.d4((y1d) tLObject, false);
                    nm.h3(new rg(tm7Var, (byte) 2));
                    break;
                }
            case 4:
                ov7 ov7Var = (ov7) obj6;
                ov7Var.getClass();
                nm.h3(new lp0((Object) ov7Var, tL_error, (TLObject) obj5, (Object) tLObject, obj4, obj3, obj2, obj, (byte) 9));
                break;
            case 5:
                nm.h3(new lp0(tLObject, (zy8) obj6, (fk0) obj4, (nbf) obj3, (Activity) obj2, (dbc) obj, (List) obj5, tL_error, (byte) 11));
                break;
            case 6:
                nm.h3(new lp0(tLObject, (zy8) obj6, (fk0) obj4, (nbf) obj3, (Activity) obj2, (dbc) obj, (List) obj5, tL_error, (byte) 10));
                break;
            case 7:
                final x3f x3fVar = (x3f) obj6;
                final TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj5;
                final String str = (String) obj4;
                final v3f v3fVar = (v3f) obj3;
                final tu tuVar = (tu) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                x3fVar.getClass();
                if (!(tLObject instanceof chd)) {
                    final byte b2 = 1;
                    nm.h3(new Runnable() { // from class: z2f
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            tu tuVar2 = tuVar;
                            v3f v3fVar2 = v3fVar;
                            String str2 = str;
                            TL_stories.StoryItem storyItem2 = storyItem;
                            x3f x3fVar2 = x3fVar;
                            x3fVar2.getClass();
                            switch (b3) {
                                case 0:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    x3fVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                    x3fVar2.T.remove(v3fVar2);
                                    tuVar2.run();
                                    break;
                                default:
                                    storyItem2.translatedLng = str2;
                                    storyItem2.translatedText = null;
                                    x3fVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                    x3fVar2.T.remove(v3fVar2);
                                    tuVar2.run();
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((chd) tLObject).result;
                    if (arrayList.size() > 0) {
                        nm.h3(new di7((Object) x3fVar, (Object) storyItem, (Object) str, (Object) tL_textWithEntities, (Object) arrayList.get(0), (Object) v3fVar, (Object) tuVar, (byte) 21));
                        break;
                    } else {
                        final byte b3 = 0;
                        nm.h3(new Runnable() { // from class: z2f
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                tu tuVar2 = tuVar;
                                v3f v3fVar2 = v3fVar;
                                String str2 = str;
                                TL_stories.StoryItem storyItem2 = storyItem;
                                x3f x3fVar2 = x3fVar;
                                x3fVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        x3fVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                        x3fVar2.T.remove(v3fVar2);
                                        tuVar2.run();
                                        break;
                                    default:
                                        storyItem2.translatedLng = str2;
                                        storyItem2.translatedText = null;
                                        x3fVar2.getMessagesController().S1().k.h(storyItem2.dialogId, storyItem2);
                                        x3fVar2.T.remove(v3fVar2);
                                        tuVar2.run();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
            default:
                nm.h3(new lp0((UserInfoActivity) obj6, tL_error, (TLMethod) obj5, (osb) obj4, (l2d) obj3, tLObject, (int[]) obj2, (ArrayList) obj));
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
