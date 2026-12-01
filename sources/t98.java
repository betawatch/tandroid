// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class t98 implements d22 {
    public final /* synthetic */ xa8 a;

    public t98(xa8 xa8Var) {
        this.a = xa8Var;
    }

    @Override // d22
    public final boolean B0() {
        return false;
    }

    @Override // d22
    public final void b0() {
        this.a.R1.V();
    }

    @Override // d22
    public final void n0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        xa8 xa8Var = this.a;
        TL_stories.StoryItem storyItem = xa8Var.E1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = xa8Var.getAccountInstance();
        Editable editable2 = editable != null ? editable : null;
        long j3 = xa8Var.r1;
        aq3 aq3Var = nca.J;
        new Thread(new jaa(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
        xa8Var.a0(j2 <= 0);
    }

    @Override // d22
    public final void p(p1 p1Var) {
        nr7.f(this.a.s2).d(p1Var);
    }

    @Override // d22
    public final boolean x() {
        return this.a.G0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // d22
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        k5 accountInstance;
        boolean z5;
        String str;
        xa8 xa8Var = this.a;
        if (!xa8Var.z0.n0 || (storyItem = xa8Var.E1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        if (i != 8 && i != 7 && (i != 4 || xa8Var.y2.p1.getSelectedPhotos().isEmpty())) {
            r41 r41Var = xa8Var.y2;
            if (r41Var != null) {
                r41Var.Y(i);
                return;
            }
            return;
        }
        boolean z6 = true;
        if (i != 8) {
            xa8Var.y2.W(true);
        }
        HashMap<Object, Object> selectedPhotos = xa8Var.y2.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = xa8Var.y2.p1.getSelectedPhotosOrder();
        if (selectedPhotos.isEmpty()) {
            return;
        }
        ?? r6 = 0;
        int i4 = 0;
        while (i4 < Math.ceil(selectedPhotos.size() / 10.0f)) {
            int i5 = i4 * 10;
            int min = Math.min(10, selectedPhotos.size() - i5);
            ?? arrayList = new ArrayList();
            for (int i6 = r6; i6 < min; i6++) {
                int i7 = i5 + i6;
                if (i7 < selectedPhotosOrder.size()) {
                    sr6 sr6Var = (sr6) selectedPhotos.get(selectedPhotosOrder.get(i7));
                    mca mcaVar = new mca();
                    boolean z7 = sr6Var.b;
                    if (z7 || (str = sr6Var.h) == null) {
                        String str2 = sr6Var.I;
                        if (str2 != null) {
                            mcaVar.c = str2;
                        }
                    } else {
                        mcaVar.c = str;
                    }
                    mcaVar.e = sr6Var.c;
                    mcaVar.f = sr6Var.g;
                    mcaVar.o = z7;
                    CharSequence charSequence = sr6Var.a;
                    mcaVar.d = charSequence != null ? charSequence.toString() : null;
                    mcaVar.i = sr6Var.n;
                    mcaVar.j = sr6Var.r;
                    mcaVar.h = sr6Var.x;
                    mcaVar.k = sr6Var.s;
                    mcaVar.r = sr6Var.L;
                    mcaVar.t = nca.h(sr6Var.a);
                    mcaVar.u = sr6Var.M;
                    arrayList.add(mcaVar);
                    sr6Var.e();
                }
            }
            boolean z8 = i4 == 0 ? ((mca) arrayList.get(r6)).t : r6;
            HashMap<Object, Object> hashMap = selectedPhotos;
            accountInstance = xa8Var.getAccountInstance();
            ArrayList<Object> arrayList2 = selectedPhotosOrder;
            boolean z9 = r6;
            long j3 = xa8Var.r1;
            if (i == 4 || z4) {
                z5 = z9;
                z9 = true;
            } else {
                z5 = z9;
            }
            nca.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z8, null, null, 0L, false, 0L, xa8Var.R1.getSendMonoForumPeerId(), xa8Var.R1.getSendMessageSuggestionParams(), null, false);
            i4++;
            z6 = true;
            selectedPhotos = hashMap;
            selectedPhotosOrder = arrayList2;
            r6 = z5;
        }
        boolean z10 = z6;
        boolean z11 = r6;
        xa8Var.R1.setFieldText("");
        xa8Var.a0(j2 <= 0 ? z10 : z11);
    }

    @Override // d22
    public final void L() {
    }

    @Override // d22
    public final void f0(Object obj) {
    }

    @Override // d22
    public final void q0(TLRPC.User user) {
    }
}
