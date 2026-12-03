// default package

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class hw9 extends d6 {
    public final /* synthetic */ ow9 a;

    public hw9(ow9 ow9Var) {
        this.a = ow9Var;
    }

    @Override // d6
    public final void b(int i) {
        final ow9 ow9Var = this.a;
        me2 me2Var = ow9Var.c;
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
            qd qdVar = c.a;
            qdVar.S = qf6.M0(oe2.W(ow9Var.d) ? 2131743089 : 2131742956, null);
            TLRPC.Chat chat = ow9Var.d;
            final EditTextBoldCursor d = ow9Var.d(c, chat != null ? chat.title : "");
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(me2Var.b.title)) {
                d.setText(me2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(qf6.M0(2131745659, null), new nd() { // from class: aw9
                @Override // nd
                public final void n(qd qdVar2, int i2) {
                    byte b3 = b;
                    EditTextBoldCursor editTextBoldCursor = d;
                    ow9 ow9Var2 = ow9Var;
                    switch (b3) {
                        case 0:
                            pl.v1(editTextBoldCursor);
                            ow9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            ow9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                break;
                            }
                            break;
                        default:
                            pl.v1(editTextBoldCursor);
                            ow9Var2.c.z(editTextBoldCursor.getText().toString());
                            break;
                    }
                }
            });
            c.g(qf6.M0(2131752562, null), new wg4(d, (byte) 4));
            qdVar.setOnShowListener(new yg4(d, (byte) 2));
            d.setOnEditorActionListener(new cw9(qdVar, (byte) 0));
            ow9.o(qdVar);
            return;
        }
        if (i != 11) {
            if (i == 12) {
                AlertDialog$Builder c2 = ow9Var.c();
                qd qdVar2 = c2.a;
                boolean W = oe2.W(ow9Var.d);
                qdVar2.S = qf6.M0(W ? 2131743118 : 2131743017, null);
                qdVar2.U = qf6.M0(W ? 2131743119 : 2131743018, null);
                c2.j(qf6.M0(2131743019, null), new bw9(ow9Var));
                c2.g(qf6.M0(2131752562, null), null);
                ow9.o(qdVar2);
                View c3 = qdVar2.c(-1);
                if (c3 instanceof TextView) {
                    ((TextView) c3).setTextColor(wtb.w0(null, wtb.mh, false));
                    return;
                }
                return;
            }
            return;
        }
        AlertDialog$Builder c4 = ow9Var.c();
        qd qdVar3 = c4.a;
        if (me2Var.w) {
            boolean z = me2Var.b.record_video_active;
            qdVar3.S = qf6.M0(2131742957, null);
            qdVar3.U = qf6.M0(oe2.W(ow9Var.d) ? 2131743090 : 2131742958, null);
            c4.j(qf6.M0(2131744482, null), new s51((byte) 13, ow9Var, z));
            c4.g(qf6.M0(2131752562, null), null);
            ow9.o(qdVar3);
            return;
        }
        qdVar3.S = qf6.M0(2131742962, null);
        qdVar3.U = qf6.M0(2131742964, null);
        final EditTextBoldCursor d2 = ow9Var.d(c4, qf6.M0(2131742979, null));
        c4.j(qf6.M0(2131744556, null), new nd() { // from class: aw9
            @Override // nd
            public final void n(qd qdVar22, int i2) {
                byte b3 = b2;
                EditTextBoldCursor editTextBoldCursor = d2;
                ow9 ow9Var2 = ow9Var;
                switch (b3) {
                    case 0:
                        pl.v1(editTextBoldCursor);
                        ow9Var2.c.C(2, editTextBoldCursor.getText().toString());
                        ow9Var2.J.j(100, 0L, null);
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().playStartRecordSound();
                            break;
                        }
                        break;
                    default:
                        pl.v1(editTextBoldCursor);
                        ow9Var2.c.z(editTextBoldCursor.getText().toString());
                        break;
                }
            }
        });
        c4.g(qf6.M0(2131752562, null), new wg4(d2, (byte) 3));
        qdVar3.setOnShowListener(new yg4(d2, (byte) 2));
        d2.setOnEditorActionListener(new cw9(qdVar3, (byte) 0));
        ow9.o(qdVar3);
    }
}
