// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class n8b extends l8b {
    public final ArrayList C;

    public n8b(int i, ArrayList arrayList) {
        super(i, 0L, 3, -1, null);
        this.C = new ArrayList();
        F(arrayList);
    }

    public final void F(ArrayList arrayList) {
        int i;
        ArrayList arrayList2 = this.i;
        arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = arrayList.size();
            i = this.c;
            if (i2 >= size) {
                break;
            }
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i2);
            if (storyItem != null) {
                storyItem.messageId = arrayList2.size();
                y57 y57Var = new y57(i, storyItem);
                y57Var.r0(false);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Integer.valueOf(arrayList2.size()));
                this.C.add(arrayList3);
                arrayList2.add(y57Var);
                i3++;
            }
            i2++;
        }
        if (i3 > 0) {
            ep7.f(i).k(ep7.A5, this);
        }
    }

    @Override // l8b
    public final y57 f(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return (y57) arrayList.get(i);
        }
        return null;
    }

    @Override // l8b
    public final int g() {
        return this.i.size();
    }

    @Override // l8b
    public final ArrayList h() {
        return new ArrayList(this.C);
    }

    @Override // l8b
    public final int i() {
        return this.i.size();
    }

    @Override // l8b
    public final boolean k() {
        return false;
    }

    @Override // l8b
    public final boolean l() {
        return false;
    }

    @Override // l8b
    public final boolean q(int i, List list, boolean z) {
        return false;
    }

    @Override // l8b
    public final boolean r(int i) {
        return false;
    }

    @Override // l8b
    public final void j() {
    }

    @Override // l8b
    public final void s() {
    }

    @Override // l8b
    public final void x() {
    }
}
