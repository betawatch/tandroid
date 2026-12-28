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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class no implements so, bk0, re, ol7, nv2, nu5, v69, af9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ no(int i, cu1 cu1Var, jr5 jr5Var, ou5 ou5Var) {
        this.a = (byte) 7;
        this.c = i;
        this.d = cu1Var;
        this.b = jr5Var;
        this.e = ou5Var;
    }

    @Override // nu5
    public final boolean B() {
        return false;
    }

    @Override // v69
    public final void a(fk0 fk0Var, List list) {
        nm.h3(new pg((Object) fk0Var, this.d, (Object) list, this.c, this.b, this.e, (byte) 11));
    }

    @Override // nv2
    public final void accept(Object obj) {
        wq wqVar = (wq) this.d;
        ((e67) obj).O(wqVar.b, (a67) wqVar.c, (eh6) this.b, (rz6) this.e, this.c);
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

    @Override // nu5
    public final boolean d() {
        return true;
    }

    @Override // bk0
    public final void e(fk0 fk0Var, List list) {
        ArrayList arrayList = (ArrayList) this.b;
        tub tubVar = (tub) this.d;
        d8f d8fVar = (d8f) this.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ix8 ix8Var = (ix8) it.next();
            fx8 a = ix8Var.a();
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ckc ckcVar = (ckc) obj;
                    String str = ckcVar.store_product;
                    if (str != null && str.equals(ix8Var.c)) {
                        ckcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(ckcVar.currency)) * (a.b / 1000000.0d));
                        ckcVar.currency = a.c;
                        break;
                    }
                }
            }
        }
        nm.h3(new fp0(tubVar, this.c, arrayList, d8fVar, (byte) 0));
    }

    @Override // af9
    public final boolean f(int i, View view) {
        r4a r4aVar = (r4a) this.d;
        e eVar = (e) this.b;
        wie wieVar = (wie) this.e;
        ArrayList arrayList = r4aVar.r;
        if (i >= 0 && i < arrayList.size()) {
            int i2 = this.c;
            if (b6f.h(i2).p()) {
                if (!b6f.h(i2).p()) {
                    new lt8(eVar, 24, true).show();
                    return true;
                }
                p4a p4aVar = ((q4a) view).a;
                if (p4aVar != null) {
                    p4aVar.q();
                }
                o4a o4aVar = (o4a) arrayList.get(i);
                g16 K = g16.K(eVar, view);
                K.i = (byte) 3;
                K.b(R.drawable.menu_tag_rename, ki6.M0(TextUtils.isEmpty(o4aVar.c) ? 2131745443 : 2131745431, null), new ua6((Object) r4aVar, i2, (Object) o4aVar, (Object) wieVar, (byte) 26), false);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // nu5
    public final ol8 getCloseIntoObject() {
        return null;
    }

    @Override // nu5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // ol7
    public final void n(boolean z) {
        zm3 zm3Var = (zm3) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        HashSet hashSet = (HashSet) this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        UndoView D3 = zm3Var.D3();
        int i = this.c;
        if (D3 != null) {
            D3.n(arrayList2, i == 102 ? 27 : 26, null, null, new jk3(zm3Var, i, arrayList2, z, hashSet), null);
        }
        zm3Var.H3(i == 103);
    }

    @Override // nu5
    public final void p(final p3c p3cVar, final p3c p3cVar2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        final cu1 cu1Var = (cu1) this.d;
        final jr5 jr5Var = (jr5) this.b;
        final ou5 ou5Var = (ou5) this.e;
        final int i = this.c;
        nm.h3(new Runnable() { // from class: bi8
            @Override // java.lang.Runnable
            public final void run() {
                e9e e9eVar = new e9e();
                p3c p3cVar3 = p3c.this;
                if (p3cVar3 != null) {
                    e9eVar.file = p3cVar3;
                    e9eVar.flags |= 1;
                }
                p3c p3cVar4 = p3cVar2;
                if (p3cVar4 != null) {
                    e9eVar.video = p3cVar4;
                    int i2 = e9eVar.flags;
                    e9eVar.video_start_ts = d;
                    e9eVar.flags = i2 | 6;
                }
                TLRPC.VideoSize videoSize2 = videoSize;
                if (videoSize2 != null) {
                    e9eVar.video_emoji_markup = videoSize2;
                    e9eVar.flags |= 16;
                }
                int i3 = i;
                ConnectionsManager.getInstance(i3).sendRequest(e9eVar, new vv0(i3, photoSize2, photoSize, cu1Var, jr5Var, (byte) 9));
                ou5Var.i();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // re
    public final void u(ze zeVar, int i) {
        int i2;
        ypd ypdVar;
        byte b = this.a;
        int i3 = this.c;
        Object obj = this.e;
        Object obj2 = this.b;
        Object obj3 = this.d;
        byte b2 = 1;
        switch (b) {
            case 2:
                eg1 eg1Var = (eg1) obj3;
                g1d g1dVar = (g1d) obj2;
                View view = (View) obj;
                boolean z = g1dVar.active;
                String str = g1dVar.username;
                boolean z2 = !z;
                mg1 mg1Var = eg1Var.a;
                long j = mg1Var.y;
                if (j == 0) {
                    vmd vmdVar = new vmd();
                    vmdVar.username = str;
                    vmdVar.active = z2;
                    ypdVar = vmdVar;
                } else {
                    ypd ypdVar2 = new ypd();
                    i2 = ((e) mg1Var).currentAccount;
                    ypdVar2.bot = gj7.w1(i2).s1(j);
                    ypdVar2.username = str;
                    ypdVar2.active = z2;
                    ypdVar = ypdVar2;
                }
                mg1Var.getConnectionsManager().sendRequest(ypdVar, new cg1(eg1Var, str, this.c, z2, g1dVar, z));
                mg1Var.x.add(g1dVar.username);
                ((ig1) view).setLoading(true);
                break;
            case 3:
                t33 t33Var = (t33) obj3;
                v61 v61Var = (v61) obj2;
                d8e d8eVar = (d8e) obj;
                if (!v61Var.U) {
                    v61Var.setLoading(true);
                    d8eVar.revoke = true;
                    ConnectionsManager.getInstance(i3).sendRequest(d8eVar, new r33(t33Var, v61Var, b2));
                    break;
                }
                break;
            case 4:
            case 5:
            default:
                uqa uqaVar = (uqa) obj3;
                xa7 xa7Var = (xa7) obj;
                ze[] zeVarArr = {new ze(3, (wie) obj2, uqaVar.getContext())};
                cxd cxdVar = new cxd();
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) xa7Var.k.media;
                TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
                vjc vjcVar = new vjc();
                tL_inputMediaPoll.poll = vjcVar;
                ojc ojcVar = tL_messageMediaPoll.poll;
                vjcVar.id = ojcVar.id;
                vjcVar.question = ojcVar.question;
                vjcVar.answers = ojcVar.answers;
                vjcVar.closed = true;
                cxdVar.media = tL_inputMediaPoll;
                int i4 = this.c;
                cxdVar.peer = gj7.w1(i4).n1(uqaVar.c1);
                cxdVar.id = xa7Var.j1();
                nm.i3(new joa(zeVarArr, i4, ConnectionsManager.getInstance(i4).sendRequest(cxdVar, new vi((Object) uqaVar, (Object) zeVarArr, i4, (Object) cxdVar, (byte) 9)), b2), 500L);
                break;
            case 6:
                ((PasskeysActivity) obj3).k0((uhc) obj2, (String) obj, i3);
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

    public /* synthetic */ no(ArrayList arrayList, tub tubVar, int i, d8f d8fVar) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = tubVar;
        this.c = i;
        this.e = d8fVar;
    }

    @Override // nu5
    public final void c0() {
    }

    @Override // nu5
    public final void N(float f) {
    }

    @Override // nu5
    public final void V(boolean z, boolean z2) {
    }
}
