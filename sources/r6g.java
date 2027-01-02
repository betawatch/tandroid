// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class r6g {
    public final int a;
    public boolean b;
    public boolean c;
    public String d;
    public float e;
    public boolean f;
    public boolean g;
    public xcd h;
    public boolean i;
    public hdd j;
    public int k;
    public tm1 l;
    public final ArrayList m = new ArrayList();

    public r6g(int i) {
        this.a = i;
    }

    public final void a() {
        tm1 tm1Var;
        if (this.c) {
            return;
        }
        this.c = true;
        if (!this.g) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k, true);
        }
        if (this.i || (tm1Var = this.l) == null) {
            return;
        }
        tm1Var.run();
    }

    public final xcd b() {
        xcd xcdVar;
        if (!yda.r0 && (xcdVar = this.h) != null) {
            return xcdVar;
        }
        hdd hddVar = this.j;
        if (hddVar != null) {
            return hddVar;
        }
        return null;
    }

    public final void c() {
        ArrayList arrayList = this.m;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
    }

    public final void d(ow0 ow0Var) {
        if (this.c) {
            return;
        }
        hdd hddVar = this.j;
        if (hddVar != null) {
            t6g.o(hddVar);
            this.j = null;
        }
        this.i = false;
        this.d = ow0Var.getUrl();
        this.e = ow0Var.getProgress();
        this.f = ow0Var.b;
        tm1 tm1Var = this.l;
        if (tm1Var != null) {
            tm1Var.run();
        }
        this.l = t6g.e(ow0Var, new q6g(this, (byte) 1));
    }
}
