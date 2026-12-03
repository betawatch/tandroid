package org.telegram.ui;

import android.content.Intent;
import android.os.Bundle;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
            ig4.j(10, "onlySelect", "dialogsType", true).putBoolean("allowSwitchAccount", true);
            vw3 vw3Var = new vw3(1, this.F);
            vw3Var.E = new dv2(this, (byte) 2);
            if (ol.P1()) {
                if (this.d.getFragmentStack().isEmpty()) {
                    this.d.b(-1, vw3Var);
                }
            } else if (this.c.getFragmentStack().isEmpty()) {
                this.c.b(-1, vw3Var);
            }
            if (!ol.P1()) {
                this.e.setVisibility(8);
            }
            this.c.e0();
            if (ol.P1()) {
                this.d.e0();
            }
            intent.setAction(null);
        }
    }
}
