// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class i64 extends zw1 {
    @Override // zw1, org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ot1 ot1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || (ot1Var = this.d0) == null) {
            return;
        }
        ot1Var.j2();
        this.d0.postDelayed(new b24(this, (byte) 5), 100L);
    }
}
