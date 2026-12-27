// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class e34 extends on9 {
    public String e;
    public TLRPC.User f;
    public String h;
    public boolean n;
    public final /* synthetic */ g34 s;
    public final f24 c = new f24((Object) this, (byte) 3);
    public int d = -1;
    public boolean r = false;

    public e34(g34 g34Var) {
        this.s = g34Var;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return qo9Var.f == 2;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        g34 g34Var = this.s;
        ArrayList arrayList = g34Var.n;
        ArrayList arrayList2 = g34Var.h;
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
        g34 g34Var = this.s;
        x34 x34Var = g34Var.r;
        if (this.r) {
            return;
        }
        this.r = true;
        g34Var.d.c(true);
        if (this.d >= 0) {
            int i = x34.B1;
            ConnectionsManager.getInstance(x34Var.a).cancelRequest(this.d, true);
            this.d = -1;
        }
        if (this.f == null) {
            int i2 = x34.B1;
            TLObject g2 = wp7.w1(x34Var.a).g2(wp7.w1(x34Var.a).u3);
            if (g2 instanceof TLRPC.User) {
                this.f = (TLRPC.User) g2;
            }
        }
        if (this.f == null) {
            if (this.n) {
                return;
            }
            f0d f0dVar = new f0d();
            int i3 = x34.B1;
            f0dVar.username = wp7.w1(x34Var.a).u3;
            this.d = ConnectionsManager.getInstance(x34Var.a).sendRequest(f0dVar, new sg(this, (byte) 22));
            return;
        }
        n5d n5dVar = new n5d();
        int i4 = x34.B1;
        n5dVar.bot = wp7.w1(x34Var.a).u1(this.f);
        String str = this.e;
        if (str == null) {
            str = "";
        }
        n5dVar.query = str;
        boolean isEmpty = TextUtils.isEmpty(this.h);
        String str2 = this.h;
        n5dVar.offset = str2 != null ? str2 : "";
        n5dVar.peer = new TLRPC.TL_inputPeerEmpty();
        String str3 = "gif_search_" + n5dVar.query + "_" + n5dVar.offset;
        ms7.b0(x34Var.a).O(str3, new sl1(this, isEmpty, n5dVar, str3));
    }

    public final void G(String str) {
        g34 g34Var = this.s;
        q34 q34Var = g34Var.d;
        if (!TextUtils.equals(this.e, str)) {
            if (this.d != -1) {
                x34 x34Var = g34Var.r;
                int i = x34.B1;
                ConnectionsManager.getInstance(x34Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            this.r = false;
            this.h = "";
        }
        boolean isEmpty = TextUtils.isEmpty(this.e);
        this.e = str;
        f24 f24Var = this.c;
        an.r(f24Var);
        if (TextUtils.isEmpty(str)) {
            g34Var.n.clear();
            q34Var.c(false);
            f();
        } else {
            if (isEmpty) {
                f();
            }
            q34Var.c(true);
            an.i3(f24Var, 1500L);
        }
    }

    public final void H(boolean z) {
        g34 g34Var = this.s;
        ArrayList arrayList = g34Var.h;
        arrayList.clear();
        x34 x34Var = g34Var.r;
        int i = x34.B1;
        arrayList.addAll(new ArrayList(c57.e0(x34Var.a).m0));
        if (z) {
            f();
        }
    }

    @Override // un9
    public final int b() {
        g34 g34Var = this.s;
        ArrayList arrayList = g34Var.n;
        ArrayList arrayList2 = g34Var.h;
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

    @Override // un9
    public final int d(int i) {
        g34 g34Var = this.s;
        ArrayList arrayList = g34Var.h;
        if (i == 0) {
            return 0;
        }
        int i2 = i - 1;
        if (!arrayList.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2 -= arrayList.size();
        }
        return (g34Var.n.isEmpty() || arrayList.isEmpty() || !TextUtils.isEmpty(this.e) || i2 != 0) ? 2 : 1;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new co9(-1, (int) this.s.r.q1));
            return;
        }
        if (i2 == 2) {
            k13 k13Var = (k13) view;
            Object E = E(i);
            if (!(E instanceof TLRPC.Document)) {
                if (E instanceof TLRPC.BotInlineResult) {
                    k13Var.e((TLRPC.BotInlineResult) E, this.f, true, false, false, true);
                }
            } else {
                TLRPC.Document document = (TLRPC.Document) E;
                k13Var.getClass();
                k13Var.d(0, "gif" + document, document);
            }
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        g34 g34Var = this.s;
        if (i == 0) {
            view = new View(g34Var.getContext());
        } else if (i == 1) {
            Context context = g34Var.getContext();
            x34 x34Var = g34Var.r;
            int i2 = x34.B1;
            emb embVar = new emb(context, false, false, x34Var.K0, false);
            embVar.a(0, oo6.M0(2131750757, null));
            co9 co9Var = new co9(-1, -2);
            ((ViewGroup.MarginLayoutParams) co9Var).topMargin = an.M(2.5f);
            ((ViewGroup.MarginLayoutParams) co9Var).bottomMargin = an.M(5.5f);
            embVar.setLayoutParams(co9Var);
            view = embVar;
        } else {
            k13 k13Var = new k13(g34Var.getContext());
            k13Var.getPhotoImage().l0(7);
            if (k13Var.h0 == null) {
                o71 o71Var = new o71(k13Var, 1.0f, 3.0f);
                o71Var.e = (byte) 120;
                k13Var.h0 = o71Var;
            }
            k13Var.setIsKeyboard(true);
            k13Var.setCanPreviewGif(true);
            view = k13Var;
        }
        return new zm9(view);
    }
}
