// default package

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d52 extends j52 {
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        super(chatAttachAlertPhotoLayout);
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override // kf8, qf8
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        a52 a52Var = chatAttachAlertPhotoLayout.T;
        pz pzVar = chatAttachAlertPhotoLayout.d.b;
        if (pzVar != null) {
            pzVar.setScaleX(1.0f);
            pzVar.setScaleY(1.0f);
        }
        int childCount = a52Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = a52Var.getChildAt(i);
            if (childAt instanceof qa8) {
                qa8 qa8Var = (qa8) childAt;
                qa8Var.getImageView().getImageReceiver().t0(true, true);
                qa8Var.k(true);
            }
        }
        chatAttachAlertPhotoLayout.L0();
        pm.i3(new ko1(this, (byte) 26), 150L);
        chatAttachAlertPhotoLayout.O(ChatAttachAlertPhotoLayout.V1.size());
    }

    @Override // kf8, qf8
    public final void E(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        f12 f12Var = chatAttachAlertPhotoLayout.d;
        if (f12Var == null || f12Var.k1 == z) {
            return;
        }
        f12Var.T0(z, true);
        chatAttachAlertPhotoLayout.B1.a(!f12Var.k1, true);
    }

    @Override // kf8, qf8
    public final void F() {
        a52 a52Var = this.b.T;
        int childCount = a52Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = a52Var.getChildAt(i);
            if (childAt instanceof qa8) {
                ((qa8) childAt).k(true);
            }
        }
    }

    @Override // kf8, qf8
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        f12 f12Var = chatAttachAlertPhotoLayout.d;
        f12Var.x4 = true;
        boolean z3 = ChatAttachAlertPhotoLayout.T1;
        vp6 x0 = chatAttachAlertPhotoLayout.x0(i);
        if (x0 != null) {
            x0.s = bmfVar;
        }
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        if (hashMap.isEmpty() && x0 != null) {
            chatAttachAlertPhotoLayout.e0(x0, -1);
        }
        if (f12Var.L(f12Var.j0().getText())) {
            return;
        }
        f12Var.B();
        if (PhotoViewer.s0().D7) {
            ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
            if (!hashMap.isEmpty()) {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    Object obj = hashMap.get(arrayList.get(i4));
                    if (obj instanceof vp6) {
                        vp6 vp6Var = (vp6) obj;
                        if (i4 == 0) {
                            CharSequence[] charSequenceArr = {PhotoViewer.s0().E7};
                            vp6Var.n = ut6.e0(yhf.w0).Z(charSequenceArr, false, true);
                            CharSequence charSequence = charSequenceArr[0];
                            vp6Var.a = charSequence;
                            if (f12Var.L(charSequence)) {
                                return;
                            }
                        } else {
                            vp6Var.a = null;
                        }
                    }
                }
            }
        }
        if (f12Var != null) {
            f12Var.P2 = false;
        }
        PhotoViewer.s0();
        PhotoViewer.s0().S = false;
        PhotoViewer.s0().y2 = false;
        sk.X(f12Var.Q2, f12Var.k0(), f12Var.e0() + ChatAttachAlertPhotoLayout.V1.size(), new v42(this, z, i2, z2));
    }

    @Override // kf8, qf8
    public final rf8 M(n57 n57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ph0 ph0Var;
        rf8 closeIntoObject;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        f12 f12Var = chatAttachAlertPhotoLayout.d;
        if (z2 && (ph0Var = f12Var.d2) != null && (closeIntoObject = ((ip5) ph0Var.b).getCloseIntoObject()) != null) {
            return closeIntoObject;
        }
        boolean z3 = ChatAttachAlertPhotoLayout.T1;
        qa8 w0 = chatAttachAlertPhotoLayout.w0(i);
        if (w0 == null) {
            return null;
        }
        int[] iArr = new int[2];
        w0.getImageView().getLocationInWindow(iArr);
        rf8 rf8Var = new rf8();
        rf8Var.b = iArr[0];
        rf8Var.c = iArr[1];
        rf8Var.d = chatAttachAlertPhotoLayout.T;
        ImageReceiver imageReceiver = w0.getImageView().getImageReceiver();
        rf8Var.a = imageReceiver;
        rf8Var.e = imageReceiver.o();
        rf8Var.k = w0.getScale();
        rf8Var.i = (int) f12Var.i0();
        w0.k(false);
        return rf8Var;
    }

    @Override // kf8, qf8
    public final void X(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        qa8 w0 = chatAttachAlertPhotoLayout.w0(i);
        if (w0 != null) {
            w0.getImageView().r();
            vp6 x0 = chatAttachAlertPhotoLayout.x0(i);
            if (x0 != null) {
                int i2 = x0.C;
                if (x0.g != null) {
                    w0.getImageView().p(x0.g, null, w0.getPlaceholder());
                    return;
                }
                if (x0.c != null) {
                    w0.getImageView().p(x0.c, null, w0.getPlaceholder());
                    return;
                }
                if (x0.I == null) {
                    w0.getImageView().setImageDrawable(w0.getPlaceholder());
                    return;
                }
                w0.getImageView().s(x0.J, x0.K, true);
                if (x0.b) {
                    vf0 imageView = w0.getImageView();
                    StringBuilder m = dja.m(i2, "vthumb://", ":");
                    m.append(x0.I);
                    imageView.p(m.toString(), null, w0.getPlaceholder());
                    return;
                }
                vf0 imageView2 = w0.getImageView();
                StringBuilder m2 = dja.m(i2, "thumb://", ":");
                m2.append(x0.I);
                imageView2.p(m2.toString(), null, w0.getPlaceholder());
            }
        }
    }

    @Override // kf8, qf8
    public final long a() {
        e eVar = this.b.d.n1;
        if (eVar instanceof ku1) {
            return ((ku1) eVar).a();
        }
        return 0L;
    }

    @Override // kf8, qf8
    public final void b0(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        qa8 w0 = this.b.w0(i);
        if (w0 != null) {
            w0.k(true);
        }
    }

    @Override // kf8, qf8
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        chatAttachAlertPhotoLayout.J0();
        chatAttachAlertPhotoLayout.O0(-1, true);
    }

    @Override // kf8, qf8
    public final void f(CharSequence charSequence) {
        CharSequence charSequence2;
        ArrayList arrayList;
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        if (hashMap.size() > 0) {
            ArrayList arrayList2 = ChatAttachAlertPhotoLayout.W1;
            if (arrayList2.size() > 0) {
                Object obj = hashMap.get(arrayList2.get(0));
                if (obj instanceof vp6) {
                    vp6 vp6Var = (vp6) obj;
                    charSequence2 = vp6Var.a;
                    arrayList = vp6Var.n;
                } else {
                    charSequence2 = null;
                    arrayList = null;
                }
                if (obj instanceof zp6) {
                    zp6 zp6Var = (zp6) obj;
                    charSequence2 = zp6Var.I;
                    arrayList = zp6Var.n;
                }
                ArrayList arrayList3 = arrayList;
                if (charSequence2 != null && arrayList3 != null) {
                    CharSequence spannableStringBuilder = !(charSequence2 instanceof Spannable) ? new SpannableStringBuilder(charSequence2) : charSequence2;
                    n57.b(spannableStringBuilder, arrayList3, false, false, false, false, 0);
                    charSequence2 = spannableStringBuilder;
                }
                this.b.d.j0().setText(pn.cloneSpans(charSequence2, 3));
            }
        }
    }

    @Override // kf8, qf8
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
    }

    @Override // kf8, qf8
    public final xo5 k(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        qa8 w0 = this.b.w0(i);
        if (w0 != null) {
            return w0.getImageView().getImageReceiver().o();
        }
        return null;
    }

    @Override // kf8, qf8
    public final boolean l() {
        f12 f12Var = this.b.d;
        return f12Var != null && (f12Var.n1 instanceof ku1);
    }

    @Override // kf8, qf8
    public final boolean p() {
        f12 f12Var = this.b.d;
        return (f12Var == null || f12Var.O2 == null) ? false : true;
    }

    @Override // kf8, qf8
    public final void r() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        this.b.O0(-1, false);
    }

    @Override // kf8, qf8
    public final boolean v() {
        n57 n57Var;
        f12 f12Var = this.b.d;
        return (f12Var == null || (n57Var = f12Var.O2) == null || !n57Var.F5()) ? false : true;
    }

    @Override // kf8, qf8
    public final boolean y() {
        f12 f12Var = this.b.d;
        return (f12Var.J0 || f12Var.L0) ? false : true;
    }

    @Override // kf8, qf8
    public final boolean z() {
        f12 f12Var = this.b.d;
        return f12Var != null && f12Var.k1;
    }
}
