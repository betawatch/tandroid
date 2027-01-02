// default package

import android.app.Activity;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ey1 implements i14 {
    public final /* synthetic */ ChatActivityEnterView a;

    public ey1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // i14
    public final void B1() {
        e eVar = this.a.H3;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        eVar.showDialog(new gn8(eVar, 11, false));
    }

    @Override // i14
    public final void D0(String str) {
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
                CharSequence m = lw3.m(str, editText.getPaint().getFontMetricsInt(), false, null, 0);
                editText.setText(editText.getText().insert(selectionEnd, m));
                int length = selectionEnd + m.length();
                editText.setSelection(length, length);
            } catch (Exception e) {
                xc4.g(e, true);
            }
        } finally {
            chatActivityEnterView.K3 = (byte) 0;
        }
    }

    @Override // i14
    public final void E(Object obj, Object obj2) {
        File file;
        ChatActivityEnterView chatActivityEnterView = this.a;
        ku1 ku1Var = chatActivityEnterView.H3;
        if (ku1Var != null) {
            PhotoViewer.s0().U1(null, ku1Var, ku1Var.Na);
            if (obj instanceof dsb) {
                sc4.I(chatActivityEnterView.U);
                file = sc4.L((dsb) obj);
            } else {
                file = null;
            }
            if (file != null) {
                File file2 = new File(sc4.B(4), file.getName());
                if (!file.exists()) {
                    if (!file2.exists()) {
                        return;
                    } else {
                        file = file2;
                    }
                }
                ArrayList arrayList = new ArrayList();
                vp6 vp6Var = new vp6(0, file.getAbsolutePath(), 0, false, 0, 0);
                vp6Var.a = null;
                vp6Var.b = true;
                arrayList.add(vp6Var);
                PhotoViewer.s0().p1(arrayList, 0, 12, false, new cy1(this, obj, obj2, vp6Var), chatActivityEnterView.H3);
            }
        }
    }

    @Override // i14
    public final int G() {
        int threadMessageId;
        threadMessageId = this.a.getThreadMessageId();
        return threadMessageId;
    }

    @Override // i14
    public final void G2(uzc uzcVar, a5c a5cVar, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        dy1 dy1Var = chatActivityEnterView.S3;
        if (dy1Var != null && !dy1Var.L) {
            dy1Var.m1.b(uzcVar, a5cVar);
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
        if (uzcVar != null) {
            a5cVar = new k5c();
            a5cVar.access_hash = uzcVar.access_hash;
            a5cVar.id = uzcVar.id;
        }
        i2b i2bVar = new i2b(chatActivityEnterView.G3, eVar2, a5cVar, null, chatActivityEnterView, chatActivityEnterView.N4);
        eVar2.showDialog(i2bVar);
        if (z) {
            i2bVar.D0();
        }
    }

    @Override // i14
    public final void H1(int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.R3.c0();
        chatActivityEnterView.R3.q1(i == 3);
        chatActivityEnterView.post(chatActivityEnterView.k4);
    }

    @Override // i14
    public final void H2(long j) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        ku1 ku1Var = chatActivityEnterView.H3;
        if (ku1Var != null) {
            if (pm.S1()) {
                chatActivityEnterView.R0(false);
            }
            gf5 gf5Var = new gf5(j);
            gf5Var.r0(chatActivityEnterView.V2);
            ku1Var.presentFragment(gf5Var);
        }
    }

    @Override // i14
    public final boolean J2() {
        return this.a.J2 != 0;
    }

    @Override // i14
    public final void M2(vzc vzcVar) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        ut6.e0(chatActivityEnterView.U).j2(chatActivityEnterView.G3, vzcVar, 0, chatActivityEnterView.H3, false, false);
    }

    @Override // i14
    public final void O(View view, dsb dsbVar, String str, Object obj, j57 j57Var, boolean z, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        py1 py1Var = chatActivityEnterView.J0;
        if (chatActivityEnterView.o9) {
            return;
        }
        dy1 dy1Var = chatActivityEnterView.S3;
        if (dy1Var != null) {
            dy1Var.dismiss();
            chatActivityEnterView.S3 = null;
        }
        if (chatActivityEnterView.K0 > 0 && !f()) {
            iy1 iy1Var = chatActivityEnterView.R3;
            if (iy1Var != null) {
                if (view == null) {
                    view = py1Var;
                }
                iy1Var.R0(view, ((nka) py1Var.c).getText(), true);
                return;
            }
            return;
        }
        if (chatActivityEnterView.r4) {
            if (chatActivityEnterView.J2 != 0) {
                chatActivityEnterView.g2(0, true);
                ay1 ay1Var = chatActivityEnterView.Y0;
                long j = -1;
                if (dsbVar != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= dsbVar.attributes.size()) {
                            break;
                        }
                        esb esbVar = dsbVar.attributes.get(i2);
                        if (esbVar instanceof msb) {
                            a5c a5cVar = esbVar.stickerset;
                            if (!(a5cVar instanceof j5c)) {
                                j = a5cVar.id;
                            }
                        } else {
                            i2++;
                        }
                    }
                }
                ay1Var.q(j, true);
                chatActivityEnterView.Y0.y();
            }
            chatActivityEnterView.h2(false, true, false, true);
        }
        chatActivityEnterView.r(dsbVar, str, obj, j57Var, false, z, i, 0);
        if (pth.B(chatActivityEnterView.I3) && n57.F3(dsbVar, false)) {
            rd7.w1(chatActivityEnterView.V.a).J4(dsbVar, obj);
        }
    }

    @Override // i14
    public final boolean P2() {
        return this.a.r4;
    }

    @Override // i14
    public final void R(ddf ddfVar) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        e eVar = chatActivityEnterView.H3;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        e eVar2 = eVar;
        if (eVar2 != null) {
            chatActivityEnterView.S3 = new dy1(this, chatActivityEnterView.getContext(), eVar2, ddfVar, chatActivityEnterView.N4);
            iy1 iy1Var = chatActivityEnterView.R3;
            if (iy1Var != null) {
                iy1Var.D(true);
            }
            eVar2.showDialog(chatActivityEnterView.S3);
        }
    }

    @Override // i14
    public final void W1(ArrayList arrayList) {
        ku1 ku1Var = this.a.H3;
        if (ku1Var != null) {
            ku1Var.presentFragment(new StickersActivity(5, arrayList));
        }
    }

    @Override // i14
    public final void Y1() {
        this.a.invalidate();
    }

    @Override // i14
    public final long a() {
        return this.a.I3;
    }

    @Override // i14
    public final boolean a0() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        return chatActivityEnterView.I3 == yhf.h(chatActivityEnterView.U).e();
    }

    @Override // i14, f2b
    public final boolean b() {
        ku1 ku1Var = this.a.H3;
        return ku1Var != null && ku1Var.T4();
    }

    public final void c(View view, Object obj, String str, Object obj2, boolean z, int i, int i2, vp6 vp6Var, boolean z2) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        py1 py1Var = chatActivityEnterView.J0;
        ku1 ku1Var = chatActivityEnterView.H3;
        bu1 bu1Var = chatActivityEnterView.N3;
        if (bu1Var != null && ku1Var != null && bu1Var.f) {
            ku1Var.Lc();
            return;
        }
        if (f() && i == 0) {
            sk.I(chatActivityEnterView.G3, ku1Var.a(), new by1(this, view, obj, str, obj2, vp6Var, z2), chatActivityEnterView.N4);
            return;
        }
        if (chatActivityEnterView.K0 <= 0 || f()) {
            sk.X(chatActivityEnterView.U, chatActivityEnterView.I3, 1, new dv1(this, obj, vp6Var, z, i, i2, z2, str, obj2));
            return;
        }
        iy1 iy1Var = chatActivityEnterView.R3;
        if (iy1Var != null) {
            iy1Var.R0(view != null ? view : py1Var, ((nka) py1Var.c).getText(), true);
        }
    }

    @Override // i14
    public final void e1(vzc vzcVar) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        ut6.e0(chatActivityEnterView.U).j2(chatActivityEnterView.G3, vzcVar, 2, chatActivityEnterView.H3, false, false);
    }

    @Override // i14, f2b
    public final boolean f() {
        ku1 ku1Var = this.a.H3;
        return ku1Var != null && ku1Var.f8();
    }

    @Override // i14
    public final void i1() {
        Activity activity;
        ChatActivityEnterView chatActivityEnterView = this.a;
        ku1 ku1Var = chatActivityEnterView.H3;
        if (ku1Var == null || (activity = chatActivityEnterView.G3) == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, chatActivityEnterView.N4, activity);
        String M0 = md6.M0(2131751991, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(2131751992, null);
        alertDialog$Builder.j(md6.M0(2131752022, null), new rc1((Object) this, (byte) 14));
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        ku1Var.showDialog(bfVar);
    }

    @Override // i14
    public final void k2(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
        c(view, obj, str, obj2, z, i, i2, null, false);
    }

    @Override // i14
    public final void l1(long j, dsb dsbVar, String str, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        ou3 ou3Var = chatActivityEnterView.P8;
        if (ou3Var == null) {
            ou3Var = chatActivityEnterView.I0;
        }
        pm.h3(new yt0(this, ou3Var, str, dsbVar, j, z));
    }

    @Override // i14
    public final void m0(int i) {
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

    @Override // i14
    public final void o2() {
        ku1 ku1Var = this.a.H3;
        if (ku1Var != null) {
            ku1Var.presentFragment(new StickersActivity(0, null));
        }
    }

    @Override // i14
    public final boolean s0() {
        return true;
    }

    @Override // i14
    public final float x1() {
        return this.a.A0;
    }

    @Override // i14
    public final boolean z0() {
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
}
