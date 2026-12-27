// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class o0b extends coe {
    public final /* synthetic */ q0b h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0b(q0b q0bVar, nob nobVar, long j, int i) {
        super(i, j, nobVar);
        this.h = q0bVar;
    }

    @Override // coe
    public final void a(ArrayList arrayList) {
        cya cyaVar;
        hh7 messageObject;
        q0b q0bVar = this.h;
        t0b t0bVar = q0bVar.J;
        int i = 0;
        while (true) {
            pza[] pzaVarArr = t0bVar.b0;
            if (i >= pzaVarArr.length) {
                cyaVar = null;
                break;
            }
            cya cyaVar2 = pzaVarArr[i].h;
            if (cyaVar2 != null && cyaVar2.getAdapter() == q0bVar) {
                cyaVar = t0bVar.b0[i].h;
                break;
            }
            i++;
        }
        if (cyaVar != null) {
            for (int i2 = 0; i2 < cyaVar.getChildCount(); i2++) {
                View childAt = cyaVar.getChildAt(i2);
                if ((childAt instanceof w0b) && (messageObject = ((w0b) childAt).getMessageObject()) != null && messageObject.I4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override // coe
    public final boolean d(ArrayList arrayList, toc tocVar) {
        TL_stories.StoryItem storyItem;
        gob gobVar = this.h.s;
        ArrayList<TL_stories.StoryViews> arrayList2 = tocVar.views;
        gobVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                TL_stories.StoryViews storyViews = arrayList2.get(i);
                hh7 hh7Var = (hh7) gobVar.j.get(num);
                if (hh7Var != null && (storyItem = hh7Var.l) != null) {
                    storyItem.views = storyViews;
                    z = true;
                }
            }
            if (z) {
                gobVar.x();
            }
        }
        return true;
    }
}
