// default package

import android.text.StaticLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class dc2 {
    public StaticLayout A;
    public cm B;
    public int C;
    public int D;
    public final /* synthetic */ ec2 E;
    public int a;
    public int b;
    public int c;
    public int d;
    public float e;
    public int f;
    public float g;
    public float h;
    public boolean i;
    public int j;
    public boolean k;
    public boolean l;
    public float m;
    public float n;
    public boolean o;
    public StaticLayout p;
    public enb q;
    public cm r;
    public TLRPC.PollAnswer s;
    public TLRPC.TodoItem t;
    public boolean u;
    public int v;
    public hf0 w;
    public mj8 x;
    public rb0 y;
    public ImageReceiver z;

    public dc2(ec2 ec2Var) {
        this.E = ec2Var;
    }

    public final void a() {
        ImageReceiver imageReceiver = this.z;
        if (imageReceiver != null) {
            imageReceiver.I();
        }
        mj8 mj8Var = this.x;
        if (mj8Var != null) {
            mj8Var.b.a();
            mj8Var.c.I();
            mj8Var.F.e();
        }
    }

    public final void b() {
        ImageReceiver imageReceiver = this.z;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
        mj8 mj8Var = this.x;
        if (mj8Var != null) {
            mj8Var.b.b();
            mj8Var.c.K();
            mj8Var.F.f();
        }
    }
}
