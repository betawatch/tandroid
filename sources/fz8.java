// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.graphics.RectF;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fz8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;
    public final /* synthetic */ k2d c;

    public /* synthetic */ fz8(ProfileActivity profileActivity, k2d k2dVar, byte b) {
        this.a = b;
        this.b = profileActivity;
        this.c = k2dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = this.b;
                k2d k2dVar = this.c;
                RectF rectF = ProfileActivity.o7;
                profileActivity.presentFragment(yv1.ra(k2dVar.id));
                break;
            case 1:
                ProfileActivity profileActivity2 = this.b;
                k2d k2dVar2 = this.c;
                RectF rectF2 = ProfileActivity.o7;
                if (profileActivity2.getParentActivity() != null) {
                    l2d l2dVar = profileActivity2.z2;
                    ulf.m(k2dVar2, false, l2dVar != null && l2dVar.video_calls_available, profileActivity2.getParentActivity(), profileActivity2.z2, profileActivity2.getAccountInstance());
                    break;
                }
                break;
            case 2:
                ProfileActivity profileActivity3 = this.b;
                k2d k2dVar3 = this.c;
                RectF rectF3 = ProfileActivity.o7;
                if (profileActivity3.getParentActivity() != null) {
                    l2d l2dVar2 = profileActivity3.z2;
                    ulf.m(k2dVar3, true, l2dVar2 != null && l2dVar2.video_calls_available, profileActivity3.getParentActivity(), profileActivity3.z2, profileActivity3.getAccountInstance());
                    break;
                }
                break;
            case 3:
                ProfileActivity profileActivity4 = this.b;
                k2d k2dVar4 = this.c;
                RectF rectF4 = ProfileActivity.o7;
                try {
                    Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:+" + k2dVar4.phone));
                    intent.addFlags(TLObject.FLAG_28);
                    profileActivity4.getParentActivity().startActivityForResult(intent, 500);
                    break;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            default:
                ProfileActivity profileActivity5 = this.b;
                k2d k2dVar5 = this.c;
                RectF rectF5 = ProfileActivity.o7;
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", "+" + k2dVar5.phone));
                    if (nm.H3()) {
                        v41.b0(profileActivity5).i(fj6.M0(2131746827, null)).j();
                        break;
                    }
                } catch (Exception e2) {
                    ug4.g(e2, true);
                }
                break;
        }
    }
}
