// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class n1b extends rpe {
    public final /* synthetic */ p1b h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1b(p1b p1bVar, npb npbVar, long j, int i) {
        super(i, j, npbVar);
        this.h = p1bVar;
    }

    @Override // rpe
    public final void a(ArrayList arrayList) {
        bza bzaVar;
        vh7 messageObject;
        p1b p1bVar = this.h;
        s1b s1bVar = p1bVar.J;
        int i = 0;
        while (true) {
            o0b[] o0bVarArr = s1bVar.b0;
            if (i >= o0bVarArr.length) {
                bzaVar = null;
                break;
            }
            bza bzaVar2 = o0bVarArr[i].h;
            if (bzaVar2 != null && bzaVar2.getAdapter() == p1bVar) {
                bzaVar = s1bVar.b0[i].h;
                break;
            }
            i++;
        }
        if (bzaVar != null) {
            for (int i2 = 0; i2 < bzaVar.getChildCount(); i2++) {
                View childAt = bzaVar.getChildAt(i2);
                if ((childAt instanceof v1b) && (messageObject = ((v1b) childAt).getMessageObject()) != null && messageObject.I4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override // rpe
    public final boolean d(ArrayList arrayList, bqc bqcVar) {
        TL_stories.StoryItem storyItem;
        fpb fpbVar = this.h.s;
        ArrayList<TL_stories.StoryViews> arrayList2 = bqcVar.views;
        fpbVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                TL_stories.StoryViews storyViews = arrayList2.get(i);
                vh7 vh7Var = (vh7) fpbVar.j.get(num);
                if (vh7Var != null && (storyItem = vh7Var.l) != null) {
                    storyItem.views = storyViews;
                    z = true;
                }
            }
            if (z) {
                fpbVar.x();
            }
        }
        return true;
    }
}
