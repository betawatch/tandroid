// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import java.util.ArrayList;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class td0 extends d01 {
    public final /* synthetic */ byte k1 = 1;
    public e l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td0(ge0 ge0Var, Activity activity) {
        super(activity, true);
        this.l1 = ge0Var;
    }

    @Override // d01
    public final boolean A() {
        switch (this.k1) {
            case 1:
                return false;
            default:
                return super.A();
        }
    }

    @Override // d01
    public final void C() {
        switch (this.k1) {
            case 0:
                super.C();
                ge0 ge0Var = (ge0) this.l1;
                an.a3(ge0Var.getParentActivity(), ge0Var.getClassGuid());
                ge0Var.U = null;
                break;
            default:
                super.C();
                break;
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        switch (this.k1) {
            case 0:
                super.dismiss();
                ge0 ge0Var = (ge0) this.l1;
                ge0Var.M.I1(ge0Var.h0);
                ge0Var.f = true;
                ge0Var.fragmentView.invalidate();
                ge0Var.e.animate().setListener(new g0(this, (byte) 19)).alpha(0.0f).setDuration(200L).start();
                break;
            default:
                super.dismiss();
                FilesMigrationService.e = null;
                break;
        }
    }

    @Override // d01
    public final boolean z() {
        switch (this.k1) {
            case 1:
                return false;
            default:
                return super.z();
        }
    }

    public final void z0() {
        Activity parentActivity = ((zp3) this.l1).getParentActivity();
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

    public /* synthetic */ td0(Context context, boolean z) {
        super(context, z);
    }
}
