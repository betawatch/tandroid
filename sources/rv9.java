// default package

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class rv9 extends d6 {
    public final /* synthetic */ yv9 a;

    public rv9(yv9 yv9Var) {
        this.a = yv9Var;
    }

    @Override // d6
    public final void b(int i) {
        final yv9 yv9Var = this.a;
        yd2 yd2Var = yv9Var.c;
        yv9Var.j();
        if (i == -1) {
            yv9Var.onBackPressed();
            return;
        }
        final byte b = 1;
        if (i == 1) {
            dw9.f(yv9Var.a);
            return;
        }
        if (i == 9) {
            yv9Var.f();
            return;
        }
        final byte b2 = 0;
        if (i == 10) {
            AlertDialog$Builder c = yv9Var.c();
            hd hdVar = c.a;
            hdVar.S = ue6.M0(ae2.W(yv9Var.d) ? 2131743095 : 2131742962, null);
            TLRPC.Chat chat = yv9Var.d;
            final EditTextBoldCursor d = yv9Var.d(c, chat != null ? chat.title : "");
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(yd2Var.b.title)) {
                d.setText(yd2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(ue6.M0(2131745664, null), new ed() { // from class: kv9
                @Override // ed
                public final void r(hd hdVar2, int i2) {
                    byte b3 = b;
                    EditTextBoldCursor editTextBoldCursor = d;
                    yv9 yv9Var2 = yv9Var;
                    switch (b3) {
                        case 0:
                            gl.u1(editTextBoldCursor);
                            yv9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            yv9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                break;
                            }
                            break;
                        default:
                            gl.u1(editTextBoldCursor);
                            yv9Var2.c.z(editTextBoldCursor.getText().toString());
                            break;
                    }
                }
            });
            c.g(ue6.M0(2131752562, null), new ag4(d, (byte) 4));
            hdVar.setOnShowListener(new cg4(d, (byte) 2));
            d.setOnEditorActionListener(new mv9(hdVar, (byte) 0));
            yv9.o(hdVar);
            return;
        }
        if (i != 11) {
            if (i == 12) {
                AlertDialog$Builder c2 = yv9Var.c();
                hd hdVar2 = c2.a;
                boolean W = ae2.W(yv9Var.d);
                hdVar2.S = ue6.M0(W ? 2131743124 : 2131743023, null);
                hdVar2.U = ue6.M0(W ? 2131743125 : 2131743024, null);
                c2.j(ue6.M0(2131743025, null), new lv9(yv9Var));
                c2.g(ue6.M0(2131752562, null), null);
                yv9.o(hdVar2);
                View c3 = hdVar2.c(-1);
                if (c3 instanceof TextView) {
                    ((TextView) c3).setTextColor(etb.w0(null, etb.mh, false));
                    return;
                }
                return;
            }
            return;
        }
        AlertDialog$Builder c4 = yv9Var.c();
        hd hdVar3 = c4.a;
        if (yd2Var.w) {
            boolean z = yd2Var.b.record_video_active;
            hdVar3.S = ue6.M0(2131742963, null);
            hdVar3.U = ue6.M0(ae2.W(yv9Var.d) ? 2131743096 : 2131742964, null);
            c4.j(ue6.M0(2131744488, null), new f51((byte) 13, yv9Var, z));
            c4.g(ue6.M0(2131752562, null), null);
            yv9.o(hdVar3);
            return;
        }
        hdVar3.S = ue6.M0(2131742968, null);
        hdVar3.U = ue6.M0(2131742970, null);
        final EditTextBoldCursor d2 = yv9Var.d(c4, ue6.M0(2131742985, null));
        c4.j(ue6.M0(2131744562, null), new ed() { // from class: kv9
            @Override // ed
            public final void r(hd hdVar22, int i2) {
                byte b3 = b2;
                EditTextBoldCursor editTextBoldCursor = d2;
                yv9 yv9Var2 = yv9Var;
                switch (b3) {
                    case 0:
                        gl.u1(editTextBoldCursor);
                        yv9Var2.c.C(2, editTextBoldCursor.getText().toString());
                        yv9Var2.J.j(100, 0L, null);
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().playStartRecordSound();
                            break;
                        }
                        break;
                    default:
                        gl.u1(editTextBoldCursor);
                        yv9Var2.c.z(editTextBoldCursor.getText().toString());
                        break;
                }
            }
        });
        c4.g(ue6.M0(2131752562, null), new ag4(d2, (byte) 3));
        hdVar3.setOnShowListener(new cg4(d2, (byte) 2));
        d2.setOnEditorActionListener(new mv9(hdVar3, (byte) 0));
        yv9.o(hdVar3);
    }
}
