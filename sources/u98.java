// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class u98 implements f42 {
    public final /* synthetic */ xa8 a;

    public u98(xa8 xa8Var) {
        this.a = xa8Var;
    }

    @Override // f42
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        k5 accountInstance;
        xa8 xa8Var = this.a;
        TL_stories.StoryItem storyItem = xa8Var.E1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = xa8Var.getAccountInstance();
        nca.U(i, xa8Var.r1, 0L, j2, 0L, accountInstance, null, null, null, null, null, null, null, null, str, null, arrayList, arrayList, null, null, null, null, storyItem, z, false);
        xa8Var.a0(j2 <= 0);
    }

    @Override // f42
    public final void z() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("*/*");
            e eVar = this.a.z0.f;
            if (eVar.getParentActivity() == null) {
                return;
            }
            eVar.getParentActivity().startActivityForResult(intent, 21);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // f42
    public final void S() {
    }

    @Override // f42
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
    }
}
