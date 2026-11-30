// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class j78 implements q12 {
    public final /* synthetic */ m88 a;

    public j78(m88 m88Var) {
        this.a = m88Var;
    }

    @Override // q12
    public final boolean E0() {
        return false;
    }

    @Override // q12
    public final void O0(vq0 vq0Var) {
        ep7.f(this.a.m2).d(vq0Var);
    }

    @Override // q12
    public final void V() {
        this.a.L1.U();
    }

    @Override // q12
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        m88 m88Var = this.a;
        TL_stories.StoryItem storyItem = m88Var.y1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = m88Var.getAccountInstance();
        Editable editable2 = editable != null ? editable : null;
        long j3 = m88Var.l1;
        dp3 dp3Var = eaa.J;
        new Thread(new z7a(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
        m88Var.a0(j2 <= 0);
    }

    @Override // q12
    public final boolean o() {
        return this.a.G0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // q12
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        k5 accountInstance;
        boolean z5;
        String str;
        m88 m88Var = this.a;
        if (!m88Var.t0.n0 || (storyItem = m88Var.y1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        if (i != 8 && i != 7 && (i != 4 || m88Var.s2.d2.getSelectedPhotos().isEmpty())) {
            g41 g41Var = m88Var.s2;
            if (g41Var != null) {
                g41Var.I(i);
                return;
            }
            return;
        }
        boolean z6 = true;
        if (i != 8) {
            m88Var.s2.a(true);
        }
        HashMap<Object, Object> selectedPhotos = m88Var.s2.d2.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = m88Var.s2.d2.getSelectedPhotosOrder();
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
                    rp6 rp6Var = (rp6) selectedPhotos.get(selectedPhotosOrder.get(i7));
                    daa daaVar = new daa();
                    boolean z7 = rp6Var.b;
                    if (z7 || (str = rp6Var.h) == null) {
                        String str2 = rp6Var.I;
                        if (str2 != null) {
                            daaVar.c = str2;
                        }
                    } else {
                        daaVar.c = str;
                    }
                    daaVar.e = rp6Var.c;
                    daaVar.f = rp6Var.g;
                    daaVar.o = z7;
                    CharSequence charSequence = rp6Var.a;
                    daaVar.d = charSequence != null ? charSequence.toString() : null;
                    daaVar.i = rp6Var.n;
                    daaVar.j = rp6Var.r;
                    daaVar.h = rp6Var.x;
                    daaVar.k = rp6Var.s;
                    daaVar.r = rp6Var.L;
                    daaVar.t = eaa.h(rp6Var.a);
                    daaVar.u = rp6Var.M;
                    arrayList.add(daaVar);
                    rp6Var.e();
                }
            }
            boolean z8 = i4 == 0 ? ((daa) arrayList.get(r6)).t : r6;
            HashMap<Object, Object> hashMap = selectedPhotos;
            accountInstance = m88Var.getAccountInstance();
            ArrayList<Object> arrayList2 = selectedPhotosOrder;
            boolean z9 = r6;
            long j3 = m88Var.l1;
            if (i == 4 || z4) {
                z5 = z9;
                z9 = true;
            } else {
                z5 = z9;
            }
            eaa.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z8, null, null, 0L, false, 0L, m88Var.L1.getSendMonoForumPeerId(), m88Var.L1.getSendMessageSuggestionParams(), null, false);
            i4++;
            z6 = true;
            selectedPhotos = hashMap;
            selectedPhotosOrder = arrayList2;
            r6 = z5;
        }
        boolean z10 = z6;
        boolean z11 = r6;
        m88Var.L1.setFieldText("");
        m88Var.a0(j2 <= 0 ? z10 : z11);
    }

    @Override // q12
    public final void R() {
    }

    @Override // q12
    public final void e0(Object obj) {
    }

    @Override // q12
    public final void i0(TLRPC.User user) {
    }
}
