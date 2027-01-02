// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class v1b extends i13 {
    public final /* synthetic */ StickersActivity b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1b(StickersActivity stickersActivity) {
        super((byte) 8);
        this.b = stickersActivity;
    }

    @Override // i13
    public final void j(vzc vzcVar, boolean z) {
        int i;
        StickersActivity stickersActivity = this.b;
        i = ((e) stickersActivity).currentAccount;
        ut6.e0(i).j2(stickersActivity.getParentActivity(), vzcVar, 2, this.b, false, false);
    }

    @Override // i13
    public final void k(vzc vzcVar) {
        int i;
        StickersActivity stickersActivity = this.b;
        i = ((e) stickersActivity).currentAccount;
        ut6.e0(i).j2(stickersActivity.getParentActivity(), vzcVar, 0, this.b, false, false);
    }
}
