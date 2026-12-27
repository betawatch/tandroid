package org.telegram.ui;

import android.content.Intent;
import android.os.Bundle;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class ContactsWidgetConfigActivity extends ExternalActionActivity {
    public static final /* synthetic */ int J = 0;
    public int I = 0;

    @Override // org.telegram.ui.ExternalActionActivity
    public final void d(Intent intent, boolean z, boolean z2, boolean z3, int i, int i2) {
        if (c(intent, z, z2, z3, i, i2)) {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                this.I = extras.getInt("appWidgetId", 0);
            }
            if (this.I == 0) {
                finish();
                return;
            }
            kl4.k(10, "onlySelect", "dialogsType", true).putBoolean("allowSwitchAccount", true);
            j14 j14Var = new j14(1, this.I);
            j14Var.H = new oq2(this, (byte) 3);
            if (an.S1()) {
                if (this.d.getFragmentStack().isEmpty()) {
                    this.d.b(-1, j14Var);
                }
            } else if (this.c.getFragmentStack().isEmpty()) {
                this.c.b(-1, j14Var);
            }
            if (!an.S1()) {
                this.e.setVisibility(8);
            }
            this.c.e0();
            if (an.S1()) {
                this.d.e0();
            }
            intent.setAction(null);
        }
    }
}
