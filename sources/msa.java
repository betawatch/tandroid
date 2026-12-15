// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class msa extends rtc {
    public final /* synthetic */ osa h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public msa(osa osaVar, cgb cgbVar, long j, int i) {
        super(i, j, cgbVar);
        this.h = osaVar;
    }

    @Override // rtc
    public final void a(ArrayList arrayList) {
        upa upaVar;
        bb7 messageObject;
        osa osaVar = this.h;
        rsa rsaVar = osaVar.G;
        int i = 0;
        while (true) {
            lra[] lraVarArr = rsaVar.n0;
            if (i >= lraVarArr.length) {
                upaVar = null;
                break;
            }
            upa upaVar2 = lraVarArr[i].h;
            if (upaVar2 != null && upaVar2.getAdapter() == osaVar) {
                upaVar = rsaVar.n0[i].h;
                break;
            }
            i++;
        }
        if (upaVar != null) {
            for (int i2 = 0; i2 < upaVar.getChildCount(); i2++) {
                View childAt = upaVar.getChildAt(i2);
                if ((childAt instanceof usa) && (messageObject = ((usa) childAt).getMessageObject()) != null && messageObject.y4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override // rtc
    public final boolean d(ArrayList arrayList, TL_stories.TL_stories_storyViews tL_stories_storyViews) {
        TL_stories.StoryItem storyItem;
        vfb vfbVar = this.h.s;
        ArrayList<TL_stories.StoryViews> arrayList2 = tL_stories_storyViews.views;
        vfbVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                TL_stories.StoryViews storyViews = arrayList2.get(i);
                bb7 bb7Var = (bb7) vfbVar.j.get(num);
                if (bb7Var != null && (storyItem = bb7Var.l) != null) {
                    storyItem.views = storyViews;
                    z = true;
                }
            }
            if (z) {
                vfbVar.x();
            }
        }
        return true;
    }
}
