// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class im8 implements w62 {
    public final /* synthetic */ jn8 a;

    public im8(jn8 jn8Var) {
        this.a = jn8Var;
    }

    @Override // w62
    public final void E() {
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
            tk4.g(e, true);
        }
    }

    @Override // w62
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        k5 accountInstance;
        jn8 jn8Var = this.a;
        TL_stories.StoryItem storyItem = jn8Var.s1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = jn8Var.getAccountInstance();
        eqa.U(i, jn8Var.f1, 0L, j2, 0L, accountInstance, null, null, null, null, null, null, null, null, str, null, arrayList, arrayList, null, null, null, null, storyItem, z, false);
        jn8Var.U(j2 <= 0);
    }

    @Override // w62
    public final void Y() {
    }

    @Override // w62
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
    }
}
