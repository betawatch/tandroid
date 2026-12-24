// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class fua extends axc {
    public final /* synthetic */ hua h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fua(hua huaVar, yhb yhbVar, long j, int i) {
        super(i, j, yhbVar);
        this.h = huaVar;
    }

    @Override // axc
    public final void a(ArrayList arrayList) {
        tra traVar;
        fc7 messageObject;
        hua huaVar = this.h;
        kua kuaVar = huaVar.G;
        int i = 0;
        while (true) {
            gta[] gtaVarArr = kuaVar.V;
            if (i >= gtaVarArr.length) {
                traVar = null;
                break;
            }
            tra traVar2 = gtaVarArr[i].h;
            if (traVar2 != null && traVar2.getAdapter() == huaVar) {
                traVar = kuaVar.V[i].h;
                break;
            }
            i++;
        }
        if (traVar != null) {
            for (int i2 = 0; i2 < traVar.getChildCount(); i2++) {
                View childAt = traVar.getChildAt(i2);
                if ((childAt instanceof nua) && (messageObject = ((nua) childAt).getMessageObject()) != null && messageObject.G4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override // axc
    public final boolean d(ArrayList arrayList, TL_stories.TL_stories_storyViews tL_stories_storyViews) {
        TL_stories.StoryItem storyItem;
        rhb rhbVar = this.h.s;
        ArrayList<TL_stories.StoryViews> arrayList2 = tL_stories_storyViews.views;
        rhbVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                TL_stories.StoryViews storyViews = arrayList2.get(i);
                fc7 fc7Var = (fc7) rhbVar.j.get(num);
                if (fc7Var != null && (storyItem = fc7Var.l) != null) {
                    storyItem.views = storyViews;
                    z = true;
                }
            }
            if (z) {
                rhbVar.x();
            }
        }
        return true;
    }
}
