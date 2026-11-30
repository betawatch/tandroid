// default package

import android.os.Build;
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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q52 extends w52 {
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        super(chatAttachAlertPhotoLayout);
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override // gg8, mg8
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        chatAttachAlertPhotoLayout.q0();
        hl.e3(new io1(this, (byte) 22), 150L);
        chatAttachAlertPhotoLayout.E(ChatAttachAlertPhotoLayout.z1.size());
    }

    @Override // gg8, mg8
    public final void E(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        if (s12Var == null || s12Var.W1 == z) {
            return;
        }
        s12Var.r1(z, true);
        chatAttachAlertPhotoLayout.i1.a(!s12Var.W1, true);
    }

    @Override // gg8, mg8
    public final void F() {
        n52 n52Var = this.b.F;
        int childCount = n52Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = n52Var.getChildAt(i);
            if (childAt instanceof ib8) {
                ((ib8) childAt).g(true);
            }
        }
    }

    @Override // gg8, mg8
    public final void L(int i, nic nicVar, boolean z, int i2, int i3, boolean z2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        s12Var.s4 = true;
        boolean z3 = ChatAttachAlertPhotoLayout.x1;
        uq6 e0 = chatAttachAlertPhotoLayout.e0(i);
        if (e0 != null) {
            e0.s = nicVar;
        }
        HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
        if (hashMap.isEmpty() && e0 != null) {
            chatAttachAlertPhotoLayout.Q(e0, -1);
        }
        if (s12Var.H0(s12Var.V0().getText())) {
            return;
        }
        s12Var.F0();
        if (PhotoViewer.r0().v7) {
            ArrayList arrayList = ChatAttachAlertPhotoLayout.A1;
            if (!hashMap.isEmpty()) {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    Object obj = hashMap.get(arrayList.get(i4));
                    if (obj instanceof uq6) {
                        uq6 uq6Var = (uq6) obj;
                        if (i4 == 0) {
                            CharSequence[] charSequenceArr = {PhotoViewer.r0().w7};
                            uq6Var.n = qu6.d0(wec.t0).Y(charSequenceArr, false, true);
                            CharSequence charSequence = charSequenceArr[0];
                            uq6Var.a = charSequence;
                            if (s12Var.H0(charSequence)) {
                                return;
                            }
                        } else {
                            uq6Var.a = null;
                        }
                    }
                }
            }
        }
        if (s12Var != null) {
            s12Var.F3 = false;
        }
        PhotoViewer.r0();
        PhotoViewer.r0().P = false;
        PhotoViewer.r0().v2 = false;
        jj.X(s12Var.G3, s12Var.W0(), s12Var.S0() + ChatAttachAlertPhotoLayout.z1.size(), new i52(this, z, i2, z2));
    }

    @Override // gg8, mg8
    public final ng8 M(a77 a77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        yf0 yf0Var;
        ng8 closeIntoObject;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        if (z2 && (yf0Var = s12Var.O2) != null && (closeIntoObject = ((bq5) yf0Var.b).getCloseIntoObject()) != null) {
            return closeIntoObject;
        }
        boolean z3 = ChatAttachAlertPhotoLayout.x1;
        ib8 d0 = chatAttachAlertPhotoLayout.d0(i);
        if (d0 == null) {
            return null;
        }
        int[] iArr = new int[2];
        d0.getImageView().getLocationInWindow(iArr);
        if (Build.VERSION.SDK_INT < 26) {
            iArr[0] = iArr[0] - s12Var.Q();
        }
        ng8 ng8Var = new ng8();
        ng8Var.b = iArr[0];
        ng8Var.c = iArr[1];
        ng8Var.d = chatAttachAlertPhotoLayout.F;
        ImageReceiver imageReceiver = d0.getImageView().getImageReceiver();
        ng8Var.a = imageReceiver;
        ng8Var.e = imageReceiver.p();
        ng8Var.k = d0.getScale();
        ng8Var.i = (int) s12Var.U0();
        d0.g(false);
        return ng8Var;
    }

    @Override // gg8, mg8
    public final void X(int i) {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        ib8 d0 = chatAttachAlertPhotoLayout.d0(i);
        if (d0 != null) {
            d0.getImageView().r();
            uq6 e0 = chatAttachAlertPhotoLayout.e0(i);
            if (e0 != null) {
                int i2 = e0.C;
                if (e0.g != null) {
                    d0.getImageView().p(e0.g, null, xrb.R4);
                    return;
                }
                if (e0.c != null) {
                    d0.getImageView().p(e0.c, null, xrb.R4);
                    return;
                }
                if (e0.I == null) {
                    d0.getImageView().setImageDrawable(xrb.R4);
                    return;
                }
                d0.getImageView().s(e0.J, e0.K, true);
                if (e0.b) {
                    de0 imageView = d0.getImageView();
                    StringBuilder l = jl9.l(i2, "vthumb://", ":");
                    l.append(e0.I);
                    imageView.p(l.toString(), null, xrb.R4);
                    return;
                }
                de0 imageView2 = d0.getImageView();
                StringBuilder l2 = jl9.l(i2, "thumb://", ":");
                l2.append(e0.I);
                imageView2.p(l2.toString(), null, xrb.R4);
            }
        }
    }

    @Override // gg8, mg8
    public final long a() {
        e eVar = this.b.b.Z1;
        if (eVar instanceof cv1) {
            return ((cv1) eVar).a();
        }
        return 0L;
    }

    @Override // gg8, mg8
    public final void b0(int i) {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        ib8 d0 = this.b.d0(i);
        if (d0 != null) {
            d0.g(true);
        }
    }

    @Override // gg8, mg8
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        chatAttachAlertPhotoLayout.o0();
        chatAttachAlertPhotoLayout.t0(-1, true);
    }

    @Override // gg8, mg8
    public final void f(CharSequence charSequence) {
        CharSequence charSequence2;
        ArrayList arrayList;
        HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
        if (hashMap.size() > 0) {
            ArrayList arrayList2 = ChatAttachAlertPhotoLayout.A1;
            if (arrayList2.size() > 0) {
                Object obj = hashMap.get(arrayList2.get(0));
                if (obj instanceof uq6) {
                    uq6 uq6Var = (uq6) obj;
                    charSequence2 = uq6Var.a;
                    arrayList = uq6Var.n;
                } else {
                    charSequence2 = null;
                    arrayList = null;
                }
                if (obj instanceof yq6) {
                    yq6 yq6Var = (yq6) obj;
                    charSequence2 = yq6Var.I;
                    arrayList = yq6Var.n;
                }
                ArrayList arrayList3 = arrayList;
                if (charSequence2 != null && arrayList3 != null) {
                    CharSequence spannableStringBuilder = !(charSequence2 instanceof Spannable) ? new SpannableStringBuilder(charSequence2) : charSequence2;
                    a77.b(spannableStringBuilder, arrayList3, false, false, false, false, 0);
                    charSequence2 = spannableStringBuilder;
                }
                this.b.b.V0().setText(hm.cloneSpans(charSequence2, 3));
            }
        }
    }

    @Override // gg8, mg8
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.x1;
    }

    @Override // gg8, mg8
    public final pp5 k(int i) {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        ib8 d0 = this.b.d0(i);
        if (d0 != null) {
            return d0.getImageView().getImageReceiver().p();
        }
        return null;
    }

    @Override // gg8, mg8
    public final boolean l() {
        s12 s12Var = this.b.b;
        return s12Var != null && (s12Var.Z1 instanceof cv1);
    }

    @Override // gg8, mg8
    public final boolean p() {
        s12 s12Var = this.b.b;
        return (s12Var == null || s12Var.E3 == null) ? false : true;
    }

    @Override // gg8, mg8
    public final void r() {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        this.b.t0(-1, false);
    }

    @Override // gg8, mg8
    public final boolean v() {
        a77 a77Var;
        s12 s12Var = this.b.b;
        return (s12Var == null || (a77Var = s12Var.E3) == null || !a77Var.o5()) ? false : true;
    }

    @Override // gg8, mg8
    public final boolean y() {
        s12 s12Var = this.b.b;
        return (s12Var.z1 || s12Var.B1) ? false : true;
    }

    @Override // gg8, mg8
    public final boolean z() {
        s12 s12Var = this.b.b;
        return s12Var != null && s12Var.W1;
    }
}
