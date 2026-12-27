// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class hpb extends fpb {
    public final ArrayList C;

    public hpb(int i, ArrayList arrayList) {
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
                vh7 vh7Var = new vh7(i, storyItem);
                vh7Var.s0(false);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Integer.valueOf(arrayList2.size()));
                this.C.add(arrayList3);
                arrayList2.add(vh7Var);
                i3++;
            }
            i2++;
        }
        if (i3 > 0) {
            e38.f(i).k(e38.G5, this);
        }
    }

    @Override // fpb
    public final vh7 f(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return (vh7) arrayList.get(i);
        }
        return null;
    }

    @Override // fpb
    public final int g() {
        return this.i.size();
    }

    @Override // fpb
    public final ArrayList h() {
        return new ArrayList(this.C);
    }

    @Override // fpb
    public final int i() {
        return this.i.size();
    }

    @Override // fpb
    public final boolean k() {
        return false;
    }

    @Override // fpb
    public final boolean l() {
        return false;
    }

    @Override // fpb
    public final boolean q(int i, List list, boolean z) {
        return false;
    }

    @Override // fpb
    public final boolean r(int i) {
        return false;
    }

    @Override // fpb
    public final void j() {
    }

    @Override // fpb
    public final void s() {
    }

    @Override // fpb
    public final void x() {
    }
}
