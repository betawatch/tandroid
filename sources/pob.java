// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class pob extends nob {
    public final ArrayList C;

    public pob(int i, ArrayList arrayList) {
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
                qh7 qh7Var = new qh7(i, storyItem);
                qh7Var.s0(false);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Integer.valueOf(arrayList2.size()));
                this.C.add(arrayList3);
                arrayList2.add(qh7Var);
                i3++;
            }
            i2++;
        }
        if (i3 > 0) {
            v28.f(i).k(v28.G5, this);
        }
    }

    @Override // nob
    public final qh7 f(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return (qh7) arrayList.get(i);
        }
        return null;
    }

    @Override // nob
    public final int g() {
        return this.i.size();
    }

    @Override // nob
    public final ArrayList h() {
        return new ArrayList(this.C);
    }

    @Override // nob
    public final int i() {
        return this.i.size();
    }

    @Override // nob
    public final boolean k() {
        return false;
    }

    @Override // nob
    public final boolean l() {
        return false;
    }

    @Override // nob
    public final boolean q(int i, List list, boolean z) {
        return false;
    }

    @Override // nob
    public final boolean r(int i) {
        return false;
    }

    @Override // nob
    public final void j() {
    }

    @Override // nob
    public final void s() {
    }

    @Override // nob
    public final void x() {
    }
}
