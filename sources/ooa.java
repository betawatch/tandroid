// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ooa extends ipc {
    public final /* synthetic */ qoa h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ooa(qoa qoaVar, wbb wbbVar, long j, int i) {
        super(i, j, wbbVar);
        this.h = qoaVar;
    }

    @Override // ipc
    public final void a(ArrayList arrayList) {
        xla xlaVar;
        s87 messageObject;
        qoa qoaVar = this.h;
        toa toaVar = qoaVar.G;
        int i = 0;
        while (true) {
            nna[] nnaVarArr = toaVar.n0;
            if (i >= nnaVarArr.length) {
                xlaVar = null;
                break;
            }
            xla xlaVar2 = nnaVarArr[i].h;
            if (xlaVar2 != null && xlaVar2.getAdapter() == qoaVar) {
                xlaVar = toaVar.n0[i].h;
                break;
            }
            i++;
        }
        if (xlaVar != null) {
            for (int i2 = 0; i2 < xlaVar.getChildCount(); i2++) {
                View childAt = xlaVar.getChildAt(i2);
                if ((childAt instanceof xoa) && (messageObject = ((xoa) childAt).getMessageObject()) != null && messageObject.w4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override // ipc
    public final boolean d(ArrayList arrayList, TL_stories.TL_stories_storyViews tL_stories_storyViews) {
        TL_stories.StoryItem storyItem;
        pbb pbbVar = this.h.s;
        ArrayList<TL_stories.StoryViews> arrayList2 = tL_stories_storyViews.views;
        pbbVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                TL_stories.StoryViews storyViews = arrayList2.get(i);
                s87 s87Var = (s87) pbbVar.j.get(num);
                if (s87Var != null && (storyItem = s87Var.l) != null) {
                    storyItem.views = storyViews;
                    z = true;
                }
            }
            if (z) {
                pbbVar.x();
            }
        }
        return true;
    }
}
