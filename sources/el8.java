// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class el8 implements o62 {
    public final /* synthetic */ fm8 a;

    public el8(fm8 fm8Var) {
        this.a = fm8Var;
    }

    @Override // o62
    public final void D() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("*/*");
            e eVar = this.a.n0.f;
            if (eVar.getParentActivity() == null) {
                return;
            }
            eVar.getParentActivity().startActivityForResult(intent, 21);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // o62
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        k5 accountInstance;
        fm8 fm8Var = this.a;
        TL_stories.StoryItem storyItem = fm8Var.s1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = fm8Var.getAccountInstance();
        xoa.U(i, fm8Var.f1, 0L, j2, 0L, accountInstance, null, null, null, null, null, null, null, null, str, null, arrayList, arrayList, null, null, null, null, storyItem, z, false);
        fm8Var.U(j2 <= 0);
    }

    @Override // o62
    public final void Y() {
    }

    @Override // o62
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
    }
}
