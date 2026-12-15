// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class tfb extends rfb {
    public final ArrayList C;

    public tfb(int i, ArrayList arrayList) {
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
                xa7 xa7Var = new xa7(i, storyItem);
                xa7Var.r0(false);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Integer.valueOf(arrayList2.size()));
                this.C.add(arrayList3);
                arrayList2.add(xa7Var);
                i3++;
            }
            i2++;
        }
        if (i3 > 0) {
            ov7.f(i).k(ov7.C5, this);
        }
    }

    @Override // rfb
    public final xa7 f(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return (xa7) arrayList.get(i);
        }
        return null;
    }

    @Override // rfb
    public final int g() {
        return this.i.size();
    }

    @Override // rfb
    public final ArrayList h() {
        return new ArrayList(this.C);
    }

    @Override // rfb
    public final int i() {
        return this.i.size();
    }

    @Override // rfb
    public final boolean k() {
        return false;
    }

    @Override // rfb
    public final boolean l() {
        return false;
    }

    @Override // rfb
    public final boolean q(int i, List list, boolean z) {
        return false;
    }

    @Override // rfb
    public final boolean r(int i) {
        return false;
    }

    @Override // rfb
    public final void j() {
    }

    @Override // rfb
    public final void s() {
    }

    @Override // rfb
    public final void x() {
    }
}
