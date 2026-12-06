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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class a72 extends g72 {
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        super(chatAttachAlertPhotoLayout);
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override // qj8, wj8
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        x62 x62Var = chatAttachAlertPhotoLayout.Q;
        zy zyVar = chatAttachAlertPhotoLayout.d.b;
        if (zyVar != null) {
            zyVar.setScaleX(1.0f);
            zyVar.setScaleY(1.0f);
        }
        int childCount = x62Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = x62Var.getChildAt(i);
            if (childAt instanceof se8) {
                se8 se8Var = (se8) childAt;
                se8Var.getImageView().getImageReceiver().v0(true, true);
                se8Var.h(true);
            }
        }
        chatAttachAlertPhotoLayout.F0();
        ul.f3(new hp1(this, (byte) 24), 150L);
        chatAttachAlertPhotoLayout.P(ChatAttachAlertPhotoLayout.L1.size());
    }

    @Override // qj8, wj8
    public final void E(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        if (b32Var == null || b32Var.h1 == z) {
            return;
        }
        b32Var.T0(z, true);
        chatAttachAlertPhotoLayout.s1.a(!b32Var.h1, true);
    }

    @Override // qj8, wj8
    public final void F() {
        x62 x62Var = this.b.Q;
        int childCount = x62Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = x62Var.getChildAt(i);
            if (childAt instanceof se8) {
                ((se8) childAt).h(true);
            }
        }
    }

    @Override // qj8, wj8
    public final void L(int i, lmc lmcVar, boolean z, int i2, int i3, boolean z2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        b32Var.u4 = true;
        boolean z3 = ChatAttachAlertPhotoLayout.J1;
        ct6 t0 = chatAttachAlertPhotoLayout.t0(i);
        if (t0 != null) {
            t0.s = lmcVar;
        }
        HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
        if (hashMap.isEmpty() && t0 != null) {
            chatAttachAlertPhotoLayout.e0(t0, -1);
        }
        if (b32Var.M(b32Var.j0().getText())) {
            return;
        }
        b32Var.C();
        if (PhotoViewer.r0().v7) {
            ArrayList arrayList = ChatAttachAlertPhotoLayout.M1;
            if (!hashMap.isEmpty()) {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    Object obj = hashMap.get(arrayList.get(i4));
                    if (obj instanceof ct6) {
                        ct6 ct6Var = (ct6) obj;
                        if (i4 == 0) {
                            CharSequence[] charSequenceArr = {PhotoViewer.r0().w7};
                            ct6Var.n = yw6.d0(uic.t0).Y(charSequenceArr, false, true);
                            CharSequence charSequence = charSequenceArr[0];
                            ct6Var.a = charSequence;
                            if (b32Var.M(charSequence)) {
                                return;
                            }
                        } else {
                            ct6Var.a = null;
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
        xj.X(b32Var.N2, b32Var.k0(), b32Var.f0() + ChatAttachAlertPhotoLayout.L1.size(), new s62(this, z, i2, z2));
    }

    @Override // qj8, wj8
    public final xj8 M(k97 k97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        bh0 bh0Var;
        xj8 closeIntoObject;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        if (z2 && (bh0Var = b32Var.a2) != null && (closeIntoObject = ((hs5) bh0Var.b).getCloseIntoObject()) != null) {
            return closeIntoObject;
        }
        boolean z3 = ChatAttachAlertPhotoLayout.J1;
        se8 s0 = chatAttachAlertPhotoLayout.s0(i);
        if (s0 == null) {
            return null;
        }
        int[] iArr = new int[2];
        s0.getImageView().getLocationInWindow(iArr);
        xj8 xj8Var = new xj8();
        xj8Var.b = iArr[0];
        xj8Var.c = iArr[1];
        xj8Var.d = chatAttachAlertPhotoLayout.Q;
        ImageReceiver imageReceiver = s0.getImageView().getImageReceiver();
        xj8Var.a = imageReceiver;
        xj8Var.e = imageReceiver.p();
        xj8Var.k = s0.getScale();
        xj8Var.i = (int) b32Var.i0();
        s0.h(false);
        return xj8Var;
    }

    @Override // qj8, wj8
    public final void X(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        se8 s0 = chatAttachAlertPhotoLayout.s0(i);
        if (s0 != null) {
            s0.getImageView().r();
            ct6 t0 = chatAttachAlertPhotoLayout.t0(i);
            if (t0 != null) {
                int i2 = t0.C;
                if (t0.g != null) {
                    s0.getImageView().p(t0.g, null, svb.R4);
                    return;
                }
                if (t0.c != null) {
                    s0.getImageView().p(t0.c, null, svb.R4);
                    return;
                }
                if (t0.I == null) {
                    s0.getImageView().setImageDrawable(svb.R4);
                    return;
                }
                s0.getImageView().s(t0.J, t0.K, true);
                if (t0.b) {
                    gf0 imageView = s0.getImageView();
                    StringBuilder m = to9.m(i2, "vthumb://", ":");
                    m.append(t0.I);
                    imageView.p(m.toString(), null, svb.R4);
                    return;
                }
                gf0 imageView2 = s0.getImageView();
                StringBuilder m2 = to9.m(i2, "thumb://", ":");
                m2.append(t0.I);
                imageView2.p(m2.toString(), null, svb.R4);
            }
        }
    }

    @Override // qj8, wj8
    public final long a() {
        e eVar = this.b.d.k1;
        if (eVar instanceof gw1) {
            return ((gw1) eVar).a();
        }
        return 0L;
    }

    @Override // qj8, wj8
    public final void b0(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        se8 s0 = this.b.s0(i);
        if (s0 != null) {
            s0.h(true);
        }
    }

    @Override // qj8, wj8
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        chatAttachAlertPhotoLayout.D0();
        chatAttachAlertPhotoLayout.I0(-1, true);
    }

    @Override // qj8, wj8
    public final void f(CharSequence charSequence) {
        CharSequence charSequence2;
        ArrayList arrayList;
        HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
        if (hashMap.size() > 0) {
            ArrayList arrayList2 = ChatAttachAlertPhotoLayout.M1;
            if (arrayList2.size() > 0) {
                Object obj = hashMap.get(arrayList2.get(0));
                if (obj instanceof ct6) {
                    ct6 ct6Var = (ct6) obj;
                    charSequence2 = ct6Var.a;
                    arrayList = ct6Var.n;
                } else {
                    charSequence2 = null;
                    arrayList = null;
                }
                if (obj instanceof gt6) {
                    gt6 gt6Var = (gt6) obj;
                    charSequence2 = gt6Var.I;
                    arrayList = gt6Var.n;
                }
                ArrayList arrayList3 = arrayList;
                if (charSequence2 != null && arrayList3 != null) {
                    CharSequence spannableStringBuilder = !(charSequence2 instanceof Spannable) ? new SpannableStringBuilder(charSequence2) : charSequence2;
                    k97.b(spannableStringBuilder, arrayList3, false, false, false, false, 0);
                    charSequence2 = spannableStringBuilder;
                }
                this.b.d.j0().setText(um.cloneSpans(charSequence2, 3));
            }
        }
    }

    @Override // qj8, wj8
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
    }

    @Override // qj8, wj8
    public final vr5 k(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        se8 s0 = this.b.s0(i);
        if (s0 != null) {
            return s0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override // qj8, wj8
    public final boolean l() {
        b32 b32Var = this.b.d;
        return b32Var != null && (b32Var.k1 instanceof gw1);
    }

    @Override // qj8, wj8
    public final boolean p() {
        b32 b32Var = this.b.d;
        return (b32Var == null || b32Var.L2 == null) ? false : true;
    }

    @Override // qj8, wj8
    public final void r() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        this.b.I0(-1, false);
    }

    @Override // qj8, wj8
    public final boolean v() {
        k97 k97Var;
        b32 b32Var = this.b.d;
        return (b32Var == null || (k97Var = b32Var.L2) == null || !k97Var.q5()) ? false : true;
    }

    @Override // qj8, wj8
    public final boolean y() {
        b32 b32Var = this.b.d;
        return (b32Var.G0 || b32Var.I0) ? false : true;
    }

    @Override // qj8, wj8
    public final boolean z() {
        b32 b32Var = this.b.d;
        return b32Var != null && b32Var.h1;
    }
}
