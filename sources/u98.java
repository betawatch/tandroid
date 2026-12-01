// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class u98 implements d22 {
    public final /* synthetic */ ya8 a;

    public u98(ya8 ya8Var) {
        this.a = ya8Var;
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
        ya8 ya8Var = this.a;
        TL_stories.StoryItem storyItem = ya8Var.E1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = ya8Var.getAccountInstance();
        Editable editable2 = editable != null ? editable : null;
        long j3 = ya8Var.r1;
        zp3 zp3Var = oca.J;
        new Thread(new kaa(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
        ya8Var.a0(j2 <= 0);
    }

    @Override // d22
    public final void p(p1 p1Var) {
        or7.f(this.a.s2).d(p1Var);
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
        ya8 ya8Var = this.a;
        if (!ya8Var.z0.n0 || (storyItem = ya8Var.E1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        if (i != 8 && i != 7 && (i != 4 || ya8Var.y2.p1.getSelectedPhotos().isEmpty())) {
            r41 r41Var = ya8Var.y2;
            if (r41Var != null) {
                r41Var.Y(i);
                return;
            }
            return;
        }
        boolean z6 = true;
        if (i != 8) {
            ya8Var.y2.W(true);
        }
        HashMap<Object, Object> selectedPhotos = ya8Var.y2.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = ya8Var.y2.p1.getSelectedPhotosOrder();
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
                    rr6 rr6Var = (rr6) selectedPhotos.get(selectedPhotosOrder.get(i7));
                    nca ncaVar = new nca();
                    boolean z7 = rr6Var.b;
                    if (z7 || (str = rr6Var.h) == null) {
                        String str2 = rr6Var.I;
                        if (str2 != null) {
                            ncaVar.c = str2;
                        }
                    } else {
                        ncaVar.c = str;
                    }
                    ncaVar.e = rr6Var.c;
                    ncaVar.f = rr6Var.g;
                    ncaVar.o = z7;
                    CharSequence charSequence = rr6Var.a;
                    ncaVar.d = charSequence != null ? charSequence.toString() : null;
                    ncaVar.i = rr6Var.n;
                    ncaVar.j = rr6Var.r;
                    ncaVar.h = rr6Var.x;
                    ncaVar.k = rr6Var.s;
                    ncaVar.r = rr6Var.L;
                    ncaVar.t = oca.h(rr6Var.a);
                    ncaVar.u = rr6Var.M;
                    arrayList.add(ncaVar);
                    rr6Var.e();
                }
            }
            boolean z8 = i4 == 0 ? ((nca) arrayList.get(r6)).t : r6;
            HashMap<Object, Object> hashMap = selectedPhotos;
            accountInstance = ya8Var.getAccountInstance();
            ArrayList<Object> arrayList2 = selectedPhotosOrder;
            boolean z9 = r6;
            long j3 = ya8Var.r1;
            if (i == 4 || z4) {
                z5 = z9;
                z9 = true;
            } else {
                z5 = z9;
            }
            oca.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z8, null, null, 0L, false, 0L, ya8Var.R1.getSendMonoForumPeerId(), ya8Var.R1.getSendMessageSuggestionParams(), null, false);
            i4++;
            z6 = true;
            selectedPhotos = hashMap;
            selectedPhotosOrder = arrayList2;
            r6 = z5;
        }
        boolean z10 = z6;
        boolean z11 = r6;
        ya8Var.R1.setFieldText("");
        ya8Var.a0(j2 <= 0 ? z10 : z11);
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
