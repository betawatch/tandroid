// default package

import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mu8 {
    public final int a;
    public boolean b;
    public boolean c;
    public int e;
    public long f;
    public int g;
    public final ArrayList d = new ArrayList();
    public final ArrayList h = new ArrayList();

    public mu8(int i) {
        this.a = i;
    }

    public final void a() {
        int i = 0;
        this.b = false;
        this.c = true;
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        arrayList.clear();
    }

    public final void b(x8d x8dVar) {
        ArrayList arrayList = this.d;
        if (x8dVar == null || (x8dVar.flags2 & 64) == 0) {
            this.e++;
            this.c = true;
            arrayList.clear();
            a();
            return;
        }
        long j = x8dVar.personal_channel_id;
        int i = x8dVar.personal_channel_message;
        if (this.c || this.b) {
            if (this.f == j && this.g == i) {
                return;
            }
            this.c = false;
            arrayList.clear();
        }
        int i2 = this.e + 1;
        this.e = i2;
        this.b = true;
        this.f = j;
        this.g = i;
        int i3 = this.a;
        long e = yhf.h(i3).e();
        hg7 c0 = hg7.c0(i3);
        c0.a.b(new ua7(this, i, c0, j, e, i2));
    }

    public final /* synthetic */ void c(TLObject tLObject, hg7 hg7Var, long j, int i, ArrayList arrayList) {
        if (!(tLObject instanceof und)) {
            if (i != this.e) {
                return;
            }
            a();
            return;
        }
        und undVar = (und) tLObject;
        int i2 = this.a;
        rd7.w1(i2).o4(undVar.users, false);
        rd7.w1(i2).h4(undVar.chats, false);
        hg7Var.s1(undVar.users, undVar.chats, true, true);
        hg7Var.n1(3, 0, 0, -j, 0L, undVar, false);
        if (i != this.e || undVar.messages.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = this.d;
        arrayList2.clear();
        Collections.sort(arrayList, Comparator$-CC.comparingInt(new vn((byte) 10)));
        a9c a9cVar = (a9c) b50.g(1, undVar.messages);
        long j2 = a9cVar.grouped_id;
        if (j2 != 0) {
            ArrayList<a9c> arrayList3 = undVar.messages;
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                a9c a9cVar2 = arrayList3.get(i3);
                i3++;
                a9c a9cVar3 = a9cVar2;
                if (a9cVar3.grouped_id == j2) {
                    arrayList2.add(new n57(i2, a9cVar3, false, true));
                }
            }
        } else {
            arrayList2.add(new n57(i2, a9cVar, false, true));
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        a();
    }

    public final /* synthetic */ void d(int i, int i2, long j, hg7 hg7Var, ArrayList arrayList) {
        if (i != this.e) {
            return;
        }
        boolean isEmpty = arrayList.isEmpty();
        int i3 = this.a;
        if (!isEmpty) {
            ArrayList arrayList2 = this.d;
            arrayList2.clear();
            Collections.sort(arrayList, Comparator$-CC.comparingInt(new vn((byte) 9)));
            a9c a9cVar = (a9c) arrayList.get(arrayList.size() - 1);
            long j2 = a9cVar.grouped_id;
            if (j2 != 0) {
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    a9c a9cVar2 = (a9c) obj;
                    if (a9cVar2.grouped_id == j2) {
                        arrayList2.add(new n57(i3, a9cVar2, false, true));
                    }
                }
            } else {
                arrayList2.add(new n57(i3, a9cVar, false, true));
            }
            if (!arrayList2.isEmpty()) {
                a();
                return;
            }
        }
        z2e z2eVar = new z2e();
        z2eVar.channel = rd7.w1(i3).j1(j);
        for (int i5 = 10; i5 >= 0; i5--) {
            int i6 = i2 - i5;
            if (i6 >= 0) {
                z2eVar.id.add(rd7.l1(i6));
            }
        }
        ConnectionsManager.getInstance(i3).sendRequest(z2eVar, new ia7(this, hg7Var, j, i, arrayList));
    }
}
