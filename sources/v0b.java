// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class v0b extends a5d {
    public final /* synthetic */ x0b h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0b(x0b x0bVar, uob uobVar, long j, int i) {
        super(i, j, uobVar);
        this.h = x0bVar;
    }

    @Override // a5d
    public final void a(ArrayList arrayList) {
        kya kyaVar;
        qh7 messageObject;
        x0b x0bVar = this.h;
        a1b a1bVar = x0bVar.J;
        int i = 0;
        while (true) {
            wza[] wzaVarArr = a1bVar.b0;
            if (i >= wzaVarArr.length) {
                kyaVar = null;
                break;
            }
            kya kyaVar2 = wzaVarArr[i].h;
            if (kyaVar2 != null && kyaVar2.getAdapter() == x0bVar) {
                kyaVar = a1bVar.b0[i].h;
                break;
            }
            i++;
        }
        if (kyaVar != null) {
            for (int i2 = 0; i2 < kyaVar.getChildCount(); i2++) {
                View childAt = kyaVar.getChildAt(i2);
                if ((childAt instanceof d1b) && (messageObject = ((d1b) childAt).getMessageObject()) != null && messageObject.I4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override // a5d
    public final boolean d(ArrayList arrayList, TL_stories.TL_stories_storyViews tL_stories_storyViews) {
        TL_stories.StoryItem storyItem;
        nob nobVar = this.h.s;
        ArrayList<TL_stories.StoryViews> arrayList2 = tL_stories_storyViews.views;
        nobVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                TL_stories.StoryViews storyViews = arrayList2.get(i);
                qh7 qh7Var = (qh7) nobVar.j.get(num);
                if (qh7Var != null && (storyItem = qh7Var.l) != null) {
                    storyItem.views = storyViews;
                    z = true;
                }
            }
            if (z) {
                nobVar.x();
            }
        }
        return true;
    }
}
