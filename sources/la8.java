// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class la8 implements t42 {
    public final /* synthetic */ ob8 a;

    public la8(ob8 ob8Var) {
        this.a = ob8Var;
    }

    @Override // t42
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        k5 accountInstance;
        ob8 ob8Var = this.a;
        TL_stories.StoryItem storyItem = ob8Var.I1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = ob8Var.getAccountInstance();
        dda.U(i, ob8Var.v1, 0L, j2, 0L, accountInstance, null, null, null, null, null, null, null, null, str, null, arrayList, arrayList, null, null, null, null, storyItem, z, false);
        ob8Var.c0(j2 <= 0);
    }

    @Override // t42
    public final void z() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("*/*");
            e eVar = this.a.D0.f;
            if (eVar.getParentActivity() == null) {
                return;
            }
            eVar.getParentActivity().startActivityForResult(intent, 21);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // t42
    public final void T() {
    }

    @Override // t42
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
    }
}
