// default package

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ny9 extends d6 {
    public final /* synthetic */ uy9 a;

    public ny9(uy9 uy9Var) {
        this.a = uy9Var;
    }

    @Override // d6
    public final void b(int i) {
        final uy9 uy9Var = this.a;
        te2 te2Var = uy9Var.c;
        uy9Var.j();
        if (i == -1) {
            uy9Var.onBackPressed();
            return;
        }
        final byte b = 1;
        if (i == 1) {
            yy9.g(uy9Var.a);
            return;
        }
        if (i == 9) {
            uy9Var.f();
            return;
        }
        final byte b2 = 0;
        if (i == 10) {
            AlertDialog$Builder c = uy9Var.c();
            ce ceVar = c.a;
            ceVar.S = jh6.M0(ve2.W(uy9Var.d) ? 2131743024 : 2131742891, null);
            TLRPC.Chat chat = uy9Var.d;
            final EditTextBoldCursor d = uy9Var.d(c, chat != null ? chat.title : "");
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(te2Var.b.title)) {
                d.setText(te2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(jh6.M0(2131745602, null), new ud() { // from class: gy9
                @Override // ud
                public final void p(ce ceVar2, int i2) {
                    byte b3 = b;
                    EditTextBoldCursor editTextBoldCursor = d;
                    uy9 uy9Var2 = uy9Var;
                    switch (b3) {
                        case 0:
                            am.w1(editTextBoldCursor);
                            uy9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            uy9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                break;
                            }
                            break;
                        default:
                            am.w1(editTextBoldCursor);
                            uy9Var2.c.z(editTextBoldCursor.getText().toString());
                            break;
                    }
                }
            });
            c.g(jh6.M0(2131752564, null), new nh4(d, (byte) 4));
            ceVar.setOnShowListener(new ph4(d, (byte) 2));
            d.setOnEditorActionListener(new iy9(ceVar, b2));
            uy9.o(ceVar);
            return;
        }
        if (i != 11) {
            if (i == 12) {
                AlertDialog$Builder c2 = uy9Var.c();
                ce ceVar2 = c2.a;
                boolean W = ve2.W(uy9Var.d);
                ceVar2.S = jh6.M0(W ? 2131743053 : 2131742952, null);
                ceVar2.U = jh6.M0(W ? 2131743054 : 2131742953, null);
                c2.j(jh6.M0(2131742954, null), new hy9(uy9Var));
                c2.g(jh6.M0(2131752564, null), null);
                uy9.o(ceVar2);
                View d2 = ceVar2.d(-1);
                if (d2 instanceof TextView) {
                    ((TextView) d2).setTextColor(jwb.x0(null, jwb.kh, false));
                    return;
                }
                return;
            }
            return;
        }
        AlertDialog$Builder c3 = uy9Var.c();
        ce ceVar3 = c3.a;
        if (te2Var.w) {
            boolean z = te2Var.b.record_video_active;
            ceVar3.S = jh6.M0(2131742892, null);
            ceVar3.U = jh6.M0(ve2.W(uy9Var.d) ? 2131743025 : 2131742893, null);
            c3.j(jh6.M0(2131744417, null), new c61((byte) 13, uy9Var, z));
            c3.g(jh6.M0(2131752564, null), null);
            uy9.o(ceVar3);
            return;
        }
        ceVar3.S = jh6.M0(2131742897, null);
        ceVar3.U = jh6.M0(2131742899, null);
        final EditTextBoldCursor d3 = uy9Var.d(c3, jh6.M0(2131742914, null));
        c3.j(jh6.M0(2131744491, null), new ud() { // from class: gy9
            @Override // ud
            public final void p(ce ceVar22, int i2) {
                byte b3 = b2;
                EditTextBoldCursor editTextBoldCursor = d3;
                uy9 uy9Var2 = uy9Var;
                switch (b3) {
                    case 0:
                        am.w1(editTextBoldCursor);
                        uy9Var2.c.C(2, editTextBoldCursor.getText().toString());
                        uy9Var2.J.j(100, 0L, null);
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().playStartRecordSound();
                            break;
                        }
                        break;
                    default:
                        am.w1(editTextBoldCursor);
                        uy9Var2.c.z(editTextBoldCursor.getText().toString());
                        break;
                }
            }
        });
        c3.g(jh6.M0(2131752564, null), new nh4(d3, (byte) 3));
        ceVar3.setOnShowListener(new ph4(d3, (byte) 2));
        d3.setOnEditorActionListener(new iy9(ceVar3, b2));
        uy9.o(ceVar3);
    }
}
