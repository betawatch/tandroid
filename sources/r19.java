// default package

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class r19 extends ClickableSpan {
    public final /* synthetic */ a4d a;
    public final /* synthetic */ String b;
    public final /* synthetic */ z19 c;

    public r19(z19 z19Var, a4d a4dVar, String str) {
        this.c = z19Var;
        this.a = a4dVar;
        this.b = str;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        a4d a4dVar = this.a;
        boolean z = a4dVar.editable;
        ProfileActivity profileActivity = this.c.e;
        if (!z) {
            if (profileActivity.x5 != this) {
                profileActivity.T3(this);
                mxd mxdVar = new mxd();
                s5c s5cVar = new s5c();
                s5cVar.username = a4dVar.username;
                mxdVar.collectible = s5cVar;
                profileActivity.getConnectionsManager().bindRequestToGuid(profileActivity.getConnectionsManager().sendRequest(mxdVar, new se7(this, a4dVar, (byte) 18)), profileActivity.getClassGuid());
                return;
            }
            return;
        }
        profileActivity.T3(null);
        String str = profileActivity.getMessagesController().S2 + "/" + this.b;
        bxb bxbVar = profileActivity.I2;
        if (bxbVar == null || !bxbVar.noforwards) {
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
