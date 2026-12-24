package org.telegram.ui;

import android.content.Intent;
import android.os.Bundle;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
            ho4.j(10, "onlySelect", "dialogsType", true).putBoolean("allowSwitchAccount", true);
            vx3 vx3Var = new vx3(1, this.F);
            vx3Var.E = new uv2(this, (byte) 2);
            if (bm.S1()) {
                if (this.d.getFragmentStack().isEmpty()) {
                    this.d.b(-1, vx3Var);
                }
            } else if (this.c.getFragmentStack().isEmpty()) {
                this.c.b(-1, vx3Var);
            }
            if (!bm.S1()) {
                this.e.setVisibility(8);
            }
            this.c.d0();
            if (bm.S1()) {
                this.d.d0();
            }
            intent.setAction(null);
        }
    }
}
