// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ula extends jmc {
    public final /* synthetic */ wla h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ula(wla wlaVar, z8b z8bVar, long j, int i) {
        super(i, j, z8bVar);
        this.h = wlaVar;
    }

    @Override // jmc
    public final void a(ArrayList arrayList) {
        eja ejaVar;
        s67 messageObject;
        wla wlaVar = this.h;
        zla zlaVar = wlaVar.G;
        int i = 0;
        while (true) {
            uka[] ukaVarArr = zlaVar.n0;
            if (i >= ukaVarArr.length) {
                ejaVar = null;
                break;
            }
            eja ejaVar2 = ukaVarArr[i].h;
            if (ejaVar2 != null && ejaVar2.getAdapter() == wlaVar) {
                ejaVar = zlaVar.n0[i].h;
                break;
            }
            i++;
        }
        if (ejaVar != null) {
            for (int i2 = 0; i2 < ejaVar.getChildCount(); i2++) {
                View childAt = ejaVar.getChildAt(i2);
                if ((childAt instanceof dma) && (messageObject = ((dma) childAt).getMessageObject()) != null && messageObject.w4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override // jmc
    public final boolean d(ArrayList arrayList, TL_stories.TL_stories_storyViews tL_stories_storyViews) {
        TL_stories.StoryItem storyItem;
        s8b s8bVar = this.h.s;
        ArrayList<TL_stories.StoryViews> arrayList2 = tL_stories_storyViews.views;
        s8bVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                TL_stories.StoryViews storyViews = arrayList2.get(i);
                s67 s67Var = (s67) s8bVar.j.get(num);
                if (s67Var != null && (storyItem = s67Var.l) != null) {
                    storyItem.views = storyViews;
                    z = true;
                }
            }
            if (z) {
                s8bVar.x();
            }
        }
        return true;
    }
}
