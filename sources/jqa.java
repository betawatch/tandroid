// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jqa extends frc {
    public final /* synthetic */ lqa h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jqa(lqa lqaVar, vdb vdbVar, long j, int i) {
        super(i, j, vdbVar);
        this.h = lqaVar;
    }

    @Override // frc
    public final void a(ArrayList arrayList) {
        tna tnaVar;
        k97 messageObject;
        lqa lqaVar = this.h;
        oqa oqaVar = lqaVar.G;
        int i = 0;
        while (true) {
            jpa[] jpaVarArr = oqaVar.n0;
            if (i >= jpaVarArr.length) {
                tnaVar = null;
                break;
            }
            tna tnaVar2 = jpaVarArr[i].h;
            if (tnaVar2 != null && tnaVar2.getAdapter() == lqaVar) {
                tnaVar = oqaVar.n0[i].h;
                break;
            }
            i++;
        }
        if (tnaVar != null) {
            for (int i2 = 0; i2 < tnaVar.getChildCount(); i2++) {
                View childAt = tnaVar.getChildAt(i2);
                if ((childAt instanceof sqa) && (messageObject = ((sqa) childAt).getMessageObject()) != null && messageObject.x4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override // frc
    public final boolean d(ArrayList arrayList, TL_stories.TL_stories_storyViews tL_stories_storyViews) {
        TL_stories.StoryItem storyItem;
        odb odbVar = this.h.s;
        ArrayList<TL_stories.StoryViews> arrayList2 = tL_stories_storyViews.views;
        odbVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                TL_stories.StoryViews storyViews = arrayList2.get(i);
                k97 k97Var = (k97) odbVar.j.get(num);
                if (k97Var != null && (storyItem = k97Var.l) != null) {
                    storyItem.views = storyViews;
                    z = true;
                }
            }
            if (z) {
                odbVar.x();
            }
        }
        return true;
    }
}
