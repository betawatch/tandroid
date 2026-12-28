// default package

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class a09 extends ClickableSpan {
    public final /* synthetic */ g1d a;
    public final /* synthetic */ String b;
    public final /* synthetic */ i09 c;

    public a09(i09 i09Var, g1d g1dVar, String str) {
        this.c = i09Var;
        this.a = g1dVar;
        this.b = str;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        g1d g1dVar = this.a;
        boolean z = g1dVar.editable;
        ProfileActivity profileActivity = this.c.e;
        if (!z) {
            if (profileActivity.x5 != this) {
                profileActivity.T3(this);
                rud rudVar = new rud();
                b3c b3cVar = new b3c();
                b3cVar.username = g1dVar.username;
                rudVar.collectible = b3cVar;
                profileActivity.getConnectionsManager().bindRequestToGuid(profileActivity.getConnectionsManager().sendRequest(rudVar, new eh7(this, g1dVar, (byte) 17)), profileActivity.getClassGuid());
                return;
            }
            return;
        }
        profileActivity.T3(null);
        String str = profileActivity.getMessagesController().S2 + "/" + this.b;
        tub tubVar = profileActivity.I2;
        if (tubVar == null || !tubVar.noforwards) {
            nm.g(str);
            profileActivity.P.j(56, 0L, null);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
        textPaint.setColor(textPaint.linkColor);
    }
}
