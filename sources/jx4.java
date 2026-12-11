// default package

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class jx4 extends xe9 {
    public boolean d;
    public String f;
    public String h;
    public TLRPC.User n;
    public boolean r;
    public final /* synthetic */ kx4 x;
    public final ArrayList c = new ArrayList();
    public int e = -1;
    public final ColorDrawable s = new ColorDrawable(285212671);
    public final wk4 w = new wk4(this, (byte) 12);

    public jx4(kx4 kx4Var) {
        this.x = kx4Var;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    public final void E() {
        int i = this.x.a;
        if (this.d) {
            return;
        }
        this.d = true;
        F(true);
        li7 s1 = li7.s1(i);
        String str = s1.s3;
        if (this.n == null) {
            TLObject c2 = s1.c2(str);
            if (c2 instanceof TLRPC.User) {
                this.n = (TLRPC.User) c2;
            }
        }
        if (this.n == null) {
            if (this.r) {
                return;
            }
            TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
            tL_contacts_resolveUsername.username = str;
            this.e = ConnectionsManager.getInstance(i).sendRequest(tL_contacts_resolveUsername, new xy3(this, s1, (byte) 7));
            return;
        }
        TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
        tL_messages_getInlineBotResults.bot = s1.q1(this.n);
        String str2 = this.f;
        if (str2 == null) {
            str2 = "";
        }
        tL_messages_getInlineBotResults.query = str2;
        tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        String str3 = this.h;
        String str4 = str3 != null ? str3 : "";
        tL_messages_getInlineBotResults.offset = str4;
        this.e = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getInlineBotResults, new ca1((byte) 4, this, TextUtils.isEmpty(str4)));
    }

    public abstract void F(boolean z);

    @Override // df9
    public final int b() {
        return this.c.size();
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        lf0 lf0Var = (lf0) zf9Var.a;
        TLObject tLObject = (TLObject) this.c.get(i);
        boolean z = tLObject instanceof TLRPC.Document;
        ColorDrawable colorDrawable = this.s;
        if (z) {
            lf0Var.n(vs5.b((TLRPC.Document) tLObject), "200_200", colorDrawable, null);
            return;
        }
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.Photo photo = (TLRPC.Photo) tLObject;
            lf0Var.n(vs5.i(gf4.x(photo.sizes, ru7.q5, false, null, false), photo), "200_200", colorDrawable, null);
        } else {
            if (!(tLObject instanceof TLRPC.BotInlineResult)) {
                lf0Var.c();
                return;
            }
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) tLObject;
            TLRPC.WebDocument webDocument = botInlineResult.thumb;
            if (webDocument != null) {
                lf0Var.n(vs5.g(webDocument.url), "200_200", colorDrawable, botInlineResult);
            } else {
                lf0Var.c();
            }
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        return new ie9(new ix4(this.x.getContext(), (byte) 0));
    }
}
