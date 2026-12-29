// default package

import android.text.StaticLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nd2 {
    public StaticLayout A;
    public jn B;
    public int C;
    public int D;
    public final /* synthetic */ pd2 E;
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
    public mie q;
    public jn r;
    public TLRPC.PollAnswer s;
    public gvc t;
    public boolean u;
    public int v;
    public qw9 w;
    public or8 x;
    public sd0 y;
    public ImageReceiver z;

    public nd2(pd2 pd2Var) {
        this.E = pd2Var;
    }

    public final void a() {
        ImageReceiver imageReceiver = this.z;
        if (imageReceiver != null) {
            imageReceiver.H();
        }
        or8 or8Var = this.x;
        if (or8Var != null) {
            or8Var.b.a();
            or8Var.c.H();
            or8Var.I.d();
        }
    }

    public final void b() {
        ImageReceiver imageReceiver = this.z;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
        or8 or8Var = this.x;
        if (or8Var != null) {
            or8Var.b.b();
            or8Var.c.J();
            or8Var.I.e();
        }
    }
}
