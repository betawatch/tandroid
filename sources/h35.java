// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_resolveUsername;
import org.telegram.tlgen.TLMethod_messages_getInlineBotResults;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class h35 extends to9 {
    public boolean d;
    public String f;
    public String h;
    public TLRPC.User n;
    public boolean r;
    public final /* synthetic */ i35 x;
    public final ArrayList c = new ArrayList();
    public int e = -1;
    public final ColorDrawable s = new ColorDrawable(285212671);
    public final dp4 w = new dp4(this, (byte) 18);

    public h35(i35 i35Var) {
        this.x = i35Var;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    public final void E() {
        int i = this.x.a;
        if (this.d) {
            return;
        }
        this.d = true;
        F(true);
        pq7 v1 = pq7.v1(i);
        String str = v1.v3;
        if (this.n == null) {
            TLObject f2 = v1.f2(str);
            if (f2 instanceof TLRPC.User) {
                this.n = (TLRPC.User) f2;
            }
        }
        if (this.n == null) {
            if (this.r) {
                return;
            }
            TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
            tLMethod_contacts_resolveUsername.username = str;
            this.e = ConnectionsManager.getInstance(i).sendRequest(tLMethod_contacts_resolveUsername, new q34(this, v1, (byte) 8));
            return;
        }
        TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
        tLMethod_messages_getInlineBotResults.bot = v1.t1(this.n);
        String str2 = this.f;
        if (str2 == null) {
            str2 = "";
        }
        tLMethod_messages_getInlineBotResults.query = str2;
        tLMethod_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        String str3 = this.h;
        String str4 = str3 != null ? str3 : "";
        tLMethod_messages_getInlineBotResults.offset = str4;
        this.e = ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getInlineBotResults, new vb1((byte) 4, this, TextUtils.isEmpty(str4)));
    }

    public abstract void F(boolean z);

    @Override // zo9
    public final int b() {
        return this.c.size();
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        yg0 yg0Var = (yg0) vp9Var.a;
        TLObject tLObject = (TLObject) this.c.get(i);
        boolean z = tLObject instanceof TLRPC.Document;
        ColorDrawable colorDrawable = this.s;
        if (z) {
            yg0Var.m(xz5.b((TLRPC.Document) tLObject), "200_200", colorDrawable, null);
            return;
        }
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.Photo photo = (TLRPC.Photo) tLObject;
            yg0Var.m(xz5.i(ok4.y(photo.sizes, j38.q5, false, null, false), photo), "200_200", colorDrawable, null);
        } else {
            if (!(tLObject instanceof TLRPC.BotInlineResult)) {
                yg0Var.c();
                return;
            }
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) tLObject;
            TLRPC.WebDocument webDocument = botInlineResult.thumb;
            if (webDocument != null) {
                yg0Var.m(xz5.g(webDocument.url), "200_200", colorDrawable, botInlineResult);
            } else {
                yg0Var.c();
            }
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        return new eo9(new g35(this.x.getContext(), (byte) 0));
    }
}
