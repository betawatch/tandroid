// default package

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class r8a extends d6 {
    public final /* synthetic */ y8a a;

    public r8a(y8a y8aVar) {
        this.a = y8aVar;
    }

    @Override // d6
    public final void b(int i) {
        final y8a y8aVar = this.a;
        wg2 wg2Var = y8aVar.c;
        y8aVar.j();
        if (i == -1) {
            y8aVar.onBackPressed();
            return;
        }
        final byte b = 1;
        if (i == 1) {
            c9a.f(y8aVar.a);
            return;
        }
        if (i == 9) {
            y8aVar.f();
            return;
        }
        final byte b2 = 0;
        if (i == 10) {
            AlertDialog$Builder c = y8aVar.c();
            df dfVar = c.a;
            dfVar.V = qo6.M0(yg2.W(y8aVar.d) ? 2131742898 : 2131742765, null);
            TLRPC.Chat chat = y8aVar.d;
            final EditTextBoldCursor d = y8aVar.d(c, chat != null ? chat.title : "");
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(wg2Var.b.title)) {
                d.setText(wg2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(qo6.M0(2131745508, null), new ve() { // from class: k8a
                @Override // ve
                public final void o(df dfVar2, int i2) {
                    byte b3 = b;
                    EditTextBoldCursor editTextBoldCursor = d;
                    y8a y8aVar2 = y8aVar;
                    switch (b3) {
                        case 0:
                            an.x1(editTextBoldCursor);
                            y8aVar2.c.C(2, editTextBoldCursor.getText().toString());
                            y8aVar2.M.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                break;
                            }
                            break;
                        default:
                            an.x1(editTextBoldCursor);
                            y8aVar2.c.z(editTextBoldCursor.getText().toString());
                            break;
                    }
                }
            });
            c.g(qo6.M0(2131752532, null), new pm4(d, (byte) 4));
            dfVar.setOnShowListener(new rm4(d, (byte) 2));
            d.setOnEditorActionListener(new m8a(dfVar, b2));
            y8a.o(dfVar);
            return;
        }
        if (i != 11) {
            if (i == 12) {
                AlertDialog$Builder c2 = y8aVar.c();
                df dfVar2 = c2.a;
                boolean W = yg2.W(y8aVar.d);
                dfVar2.V = qo6.M0(W ? 2131742927 : 2131742826, null);
                dfVar2.X = qo6.M0(W ? 2131742928 : 2131742827, null);
                c2.j(qo6.M0(2131742828, null), new l8a(y8aVar));
                c2.g(qo6.M0(2131752532, null), null);
                y8a.o(dfVar2);
                View d2 = dfVar2.d(-1);
                if (d2 instanceof TextView) {
                    ((TextView) d2).setTextColor(ord.v0(null, ord.eh, false));
                    return;
                }
                return;
            }
            return;
        }
        AlertDialog$Builder c3 = y8aVar.c();
        df dfVar3 = c3.a;
        if (wg2Var.w) {
            boolean z = wg2Var.b.record_video_active;
            dfVar3.V = qo6.M0(2131742766, null);
            dfVar3.X = qo6.M0(yg2.W(y8aVar.d) ? 2131742899 : 2131742767, null);
            c3.j(qo6.M0(2131744294, null), new n71((byte) 13, y8aVar, z));
            c3.g(qo6.M0(2131752532, null), null);
            y8a.o(dfVar3);
            return;
        }
        dfVar3.V = qo6.M0(2131742771, null);
        dfVar3.X = qo6.M0(2131742773, null);
        final EditTextBoldCursor d3 = y8aVar.d(c3, qo6.M0(2131742788, null));
        c3.j(qo6.M0(2131744368, null), new ve() { // from class: k8a
            @Override // ve
            public final void o(df dfVar22, int i2) {
                byte b3 = b2;
                EditTextBoldCursor editTextBoldCursor = d3;
                y8a y8aVar2 = y8aVar;
                switch (b3) {
                    case 0:
                        an.x1(editTextBoldCursor);
                        y8aVar2.c.C(2, editTextBoldCursor.getText().toString());
                        y8aVar2.M.j(100, 0L, null);
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().playStartRecordSound();
                            break;
                        }
                        break;
                    default:
                        an.x1(editTextBoldCursor);
                        y8aVar2.c.z(editTextBoldCursor.getText().toString());
                        break;
                }
            }
        });
        c3.g(qo6.M0(2131752532, null), new pm4(d3, (byte) 3));
        dfVar3.setOnShowListener(new rm4(d3, (byte) 2));
        d3.setOnEditorActionListener(new m8a(dfVar3, b2));
        y8a.o(dfVar3);
    }
}
