// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ce8 implements v22 {
    public final /* synthetic */ ff8 a;

    public ce8(ff8 ff8Var) {
        this.a = ff8Var;
    }

    @Override // v22
    public final void A(p1 p1Var) {
        sv7.f(this.a.d2).d(p1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // v22
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        k5 accountInstance;
        boolean z5;
        String str;
        ff8 ff8Var = this.a;
        if (!ff8Var.k0.n0 || (storyItem = ff8Var.p1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        if (i != 8 && i != 7 && (i != 4 || ff8Var.j2.p1.getSelectedPhotos().isEmpty())) {
            o51 o51Var = ff8Var.j2;
            if (o51Var != null) {
                o51Var.Y(i);
                return;
            }
            return;
        }
        boolean z6 = true;
        if (i != 8) {
            ff8Var.j2.W(true);
        }
        HashMap<Object, Object> selectedPhotos = ff8Var.j2.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = ff8Var.j2.p1.getSelectedPhotosOrder();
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
                    uu6 uu6Var = (uu6) selectedPhotos.get(selectedPhotosOrder.get(i7));
                    qga qgaVar = new qga();
                    boolean z7 = uu6Var.b;
                    if (z7 || (str = uu6Var.h) == null) {
                        String str2 = uu6Var.I;
                        if (str2 != null) {
                            qgaVar.c = str2;
                        }
                    } else {
                        qgaVar.c = str;
                    }
                    qgaVar.e = uu6Var.c;
                    qgaVar.f = uu6Var.g;
                    qgaVar.o = z7;
                    CharSequence charSequence = uu6Var.a;
                    qgaVar.d = charSequence != null ? charSequence.toString() : null;
                    qgaVar.i = uu6Var.n;
                    qgaVar.j = uu6Var.r;
                    qgaVar.h = uu6Var.x;
                    qgaVar.k = uu6Var.s;
                    qgaVar.r = uu6Var.L;
                    qgaVar.t = rga.h(uu6Var.a);
                    qgaVar.u = uu6Var.M;
                    arrayList.add(qgaVar);
                    uu6Var.e();
                }
            }
            boolean z8 = i4 == 0 ? ((qga) arrayList.get(r6)).t : r6;
            HashMap<Object, Object> hashMap = selectedPhotos;
            accountInstance = ff8Var.getAccountInstance();
            ArrayList<Object> arrayList2 = selectedPhotosOrder;
            boolean z9 = r6;
            long j3 = ff8Var.c1;
            if (i == 4 || z4) {
                z5 = z9;
                z9 = true;
            } else {
                z5 = z9;
            }
            rga.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z8, null, null, 0L, false, 0L, ff8Var.C1.getSendMonoForumPeerId(), ff8Var.C1.getSendMessageSuggestionParams(), null, false);
            i4++;
            z6 = true;
            selectedPhotos = hashMap;
            selectedPhotosOrder = arrayList2;
            r6 = z5;
        }
        boolean z10 = z6;
        boolean z11 = r6;
        ff8Var.C1.setFieldText("");
        ff8Var.U(j2 <= 0 ? z10 : z11);
    }

    @Override // v22
    public final void M0() {
        this.a.C1.V();
    }

    @Override // v22
    public final boolean U1() {
        return false;
    }

    @Override // v22
    public final boolean V() {
        return this.a.A0();
    }

    @Override // v22
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        ff8 ff8Var = this.a;
        TL_stories.StoryItem storyItem = ff8Var.p1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = ff8Var.getAccountInstance();
        Editable editable2 = editable != null ? editable : null;
        long j3 = ff8Var.c1;
        tr3 tr3Var = rga.J;
        new Thread(new nea(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
        ff8Var.U(j2 <= 0);
    }

    @Override // v22
    public final void B0() {
    }

    @Override // v22
    public final void T0(Object obj) {
    }

    @Override // v22
    public final void i1(TLRPC.User user) {
    }
}
