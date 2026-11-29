// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class t78 implements m22 {
    public final /* synthetic */ x88 a;

    public t78(x88 x88Var) {
        this.a = x88Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // m22
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        k5 accountInstance;
        boolean z5;
        String str;
        x88 x88Var = this.a;
        if (!x88Var.z0.n0 || (storyItem = x88Var.E1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        if (i != 8 && i != 7 && (i != 4 || x88Var.y2.d2.getSelectedPhotos().isEmpty())) {
            f51 f51Var = x88Var.y2;
            if (f51Var != null) {
                f51Var.I(i);
                return;
            }
            return;
        }
        boolean z6 = true;
        if (i != 8) {
            x88Var.y2.a(true);
        }
        HashMap<Object, Object> selectedPhotos = x88Var.y2.d2.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = x88Var.y2.d2.getSelectedPhotosOrder();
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
                    lq6 lq6Var = (lq6) selectedPhotos.get(selectedPhotosOrder.get(i7));
                    iaa iaaVar = new iaa();
                    boolean z7 = lq6Var.b;
                    if (z7 || (str = lq6Var.h) == null) {
                        String str2 = lq6Var.I;
                        if (str2 != null) {
                            iaaVar.c = str2;
                        }
                    } else {
                        iaaVar.c = str;
                    }
                    iaaVar.e = lq6Var.c;
                    iaaVar.f = lq6Var.g;
                    iaaVar.o = z7;
                    CharSequence charSequence = lq6Var.a;
                    iaaVar.d = charSequence != null ? charSequence.toString() : null;
                    iaaVar.i = lq6Var.n;
                    iaaVar.j = lq6Var.r;
                    iaaVar.h = lq6Var.x;
                    iaaVar.k = lq6Var.s;
                    iaaVar.r = lq6Var.L;
                    iaaVar.t = jaa.h(lq6Var.a);
                    iaaVar.u = lq6Var.M;
                    arrayList.add(iaaVar);
                    lq6Var.e();
                }
            }
            boolean z8 = i4 == 0 ? ((iaa) arrayList.get(r6)).t : r6;
            HashMap<Object, Object> hashMap = selectedPhotos;
            accountInstance = x88Var.getAccountInstance();
            ArrayList<Object> arrayList2 = selectedPhotosOrder;
            boolean z9 = r6;
            long j3 = x88Var.r1;
            if (i == 4 || z4) {
                z5 = z9;
                z9 = true;
            } else {
                z5 = z9;
            }
            jaa.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z8, null, null, 0L, false, 0L, x88Var.R1.getSendMonoForumPeerId(), x88Var.R1.getSendMessageSuggestionParams(), null, false);
            i4++;
            z6 = true;
            selectedPhotos = hashMap;
            selectedPhotosOrder = arrayList2;
            r6 = z5;
        }
        boolean z10 = z6;
        boolean z11 = r6;
        x88Var.R1.setFieldText("");
        x88Var.a0(j2 <= 0 ? z10 : z11);
    }

    @Override // m22
    public final boolean J() {
        return this.a.G0();
    }

    @Override // m22
    public final boolean O0() {
        return false;
    }

    @Override // m22
    public final void c1(vr0 vr0Var) {
        op7.f(this.a.s2).d(vr0Var);
    }

    @Override // m22
    public final void m0() {
        this.a.R1.U();
    }

    @Override // m22
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        x88 x88Var = this.a;
        TL_stories.StoryItem storyItem = x88Var.E1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = x88Var.getAccountInstance();
        Editable editable2 = editable != null ? editable : null;
        long j3 = x88Var.r1;
        aq3 aq3Var = jaa.J;
        new Thread(new g8a(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
        x88Var.a0(j2 <= 0);
    }

    @Override // m22
    public final void f0() {
    }

    @Override // m22
    public final void E0(TLRPC.User user) {
    }

    @Override // m22
    public final void v0(Object obj) {
    }
}
