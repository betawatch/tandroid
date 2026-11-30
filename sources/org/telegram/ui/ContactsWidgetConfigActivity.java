package org.telegram.ui;

import android.content.Intent;
import android.os.Bundle;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
            me4.j(10, "onlySelect", "dialogsType", true).putBoolean("allowSwitchAccount", true);
            av3 av3Var = new av3(1, this.F);
            av3Var.E = new qt2(this, (byte) 2);
            if (gl.P1()) {
                if (this.d.getFragmentStack().isEmpty()) {
                    this.d.b(-1, av3Var);
                }
            } else if (this.c.getFragmentStack().isEmpty()) {
                this.c.b(-1, av3Var);
            }
            if (!gl.P1()) {
                this.e.setVisibility(8);
            }
            this.c.e0();
            if (gl.P1()) {
                this.d.e0();
            }
            intent.setAction(null);
        }
    }
}
