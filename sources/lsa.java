// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class lsa extends ptc {
    public final /* synthetic */ nsa h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lsa(nsa nsaVar, bgb bgbVar, long j, int i) {
        super(i, j, bgbVar);
        this.h = nsaVar;
    }

    @Override // ptc
    public final void a(ArrayList arrayList) {
        tpa tpaVar;
        ab7 messageObject;
        nsa nsaVar = this.h;
        qsa qsaVar = nsaVar.G;
        int i = 0;
        while (true) {
            kra[] kraVarArr = qsaVar.n0;
            if (i >= kraVarArr.length) {
                tpaVar = null;
                break;
            }
            tpa tpaVar2 = kraVarArr[i].h;
            if (tpaVar2 != null && tpaVar2.getAdapter() == nsaVar) {
                tpaVar = qsaVar.n0[i].h;
                break;
            }
            i++;
        }
        if (tpaVar != null) {
            for (int i2 = 0; i2 < tpaVar.getChildCount(); i2++) {
                View childAt = tpaVar.getChildAt(i2);
                if ((childAt instanceof tsa) && (messageObject = ((tsa) childAt).getMessageObject()) != null && messageObject.y4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override // ptc
    public final boolean d(ArrayList arrayList, TL_stories.TL_stories_storyViews tL_stories_storyViews) {
        TL_stories.StoryItem storyItem;
        ufb ufbVar = this.h.s;
        ArrayList<TL_stories.StoryViews> arrayList2 = tL_stories_storyViews.views;
        ufbVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                TL_stories.StoryViews storyViews = arrayList2.get(i);
                ab7 ab7Var = (ab7) ufbVar.j.get(num);
                if (ab7Var != null && (storyItem = ab7Var.l) != null) {
                    storyItem.views = storyViews;
                    z = true;
                }
            }
            if (z) {
                ufbVar.x();
            }
        }
        return true;
    }
}
