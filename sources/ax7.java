// default package

import android.view.View;
import org.telegram.ui.NotificationsSettingsActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ax7 implements ne9, ud {
    public final /* synthetic */ NotificationsSettingsActivity a;

    public /* synthetic */ ax7(NotificationsSettingsActivity notificationsSettingsActivity) {
        this.a = notificationsSettingsActivity;
    }

    @Override // ne9
    public final void c(float f, float f2, int i, View view) {
        this.a.A0(f, i, view);
    }

    @Override // ne9
    public final boolean o0(View view) {
        return false;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        this.a.C0();
    }

    @Override // ne9
    public final void O(View view, float f, float f2) {
    }
}
