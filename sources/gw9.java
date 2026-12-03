// default package

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class gw9 extends d6 {
    public final /* synthetic */ nw9 a;

    public gw9(nw9 nw9Var) {
        this.a = nw9Var;
    }

    @Override // d6
    public final void b(int i) {
        final nw9 nw9Var = this.a;
        le2 le2Var = nw9Var.c;
        nw9Var.j();
        if (i == -1) {
            nw9Var.onBackPressed();
            return;
        }
        final byte b = 1;
        if (i == 1) {
            sw9.f(nw9Var.a);
            return;
        }
        if (i == 9) {
            nw9Var.f();
            return;
        }
        final byte b2 = 0;
        if (i == 10) {
            AlertDialog$Builder c = nw9Var.c();
            pd pdVar = c.a;
            pdVar.S = of6.M0(ne2.W(nw9Var.d) ? 2131743091 : 2131742958, null);
            TLRPC.Chat chat = nw9Var.d;
            final EditTextBoldCursor d = nw9Var.d(c, chat != null ? chat.title : "");
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(le2Var.b.title)) {
                d.setText(le2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(of6.M0(2131745661, null), new md() { // from class: zv9
                @Override // md
                public final void n(pd pdVar2, int i2) {
                    byte b3 = b;
                    EditTextBoldCursor editTextBoldCursor = d;
                    nw9 nw9Var2 = nw9Var;
                    switch (b3) {
                        case 0:
                            ol.u1(editTextBoldCursor);
                            nw9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            nw9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                break;
                            }
                            break;
                        default:
                            ol.u1(editTextBoldCursor);
                            nw9Var2.c.z(editTextBoldCursor.getText().toString());
                            break;
                    }
                }
            });
            c.g(of6.M0(2131752562, null), new vg4(d, (byte) 4));
            pdVar.setOnShowListener(new xg4(d, (byte) 2));
            d.setOnEditorActionListener(new bw9(pdVar, (byte) 0));
            nw9.o(pdVar);
            return;
        }
        if (i != 11) {
            if (i == 12) {
                AlertDialog$Builder c2 = nw9Var.c();
                pd pdVar2 = c2.a;
                boolean W = ne2.W(nw9Var.d);
                pdVar2.S = of6.M0(W ? 2131743120 : 2131743019, null);
                pdVar2.U = of6.M0(W ? 2131743121 : 2131743020, null);
                c2.j(of6.M0(2131743021, null), new aw9(nw9Var));
                c2.g(of6.M0(2131752562, null), null);
                nw9.o(pdVar2);
                View c3 = pdVar2.c(-1);
                if (c3 instanceof TextView) {
                    ((TextView) c3).setTextColor(wtb.w0(null, wtb.mh, false));
                    return;
                }
                return;
            }
            return;
        }
        AlertDialog$Builder c4 = nw9Var.c();
        pd pdVar3 = c4.a;
        if (le2Var.w) {
            boolean z = le2Var.b.record_video_active;
            pdVar3.S = of6.M0(2131742959, null);
            pdVar3.U = of6.M0(ne2.W(nw9Var.d) ? 2131743092 : 2131742960, null);
            c4.j(of6.M0(2131744484, null), new r51((byte) 13, nw9Var, z));
            c4.g(of6.M0(2131752562, null), null);
            nw9.o(pdVar3);
            return;
        }
        pdVar3.S = of6.M0(2131742964, null);
        pdVar3.U = of6.M0(2131742966, null);
        final EditTextBoldCursor d2 = nw9Var.d(c4, of6.M0(2131742981, null));
        c4.j(of6.M0(2131744558, null), new md() { // from class: zv9
            @Override // md
            public final void n(pd pdVar22, int i2) {
                byte b3 = b2;
                EditTextBoldCursor editTextBoldCursor = d2;
                nw9 nw9Var2 = nw9Var;
                switch (b3) {
                    case 0:
                        ol.u1(editTextBoldCursor);
                        nw9Var2.c.C(2, editTextBoldCursor.getText().toString());
                        nw9Var2.J.j(100, 0L, null);
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().playStartRecordSound();
                            break;
                        }
                        break;
                    default:
                        ol.u1(editTextBoldCursor);
                        nw9Var2.c.z(editTextBoldCursor.getText().toString());
                        break;
                }
            }
        });
        c4.g(of6.M0(2131752562, null), new vg4(d2, (byte) 3));
        pdVar3.setOnShowListener(new xg4(d2, (byte) 2));
        d2.setOnEditorActionListener(new bw9(pdVar3, (byte) 0));
        nw9.o(pdVar3);
    }
}
