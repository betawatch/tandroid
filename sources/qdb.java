// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qdb extends wdb {
    public boolean C;
    public boolean D;
    public final String E;
    public int F;
    public final ArrayList G;
    public final ArrayList H;
    public int I;

    public qdb(int i, long j, String str, idb idbVar) {
        super(i, j, 4, -1, idbVar);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = 0;
        this.E = str;
    }

    @Override // wdb
    public final void C(ArrayList arrayList, boolean z) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        tpd tpdVar = new tpd();
        tpdVar.order = new ArrayList<>();
        int i = this.c;
        tpdVar.bot = gj7.w1(i).s1(this.d);
        tpdVar.lang_code = this.E;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Integer num = (Integer) obj;
            xa7 f = f(num.intValue());
            if (f != null) {
                tpdVar.order.add(gj7.u5(f.l.media));
                arrayList2.add(f);
                arrayList3.add(num);
            }
        }
        ConnectionsManager.getInstance(i).sendRequest(tpdVar, null);
        ArrayList arrayList4 = this.H;
        if (arrayList4.isEmpty()) {
            arrayList4.add(new ArrayList());
        }
        ((ArrayList) arrayList4.get(0)).clear();
        ((ArrayList) arrayList4.get(0)).addAll(arrayList3);
        ArrayList arrayList5 = this.i;
        arrayList5.clear();
        arrayList5.addAll(arrayList2);
    }

    public final void F(ArrayList arrayList) {
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.i;
            if (i >= arrayList2.size()) {
                break;
            }
            xa7 xa7Var = (xa7) arrayList2.get(i);
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (gj7.t0(xa7Var.l.media, (TLRPC.MessageMedia) arrayList.get(i2))) {
                    arrayList2.remove(i);
                    ArrayList arrayList3 = this.H;
                    if (!arrayList3.isEmpty() && xa7Var.j1() < ((ArrayList) arrayList3.get(0)).size()) {
                        ((ArrayList) arrayList3.get(0)).remove(xa7Var.j1());
                    }
                    i--;
                } else {
                    i2++;
                }
            }
            i++;
        }
        ipd ipdVar = new ipd();
        int i3 = this.c;
        ipdVar.bot = gj7.w1(i3).s1(this.d);
        ipdVar.lang_code = "";
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            ipdVar.media.add(gj7.u5((TLRPC.MessageMedia) arrayList.get(i4)));
        }
        ConnectionsManager.getInstance(i3).sendRequest(ipdVar, null);
        tdb tdbVar = this.q;
        nm.r(tdbVar);
        nm.h3(tdbVar);
    }

    public final void G(TLRPC.InputMedia inputMedia, mrb mrbVar) {
        ArrayList arrayList;
        xa7 xa7Var;
        int j1;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        int i = 0;
        while (true) {
            arrayList = this.i;
            if (i >= arrayList.size()) {
                xa7Var = null;
                i = 0;
                break;
            }
            xa7Var = (xa7) arrayList.get(i);
            if (inputMedia != null && (storyItem = xa7Var.l) != null && (messageMedia = storyItem.media) != null) {
                if (!(inputMedia instanceof TLRPC.TL_inputMediaPhoto)) {
                    if ((inputMedia instanceof TLRPC.TL_inputMediaDocument) && (document = messageMedia.document) != null && document.id == ((TLRPC.TL_inputMediaDocument) inputMedia).id.id) {
                        break;
                    }
                } else {
                    TLRPC.Photo photo = messageMedia.photo;
                    if (photo != null && photo.id == ((TLRPC.TL_inputMediaPhoto) inputMedia).id.id) {
                        break;
                    }
                }
            }
            i++;
        }
        ArrayList arrayList2 = this.H;
        if (xa7Var != null) {
            arrayList.remove(xa7Var);
            if (arrayList2.isEmpty()) {
                arrayList2.add(new ArrayList());
            }
            if (i > 0 && i < ((ArrayList) arrayList2.get(0)).size()) {
                ((ArrayList) arrayList2.get(0)).remove(i);
            }
        }
        xa7 xa7Var2 = new xa7(this.c, new odb(this, this.d, mrbVar));
        TLRPC.Message message = xa7Var2.k;
        if (xa7Var == null) {
            j1 = this.I;
            this.I = j1 + 1;
        } else {
            j1 = xa7Var.j1();
        }
        message.id = j1;
        xa7Var2.l.id = j1;
        xa7Var2.j = this;
        xa7Var2.s0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.add(new ArrayList());
        }
        ((ArrayList) arrayList2.get(0)).add(i, Integer.valueOf(xa7Var2.j1()));
        arrayList.add(i, xa7Var2);
        tdb tdbVar = this.q;
        nm.r(tdbVar);
        nm.h3(tdbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean H(Runnable runnable) {
        opd opdVar;
        if (this.C || this.D) {
            return false;
        }
        long j = this.d;
        String str = this.E;
        int i = this.c;
        if (str != null) {
            npd npdVar = new npd();
            npdVar.bot = gj7.w1(i).s1(j);
            npdVar.lang_code = str;
            opdVar = npdVar;
        } else {
            opd opdVar2 = new opd();
            opdVar2.bot = gj7.w1(i).s1(j);
            opdVar = opdVar2;
        }
        this.C = true;
        this.F = ConnectionsManager.getInstance(i).sendRequest(opdVar, new ata(this, runnable, (byte) 12));
        return true;
    }

    public final void I(mrb mrbVar) {
        xa7 xa7Var = new xa7(this.c, new odb(this, this.d, mrbVar));
        TLRPC.Message message = xa7Var.k;
        int i = this.I;
        this.I = i + 1;
        message.id = i;
        xa7Var.l.id = i;
        xa7Var.j = this;
        xa7Var.s0(false);
        ArrayList arrayList = this.H;
        if (arrayList.isEmpty()) {
            arrayList.add(new ArrayList());
        }
        ((ArrayList) arrayList.get(0)).add(0, Integer.valueOf(xa7Var.j1()));
        this.i.add(0, xa7Var);
        tdb tdbVar = this.q;
        nm.r(tdbVar);
        nm.h3(tdbVar);
    }

    @Override // wdb
    public final xa7 f(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.i;
            if (i2 >= arrayList.size()) {
                return null;
            }
            if (((xa7) arrayList.get(i2)).j1() == i) {
                return (xa7) arrayList.get(i2);
            }
            i2++;
        }
    }

    @Override // wdb
    public final int g() {
        return this.i.size();
    }

    @Override // wdb
    public final ArrayList h() {
        return this.H;
    }

    @Override // wdb
    public final int i() {
        return this.i.size();
    }

    @Override // wdb
    public final boolean k() {
        return this.C;
    }

    @Override // wdb
    public final boolean l() {
        return false;
    }

    @Override // wdb
    public final boolean q(int i, List list, boolean z) {
        return H(null);
    }

    @Override // wdb
    public final boolean r(int i) {
        return false;
    }

    @Override // wdb
    public final void j() {
    }

    @Override // wdb
    public final void s() {
    }

    @Override // wdb
    public final void x() {
    }
}
