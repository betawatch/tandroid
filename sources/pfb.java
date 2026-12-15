// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class pfb extends vfb {
    public boolean C;
    public boolean D;
    public final String E;
    public int F;
    public final ArrayList G;
    public final ArrayList H;
    public int I;

    public pfb(int i, long j, String str, hfb hfbVar) {
        super(i, j, 4, -1, hfbVar);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = 0;
        this.E = str;
    }

    @Override // vfb
    public final void C(ArrayList arrayList, boolean z) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        TL_bots.reorderPreviewMedias reorderpreviewmedias = new TL_bots.reorderPreviewMedias();
        int i = this.c;
        reorderpreviewmedias.bot = mj7.s1(i).o1(this.d);
        reorderpreviewmedias.lang_code = this.E;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Integer num = (Integer) obj;
            bb7 f = f(num.intValue());
            if (f != null) {
                reorderpreviewmedias.order.add(mj7.o5(f.l.media));
                arrayList2.add(f);
                arrayList3.add(num);
            }
        }
        ConnectionsManager.getInstance(i).sendRequest(reorderpreviewmedias, null);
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
            bb7 bb7Var = (bb7) arrayList2.get(i);
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (mj7.s0(bb7Var.l.media, (TLRPC.MessageMedia) arrayList.get(i2))) {
                    arrayList2.remove(i);
                    ArrayList arrayList3 = this.H;
                    if (!arrayList3.isEmpty() && bb7Var.f1() < ((ArrayList) arrayList3.get(0)).size()) {
                        ((ArrayList) arrayList3.get(0)).remove(bb7Var.f1());
                    }
                    i--;
                } else {
                    i2++;
                }
            }
            i++;
        }
        TL_bots.deletePreviewMedia deletepreviewmedia = new TL_bots.deletePreviewMedia();
        int i3 = this.c;
        deletepreviewmedia.bot = mj7.s1(i3).o1(this.d);
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            deletepreviewmedia.media.add(mj7.o5((TLRPC.MessageMedia) arrayList.get(i4)));
        }
        ConnectionsManager.getInstance(i3).sendRequest(deletepreviewmedia, null);
        sfb sfbVar = this.q;
        bm.r(sfbVar);
        bm.f3(sfbVar);
    }

    public final void G(TLRPC.InputMedia inputMedia, TL_bots.botPreviewMedia botpreviewmedia) {
        ArrayList arrayList;
        bb7 bb7Var;
        int f1;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        int i = 0;
        while (true) {
            arrayList = this.i;
            if (i >= arrayList.size()) {
                bb7Var = null;
                i = 0;
                break;
            }
            bb7Var = (bb7) arrayList.get(i);
            if (inputMedia != null && (storyItem = bb7Var.l) != null && (messageMedia = storyItem.media) != null) {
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
        if (bb7Var != null) {
            arrayList.remove(bb7Var);
            if (arrayList2.isEmpty()) {
                arrayList2.add(new ArrayList());
            }
            if (i > 0 && i < ((ArrayList) arrayList2.get(0)).size()) {
                ((ArrayList) arrayList2.get(0)).remove(i);
            }
        }
        bb7 bb7Var2 = new bb7(this.c, new ofb(this, this.d, botpreviewmedia));
        TLRPC.Message message = bb7Var2.k;
        if (bb7Var == null) {
            f1 = this.I;
            this.I = f1 + 1;
        } else {
            f1 = bb7Var.f1();
        }
        message.id = f1;
        bb7Var2.l.id = f1;
        bb7Var2.j = this;
        bb7Var2.r0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.add(new ArrayList());
        }
        ((ArrayList) arrayList2.get(0)).add(i, Integer.valueOf(bb7Var2.f1()));
        arrayList.add(i, bb7Var2);
        sfb sfbVar = this.q;
        bm.r(sfbVar);
        bm.f3(sfbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean H(Runnable runnable) {
        TL_bots.getPreviewMedias getpreviewmedias;
        if (this.C || this.D) {
            return false;
        }
        long j = this.d;
        String str = this.E;
        int i = this.c;
        if (str != null) {
            TL_bots.getPreviewInfo getpreviewinfo = new TL_bots.getPreviewInfo();
            getpreviewinfo.bot = mj7.s1(i).o1(j);
            getpreviewinfo.lang_code = str;
            getpreviewmedias = getpreviewinfo;
        } else {
            TL_bots.getPreviewMedias getpreviewmedias2 = new TL_bots.getPreviewMedias();
            getpreviewmedias2.bot = mj7.s1(i).o1(j);
            getpreviewmedias = getpreviewmedias2;
        }
        this.C = true;
        this.F = ConnectionsManager.getInstance(i).sendRequest(getpreviewmedias, new u2b(this, runnable, (byte) 8));
        return true;
    }

    public final void I(TL_bots.botPreviewMedia botpreviewmedia) {
        bb7 bb7Var = new bb7(this.c, new ofb(this, this.d, botpreviewmedia));
        TLRPC.Message message = bb7Var.k;
        int i = this.I;
        this.I = i + 1;
        message.id = i;
        bb7Var.l.id = i;
        bb7Var.j = this;
        bb7Var.r0(false);
        ArrayList arrayList = this.H;
        if (arrayList.isEmpty()) {
            arrayList.add(new ArrayList());
        }
        ((ArrayList) arrayList.get(0)).add(0, Integer.valueOf(bb7Var.f1()));
        this.i.add(0, bb7Var);
        sfb sfbVar = this.q;
        bm.r(sfbVar);
        bm.f3(sfbVar);
    }

    @Override // vfb
    public final bb7 f(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.i;
            if (i2 >= arrayList.size()) {
                return null;
            }
            if (((bb7) arrayList.get(i2)).f1() == i) {
                return (bb7) arrayList.get(i2);
            }
            i2++;
        }
    }

    @Override // vfb
    public final int g() {
        return this.i.size();
    }

    @Override // vfb
    public final ArrayList h() {
        return this.H;
    }

    @Override // vfb
    public final int i() {
        return this.i.size();
    }

    @Override // vfb
    public final boolean k() {
        return this.C;
    }

    @Override // vfb
    public final boolean l() {
        return false;
    }

    @Override // vfb
    public final boolean q(int i, List list, boolean z) {
        return H(null);
    }

    @Override // vfb
    public final boolean r(int i) {
        return false;
    }

    @Override // vfb
    public final void j() {
    }

    @Override // vfb
    public final void s() {
    }

    @Override // vfb
    public final void x() {
    }
}
