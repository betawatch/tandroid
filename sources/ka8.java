// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ka8 implements q22 {
    public final /* synthetic */ ob8 a;

    public ka8(ob8 ob8Var) {
        this.a = ob8Var;
    }

    @Override // q22
    public final void b0() {
        this.a.V1.V();
    }

    @Override // q22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        ob8 ob8Var = this.a;
        TL_stories.StoryItem storyItem = ob8Var.I1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = ob8Var.getAccountInstance();
        Editable editable2 = editable != null ? editable : null;
        long j3 = ob8Var.v1;
        uq3 uq3Var = dda.J;
        new Thread(new zaa(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
        ob8Var.c0(j2 <= 0);
    }

    @Override // q22
    public final void n(p1 p1Var) {
        es7.f(this.a.w2).d(p1Var);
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
        ob8 ob8Var = this.a;
        if (!ob8Var.D0.n0 || (storyItem = ob8Var.I1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        if (i != 8 && i != 7 && (i != 4 || ob8Var.C2.p1.getSelectedPhotos().isEmpty())) {
            d51 d51Var = ob8Var.C2;
            if (d51Var != null) {
                d51Var.Y(i);
                return;
            }
            return;
        }
        boolean z6 = true;
        if (i != 8) {
            ob8Var.C2.W(true);
        }
        HashMap<Object, Object> selectedPhotos = ob8Var.C2.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = ob8Var.C2.p1.getSelectedPhotosOrder();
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
                    ls6 ls6Var = (ls6) selectedPhotos.get(selectedPhotosOrder.get(i7));
                    cda cdaVar = new cda();
                    boolean z7 = ls6Var.b;
                    if (z7 || (str = ls6Var.h) == null) {
                        String str2 = ls6Var.I;
                        if (str2 != null) {
                            cdaVar.c = str2;
                        }
                    } else {
                        cdaVar.c = str;
                    }
                    cdaVar.e = ls6Var.c;
                    cdaVar.f = ls6Var.g;
                    cdaVar.o = z7;
                    CharSequence charSequence = ls6Var.a;
                    cdaVar.d = charSequence != null ? charSequence.toString() : null;
                    cdaVar.i = ls6Var.n;
                    cdaVar.j = ls6Var.r;
                    cdaVar.h = ls6Var.x;
                    cdaVar.k = ls6Var.s;
                    cdaVar.r = ls6Var.L;
                    cdaVar.t = dda.h(ls6Var.a);
                    cdaVar.u = ls6Var.M;
                    arrayList.add(cdaVar);
                    ls6Var.e();
                }
            }
            boolean z8 = i4 == 0 ? ((cda) arrayList.get(r6)).t : r6;
            HashMap<Object, Object> hashMap = selectedPhotos;
            accountInstance = ob8Var.getAccountInstance();
            ArrayList<Object> arrayList2 = selectedPhotosOrder;
            boolean z9 = r6;
            long j3 = ob8Var.v1;
            if (i == 4 || z4) {
                z5 = z9;
                z9 = true;
            } else {
                z5 = z9;
            }
            dda.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z8, null, null, 0L, false, 0L, ob8Var.V1.getSendMonoForumPeerId(), ob8Var.V1.getSendMessageSuggestionParams(), null, false);
            i4++;
            z6 = true;
            selectedPhotos = hashMap;
            selectedPhotosOrder = arrayList2;
            r6 = z5;
        }
        boolean z10 = z6;
        boolean z11 = r6;
        ob8Var.V1.setFieldText("");
        ob8Var.c0(j2 <= 0 ? z10 : z11);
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
