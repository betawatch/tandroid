// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dl8 implements m42 {
    public final /* synthetic */ fm8 a;

    public dl8(fm8 fm8Var) {
        this.a = fm8Var;
    }

    @Override // m42
    public final boolean I() {
        return this.a.A0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // m42
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        TL_stories.StoryItem storyItem;
        k5 accountInstance;
        boolean z5;
        String str;
        fm8 fm8Var = this.a;
        if (!fm8Var.n0.q0 || (storyItem = fm8Var.s1.a) == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        if (i != 8 && i != 7 && (i != 4 || fm8Var.m2.s1.getSelectedPhotos().isEmpty())) {
            y61 y61Var = fm8Var.m2;
            if (y61Var != null) {
                y61Var.X(i);
                return;
            }
            return;
        }
        boolean z6 = true;
        if (i != 8) {
            fm8Var.m2.V(true);
        }
        HashMap<Object, Object> selectedPhotos = fm8Var.m2.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = fm8Var.m2.s1.getSelectedPhotosOrder();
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
                    f17 f17Var = (f17) selectedPhotos.get(selectedPhotosOrder.get(i7));
                    woa woaVar = new woa();
                    boolean z7 = f17Var.b;
                    if (z7 || (str = f17Var.h) == null) {
                        String str2 = f17Var.I;
                        if (str2 != null) {
                            woaVar.c = str2;
                        }
                    } else {
                        woaVar.c = str;
                    }
                    woaVar.e = f17Var.c;
                    woaVar.f = f17Var.g;
                    woaVar.o = z7;
                    CharSequence charSequence = f17Var.a;
                    woaVar.d = charSequence != null ? charSequence.toString() : null;
                    woaVar.i = f17Var.n;
                    woaVar.j = f17Var.r;
                    woaVar.h = f17Var.x;
                    woaVar.k = f17Var.s;
                    woaVar.r = f17Var.L;
                    woaVar.t = xoa.h(f17Var.a);
                    woaVar.u = f17Var.M;
                    arrayList.add(woaVar);
                    f17Var.e();
                }
            }
            boolean z8 = i4 == 0 ? ((woa) arrayList.get(r6)).t : r6;
            HashMap<Object, Object> hashMap = selectedPhotos;
            accountInstance = fm8Var.getAccountInstance();
            ArrayList<Object> arrayList2 = selectedPhotosOrder;
            boolean z9 = r6;
            long j3 = fm8Var.f1;
            if (i == 4 || z4) {
                z5 = z9;
                z9 = true;
            } else {
                z5 = z9;
            }
            xoa.W(accountInstance, arrayList, j3, null, null, storyItem, null, z9, z, null, null, z2, i2, i3, z8, null, null, 0L, false, 0L, fm8Var.F1.getSendMonoForumPeerId(), fm8Var.F1.getSendMessageSuggestionParams(), null, false);
            i4++;
            z6 = true;
            selectedPhotos = hashMap;
            selectedPhotosOrder = arrayList2;
            r6 = z5;
        }
        boolean z10 = z6;
        boolean z11 = r6;
        fm8Var.F1.setFieldText("");
        fm8Var.U(j2 <= 0 ? z10 : z11);
    }

    @Override // m42
    public final boolean J0() {
        return false;
    }

    @Override // m42
    public final void l0() {
        this.a.F1.W();
    }

    @Override // m42
    public final void s(o1 o1Var) {
        q28.f(this.a.g2).d(o1Var);
    }

    @Override // m42
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        k5 accountInstance;
        fm8 fm8Var = this.a;
        TL_stories.StoryItem storyItem = fm8Var.s1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = fm8Var.getAccountInstance();
        Editable editable2 = editable != null ? editable : null;
        long j3 = fm8Var.f1;
        iv3 iv3Var = xoa.M;
        new Thread(new uma(null, arrayList, j3, accountInstance, editable2, false, null, null, null, null, z, i, i2, storyItem, null, j, z2, j2, null)).start();
        fm8Var.U(j2 <= 0);
    }

    @Override // m42
    public final void N() {
    }

    @Override // m42
    public final void D0(TLRPC.User user) {
    }

    @Override // m42
    public final void y0(Object obj) {
    }
}
