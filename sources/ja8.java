// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ja8 implements q22 {
    public final /* synthetic */ nb8 a;

    public ja8(nb8 nb8Var) {
        this.a = nb8Var;
    }

    @Override // q22
    public final void b0() {
        this.a.V1.V();
    }

    @Override // q22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        nb8 nb8Var = this.a;
        TL_stories.StoryItem storyItem = nb8Var.I1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = nb8Var.getAccountInstance();
        Editable editable2 = editable != null ? editable : null;
        long j3 = nb8Var.v1;
        uq3 uq3Var = cda.J;
        new Thread(new yaa(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
        nb8Var.c0(j2 <= 0);
    }

    @Override // q22
    public final void n(p1 p1Var) {
        ds7.f(this.a.w2).d(p1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // q22
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        k5 accountInstance;
        boolean z5;
        String str;
        nb8 nb8Var = this.a;
        if (!nb8Var.D0.n0 || (storyItem = nb8Var.I1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        if (i != 8 && i != 7 && (i != 4 || nb8Var.C2.p1.getSelectedPhotos().isEmpty())) {
            d51 d51Var = nb8Var.C2;
            if (d51Var != null) {
                d51Var.Y(i);
                return;
            }
            return;
        }
        boolean z6 = true;
        if (i != 8) {
            nb8Var.C2.W(true);
        }
        HashMap<Object, Object> selectedPhotos = nb8Var.C2.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = nb8Var.C2.p1.getSelectedPhotosOrder();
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
                    ks6 ks6Var = (ks6) selectedPhotos.get(selectedPhotosOrder.get(i7));
                    bda bdaVar = new bda();
                    boolean z7 = ks6Var.b;
                    if (z7 || (str = ks6Var.h) == null) {
                        String str2 = ks6Var.I;
                        if (str2 != null) {
                            bdaVar.c = str2;
                        }
                    } else {
                        bdaVar.c = str;
                    }
                    bdaVar.e = ks6Var.c;
                    bdaVar.f = ks6Var.g;
                    bdaVar.o = z7;
                    CharSequence charSequence = ks6Var.a;
                    bdaVar.d = charSequence != null ? charSequence.toString() : null;
                    bdaVar.i = ks6Var.n;
                    bdaVar.j = ks6Var.r;
                    bdaVar.h = ks6Var.x;
                    bdaVar.k = ks6Var.s;
                    bdaVar.r = ks6Var.L;
                    bdaVar.t = cda.h(ks6Var.a);
                    bdaVar.u = ks6Var.M;
                    arrayList.add(bdaVar);
                    ks6Var.e();
                }
            }
            boolean z8 = i4 == 0 ? ((bda) arrayList.get(r6)).t : r6;
            HashMap<Object, Object> hashMap = selectedPhotos;
            accountInstance = nb8Var.getAccountInstance();
            ArrayList<Object> arrayList2 = selectedPhotosOrder;
            boolean z9 = r6;
            long j3 = nb8Var.v1;
            if (i == 4 || z4) {
                z5 = z9;
                z9 = true;
            } else {
                z5 = z9;
            }
            cda.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z8, null, null, 0L, false, 0L, nb8Var.V1.getSendMonoForumPeerId(), nb8Var.V1.getSendMessageSuggestionParams(), null, false);
            i4++;
            z6 = true;
            selectedPhotos = hashMap;
            selectedPhotosOrder = arrayList2;
            r6 = z5;
        }
        boolean z10 = z6;
        boolean z11 = r6;
        nb8Var.V1.setFieldText("");
        nb8Var.c0(j2 <= 0 ? z10 : z11);
    }

    @Override // q22
    public final boolean x() {
        return this.a.I0();
    }

    @Override // q22
    public final boolean z0() {
        return false;
    }

    @Override // q22
    public final void R() {
    }

    @Override // q22
    public final void e0(Object obj) {
    }

    @Override // q22
    public final void p0(TLRPC.User user) {
    }
}
