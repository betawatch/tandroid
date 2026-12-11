package org.telegram.ui;

import android.content.Intent;
import android.os.Bundle;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class ContactsWidgetConfigActivity extends ExternalActionActivity {
    public static final /* synthetic */ int G = 0;
    public int F = 0;

    @Override // org.telegram.ui.ExternalActionActivity
    public final void d(Intent intent, boolean z, boolean z2, boolean z3, int i, int i2) {
        if (c(intent, z, z2, z3, i, i2)) {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                this.F = extras.getInt("appWidgetId", 0);
            }
            if (this.F == 0) {
                finish();
                return;
            }
            ah4.j(10, "onlySelect", "dialogsType", true).putBoolean("allowSwitchAccount", true);
            dx3 dx3Var = new dx3(1, this.F);
            dx3Var.E = new lv2(this, (byte) 2);
            if (am.R1()) {
                if (this.d.getFragmentStack().isEmpty()) {
                    this.d.b(-1, dx3Var);
                }
            } else if (this.c.getFragmentStack().isEmpty()) {
                this.c.b(-1, dx3Var);
            }
            if (!am.R1()) {
                this.e.setVisibility(8);
            }
            this.c.d0();
            if (am.R1()) {
                this.d.d0();
            }
            intent.setAction(null);
        }
    }
}
