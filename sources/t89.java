// default package

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class t89 extends ClickableSpan {
    public final /* synthetic */ cgc a;
    public final /* synthetic */ String b;
    public final /* synthetic */ b99 c;

    public t89(b99 b99Var, cgc cgcVar, String str) {
        this.c = b99Var;
        this.a = cgcVar;
        this.b = str;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        cgc cgcVar = this.a;
        boolean z = cgcVar.editable;
        ProfileActivity profileActivity = this.c.e;
        if (!z) {
            if (profileActivity.x5 != this) {
                profileActivity.T3(this);
                o2d o2dVar = new o2d();
                g4c g4cVar = new g4c();
                g4cVar.username = cgcVar.username;
                o2dVar.collectible = g4cVar;
                profileActivity.getConnectionsManager().bindRequestToGuid(profileActivity.getConnectionsManager().sendRequest(o2dVar, new pk7(this, cgcVar, (byte) 18)), profileActivity.getClassGuid());
                return;
            }
            return;
        }
        profileActivity.T3(null);
        String str = profileActivity.getMessagesController().S2 + "/" + this.b;
        TLRPC.Chat chat = profileActivity.I2;
        if (chat == null || !chat.noforwards) {
            an.g(str);
            profileActivity.P.j(56, 0L, null);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
        textPaint.setColor(textPaint.linkColor);
    }
}
