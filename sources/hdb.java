// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class hdb extends fdb {
    public final ArrayList C;

    public hdb(int i, ArrayList arrayList) {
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
                e97 e97Var = new e97(i, storyItem);
                e97Var.r0(false);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Integer.valueOf(arrayList2.size()));
                this.C.add(arrayList3);
                arrayList2.add(e97Var);
                i3++;
            }
            i2++;
        }
        if (i3 > 0) {
            rt7.f(i).k(rt7.C5, this);
        }
    }

    @Override // fdb
    public final e97 f(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return (e97) arrayList.get(i);
        }
        return null;
    }

    @Override // fdb
    public final int g() {
        return this.i.size();
    }

    @Override // fdb
    public final ArrayList h() {
        return new ArrayList(this.C);
    }

    @Override // fdb
    public final int i() {
        return this.i.size();
    }

    @Override // fdb
    public final boolean k() {
        return false;
    }

    @Override // fdb
    public final boolean l() {
        return false;
    }

    @Override // fdb
    public final boolean q(int i, List list, boolean z) {
        return false;
    }

    @Override // fdb
    public final boolean r(int i) {
        return false;
    }

    @Override // fdb
    public final void j() {
    }

    @Override // fdb
    public final void s() {
    }

    @Override // fdb
    public final void x() {
    }
}
