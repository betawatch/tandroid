// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class kua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lua b;

    public /* synthetic */ kua(lua luaVar, byte b) {
        this.a = b;
        this.b = luaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lua luaVar = this.b;
        switch (b) {
            case 0:
                if (luaVar.x) {
                    luaVar.d();
                    break;
                }
                break;
            default:
                luaVar.invalidateSelf();
                break;
        }
    }
}
