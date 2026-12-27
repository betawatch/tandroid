// default package

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class s7a extends d6 {
    public final /* synthetic */ z7a a;

    public s7a(z7a z7aVar) {
        this.a = z7aVar;
    }

    @Override // d6
    public final void b(int i) {
        final z7a z7aVar = this.a;
        vg2 vg2Var = z7aVar.c;
        z7aVar.j();
        if (i == -1) {
            z7aVar.onBackPressed();
            return;
        }
        final byte b = 1;
        if (i == 1) {
            d8a.f(z7aVar.a);
            return;
        }
        if (i == 9) {
            z7aVar.f();
            return;
        }
        final byte b2 = 0;
        if (i == 10) {
            AlertDialog$Builder c = z7aVar.c();
            df dfVar = c.a;
            dfVar.V = oo6.M0(xg2.W(z7aVar.d) ? 2131742898 : 2131742765, null);
            TLRPC.Chat chat = z7aVar.d;
            final EditTextBoldCursor d = z7aVar.d(c, chat != null ? chat.title : "");
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(vg2Var.b.title)) {
                d.setText(vg2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(oo6.M0(2131745508, null), new ve() { // from class: l7a
                @Override // ve
                public final void o(df dfVar2, int i2) {
                    byte b3 = b;
                    EditTextBoldCursor editTextBoldCursor = d;
                    z7a z7aVar2 = z7aVar;
                    switch (b3) {
                        case 0:
                            an.x1(editTextBoldCursor);
                            z7aVar2.c.C(2, editTextBoldCursor.getText().toString());
                            z7aVar2.M.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                break;
                            }
                            break;
                        default:
                            an.x1(editTextBoldCursor);
                            z7aVar2.c.z(editTextBoldCursor.getText().toString());
                            break;
                    }
                }
            });
            c.g(oo6.M0(2131752532, null), new om4(d, (byte) 4));
            dfVar.setOnShowListener(new qm4(d, (byte) 2));
            d.setOnEditorActionListener(new n7a(dfVar, b2));
            z7a.o(dfVar);
            return;
        }
        if (i != 11) {
            if (i == 12) {
                AlertDialog$Builder c2 = z7aVar.c();
                df dfVar2 = c2.a;
                boolean W = xg2.W(z7aVar.d);
                dfVar2.V = oo6.M0(W ? 2131742927 : 2131742826, null);
                dfVar2.X = oo6.M0(W ? 2131742928 : 2131742827, null);
                c2.j(oo6.M0(2131742828, null), new m7a(z7aVar));
                c2.g(oo6.M0(2131752532, null), null);
                z7a.o(dfVar2);
                View d2 = dfVar2.d(-1);
                if (d2 instanceof TextView) {
                    ((TextView) d2).setTextColor(fqd.v0(null, fqd.eh, false));
                    return;
                }
                return;
            }
            return;
        }
        AlertDialog$Builder c3 = z7aVar.c();
        df dfVar3 = c3.a;
        if (vg2Var.w) {
            boolean z = vg2Var.b.record_video_active;
            dfVar3.V = oo6.M0(2131742766, null);
            dfVar3.X = oo6.M0(xg2.W(z7aVar.d) ? 2131742899 : 2131742767, null);
            c3.j(oo6.M0(2131744294, null), new m71((byte) 13, z7aVar, z));
            c3.g(oo6.M0(2131752532, null), null);
            z7a.o(dfVar3);
            return;
        }
        dfVar3.V = oo6.M0(2131742771, null);
        dfVar3.X = oo6.M0(2131742773, null);
        final EditTextBoldCursor d3 = z7aVar.d(c3, oo6.M0(2131742788, null));
        c3.j(oo6.M0(2131744368, null), new ve() { // from class: l7a
            @Override // ve
            public final void o(df dfVar22, int i2) {
                byte b3 = b2;
                EditTextBoldCursor editTextBoldCursor = d3;
                z7a z7aVar2 = z7aVar;
                switch (b3) {
                    case 0:
                        an.x1(editTextBoldCursor);
                        z7aVar2.c.C(2, editTextBoldCursor.getText().toString());
                        z7aVar2.M.j(100, 0L, null);
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().playStartRecordSound();
                            break;
                        }
                        break;
                    default:
                        an.x1(editTextBoldCursor);
                        z7aVar2.c.z(editTextBoldCursor.getText().toString());
                        break;
                }
            }
        });
        c3.g(oo6.M0(2131752532, null), new om4(d3, (byte) 3));
        dfVar3.setOnShowListener(new qm4(d3, (byte) 2));
        d3.setOnEditorActionListener(new n7a(dfVar3, b2));
        z7a.o(dfVar3);
    }
}
