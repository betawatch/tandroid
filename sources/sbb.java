// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class sbb extends qbb {
    public final ArrayList C;

    public sbb(int i, ArrayList arrayList) {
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
                u87 u87Var = new u87(i, storyItem);
                u87Var.r0(false);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Integer.valueOf(arrayList2.size()));
                this.C.add(arrayList3);
                arrayList2.add(u87Var);
                i3++;
            }
            i2++;
        }
        if (i3 > 0) {
            es7.f(i).k(es7.A5, this);
        }
    }

    @Override // qbb
    public final u87 f(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return (u87) arrayList.get(i);
        }
        return null;
    }

    @Override // qbb
    public final int g() {
        return this.i.size();
    }

    @Override // qbb
    public final ArrayList h() {
        return new ArrayList(this.C);
    }

    @Override // qbb
    public final int i() {
        return this.i.size();
    }

    @Override // qbb
    public final boolean k() {
        return false;
    }

    @Override // qbb
    public final boolean l() {
        return false;
    }

    @Override // qbb
    public final boolean q(int i, List list, boolean z) {
        return false;
    }

    @Override // qbb
    public final boolean r(int i) {
        return false;
    }

    @Override // qbb
    public final void j() {
    }

    @Override // qbb
    public final void s() {
    }

    @Override // qbb
    public final void x() {
    }
}
