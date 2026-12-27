// default package

import android.text.StaticLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tf2 {
    public StaticLayout A;
    public wn B;
    public int C;
    public int D;
    public final /* synthetic */ vf2 E;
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
    public vmd q;
    public wn r;
    public TLRPC.PollAnswer s;
    public i8c t;
    public boolean u;
    public int v;
    public f3a w;
    public gx8 x;
    public je0 y;
    public ImageReceiver z;

    public tf2(vf2 vf2Var) {
        this.E = vf2Var;
    }

    public final void a() {
        ImageReceiver imageReceiver = this.z;
        if (imageReceiver != null) {
            imageReceiver.H();
        }
        gx8 gx8Var = this.x;
        if (gx8Var != null) {
            gx8Var.b.a();
            gx8Var.c.H();
            gx8Var.I.d();
        }
    }

    public final void b() {
        ImageReceiver imageReceiver = this.z;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
        gx8 gx8Var = this.x;
        if (gx8Var != null) {
            gx8Var.b.b();
            gx8Var.c.J();
            gx8Var.I.e();
        }
    }
}
