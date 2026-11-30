// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class u9b extends s9b {
    public final ArrayList C;

    public u9b(int i, ArrayList arrayList) {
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
                a77 a77Var = new a77(i, storyItem);
                a77Var.r0(false);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Integer.valueOf(arrayList2.size()));
                this.C.add(arrayList3);
                arrayList2.add(a77Var);
                i3++;
            }
            i2++;
        }
        if (i3 > 0) {
            lq7.f(i).k(lq7.A5, this);
        }
    }

    @Override // s9b
    public final a77 f(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return (a77) arrayList.get(i);
        }
        return null;
    }

    @Override // s9b
    public final int g() {
        return this.i.size();
    }

    @Override // s9b
    public final ArrayList h() {
        return new ArrayList(this.C);
    }

    @Override // s9b
    public final int i() {
        return this.i.size();
    }

    @Override // s9b
    public final boolean k() {
        return false;
    }

    @Override // s9b
    public final boolean l() {
        return false;
    }

    @Override // s9b
    public final boolean q(int i, List list, boolean z) {
        return false;
    }

    @Override // s9b
    public final boolean r(int i) {
        return false;
    }

    @Override // s9b
    public final void j() {
    }

    @Override // s9b
    public final void s() {
    }

    @Override // s9b
    public final void x() {
    }
}
