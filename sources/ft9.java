// default package

import android.graphics.Point;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ft9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ft9(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        fcf fcfVar = (fcf) this.c;
        long j = this.b;
        bcf bcfVar = (bcf) this.d;
        synchronized (fcfVar) {
            ArrayList arrayList = (ArrayList) fcfVar.R.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(bcfVar);
                if (arrayList.isEmpty()) {
                    fcfVar.R.remove(Long.valueOf(j));
                }
            }
        }
        hge hgeVar = new hge();
        hgeVar.flags |= 1;
        hgeVar.peer = fcfVar.getMessagesController().n1(j);
        hgeVar.id = bcfVar.b;
        if (fcfVar.x.contains(Long.valueOf(j))) {
            hgeVar.ref = "news";
        }
        hgeVar.to_lang = fcf.J(bcfVar.d);
        int sendRequest = fcfVar.getConnectionsManager().sendRequest(hgeVar, new r97((Object) fcfVar, (Object) bcfVar, j, (byte) 20));
        synchronized (fcfVar) {
            bcfVar.f = sendRequest;
        }
    }

    private final void b() {
        fcf fcfVar = (fcf) this.c;
        long j = this.b;
        acf acfVar = (acf) this.d;
        synchronized (fcfVar) {
            ArrayList arrayList = (ArrayList) fcfVar.Q.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(acfVar);
                if (arrayList.isEmpty()) {
                    fcfVar.Q.remove(Long.valueOf(j));
                }
            }
        }
        ige igeVar = new ige();
        igeVar.flags |= 2;
        ArrayList arrayList2 = acfVar.c;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj;
            dcf dcfVar = (dcf) pair.first;
            dcf dcfVar2 = (dcf) pair.second;
            h1d h1dVar = dcfVar.a;
            if (h1dVar != null && (dcfVar2 == null || dcfVar2.a == null)) {
                igeVar.text.add(h1dVar);
            }
            if (dcfVar.b.size() != (dcfVar2 == null ? 0 : dcfVar2.b.size())) {
                ArrayList arrayList3 = dcfVar.b;
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    igeVar.text.add(((boc) obj2).text);
                }
            }
            h1d h1dVar2 = dcfVar.c;
            if (h1dVar2 != null && (dcfVar2 == null || dcfVar2.c == null)) {
                igeVar.text.add(h1dVar2);
            }
        }
        if (fcfVar.x.contains(Long.valueOf(j))) {
            igeVar.ref = "news";
        }
        igeVar.to_lang = fcf.J(acfVar.e);
        int sendRequest = fcfVar.getConnectionsManager().sendRequest(igeVar, new r97((Object) fcfVar, (Object) acfVar, j, (byte) 21));
        synchronized (fcfVar) {
            acfVar.h = sendRequest;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                ht9 ht9Var = (ht9) this.c;
                TLObject tLObject = (TLObject) this.d;
                long j = this.b;
                xj6 xj6Var = ht9Var.p;
                int i2 = ht9Var.a;
                if (tLObject instanceof und) {
                    und undVar = (und) tLObject;
                    int size = undVar.messages.size();
                    if (undVar instanceof ynd) {
                        size = ((ynd) undVar).count;
                    }
                    rd7.w1(i2).o4(undVar.users, false);
                    rd7.w1(i2).h4(undVar.chats, false);
                    hg7.c0(i2).s1(undVar.users, undVar.chats, true, true);
                    boolean z = size > 0;
                    if (size > 0) {
                        if (ht9Var.q(size, j, true)) {
                            ht9Var.k();
                        } else if (!undVar.messages.isEmpty()) {
                            gt9 a = gt9.a(i2, undVar.messages.get(0));
                            a.e = size;
                            a.i = true;
                            ht9Var.c.add(a);
                            ht9Var.k();
                        }
                    }
                    ArrayList arrayList = (ArrayList) xj6Var.f(j);
                    xj6Var.l(j);
                    if (arrayList != null) {
                        while (i < arrayList.size()) {
                            ((xjf) arrayList.get(i)).a(Boolean.valueOf(z));
                            i++;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ((yga) this.c).k1.presentFragment(ku1.qa(((n57) this.d).j1(), this.b));
                return;
            case 2:
                bta btaVar = (bta) this.c;
                o11 o11Var = (o11) this.d;
                long j2 = this.b;
                o11Var.c(false);
                btaVar.A2((int) j2, btaVar.getContext(), true);
                return;
            case 3:
                bta btaVar2 = (bta) this.c;
                long j3 = this.b;
                Runnable runnable = (Runnable) this.d;
                btaVar2.A2((int) j3, btaVar2.getContext(), true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                ny0[] ny0VarArr = (ny0[]) this.c;
                long j4 = this.b;
                yfb yfbVar = (yfb) this.d;
                ny0 ny0Var = ny0VarArr[0];
                if (ny0Var != null) {
                    ny0Var.dismiss();
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(ku1.qa(yfbVar.giveaway_msg_id, j4));
                    return;
                }
                return;
            case 5:
                ((l0b) this.c).L1((umd) this.d, this.b);
                return;
            case 6:
                o3b o3bVar = (o3b) this.c;
                long j5 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                int i3 = o3bVar.a;
                o3bVar.C.remove(Long.valueOf(j5));
                if (tLObject2 != null) {
                    mtd mtdVar = (mtd) tLObject2;
                    rd7.w1(i3).o4(mtdVar.users, false);
                    w8d b2 = rd7.w1(i3).b2(Long.valueOf(j5));
                    nmc nmcVar = mtdVar.stories;
                    o3bVar.i.k(pth.n(nmcVar.peer), nmcVar);
                    if (b2 != null && (o3bVar.N(b2) || b2.self)) {
                        o3bVar.f(nmcVar);
                        z3b z3bVar = o3bVar.k;
                        z3bVar.b.a.b(new y3b(z3bVar, nmcVar, b));
                    }
                    StringBuilder o = qm8.o(j5, "StoriesController processAllStoriesResponse dialogId=", " overwrite stories ");
                    o.append(mtdVar.stories.stories.size());
                    xc4.b(o.toString());
                    jq7.f(i3).k(jq7.E5, new Object[0]);
                    return;
                }
                return;
            case 7:
                n3b n3bVar = (n3b) this.c;
                long j6 = this.b;
                i0d i0dVar = (i0d) this.d;
                o3b o3bVar2 = n3bVar.Q;
                rr3 rr3Var = o3bVar2.w;
                n3bVar.d = true;
                s5b s5bVar = n3bVar.c;
                if (s5bVar.w) {
                    rr3Var.b(s5bVar);
                }
                s5bVar.w = false;
                s5bVar.x = null;
                if (!s5bVar.b0) {
                    ArrayList arrayList2 = rr3Var.b;
                    if (!s5bVar.u && kdi.a(i0dVar) != null) {
                        ArrayList arrayList3 = new ArrayList();
                        int size2 = arrayList2.size();
                        int i4 = 0;
                        while (i4 < size2) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            s5b s5bVar2 = (s5b) obj;
                            if (s5bVar2.g && s5bVar2.f == i0dVar.id) {
                                arrayList3.add(s5bVar2);
                            }
                        }
                        rr3Var.c(arrayList3);
                        rr3Var.e(s5bVar);
                        s5bVar.b = Utilities.b.nextLong();
                        qr3 qr3Var = new qr3(s5bVar);
                        s5bVar.g = true;
                        qr3Var.G = true;
                        s5bVar.e = j6;
                        qr3Var.I = j6;
                        int i5 = i0dVar.id;
                        s5bVar.f = i5;
                        qr3Var.H = i5;
                        long j7 = i0dVar.expire_date * 1000;
                        s5bVar.J = j7;
                        qr3Var.L = j7;
                        if (kdi.a(i0dVar).document != null) {
                            long j8 = kdi.a(i0dVar).document.id;
                            s5bVar.H = j8;
                            qr3Var.J = j8;
                        } else if (kdi.a(i0dVar).photo != null) {
                            long j9 = kdi.a(i0dVar).photo.id;
                            s5bVar.I = j9;
                            qr3Var.K = j9;
                        }
                        arrayList2.remove(s5bVar);
                        arrayList2.add(0, s5bVar);
                        rr3Var.a(qr3Var);
                    }
                }
                if (n3bVar.b) {
                    return;
                }
                o3bVar2.R = false;
                o3bVar2.S = null;
                return;
            case 8:
                ((z3b) this.c).l(this.b, (i0d) this.d);
                return;
            case 9:
                z3b z3bVar2 = (z3b) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                long j10 = this.b;
                hg7 hg7Var = z3bVar2.b;
                SQLiteDatabase sQLiteDatabase = hg7Var.b;
                try {
                    String join = TextUtils.join(", ", arrayList4);
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j10 + " AND story_id IN (" + join + ")").stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    hg7Var.p(th, true);
                    return;
                }
            case 10:
                pe peVar = (pe) this.c;
                View view = (View) this.d;
                long j11 = this.b;
                view.invalidate();
                rd7.w1(peVar.b).S1().g0(j11, false);
                return;
            case 11:
                ((e7b) this.c).e(this.b, ((nlb) this.d).participants);
                return;
            case 12:
                t5f t5fVar = (t5f) this.c;
                long j12 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                t5fVar.n.delete(j12);
                if (tLObject3 instanceof gnd) {
                    ArrayList<Long> arrayList5 = ((gnd) tLObject3).top_icons;
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList<>();
                    }
                    t5fVar.f.k(j12, arrayList5);
                    t5fVar.h.put(j12, System.currentTimeMillis());
                    t5fVar.getNotificationCenter().k(jq7.z5, Long.valueOf(j12), Boolean.FALSE);
                    return;
                }
                return;
            case 13:
                t5f t5fVar2 = (t5f) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                long j13 = this.b;
                xj6 xj6Var2 = t5fVar2.e;
                ArrayList arrayList7 = null;
                boolean z2 = false;
                while (i < arrayList6.size()) {
                    xvb xvbVar = (xvb) arrayList6.get(i);
                    xj6 xj6Var3 = (xj6) t5fVar2.b.f(j13);
                    if (xj6Var3 != null) {
                        xvb xvbVar2 = (xvb) xj6Var3.f(xvbVar.id);
                        if (xvbVar2 != null && xvbVar.top_message != -1 && xvbVar.topMessage != null) {
                            xj6Var2.l(t5f.q(xvbVar2.top_message, j13));
                            a9c a9cVar = xvbVar.topMessage;
                            int i6 = a9cVar.id;
                            xvbVar2.top_message = i6;
                            xvbVar2.topMessage = a9cVar;
                            xvbVar2.groupedMessages = xvbVar.groupedMessages;
                            xj6Var2.k(t5f.q(i6, j13), xvbVar2);
                            z2 = true;
                        } else if (xvbVar.top_message == -1 || xvbVar.topMessage == null) {
                            if (arrayList7 == null) {
                                arrayList7 = new ArrayList();
                            }
                            arrayList7.add(xvbVar);
                        }
                    }
                    i++;
                }
                if (z2) {
                    t5fVar2.z(j13, true);
                }
                if (arrayList7 != null) {
                    t5fVar2.w(j13, arrayList7, null);
                    return;
                }
                return;
            case 14:
                t5f t5fVar3 = (t5f) this.c;
                long j14 = this.b;
                rod rodVar = (rod) this.d;
                t5fVar3.c.put(j14, 0);
                if ((t5fVar3.m(j14) != null ? r4.size() : 0L) >= rodVar.count) {
                    t5fVar3.d.put(j14, 1);
                    t5fVar3.getUserConfig().j().edit().putBoolean("topics_end_reached_" + j14, true).apply();
                }
                t5fVar3.getNotificationCenter().k(jq7.z5, Long.valueOf(j14), Boolean.FALSE);
                return;
            case 15:
                a();
                return;
            case 16:
                b();
                return;
            case 17:
                ((VideoCapturerDevice) this.c).lambda$init$5(this.b, (String) this.d);
                return;
            case 18:
                ((VideoCapturerDevice) this.c).lambda$init$2(this.b, (Point) this.d);
                return;
            case 19:
                ((VideoFramesRewinder) this.c).lambda$new$1((ArrayList) this.d, this.b);
                return;
            case 20:
                lq8 lq8Var = (lq8) this.c;
                Object obj2 = this.d;
                long j15 = this.b;
                mof mofVar = (mof) lq8Var.c;
                String str = ojf.a;
                m64 m64Var = ((g64) mofVar).a;
                p93 p93Var = m64Var.s;
                cl U = p93Var.U();
                p93Var.V(U, 26, new i72(U, obj2, j15));
                if (m64Var.T == obj2) {
                    m64Var.m.e(26, new cp3((byte) 23));
                    return;
                }
                return;
            default:
                m7g m7gVar = (m7g) this.c;
                l7g l7gVar = (l7g) this.d;
                long j16 = this.b;
                if (((l7g) m7gVar.c) == l7gVar) {
                    j7g j7gVar = (j7g) m7gVar.e;
                    if (j7gVar != null) {
                        pm.r(j7gVar);
                        m7gVar.e = null;
                    }
                    synchronized (q7g.y) {
                        q7g q7gVar = q7g.A;
                        if (q7gVar != null) {
                            q7gVar.q();
                            q7g.A = null;
                        }
                    }
                    m7gVar.c = null;
                    l7gVar.c.run(j16);
                    m7gVar.d0();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ft9(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
