// default package

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class px9 extends d6 {
    public final /* synthetic */ wx9 a;

    public px9(wx9 wx9Var) {
        this.a = wx9Var;
    }

    @Override // d6
    public final void b(int i) {
        final wx9 wx9Var = this.a;
        le2 le2Var = wx9Var.c;
        wx9Var.j();
        if (i == -1) {
            wx9Var.onBackPressed();
            return;
        }
        final byte b = 1;
        if (i == 1) {
            by9.f(wx9Var.a);
            return;
        }
        if (i == 9) {
            wx9Var.f();
            return;
        }
        final byte b2 = 0;
        if (i == 10) {
            AlertDialog$Builder c = wx9Var.c();
            qd qdVar = c.a;
            qdVar.S = ag6.M0(ne2.W(wx9Var.d) ? 2131743046 : 2131742913, null);
            TLRPC.Chat chat = wx9Var.d;
            final EditTextBoldCursor d = wx9Var.d(c, chat != null ? chat.title : "");
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(le2Var.b.title)) {
                d.setText(le2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(ag6.M0(2131745618, null), new nd() { // from class: ix9
                @Override // nd
                public final void n(qd qdVar2, int i2) {
                    byte b3 = b;
                    EditTextBoldCursor editTextBoldCursor = d;
                    wx9 wx9Var2 = wx9Var;
                    switch (b3) {
                        case 0:
                            pl.v1(editTextBoldCursor);
                            wx9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            wx9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                break;
                            }
                            break;
                        default:
                            pl.v1(editTextBoldCursor);
                            wx9Var2.c.z(editTextBoldCursor.getText().toString());
                            break;
                    }
                }
            });
            c.g(ag6.M0(2131752562, null), new gh4(d, (byte) 4));
            qdVar.setOnShowListener(new ih4(d, (byte) 2));
            d.setOnEditorActionListener(new kx9(qdVar, (byte) 0));
            wx9.o(qdVar);
            return;
        }
        if (i != 11) {
            if (i == 12) {
                AlertDialog$Builder c2 = wx9Var.c();
                qd qdVar2 = c2.a;
                boolean W = ne2.W(wx9Var.d);
                qdVar2.S = ag6.M0(W ? 2131743075 : 2131742974, null);
                qdVar2.U = ag6.M0(W ? 2131743076 : 2131742975, null);
                c2.j(ag6.M0(2131742976, null), new jx9(wx9Var));
                c2.g(ag6.M0(2131752562, null), null);
                wx9.o(qdVar2);
                View c3 = qdVar2.c(-1);
                if (c3 instanceof TextView) {
                    ((TextView) c3).setTextColor(lvb.w0(null, lvb.mh, false));
                    return;
                }
                return;
            }
            return;
        }
        AlertDialog$Builder c4 = wx9Var.c();
        qd qdVar3 = c4.a;
        if (le2Var.w) {
            boolean z = le2Var.b.record_video_active;
            qdVar3.S = ag6.M0(2131742914, null);
            qdVar3.U = ag6.M0(ne2.W(wx9Var.d) ? 2131743047 : 2131742915, null);
            c4.j(ag6.M0(2131744439, null), new s51((byte) 13, wx9Var, z));
            c4.g(ag6.M0(2131752562, null), null);
            wx9.o(qdVar3);
            return;
        }
        qdVar3.S = ag6.M0(2131742919, null);
        qdVar3.U = ag6.M0(2131742921, null);
        final EditTextBoldCursor d2 = wx9Var.d(c4, ag6.M0(2131742936, null));
        c4.j(ag6.M0(2131744513, null), new nd() { // from class: ix9
            @Override // nd
            public final void n(qd qdVar22, int i2) {
                byte b3 = b2;
                EditTextBoldCursor editTextBoldCursor = d2;
                wx9 wx9Var2 = wx9Var;
                switch (b3) {
                    case 0:
                        pl.v1(editTextBoldCursor);
                        wx9Var2.c.C(2, editTextBoldCursor.getText().toString());
                        wx9Var2.J.j(100, 0L, null);
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().playStartRecordSound();
                            break;
                        }
                        break;
                    default:
                        pl.v1(editTextBoldCursor);
                        wx9Var2.c.z(editTextBoldCursor.getText().toString());
                        break;
                }
            }
        });
        c4.g(ag6.M0(2131752562, null), new gh4(d2, (byte) 3));
        qdVar3.setOnShowListener(new ih4(d2, (byte) 2));
        d2.setOnEditorActionListener(new kx9(qdVar3, (byte) 0));
        wx9.o(qdVar3);
    }
}
