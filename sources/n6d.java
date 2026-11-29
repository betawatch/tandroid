// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n6d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n6d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                nba nbaVar = (nba) obj;
                ((wu9) nbaVar.d).f(new o6d(nbaVar));
                break;
            default:
                tz tzVar = (tz) obj;
                tzVar.c2.setTranslationX(tzVar.b2.getAnimatedWidth() + hm.L(28.0f));
                break;
        }
    }
}
