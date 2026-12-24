// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hm8 implements u42 {
    public final /* synthetic */ jn8 a;

    public hm8(jn8 jn8Var) {
        this.a = jn8Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // u42
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        k5 accountInstance;
        boolean z5;
        String str;
        jn8 jn8Var = this.a;
        if (!jn8Var.n0.q0 || (storyItem = jn8Var.s1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        if (i != 8 && i != 7 && (i != 4 || jn8Var.m2.s1.getSelectedPhotos().isEmpty())) {
            f71 f71Var = jn8Var.m2;
            if (f71Var != null) {
                f71Var.X(i);
                return;
            }
            return;
        }
        boolean z6 = true;
        if (i != 8) {
            jn8Var.m2.V(true);
        }
        HashMap<Object, Object> selectedPhotos = jn8Var.m2.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = jn8Var.m2.s1.getSelectedPhotosOrder();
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
                    a27 a27Var = (a27) selectedPhotos.get(selectedPhotosOrder.get(i7));
                    dqa dqaVar = new dqa();
                    boolean z7 = a27Var.b;
                    if (z7 || (str = a27Var.h) == null) {
                        String str2 = a27Var.I;
                        if (str2 != null) {
                            dqaVar.c = str2;
                        }
                    } else {
                        dqaVar.c = str;
                    }
                    dqaVar.e = a27Var.c;
                    dqaVar.f = a27Var.g;
                    dqaVar.o = z7;
                    CharSequence charSequence = a27Var.a;
                    dqaVar.d = charSequence != null ? charSequence.toString() : null;
                    dqaVar.i = a27Var.n;
                    dqaVar.j = a27Var.r;
                    dqaVar.h = a27Var.x;
                    dqaVar.k = a27Var.s;
                    dqaVar.r = a27Var.L;
                    dqaVar.t = eqa.h(a27Var.a);
                    dqaVar.u = a27Var.M;
                    arrayList.add(dqaVar);
                    a27Var.e();
                }
            }
            boolean z8 = i4 == 0 ? ((dqa) arrayList.get(r6)).t : r6;
            HashMap<Object, Object> hashMap = selectedPhotos;
            accountInstance = jn8Var.getAccountInstance();
            ArrayList<Object> arrayList2 = selectedPhotosOrder;
            boolean z9 = r6;
            long j3 = jn8Var.f1;
            if (i == 4 || z4) {
                z5 = z9;
                z9 = true;
            } else {
                z5 = z9;
            }
            eqa.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z8, null, null, 0L, false, 0L, jn8Var.F1.getSendMonoForumPeerId(), jn8Var.F1.getSendMessageSuggestionParams(), null, false);
            i4++;
            z6 = true;
            selectedPhotos = hashMap;
            selectedPhotosOrder = arrayList2;
            r6 = z5;
        }
        boolean z10 = z6;
        boolean z11 = r6;
        jn8Var.F1.setFieldText("");
        jn8Var.U(j2 <= 0 ? z10 : z11);
    }

    @Override // u42
    public final boolean K() {
        return this.a.A0();
    }

    @Override // u42
    public final boolean N0() {
        return false;
    }

    @Override // u42
    public final void k0() {
        this.a.F1.W();
    }

    @Override // u42
    public final void u(o1 o1Var) {
        j38.f(this.a.g2).d(o1Var);
    }

    @Override // u42
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        jn8 jn8Var = this.a;
        TL_stories.StoryItem storyItem = jn8Var.s1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = jn8Var.getAccountInstance();
        Editable editable2 = editable != null ? editable : null;
        long j3 = jn8Var.f1;
        pv3 pv3Var = eqa.M;
        new Thread(new boa(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
        jn8Var.U(j2 <= 0);
    }

    @Override // u42
    public final void h0() {
    }

    @Override // u42
    public final void B0(TLRPC.User user) {
    }

    @Override // u42
    public final void y0(Object obj) {
    }
}
