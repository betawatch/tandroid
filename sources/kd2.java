// default package

import android.text.StaticLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class kd2 {
    public StaticLayout A;
    public km B;
    public int C;
    public int D;
    public final /* synthetic */ ld2 E;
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
    public nqb q;
    public km r;
    public TLRPC.PollAnswer s;
    public TLRPC.TodoItem t;
    public boolean u;
    public int v;
    public eg0 w;
    public qm8 x;
    public oc0 y;
    public ImageReceiver z;

    public kd2(ld2 ld2Var) {
        this.E = ld2Var;
    }

    public final void a() {
        ImageReceiver imageReceiver = this.z;
        if (imageReceiver != null) {
            imageReceiver.I();
        }
        qm8 qm8Var = this.x;
        if (qm8Var != null) {
            qm8Var.b.a();
            qm8Var.c.I();
            qm8Var.F.e();
        }
    }

    public final void b() {
        ImageReceiver imageReceiver = this.z;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
        qm8 qm8Var = this.x;
        if (qm8Var != null) {
            qm8Var.b.b();
            qm8Var.c.K();
            qm8Var.F.f();
        }
    }
}
