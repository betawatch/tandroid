// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class tf8 implements o22 {
    public final /* synthetic */ vg8 a;

    public tf8(vg8 vg8Var) {
        this.a = vg8Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // o22
    public final void E0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        k5 accountInstance;
        boolean z5;
        String str;
        vg8 vg8Var = this.a;
        if (!vg8Var.k0.n0 || (storyItem = vg8Var.p1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        if (i != 8 && i != 7 && (i != 4 || vg8Var.j2.p1.getSelectedPhotos().isEmpty())) {
            l51 l51Var = vg8Var.j2;
            if (l51Var != null) {
                l51Var.X(i);
                return;
            }
            return;
        }
        boolean z6 = true;
        if (i != 8) {
            vg8Var.j2.V(true);
        }
        HashMap<Object, Object> selectedPhotos = vg8Var.j2.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = vg8Var.j2.p1.getSelectedPhotosOrder();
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
                    xv6 xv6Var = (xv6) selectedPhotos.get(selectedPhotosOrder.get(i7));
                    oia oiaVar = new oia();
                    boolean z7 = xv6Var.b;
                    if (z7 || (str = xv6Var.h) == null) {
                        String str2 = xv6Var.I;
                        if (str2 != null) {
                            oiaVar.c = str2;
                        }
                    } else {
                        oiaVar.c = str;
                    }
                    oiaVar.e = xv6Var.c;
                    oiaVar.f = xv6Var.g;
                    oiaVar.o = z7;
                    CharSequence charSequence = xv6Var.a;
                    oiaVar.d = charSequence != null ? charSequence.toString() : null;
                    oiaVar.i = xv6Var.n;
                    oiaVar.j = xv6Var.r;
                    oiaVar.h = xv6Var.x;
                    oiaVar.k = xv6Var.s;
                    oiaVar.r = xv6Var.L;
                    oiaVar.t = pia.h(xv6Var.a);
                    oiaVar.u = xv6Var.M;
                    arrayList.add(oiaVar);
                    xv6Var.e();
                }
            }
            boolean z8 = i4 == 0 ? ((oia) arrayList.get(r6)).t : r6;
            HashMap<Object, Object> hashMap = selectedPhotos;
            accountInstance = vg8Var.getAccountInstance();
            ArrayList<Object> arrayList2 = selectedPhotosOrder;
            boolean z9 = r6;
            long j3 = vg8Var.c1;
            if (i == 4 || z4) {
                z5 = z9;
                z9 = true;
            } else {
                z5 = z9;
            }
            pia.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z8, null, null, 0L, false, 0L, vg8Var.C1.getSendMonoForumPeerId(), vg8Var.C1.getSendMessageSuggestionParams(), null, false);
            i4++;
            z6 = true;
            selectedPhotos = hashMap;
            selectedPhotosOrder = arrayList2;
            r6 = z5;
        }
        boolean z10 = z6;
        boolean z11 = r6;
        vg8Var.C1.setFieldText("");
        vg8Var.U(j2 <= 0 ? z10 : z11);
    }

    @Override // o22
    public final boolean I() {
        return this.a.A0();
    }

    @Override // o22
    public final boolean I0() {
        return false;
    }

    @Override // o22
    public final void T() {
        this.a.C1.V();
    }

    @Override // o22
    public final void m0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        vg8 vg8Var = this.a;
        TL_stories.StoryItem storyItem = vg8Var.p1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = vg8Var.getAccountInstance();
        Editable editable2 = editable != null ? editable : null;
        long j3 = vg8Var.c1;
        wr3 wr3Var = pia.J;
        new Thread(new lga(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
        vg8Var.U(j2 <= 0);
    }

    @Override // o22
    public final void s(p1 p1Var) {
        xw7.f(this.a.d2).d(p1Var);
    }

    @Override // o22
    public final void Q() {
    }

    @Override // o22
    public final void j0(Object obj) {
    }

    @Override // o22
    public final void u0(TLRPC.User user) {
    }
}
