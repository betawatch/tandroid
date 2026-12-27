// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class iob extends gob {
    public final ArrayList C;

    public iob(int i, ArrayList arrayList) {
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
                hh7 hh7Var = new hh7(i, storyItem);
                hh7Var.s0(false);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Integer.valueOf(arrayList2.size()));
                this.C.add(arrayList3);
                arrayList2.add(hh7Var);
                i3++;
            }
            i2++;
        }
        if (i3 > 0) {
            q28.f(i).k(q28.G5, this);
        }
    }

    @Override // gob
    public final hh7 f(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return (hh7) arrayList.get(i);
        }
        return null;
    }

    @Override // gob
    public final int g() {
        return this.i.size();
    }

    @Override // gob
    public final ArrayList h() {
        return new ArrayList(this.C);
    }

    @Override // gob
    public final int i() {
        return this.i.size();
    }

    @Override // gob
    public final boolean k() {
        return false;
    }

    @Override // gob
    public final boolean l() {
        return false;
    }

    @Override // gob
    public final boolean q(int i, List list, boolean z) {
        return false;
    }

    @Override // gob
    public final boolean r(int i) {
        return false;
    }

    @Override // gob
    public final void j() {
    }

    @Override // gob
    public final void s() {
    }

    @Override // gob
    public final void x() {
    }
}
