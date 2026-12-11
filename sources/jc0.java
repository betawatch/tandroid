// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import java.util.ArrayList;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class jc0 extends vy0 {
    public final /* synthetic */ byte h1 = 1;
    public e i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jc0(wc0 wc0Var, Activity activity) {
        super(activity, true);
        this.i1 = wc0Var;
    }

    @Override // vy0
    public final boolean A() {
        switch (this.h1) {
            case 1:
                return false;
            default:
                return super.A();
        }
    }

    @Override // vy0
    public final boolean B() {
        switch (this.h1) {
            case 1:
                return false;
            default:
                return super.B();
        }
    }

    @Override // vy0
    public final void E() {
        switch (this.h1) {
            case 0:
                super.E();
                wc0 wc0Var = (wc0) this.i1;
                am.Y2(wc0Var.getParentActivity(), wc0Var.getClassGuid());
                wc0Var.R = null;
                break;
            default:
                super.E();
                break;
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        switch (this.h1) {
            case 0:
                super.dismiss();
                wc0 wc0Var = (wc0) this.i1;
                wc0Var.J.G1(wc0Var.e0);
                wc0Var.f = true;
                wc0Var.fragmentView.invalidate();
                wc0Var.e.animate().setListener(new h0(this, (byte) 17)).alpha(0.0f).setDuration(200L).start();
                break;
            default:
                super.dismiss();
                FilesMigrationService.e = null;
                break;
        }
    }

    public final void y0() {
        Activity parentActivity = ((am3) this.i1).getParentActivity();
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

    public /* synthetic */ jc0(Context context, boolean z) {
        super(context, z);
    }
}
