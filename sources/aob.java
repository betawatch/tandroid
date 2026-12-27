// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class aob extends gob {
    public boolean C;
    public boolean D;
    public final String E;
    public int F;
    public final ArrayList G;
    public final ArrayList H;
    public int I;

    public aob(int i, long j, String str, snb snbVar) {
        super(i, j, 4, -1, snbVar);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = 0;
        this.E = str;
    }

    @Override // gob
    public final void C(ArrayList arrayList, boolean z) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        iwc iwcVar = new iwc();
        iwcVar.order = new ArrayList<>();
        int i = this.c;
        iwcVar.bot = wp7.w1(i).s1(this.d);
        iwcVar.lang_code = this.E;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Integer num = (Integer) obj;
            hh7 f = f(num.intValue());
            if (f != null) {
                iwcVar.order.add(wp7.u5(f.l.media));
                arrayList2.add(f);
                arrayList3.add(num);
            }
        }
        ConnectionsManager.getInstance(i).sendRequest(iwcVar, null);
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
            hh7 hh7Var = (hh7) arrayList2.get(i);
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (wp7.t0(hh7Var.l.media, (TLRPC.MessageMedia) arrayList.get(i2))) {
                    arrayList2.remove(i);
                    ArrayList arrayList3 = this.H;
                    if (!arrayList3.isEmpty() && hh7Var.i1() < ((ArrayList) arrayList3.get(0)).size()) {
                        ((ArrayList) arrayList3.get(0)).remove(hh7Var.i1());
                    }
                    i--;
                } else {
                    i2++;
                }
            }
            i++;
        }
        xvc xvcVar = new xvc();
        int i3 = this.c;
        xvcVar.bot = wp7.w1(i3).s1(this.d);
        xvcVar.lang_code = "";
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            xvcVar.media.add(wp7.u5((TLRPC.MessageMedia) arrayList.get(i4)));
        }
        ConnectionsManager.getInstance(i3).sendRequest(xvcVar, null);
        dob dobVar = this.q;
        an.r(dobVar);
        an.h3(dobVar);
    }

    public final void G(TLRPC.InputMedia inputMedia, j0c j0cVar) {
        ArrayList arrayList;
        hh7 hh7Var;
        int i1;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        int i = 0;
        while (true) {
            arrayList = this.i;
            if (i >= arrayList.size()) {
                hh7Var = null;
                i = 0;
                break;
            }
            hh7Var = (hh7) arrayList.get(i);
            if (inputMedia != null && (storyItem = hh7Var.l) != null && (messageMedia = storyItem.media) != null) {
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
        if (hh7Var != null) {
            arrayList.remove(hh7Var);
            if (arrayList2.isEmpty()) {
                arrayList2.add(new ArrayList());
            }
            if (i > 0 && i < ((ArrayList) arrayList2.get(0)).size()) {
                ((ArrayList) arrayList2.get(0)).remove(i);
            }
        }
        hh7 hh7Var2 = new hh7(this.c, new ynb(this, this.d, j0cVar));
        TLRPC.Message message = hh7Var2.k;
        if (hh7Var == null) {
            i1 = this.I;
            this.I = i1 + 1;
        } else {
            i1 = hh7Var.i1();
        }
        message.id = i1;
        hh7Var2.l.id = i1;
        hh7Var2.j = this;
        hh7Var2.s0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.add(new ArrayList());
        }
        ((ArrayList) arrayList2.get(0)).add(i, Integer.valueOf(hh7Var2.i1()));
        arrayList.add(i, hh7Var2);
        dob dobVar = this.q;
        an.r(dobVar);
        an.h3(dobVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean H(Runnable runnable) {
        dwc dwcVar;
        if (this.C || this.D) {
            return false;
        }
        long j = this.d;
        String str = this.E;
        int i = this.c;
        if (str != null) {
            cwc cwcVar = new cwc();
            cwcVar.bot = wp7.w1(i).s1(j);
            cwcVar.lang_code = str;
            dwcVar = cwcVar;
        } else {
            dwc dwcVar2 = new dwc();
            dwcVar2.bot = wp7.w1(i).s1(j);
            dwcVar = dwcVar2;
        }
        this.C = true;
        this.F = ConnectionsManager.getInstance(i).sendRequest(dwcVar, new z2b(this, runnable, (byte) 12));
        return true;
    }

    public final void I(j0c j0cVar) {
        hh7 hh7Var = new hh7(this.c, new ynb(this, this.d, j0cVar));
        TLRPC.Message message = hh7Var.k;
        int i = this.I;
        this.I = i + 1;
        message.id = i;
        hh7Var.l.id = i;
        hh7Var.j = this;
        hh7Var.s0(false);
        ArrayList arrayList = this.H;
        if (arrayList.isEmpty()) {
            arrayList.add(new ArrayList());
        }
        ((ArrayList) arrayList.get(0)).add(0, Integer.valueOf(hh7Var.i1()));
        this.i.add(0, hh7Var);
        dob dobVar = this.q;
        an.r(dobVar);
        an.h3(dobVar);
    }

    @Override // gob
    public final hh7 f(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.i;
            if (i2 >= arrayList.size()) {
                return null;
            }
            if (((hh7) arrayList.get(i2)).i1() == i) {
                return (hh7) arrayList.get(i2);
            }
            i2++;
        }
    }

    @Override // gob
    public final int g() {
        return this.i.size();
    }

    @Override // gob
    public final ArrayList h() {
        return this.H;
    }

    @Override // gob
    public final int i() {
        return this.i.size();
    }

    @Override // gob
    public final boolean k() {
        return this.C;
    }

    @Override // gob
    public final boolean l() {
        return false;
    }

    @Override // gob
    public final boolean q(int i, List list, boolean z) {
        return H(null);
    }

    @Override // gob
    public final boolean r(int i) {
        return false;
    }

    @Override // gob
    public final void j() {
    }

    @Override // gob
    public final void s() {
    }

    @Override // gob
    public final void x() {
    }
}
