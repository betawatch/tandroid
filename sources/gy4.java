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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public abstract class gy4 extends ai9 {
    public boolean d;
    public String f;
    public String h;
    public TLRPC.User n;
    public boolean r;
    public final /* synthetic */ hy4 x;
    public final ArrayList c = new ArrayList();
    public int e = -1;
    public final ColorDrawable s = new ColorDrawable(285212671);
    public final mn4 w = new mn4(this, (byte) 12);

    public gy4(hy4 hy4Var) {
        this.x = hy4Var;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    public final void E() {
        int i = this.x.a;
        if (this.d) {
            return;
        }
        this.d = true;
        F(true);
        pk7 u1 = pk7.u1(i);
        String str = u1.s3;
        if (this.n == null) {
            TLObject e2 = u1.e2(str);
            if (e2 instanceof TLRPC.User) {
                this.n = (TLRPC.User) e2;
            }
        }
        if (this.n == null) {
            if (this.r) {
                return;
            }
            TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
            tLMethod_contacts_resolveUsername.username = str;
            this.e = ConnectionsManager.getInstance(i).sendRequest(tLMethod_contacts_resolveUsername, new oz3(this, u1, (byte) 8));
            return;
        }
        TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
        tLMethod_messages_getInlineBotResults.bot = u1.s1(this.n);
        String str2 = this.f;
        if (str2 == null) {
            str2 = "";
        }
        tLMethod_messages_getInlineBotResults.query = str2;
        tLMethod_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        String str3 = this.h;
        String str4 = str3 != null ? str3 : "";
        tLMethod_messages_getInlineBotResults.offset = str4;
        this.e = ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getInlineBotResults, new ca1((byte) 4, this, TextUtils.isEmpty(str4)));
    }

    public abstract void F(boolean z);

    @Override // gi9
    public final int b() {
        return this.c.size();
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        mf0 mf0Var = (mf0) cj9Var.a;
        TLObject tLObject = (TLObject) this.c.get(i);
        boolean z = tLObject instanceof TLRPC.Document;
        ColorDrawable colorDrawable = this.s;
        if (z) {
            mf0Var.n(gu5.b((TLRPC.Document) tLObject), "200_200", colorDrawable, null);
            return;
        }
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.Photo photo = (TLRPC.Photo) tLObject;
            mf0Var.n(gu5.i(uf4.y(photo.sizes, xw7.q5, false, null, false), photo), "200_200", colorDrawable, null);
        } else {
            if (!(tLObject instanceof TLRPC.BotInlineResult)) {
                mf0Var.c();
                return;
            }
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) tLObject;
            TLRPC.WebDocument webDocument = botInlineResult.thumb;
            if (webDocument != null) {
                mf0Var.n(gu5.g(webDocument.url), "200_200", colorDrawable, botInlineResult);
            } else {
                mf0Var.c();
            }
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        return new lh9(new fy4(this.x.getContext(), (byte) 0));
    }
}
