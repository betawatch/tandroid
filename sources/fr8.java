// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.graphics.RectF;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fr8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;
    public final /* synthetic */ w8d c;

    public /* synthetic */ fr8(ProfileActivity profileActivity, w8d w8dVar, byte b) {
        this.a = b;
        this.b = profileActivity;
        this.c = w8dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = this.b;
                w8d w8dVar = this.c;
                RectF rectF = ProfileActivity.o7;
                profileActivity.presentFragment(ku1.ra(w8dVar.id));
                break;
            case 1:
                ProfileActivity profileActivity2 = this.b;
                w8d w8dVar2 = this.c;
                RectF rectF2 = ProfileActivity.o7;
                if (profileActivity2.getParentActivity() != null) {
                    x8d x8dVar = profileActivity2.z2;
                    efi.m(w8dVar2, false, x8dVar != null && x8dVar.video_calls_available, profileActivity2.getParentActivity(), profileActivity2.z2, profileActivity2.getAccountInstance());
                    break;
                }
                break;
            case 2:
                ProfileActivity profileActivity3 = this.b;
                w8d w8dVar3 = this.c;
                RectF rectF3 = ProfileActivity.o7;
                if (profileActivity3.getParentActivity() != null) {
                    x8d x8dVar2 = profileActivity3.z2;
                    efi.m(w8dVar3, true, x8dVar2 != null && x8dVar2.video_calls_available, profileActivity3.getParentActivity(), profileActivity3.z2, profileActivity3.getAccountInstance());
                    break;
                }
                break;
            case 3:
                ProfileActivity profileActivity4 = this.b;
                w8d w8dVar4 = this.c;
                RectF rectF4 = ProfileActivity.o7;
                try {
                    Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:+" + w8dVar4.phone));
                    intent.addFlags(TLObject.FLAG_28);
                    profileActivity4.getParentActivity().startActivityForResult(intent, 500);
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            default:
                ProfileActivity profileActivity5 = this.b;
                w8d w8dVar5 = this.c;
                RectF rectF5 = ProfileActivity.o7;
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", "+" + w8dVar5.phone));
                    if (pm.H3()) {
                        d41.b0(profileActivity5).i(md6.M0(2131746827, null)).j();
                        break;
                    }
                } catch (Exception e2) {
                    xc4.g(e2, true);
                }
                break;
        }
    }
}
