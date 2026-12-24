// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class uf8 implements r42 {
    public final /* synthetic */ vg8 a;

    public uf8(vg8 vg8Var) {
        this.a = vg8Var;
    }

    @Override // r42
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("*/*");
            e eVar = this.a.k0.f;
            if (eVar.getParentActivity() == null) {
                return;
            }
            eVar.getParentActivity().startActivityForResult(intent, 21);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // r42
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        k5 accountInstance;
        vg8 vg8Var = this.a;
        TL_stories.StoryItem storyItem = vg8Var.p1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        accountInstance = vg8Var.getAccountInstance();
        pia.U(i, vg8Var.c1, 0L, j2, 0L, accountInstance, null, null, null, null, null, null, null, null, str, null, arrayList, arrayList, null, null, null, null, storyItem, z, false);
        vg8Var.U(j2 <= 0);
    }

    @Override // r42
    public final void S() {
    }

    @Override // r42
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
    }
}
