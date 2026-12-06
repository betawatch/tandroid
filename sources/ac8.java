// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ac8 implements v22 {
    public final /* synthetic */ dd8 a;

    public ac8(dd8 dd8Var) {
        this.a = dd8Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // v22
    public final void C0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        k5 accountInstance;
        boolean z5;
        String str;
        dd8 dd8Var = this.a;
        if (!dd8Var.j0.n0 || (storyItem = dd8Var.o1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        if (i != 8 && i != 7 && (i != 4 || dd8Var.i2.p1.getSelectedPhotos().isEmpty())) {
            j51 j51Var = dd8Var.i2;
            if (j51Var != null) {
                j51Var.Y(i);
                return;
            }
            return;
        }
        boolean z6 = true;
        if (i != 8) {
            dd8Var.i2.W(true);
        }
        HashMap<Object, Object> selectedPhotos = dd8Var.i2.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = dd8Var.i2.p1.getSelectedPhotosOrder();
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
                    ct6 ct6Var = (ct6) selectedPhotos.get(selectedPhotosOrder.get(i7));
                    uea ueaVar = new uea();
                    boolean z7 = ct6Var.b;
                    if (z7 || (str = ct6Var.h) == null) {
                        String str2 = ct6Var.I;
                        if (str2 != null) {
                            ueaVar.c = str2;
                        }
                    } else {
                        ueaVar.c = str;
                    }
                    ueaVar.e = ct6Var.c;
                    ueaVar.f = ct6Var.g;
                    ueaVar.o = z7;
                    CharSequence charSequence = ct6Var.a;
                    ueaVar.d = charSequence != null ? charSequence.toString() : null;
                    ueaVar.i = ct6Var.n;
                    ueaVar.j = ct6Var.r;
                    ueaVar.h = ct6Var.x;
                    ueaVar.k = ct6Var.s;
                    ueaVar.r = ct6Var.L;
                    ueaVar.t = vea.h(ct6Var.a);
                    ueaVar.u = ct6Var.M;
                    arrayList.add(ueaVar);
                    ct6Var.e();
                }
            }
            boolean z8 = i4 == 0 ? ((uea) arrayList.get(r6)).t : r6;
            HashMap<Object, Object> hashMap = selectedPhotos;
            accountInstance = dd8Var.getAccountInstance();
            ArrayList<Object> arrayList2 = selectedPhotosOrder;
            boolean z9 = r6;
            long j3 = dd8Var.b1;
            if (i == 4 || z4) {
                z5 = z9;
                z9 = true;
            } else {
                z5 = z9;
            }
            vea.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z8, null, null, 0L, false, 0L, dd8Var.B1.getSendMonoForumPeerId(), dd8Var.B1.getSendMessageSuggestionParams(), null, false);
            i4++;
            z6 = true;
            selectedPhotos = hashMap;
            selectedPhotosOrder = arrayList2;
            r6 = z5;
        }
        boolean z10 = z6;
        boolean z11 = r6;
        dd8Var.B1.setFieldText("");
        dd8Var.U(j2 <= 0 ? z10 : z11);
    }

    @Override // v22
    public final boolean I0() {
        return false;
    }

    @Override // v22
    public final void e0() {
        this.a.B1.V();
    }

    @Override // v22
    public final void n(p1 p1Var) {
        yt7.f(this.a.c2).d(p1Var);
    }

    @Override // v22
    public final void o0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        dd8 dd8Var = this.a;
        TL_stories.StoryItem storyItem = dd8Var.o1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = dd8Var.getAccountInstance();
        Editable editable2 = editable != null ? editable : null;
        long j3 = dd8Var.b1;
        ar3 ar3Var = vea.J;
        new Thread(new sca(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
        dd8Var.U(j2 <= 0);
    }

    @Override // v22
    public final boolean x() {
        return this.a.A0();
    }

    @Override // v22
    public final void Q() {
    }

    @Override // v22
    public final void h0(Object obj) {
    }

    @Override // v22
    public final void y0(TLRPC.User user) {
    }
}
