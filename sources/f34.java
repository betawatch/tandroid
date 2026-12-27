// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class f34 extends no9 {
    public String e;
    public TLRPC.User f;
    public String h;
    public boolean n;
    public final /* synthetic */ h34 s;
    public final g24 c = new g24((Object) this, (byte) 3);
    public int d = -1;
    public boolean r = false;

    public f34(h34 h34Var) {
        this.s = h34Var;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return pp9Var.f == 2;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        h34 h34Var = this.s;
        ArrayList arrayList = h34Var.n;
        ArrayList arrayList2 = h34Var.h;
        if (!arrayList2.isEmpty() && TextUtils.isEmpty(this.e)) {
            if (i2 >= 0 && i2 < arrayList2.size()) {
                return arrayList2.get(i2);
            }
            i2 -= arrayList2.size();
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        if (!arrayList2.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2--;
        }
        if (i2 < 0 || i2 >= arrayList.size()) {
            return null;
        }
        return arrayList.get(i2);
    }

    public final void F() {
        h34 h34Var = this.s;
        y34 y34Var = h34Var.r;
        if (this.r) {
            return;
        }
        this.r = true;
        h34Var.d.c(true);
        if (this.d >= 0) {
            int i = y34.B1;
            ConnectionsManager.getInstance(y34Var.a).cancelRequest(this.d, true);
            this.d = -1;
        }
        if (this.f == null) {
            int i2 = y34.B1;
            TLObject g2 = kq7.w1(y34Var.a).g2(kq7.w1(y34Var.a).u3);
            if (g2 instanceof TLRPC.User) {
                this.f = (TLRPC.User) g2;
            }
        }
        if (this.f == null) {
            if (this.n) {
                return;
            }
            n1d n1dVar = new n1d();
            int i3 = y34.B1;
            n1dVar.username = kq7.w1(y34Var.a).u3;
            this.d = ConnectionsManager.getInstance(y34Var.a).sendRequest(n1dVar, new sg(this, (byte) 22));
            return;
        }
        v6d v6dVar = new v6d();
        int i4 = y34.B1;
        v6dVar.bot = kq7.w1(y34Var.a).u1(this.f);
        String str = this.e;
        if (str == null) {
            str = "";
        }
        v6dVar.query = str;
        boolean isEmpty = TextUtils.isEmpty(this.h);
        String str2 = this.h;
        v6dVar.offset = str2 != null ? str2 : "";
        v6dVar.peer = new TLRPC.TL_inputPeerEmpty();
        String str3 = "gif_search_" + v6dVar.query + "_" + v6dVar.offset;
        at7.b0(y34Var.a).O(str3, new tl1(this, isEmpty, v6dVar, str3));
    }

    public final void G(String str) {
        h34 h34Var = this.s;
        r34 r34Var = h34Var.d;
        if (!TextUtils.equals(this.e, str)) {
            if (this.d != -1) {
                y34 y34Var = h34Var.r;
                int i = y34.B1;
                ConnectionsManager.getInstance(y34Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            this.r = false;
            this.h = "";
        }
        boolean isEmpty = TextUtils.isEmpty(this.e);
        this.e = str;
        g24 g24Var = this.c;
        an.r(g24Var);
        if (TextUtils.isEmpty(str)) {
            h34Var.n.clear();
            r34Var.c(false);
            f();
        } else {
            if (isEmpty) {
                f();
            }
            r34Var.c(true);
            an.i3(g24Var, 1500L);
        }
    }

    public final void H(boolean z) {
        h34 h34Var = this.s;
        ArrayList arrayList = h34Var.h;
        arrayList.clear();
        y34 y34Var = h34Var.r;
        int i = y34.B1;
        arrayList.addAll(new ArrayList(q57.e0(y34Var.a).m0));
        if (z) {
            f();
        }
    }

    @Override // to9
    public final int b() {
        h34 h34Var = this.s;
        ArrayList arrayList = h34Var.n;
        ArrayList arrayList2 = h34Var.h;
        int i = 0;
        int size = ((arrayList2.isEmpty() || !TextUtils.isEmpty(this.e)) ? 0 : arrayList2.size()) + 1;
        if (!arrayList.isEmpty()) {
            if (!arrayList2.isEmpty() && TextUtils.isEmpty(this.e)) {
                i = 1;
            }
            i += arrayList.size();
        }
        return size + i;
    }

    @Override // to9
    public final int d(int i) {
        h34 h34Var = this.s;
        ArrayList arrayList = h34Var.h;
        if (i == 0) {
            return 0;
        }
        int i2 = i - 1;
        if (!arrayList.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2 -= arrayList.size();
        }
        return (h34Var.n.isEmpty() || arrayList.isEmpty() || !TextUtils.isEmpty(this.e) || i2 != 0) ? 2 : 1;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new bp9(-1, (int) this.s.r.q1));
            return;
        }
        if (i2 == 2) {
            l13 l13Var = (l13) view;
            Object E = E(i);
            if (!(E instanceof TLRPC.Document)) {
                if (E instanceof TLRPC.BotInlineResult) {
                    l13Var.e((TLRPC.BotInlineResult) E, this.f, true, false, false, true);
                }
            } else {
                TLRPC.Document document = (TLRPC.Document) E;
                l13Var.getClass();
                l13Var.d(0, "gif" + document, document);
            }
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        h34 h34Var = this.s;
        if (i == 0) {
            view = new View(h34Var.getContext());
        } else if (i == 1) {
            Context context = h34Var.getContext();
            y34 y34Var = h34Var.r;
            int i2 = y34.B1;
            dnb dnbVar = new dnb(context, false, false, y34Var.K0, false);
            dnbVar.a(0, qo6.M0(2131750757, null));
            bp9 bp9Var = new bp9(-1, -2);
            ((ViewGroup.MarginLayoutParams) bp9Var).topMargin = an.M(2.5f);
            ((ViewGroup.MarginLayoutParams) bp9Var).bottomMargin = an.M(5.5f);
            dnbVar.setLayoutParams(bp9Var);
            view = dnbVar;
        } else {
            l13 l13Var = new l13(h34Var.getContext());
            l13Var.getPhotoImage().l0(7);
            if (l13Var.h0 == null) {
                p71 p71Var = new p71(l13Var, 1.0f, 3.0f);
                p71Var.e = (byte) 120;
                l13Var.h0 = p71Var;
            }
            l13Var.setIsKeyboard(true);
            l13Var.setCanPreviewGif(true);
            view = l13Var;
        }
        return new yn9(view);
    }
}
