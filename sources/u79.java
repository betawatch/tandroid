// default package

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class u79 extends ClickableSpan {
    public final /* synthetic */ uec a;
    public final /* synthetic */ String b;
    public final /* synthetic */ c89 c;

    public u79(c89 c89Var, uec uecVar, String str) {
        this.c = c89Var;
        this.a = uecVar;
        this.b = str;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        uec uecVar = this.a;
        boolean z = uecVar.editable;
        ProfileActivity profileActivity = this.c.e;
        if (!z) {
            if (profileActivity.x5 != this) {
                profileActivity.T3(this);
                g1d g1dVar = new g1d();
                z2c z2cVar = new z2c();
                z2cVar.username = uecVar.username;
                g1dVar.collectible = z2cVar;
                profileActivity.getConnectionsManager().bindRequestToGuid(profileActivity.getConnectionsManager().sendRequest(g1dVar, new tn7(this, uecVar, (byte) 17)), profileActivity.getClassGuid());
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
