// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fd8 implements z22 {
    public final /* synthetic */ ie8 a;

    public fd8(ie8 ie8Var) {
        this.a = ie8Var;
    }

    @Override // z22
    public final void I() {
        this.a.B1.V();
    }

    @Override // z22
    public final void a0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        ie8 ie8Var = this.a;
        TL_stories.StoryItem storyItem = ie8Var.o1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = ie8Var.getAccountInstance();
        Editable editable2 = editable != null ? editable : null;
        long j3 = ie8Var.b1;
        dr3 dr3Var = qfa.J;
        new Thread(new mda(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
        ie8Var.U(j2 <= 0);
    }

    @Override // z22
    public final void l(p1 p1Var) {
        dv7.f(this.a.c2).d(p1Var);
    }

    @Override // z22
    public final boolean w() {
        return this.a.A0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // z22
    public final void x0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        k5 accountInstance;
        boolean z5;
        String str;
        ie8 ie8Var = this.a;
        if (!ie8Var.j0.n0 || (storyItem = ie8Var.o1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        if (i != 8 && i != 7 && (i != 4 || ie8Var.i2.p1.getSelectedPhotos().isEmpty())) {
            o51 o51Var = ie8Var.i2;
            if (o51Var != null) {
                o51Var.Y(i);
                return;
            }
            return;
        }
        boolean z6 = true;
        if (i != 8) {
            ie8Var.i2.W(true);
        }
        HashMap<Object, Object> selectedPhotos = ie8Var.i2.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = ie8Var.i2.p1.getSelectedPhotosOrder();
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
                    hu6 hu6Var = (hu6) selectedPhotos.get(selectedPhotosOrder.get(i7));
                    pfa pfaVar = new pfa();
                    boolean z7 = hu6Var.b;
                    if (z7 || (str = hu6Var.h) == null) {
                        String str2 = hu6Var.I;
                        if (str2 != null) {
                            pfaVar.c = str2;
                        }
                    } else {
                        pfaVar.c = str;
                    }
                    pfaVar.e = hu6Var.c;
                    pfaVar.f = hu6Var.g;
                    pfaVar.o = z7;
                    CharSequence charSequence = hu6Var.a;
                    pfaVar.d = charSequence != null ? charSequence.toString() : null;
                    pfaVar.i = hu6Var.n;
                    pfaVar.j = hu6Var.r;
                    pfaVar.h = hu6Var.x;
                    pfaVar.k = hu6Var.s;
                    pfaVar.r = hu6Var.L;
                    pfaVar.t = qfa.h(hu6Var.a);
                    pfaVar.u = hu6Var.M;
                    arrayList.add(pfaVar);
                    hu6Var.e();
                }
            }
            boolean z8 = i4 == 0 ? ((pfa) arrayList.get(r6)).t : r6;
            HashMap<Object, Object> hashMap = selectedPhotos;
            accountInstance = ie8Var.getAccountInstance();
            ArrayList<Object> arrayList2 = selectedPhotosOrder;
            boolean z9 = r6;
            long j3 = ie8Var.b1;
            if (i == 4 || z4) {
                z5 = z9;
                z9 = true;
            } else {
                z5 = z9;
            }
            qfa.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z8, null, null, 0L, false, 0L, ie8Var.B1.getSendMonoForumPeerId(), ie8Var.B1.getSendMessageSuggestionParams(), null, false);
            i4++;
            z6 = true;
            selectedPhotos = hashMap;
            selectedPhotosOrder = arrayList2;
            r6 = z5;
        }
        boolean z10 = z6;
        boolean z11 = r6;
        ie8Var.B1.setFieldText("");
        ie8Var.U(j2 <= 0 ? z10 : z11);
    }

    @Override // z22
    public final boolean z0() {
        return false;
    }

    @Override // z22
    public final void H() {
    }

    @Override // z22
    public final void K(Object obj) {
    }

    @Override // z22
    public final void i0(TLRPC.User user) {
    }
}
