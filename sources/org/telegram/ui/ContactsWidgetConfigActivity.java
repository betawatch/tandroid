package org.telegram.ui;

import android.content.Intent;
import android.os.Bundle;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
            io4.j(10, "onlySelect", "dialogsType", true).putBoolean("allowSwitchAccount", true);
            tx3 tx3Var = new tx3(1, this.F);
            tx3Var.E = new ow2(this, (byte) 1);
            if (bm.R1()) {
                if (this.d.getFragmentStack().isEmpty()) {
                    this.d.b(-1, tx3Var);
                }
            } else if (this.c.getFragmentStack().isEmpty()) {
                this.c.b(-1, tx3Var);
            }
            if (!bm.R1()) {
                this.e.setVisibility(8);
            }
            this.c.d0();
            if (bm.R1()) {
                this.d.d0();
            }
            intent.setAction(null);
        }
    }
}
