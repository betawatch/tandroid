// default package

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class qv9 extends d6 {
    public final /* synthetic */ xv9 a;

    public qv9(xv9 xv9Var) {
        this.a = xv9Var;
    }

    @Override // d6
    public final void b(int i) {
        final xv9 xv9Var = this.a;
        yd2 yd2Var = xv9Var.c;
        xv9Var.j();
        if (i == -1) {
            xv9Var.onBackPressed();
            return;
        }
        final byte b = 1;
        if (i == 1) {
            cw9.f(xv9Var.a);
            return;
        }
        if (i == 9) {
            xv9Var.f();
            return;
        }
        final byte b2 = 0;
        if (i == 10) {
            AlertDialog$Builder c = xv9Var.c();
            hd hdVar = c.a;
            hdVar.S = ve6.M0(ae2.W(xv9Var.d) ? 2131743097 : 2131742964, null);
            TLRPC.Chat chat = xv9Var.d;
            final EditTextBoldCursor d = xv9Var.d(c, chat != null ? chat.title : "");
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(yd2Var.b.title)) {
                d.setText(yd2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(ve6.M0(2131745666, null), new ed() { // from class: jv9
                @Override // ed
                public final void r(hd hdVar2, int i2) {
                    byte b3 = b;
                    EditTextBoldCursor editTextBoldCursor = d;
                    xv9 xv9Var2 = xv9Var;
                    switch (b3) {
                        case 0:
                            gl.u1(editTextBoldCursor);
                            xv9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            xv9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                break;
                            }
                            break;
                        default:
                            gl.u1(editTextBoldCursor);
                            xv9Var2.c.z(editTextBoldCursor.getText().toString());
                            break;
                    }
                }
            });
            c.g(ve6.M0(2131752562, null), new bg4(d, (byte) 4));
            hdVar.setOnShowListener(new dg4(d, (byte) 2));
            d.setOnEditorActionListener(new lv9(hdVar, (byte) 0));
            xv9.o(hdVar);
            return;
        }
        if (i != 11) {
            if (i == 12) {
                AlertDialog$Builder c2 = xv9Var.c();
                hd hdVar2 = c2.a;
                boolean W = ae2.W(xv9Var.d);
                hdVar2.S = ve6.M0(W ? 2131743126 : 2131743025, null);
                hdVar2.U = ve6.M0(W ? 2131743127 : 2131743026, null);
                c2.j(ve6.M0(2131743027, null), new kv9(xv9Var));
                c2.g(ve6.M0(2131752562, null), null);
                xv9.o(hdVar2);
                View c3 = hdVar2.c(-1);
                if (c3 instanceof TextView) {
                    ((TextView) c3).setTextColor(ctb.w0(null, ctb.mh, false));
                    return;
                }
                return;
            }
            return;
        }
        AlertDialog$Builder c4 = xv9Var.c();
        hd hdVar3 = c4.a;
        if (yd2Var.w) {
            boolean z = yd2Var.b.record_video_active;
            hdVar3.S = ve6.M0(2131742965, null);
            hdVar3.U = ve6.M0(ae2.W(xv9Var.d) ? 2131743098 : 2131742966, null);
            c4.j(ve6.M0(2131744490, null), new f51((byte) 13, xv9Var, z));
            c4.g(ve6.M0(2131752562, null), null);
            xv9.o(hdVar3);
            return;
        }
        hdVar3.S = ve6.M0(2131742970, null);
        hdVar3.U = ve6.M0(2131742972, null);
        final EditTextBoldCursor d2 = xv9Var.d(c4, ve6.M0(2131742987, null));
        c4.j(ve6.M0(2131744564, null), new ed() { // from class: jv9
            @Override // ed
            public final void r(hd hdVar22, int i2) {
                byte b3 = b2;
                EditTextBoldCursor editTextBoldCursor = d2;
                xv9 xv9Var2 = xv9Var;
                switch (b3) {
                    case 0:
                        gl.u1(editTextBoldCursor);
                        xv9Var2.c.C(2, editTextBoldCursor.getText().toString());
                        xv9Var2.J.j(100, 0L, null);
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().playStartRecordSound();
                            break;
                        }
                        break;
                    default:
                        gl.u1(editTextBoldCursor);
                        xv9Var2.c.z(editTextBoldCursor.getText().toString());
                        break;
                }
            }
        });
        c4.g(ve6.M0(2131752562, null), new bg4(d2, (byte) 3));
        hdVar3.setOnShowListener(new dg4(d2, (byte) 2));
        d2.setOnEditorActionListener(new lv9(hdVar3, (byte) 0));
        xv9.o(hdVar3);
    }
}
