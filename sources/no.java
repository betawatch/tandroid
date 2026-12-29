// default package

import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class no implements so, bk0, re, tm7, ov2, pu5, o89, sg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ no(int i, du1 du1Var, lr5 lr5Var, qu5 qu5Var) {
        this.a = (byte) 7;
        this.c = i;
        this.d = du1Var;
        this.b = lr5Var;
        this.e = qu5Var;
    }

    @Override // pu5
    public final boolean B() {
        return false;
    }

    @Override // o89
    public final void a(fk0 fk0Var, List list) {
        nm.h3(new pg((Object) fk0Var, this.d, (Object) list, this.c, this.b, this.e, (byte) 11));
    }

    @Override // ov2
    public final void accept(Object obj) {
        wq wqVar = (wq) this.d;
        ((l77) obj).O(wqVar.b, (h77) wqVar.c, (ih6) this.b, (y07) this.e, this.c);
    }

    @Override // so
    public final void b(CharSequence charSequence) {
        uo uoVar = (uo) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.e;
        StaticLayout j = uoVar.j(this.c - ((int) Math.ceil(Math.min(uoVar.d, uoVar.j))), charSequence);
        ro roVar = new ro(uoVar, j, uoVar.d, arrayList.size());
        ro roVar2 = new ro(uoVar, j, uoVar.j, arrayList2.size());
        arrayList2.add(roVar);
        arrayList.add(roVar2);
        float f = uoVar.d;
        float f2 = roVar.f;
        uoVar.d = f + f2;
        uoVar.j += f2;
        uoVar.f(roVar);
        uoVar.g(roVar2);
    }

    @Override // pu5
    public final boolean d() {
        return true;
    }

    @Override // bk0
    public final void e(fk0 fk0Var, List list) {
        ArrayList arrayList = (ArrayList) this.b;
        bxb bxbVar = (bxb) this.d;
        ubf ubfVar = (ubf) this.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zy8 zy8Var = (zy8) it.next();
            wy8 a = zy8Var.a();
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    umc umcVar = (umc) obj;
                    String str = umcVar.store_product;
                    if (str != null && str.equals(zy8Var.c)) {
                        umcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(umcVar.currency)) * (a.b / 1000000.0d));
                        umcVar.currency = a.c;
                        break;
                    }
                }
            }
        }
        nm.h3(new fp0(bxbVar, this.c, arrayList, ubfVar, (byte) 0));
    }

    @Override // sg9
    public final boolean f(int i, View view) {
        m6a m6aVar = (m6a) this.d;
        e eVar = (e) this.b;
        ule uleVar = (ule) this.e;
        ArrayList arrayList = m6aVar.r;
        if (i >= 0 && i < arrayList.size()) {
            int i2 = this.c;
            if (t9f.h(i2).p()) {
                if (!t9f.h(i2).p()) {
                    new dv8(eVar, 24, true).show();
                    return true;
                }
                k6a k6aVar = ((l6a) view).a;
                if (k6aVar != null) {
                    k6aVar.q();
                }
                j6a j6aVar = (j6a) arrayList.get(i);
                h16 K = h16.K(eVar, view);
                K.i = (byte) 3;
                K.b(R.drawable.menu_tag_rename, fj6.M0(TextUtils.isEmpty(j6aVar.c) ? 2131745410 : 2131745398, null), new ya6((Object) m6aVar, i2, (Object) j6aVar, (Object) uleVar, (byte) 27), false);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // pu5
    public final gn8 getCloseIntoObject() {
        return null;
    }

    @Override // pu5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // tm7
    public final void n(boolean z) {
        an3 an3Var = (an3) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        HashSet hashSet = (HashSet) this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        UndoView D3 = an3Var.D3();
        int i = this.c;
        if (D3 != null) {
            D3.n(arrayList2, i == 102 ? 27 : 26, null, null, new kk3(an3Var, i, arrayList2, z, hashSet), null);
        }
        an3Var.H3(i == 103);
    }

    @Override // pu5
    public final void p(final g6c g6cVar, final g6c g6cVar2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        final du1 du1Var = (du1) this.d;
        final lr5 lr5Var = (lr5) this.b;
        final qu5 qu5Var = (qu5) this.e;
        final int i = this.c;
        nm.h3(new Runnable() { // from class: tj8
            @Override // java.lang.Runnable
            public final void run() {
                bce bceVar = new bce();
                g6c g6cVar3 = g6c.this;
                if (g6cVar3 != null) {
                    bceVar.file = g6cVar3;
                    bceVar.flags |= 1;
                }
                g6c g6cVar4 = g6cVar2;
                if (g6cVar4 != null) {
                    bceVar.video = g6cVar4;
                    int i2 = bceVar.flags;
                    bceVar.video_start_ts = d;
                    bceVar.flags = i2 | 6;
                }
                TLRPC.VideoSize videoSize2 = videoSize;
                if (videoSize2 != null) {
                    bceVar.video_emoji_markup = videoSize2;
                    bceVar.flags |= 16;
                }
                int i3 = i;
                ConnectionsManager.getInstance(i3).sendRequest(bceVar, new vv0(i3, photoSize2, photoSize, du1Var, lr5Var, (byte) 9));
                qu5Var.i();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // re
    public final void u(ze zeVar, int i) {
        int i2;
        tsd tsdVar;
        byte b = this.a;
        int i3 = this.c;
        Object obj = this.e;
        Object obj2 = this.b;
        Object obj3 = this.d;
        byte b2 = 1;
        switch (b) {
            case 2:
                fg1 fg1Var = (fg1) obj3;
                a4d a4dVar = (a4d) obj2;
                View view = (View) obj;
                boolean z = a4dVar.active;
                String str = a4dVar.username;
                boolean z2 = !z;
                ng1 ng1Var = fg1Var.a;
                long j = ng1Var.y;
                if (j == 0) {
                    qpd qpdVar = new qpd();
                    qpdVar.username = str;
                    qpdVar.active = z2;
                    tsdVar = qpdVar;
                } else {
                    tsd tsdVar2 = new tsd();
                    i2 = ((e) ng1Var).currentAccount;
                    tsdVar2.bot = mk7.w1(i2).s1(j);
                    tsdVar2.username = str;
                    tsdVar2.active = z2;
                    tsdVar = tsdVar2;
                }
                ng1Var.getConnectionsManager().sendRequest(tsdVar, new dg1(fg1Var, str, this.c, z2, a4dVar, z));
                ng1Var.x.add(a4dVar.username);
                ((jg1) view).setLoading(true);
                break;
            case 3:
                u33 u33Var = (u33) obj3;
                w61 w61Var = (w61) obj2;
                abe abeVar = (abe) obj;
                if (!w61Var.U) {
                    w61Var.setLoading(true);
                    abeVar.revoke = true;
                    ConnectionsManager.getInstance(i3).sendRequest(abeVar, new s33(u33Var, w61Var, b2));
                    break;
                }
                break;
            case 4:
            case 5:
            default:
                nsa nsaVar = (nsa) obj3;
                dc7 dc7Var = (dc7) obj;
                ze[] zeVarArr = {new ze(3, (ule) obj2, nsaVar.getContext())};
                xzd xzdVar = new xzd();
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) dc7Var.k.media;
                TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
                nmc nmcVar = new nmc();
                tL_inputMediaPoll.poll = nmcVar;
                gmc gmcVar = tL_messageMediaPoll.poll;
                nmcVar.id = gmcVar.id;
                nmcVar.question = gmcVar.question;
                nmcVar.answers = gmcVar.answers;
                nmcVar.closed = true;
                xzdVar.media = tL_inputMediaPoll;
                int i4 = this.c;
                xzdVar.peer = mk7.w1(i4).n1(nsaVar.c1);
                xzdVar.id = dc7Var.j1();
                nm.i3(new cqa(zeVarArr, i4, ConnectionsManager.getInstance(i4).sendRequest(xzdVar, new vi((Object) nsaVar, (Object) zeVarArr, i4, (Object) xzdVar, (byte) 9)), b2), 500L);
                break;
            case 6:
                ((PasskeysActivity) obj3).k0((mkc) obj2, (String) obj, i3);
                break;
        }
    }

    public /* synthetic */ no(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = obj2;
        this.e = obj3;
    }

    public /* synthetic */ no(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = i;
        this.e = obj3;
    }

    public /* synthetic */ no(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = i;
    }

    public /* synthetic */ no(ArrayList arrayList, bxb bxbVar, int i, ubf ubfVar) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = bxbVar;
        this.c = i;
        this.e = ubfVar;
    }

    @Override // pu5
    public final void c0() {
    }

    @Override // pu5
    public final void N(float f) {
    }

    @Override // pu5
    public final void W(boolean z, boolean z2) {
    }
}
