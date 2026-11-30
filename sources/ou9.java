// default package

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ou9 extends d6 {
    public final /* synthetic */ vu9 a;

    public ou9(vu9 vu9Var) {
        this.a = vu9Var;
    }

    @Override // d6
    public final void b(int i) {
        final vu9 vu9Var = this.a;
        ed2 ed2Var = vu9Var.c;
        vu9Var.j();
        if (i == -1) {
            vu9Var.onBackPressed();
            return;
        }
        final byte b = 1;
        if (i == 1) {
            av9.e(vu9Var.a);
            return;
        }
        if (i == 9) {
            vu9Var.f();
            return;
        }
        final byte b2 = 0;
        if (i == 10) {
            AlertDialog$Builder c = vu9Var.c();
            id idVar = c.a;
            idVar.S = xd6.M0(gd2.W(vu9Var.d) ? 2131743097 : 2131742964, null);
            TLRPC.Chat chat = vu9Var.d;
            final EditTextBoldCursor d = vu9Var.d(c, chat != null ? chat.title : "");
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(ed2Var.b.title)) {
                d.setText(ed2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(xd6.M0(2131745666, null), new fd() { // from class: hu9
                @Override // fd
                public final void u(id idVar2, int i2) {
                    byte b3 = b;
                    EditTextBoldCursor editTextBoldCursor = d;
                    vu9 vu9Var2 = vu9Var;
                    switch (b3) {
                        case 0:
                            hl.u1(editTextBoldCursor);
                            vu9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            vu9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                break;
                            }
                            break;
                        default:
                            hl.u1(editTextBoldCursor);
                            vu9Var2.c.z(editTextBoldCursor.getText().toString());
                            break;
                    }
                }
            });
            c.g(xd6.M0(2131752562, null), new ff4(d, (byte) 4));
            idVar.setOnShowListener(new hf4(d, (byte) 2));
            d.setOnEditorActionListener(new ju9(idVar, (byte) 0));
            vu9.o(idVar);
            return;
        }
        if (i != 11) {
            if (i == 12) {
                AlertDialog$Builder c2 = vu9Var.c();
                id idVar2 = c2.a;
                boolean W = gd2.W(vu9Var.d);
                idVar2.S = xd6.M0(W ? 2131743126 : 2131743025, null);
                idVar2.U = xd6.M0(W ? 2131743127 : 2131743026, null);
                c2.j(xd6.M0(2131743027, null), new iu9(vu9Var));
                c2.g(xd6.M0(2131752562, null), null);
                vu9.o(idVar2);
                View c3 = idVar2.c(-1);
                if (c3 instanceof TextView) {
                    ((TextView) c3).setTextColor(xrb.w0(null, xrb.mh, false));
                    return;
                }
                return;
            }
            return;
        }
        AlertDialog$Builder c4 = vu9Var.c();
        id idVar3 = c4.a;
        if (ed2Var.w) {
            boolean z = ed2Var.b.record_video_active;
            idVar3.S = xd6.M0(2131742965, null);
            idVar3.U = xd6.M0(gd2.W(vu9Var.d) ? 2131743098 : 2131742966, null);
            c4.j(xd6.M0(2131744490, null), new u41((byte) 13, vu9Var, z));
            c4.g(xd6.M0(2131752562, null), null);
            vu9.o(idVar3);
            return;
        }
        idVar3.S = xd6.M0(2131742970, null);
        idVar3.U = xd6.M0(2131742972, null);
        final EditTextBoldCursor d2 = vu9Var.d(c4, xd6.M0(2131742987, null));
        c4.j(xd6.M0(2131744564, null), new fd() { // from class: hu9
            @Override // fd
            public final void u(id idVar22, int i2) {
                byte b3 = b2;
                EditTextBoldCursor editTextBoldCursor = d2;
                vu9 vu9Var2 = vu9Var;
                switch (b3) {
                    case 0:
                        hl.u1(editTextBoldCursor);
                        vu9Var2.c.C(2, editTextBoldCursor.getText().toString());
                        vu9Var2.J.j(100, 0L, null);
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().playStartRecordSound();
                            break;
                        }
                        break;
                    default:
                        hl.u1(editTextBoldCursor);
                        vu9Var2.c.z(editTextBoldCursor.getText().toString());
                        break;
                }
            }
        });
        c4.g(xd6.M0(2131752562, null), new ff4(d2, (byte) 3));
        idVar3.setOnShowListener(new hf4(d2, (byte) 2));
        d2.setOnEditorActionListener(new ju9(idVar3, (byte) 0));
        vu9.o(idVar3);
    }
}
