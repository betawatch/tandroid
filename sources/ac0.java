// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import java.util.ArrayList;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ac0 extends my0 {
    public final /* synthetic */ byte l1 = 1;
    public e m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac0(oc0 oc0Var, Activity activity) {
        super(activity, true);
        this.m1 = oc0Var;
    }

    @Override // my0
    public final boolean D() {
        switch (this.l1) {
            case 1:
                return false;
            default:
                return super.D();
        }
    }

    @Override // my0
    public final boolean E() {
        switch (this.l1) {
            case 1:
                return false;
            default:
                return super.E();
        }
    }

    public final void E0() {
        Activity parentActivity = ((bl3) this.m1).getParentActivity();
        boolean z = false;
        boolean z2 = parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0;
        int i = Build.VERSION.SDK_INT;
        if ((i >= 33 && parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 && parentActivity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) || (i < 33 && parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0)) {
            z = true;
        }
        if (z && z2) {
            boolean z3 = FilesMigrationService.c;
            a.b.startService(new Intent(a.b, (Class<?>) FilesMigrationService.class));
            dismiss();
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!z) {
            if (i >= 33) {
                arrayList.add("android.permission.READ_MEDIA_IMAGES");
                arrayList.add("android.permission.READ_MEDIA_VIDEO");
                arrayList.add("android.permission.READ_MEDIA_AUDIO");
            } else {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
            }
        }
        if (!z2) {
            arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        parentActivity.requestPermissions((String[]) arrayList.toArray(new String[arrayList.size()]), 4);
    }

    @Override // my0
    public final void H() {
        switch (this.l1) {
            case 0:
                super.H();
                oc0 oc0Var = (oc0) this.m1;
                hm.V2(oc0Var.getParentActivity(), oc0Var.getClassGuid());
                oc0Var.T = null;
                break;
            default:
                super.H();
                break;
        }
    }

    @Override // my0, android.app.Dialog, android.content.DialogInterface, bh0
    public final void dismiss() {
        switch (this.l1) {
            case 0:
                super.dismiss();
                oc0 oc0Var = (oc0) this.m1;
                oc0Var.K.B1(oc0Var.Z);
                oc0Var.f = true;
                oc0Var.fragmentView.invalidate();
                oc0Var.e.animate().setListener(new h0(this, (byte) 17)).alpha(0.0f).setDuration(200L).start();
                break;
            default:
                super.dismiss();
                FilesMigrationService.e = null;
                break;
        }
    }

    public /* synthetic */ ac0(Context context, boolean z) {
        super(context, z);
    }
}
