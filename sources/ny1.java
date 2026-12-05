// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ny1 implements uu3 {
    public boolean a = false;
    public final /* synthetic */ float b;
    public final /* synthetic */ ysa c;

    public ny1(float f, ysa ysaVar) {
        this.b = f;
        this.c = ysaVar;
    }

    @Override // uu3
    public final void a(axa axaVar, float f, float f2) {
        if (this.a || f < this.b) {
            return;
        }
        this.a = true;
        try {
            this.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
