package org.telegram.ui;

import android.content.Intent;
import android.os.Bundle;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
            se4.j(10, "onlySelect", "dialogsType", true).putBoolean("allowSwitchAccount", true);
            ev3 ev3Var = new ev3(1, this.F);
            ev3Var.E = new hu2(this, (byte) 1);
            if (hl.P1()) {
                if (this.d.getFragmentStack().isEmpty()) {
                    this.d.b(-1, ev3Var);
                }
            } else if (this.c.getFragmentStack().isEmpty()) {
                this.c.b(-1, ev3Var);
            }
            if (!hl.P1()) {
                this.e.setVisibility(8);
            }
            this.c.e0();
            if (hl.P1()) {
                this.d.e0();
            }
            intent.setAction(null);
        }
    }
}
