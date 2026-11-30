// default package

import android.text.StaticLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ec2 {
    public StaticLayout A;
    public dm B;
    public int C;
    public int D;
    public final /* synthetic */ fc2 E;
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
    public mob q;
    public dm r;
    public TLRPC.PollAnswer s;
    public TLRPC.TodoItem t;
    public boolean u;
    public int v;
    public hf0 w;
    public vk8 x;
    public rb0 y;
    public ImageReceiver z;

    public ec2(fc2 fc2Var) {
        this.E = fc2Var;
    }

    public final void a() {
        ImageReceiver imageReceiver = this.z;
        if (imageReceiver != null) {
            imageReceiver.I();
        }
        vk8 vk8Var = this.x;
        if (vk8Var != null) {
            vk8Var.b.a();
            vk8Var.c.I();
            vk8Var.F.e();
        }
    }

    public final void b() {
        ImageReceiver imageReceiver = this.z;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
        vk8 vk8Var = this.x;
        if (vk8Var != null) {
            vk8Var.b.b();
            vk8Var.c.K();
            vk8Var.F.f();
        }
    }
}
