package org.telegram.ui;

import android.content.Intent;
import android.os.Bundle;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
            en4.j(10, "onlySelect", "dialogsType", true).putBoolean("allowSwitchAccount", true);
            ww3 ww3Var = new ww3(1, this.F);
            ww3Var.E = new ev2(this, (byte) 2);
            if (pl.Q1()) {
                if (this.d.getFragmentStack().isEmpty()) {
                    this.d.b(-1, ww3Var);
                }
            } else if (this.c.getFragmentStack().isEmpty()) {
                this.c.b(-1, ww3Var);
            }
            if (!pl.Q1()) {
                this.e.setVisibility(8);
            }
            this.c.e0();
            if (pl.Q1()) {
                this.d.e0();
            }
            intent.setAction(null);
        }
    }
}
