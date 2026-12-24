// default package

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class oz5 extends ClickableSpan {
    public final /* synthetic */ ry0[] a;
    public final /* synthetic */ TLRPC.TL_chatInviteImporter b;

    public oz5(ry0[] ry0VarArr, TLRPC.TL_chatInviteImporter tL_chatInviteImporter) {
        this.a = ry0VarArr;
        this.b = tL_chatInviteImporter;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.a[0].dismiss();
        e T = LaunchActivity.T();
        if (T != null) {
            T.presentFragment(ProfileActivity.d3(this.b.user_id));
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
