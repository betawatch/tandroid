// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class k6a {
    public ArrayList A;
    public ArrayList B;
    public ArrayList C;
    public ArrayList D;
    public HashMap E;
    public long F;
    public int G;
    public boolean H;
    public boolean I;
    public boolean J;
    public Object K;
    public final /* synthetic */ u6a L;
    public final long a;
    public ArrayList b;
    public TLMethod c;
    public TLObject d;
    public byte e;
    public String f;
    public qnc g;
    public TLObject h;
    public qnc i;
    public qzb j;
    public boolean k;
    public String l;
    public n57 m;
    public eub n;
    public bmf o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean[] s;
    public c1c t;
    public ArrayList u;
    public ArrayList v;
    public ArrayList w;
    public ArrayList x;
    public ArrayList y;
    public ArrayList z;

    public k6a(u6a u6aVar, long j) {
        this.L = u6aVar;
        this.a = j;
    }

    public final void a(TLMethod tLMethod, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, k6a k6aVar, boolean z) {
        l6a l6aVar = new l6a();
        l6aVar.a = tLMethod;
        l6aVar.c = arrayList;
        l6aVar.e = arrayList2;
        l6aVar.g = k6aVar;
        l6aVar.f = arrayList3;
        l6aVar.i = z;
        ArrayList arrayList4 = this.b;
        if (arrayList4 == null) {
            arrayList4 = new ArrayList();
            this.b = arrayList4;
        }
        arrayList4.add(l6aVar);
    }

    public final void b(long j) {
        this.e = (byte) 4;
        this.F = j;
        this.x = new ArrayList();
        this.z = new ArrayList();
        this.A = new ArrayList();
        this.B = new ArrayList();
        this.y = new ArrayList();
        this.E = new HashMap();
        this.u = new ArrayList();
        this.v = new ArrayList();
        this.w = new ArrayList();
        this.C = new ArrayList();
        this.D = new ArrayList();
    }

    public final void c() {
        byte b = this.e;
        int i = jq7.L;
        u6a u6aVar = this.L;
        if (b == 4) {
            for (int i2 = 0; i2 < this.x.size(); i2++) {
                n57 n57Var = (n57) this.x.get(i2);
                u6aVar.getMessagesStorage().S0(n57Var.r1 ? 1 : 0, n57Var.k);
                a9c a9cVar = n57Var.k;
                a9cVar.send_state = 2;
                a9cVar.errorAllowedPriceStars = 0L;
                a9cVar.errorNewPriceStars = 0L;
                u6aVar.getNotificationCenter().k(i, Integer.valueOf(n57Var.j1()));
                u6aVar.c0(n57Var.j1());
                u6aVar.i0(n57Var.j1(), this.H);
            }
            u6aVar.a.remove("group_" + this.F);
        } else {
            hg7 messagesStorage = u6aVar.getMessagesStorage();
            n57 n57Var2 = this.m;
            messagesStorage.S0(n57Var2.r1 ? 1 : 0, n57Var2.k);
            a9c a9cVar2 = this.m.k;
            a9cVar2.send_state = 2;
            a9cVar2.errorAllowedPriceStars = 0L;
            a9cVar2.errorNewPriceStars = 0L;
            u6aVar.getNotificationCenter().k(i, Integer.valueOf(this.m.j1()));
            u6aVar.c0(this.m.j1());
            u6aVar.i0(this.m.j1(), this.H);
        }
        d();
    }

    public final void d() {
        ArrayList arrayList = this.b;
        if (arrayList != null) {
            byte b = this.e;
            if (b == 4 || b == 0) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    l6a l6aVar = (l6a) this.b.get(i);
                    TLMethod tLMethod = l6aVar.a;
                    boolean z = tLMethod instanceof TLRPC.TL_messages_sendEncryptedMultiMedia;
                    u6a u6aVar = this.L;
                    if (z) {
                        u6aVar.getSecretChatHelper().k((TLRPC.TL_messages_sendEncryptedMultiMedia) l6aVar.a, this);
                    } else if (tLMethod instanceof efe) {
                        u6aVar.O((efe) tLMethod, l6aVar.c, l6aVar.e, l6aVar.f, l6aVar.g, l6aVar.i);
                    } else {
                        if (tLMethod instanceof cfe) {
                            cfe cfeVar = (cfe) tLMethod;
                            if (cfeVar.media instanceof m1c) {
                                u6aVar.O(cfeVar, l6aVar.c, l6aVar.e, l6aVar.f, l6aVar.g, l6aVar.i);
                            } else {
                                cfe cfeVar2 = (cfe) tLMethod;
                                if (cfeVar2.media instanceof r1c) {
                                    u6aVar.O(cfeVar2, l6aVar.c, l6aVar.e, l6aVar.f, l6aVar.g, l6aVar.i);
                                }
                            }
                        }
                        u6aVar.M(tLMethod, l6aVar.b, l6aVar.d, l6aVar.g, l6aVar.h, null, l6aVar.i);
                    }
                }
                this.b = null;
            }
        }
    }
}
