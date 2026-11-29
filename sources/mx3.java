// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class mx3 extends t99 {
    public String e;
    public TLRPC.User f;
    public String h;
    public boolean n;
    public final /* synthetic */ ox3 s;
    public final zw3 c = new zw3((Object) this, (byte) 1);
    public int d = -1;
    public boolean r = false;

    public mx3(ox3 ox3Var) {
        this.s = ox3Var;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return xa9Var.f == 2;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        ox3 ox3Var = this.s;
        ArrayList arrayList = ox3Var.n;
        ArrayList arrayList2 = ox3Var.h;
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
        ox3 ox3Var = this.s;
        fy3 fy3Var = ox3Var.r;
        if (this.r) {
            return;
        }
        this.r = true;
        ox3Var.d.c(true);
        if (this.d >= 0) {
            int i = fy3.C1;
            ConnectionsManager.getInstance(fy3Var.a).cancelRequest(this.d, true);
            this.d = -1;
        }
        if (this.f == null) {
            int i2 = fy3.C1;
            TLObject d2 = ye7.t1(fy3Var.a).d2(ye7.t1(fy3Var.a).p3);
            if (d2 instanceof TLRPC.User) {
                this.f = (TLRPC.User) d2;
            }
        }
        if (this.f == null) {
            if (this.n) {
                return;
            }
            TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
            int i3 = fy3.C1;
            tL_contacts_resolveUsername.username = ye7.t1(fy3Var.a).p3;
            this.d = ConnectionsManager.getInstance(fy3Var.a).sendRequest(tL_contacts_resolveUsername, new zf(this, (byte) 22));
            return;
        }
        TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
        int i4 = fy3.C1;
        tL_messages_getInlineBotResults.bot = ye7.t1(fy3Var.a).r1(this.f);
        String str = this.e;
        if (str == null) {
            str = "";
        }
        tL_messages_getInlineBotResults.query = str;
        boolean isEmpty = TextUtils.isEmpty(this.h);
        String str2 = this.h;
        tL_messages_getInlineBotResults.offset = str2 != null ? str2 : "";
        tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        String str3 = "gif_search_" + tL_messages_getInlineBotResults.query + "_" + tL_messages_getInlineBotResults.offset;
        nh7.a0(fy3Var.a).N(str3, new sj1(this, isEmpty, tL_messages_getInlineBotResults, str3));
    }

    public final void G(String str) {
        ox3 ox3Var = this.s;
        yx3 yx3Var = ox3Var.d;
        if (!TextUtils.equals(this.e, str)) {
            if (this.d != -1) {
                fy3 fy3Var = ox3Var.r;
                int i = fy3.C1;
                ConnectionsManager.getInstance(fy3Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            this.r = false;
            this.h = "";
        }
        boolean isEmpty = TextUtils.isEmpty(this.e);
        this.e = str;
        zw3 zw3Var = this.c;
        hm.r(zw3Var);
        if (TextUtils.isEmpty(str)) {
            ox3Var.n.clear();
            yx3Var.c(false);
            f();
        } else {
            if (isEmpty) {
                f();
            }
            yx3Var.c(true);
            hm.d3(zw3Var, 1500L);
        }
    }

    public final void H(boolean z) {
        ox3 ox3Var = this.s;
        ArrayList arrayList = ox3Var.h;
        arrayList.clear();
        fy3 fy3Var = ox3Var.r;
        int i = fy3.C1;
        arrayList.addAll(new ArrayList(iu6.d0(fy3Var.a).j0));
        if (z) {
            f();
        }
    }

    @Override // aa9
    public final int b() {
        ox3 ox3Var = this.s;
        ArrayList arrayList = ox3Var.n;
        ArrayList arrayList2 = ox3Var.h;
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

    @Override // aa9
    public final int d(int i) {
        ox3 ox3Var = this.s;
        ArrayList arrayList = ox3Var.h;
        if (i == 0) {
            return 0;
        }
        int i2 = i - 1;
        if (!arrayList.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2 -= arrayList.size();
        }
        return (ox3Var.n.isEmpty() || arrayList.isEmpty() || !TextUtils.isEmpty(this.e) || i2 != 0) ? 2 : 1;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new ja9(-1, (int) this.s.r.r1));
            return;
        }
        if (i2 == 2) {
            by2 by2Var = (by2) view;
            Object E = E(i);
            if (!(E instanceof TLRPC.Document)) {
                if (E instanceof TLRPC.BotInlineResult) {
                    by2Var.e((TLRPC.BotInlineResult) E, this.f, true, false, false, true);
                }
            } else {
                TLRPC.Document document = (TLRPC.Document) E;
                by2Var.getClass();
                by2Var.d(0, "gif" + document, document);
            }
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        ox3 ox3Var = this.s;
        if (i == 0) {
            view = new View(ox3Var.getContext());
        } else if (i == 1) {
            Context context = ox3Var.getContext();
            fy3 fy3Var = ox3Var.r;
            int i2 = fy3.C1;
            q6b q6bVar = new q6b(context, false, false, fy3Var.J0, false);
            q6bVar.a(0, nd6.M0(2131750767, null));
            ja9 ja9Var = new ja9(-1, -2);
            ((ViewGroup.MarginLayoutParams) ja9Var).topMargin = hm.L(2.5f);
            ((ViewGroup.MarginLayoutParams) ja9Var).bottomMargin = hm.L(5.5f);
            q6bVar.setLayoutParams(ja9Var);
            view = q6bVar;
        } else {
            by2 by2Var = new by2(ox3Var.getContext());
            by2Var.getPhotoImage().m0(7);
            if (by2Var.e0 == null) {
                v51 v51Var = new v51(by2Var, 1.0f, 3.0f);
                v51Var.e = (byte) 120;
                by2Var.e0 = v51Var;
            }
            by2Var.setIsKeyboard(true);
            by2Var.setCanPreviewGif(true);
            view = by2Var;
        }
        return new e99(view);
    }
}
