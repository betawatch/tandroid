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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class a72 extends h72 {
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        super(chatAttachAlertPhotoLayout);
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override // rl8, xl8
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.W1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        x20 x20Var = chatAttachAlertPhotoLayout.Q;
        ez ezVar = chatAttachAlertPhotoLayout.d.b;
        if (ezVar != null) {
            ezVar.setScaleX(1.0f);
            ezVar.setScaleY(1.0f);
        }
        int childCount = x20Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = x20Var.getChildAt(i);
            if (childAt instanceof tg8) {
                tg8 tg8Var = (tg8) childAt;
                tg8Var.getImageView().getImageReceiver().v0(true, true);
                tg8Var.k(true);
            }
        }
        chatAttachAlertPhotoLayout.M0();
        bm.g3(new hp1(this, (byte) 24), 150L);
        chatAttachAlertPhotoLayout.Q(ChatAttachAlertPhotoLayout.Y1.size());
    }

    @Override // rl8, xl8
    public final void E(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        if (b32Var == null || b32Var.h1 == z) {
            return;
        }
        b32Var.T0(z, true);
        chatAttachAlertPhotoLayout.E1.a(!b32Var.h1, true);
    }

    @Override // rl8, xl8
    public final void F() {
        x20 x20Var = this.b.Q;
        int childCount = x20Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = x20Var.getChildAt(i);
            if (childAt instanceof tg8) {
                ((tg8) childAt).k(true);
            }
        }
    }

    @Override // rl8, xl8
    public final void L(int i, xoc xocVar, boolean z, int i2, int i3, boolean z2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        b32Var.u4 = true;
        boolean z3 = ChatAttachAlertPhotoLayout.W1;
        tu6 y0 = chatAttachAlertPhotoLayout.y0(i);
        if (y0 != null) {
            y0.s = xocVar;
        }
        HashMap hashMap = ChatAttachAlertPhotoLayout.Y1;
        if (hashMap.isEmpty() && y0 != null) {
            chatAttachAlertPhotoLayout.f0(y0, -1);
        }
        if (b32Var.M(b32Var.j0().getText())) {
            return;
        }
        b32Var.C();
        if (PhotoViewer.r0().w7) {
            ArrayList arrayList = ChatAttachAlertPhotoLayout.Z1;
            if (!hashMap.isEmpty()) {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    Object obj = hashMap.get(arrayList.get(i4));
                    if (obj instanceof tu6) {
                        tu6 tu6Var = (tu6) obj;
                        if (i4 == 0) {
                            CharSequence[] charSequenceArr = {PhotoViewer.r0().x7};
                            tu6Var.n = py6.d0(dlc.t0).Y(charSequenceArr, false, true);
                            CharSequence charSequence = charSequenceArr[0];
                            tu6Var.a = charSequence;
                            if (b32Var.M(charSequence)) {
                                return;
                            }
                        } else {
                            tu6Var.a = null;
                        }
                    }
                }
            }
        }
        if (b32Var != null) {
            b32Var.M2 = false;
        }
        PhotoViewer.r0();
        PhotoViewer.r0().P = false;
        PhotoViewer.r0().v2 = false;
        dk.X(b32Var.N2, b32Var.k0(), b32Var.f0() + ChatAttachAlertPhotoLayout.Y1.size(), new t62(this, z, i2, z2));
    }

    @Override // rl8, xl8
    public final yl8 M(ab7 ab7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        gh0 gh0Var;
        yl8 closeIntoObject;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        if (z2 && (gh0Var = b32Var.a2) != null && (closeIntoObject = ((hu5) gh0Var.b).getCloseIntoObject()) != null) {
            return closeIntoObject;
        }
        boolean z3 = ChatAttachAlertPhotoLayout.W1;
        tg8 x0 = chatAttachAlertPhotoLayout.x0(i);
        if (x0 == null) {
            return null;
        }
        int[] iArr = new int[2];
        x0.getImageView().getLocationInWindow(iArr);
        yl8 yl8Var = new yl8();
        yl8Var.b = iArr[0];
        yl8Var.c = iArr[1];
        yl8Var.d = chatAttachAlertPhotoLayout.Q;
        ImageReceiver imageReceiver = x0.getImageView().getImageReceiver();
        yl8Var.a = imageReceiver;
        yl8Var.e = imageReceiver.p();
        yl8Var.k = x0.getScale();
        yl8Var.i = (int) b32Var.i0();
        x0.k(false);
        return yl8Var;
    }

    @Override // rl8, xl8
    public final void X(int i) {
        boolean z = ChatAttachAlertPhotoLayout.W1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        tg8 x0 = chatAttachAlertPhotoLayout.x0(i);
        if (x0 != null) {
            x0.getImageView().r();
            tu6 y0 = chatAttachAlertPhotoLayout.y0(i);
            if (y0 != null) {
                int i2 = y0.C;
                if (y0.g != null) {
                    x0.getImageView().p(y0.g, null, x0.getPlaceholder());
                    return;
                }
                if (y0.c != null) {
                    x0.getImageView().p(y0.c, null, x0.getPlaceholder());
                    return;
                }
                if (y0.I == null) {
                    x0.getImageView().setImageDrawable(x0.getPlaceholder());
                    return;
                }
                x0.getImageView().s(y0.J, y0.K, true);
                if (y0.b) {
                    mf0 imageView = x0.getImageView();
                    StringBuilder l = ps9.l(i2, "vthumb://", ":");
                    l.append(y0.I);
                    imageView.p(l.toString(), null, x0.getPlaceholder());
                    return;
                }
                mf0 imageView2 = x0.getImageView();
                StringBuilder l2 = ps9.l(i2, "thumb://", ":");
                l2.append(y0.I);
                imageView2.p(l2.toString(), null, x0.getPlaceholder());
            }
        }
    }

    @Override // rl8, xl8
    public final long a() {
        e eVar = this.b.d.k1;
        if (eVar instanceof gw1) {
            return ((gw1) eVar).a();
        }
        return 0L;
    }

    @Override // rl8, xl8
    public final void b0(int i) {
        boolean z = ChatAttachAlertPhotoLayout.W1;
        tg8 x0 = this.b.x0(i);
        if (x0 != null) {
            x0.k(true);
        }
    }

    @Override // rl8, xl8
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.W1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        chatAttachAlertPhotoLayout.K0();
        chatAttachAlertPhotoLayout.P0(-1, true);
    }

    @Override // rl8, xl8
    public final void f(CharSequence charSequence) {
        CharSequence charSequence2;
        ArrayList arrayList;
        HashMap hashMap = ChatAttachAlertPhotoLayout.Y1;
        if (hashMap.size() > 0) {
            ArrayList arrayList2 = ChatAttachAlertPhotoLayout.Z1;
            if (arrayList2.size() > 0) {
                Object obj = hashMap.get(arrayList2.get(0));
                if (obj instanceof tu6) {
                    tu6 tu6Var = (tu6) obj;
                    charSequence2 = tu6Var.a;
                    arrayList = tu6Var.n;
                } else {
                    charSequence2 = null;
                    arrayList = null;
                }
                if (obj instanceof xu6) {
                    xu6 xu6Var = (xu6) obj;
                    charSequence2 = xu6Var.I;
                    arrayList = xu6Var.n;
                }
                ArrayList arrayList3 = arrayList;
                if (charSequence2 != null && arrayList3 != null) {
                    CharSequence spannableStringBuilder = !(charSequence2 instanceof Spannable) ? new SpannableStringBuilder(charSequence2) : charSequence2;
                    ab7.b(spannableStringBuilder, arrayList3, false, false, false, false, 0);
                    charSequence2 = spannableStringBuilder;
                }
                this.b.d.j0().setText(bn.cloneSpans(charSequence2, 3));
            }
        }
    }

    @Override // rl8, xl8
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.W1;
    }

    @Override // rl8, xl8
    public final vt5 k(int i) {
        boolean z = ChatAttachAlertPhotoLayout.W1;
        tg8 x0 = this.b.x0(i);
        if (x0 != null) {
            return x0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override // rl8, xl8
    public final boolean l() {
        b32 b32Var = this.b.d;
        return b32Var != null && (b32Var.k1 instanceof gw1);
    }

    @Override // rl8, xl8
    public final boolean p() {
        b32 b32Var = this.b.d;
        return (b32Var == null || b32Var.L2 == null) ? false : true;
    }

    @Override // rl8, xl8
    public final void r() {
        boolean z = ChatAttachAlertPhotoLayout.W1;
        this.b.P0(-1, false);
    }

    @Override // rl8, xl8
    public final boolean v() {
        ab7 ab7Var;
        b32 b32Var = this.b.d;
        return (b32Var == null || (ab7Var = b32Var.L2) == null || !ab7Var.t5()) ? false : true;
    }

    @Override // rl8, xl8
    public final boolean y() {
        b32 b32Var = this.b.d;
        return (b32Var.G0 || b32Var.I0) ? false : true;
    }

    @Override // rl8, xl8
    public final boolean z() {
        b32 b32Var = this.b.d;
        return b32Var != null && b32Var.h1;
    }
}
