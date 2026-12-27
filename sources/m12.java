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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class m12 implements j84 {
    public final /* synthetic */ ChatActivityEnterView a;

    public m12(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // j84
    public final boolean A() {
        return this.a.r4;
    }

    public final void B(View view, Object obj, String str, Object obj2, boolean z, int i, int i2, f17 f17Var, boolean z2) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        z12 z12Var = chatActivityEnterView.J0;
        qx1 qx1Var = chatActivityEnterView.H3;
        fx1 fx1Var = chatActivityEnterView.N3;
        if (fx1Var != null && qx1Var != null && fx1Var.f) {
            qx1Var.Jc();
            return;
        }
        if (d() && i == 0) {
            dl.I(chatActivityEnterView.G3, qx1Var.a(), new j12(this, view, obj, str, obj2, f17Var, z2), chatActivityEnterView.N4);
            return;
        }
        if (chatActivityEnterView.K0 <= 0 || d()) {
            dl.X(chatActivityEnterView.U, chatActivityEnterView.I3, 1, new gy1(this, obj, f17Var, z, i, i2, z2, str, obj2));
            return;
        }
        s12 s12Var = chatActivityEnterView.R3;
        if (s12Var != null) {
            s12Var.I0(view != null ? view : z12Var, ((j4b) z12Var.c).getText(), true);
        }
    }

    @Override // j84
    public final long a() {
        return this.a.I3;
    }

    @Override // j84
    public final boolean b() {
        qx1 qx1Var = this.a.H3;
        return qx1Var != null && qx1Var.T4();
    }

    @Override // j84
    public final void c(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        l12 l12Var = chatActivityEnterView.S3;
        if (l12Var != null && !l12Var.L) {
            l12Var.m1.b(stickerSet, inputStickerSet);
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
        if (stickerSet != null) {
            inputStickerSet = new TLRPC.TL_inputStickerSetID();
            inputStickerSet.access_hash = stickerSet.access_hash;
            inputStickerSet.id = stickerSet.id;
        }
        cnb cnbVar = new cnb(chatActivityEnterView.G3, eVar2, inputStickerSet, null, chatActivityEnterView, chatActivityEnterView.N4);
        eVar2.showDialog(cnbVar);
        if (z) {
            cnbVar.D0();
        }
    }

    @Override // j84
    public final boolean d() {
        qx1 qx1Var = this.a.H3;
        return qx1Var != null && qx1Var.f8();
    }

    @Override // j84
    public final void e(Object obj, Object obj2) {
        File file;
        ChatActivityEnterView chatActivityEnterView = this.a;
        qx1 qx1Var = chatActivityEnterView.H3;
        if (qx1Var != null) {
            PhotoViewer.s0().U1(null, qx1Var, qx1Var.Na);
            if (obj instanceof TLRPC.Document) {
                gk4.I(chatActivityEnterView.U);
                file = gk4.L((TLRPC.Document) obj);
            } else {
                file = null;
            }
            if (file != null) {
                File file2 = new File(gk4.B(4), file.getName());
                if (!file.exists()) {
                    if (!file2.exists()) {
                        return;
                    } else {
                        file = file2;
                    }
                }
                ArrayList arrayList = new ArrayList();
                f17 f17Var = new f17(0, file.getAbsolutePath(), 0, false, 0, 0);
                f17Var.a = null;
                f17Var.b = true;
                arrayList.add(f17Var);
                PhotoViewer.s0().p1(arrayList, 0, 12, false, new k12(this, obj, obj2, f17Var), chatActivityEnterView.H3);
            }
        }
    }

    @Override // j84
    public final int f() {
        int threadMessageId;
        threadMessageId = this.a.getThreadMessageId();
        return threadMessageId;
    }

    @Override // j84
    public final void g(b9e b9eVar) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        e eVar = chatActivityEnterView.H3;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        e eVar2 = eVar;
        if (eVar2 != null) {
            chatActivityEnterView.S3 = new l12(this, chatActivityEnterView.getContext(), eVar2, b9eVar, chatActivityEnterView.N4);
            s12 s12Var = chatActivityEnterView.R3;
            if (s12Var != null) {
                s12Var.k(true);
            }
            eVar2.showDialog(chatActivityEnterView.S3);
        }
    }

    @Override // j84
    public final boolean h() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        return chatActivityEnterView.I3 == aee.h(chatActivityEnterView.U).e();
    }

    @Override // j84
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        c57.e0(chatActivityEnterView.U).j2(chatActivityEnterView.G3, stickerSetCovered, 0, chatActivityEnterView.H3, false, false);
    }

    @Override // j84
    public final void j(int i) {
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.f2(i, true);
        if (i != 0) {
            chatActivityEnterView.g2(true, true, false, i == 1);
        }
        if (chatActivityEnterView.q4 && chatActivityEnterView.J2 == 2) {
            chatActivityEnterView.S();
        }
    }

    @Override // j84
    public final boolean k() {
        return true;
    }

    @Override // j84
    public final boolean l() {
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

    @Override // j84
    public final void m(String str) {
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
                CharSequence m = o24.m(str, editText.getPaint().getFontMetricsInt(), false, null, 0);
                editText.setText(editText.getText().insert(selectionEnd, m));
                int length = selectionEnd + m.length();
                editText.setSelection(length, length);
            } catch (Exception e) {
                lk4.g(e, true);
            }
        } finally {
            chatActivityEnterView.K3 = (byte) 0;
        }
    }

    @Override // j84
    public final void n() {
        Activity activity;
        ChatActivityEnterView chatActivityEnterView = this.a;
        qx1 qx1Var = chatActivityEnterView.H3;
        if (qx1Var == null || (activity = chatActivityEnterView.G3) == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, chatActivityEnterView.N4, activity);
        String M0 = oo6.M0(2131751991, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.M0(2131751992, null);
        alertDialog$Builder.j(oo6.M0(2131752022, null), new te1(this, (byte) 14));
        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        qx1Var.showDialog(dfVar);
    }

    @Override // j84
    public final float o() {
        return this.a.A0;
    }

    @Override // j84
    public final void p() {
        e eVar = this.a.H3;
        if (eVar == null) {
            eVar = LaunchActivity.R();
        }
        eVar.showDialog(new w09(eVar, 11, false));
    }

    @Override // j84
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        c57.e0(chatActivityEnterView.U).j2(chatActivityEnterView.G3, stickerSetCovered, 2, chatActivityEnterView.H3, false, false);
    }

    @Override // j84
    public final void r(int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.R3.v();
        chatActivityEnterView.R3.n1(i == 3);
        chatActivityEnterView.post(chatActivityEnterView.k4);
    }

    @Override // j84
    public final void s(ArrayList arrayList) {
        qx1 qx1Var = this.a.H3;
        if (qx1Var != null) {
            qx1Var.presentFragment(new StickersActivity(5, arrayList));
        }
    }

    @Override // j84
    public final void t() {
        this.a.invalidate();
    }

    @Override // j84
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
        B(view, obj, str, obj2, z, i, i2, null, false);
    }

    @Override // j84
    public final void v() {
        qx1 qx1Var = this.a.H3;
        if (qx1Var != null) {
            qx1Var.presentFragment(new StickersActivity(0, null));
        }
    }

    @Override // j84
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        n04 n04Var = chatActivityEnterView.P8;
        if (n04Var == null) {
            n04Var = chatActivityEnterView.I0;
        }
        an.h3(new mv0(this, n04Var, str, document, j, z));
    }

    @Override // j84
    public final void x(View view, TLRPC.Document document, String str, Object obj, dh7 dh7Var, boolean z, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        z12 z12Var = chatActivityEnterView.J0;
        if (chatActivityEnterView.o9) {
            return;
        }
        l12 l12Var = chatActivityEnterView.S3;
        if (l12Var != null) {
            l12Var.dismiss();
            chatActivityEnterView.S3 = null;
        }
        if (chatActivityEnterView.K0 > 0 && !d()) {
            s12 s12Var = chatActivityEnterView.R3;
            if (s12Var != null) {
                if (view == null) {
                    view = z12Var;
                }
                s12Var.I0(view, ((j4b) z12Var.c).getText(), true);
                return;
            }
            return;
        }
        if (chatActivityEnterView.r4) {
            if (chatActivityEnterView.J2 != 0) {
                chatActivityEnterView.f2(0, true);
                i12 i12Var = chatActivityEnterView.Y0;
                long j = -1;
                if (document != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= document.attributes.size()) {
                            break;
                        }
                        TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i2);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                            TLRPC.InputStickerSet inputStickerSet = documentAttribute.stickerset;
                            if (!(inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty)) {
                                j = inputStickerSet.id;
                            }
                        } else {
                            i2++;
                        }
                    }
                }
                i12Var.q(j, true);
                chatActivityEnterView.Y0.y();
            }
            chatActivityEnterView.g2(false, true, false, true);
        }
        chatActivityEnterView.e(document, str, obj, dh7Var, false, z, i, 0);
        if (cm3.B(chatActivityEnterView.I3) && hh7.E3(document, false)) {
            wp7.w1(chatActivityEnterView.V.a).L4(obj, document);
        }
    }

    @Override // j84
    public final void y(long j) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        qx1 qx1Var = chatActivityEnterView.H3;
        if (qx1Var != null) {
            if (an.S1()) {
                chatActivityEnterView.Q0(false);
            }
            np5 np5Var = new np5(j);
            np5Var.r0(chatActivityEnterView.V2);
            qx1Var.presentFragment(np5Var);
        }
    }

    @Override // j84
    public final boolean z() {
        return this.a.J2 != 0;
    }
}
