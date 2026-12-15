// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class isa extends htc {
    public final /* synthetic */ ksa h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public isa(ksa ksaVar, yfb yfbVar, long j, int i) {
        super(i, j, yfbVar);
        this.h = ksaVar;
    }

    @Override // htc
    public final void a(ArrayList arrayList) {
        qpa qpaVar;
        xa7 messageObject;
        ksa ksaVar = this.h;
        nsa nsaVar = ksaVar.G;
        int i = 0;
        while (true) {
            gra[] graVarArr = nsaVar.n0;
            if (i >= graVarArr.length) {
                qpaVar = null;
                break;
            }
            qpa qpaVar2 = graVarArr[i].h;
            if (qpaVar2 != null && qpaVar2.getAdapter() == ksaVar) {
                qpaVar = nsaVar.n0[i].h;
                break;
            }
            i++;
        }
        if (qpaVar != null) {
            for (int i2 = 0; i2 < qpaVar.getChildCount(); i2++) {
                View childAt = qpaVar.getChildAt(i2);
                if ((childAt instanceof qsa) && (messageObject = ((qsa) childAt).getMessageObject()) != null && messageObject.y4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override // htc
    public final boolean d(ArrayList arrayList, TL_stories.TL_stories_storyViews tL_stories_storyViews) {
        TL_stories.StoryItem storyItem;
        rfb rfbVar = this.h.s;
        ArrayList<TL_stories.StoryViews> arrayList2 = tL_stories_storyViews.views;
        rfbVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                TL_stories.StoryViews storyViews = arrayList2.get(i);
                xa7 xa7Var = (xa7) rfbVar.j.get(num);
                if (xa7Var != null && (storyItem = xa7Var.l) != null) {
                    storyItem.views = storyViews;
                    z = true;
                }
            }
            if (z) {
                rfbVar.x();
            }
        }
        return true;
    }
}
