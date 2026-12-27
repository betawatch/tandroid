// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class iie extends ImageReceiver {
    public final /* synthetic */ jie Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iie(jie jieVar) {
        super(null);
        this.Q1 = jieVar;
    }

    @Override // org.telegram.messenger.ImageReceiver, xn
    public final void invalidate() {
        this.Q1.invalidate();
    }
}
