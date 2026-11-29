// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kq8 implements flc {
    public int a = 0;
    public byte b;
    public final /* synthetic */ mq8 c;

    public kq8(mq8 mq8Var) {
        this.c = mq8Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    @Override // flc
    public final void a(int i) {
        int i2 = this.a;
        mq8 mq8Var = this.c;
        ?? r2 = mq8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                mq8Var.n = (byte) 1;
            } else {
                mq8Var.n = (byte) 2;
            }
            mq8Var.b();
            return;
        }
        if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override // flc
    public final void b(float f, int i, int i2) {
        mq8 mq8Var = this.c;
        mq8Var.y = i;
        mq8Var.x = f;
        mq8Var.d();
    }

    @Override // flc
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            mq8 mq8Var = this.c;
            mq8Var.n = b;
            mq8Var.b();
        }
    }
}
