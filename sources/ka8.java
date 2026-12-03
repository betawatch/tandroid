// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ka8 implements r22 {
    public final /* synthetic */ ob8 a;

    public ka8(ob8 ob8Var) {
        this.a = ob8Var;
    }

    @Override // r22
    public final void b0() {
        this.a.V1.V();
    }

    @Override // r22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        ob8 ob8Var = this.a;
        TL_stories.StoryItem storyItem = ob8Var.I1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = ob8Var.getAccountInstance();
        Editable editable2 = editable != null ? editable : null;
        long j3 = ob8Var.v1;
        vq3 vq3Var = dda.J;
        new Thread(new zaa(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
        ob8Var.c0(j2 <= 0);
    }

    @Override // r22
    public final void n(p1 p1Var) {
        es7.f(this.a.w2).d(p1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // r22
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        k5 accountInstance;
        boolean z5;
        String str;
        ob8 ob8Var = this.a;
        if (!ob8Var.D0.n0 || (storyItem = ob8Var.I1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        if (i != 8 && i != 7 && (i != 4 || ob8Var.C2.p1.getSelectedPhotos().isEmpty())) {
            e51 e51Var = ob8Var.C2;
            if (e51Var != null) {
                e51Var.Y(i);
                return;
            }
            return;
        }
        boolean z6 = true;
        if (i != 8) {
            ob8Var.C2.W(true);
        }
        HashMap<Object, Object> selectedPhotos = ob8Var.C2.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = ob8Var.C2.p1.getSelectedPhotosOrder();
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
                    ms6 ms6Var = (ms6) selectedPhotos.get(selectedPhotosOrder.get(i7));
                    cda cdaVar = new cda();
                    boolean z7 = ms6Var.b;
                    if (z7 || (str = ms6Var.h) == null) {
                        String str2 = ms6Var.I;
                        if (str2 != null) {
                            cdaVar.c = str2;
                        }
                    } else {
                        cdaVar.c = str;
                    }
                    cdaVar.e = ms6Var.c;
                    cdaVar.f = ms6Var.g;
                    cdaVar.o = z7;
                    CharSequence charSequence = ms6Var.a;
                    cdaVar.d = charSequence != null ? charSequence.toString() : null;
                    cdaVar.i = ms6Var.n;
                    cdaVar.j = ms6Var.r;
                    cdaVar.h = ms6Var.x;
                    cdaVar.k = ms6Var.s;
                    cdaVar.r = ms6Var.L;
                    cdaVar.t = dda.h(ms6Var.a);
                    cdaVar.u = ms6Var.M;
                    arrayList.add(cdaVar);
                    ms6Var.e();
                }
            }
            boolean z8 = i4 == 0 ? ((cda) arrayList.get(r6)).t : r6;
            HashMap<Object, Object> hashMap = selectedPhotos;
            accountInstance = ob8Var.getAccountInstance();
            ArrayList<Object> arrayList2 = selectedPhotosOrder;
            boolean z9 = r6;
            long j3 = ob8Var.v1;
            if (i == 4 || z4) {
                z5 = z9;
                z9 = true;
            } else {
                z5 = z9;
            }
            dda.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z8, null, null, 0L, false, 0L, ob8Var.V1.getSendMonoForumPeerId(), ob8Var.V1.getSendMessageSuggestionParams(), null, false);
            i4++;
            z6 = true;
            selectedPhotos = hashMap;
            selectedPhotosOrder = arrayList2;
            r6 = z5;
        }
        boolean z10 = z6;
        boolean z11 = r6;
        ob8Var.V1.setFieldText("");
        ob8Var.c0(j2 <= 0 ? z10 : z11);
    }

    @Override // r22
    public final boolean x() {
        return this.a.I0();
    }

    @Override // r22
    public final boolean z0() {
        return false;
    }

    @Override // r22
    public final void R() {
    }

    @Override // r22
    public final void e0(Object obj) {
    }

    @Override // r22
    public final void p0(TLRPC.User user) {
    }
}
