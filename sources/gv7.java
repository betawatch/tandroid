// default package

import android.view.View;
import org.telegram.ui.NotificationsSettingsActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gv7 implements gb9, te {
    public final /* synthetic */ NotificationsSettingsActivity a;

    public /* synthetic */ gv7(NotificationsSettingsActivity notificationsSettingsActivity) {
        this.a = notificationsSettingsActivity;
    }

    @Override // gb9
    public final void e(float f, float f2, int i, View view) {
        this.a.H0(f, i, view);
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        this.a.J0();
    }

    @Override // gb9
    public final boolean u(View view) {
        return false;
    }

    @Override // gb9
    public final void o(View view, float f, float f2) {
    }
}
