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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class fz1 implements y24 {
    public final /* synthetic */ ChatActivityEnterView a;

    public fz1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // y24
    public final boolean A() {
        return this.a.o4;
    }

    public final void B(View view, Object obj, String str, Object obj2, boolean z, int i, int i2, sr6 sr6Var, boolean z2) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        qz1 qz1Var = chatActivityEnterView.G0;
        ov1 ov1Var = chatActivityEnterView.E3;
        dv1 dv1Var = chatActivityEnterView.K3;
        if (dv1Var != null && ov1Var != null && dv1Var.f) {
            ov1Var.sc();
            return;
        }
        if (c() && i == 0) {
            ij.I(chatActivityEnterView.D3, ov1Var.a(), new cz1(this, view, obj, str, obj2, sr6Var, z2), chatActivityEnterView.K4);
            return;
        }
        if (chatActivityEnterView.H0 <= 0 || c()) {
            ij.X(chatActivityEnterView.R, chatActivityEnterView.F3, 1, new cx1(this, obj, sr6Var, z, i, i2, z2, str, obj2));
            return;
        }
        mz1 mz1Var = chatActivityEnterView.O3;
        if (mz1Var != null) {
            mz1Var.a1(view != null ? view : qz1Var, ((dra) qz1Var.c).getText(), true);
        }
    }

    @Override // y24
    public final long a() {
        return this.a.F3;
    }

    @Override // y24
    public final boolean b() {
        ov1 ov1Var = this.a.E3;
        return ov1Var != null && ov1Var.L4();
    }

    @Override // y24
    public final boolean c() {
        ov1 ov1Var = this.a.E3;
        return ov1Var != null && ov1Var.V7();
    }

    @Override // y24
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        ez1 ez1Var = chatActivityEnterView.P3;
        if (ez1Var != null && !ez1Var.I) {
            ez1Var.j1.b(stickerSet, inputStickerSet);
            return;
        }
        e eVar = chatActivityEnterView.E3;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        e eVar2 = eVar;
        if (eVar2 == null || chatActivityEnterView.D3 == null) {
            return;
        }
        if (stickerSet != null) {
            inputStickerSet = new TLRPC.TL_inputStickerSetID();
            inputStickerSet.access_hash = stickerSet.access_hash;
            inputStickerSet.id = stickerSet.id;
        }
        t9b t9bVar = new t9b(chatActivityEnterView.D3, eVar2, inputStickerSet, null, chatActivityEnterView, chatActivityEnterView.K4);
        eVar2.showDialog(t9bVar);
        if (z) {
            t9bVar.C0();
        }
    }

    @Override // y24
    public final void e(Object obj, Object obj2) {
        File file;
        ChatActivityEnterView chatActivityEnterView = this.a;
        ov1 ov1Var = chatActivityEnterView.E3;
        if (ov1Var != null) {
            PhotoViewer.r0().T1(null, ov1Var, ov1Var.Da);
            if (obj instanceof TLRPC.Document) {
                vd4.H(chatActivityEnterView.R);
                file = vd4.J((TLRPC.Document) obj);
            } else {
                file = null;
            }
            if (file != null) {
                File file2 = new File(vd4.A(4), file.getName());
                if (!file.exists()) {
                    if (!file2.exists()) {
                        return;
                    } else {
                        file = file2;
                    }
                }
                ArrayList arrayList = new ArrayList();
                sr6 sr6Var = new sr6(0, file.getAbsolutePath(), 0, false, 0, 0);
                sr6Var.a = null;
                sr6Var.b = true;
                arrayList.add(sr6Var);
                PhotoViewer.r0().o1(arrayList, 0, 12, false, new dz1(this, obj, obj2, sr6Var), chatActivityEnterView.E3);
            }
        }
    }

    @Override // y24
    public final int f() {
        int threadMessageId;
        threadMessageId = this.a.getThreadMessageId();
        return threadMessageId;
    }

    @Override // y24
    public final void g(fbc fbcVar) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        e eVar = chatActivityEnterView.E3;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        e eVar2 = eVar;
        if (eVar2 != null) {
            chatActivityEnterView.P3 = new ez1(this, chatActivityEnterView.getContext(), eVar2, fbcVar, chatActivityEnterView.K4);
            mz1 mz1Var = chatActivityEnterView.O3;
            if (mz1Var != null) {
                mz1Var.p(true);
            }
            eVar2.showDialog(chatActivityEnterView.P3);
        }
    }

    @Override // y24
    public final boolean h() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        return chatActivityEnterView.F3 == bgc.h(chatActivityEnterView.R).e();
    }

    @Override // y24
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        ov6.d0(chatActivityEnterView.R).i2(chatActivityEnterView.D3, stickerSetCovered, 0, chatActivityEnterView.E3, false, false);
    }

    @Override // y24
    public final void j(int i) {
        int i2 = ChatActivityEnterView.X7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.Z1(i, true);
        if (i != 0) {
            chatActivityEnterView.a2(true, true, false, i == 1);
        }
        if (chatActivityEnterView.n4 && chatActivityEnterView.G2 == 2) {
            chatActivityEnterView.R();
        }
    }

    @Override // y24
    public final boolean k() {
        return true;
    }

    @Override // y24
    public final boolean l() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        TextView textView = chatActivityEnterView.w7;
        if (textView == null) {
            textView = chatActivityEnterView.F0;
        }
        if (textView == null || textView.length() == 0) {
            return false;
        }
        textView.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // y24
    public final void m(String str) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        EditText editText = chatActivityEnterView.w7;
        if (editText == null) {
            editText = chatActivityEnterView.F0;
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
                chatActivityEnterView.H3 = (byte) 2;
                CharSequence m = zw3.m(str, editText.getPaint().getFontMetricsInt(), false, null, 0);
                editText.setText(editText.getText().insert(selectionEnd, m));
                int length = selectionEnd + m.length();
                editText.setSelection(length, length);
            } catch (Exception e) {
                ae4.g(e, true);
            }
        } finally {
            chatActivityEnterView.H3 = (byte) 0;
        }
    }

    @Override // y24
    public final void n() {
        Activity activity;
        ChatActivityEnterView chatActivityEnterView = this.a;
        ov1 ov1Var = chatActivityEnterView.E3;
        if (ov1Var == null || (activity = chatActivityEnterView.D3) == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, chatActivityEnterView.K4, activity);
        String M0 = ve6.M0(2131752025, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ve6.M0(2131752026, null);
        alertDialog$Builder.j(ve6.M0(2131752056, null), new fe1(this, (byte) 13));
        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
        ov1Var.showDialog(hdVar);
    }

    @Override // y24
    public final float o() {
        return this.a.x0;
    }

    @Override // y24
    public final void p() {
        e eVar = this.a.E3;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        eVar.showDialog(new np8(eVar, 11, false));
    }

    @Override // y24
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        ov6.d0(chatActivityEnterView.R).i2(chatActivityEnterView.D3, stickerSetCovered, 2, chatActivityEnterView.E3, false, false);
    }

    @Override // y24
    public final void r(int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.O3.B();
        chatActivityEnterView.O3.E1(i == 3);
        chatActivityEnterView.post(chatActivityEnterView.h4);
    }

    @Override // y24
    public final void s(ArrayList arrayList) {
        ov1 ov1Var = this.a.E3;
        if (ov1Var != null) {
            ov1Var.presentFragment(new StickersActivity(5, arrayList));
        }
    }

    @Override // y24
    public final void t() {
        this.a.invalidate();
    }

    @Override // y24
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
        B(view, obj, str, obj2, z, i, i2, null, false);
    }

    @Override // y24
    public final void v() {
        ov1 ov1Var = this.a.E3;
        if (ov1Var != null) {
            ov1Var.presentFragment(new StickersActivity(0, null));
        }
    }

    @Override // y24
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        gv3 gv3Var = chatActivityEnterView.w7;
        if (gv3Var == null) {
            gv3Var = chatActivityEnterView.F0;
        }
        gl.d3(new gt0(this, gv3Var, str, document, j, z));
    }

    @Override // y24
    public final void x(View view, TLRPC.Document document, String str, Object obj, w77 w77Var, boolean z, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        qz1 qz1Var = chatActivityEnterView.G0;
        if (chatActivityEnterView.T7) {
            return;
        }
        ez1 ez1Var = chatActivityEnterView.P3;
        if (ez1Var != null) {
            ez1Var.dismiss();
            chatActivityEnterView.P3 = null;
        }
        if (chatActivityEnterView.H0 > 0 && !c()) {
            mz1 mz1Var = chatActivityEnterView.O3;
            if (mz1Var != null) {
                if (view == null) {
                    view = qz1Var;
                }
                mz1Var.a1(view, ((dra) qz1Var.c).getText(), true);
                return;
            }
            return;
        }
        if (chatActivityEnterView.o4) {
            if (chatActivityEnterView.G2 != 0) {
                chatActivityEnterView.Z1(0, true);
                bz1 bz1Var = chatActivityEnterView.V0;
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
                bz1Var.q(j, true);
                chatActivityEnterView.V0.z();
            }
            chatActivityEnterView.a2(false, true, false, true);
        }
        chatActivityEnterView.e(document, str, obj, w77Var, false, z, i, 0);
        if (bh3.B(chatActivityEnterView.F3) && a87.s3(document, false)) {
            fg7.s1(chatActivityEnterView.S.a).E4(obj, document);
        }
    }

    @Override // y24
    public final void y(long j) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        ov1 ov1Var = chatActivityEnterView.E3;
        if (ov1Var != null) {
            if (gl.P1()) {
                chatActivityEnterView.N0(false);
            }
            ng5 ng5Var = new ng5(j);
            ng5Var.i0(chatActivityEnterView.S2);
            ov1Var.presentFragment(ng5Var);
        }
    }

    @Override // y24
    public final boolean z() {
        return this.a.G2 != 0;
    }
}
