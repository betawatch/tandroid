// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q88 implements q12 {
    public final /* synthetic */ t98 a;

    public q88(t98 t98Var) {
        this.a = t98Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // q12
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        k5 accountInstance;
        boolean z5;
        String str;
        t98 t98Var = this.a;
        if (!t98Var.z0.n0 || (storyItem = t98Var.E1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        if (i != 8 && i != 7 && (i != 4 || t98Var.y2.d2.getSelectedPhotos().isEmpty())) {
            g41 g41Var = t98Var.y2;
            if (g41Var != null) {
                g41Var.I(i);
                return;
            }
            return;
        }
        boolean z6 = true;
        if (i != 8) {
            t98Var.y2.a(true);
        }
        HashMap<Object, Object> selectedPhotos = t98Var.y2.d2.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = t98Var.y2.d2.getSelectedPhotosOrder();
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
                    uq6 uq6Var = (uq6) selectedPhotos.get(selectedPhotosOrder.get(i7));
                    jba jbaVar = new jba();
                    boolean z7 = uq6Var.b;
                    if (z7 || (str = uq6Var.h) == null) {
                        String str2 = uq6Var.I;
                        if (str2 != null) {
                            jbaVar.c = str2;
                        }
                    } else {
                        jbaVar.c = str;
                    }
                    jbaVar.e = uq6Var.c;
                    jbaVar.f = uq6Var.g;
                    jbaVar.o = z7;
                    CharSequence charSequence = uq6Var.a;
                    jbaVar.d = charSequence != null ? charSequence.toString() : null;
                    jbaVar.i = uq6Var.n;
                    jbaVar.j = uq6Var.r;
                    jbaVar.h = uq6Var.x;
                    jbaVar.k = uq6Var.s;
                    jbaVar.r = uq6Var.L;
                    jbaVar.t = kba.h(uq6Var.a);
                    jbaVar.u = uq6Var.M;
                    arrayList.add(jbaVar);
                    uq6Var.e();
                }
            }
            boolean z8 = i4 == 0 ? ((jba) arrayList.get(r6)).t : r6;
            HashMap<Object, Object> hashMap = selectedPhotos;
            accountInstance = t98Var.getAccountInstance();
            ArrayList<Object> arrayList2 = selectedPhotosOrder;
            boolean z9 = r6;
            long j3 = t98Var.r1;
            if (i == 4 || z4) {
                z5 = z9;
                z9 = true;
            } else {
                z5 = z9;
            }
            kba.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z8, null, null, 0L, false, 0L, t98Var.R1.getSendMonoForumPeerId(), t98Var.R1.getSendMessageSuggestionParams(), null, false);
            i4++;
            z6 = true;
            selectedPhotos = hashMap;
            selectedPhotosOrder = arrayList2;
            r6 = z5;
        }
        boolean z10 = z6;
        boolean z11 = r6;
        t98Var.R1.setFieldText("");
        t98Var.a0(j2 <= 0 ? z10 : z11);
    }

    @Override // q12
    public final boolean J() {
        return this.a.G0();
    }

    @Override // q12
    public final boolean O0() {
        return false;
    }

    @Override // q12
    public final void b1(vq0 vq0Var) {
        lq7.f(this.a.s2).d(vq0Var);
    }

    @Override // q12
    public final void m0() {
        this.a.R1.U();
    }

    @Override // q12
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        t98 t98Var = this.a;
        TL_stories.StoryItem storyItem = t98Var.E1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = t98Var.getAccountInstance();
        Editable editable2 = editable != null ? editable : null;
        long j3 = t98Var.r1;
        gp3 gp3Var = kba.J;
        new Thread(new g9a(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
        t98Var.a0(j2 <= 0);
    }

    @Override // q12
    public final void E0(TLRPC.User user) {
    }

    @Override // q12
    public final void f0() {
    }

    @Override // q12
    public final void v0(Object obj) {
    }
}
