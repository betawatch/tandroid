// default package

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ay9 extends d6 {
    public final /* synthetic */ hy9 a;

    public ay9(hy9 hy9Var) {
        this.a = hy9Var;
    }

    @Override // d6
    public final void b(int i) {
        final hy9 hy9Var = this.a;
        qe2 qe2Var = hy9Var.c;
        hy9Var.j();
        if (i == -1) {
            hy9Var.onBackPressed();
            return;
        }
        final byte b = 1;
        if (i == 1) {
            my9.e(hy9Var.a);
            return;
        }
        if (i == 9) {
            hy9Var.f();
            return;
        }
        final byte b2 = 0;
        if (i == 10) {
            AlertDialog$Builder c = hy9Var.c();
            wd wdVar = c.a;
            wdVar.S = fg6.M0(se2.W(hy9Var.d) ? 2131743047 : 2131742914, null);
            TLRPC.Chat chat = hy9Var.d;
            final EditTextBoldCursor d = hy9Var.d(c, chat != null ? chat.title : "");
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(qe2Var.b.title)) {
                d.setText(qe2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(fg6.M0(2131745619, null), new td() { // from class: tx9
                @Override // td
                public final void r(wd wdVar2, int i2) {
                    byte b3 = b;
                    EditTextBoldCursor editTextBoldCursor = d;
                    hy9 hy9Var2 = hy9Var;
                    switch (b3) {
                        case 0:
                            ul.v1(editTextBoldCursor);
                            hy9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            hy9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                break;
                            }
                            break;
                        default:
                            ul.v1(editTextBoldCursor);
                            hy9Var2.c.z(editTextBoldCursor.getText().toString());
                            break;
                    }
                }
            });
            c.g(fg6.M0(2131752563, null), new kh4(d, (byte) 4));
            wdVar.setOnShowListener(new mh4(d, (byte) 2));
            d.setOnEditorActionListener(new vx9(wdVar, (byte) 0));
            hy9.o(wdVar);
            return;
        }
        if (i != 11) {
            if (i == 12) {
                AlertDialog$Builder c2 = hy9Var.c();
                wd wdVar2 = c2.a;
                boolean W = se2.W(hy9Var.d);
                wdVar2.S = fg6.M0(W ? 2131743076 : 2131742975, null);
                wdVar2.U = fg6.M0(W ? 2131743077 : 2131742976, null);
                c2.j(fg6.M0(2131742977, null), new ux9(hy9Var));
                c2.g(fg6.M0(2131752563, null), null);
                hy9.o(wdVar2);
                View f = wdVar2.f(-1);
                if (f instanceof TextView) {
                    ((TextView) f).setTextColor(svb.x0(null, svb.kh, false));
                    return;
                }
                return;
            }
            return;
        }
        AlertDialog$Builder c3 = hy9Var.c();
        wd wdVar3 = c3.a;
        if (qe2Var.w) {
            boolean z = qe2Var.b.record_video_active;
            wdVar3.S = fg6.M0(2131742915, null);
            wdVar3.U = fg6.M0(se2.W(hy9Var.d) ? 2131743048 : 2131742916, null);
            c3.j(fg6.M0(2131744440, null), new x51((byte) 13, hy9Var, z));
            c3.g(fg6.M0(2131752563, null), null);
            hy9.o(wdVar3);
            return;
        }
        wdVar3.S = fg6.M0(2131742920, null);
        wdVar3.U = fg6.M0(2131742922, null);
        final EditTextBoldCursor d2 = hy9Var.d(c3, fg6.M0(2131742937, null));
        c3.j(fg6.M0(2131744514, null), new td() { // from class: tx9
            @Override // td
            public final void r(wd wdVar22, int i2) {
                byte b3 = b2;
                EditTextBoldCursor editTextBoldCursor = d2;
                hy9 hy9Var2 = hy9Var;
                switch (b3) {
                    case 0:
                        ul.v1(editTextBoldCursor);
                        hy9Var2.c.C(2, editTextBoldCursor.getText().toString());
                        hy9Var2.J.j(100, 0L, null);
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().playStartRecordSound();
                            break;
                        }
                        break;
                    default:
                        ul.v1(editTextBoldCursor);
                        hy9Var2.c.z(editTextBoldCursor.getText().toString());
                        break;
                }
            }
        });
        c3.g(fg6.M0(2131752563, null), new kh4(d2, (byte) 3));
        wdVar3.setOnShowListener(new mh4(d2, (byte) 2));
        d2.setOnEditorActionListener(new vx9(wdVar3, (byte) 0));
        hy9.o(wdVar3);
    }
}
