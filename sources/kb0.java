// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import java.util.ArrayList;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class kb0 extends yx0 {
    public final /* synthetic */ byte h1 = 1;
    public e i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb0(yb0 yb0Var, Activity activity) {
        super(activity, true);
        this.i1 = yb0Var;
    }

    @Override // yx0
    public final boolean A() {
        switch (this.h1) {
            case 1:
                return false;
            default:
                return super.A();
        }
    }

    @Override // yx0
    public final boolean C() {
        switch (this.h1) {
            case 1:
                return false;
            default:
                return super.C();
        }
    }

    @Override // yx0
    public final void F() {
        switch (this.h1) {
            case 0:
                super.F();
                yb0 yb0Var = (yb0) this.i1;
                gl.W2(yb0Var.getParentActivity(), yb0Var.getClassGuid());
                yb0Var.T = null;
                break;
            default:
                super.F();
                break;
        }
    }

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        switch (this.h1) {
            case 0:
                super.dismiss();
                yb0 yb0Var = (yb0) this.i1;
                yb0Var.K.F1(yb0Var.Z);
                yb0Var.f = true;
                yb0Var.fragmentView.invalidate();
                yb0Var.e.animate().setListener(new h0(this, (byte) 17)).alpha(0.0f).setDuration(200L).start();
                break;
            default:
                super.dismiss();
                FilesMigrationService.e = null;
                break;
        }
    }

    public final void y0() {
        Activity parentActivity = ((yk3) this.i1).getParentActivity();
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

    public /* synthetic */ kb0(Context context, boolean z) {
        super(context, z);
    }
}
