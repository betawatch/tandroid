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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class i34 extends tn9 {
    public String e;
    public TLRPC.User f;
    public String h;
    public boolean n;
    public final /* synthetic */ k34 s;
    public final b24 c = new b24((Object) this, (byte) 5);
    public int d = -1;
    public boolean r = false;

    public i34(k34 k34Var) {
        this.s = k34Var;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return vo9Var.f == 2;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        k34 k34Var = this.s;
        ArrayList arrayList = k34Var.n;
        ArrayList arrayList2 = k34Var.h;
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
        k34 k34Var = this.s;
        b44 b44Var = k34Var.r;
        if (this.r) {
            return;
        }
        this.r = true;
        k34Var.d.c(true);
        if (this.d >= 0) {
            int i = b44.B1;
            ConnectionsManager.getInstance(b44Var.a).cancelRequest(this.d, true);
            this.d = -1;
        }
        if (this.f == null) {
            int i2 = b44.B1;
            TLObject g2 = cq7.w1(b44Var.a).g2(cq7.w1(b44Var.a).u3);
            if (g2 instanceof TLRPC.User) {
                this.f = (TLRPC.User) g2;
            }
        }
        if (this.f == null) {
            if (this.n) {
                return;
            }
            TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
            int i3 = b44.B1;
            tLMethod_contacts_resolveUsername.username = cq7.w1(b44Var.a).u3;
            this.d = ConnectionsManager.getInstance(b44Var.a).sendRequest(tLMethod_contacts_resolveUsername, new ug(this, (byte) 22));
            return;
        }
        TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
        int i4 = b44.B1;
        tLMethod_messages_getInlineBotResults.bot = cq7.w1(b44Var.a).u1(this.f);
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
        qs7.a0(b44Var.a).N(str3, new xl1(this, isEmpty, tLMethod_messages_getInlineBotResults, str3));
    }

    public final void G(String str) {
        k34 k34Var = this.s;
        u34 u34Var = k34Var.d;
        if (!TextUtils.equals(this.e, str)) {
            if (this.d != -1) {
                b44 b44Var = k34Var.r;
                int i = b44.B1;
                ConnectionsManager.getInstance(b44Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            this.r = false;
            this.h = "";
        }
        boolean isEmpty = TextUtils.isEmpty(this.e);
        this.e = str;
        b24 b24Var = this.c;
        cn.r(b24Var);
        if (TextUtils.isEmpty(str)) {
            k34Var.n.clear();
            u34Var.c(false);
            f();
        } else {
            if (isEmpty) {
                f();
            }
            u34Var.c(true);
            cn.h3(b24Var, 1500L);
        }
    }

    public final void H(boolean z) {
        k34 k34Var = this.s;
        ArrayList arrayList = k34Var.h;
        arrayList.clear();
        b44 b44Var = k34Var.r;
        int i = b44.B1;
        arrayList.addAll(new ArrayList(i57.e0(b44Var.a).m0));
        if (z) {
            f();
        }
    }

    @Override // zn9
    public final int b() {
        k34 k34Var = this.s;
        ArrayList arrayList = k34Var.n;
        ArrayList arrayList2 = k34Var.h;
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

    @Override // zn9
    public final int d(int i) {
        k34 k34Var = this.s;
        ArrayList arrayList = k34Var.h;
        if (i == 0) {
            return 0;
        }
        int i2 = i - 1;
        if (!arrayList.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2 -= arrayList.size();
        }
        return (k34Var.n.isEmpty() || arrayList.isEmpty() || !TextUtils.isEmpty(this.e) || i2 != 0) ? 2 : 1;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new ho9(-1, (int) this.s.r.q1));
            return;
        }
        if (i2 == 2) {
            r13 r13Var = (r13) view;
            Object E = E(i);
            if (!(E instanceof TLRPC.Document)) {
                if (E instanceof TLRPC.BotInlineResult) {
                    r13Var.e((TLRPC.BotInlineResult) E, this.f, true, false, false, true);
                }
            } else {
                TLRPC.Document document = (TLRPC.Document) E;
                r13Var.getClass();
                r13Var.d(0, "gif" + document, document);
            }
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        k34 k34Var = this.s;
        if (i == 0) {
            view = new View(k34Var.getContext());
        } else if (i == 1) {
            Context context = k34Var.getContext();
            b44 b44Var = k34Var.r;
            int i2 = b44.B1;
            lmb lmbVar = new lmb(context, false, false, b44Var.K0, false);
            lmbVar.a(0, uo6.M0(2131750757, null));
            ho9 ho9Var = new ho9(-1, -2);
            ((ViewGroup.MarginLayoutParams) ho9Var).topMargin = cn.M(2.5f);
            ((ViewGroup.MarginLayoutParams) ho9Var).bottomMargin = cn.M(5.5f);
            lmbVar.setLayoutParams(ho9Var);
            view = lmbVar;
        } else {
            r13 r13Var = new r13(k34Var.getContext());
            r13Var.getPhotoImage().l0(7);
            if (r13Var.h0 == null) {
                t71 t71Var = new t71(r13Var, 1.0f, 3.0f);
                t71Var.e = (byte) 120;
                r13Var.h0 = t71Var;
            }
            r13Var.setIsKeyboard(true);
            r13Var.setCanPreviewGif(true);
            view = r13Var;
        }
        return new en9(view);
    }
}
