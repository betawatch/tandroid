// default package

import android.app.Activity;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ry1 implements a34 {
    public final /* synthetic */ ChatActivityEnterView a;

    public ry1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // a34
    public final boolean A() {
        return this.a.r4;
    }

    public final void B(View view, Object obj, String str, Object obj2, boolean z, int i, int i2, ds6 ds6Var, boolean z2) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        cz1 cz1Var = chatActivityEnterView.J0;
        wu1 wu1Var = chatActivityEnterView.H3;
        nu1 nu1Var = chatActivityEnterView.N3;
        if (nu1Var != null && wu1Var != null && nu1Var.f) {
            wu1Var.Lc();
            return;
        }
        if (e() && i == 0) {
            sk.I(chatActivityEnterView.G3, wu1Var.a(), new oy1(this, view, obj, str, obj2, ds6Var, z2), chatActivityEnterView.N4);
            return;
        }
        if (chatActivityEnterView.K0 <= 0 || e()) {
            sk.X(chatActivityEnterView.U, chatActivityEnterView.I3, 1, new lv1(this, obj, ds6Var, z, i, i2, z2, str, obj2));
            return;
        }
        vy1 vy1Var = chatActivityEnterView.R3;
        if (vy1Var != null) {
            vy1Var.H0(view != null ? view : cz1Var, ((kpa) cz1Var.c).getText(), true);
        }
    }

    @Override // a34
    public final long a() {
        return this.a.I3;
    }

    @Override // a34
    public final boolean b() {
        wu1 wu1Var = this.a.H3;
        return wu1Var != null && wu1Var.T4();
    }

    @Override // a34
    public final void c(Object obj, Object obj2) {
        File file;
        ChatActivityEnterView chatActivityEnterView = this.a;
        wu1 wu1Var = chatActivityEnterView.H3;
        if (wu1Var != null) {
            PhotoViewer.q0().U1(null, wu1Var, wu1Var.Na);
            if (obj instanceof TLRPC.Document) {
                le4.I(chatActivityEnterView.U);
                file = le4.L((TLRPC.Document) obj);
            } else {
                file = null;
            }
            if (file != null) {
                File file2 = new File(le4.B(4), file.getName());
                if (!file.exists()) {
                    if (!file2.exists()) {
                        return;
                    } else {
                        file = file2;
                    }
                }
                ArrayList arrayList = new ArrayList();
                ds6 ds6Var = new ds6(0, file.getAbsolutePath(), 0, false, 0, 0);
                ds6Var.a = null;
                ds6Var.b = true;
                arrayList.add(ds6Var);
                PhotoViewer.q0().p1(arrayList, 0, 12, false, new py1(this, obj, obj2, ds6Var), chatActivityEnterView.H3);
            }
        }
    }

    @Override // a34
    public final int d() {
        int threadMessageId;
        threadMessageId = this.a.getThreadMessageId();
        return threadMessageId;
    }

    @Override // a34
    public final boolean e() {
        wu1 wu1Var = this.a.H3;
        return wu1Var != null && wu1Var.f8();
    }

    @Override // a34
    public final void f(edf edfVar) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        e eVar = chatActivityEnterView.H3;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        e eVar2 = eVar;
        if (eVar2 != null) {
            chatActivityEnterView.S3 = new qy1(this, chatActivityEnterView.getContext(), eVar2, edfVar, chatActivityEnterView.N4);
            vy1 vy1Var = chatActivityEnterView.R3;
            if (vy1Var != null) {
                vy1Var.z(true);
            }
            eVar2.showDialog(chatActivityEnterView.S3);
        }
    }

    @Override // a34
    public final boolean g() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        return chatActivityEnterView.I3 == zhf.h(chatActivityEnterView.U).e();
    }

    @Override // a34
    public final void h(int i) {
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.g2(i, true);
        if (i != 0) {
            chatActivityEnterView.h2(true, true, false, i == 1);
        }
        if (chatActivityEnterView.q4 && chatActivityEnterView.J2 == 2) {
            chatActivityEnterView.S();
        }
    }

    @Override // a34
    public final boolean i() {
        return true;
    }

    @Override // a34
    public final boolean j() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        TextView textView = chatActivityEnterView.P8;
        if (textView == null) {
            textView = chatActivityEnterView.I0;
        }
        if (textView == null || textView.length() == 0) {
            return false;
        }
        textView.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // a34
    public final void k(String str) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        EditText editText = chatActivityEnterView.P8;
        if (editText == null) {
            editText = chatActivityEnterView.I0;
        }
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            try {
                chatActivityEnterView.K3 = (byte) 2;
                CharSequence m = wx3.m(str, editText.getPaint().getFontMetricsInt(), false, null, 0);
                editText.setText(editText.getText().insert(selectionEnd, m));
                int length = selectionEnd + m.length();
                editText.setSelection(length, length);
            } catch (Exception e) {
                qe4.g(e, true);
            }
        } finally {
            chatActivityEnterView.K3 = (byte) 0;
        }
    }

    @Override // a34
    public final void l(szc szcVar) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        cw6.e0(chatActivityEnterView.U).j2(chatActivityEnterView.G3, szcVar, 2, chatActivityEnterView.H3, false, false);
    }

    @Override // a34
    public final void m() {
        Activity activity;
        ChatActivityEnterView chatActivityEnterView = this.a;
        wu1 wu1Var = chatActivityEnterView.H3;
        if (wu1Var == null || (activity = chatActivityEnterView.G3) == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, chatActivityEnterView.N4, activity);
        String M0 = rf6.M0(2131751991, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131751992, null);
        alertDialog$Builder.j(rf6.M0(2131752022, null), new xc1(this, (byte) 14));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        wu1Var.showDialog(bfVar);
    }

    @Override // a34
    public final float n() {
        return this.a.A0;
    }

    @Override // a34
    public final void o() {
        e eVar = this.a.H3;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        eVar.showDialog(new gq8(eVar, 11, false));
    }

    @Override // a34
    public final void p(int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.R3.O();
        chatActivityEnterView.R3.a1(i == 3);
        chatActivityEnterView.post(chatActivityEnterView.k4);
    }

    @Override // a34
    public final void q(ArrayList arrayList) {
        wu1 wu1Var = this.a.H3;
        if (wu1Var != null) {
            wu1Var.presentFragment(new StickersActivity(5, arrayList));
        }
    }

    @Override // a34
    public final void r() {
        this.a.invalidate();
    }

    @Override // a34
    public final void s(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
        B(view, obj, str, obj2, z, i, i2, null, false);
    }

    @Override // a34
    public final void t() {
        wu1 wu1Var = this.a.H3;
        if (wu1Var != null) {
            wu1Var.presentFragment(new StickersActivity(0, null));
        }
    }

    @Override // a34
    public final void u(long j, TLRPC.Document document, String str, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        xv3 xv3Var = chatActivityEnterView.P8;
        if (xv3Var == null) {
            xv3Var = chatActivityEnterView.I0;
        }
        pm.h3(new bu0(this, xv3Var, str, document, j, z));
    }

    @Override // a34
    public final void v(View view, TLRPC.Document document, String str, Object obj, v77 v77Var, boolean z, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        cz1 cz1Var = chatActivityEnterView.J0;
        if (chatActivityEnterView.o9) {
            return;
        }
        qy1 qy1Var = chatActivityEnterView.S3;
        if (qy1Var != null) {
            qy1Var.dismiss();
            chatActivityEnterView.S3 = null;
        }
        if (chatActivityEnterView.K0 > 0 && !e()) {
            vy1 vy1Var = chatActivityEnterView.R3;
            if (vy1Var != null) {
                if (view == null) {
                    view = cz1Var;
                }
                vy1Var.H0(view, ((kpa) cz1Var.c).getText(), true);
                return;
            }
            return;
        }
        if (chatActivityEnterView.r4) {
            if (chatActivityEnterView.J2 != 0) {
                chatActivityEnterView.g2(0, true);
                ny1 ny1Var = chatActivityEnterView.Y0;
                long j = -1;
                if (document != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= document.attributes.size()) {
                            break;
                        }
                        jvb jvbVar = document.attributes.get(i2);
                        if (jvbVar instanceof pvb) {
                            q6c q6cVar = jvbVar.stickerset;
                            if (!(q6cVar instanceof z6c)) {
                                j = q6cVar.id;
                            }
                        } else {
                            i2++;
                        }
                    }
                }
                ny1Var.q(j, true);
                chatActivityEnterView.Y0.y();
            }
            chatActivityEnterView.h2(false, true, false, true);
        }
        chatActivityEnterView.d(document, str, obj, v77Var, false, z, i, 0);
        if (nth.B(chatActivityEnterView.I3) && z77.G3(document, false)) {
            gg7.w1(chatActivityEnterView.V.a).J4(obj, document);
        }
    }

    @Override // a34
    public final void w(rzc rzcVar, q6c q6cVar, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        qy1 qy1Var = chatActivityEnterView.S3;
        if (qy1Var != null && !qy1Var.L) {
            qy1Var.m1.b(rzcVar, q6cVar);
            return;
        }
        e eVar = chatActivityEnterView.H3;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        e eVar2 = eVar;
        if (eVar2 == null || chatActivityEnterView.G3 == null) {
            return;
        }
        if (rzcVar != null) {
            q6cVar = new a7c();
            q6cVar.access_hash = rzcVar.access_hash;
            q6cVar.id = rzcVar.id;
        }
        l7b l7bVar = new l7b(chatActivityEnterView.G3, eVar2, q6cVar, null, chatActivityEnterView, chatActivityEnterView.N4);
        eVar2.showDialog(l7bVar);
        if (z) {
            l7bVar.C0();
        }
    }

    @Override // a34
    public final void x(long j) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        wu1 wu1Var = chatActivityEnterView.H3;
        if (wu1Var != null) {
            if (pm.S1()) {
                chatActivityEnterView.R0(false);
            }
            ch5 ch5Var = new ch5(j);
            ch5Var.q0(chatActivityEnterView.V2);
            wu1Var.presentFragment(ch5Var);
        }
    }

    @Override // a34
    public final boolean y() {
        return this.a.J2 != 0;
    }

    @Override // a34
    public final void z(szc szcVar) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        cw6.e0(chatActivityEnterView.U).j2(chatActivityEnterView.G3, szcVar, 0, chatActivityEnterView.H3, false, false);
    }
}
