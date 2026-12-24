// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class v1b extends l6d {
    public final /* synthetic */ x1b h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1b(x1b x1bVar, upb upbVar, long j, int i) {
        super(i, j, upbVar);
        this.h = x1bVar;
    }

    @Override // l6d
    public final void a(ArrayList arrayList) {
        kza kzaVar;
        fi7 messageObject;
        x1b x1bVar = this.h;
        a2b a2bVar = x1bVar.J;
        int i = 0;
        while (true) {
            w0b[] w0bVarArr = a2bVar.b0;
            if (i >= w0bVarArr.length) {
                kzaVar = null;
                break;
            }
            kza kzaVar2 = w0bVarArr[i].h;
            if (kzaVar2 != null && kzaVar2.getAdapter() == x1bVar) {
                kzaVar = a2bVar.b0[i].h;
                break;
            }
            i++;
        }
        if (kzaVar != null) {
            for (int i2 = 0; i2 < kzaVar.getChildCount(); i2++) {
                View childAt = kzaVar.getChildAt(i2);
                if ((childAt instanceof d2b) && (messageObject = ((d2b) childAt).getMessageObject()) != null && messageObject.I4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override // l6d
    public final boolean d(ArrayList arrayList, TL_stories.TL_stories_storyViews tL_stories_storyViews) {
        TL_stories.StoryItem storyItem;
        mpb mpbVar = this.h.s;
        ArrayList<TL_stories.StoryViews> arrayList2 = tL_stories_storyViews.views;
        mpbVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                TL_stories.StoryViews storyViews = arrayList2.get(i);
                fi7 fi7Var = (fi7) mpbVar.j.get(num);
                if (fi7Var != null && (storyItem = fi7Var.l) != null) {
                    storyItem.views = storyViews;
                    z = true;
                }
            }
            if (z) {
                mpbVar.x();
            }
        }
        return true;
    }
}
