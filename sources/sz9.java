// default package

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class sz9 extends d6 {
    public final /* synthetic */ zz9 a;

    public sz9(zz9 zz9Var) {
        this.a = zz9Var;
    }

    @Override // d6
    public final void b(int i) {
        final zz9 zz9Var = this.a;
        ze2 ze2Var = zz9Var.c;
        zz9Var.j();
        if (i == -1) {
            zz9Var.onBackPressed();
            return;
        }
        final byte b = 1;
        if (i == 1) {
            d0a.d(zz9Var.a);
            return;
        }
        if (i == 9) {
            zz9Var.f();
            return;
        }
        final byte b2 = 0;
        if (i == 10) {
            AlertDialog$Builder c = zz9Var.c();
            de deVar = c.a;
            deVar.S = fi6.M0(bf2.W(zz9Var.d) ? 2131743007 : 2131742874, null);
            TLRPC.Chat chat = zz9Var.d;
            final EditTextBoldCursor d = zz9Var.d(c, chat != null ? chat.title : "");
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(ze2Var.b.title)) {
                d.setText(ze2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(fi6.M0(2131745586, null), new vd() { // from class: lz9
                @Override // vd
                public final void o(de deVar2, int i2) {
                    byte b3 = b;
                    EditTextBoldCursor editTextBoldCursor = d;
                    zz9 zz9Var2 = zz9Var;
                    switch (b3) {
                        case 0:
                            bm.w1(editTextBoldCursor);
                            zz9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            zz9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                break;
                            }
                            break;
                        default:
                            bm.w1(editTextBoldCursor);
                            zz9Var2.c.z(editTextBoldCursor.getText().toString());
                            break;
                    }
                }
            });
            c.g(fi6.M0(2131752564, null), new ai4(d, (byte) 4));
            deVar.setOnShowListener(new ci4(d, (byte) 2));
            d.setOnEditorActionListener(new nz9(deVar, b2));
            zz9.o(deVar);
            return;
        }
        if (i != 11) {
            if (i == 12) {
                AlertDialog$Builder c2 = zz9Var.c();
                de deVar2 = c2.a;
                boolean W = bf2.W(zz9Var.d);
                deVar2.S = fi6.M0(W ? 2131743036 : 2131742935, null);
                deVar2.U = fi6.M0(W ? 2131743037 : 2131742936, null);
                c2.j(fi6.M0(2131742937, null), new mz9(zz9Var));
                c2.g(fi6.M0(2131752564, null), null);
                zz9.o(deVar2);
                View d2 = deVar2.d(-1);
                if (d2 instanceof TextView) {
                    ((TextView) d2).setTextColor(vxb.v0(null, vxb.eh, false));
                    return;
                }
                return;
            }
            return;
        }
        AlertDialog$Builder c3 = zz9Var.c();
        de deVar3 = c3.a;
        if (ze2Var.w) {
            boolean z = ze2Var.b.record_video_active;
            deVar3.S = fi6.M0(2131742875, null);
            deVar3.U = fi6.M0(bf2.W(zz9Var.d) ? 2131743008 : 2131742876, null);
            c3.j(fi6.M0(2131744401, null), new c61((byte) 13, zz9Var, z));
            c3.g(fi6.M0(2131752564, null), null);
            zz9.o(deVar3);
            return;
        }
        deVar3.S = fi6.M0(2131742880, null);
        deVar3.U = fi6.M0(2131742882, null);
        final EditTextBoldCursor d3 = zz9Var.d(c3, fi6.M0(2131742897, null));
        c3.j(fi6.M0(2131744475, null), new vd() { // from class: lz9
            @Override // vd
            public final void o(de deVar22, int i2) {
                byte b3 = b2;
                EditTextBoldCursor editTextBoldCursor = d3;
                zz9 zz9Var2 = zz9Var;
                switch (b3) {
                    case 0:
                        bm.w1(editTextBoldCursor);
                        zz9Var2.c.C(2, editTextBoldCursor.getText().toString());
                        zz9Var2.J.j(100, 0L, null);
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().playStartRecordSound();
                            break;
                        }
                        break;
                    default:
                        bm.w1(editTextBoldCursor);
                        zz9Var2.c.z(editTextBoldCursor.getText().toString());
                        break;
                }
            }
        });
        c3.g(fi6.M0(2131752564, null), new ai4(d3, (byte) 3));
        deVar3.setOnShowListener(new ci4(d3, (byte) 2));
        d3.setOnEditorActionListener(new nz9(deVar3, b2));
        zz9.o(deVar3);
    }
}
