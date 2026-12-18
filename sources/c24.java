// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class c24 extends an9 {
    public String e;
    public TLRPC.User f;
    public String h;
    public boolean n;
    public final /* synthetic */ e24 s;
    public final b24 c = new b24((Object) this, (byte) 0);
    public int d = -1;
    public boolean r = false;

    public c24(e24 e24Var) {
        this.s = e24Var;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return co9Var.f == 2;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        e24 e24Var = this.s;
        ArrayList arrayList = e24Var.n;
        ArrayList arrayList2 = e24Var.h;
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
        e24 e24Var = this.s;
        v24 v24Var = e24Var.r;
        if (this.r) {
            return;
        }
        this.r = true;
        e24Var.d.c(true);
        if (this.d >= 0) {
            int i = v24.B1;
            ConnectionsManager.getInstance(v24Var.a).cancelRequest(this.d, true);
            this.d = -1;
        }
        if (this.f == null) {
            int i2 = v24.B1;
            TLObject c2 = ep7.s1(v24Var.a).c2(ep7.s1(v24Var.a).u3);
            if (c2 instanceof TLRPC.User) {
                this.f = (TLRPC.User) c2;
            }
        }
        if (this.f == null) {
            if (this.n) {
                return;
            }
            TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
            int i3 = v24.B1;
            tL_contacts_resolveUsername.username = ep7.s1(v24Var.a).u3;
            this.d = ConnectionsManager.getInstance(v24Var.a).sendRequest(tL_contacts_resolveUsername, new uf(this, (byte) 22));
            return;
        }
        TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
        int i4 = v24.B1;
        tL_messages_getInlineBotResults.bot = ep7.s1(v24Var.a).q1(this.f);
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
        sr7.a0(v24Var.a).N(str3, new al1(this, isEmpty, tL_messages_getInlineBotResults, str3));
    }

    public final void G(String str) {
        e24 e24Var = this.s;
        o24 o24Var = e24Var.d;
        if (!TextUtils.equals(this.e, str)) {
            if (this.d != -1) {
                v24 v24Var = e24Var.r;
                int i = v24.B1;
                ConnectionsManager.getInstance(v24Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            this.r = false;
            this.h = "";
        }
        boolean isEmpty = TextUtils.isEmpty(this.e);
        this.e = str;
        b24 b24Var = this.c;
        cm.r(b24Var);
        if (TextUtils.isEmpty(str)) {
            e24Var.n.clear();
            o24Var.c(false);
            f();
        } else {
            if (isEmpty) {
                f();
            }
            o24Var.c(true);
            cm.g3(b24Var, 1500L);
        }
    }

    public final void H(boolean z) {
        e24 e24Var = this.s;
        ArrayList arrayList = e24Var.h;
        arrayList.clear();
        v24 v24Var = e24Var.r;
        int i = v24.B1;
        arrayList.addAll(new ArrayList(l47.d0(v24Var.a).m0));
        if (z) {
            f();
        }
    }

    @Override // gn9
    public final int b() {
        e24 e24Var = this.s;
        ArrayList arrayList = e24Var.n;
        ArrayList arrayList2 = e24Var.h;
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

    @Override // gn9
    public final int d(int i) {
        e24 e24Var = this.s;
        ArrayList arrayList = e24Var.h;
        if (i == 0) {
            return 0;
        }
        int i2 = i - 1;
        if (!arrayList.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2 -= arrayList.size();
        }
        return (e24Var.n.isEmpty() || arrayList.isEmpty() || !TextUtils.isEmpty(this.e) || i2 != 0) ? 2 : 1;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new on9(-1, (int) this.s.r.q1));
            return;
        }
        if (i2 == 2) {
            r03 r03Var = (r03) view;
            Object E = E(i);
            if (!(E instanceof TLRPC.Document)) {
                if (E instanceof TLRPC.BotInlineResult) {
                    r03Var.e((TLRPC.BotInlineResult) E, this.f, true, false, false, true);
                }
            } else {
                TLRPC.Document document = (TLRPC.Document) E;
                r03Var.getClass();
                r03Var.d(0, "gif" + document, document);
            }
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        e24 e24Var = this.s;
        if (i == 0) {
            view = new View(e24Var.getContext());
        } else if (i == 1) {
            Context context = e24Var.getContext();
            v24 v24Var = e24Var.r;
            int i2 = v24.B1;
            mlb mlbVar = new mlb(context, false, false, v24Var.K0, false);
            mlbVar.a(0, on6.M0(2131750793, null));
            on9 on9Var = new on9(-1, -2);
            ((ViewGroup.MarginLayoutParams) on9Var).topMargin = cm.M(2.5f);
            ((ViewGroup.MarginLayoutParams) on9Var).bottomMargin = cm.M(5.5f);
            mlbVar.setLayoutParams(on9Var);
            view = mlbVar;
        } else {
            r03 r03Var = new r03(e24Var.getContext());
            r03Var.getPhotoImage().l0(7);
            if (r03Var.h0 == null) {
                v61 v61Var = new v61(r03Var, 1.0f, 3.0f);
                v61Var.e = (byte) 120;
                r03Var.h0 = v61Var;
            }
            r03Var.setIsKeyboard(true);
            r03Var.setCanPreviewGif(true);
            view = r03Var;
        }
        return new lm9(view);
    }
}
