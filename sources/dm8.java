// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dm8 implements n42 {
    public final /* synthetic */ fn8 a;

    public dm8(fn8 fn8Var) {
        this.a = fn8Var;
    }

    @Override // n42
    public final void A0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        fn8 fn8Var = this.a;
        TL_stories.StoryItem storyItem = fn8Var.s1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = fn8Var.getAccountInstance();
        Editable editable2 = editable != null ? editable : null;
        long j3 = fn8Var.f1;
        jv3 jv3Var = wpa.M;
        new Thread(new tna(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
        fn8Var.U(j2 <= 0);
    }

    @Override // n42
    public final boolean I() {
        return this.a.A0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // n42
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        k5 accountInstance;
        boolean z5;
        String str;
        fn8 fn8Var = this.a;
        if (!fn8Var.n0.q0 || (storyItem = fn8Var.s1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        if (i != 8 && i != 7 && (i != 4 || fn8Var.m2.s1.getSelectedPhotos().isEmpty())) {
            z61 z61Var = fn8Var.m2;
            if (z61Var != null) {
                z61Var.X(i);
                return;
            }
            return;
        }
        boolean z6 = true;
        if (i != 8) {
            fn8Var.m2.V(true);
        }
        HashMap<Object, Object> selectedPhotos = fn8Var.m2.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = fn8Var.m2.s1.getSelectedPhotosOrder();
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
                    t17 t17Var = (t17) selectedPhotos.get(selectedPhotosOrder.get(i7));
                    vpa vpaVar = new vpa();
                    boolean z7 = t17Var.b;
                    if (z7 || (str = t17Var.h) == null) {
                        String str2 = t17Var.I;
                        if (str2 != null) {
                            vpaVar.c = str2;
                        }
                    } else {
                        vpaVar.c = str;
                    }
                    vpaVar.e = t17Var.c;
                    vpaVar.f = t17Var.g;
                    vpaVar.o = z7;
                    CharSequence charSequence = t17Var.a;
                    vpaVar.d = charSequence != null ? charSequence.toString() : null;
                    vpaVar.i = t17Var.n;
                    vpaVar.j = t17Var.r;
                    vpaVar.h = t17Var.x;
                    vpaVar.k = t17Var.s;
                    vpaVar.r = t17Var.L;
                    vpaVar.t = wpa.h(t17Var.a);
                    vpaVar.u = t17Var.M;
                    arrayList.add(vpaVar);
                    t17Var.e();
                }
            }
            boolean z8 = i4 == 0 ? ((vpa) arrayList.get(r6)).t : r6;
            HashMap<Object, Object> hashMap = selectedPhotos;
            accountInstance = fn8Var.getAccountInstance();
            ArrayList<Object> arrayList2 = selectedPhotosOrder;
            boolean z9 = r6;
            long j3 = fn8Var.f1;
            if (i == 4 || z4) {
                z5 = z9;
                z9 = true;
            } else {
                z5 = z9;
            }
            wpa.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z8, null, null, 0L, false, 0L, fn8Var.F1.getSendMonoForumPeerId(), fn8Var.F1.getSendMessageSuggestionParams(), null, false);
            i4++;
            z6 = true;
            selectedPhotos = hashMap;
            selectedPhotosOrder = arrayList2;
            r6 = z5;
        }
        boolean z10 = z6;
        boolean z11 = r6;
        fn8Var.F1.setFieldText("");
        fn8Var.U(j2 <= 0 ? z10 : z11);
    }

    @Override // n42
    public final boolean K0() {
        return false;
    }

    @Override // n42
    public final void m0() {
        this.a.F1.W();
    }

    @Override // n42
    public final void s(o1 o1Var) {
        e38.f(this.a.g2).d(o1Var);
    }

    @Override // n42
    public final void N() {
    }

    @Override // n42
    public final void E0(TLRPC.User user) {
    }

    @Override // n42
    public final void z0(Object obj) {
    }
}
