// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class l15 extends pk9 {
    public final /* synthetic */ ViewTreeObserver d0;
    public final /* synthetic */ d15 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l15(long j, String str, long j2, nvb nvbVar, ViewTreeObserver viewTreeObserver, d15 d15Var) {
        super(j, str, j2, nvbVar);
        this.d0 = viewTreeObserver;
        this.e0 = d15Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        this.d0.removeOnPreDrawListener(this.e0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        this.d0.addOnPreDrawListener(this.e0);
    }
}
