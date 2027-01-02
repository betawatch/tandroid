// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ku0 {
    public final int a;
    public final long b;
    public int c;
    public boolean d;
    public final ArrayList e = new ArrayList();
    public long f;
    public boolean g;
    public boolean h;
    public int i;

    public ku0(int i, long j) {
        this.g = false;
        this.h = false;
        this.a = i;
        this.b = j;
        if (System.currentTimeMillis() - this.f > 900000) {
            this.c = 0;
            this.h = false;
            this.d = false;
            if (this.i != 0) {
                ConnectionsManager.getInstance(i).cancelRequest(this.i, true);
                this.i = 0;
            }
            this.g = false;
            a();
        }
    }

    public final void a() {
        if (this.g || this.h || this.d) {
            return;
        }
        this.f = System.currentTimeMillis();
        this.g = true;
        she sheVar = new she();
        int i = this.a;
        sheVar.peer = rd7.w1(i).n1(this.b);
        sheVar.limit = 20;
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            opb opbVar = (opb) b50.g(1, arrayList);
            sheVar.flags |= 4;
            sheVar.offset_date = opbVar.date;
            sheVar.offset_link = opbVar.url;
        }
        this.i = ConnectionsManager.getInstance(i).sendRequest(sheVar, new jg(this, (byte) 6));
    }
}
