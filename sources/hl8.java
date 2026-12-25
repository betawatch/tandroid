// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class hl8 implements s42 {
    public final /* synthetic */ jm8 a;

    public hl8(jm8 jm8Var) {
        this.a = jm8Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // s42
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        k5 accountInstance;
        boolean z5;
        String str;
        jm8 jm8Var = this.a;
        if (!jm8Var.n0.q0 || (storyItem = jm8Var.s1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        if (i != 8 && i != 7 && (i != 4 || jm8Var.m2.s1.getSelectedPhotos().isEmpty())) {
            d71 d71Var = jm8Var.m2;
            if (d71Var != null) {
                d71Var.X(i);
                return;
            }
            return;
        }
        boolean z6 = true;
        if (i != 8) {
            jm8Var.m2.V(true);
        }
        HashMap<Object, Object> selectedPhotos = jm8Var.m2.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = jm8Var.m2.s1.getSelectedPhotosOrder();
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
                    l17 l17Var = (l17) selectedPhotos.get(selectedPhotosOrder.get(i7));
                    dpa dpaVar = new dpa();
                    boolean z7 = l17Var.b;
                    if (z7 || (str = l17Var.h) == null) {
                        String str2 = l17Var.I;
                        if (str2 != null) {
                            dpaVar.c = str2;
                        }
                    } else {
                        dpaVar.c = str;
                    }
                    dpaVar.e = l17Var.c;
                    dpaVar.f = l17Var.g;
                    dpaVar.o = z7;
                    CharSequence charSequence = l17Var.a;
                    dpaVar.d = charSequence != null ? charSequence.toString() : null;
                    dpaVar.i = l17Var.n;
                    dpaVar.j = l17Var.r;
                    dpaVar.h = l17Var.x;
                    dpaVar.k = l17Var.s;
                    dpaVar.r = l17Var.L;
                    dpaVar.t = epa.h(l17Var.a);
                    dpaVar.u = l17Var.M;
                    arrayList.add(dpaVar);
                    l17Var.e();
                }
            }
            boolean z8 = i4 == 0 ? ((dpa) arrayList.get(r6)).t : r6;
            HashMap<Object, Object> hashMap = selectedPhotos;
            accountInstance = jm8Var.getAccountInstance();
            ArrayList<Object> arrayList2 = selectedPhotosOrder;
            boolean z9 = r6;
            long j3 = jm8Var.f1;
            if (i == 4 || z4) {
                z5 = z9;
                z9 = true;
            } else {
                z5 = z9;
            }
            epa.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z8, null, null, 0L, false, 0L, jm8Var.F1.getSendMonoForumPeerId(), jm8Var.F1.getSendMessageSuggestionParams(), null, false);
            i4++;
            z6 = true;
            selectedPhotos = hashMap;
            selectedPhotosOrder = arrayList2;
            r6 = z5;
        }
        boolean z10 = z6;
        boolean z11 = r6;
        jm8Var.F1.setFieldText("");
        jm8Var.U(j2 <= 0 ? z10 : z11);
    }

    @Override // s42
    public final boolean K() {
        return this.a.A0();
    }

    @Override // s42
    public final boolean M0() {
        return false;
    }

    @Override // s42
    public final void j0() {
        this.a.F1.W();
    }

    @Override // s42
    public final void u(o1 o1Var) {
        v28.f(this.a.g2).d(o1Var);
    }

    @Override // s42
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        jm8 jm8Var = this.a;
        TL_stories.StoryItem storyItem = jm8Var.s1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = jm8Var.getAccountInstance();
        Editable editable2 = editable != null ? editable : null;
        long j3 = jm8Var.f1;
        nv3 nv3Var = epa.M;
        new Thread(new bna(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
        jm8Var.U(j2 <= 0);
    }

    @Override // s42
    public final void g0() {
    }

    @Override // s42
    public final void A0(TLRPC.User user) {
    }

    @Override // s42
    public final void x0(Object obj) {
    }
}
