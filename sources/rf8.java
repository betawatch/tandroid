// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rf8 implements q22 {
    public final /* synthetic */ tg8 a;

    public rf8(tg8 tg8Var) {
        this.a = tg8Var;
    }

    @Override // q22
    public final void B0() {
        this.a.F1.X();
    }

    @Override // q22
    public final boolean L1() {
        return false;
    }

    @Override // q22
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        j5 accountInstance;
        tg8 tg8Var = this.a;
        TL_stories.StoryItem storyItem = tg8Var.s1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = tg8Var.getAccountInstance();
        Editable editable2 = editable != null ? editable : null;
        long j3 = tg8Var.f1;
        js3 js3Var = oha.M;
        new Thread(new lfa(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
        tg8Var.U(j2 <= 0);
    }

    @Override // q22
    public final boolean Z() {
        return this.a.A0();
    }

    @Override // q22
    public final void k(o1 o1Var) {
        ex7.f(this.a.g2).d(o1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // q22
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        j5 accountInstance;
        boolean z5;
        String str;
        tg8 tg8Var = this.a;
        if (!tg8Var.n0.q0 || (storyItem = tg8Var.s1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        if (i != 8 && i != 7 && (i != 4 || tg8Var.m2.s1.getSelectedPhotos().isEmpty())) {
            x51 x51Var = tg8Var.m2;
            if (x51Var != null) {
                x51Var.Y(i);
                return;
            }
            return;
        }
        boolean z6 = true;
        if (i != 8) {
            tg8Var.m2.W(true);
        }
        HashMap<Object, Object> selectedPhotos = tg8Var.m2.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = tg8Var.m2.s1.getSelectedPhotosOrder();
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
                    bw6 bw6Var = (bw6) selectedPhotos.get(selectedPhotosOrder.get(i7));
                    nha nhaVar = new nha();
                    boolean z7 = bw6Var.b;
                    if (z7 || (str = bw6Var.h) == null) {
                        String str2 = bw6Var.I;
                        if (str2 != null) {
                            nhaVar.c = str2;
                        }
                    } else {
                        nhaVar.c = str;
                    }
                    nhaVar.e = bw6Var.c;
                    nhaVar.f = bw6Var.g;
                    nhaVar.o = z7;
                    CharSequence charSequence = bw6Var.a;
                    nhaVar.d = charSequence != null ? charSequence.toString() : null;
                    nhaVar.i = bw6Var.n;
                    nhaVar.j = bw6Var.r;
                    nhaVar.h = bw6Var.x;
                    nhaVar.k = bw6Var.s;
                    nhaVar.r = bw6Var.L;
                    nhaVar.t = oha.h(bw6Var.a);
                    nhaVar.u = bw6Var.M;
                    arrayList.add(nhaVar);
                    bw6Var.e();
                }
            }
            boolean z8 = i4 == 0 ? ((nha) arrayList.get(r6)).t : r6;
            HashMap<Object, Object> hashMap = selectedPhotos;
            accountInstance = tg8Var.getAccountInstance();
            ArrayList<Object> arrayList2 = selectedPhotosOrder;
            boolean z9 = r6;
            long j3 = tg8Var.f1;
            if (i == 4 || z4) {
                z5 = z9;
                z9 = true;
            } else {
                z5 = z9;
            }
            oha.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z8, null, null, 0L, false, 0L, tg8Var.F1.getSendMonoForumPeerId(), tg8Var.F1.getSendMessageSuggestionParams(), null, false);
            i4++;
            z6 = true;
            selectedPhotos = hashMap;
            selectedPhotosOrder = arrayList2;
            r6 = z5;
        }
        boolean z10 = z6;
        boolean z11 = r6;
        tg8Var.F1.setFieldText("");
        tg8Var.U(j2 <= 0 ? z10 : z11);
    }

    @Override // q22
    public final void o0() {
    }

    @Override // q22
    public final void K0(Object obj) {
    }

    @Override // q22
    public final void V(k2d k2dVar) {
    }
}
