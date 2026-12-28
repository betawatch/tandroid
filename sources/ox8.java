// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.graphics.RectF;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ox8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;
    public final /* synthetic */ qzc c;

    public /* synthetic */ ox8(ProfileActivity profileActivity, qzc qzcVar, byte b) {
        this.a = b;
        this.b = profileActivity;
        this.c = qzcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = this.b;
                qzc qzcVar = this.c;
                RectF rectF = ProfileActivity.o7;
                profileActivity.presentFragment(yv1.ra(qzcVar.id));
                break;
            case 1:
                ProfileActivity profileActivity2 = this.b;
                qzc qzcVar2 = this.c;
                RectF rectF2 = ProfileActivity.o7;
                if (profileActivity2.getParentActivity() != null) {
                    rzc rzcVar = profileActivity2.z2;
                    yhf.m(qzcVar2, false, rzcVar != null && rzcVar.video_calls_available, profileActivity2.getParentActivity(), profileActivity2.z2, profileActivity2.getAccountInstance());
                    break;
                }
                break;
            case 2:
                ProfileActivity profileActivity3 = this.b;
                qzc qzcVar3 = this.c;
                RectF rectF3 = ProfileActivity.o7;
                if (profileActivity3.getParentActivity() != null) {
                    rzc rzcVar2 = profileActivity3.z2;
                    yhf.m(qzcVar3, true, rzcVar2 != null && rzcVar2.video_calls_available, profileActivity3.getParentActivity(), profileActivity3.z2, profileActivity3.getAccountInstance());
                    break;
                }
                break;
            case 3:
                ProfileActivity profileActivity4 = this.b;
                qzc qzcVar4 = this.c;
                RectF rectF4 = ProfileActivity.o7;
                try {
                    Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:+" + qzcVar4.phone));
                    intent.addFlags(TLObject.FLAG_28);
                    profileActivity4.getParentActivity().startActivityForResult(intent, 500);
                    break;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            default:
                ProfileActivity profileActivity5 = this.b;
                qzc qzcVar5 = this.c;
                RectF rectF5 = ProfileActivity.o7;
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", "+" + qzcVar5.phone));
                    if (nm.H3()) {
                        u41.b0(profileActivity5).i(ki6.M0(2131746860, null)).j();
                        break;
                    }
                } catch (Exception e2) {
                    tg4.g(e2, true);
                }
                break;
        }
    }
}
