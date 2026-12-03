// default package

import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lg implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lg(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Activity X;
        byte b = this.a;
        long j = this.c;
        Object obj = this.d;
        Object obj2 = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ((qd[]) obj2)[0].dismiss();
                ((hg3) obj).run(-j);
                break;
            case 1:
                ((qd[]) obj2)[0].dismiss();
                ((hg3) obj).run(-j);
                break;
            case 2:
                final va2 va2Var = (va2) obj2;
                final boolean[] zArr = (boolean[]) obj;
                if (!zArr[0]) {
                    final qd qdVar = new qd(3, null, va2Var.getParentActivity());
                    qdVar.q(400L);
                    zArr[0] = true;
                    final boolean z = !va2Var.N.d();
                    if (va2Var.N.getCheckBox().G == null) {
                        va2Var.N.setChecked(z);
                    }
                    zh1 G0 = va2Var.getMessagesController().G0();
                    final long j2 = this.c;
                    G0.a(j2, new qic() { // from class: ra2
                        @Override // qic
                        public final void a(Object obj3) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj3;
                            va2 va2Var2 = va2.this;
                            TLRPC.Chat chat = va2Var2.x0;
                            int i = chat.level;
                            int i2 = tL_premium_boostsStatus.level;
                            if (i != i2) {
                                chat.level = i2;
                                va2Var2.getMessagesController().b4(va2Var2.x0, false);
                            }
                            va2Var2.N.getCheckBox().setIcon(tL_premium_boostsStatus.level < va2Var2.getMessagesController().n4.e2.f() ? R.drawable.permission_locked : 0);
                            boolean z2 = z;
                            boolean[] zArr2 = zArr;
                            qd qdVar2 = qdVar;
                            if (z2 && tL_premium_boostsStatus.level < va2Var2.getMessagesController().n4.e2.f()) {
                                va2Var2.N.setChecked(false);
                                zArr2[0] = false;
                                zh1 G02 = va2Var2.getMessagesController().G0();
                                long j3 = j2;
                                G02.b(j3, tL_premium_boostsStatus, new qac(va2Var2, qdVar2, tL_premium_boostsStatus, j3, (byte) 1));
                                return;
                            }
                            TLRPC.TL_channels_toggleAutotranslation tL_channels_toggleAutotranslation = new TLRPC.TL_channels_toggleAutotranslation();
                            va2Var2.getMessagesController();
                            tL_channels_toggleAutotranslation.channel = ah7.i1(va2Var2.x0);
                            tL_channels_toggleAutotranslation.enabled = z2;
                            va2Var2.N.setChecked(z2);
                            zArr2[0] = false;
                            qdVar2.dismiss();
                            va2Var2.getConnectionsManager().sendRequest(tL_channels_toggleAutotranslation, new r91((byte) 2, va2Var2, z2), 64);
                        }
                    });
                    break;
                }
                break;
            case 3:
                sl3 sl3Var = (sl3) obj2;
                boolean hasUnread = ((nh3) obj).getHasUnread();
                long j3 = this.c;
                if (hasUnread) {
                    sl3Var.y4(j3);
                } else {
                    sl3Var.getMessagesController().s3(j3, null, 0L);
                }
                sl3Var.finishPreviewFragment();
                break;
            case 4:
                ix5 ix5Var = (ix5) obj2;
                Context context = (Context) obj;
                bm6 bm6Var = ix5Var.V1;
                if ((ix5Var.c2 != null || !bm6Var.i()) && (X = pl.X(context)) != null) {
                    if (ix5Var.c2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < bm6Var.m(); i++) {
                            arrayList.add(Long.valueOf(bm6Var.j(i)));
                        }
                        ww3 ww3Var = (ww3) ix5Var.c2.b;
                        ArrayList arrayList2 = ww3Var.e;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        ww3Var.e0();
                        vw3 vw3Var = ww3Var.f;
                        if (vw3Var != null) {
                            vw3Var.a();
                        }
                        ix5Var.dismiss();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(X);
                        String G = qf6.G(bm6Var.m(), "AddManyMembersAlertTitle", new Object[0]);
                        qd qdVar2 = alertDialog$Builder.a;
                        qdVar2.S = G;
                        StringBuilder sb = new StringBuilder();
                        for (int i2 = 0; i2 < bm6Var.m(); i2++) {
                            TLRPC.User X1 = ah7.s1(ix5Var.a).X1(Long.valueOf(bm6Var.j(i2)));
                            if (X1 != null) {
                                if (sb.length() > 0) {
                                    sb.append(", ");
                                }
                                sb.append("**");
                                sb.append(jx2.m(0, X1.first_name, X1.last_name));
                                sb.append("**");
                            }
                        }
                        TLRPC.Chat M0 = ah7.s1(ix5Var.a).M0(Long.valueOf(j));
                        if (bm6Var.m() > 5) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pl.U2(qf6.G(bm6Var.m(), "AddManyMembersAlertNamesText", M0.title)));
                            String format = String.format("%d", Integer.valueOf(bm6Var.m()));
                            int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                            if (indexOf >= 0) {
                                spannableStringBuilder.setSpan(new zdc(pl.o()), indexOf, format.length() + indexOf, 33);
                            }
                            qdVar2.U = spannableStringBuilder;
                        } else {
                            qdVar2.U = pl.U2(qf6.a0("AddMembersAlertNamesText", null, 2131754392, sb, M0.title));
                        }
                        alertDialog$Builder.j(qf6.M0(2131754479, null), new p35((Object) ix5Var, (byte) 14));
                        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                        alertDialog$Builder.o();
                        break;
                    }
                }
                break;
            case 5:
                p pVar = (p) obj2;
                long longValue = ((Long) ((TextView) obj).getTag()).longValue();
                Long l = pVar.I0;
                if (l == null || longValue != l.longValue()) {
                    pVar.f[0].setText(qf6.D0().q(this.c, false, true, true, pVar.D0.invoice.currency));
                } else {
                    pVar.n0 = true;
                    pVar.f[0].setText("");
                    pVar.n0 = false;
                    pVar.I0 = 0L;
                    pVar.R0();
                }
                EditTextBoldCursor editTextBoldCursor = pVar.f[0];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
            default:
                q0b q0bVar = (q0b) obj2;
                String str = (String) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    zg0 zg0Var = new zg0();
                    zg0Var.a = true;
                    yi9 yi9Var = new yi9(q0bVar.O1, str, this.c, q0bVar.H0);
                    yi9Var.f = new exa(q0bVar, b2);
                    Q.showAsSheet(yi9Var, zg0Var);
                    break;
                }
                break;
        }
    }
}
