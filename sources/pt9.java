// default package

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pt9 extends d6 {
    public final /* synthetic */ wt9 a;

    public pt9(wt9 wt9Var) {
        this.a = wt9Var;
    }

    @Override // d6
    public final void b(int i) {
        final wt9 wt9Var = this.a;
        be2 be2Var = wt9Var.c;
        wt9Var.j();
        if (i == -1) {
            wt9Var.onBackPressed();
            return;
        }
        final byte b = 1;
        if (i == 1) {
            bu9.e(wt9Var.a);
            return;
        }
        if (i == 9) {
            wt9Var.f();
            return;
        }
        final byte b2 = 0;
        if (i == 10) {
            AlertDialog$Builder c = wt9Var.c();
            ie ieVar = c.a;
            ieVar.S = nd6.M0(de2.W(wt9Var.d) ? 2131743073 : 2131742940, null);
            TLRPC.Chat chat = wt9Var.d;
            final EditTextBoldCursor d = wt9Var.d(c, chat != null ? chat.title : "");
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(be2Var.b.title)) {
                d.setText(be2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(nd6.M0(2131745642, null), new fe() { // from class: it9
                @Override // fe
                public final void v(ie ieVar2, int i2) {
                    byte b3 = b;
                    EditTextBoldCursor editTextBoldCursor = d;
                    wt9 wt9Var2 = wt9Var;
                    switch (b3) {
                        case 0:
                            hm.t1(editTextBoldCursor);
                            wt9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            wt9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                break;
                            }
                            break;
                        default:
                            hm.t1(editTextBoldCursor);
                            wt9Var2.c.z(editTextBoldCursor.getText().toString());
                            break;
                    }
                }
            });
            c.g(nd6.M0(2131752538, null), new gf4(d, (byte) 4));
            ieVar.setOnShowListener(new if4(d, (byte) 2));
            d.setOnEditorActionListener(new kt9(ieVar, (byte) 0));
            wt9.o(ieVar);
            return;
        }
        if (i != 11) {
            if (i == 12) {
                AlertDialog$Builder c2 = wt9Var.c();
                ie ieVar2 = c2.a;
                boolean W = de2.W(wt9Var.d);
                ieVar2.S = nd6.M0(W ? 2131743102 : 2131743001, null);
                ieVar2.U = nd6.M0(W ? 2131743103 : 2131743002, null);
                c2.j(nd6.M0(2131743003, null), new jt9(wt9Var));
                c2.g(nd6.M0(2131752538, null), null);
                wt9.o(ieVar2);
                View c3 = ieVar2.c(-1);
                if (c3 instanceof TextView) {
                    ((TextView) c3).setTextColor(brb.w0(null, brb.mh, false));
                    return;
                }
                return;
            }
            return;
        }
        AlertDialog$Builder c4 = wt9Var.c();
        ie ieVar3 = c4.a;
        if (be2Var.w) {
            boolean z = be2Var.b.record_video_active;
            ieVar3.S = nd6.M0(2131742941, null);
            ieVar3.U = nd6.M0(de2.W(wt9Var.d) ? 2131743074 : 2131742942, null);
            c4.j(nd6.M0(2131744466, null), new t51((byte) 13, wt9Var, z));
            c4.g(nd6.M0(2131752538, null), null);
            wt9.o(ieVar3);
            return;
        }
        ieVar3.S = nd6.M0(2131742946, null);
        ieVar3.U = nd6.M0(2131742948, null);
        final EditTextBoldCursor d2 = wt9Var.d(c4, nd6.M0(2131742963, null));
        c4.j(nd6.M0(2131744540, null), new fe() { // from class: it9
            @Override // fe
            public final void v(ie ieVar22, int i2) {
                byte b3 = b2;
                EditTextBoldCursor editTextBoldCursor = d2;
                wt9 wt9Var2 = wt9Var;
                switch (b3) {
                    case 0:
                        hm.t1(editTextBoldCursor);
                        wt9Var2.c.C(2, editTextBoldCursor.getText().toString());
                        wt9Var2.J.j(100, 0L, null);
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().playStartRecordSound();
                            break;
                        }
                        break;
                    default:
                        hm.t1(editTextBoldCursor);
                        wt9Var2.c.z(editTextBoldCursor.getText().toString());
                        break;
                }
            }
        });
        c4.g(nd6.M0(2131752538, null), new gf4(d2, (byte) 3));
        ieVar3.setOnShowListener(new if4(d2, (byte) 2));
        d2.setOnEditorActionListener(new kt9(ieVar3, (byte) 0));
        wt9.o(ieVar3);
    }
}
