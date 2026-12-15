// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ee8 implements v22 {
    public final /* synthetic */ hf8 a;

    public ee8(hf8 hf8Var) {
        this.a = hf8Var;
    }

    @Override // v22
    public final void A(p1 p1Var) {
        uv7.f(this.a.d2).d(p1Var);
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
        hf8 hf8Var = this.a;
        if (!hf8Var.k0.n0 || (storyItem = hf8Var.p1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        if (i != 8 && i != 7 && (i != 4 || hf8Var.j2.p1.getSelectedPhotos().isEmpty())) {
            o51 o51Var = hf8Var.j2;
            if (o51Var != null) {
                o51Var.Y(i);
                return;
            }
            return;
        }
        boolean z6 = true;
        if (i != 8) {
            hf8Var.j2.W(true);
        }
        HashMap<Object, Object> selectedPhotos = hf8Var.j2.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = hf8Var.j2.p1.getSelectedPhotosOrder();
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
                    wu6 wu6Var = (wu6) selectedPhotos.get(selectedPhotosOrder.get(i7));
                    sga sgaVar = new sga();
                    boolean z7 = wu6Var.b;
                    if (z7 || (str = wu6Var.h) == null) {
                        String str2 = wu6Var.I;
                        if (str2 != null) {
                            sgaVar.c = str2;
                        }
                    } else {
                        sgaVar.c = str;
                    }
                    sgaVar.e = wu6Var.c;
                    sgaVar.f = wu6Var.g;
                    sgaVar.o = z7;
                    CharSequence charSequence = wu6Var.a;
                    sgaVar.d = charSequence != null ? charSequence.toString() : null;
                    sgaVar.i = wu6Var.n;
                    sgaVar.j = wu6Var.r;
                    sgaVar.h = wu6Var.x;
                    sgaVar.k = wu6Var.s;
                    sgaVar.r = wu6Var.L;
                    sgaVar.t = tga.h(wu6Var.a);
                    sgaVar.u = wu6Var.M;
                    arrayList.add(sgaVar);
                    wu6Var.e();
                }
            }
            boolean z8 = i4 == 0 ? ((sga) arrayList.get(r6)).t : r6;
            HashMap<Object, Object> hashMap = selectedPhotos;
            accountInstance = hf8Var.getAccountInstance();
            ArrayList<Object> arrayList2 = selectedPhotosOrder;
            boolean z9 = r6;
            long j3 = hf8Var.c1;
            if (i == 4 || z4) {
                z5 = z9;
                z9 = true;
            } else {
                z5 = z9;
            }
            tga.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z8, null, null, 0L, false, 0L, hf8Var.C1.getSendMonoForumPeerId(), hf8Var.C1.getSendMessageSuggestionParams(), null, false);
            i4++;
            z6 = true;
            selectedPhotos = hashMap;
            selectedPhotosOrder = arrayList2;
            r6 = z5;
        }
        boolean z10 = z6;
        boolean z11 = r6;
        hf8Var.C1.setFieldText("");
        hf8Var.U(j2 <= 0 ? z10 : z11);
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
        hf8 hf8Var = this.a;
        TL_stories.StoryItem storyItem = hf8Var.p1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = hf8Var.getAccountInstance();
        Editable editable2 = editable != null ? editable : null;
        long j3 = hf8Var.c1;
        tr3 tr3Var = tga.J;
        new Thread(new pea(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
        hf8Var.U(j2 <= 0);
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
