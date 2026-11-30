// default package

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ht9 extends d6 {
    public final /* synthetic */ ot9 a;

    public ht9(ot9 ot9Var) {
        this.a = ot9Var;
    }

    @Override // d6
    public final void b(int i) {
        final ot9 ot9Var = this.a;
        dd2 dd2Var = ot9Var.c;
        ot9Var.j();
        if (i == -1) {
            ot9Var.onBackPressed();
            return;
        }
        final byte b = 1;
        if (i == 1) {
            st9.e(ot9Var.a);
            return;
        }
        if (i == 9) {
            ot9Var.f();
            return;
        }
        final byte b2 = 0;
        if (i == 10) {
            AlertDialog$Builder c = ot9Var.c();
            hd hdVar = c.a;
            hdVar.S = sc6.M0(fd2.W(ot9Var.d) ? 2131743097 : 2131742964, null);
            TLRPC.Chat chat = ot9Var.d;
            final EditTextBoldCursor d = ot9Var.d(c, chat != null ? chat.title : "");
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(dd2Var.b.title)) {
                d.setText(dd2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(sc6.M0(2131745666, null), new ed() { // from class: at9
                @Override // ed
                public final void w(hd hdVar2, int i2) {
                    byte b3 = b;
                    EditTextBoldCursor editTextBoldCursor = d;
                    ot9 ot9Var2 = ot9Var;
                    switch (b3) {
                        case 0:
                            gl.u1(editTextBoldCursor);
                            ot9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            ot9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                break;
                            }
                            break;
                        default:
                            gl.u1(editTextBoldCursor);
                            ot9Var2.c.z(editTextBoldCursor.getText().toString());
                            break;
                    }
                }
            });
            c.g(sc6.M0(2131752562, null), new ze4(d, (byte) 4));
            hdVar.setOnShowListener(new bf4(d, (byte) 2));
            d.setOnEditorActionListener(new ct9(hdVar, (byte) 0));
            ot9.o(hdVar);
            return;
        }
        if (i != 11) {
            if (i == 12) {
                AlertDialog$Builder c2 = ot9Var.c();
                hd hdVar2 = c2.a;
                boolean W = fd2.W(ot9Var.d);
                hdVar2.S = sc6.M0(W ? 2131743126 : 2131743025, null);
                hdVar2.U = sc6.M0(W ? 2131743127 : 2131743026, null);
                c2.j(sc6.M0(2131743027, null), new bt9(ot9Var));
                c2.g(sc6.M0(2131752562, null), null);
                ot9.o(hdVar2);
                View c3 = hdVar2.c(-1);
                if (c3 instanceof TextView) {
                    ((TextView) c3).setTextColor(pqb.w0(null, pqb.mh, false));
                    return;
                }
                return;
            }
            return;
        }
        AlertDialog$Builder c4 = ot9Var.c();
        hd hdVar3 = c4.a;
        if (dd2Var.w) {
            boolean z = dd2Var.b.record_video_active;
            hdVar3.S = sc6.M0(2131742965, null);
            hdVar3.U = sc6.M0(fd2.W(ot9Var.d) ? 2131743098 : 2131742966, null);
            c4.j(sc6.M0(2131744490, null), new u41((byte) 13, ot9Var, z));
            c4.g(sc6.M0(2131752562, null), null);
            ot9.o(hdVar3);
            return;
        }
        hdVar3.S = sc6.M0(2131742970, null);
        hdVar3.U = sc6.M0(2131742972, null);
        final EditTextBoldCursor d2 = ot9Var.d(c4, sc6.M0(2131742987, null));
        c4.j(sc6.M0(2131744564, null), new ed() { // from class: at9
            @Override // ed
            public final void w(hd hdVar22, int i2) {
                byte b3 = b2;
                EditTextBoldCursor editTextBoldCursor = d2;
                ot9 ot9Var2 = ot9Var;
                switch (b3) {
                    case 0:
                        gl.u1(editTextBoldCursor);
                        ot9Var2.c.C(2, editTextBoldCursor.getText().toString());
                        ot9Var2.J.j(100, 0L, null);
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().playStartRecordSound();
                            break;
                        }
                        break;
                    default:
                        gl.u1(editTextBoldCursor);
                        ot9Var2.c.z(editTextBoldCursor.getText().toString());
                        break;
                }
            }
        });
        c4.g(sc6.M0(2131752562, null), new ze4(d2, (byte) 3));
        hdVar3.setOnShowListener(new bf4(d2, (byte) 2));
        d2.setOnEditorActionListener(new ct9(hdVar3, (byte) 0));
        ot9.o(hdVar3);
    }
}
