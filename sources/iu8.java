// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.graphics.RectF;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class iu8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;
    public final /* synthetic */ s8d c;

    public /* synthetic */ iu8(ProfileActivity profileActivity, s8d s8dVar, byte b) {
        this.a = b;
        this.b = profileActivity;
        this.c = s8dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = this.b;
                s8d s8dVar = this.c;
                RectF rectF = ProfileActivity.o7;
                profileActivity.presentFragment(wu1.ra(s8dVar.id));
                break;
            case 1:
                ProfileActivity profileActivity2 = this.b;
                s8d s8dVar2 = this.c;
                RectF rectF2 = ProfileActivity.o7;
                if (profileActivity2.getParentActivity() != null) {
                    t8d t8dVar = profileActivity2.z2;
                    pei.m(s8dVar2, false, t8dVar != null && t8dVar.video_calls_available, profileActivity2.getParentActivity(), profileActivity2.z2, profileActivity2.getAccountInstance());
                    break;
                }
                break;
            case 2:
                ProfileActivity profileActivity3 = this.b;
                s8d s8dVar3 = this.c;
                RectF rectF3 = ProfileActivity.o7;
                if (profileActivity3.getParentActivity() != null) {
                    t8d t8dVar2 = profileActivity3.z2;
                    pei.m(s8dVar3, true, t8dVar2 != null && t8dVar2.video_calls_available, profileActivity3.getParentActivity(), profileActivity3.z2, profileActivity3.getAccountInstance());
                    break;
                }
                break;
            case 3:
                ProfileActivity profileActivity4 = this.b;
                s8d s8dVar4 = this.c;
                RectF rectF4 = ProfileActivity.o7;
                try {
                    Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:+" + s8dVar4.phone));
                    intent.addFlags(TLObject.FLAG_28);
                    profileActivity4.getParentActivity().startActivityForResult(intent, 500);
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            default:
                ProfileActivity profileActivity5 = this.b;
                s8d s8dVar5 = this.c;
                RectF rectF5 = ProfileActivity.o7;
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", "+" + s8dVar5.phone));
                    if (pm.H3()) {
                        j41.b0(profileActivity5).i(rf6.M0(2131746827, null)).j();
                        break;
                    }
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
                break;
        }
    }
}
