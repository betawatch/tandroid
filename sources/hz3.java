// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_resolveUsername;
import org.telegram.tlgen.TLMethod_messages_getInlineBotResults;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class hz3 extends ai9 {
    public String e;
    public TLRPC.User f;
    public String h;
    public boolean n;
    public final /* synthetic */ jz3 s;
    public final uf3 c = new uf3(this, (byte) 29);
    public int d = -1;
    public boolean r = false;

    public hz3(jz3 jz3Var) {
        this.s = jz3Var;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return cj9Var.f == 2;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        jz3 jz3Var = this.s;
        ArrayList arrayList = jz3Var.n;
        ArrayList arrayList2 = jz3Var.h;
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
        jz3 jz3Var = this.s;
        b04 b04Var = jz3Var.r;
        if (this.r) {
            return;
        }
        this.r = true;
        jz3Var.d.c(true);
        if (this.d >= 0) {
            int i = b04.y1;
            ConnectionsManager.getInstance(b04Var.a).cancelRequest(this.d, true);
            this.d = -1;
        }
        if (this.f == null) {
            int i2 = b04.y1;
            TLObject e2 = pk7.u1(b04Var.a).e2(pk7.u1(b04Var.a).r3);
            if (e2 instanceof TLRPC.User) {
                this.f = (TLRPC.User) e2;
            }
        }
        if (this.f == null) {
            if (this.n) {
                return;
            }
            TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
            int i3 = b04.y1;
            tLMethod_contacts_resolveUsername.username = pk7.u1(b04Var.a).r3;
            this.d = ConnectionsManager.getInstance(b04Var.a).sendRequest(tLMethod_contacts_resolveUsername, new tf(this, (byte) 22));
            return;
        }
        TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
        int i4 = b04.y1;
        tLMethod_messages_getInlineBotResults.bot = pk7.u1(b04Var.a).s1(this.f);
        String str = this.e;
        if (str == null) {
            str = "";
        }
        tLMethod_messages_getInlineBotResults.query = str;
        boolean isEmpty = TextUtils.isEmpty(this.h);
        String str2 = this.h;
        tLMethod_messages_getInlineBotResults.offset = str2 != null ? str2 : "";
        tLMethod_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        String str3 = "gif_search_" + tLMethod_messages_getInlineBotResults.query + "_" + tLMethod_messages_getInlineBotResults.offset;
        en7.a0(b04Var.a).N(str3, new bk1(this, isEmpty, tLMethod_messages_getInlineBotResults, str3));
    }

    public final void G(String str) {
        jz3 jz3Var = this.s;
        uz3 uz3Var = jz3Var.d;
        if (!TextUtils.equals(this.e, str)) {
            if (this.d != -1) {
                b04 b04Var = jz3Var.r;
                int i = b04.y1;
                ConnectionsManager.getInstance(b04Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            this.r = false;
            this.h = "";
        }
        boolean isEmpty = TextUtils.isEmpty(this.e);
        this.e = str;
        uf3 uf3Var = this.c;
        bm.r(uf3Var);
        if (TextUtils.isEmpty(str)) {
            jz3Var.n.clear();
            uz3Var.c(false);
            f();
        } else {
            if (isEmpty) {
                f();
            }
            uz3Var.c(true);
            bm.h3(uf3Var, 1500L);
        }
    }

    public final void H(boolean z) {
        jz3 jz3Var = this.s;
        ArrayList arrayList = jz3Var.h;
        arrayList.clear();
        b04 b04Var = jz3Var.r;
        int i = b04.y1;
        arrayList.addAll(new ArrayList(uz6.e0(b04Var.a).j0));
        if (z) {
            f();
        }
    }

    @Override // gi9
    public final int b() {
        jz3 jz3Var = this.s;
        ArrayList arrayList = jz3Var.n;
        ArrayList arrayList2 = jz3Var.h;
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

    @Override // gi9
    public final int d(int i) {
        jz3 jz3Var = this.s;
        ArrayList arrayList = jz3Var.h;
        if (i == 0) {
            return 0;
        }
        int i2 = i - 1;
        if (!arrayList.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2 -= arrayList.size();
        }
        return (jz3Var.n.isEmpty() || arrayList.isEmpty() || !TextUtils.isEmpty(this.e) || i2 != 0) ? 2 : 1;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new oi9(-1, (int) this.s.r.n1));
            return;
        }
        if (i2 == 2) {
            jz2 jz2Var = (jz2) view;
            Object E = E(i);
            if (!(E instanceof TLRPC.Document)) {
                if (E instanceof TLRPC.BotInlineResult) {
                    jz2Var.e((TLRPC.BotInlineResult) E, this.f, true, false, false, true);
                }
            } else {
                TLRPC.Document document = (TLRPC.Document) E;
                jz2Var.getClass();
                jz2Var.d(0, "gif" + document, document);
            }
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        jz3 jz3Var = this.s;
        if (i == 0) {
            view = new View(jz3Var.getContext());
        } else if (i == 1) {
            Context context = jz3Var.getContext();
            b04 b04Var = jz3Var.r;
            int i2 = b04.y1;
            pfb pfbVar = new pfb(context, false, false, b04Var.H0, false);
            pfbVar.a(0, wi6.M0(2131750790, null));
            oi9 oi9Var = new oi9(-1, -2);
            ((ViewGroup.MarginLayoutParams) oi9Var).topMargin = bm.M(2.5f);
            ((ViewGroup.MarginLayoutParams) oi9Var).bottomMargin = bm.M(5.5f);
            pfbVar.setLayoutParams(oi9Var);
            view = pfbVar;
        } else {
            jz2 jz2Var = new jz2(jz3Var.getContext());
            jz2Var.getPhotoImage().k0(7);
            if (jz2Var.e0 == null) {
                b61 b61Var = new b61(jz2Var, 1.0f, 3.0f);
                b61Var.e = (byte) 120;
                jz2Var.e0 = b61Var;
            }
            jz2Var.setIsKeyboard(true);
            jz2Var.setCanPreviewGif(true);
            view = jz2Var;
        }
        return new lh9(view);
    }
}
