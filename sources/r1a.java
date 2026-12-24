// default package

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class r1a extends d6 {
    public final /* synthetic */ y1a a;

    public r1a(y1a y1aVar) {
        this.a = y1aVar;
    }

    @Override // d6
    public final void b(int i) {
        final y1a y1aVar = this.a;
        ze2 ze2Var = y1aVar.c;
        y1aVar.j();
        if (i == -1) {
            y1aVar.onBackPressed();
            return;
        }
        final byte b = 1;
        if (i == 1) {
            c2a.f(y1aVar.a);
            return;
        }
        if (i == 9) {
            y1aVar.f();
            return;
        }
        final byte b2 = 0;
        if (i == 10) {
            AlertDialog$Builder c = y1aVar.c();
            de deVar = c.a;
            deVar.S = wi6.M0(bf2.W(y1aVar.d) ? 2131742926 : 2131742793, null);
            TLRPC.Chat chat = y1aVar.d;
            final EditTextBoldCursor d = y1aVar.d(c, chat != null ? chat.title : "");
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(ze2Var.b.title)) {
                d.setText(ze2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(wi6.M0(2131745536, null), new vd() { // from class: k1a
                @Override // vd
                public final void u(de deVar2, int i2) {
                    byte b3 = b;
                    EditTextBoldCursor editTextBoldCursor = d;
                    y1a y1aVar2 = y1aVar;
                    switch (b3) {
                        case 0:
                            bm.x1(editTextBoldCursor);
                            y1aVar2.c.C(2, editTextBoldCursor.getText().toString());
                            y1aVar2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                break;
                            }
                            break;
                        default:
                            bm.x1(editTextBoldCursor);
                            y1aVar2.c.z(editTextBoldCursor.getText().toString());
                            break;
                    }
                }
            });
            c.g(wi6.M0(2131752564, null), new ai4(d, (byte) 4));
            deVar.setOnShowListener(new ci4(d, (byte) 2));
            d.setOnEditorActionListener(new m1a(deVar, b2));
            y1a.o(deVar);
            return;
        }
        if (i != 11) {
            if (i == 12) {
                AlertDialog$Builder c2 = y1aVar.c();
                de deVar2 = c2.a;
                boolean W = bf2.W(y1aVar.d);
                deVar2.S = wi6.M0(W ? 2131742955 : 2131742854, null);
                deVar2.U = wi6.M0(W ? 2131742956 : 2131742855, null);
                c2.j(wi6.M0(2131742856, null), new l1a(y1aVar));
                c2.g(wi6.M0(2131752564, null), null);
                y1a.o(deVar2);
                View d2 = deVar2.d(-1);
                if (d2 instanceof TextView) {
                    ((TextView) d2).setTextColor(p0c.v0(null, p0c.eh, false));
                    return;
                }
                return;
            }
            return;
        }
        AlertDialog$Builder c3 = y1aVar.c();
        de deVar3 = c3.a;
        if (ze2Var.w) {
            boolean z = ze2Var.b.record_video_active;
            deVar3.S = wi6.M0(2131742794, null);
            deVar3.U = wi6.M0(bf2.W(y1aVar.d) ? 2131742927 : 2131742795, null);
            c3.j(wi6.M0(2131744322, null), new z51((byte) 13, y1aVar, z));
            c3.g(wi6.M0(2131752564, null), null);
            y1a.o(deVar3);
            return;
        }
        deVar3.S = wi6.M0(2131742799, null);
        deVar3.U = wi6.M0(2131742801, null);
        final EditTextBoldCursor d3 = y1aVar.d(c3, wi6.M0(2131742816, null));
        c3.j(wi6.M0(2131744396, null), new vd() { // from class: k1a
            @Override // vd
            public final void u(de deVar22, int i2) {
                byte b3 = b2;
                EditTextBoldCursor editTextBoldCursor = d3;
                y1a y1aVar2 = y1aVar;
                switch (b3) {
                    case 0:
                        bm.x1(editTextBoldCursor);
                        y1aVar2.c.C(2, editTextBoldCursor.getText().toString());
                        y1aVar2.J.j(100, 0L, null);
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().playStartRecordSound();
                            break;
                        }
                        break;
                    default:
                        bm.x1(editTextBoldCursor);
                        y1aVar2.c.z(editTextBoldCursor.getText().toString());
                        break;
                }
            }
        });
        c3.g(wi6.M0(2131752564, null), new ai4(d3, (byte) 3));
        deVar3.setOnShowListener(new ci4(d3, (byte) 2));
        d3.setOnEditorActionListener(new m1a(deVar3, b2));
        y1a.o(deVar3);
    }
}
