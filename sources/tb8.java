// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class tb8 implements q22 {
    public final /* synthetic */ wc8 a;

    public tb8(wc8 wc8Var) {
        this.a = wc8Var;
    }

    @Override // q22
    public final void b0() {
        this.a.V1.V();
    }

    @Override // q22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        wc8 wc8Var = this.a;
        TL_stories.StoryItem storyItem = wc8Var.I1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = wc8Var.getAccountInstance();
        Editable editable2 = editable != null ? editable : null;
        long j3 = wc8Var.v1;
        vq3 vq3Var = kea.J;
        new Thread(new hca(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
        wc8Var.c0(j2 <= 0);
    }

    @Override // q22
    public final void o(p1 p1Var) {
        rt7.f(this.a.w2).d(p1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // q22
    public final void u0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        k5 accountInstance;
        boolean z5;
        String str;
        wc8 wc8Var = this.a;
        if (!wc8Var.D0.n0 || (storyItem = wc8Var.I1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        if (i != 8 && i != 7 && (i != 4 || wc8Var.C2.p1.getSelectedPhotos().isEmpty())) {
            e51 e51Var = wc8Var.C2;
            if (e51Var != null) {
                e51Var.Y(i);
                return;
            }
            return;
        }
        boolean z6 = true;
        if (i != 8) {
            wc8Var.C2.W(true);
        }
        HashMap<Object, Object> selectedPhotos = wc8Var.C2.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = wc8Var.C2.p1.getSelectedPhotosOrder();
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
                    ws6 ws6Var = (ws6) selectedPhotos.get(selectedPhotosOrder.get(i7));
                    jea jeaVar = new jea();
                    boolean z7 = ws6Var.b;
                    if (z7 || (str = ws6Var.h) == null) {
                        String str2 = ws6Var.I;
                        if (str2 != null) {
                            jeaVar.c = str2;
                        }
                    } else {
                        jeaVar.c = str;
                    }
                    jeaVar.e = ws6Var.c;
                    jeaVar.f = ws6Var.g;
                    jeaVar.o = z7;
                    CharSequence charSequence = ws6Var.a;
                    jeaVar.d = charSequence != null ? charSequence.toString() : null;
                    jeaVar.i = ws6Var.n;
                    jeaVar.j = ws6Var.r;
                    jeaVar.h = ws6Var.x;
                    jeaVar.k = ws6Var.s;
                    jeaVar.r = ws6Var.L;
                    jeaVar.t = kea.h(ws6Var.a);
                    jeaVar.u = ws6Var.M;
                    arrayList.add(jeaVar);
                    ws6Var.e();
                }
            }
            boolean z8 = i4 == 0 ? ((jea) arrayList.get(r6)).t : r6;
            HashMap<Object, Object> hashMap = selectedPhotos;
            accountInstance = wc8Var.getAccountInstance();
            ArrayList<Object> arrayList2 = selectedPhotosOrder;
            boolean z9 = r6;
            long j3 = wc8Var.v1;
            if (i == 4 || z4) {
                z5 = z9;
                z9 = true;
            } else {
                z5 = z9;
            }
            kea.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z8, null, null, 0L, false, 0L, wc8Var.V1.getSendMonoForumPeerId(), wc8Var.V1.getSendMessageSuggestionParams(), null, false);
            i4++;
            z6 = true;
            selectedPhotos = hashMap;
            selectedPhotosOrder = arrayList2;
            r6 = z5;
        }
        boolean z10 = z6;
        boolean z11 = r6;
        wc8Var.V1.setFieldText("");
        wc8Var.c0(j2 <= 0 ? z10 : z11);
    }

    @Override // q22
    public final boolean x() {
        return this.a.I0();
    }

    @Override // q22
    public final boolean z0() {
        return false;
    }

    @Override // q22
    public final void L() {
    }

    @Override // q22
    public final void e0(Object obj) {
    }

    @Override // q22
    public final void p0(TLRPC.User user) {
    }
}
