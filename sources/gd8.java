// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gd8 implements b52 {
    public final /* synthetic */ ie8 a;

    public gd8(ie8 ie8Var) {
        this.a = ie8Var;
    }

    @Override // b52
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("*/*");
            e eVar = this.a.j0.f;
            if (eVar.getParentActivity() == null) {
                return;
            }
            eVar.getParentActivity().startActivityForResult(intent, 21);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // b52
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        k5 accountInstance;
        ie8 ie8Var = this.a;
        TL_stories.StoryItem storyItem = ie8Var.o1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = ie8Var.getAccountInstance();
        qfa.U(i, ie8Var.b1, 0L, j2, 0L, accountInstance, null, null, null, null, null, null, null, null, str, null, arrayList, arrayList, null, null, null, null, storyItem, z, false);
        ie8Var.U(j2 <= 0);
    }

    @Override // b52
    public final void T() {
    }

    @Override // b52
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
    }
}
