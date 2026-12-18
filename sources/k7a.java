// default package

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class k7a extends d6 {
    public final /* synthetic */ r7a a;

    public k7a(r7a r7aVar) {
        this.a = r7aVar;
    }

    @Override // d6
    public final void b(int i) {
        final r7a r7aVar = this.a;
        bg2 bg2Var = r7aVar.c;
        r7aVar.j();
        if (i == -1) {
            r7aVar.onBackPressed();
            return;
        }
        final byte b = 1;
        if (i == 1) {
            v7a.f(r7aVar.a);
            return;
        }
        if (i == 9) {
            r7aVar.f();
            return;
        }
        final byte b2 = 0;
        if (i == 10) {
            AlertDialog$Builder c = r7aVar.c();
            ee eeVar = c.a;
            eeVar.V = on6.M0(dg2.W(r7aVar.d) ? 2131742971 : 2131742838, null);
            TLRPC.Chat chat = r7aVar.d;
            final EditTextBoldCursor d = r7aVar.d(c, chat != null ? chat.title : "");
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(bg2Var.b.title)) {
                d.setText(bg2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(on6.M0(2131745550, null), new wd() { // from class: d7a
                @Override // wd
                public final void p(ee eeVar2, int i2) {
                    byte b3 = b;
                    EditTextBoldCursor editTextBoldCursor = d;
                    r7a r7aVar2 = r7aVar;
                    switch (b3) {
                        case 0:
                            cm.w1(editTextBoldCursor);
                            r7aVar2.c.C(2, editTextBoldCursor.getText().toString());
                            r7aVar2.M.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                break;
                            }
                            break;
                        default:
                            cm.w1(editTextBoldCursor);
                            r7aVar2.c.z(editTextBoldCursor.getText().toString());
                            break;
                    }
                }
            });
            c.g(on6.M0(2131752564, null), new sl4(d, (byte) 4));
            eeVar.setOnShowListener(new ul4(d, (byte) 2));
            d.setOnEditorActionListener(new f7a(eeVar, b2));
            r7a.o(eeVar);
            return;
        }
        if (i != 11) {
            if (i == 12) {
                AlertDialog$Builder c2 = r7aVar.c();
                ee eeVar2 = c2.a;
                boolean W = dg2.W(r7aVar.d);
                eeVar2.V = on6.M0(W ? 2131743000 : 2131742899, null);
                eeVar2.X = on6.M0(W ? 2131743001 : 2131742900, null);
                c2.j(on6.M0(2131742901, null), new e7a(r7aVar));
                c2.g(on6.M0(2131752564, null), null);
                r7a.o(eeVar2);
                View d2 = eeVar2.d(-1);
                if (d2 instanceof TextView) {
                    ((TextView) d2).setTextColor(j6c.v0(null, j6c.eh, false));
                    return;
                }
                return;
            }
            return;
        }
        AlertDialog$Builder c3 = r7aVar.c();
        ee eeVar3 = c3.a;
        if (bg2Var.w) {
            boolean z = bg2Var.b.record_video_active;
            eeVar3.V = on6.M0(2131742839, null);
            eeVar3.X = on6.M0(dg2.W(r7aVar.d) ? 2131742972 : 2131742840, null);
            c3.j(on6.M0(2131744365, null), new t61((byte) 13, r7aVar, z));
            c3.g(on6.M0(2131752564, null), null);
            r7a.o(eeVar3);
            return;
        }
        eeVar3.V = on6.M0(2131742844, null);
        eeVar3.X = on6.M0(2131742846, null);
        final EditTextBoldCursor d3 = r7aVar.d(c3, on6.M0(2131742861, null));
        c3.j(on6.M0(2131744439, null), new wd() { // from class: d7a
            @Override // wd
            public final void p(ee eeVar22, int i2) {
                byte b3 = b2;
                EditTextBoldCursor editTextBoldCursor = d3;
                r7a r7aVar2 = r7aVar;
                switch (b3) {
                    case 0:
                        cm.w1(editTextBoldCursor);
                        r7aVar2.c.C(2, editTextBoldCursor.getText().toString());
                        r7aVar2.M.j(100, 0L, null);
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().playStartRecordSound();
                            break;
                        }
                        break;
                    default:
                        cm.w1(editTextBoldCursor);
                        r7aVar2.c.z(editTextBoldCursor.getText().toString());
                        break;
                }
            }
        });
        c3.g(on6.M0(2131752564, null), new sl4(d3, (byte) 3));
        eeVar3.setOnShowListener(new ul4(d3, (byte) 2));
        d3.setOnEditorActionListener(new f7a(eeVar3, b2));
        r7a.o(eeVar3);
    }
}
