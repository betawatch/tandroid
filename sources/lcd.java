// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class lcd extends zcd {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lcd(mcd mcdVar, mcd mcdVar2) {
        super(mcdVar2);
        this.c = mcdVar;
    }

    @Override // zcd
    public final void a() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((mcd) obj).F0(1);
                break;
            default:
                ((dh0) obj).a(new ru2(16, null, null));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lcd(pcd pcdVar, ycd ycdVar, dh0 dh0Var) {
        super(ycdVar);
        this.c = dh0Var;
    }
}
