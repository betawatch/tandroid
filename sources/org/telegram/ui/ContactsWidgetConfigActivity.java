package org.telegram.ui;

import android.content.Intent;
import android.os.Bundle;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
            vd4.l(10, "onlySelect", "dialogsType", true).putBoolean("allowSwitchAccount", true);
            gv3 gv3Var = new gv3(1, this.I);
            gv3Var.H = new ql2(this, (byte) 3);
            if (pm.S1()) {
                if (this.d.getFragmentStack().isEmpty()) {
                    this.d.b(-1, gv3Var);
                }
            } else if (this.c.getFragmentStack().isEmpty()) {
                this.c.b(-1, gv3Var);
            }
            if (!pm.S1()) {
                this.e.setVisibility(8);
            }
            this.c.e0();
            if (pm.S1()) {
                this.d.e0();
            }
            intent.setAction(null);
        }
    }
}
