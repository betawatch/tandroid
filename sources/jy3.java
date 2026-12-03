// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jy3 extends kc9 {
    public String e;
    public TLRPC.User f;
    public String h;
    public boolean n;
    public final /* synthetic */ ly3 s;
    public final xx3 c = new xx3((Object) this, (byte) 1);
    public int d = -1;
    public boolean r = false;

    public jy3(ly3 ly3Var) {
        this.s = ly3Var;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return od9Var.f == 2;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        ly3 ly3Var = this.s;
        ArrayList arrayList = ly3Var.n;
        ArrayList arrayList2 = ly3Var.h;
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
        ly3 ly3Var = this.s;
        cz3 cz3Var = ly3Var.r;
        if (this.r) {
            return;
        }
        this.r = true;
        ly3Var.d.c(true);
        if (this.d >= 0) {
            int i = cz3.y1;
            ConnectionsManager.getInstance(cz3Var.a).cancelRequest(this.d, true);
            this.d = -1;
        }
        if (this.f == null) {
            int i2 = cz3.y1;
            TLObject c2 = yg7.s1(cz3Var.a).c2(yg7.s1(cz3Var.a).p3);
            if (c2 instanceof TLRPC.User) {
                this.f = (TLRPC.User) c2;
            }
        }
        if (this.f == null) {
            if (this.n) {
                return;
            }
            TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
            int i3 = cz3.y1;
            tL_contacts_resolveUsername.username = yg7.s1(cz3Var.a).p3;
            this.d = ConnectionsManager.getInstance(cz3Var.a).sendRequest(tL_contacts_resolveUsername, new ff(this, (byte) 22));
            return;
        }
        TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
        int i4 = cz3.y1;
        tL_messages_getInlineBotResults.bot = yg7.s1(cz3Var.a).q1(this.f);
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
        oj7.a0(cz3Var.a).N(str3, new tj1(this, isEmpty, tL_messages_getInlineBotResults, str3));
    }

    public final void G(String str) {
        ly3 ly3Var = this.s;
        vy3 vy3Var = ly3Var.d;
        if (!TextUtils.equals(this.e, str)) {
            if (this.d != -1) {
                cz3 cz3Var = ly3Var.r;
                int i = cz3.y1;
                ConnectionsManager.getInstance(cz3Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            this.r = false;
            this.h = "";
        }
        boolean isEmpty = TextUtils.isEmpty(this.e);
        this.e = str;
        xx3 xx3Var = this.c;
        ol.r(xx3Var);
        if (TextUtils.isEmpty(str)) {
            ly3Var.n.clear();
            vy3Var.c(false);
            f();
        } else {
            if (isEmpty) {
                f();
            }
            vy3Var.c(true);
            ol.e3(xx3Var, 1500L);
        }
    }

    public final void H(boolean z) {
        ly3 ly3Var = this.s;
        ArrayList arrayList = ly3Var.h;
        arrayList.clear();
        cz3 cz3Var = ly3Var.r;
        int i = cz3.y1;
        arrayList.addAll(new ArrayList(gw6.d0(cz3Var.a).j0));
        if (z) {
            f();
        }
    }

    @Override // rc9
    public final int b() {
        ly3 ly3Var = this.s;
        ArrayList arrayList = ly3Var.n;
        ArrayList arrayList2 = ly3Var.h;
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

    @Override // rc9
    public final int d(int i) {
        ly3 ly3Var = this.s;
        ArrayList arrayList = ly3Var.h;
        if (i == 0) {
            return 0;
        }
        int i2 = i - 1;
        if (!arrayList.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2 -= arrayList.size();
        }
        return (ly3Var.n.isEmpty() || arrayList.isEmpty() || !TextUtils.isEmpty(this.e) || i2 != 0) ? 2 : 1;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new ad9(-1, (int) this.s.r.n1));
            return;
        }
        if (i2 == 2) {
            sy2 sy2Var = (sy2) view;
            Object E = E(i);
            if (!(E instanceof TLRPC.Document)) {
                if (E instanceof TLRPC.BotInlineResult) {
                    sy2Var.e((TLRPC.BotInlineResult) E, this.f, true, false, false, true);
                }
            } else {
                TLRPC.Document document = (TLRPC.Document) E;
                sy2Var.getClass();
                sy2Var.d(0, "gif" + document, document);
            }
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        ly3 ly3Var = this.s;
        if (i == 0) {
            view = new View(ly3Var.getContext());
        } else if (i == 1) {
            Context context = ly3Var.getContext();
            cz3 cz3Var = ly3Var.r;
            int i2 = cz3.y1;
            n9b n9bVar = new n9b(context, false, false, cz3Var.H0, false);
            n9bVar.a(0, of6.M0(2131750791, null));
            ad9 ad9Var = new ad9(-1, -2);
            ((ViewGroup.MarginLayoutParams) ad9Var).topMargin = ol.M(2.5f);
            ((ViewGroup.MarginLayoutParams) ad9Var).bottomMargin = ol.M(5.5f);
            n9bVar.setLayoutParams(ad9Var);
            view = n9bVar;
        } else {
            sy2 sy2Var = new sy2(ly3Var.getContext());
            sy2Var.getPhotoImage().m0(7);
            if (sy2Var.e0 == null) {
                t51 t51Var = new t51(sy2Var, 1.0f, 3.0f);
                t51Var.e = (byte) 120;
                sy2Var.e0 = t51Var;
            }
            sy2Var.setIsKeyboard(true);
            sy2Var.setCanPreviewGif(true);
            view = sy2Var;
        }
        return new vb9(view);
    }
}
