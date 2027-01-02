// default package

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class h7b {
    public final int a;
    public final ArrayList b;
    public final ArrayList c;
    public final HashMap d;
    public final ArrayList e;
    public final ArrayList f;

    public h7b(int i, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        this.b = arrayList2;
        this.c = new ArrayList();
        this.d = new HashMap();
        this.e = new ArrayList();
        this.f = new ArrayList();
        int i2 = 0;
        if (a(arrayList, ipc.class) != null) {
            this.a = 4;
            arrayList2.add(new k3c());
            tpc tpcVar = (tpc) a(arrayList, tpc.class);
            if (tpcVar != null) {
                r3c r3cVar = new r3c();
                rd7 w1 = rd7.w1(i);
                while (i2 < tpcVar.users.size()) {
                    Long l = tpcVar.users.get(i2);
                    l.getClass();
                    g6c u1 = w1.u1(w1.b2(l));
                    if (!(u1 instanceof i6c)) {
                        r3cVar.users.add(u1);
                        this.c.add(l);
                        this.e.add(u1);
                    }
                    i2++;
                }
                this.b.add(r3cVar);
                return;
            }
            return;
        }
        if (a(arrayList, lpc.class) != null) {
            this.a = 1;
            arrayList2.add(new n3c());
            return;
        }
        opc opcVar = (opc) a(arrayList, opc.class);
        if (opcVar != null) {
            this.a = 3;
            p3c p3cVar = new p3c();
            rd7 w12 = rd7.w1(i);
            while (i2 < opcVar.users.size()) {
                Long l2 = opcVar.users.get(i2);
                l2.getClass();
                g6c u12 = w12.u1(w12.b2(l2));
                if (!(u12 instanceof i6c)) {
                    p3cVar.users.add(u12);
                    this.c.add(l2);
                    this.e.add(u12);
                }
                i2++;
            }
            this.b.add(p3cVar);
            return;
        }
        if (a(arrayList, mpc.class) == null) {
            this.a = 4;
            return;
        }
        this.a = 2;
        arrayList2.add(new o3c());
        tpc tpcVar2 = (tpc) a(arrayList, tpc.class);
        if (tpcVar2 != null) {
            r3c r3cVar2 = new r3c();
            rd7 w13 = rd7.w1(i);
            while (i2 < tpcVar2.users.size()) {
                Long l3 = tpcVar2.users.get(i2);
                l3.getClass();
                g6c u13 = w13.u1(w13.b2(l3));
                if (!(u13 instanceof i6c)) {
                    r3cVar2.users.add(u13);
                    this.c.add(l3);
                    this.e.add(u13);
                }
                i2++;
            }
            this.b.add(r3cVar2);
        }
    }

    public static hpc a(ArrayList arrayList, Class cls) {
        for (int i = 0; i < arrayList.size(); i++) {
            hpc hpcVar = (hpc) arrayList.get(i);
            if (cls.isInstance(hpcVar)) {
                return hpcVar;
            }
        }
        return null;
    }

    public final boolean b(w8d w8dVar) {
        if (w8dVar == null) {
            return false;
        }
        ArrayList arrayList = this.c;
        int i = this.a;
        if (i == 4) {
            return !arrayList.contains(Long.valueOf(w8dVar.id));
        }
        if (i == 2) {
            return !arrayList.contains(Long.valueOf(w8dVar.id)) && w8dVar.contact;
        }
        if (i == 1) {
            return w8dVar.close_friend;
        }
        if (i == 3) {
            if (arrayList.contains(Long.valueOf(w8dVar.id))) {
                return true;
            }
            Iterator it = this.d.values().iterator();
            while (it.hasNext()) {
                if (((ArrayList) it.next()).contains(Long.valueOf(w8dVar.id))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String toString() {
        int size;
        ArrayList arrayList = this.f;
        if (!arrayList.isEmpty()) {
            return md6.G(arrayList.size(), "StoryPrivacyRecipients", new Object[0]);
        }
        ArrayList arrayList2 = this.b;
        if (arrayList2.isEmpty()) {
            return md6.M0(2131743894, null);
        }
        j3c j3cVar = (j3c) arrayList2.get(0);
        int i = this.a;
        if (i == 4) {
            j3c j3cVar2 = arrayList2.size() >= 2 ? (j3c) arrayList2.get(1) : null;
            return (!(j3cVar2 instanceof r3c) || (size = ((r3c) j3cVar2).users.size()) <= 0) ? md6.M0(2131743906, null) : md6.G(size, "StoryPrivacyEveryoneExclude", new Object[0]);
        }
        if (i == 1) {
            return md6.M0(2131743913, null);
        }
        if (i == 3 && (j3cVar instanceof p3c)) {
            return md6.G(((p3c) j3cVar).users.size(), "StoryPrivacyContacts", new Object[0]);
        }
        if (i == 2) {
            j3c j3cVar3 = arrayList2.size() >= 2 ? (j3c) arrayList2.get(1) : null;
            if (!(j3cVar3 instanceof r3c)) {
                return md6.M0(2131743921, null);
            }
            int size2 = ((r3c) j3cVar3).users.size();
            return size2 > 0 ? md6.G(size2, "StoryPrivacyContactsExclude", new Object[0]) : md6.M0(2131743921, null);
        }
        if (i != 0) {
            return md6.M0(2131743894, null);
        }
        if (!(j3cVar instanceof p3c)) {
            return md6.M0(2131743894, null);
        }
        int size3 = ((p3c) j3cVar).users.size();
        return size3 <= 0 ? md6.M0(2131743894, null) : md6.G(size3, "StoryPrivacyContacts", new Object[0]);
    }

    public h7b() {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.c = new ArrayList();
        this.d = new HashMap();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.a = 4;
        arrayList.add(new k3c());
    }

    public h7b(int i, int i2, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        this.b = arrayList2;
        this.c = new ArrayList();
        this.d = new HashMap();
        this.e = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        this.f = arrayList3;
        this.a = i;
        int i3 = 0;
        if (i == 4) {
            arrayList2.add(new k3c());
            if (i2 < 0 || arrayList == null || arrayList.isEmpty()) {
                return;
            }
            r3c r3cVar = new r3c();
            while (i3 < arrayList.size()) {
                Long l = (Long) arrayList.get(i3);
                l.longValue();
                this.c.add(l);
                rd7 w1 = rd7.w1(i2);
                g6c u1 = w1.u1(w1.b2(l));
                if (!(u1 instanceof i6c)) {
                    r3cVar.users.add(u1);
                    this.e.add(u1);
                }
                i3++;
            }
            this.b.add(r3cVar);
            return;
        }
        if (i == 1) {
            arrayList2.add(new n3c());
            return;
        }
        if (i == 2) {
            arrayList2.add(new o3c());
            if (i2 < 0 || arrayList == null || arrayList.isEmpty()) {
                return;
            }
            r3c r3cVar2 = new r3c();
            while (i3 < arrayList.size()) {
                Long l2 = (Long) arrayList.get(i3);
                l2.longValue();
                this.c.add(l2);
                rd7 w12 = rd7.w1(i2);
                g6c u12 = w12.u1(w12.b2(l2));
                if (!(u12 instanceof i6c)) {
                    r3cVar2.users.add(u12);
                    this.e.add(u12);
                }
                i3++;
            }
            this.b.add(r3cVar2);
            return;
        }
        if (i != 3) {
            if (i != 5 || arrayList == null) {
                return;
            }
            arrayList3.addAll(arrayList);
            return;
        }
        p3c p3cVar = new p3c();
        if (i2 >= 0 && arrayList != null && !arrayList.isEmpty()) {
            while (i3 < arrayList.size()) {
                Long l3 = (Long) arrayList.get(i3);
                l3.longValue();
                this.c.add(l3);
                rd7 w13 = rd7.w1(i2);
                g6c u13 = w13.u1(w13.b2(l3));
                if (!(u13 instanceof i6c)) {
                    p3cVar.users.add(u13);
                    this.e.add(u13);
                }
                i3++;
            }
        }
        this.b.add(p3cVar);
    }

    public h7b(int i, ArrayList arrayList, int i2) {
        ArrayList arrayList2 = new ArrayList();
        this.b = arrayList2;
        this.c = new ArrayList();
        this.d = new HashMap();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.a = i;
        int i3 = 0;
        if (i == 4) {
            arrayList2.add(new k3c());
            if (arrayList.isEmpty()) {
                return;
            }
            r3c r3cVar = new r3c();
            while (i3 < arrayList.size()) {
                g6c g6cVar = (g6c) arrayList.get(i3);
                if (g6cVar != null) {
                    r3cVar.users.add(g6cVar);
                    this.c.add(Long.valueOf(g6cVar.user_id));
                    this.e.add(g6cVar);
                }
                i3++;
            }
            this.b.add(r3cVar);
            return;
        }
        if (i == 1) {
            arrayList2.add(new n3c());
            return;
        }
        if (i == 2) {
            arrayList2.add(new o3c());
            if (arrayList.isEmpty()) {
                return;
            }
            r3c r3cVar2 = new r3c();
            while (i3 < arrayList.size()) {
                g6c g6cVar2 = (g6c) arrayList.get(i3);
                if (g6cVar2 != null) {
                    r3cVar2.users.add(g6cVar2);
                    this.c.add(Long.valueOf(g6cVar2.user_id));
                    this.e.add(g6cVar2);
                }
                i3++;
            }
            this.b.add(r3cVar2);
            return;
        }
        if (i != 3) {
            if (i == 5) {
                while (i3 < arrayList.size()) {
                    g6c g6cVar3 = (g6c) arrayList.get(i3);
                    if (g6cVar3 != null) {
                        this.f.add(Long.valueOf(g6cVar3.user_id));
                    }
                    i3++;
                }
                return;
            }
            return;
        }
        p3c p3cVar = new p3c();
        if (!arrayList.isEmpty()) {
            while (i3 < arrayList.size()) {
                g6c g6cVar4 = (g6c) arrayList.get(i3);
                if (g6cVar4 != null) {
                    p3cVar.users.add(g6cVar4);
                    this.c.add(Long.valueOf(g6cVar4.user_id));
                    this.e.add(g6cVar4);
                }
                i3++;
            }
        }
        this.b.add(p3cVar);
    }
}
