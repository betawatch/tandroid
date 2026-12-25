package org.telegram.ui;

import android.content.Intent;
import android.os.Bundle;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
            pl4.k(10, "onlySelect", "dialogsType", true).putBoolean("allowSwitchAccount", true);
            m14 m14Var = new m14(1, this.I);
            m14Var.H = new uq2(this, (byte) 3);
            if (cn.S1()) {
                if (this.d.getFragmentStack().isEmpty()) {
                    this.d.b(-1, m14Var);
                }
            } else if (this.c.getFragmentStack().isEmpty()) {
                this.c.b(-1, m14Var);
            }
            if (!cn.S1()) {
                this.e.setVisibility(8);
            }
            this.c.e0();
            if (cn.S1()) {
                this.d.e0();
            }
            intent.setAction(null);
        }
    }
}
