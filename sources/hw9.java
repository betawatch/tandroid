// default package

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class hw9 extends d6 {
    public final /* synthetic */ ow9 a;

    public hw9(ow9 ow9Var) {
        this.a = ow9Var;
    }

    @Override // d6
    public final void b(int i) {
        final ow9 ow9Var = this.a;
        le2 le2Var = ow9Var.c;
        ow9Var.j();
        if (i == -1) {
            ow9Var.onBackPressed();
            return;
        }
        final byte b = 1;
        if (i == 1) {
            tw9.f(ow9Var.a);
            return;
        }
        if (i == 9) {
            ow9Var.f();
            return;
        }
        final byte b2 = 0;
        if (i == 10) {
            AlertDialog$Builder c = ow9Var.c();
            pd pdVar = c.a;
            pdVar.S = pf6.M0(ne2.W(ow9Var.d) ? 2131743091 : 2131742958, null);
            TLRPC.Chat chat = ow9Var.d;
            final EditTextBoldCursor d = ow9Var.d(c, chat != null ? chat.title : "");
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(le2Var.b.title)) {
                d.setText(le2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(pf6.M0(2131745661, null), new md() { // from class: aw9
                @Override // md
                public final void n(pd pdVar2, int i2) {
                    byte b3 = b;
                    EditTextBoldCursor editTextBoldCursor = d;
                    ow9 ow9Var2 = ow9Var;
                    switch (b3) {
                        case 0:
                            ol.u1(editTextBoldCursor);
                            ow9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            ow9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                break;
                            }
                            break;
                        default:
                            ol.u1(editTextBoldCursor);
                            ow9Var2.c.z(editTextBoldCursor.getText().toString());
                            break;
                    }
                }
            });
            c.g(pf6.M0(2131752562, null), new wg4(d, (byte) 4));
            pdVar.setOnShowListener(new yg4(d, (byte) 2));
            d.setOnEditorActionListener(new cw9(pdVar, (byte) 0));
            ow9.o(pdVar);
            return;
        }
        if (i != 11) {
            if (i == 12) {
                AlertDialog$Builder c2 = ow9Var.c();
                pd pdVar2 = c2.a;
                boolean W = ne2.W(ow9Var.d);
                pdVar2.S = pf6.M0(W ? 2131743120 : 2131743019, null);
                pdVar2.U = pf6.M0(W ? 2131743121 : 2131743020, null);
                c2.j(pf6.M0(2131743021, null), new bw9(ow9Var));
                c2.g(pf6.M0(2131752562, null), null);
                ow9.o(pdVar2);
                View c3 = pdVar2.c(-1);
                if (c3 instanceof TextView) {
                    ((TextView) c3).setTextColor(xtb.w0(null, xtb.mh, false));
                    return;
                }
                return;
            }
            return;
        }
        AlertDialog$Builder c4 = ow9Var.c();
        pd pdVar3 = c4.a;
        if (le2Var.w) {
            boolean z = le2Var.b.record_video_active;
            pdVar3.S = pf6.M0(2131742959, null);
            pdVar3.U = pf6.M0(ne2.W(ow9Var.d) ? 2131743092 : 2131742960, null);
            c4.j(pf6.M0(2131744484, null), new r51((byte) 13, ow9Var, z));
            c4.g(pf6.M0(2131752562, null), null);
            ow9.o(pdVar3);
            return;
        }
        pdVar3.S = pf6.M0(2131742964, null);
        pdVar3.U = pf6.M0(2131742966, null);
        final EditTextBoldCursor d2 = ow9Var.d(c4, pf6.M0(2131742981, null));
        c4.j(pf6.M0(2131744558, null), new md() { // from class: aw9
            @Override // md
            public final void n(pd pdVar22, int i2) {
                byte b3 = b2;
                EditTextBoldCursor editTextBoldCursor = d2;
                ow9 ow9Var2 = ow9Var;
                switch (b3) {
                    case 0:
                        ol.u1(editTextBoldCursor);
                        ow9Var2.c.C(2, editTextBoldCursor.getText().toString());
                        ow9Var2.J.j(100, 0L, null);
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().playStartRecordSound();
                            break;
                        }
                        break;
                    default:
                        ol.u1(editTextBoldCursor);
                        ow9Var2.c.z(editTextBoldCursor.getText().toString());
                        break;
                }
            }
        });
        c4.g(pf6.M0(2131752562, null), new wg4(d2, (byte) 3));
        pdVar3.setOnShowListener(new yg4(d2, (byte) 2));
        d2.setOnEditorActionListener(new cw9(pdVar3, (byte) 0));
        ow9.o(pdVar3);
    }
}
