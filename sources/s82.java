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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class s82 extends z82 {
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        super(chatAttachAlertPhotoLayout);
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override // ss8, ys8
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        p82 p82Var = chatAttachAlertPhotoLayout.T;
        j00 j00Var = chatAttachAlertPhotoLayout.d.b;
        if (j00Var != null) {
            j00Var.setScaleX(1.0f);
            j00Var.setScaleY(1.0f);
        }
        int childCount = p82Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = p82Var.getChildAt(i);
            if (childAt instanceof un8) {
                un8 un8Var = (un8) childAt;
                un8Var.getImageView().getImageReceiver().u0(true, true);
                un8Var.k(true);
            }
        }
        chatAttachAlertPhotoLayout.L0();
        an.i3(new sq1(this, (byte) 26), 150L);
        chatAttachAlertPhotoLayout.N(ChatAttachAlertPhotoLayout.V1.size());
    }

    @Override // ss8, ys8
    public final void E(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        s42 s42Var = chatAttachAlertPhotoLayout.d;
        if (s42Var == null || s42Var.k1 == z) {
            return;
        }
        s42Var.T0(z, true);
        chatAttachAlertPhotoLayout.B1.a(!s42Var.k1, true);
    }

    @Override // ss8, ys8
    public final void F() {
        p82 p82Var = this.b.T;
        int childCount = p82Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = p82Var.getChildAt(i);
            if (childAt instanceof un8) {
                ((un8) childAt).k(true);
            }
        }
    }

    @Override // ss8, ys8
    public final void L(int i, die dieVar, boolean z, int i2, int i3, boolean z2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        s42 s42Var = chatAttachAlertPhotoLayout.d;
        s42Var.x4 = true;
        boolean z3 = ChatAttachAlertPhotoLayout.T1;
        f17 x0 = chatAttachAlertPhotoLayout.x0(i);
        if (x0 != null) {
            x0.s = dieVar;
        }
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        if (hashMap.isEmpty() && x0 != null) {
            chatAttachAlertPhotoLayout.f0(x0, -1);
        }
        if (s42Var.K(s42Var.j0().getText())) {
            return;
        }
        s42Var.B();
        if (PhotoViewer.s0().z7) {
            ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
            if (!hashMap.isEmpty()) {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    Object obj = hashMap.get(arrayList.get(i4));
                    if (obj instanceof f17) {
                        f17 f17Var = (f17) obj;
                        if (i4 == 0) {
                            CharSequence[] charSequenceArr = {PhotoViewer.s0().A7};
                            f17Var.n = c57.e0(aee.w0).Z(charSequenceArr, false, true);
                            CharSequence charSequence = charSequenceArr[0];
                            f17Var.a = charSequence;
                            if (s42Var.K(charSequence)) {
                                return;
                            }
                        } else {
                            f17Var.a = null;
                        }
                    }
                }
            }
        }
        if (s42Var != null) {
            s42Var.P2 = false;
        }
        PhotoViewer.s0();
        PhotoViewer.s0().S = false;
        PhotoViewer.s0().y2 = false;
        dl.X(s42Var.Q2, s42Var.k0(), s42Var.f0() + ChatAttachAlertPhotoLayout.V1.size(), new k82(this, z, i2, z2));
    }

    @Override // ss8, ys8
    public final zs8 M(hh7 hh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        pi0 pi0Var;
        zs8 closeIntoObject;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        s42 s42Var = chatAttachAlertPhotoLayout.d;
        if (z2 && (pi0Var = s42Var.d2) != null && (closeIntoObject = ((b06) pi0Var.b).getCloseIntoObject()) != null) {
            return closeIntoObject;
        }
        boolean z3 = ChatAttachAlertPhotoLayout.T1;
        un8 w0 = chatAttachAlertPhotoLayout.w0(i);
        if (w0 == null) {
            return null;
        }
        int[] iArr = new int[2];
        w0.getImageView().getLocationInWindow(iArr);
        zs8 zs8Var = new zs8();
        zs8Var.b = iArr[0];
        zs8Var.c = iArr[1];
        zs8Var.d = chatAttachAlertPhotoLayout.T;
        ImageReceiver imageReceiver = w0.getImageView().getImageReceiver();
        zs8Var.a = imageReceiver;
        zs8Var.e = imageReceiver.o();
        zs8Var.k = w0.getScale();
        zs8Var.i = (int) s42Var.i0();
        w0.k(false);
        return zs8Var;
    }

    @Override // ss8, ys8
    public final void X(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        un8 w0 = chatAttachAlertPhotoLayout.w0(i);
        if (w0 != null) {
            w0.getImageView().r();
            f17 x0 = chatAttachAlertPhotoLayout.x0(i);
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
                    vg0 imageView = w0.getImageView();
                    StringBuilder l = uwb.l(i2, "vthumb://", ":");
                    l.append(x0.I);
                    imageView.p(l.toString(), null, w0.getPlaceholder());
                    return;
                }
                vg0 imageView2 = w0.getImageView();
                StringBuilder l2 = uwb.l(i2, "thumb://", ":");
                l2.append(x0.I);
                imageView2.p(l2.toString(), null, w0.getPlaceholder());
            }
        }
    }

    @Override // ss8, ys8
    public final long a() {
        e eVar = this.b.d.n1;
        if (eVar instanceof qx1) {
            return ((qx1) eVar).a();
        }
        return 0L;
    }

    @Override // ss8, ys8
    public final void b0(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        un8 w0 = this.b.w0(i);
        if (w0 != null) {
            w0.k(true);
        }
    }

    @Override // ss8, ys8
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        chatAttachAlertPhotoLayout.J0();
        chatAttachAlertPhotoLayout.O0(-1, true);
    }

    @Override // ss8, ys8
    public final void f(CharSequence charSequence) {
        CharSequence charSequence2;
        ArrayList arrayList;
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        if (hashMap.size() > 0) {
            ArrayList arrayList2 = ChatAttachAlertPhotoLayout.W1;
            if (arrayList2.size() > 0) {
                Object obj = hashMap.get(arrayList2.get(0));
                if (obj instanceof f17) {
                    f17 f17Var = (f17) obj;
                    charSequence2 = f17Var.a;
                    arrayList = f17Var.n;
                } else {
                    charSequence2 = null;
                    arrayList = null;
                }
                if (obj instanceof j17) {
                    j17 j17Var = (j17) obj;
                    charSequence2 = j17Var.I;
                    arrayList = j17Var.n;
                }
                ArrayList arrayList3 = arrayList;
                if (charSequence2 != null && arrayList3 != null) {
                    CharSequence spannableStringBuilder = !(charSequence2 instanceof Spannable) ? new SpannableStringBuilder(charSequence2) : charSequence2;
                    hh7.b(spannableStringBuilder, arrayList3, false, false, false, false, 0);
                    charSequence2 = spannableStringBuilder;
                }
                this.b.d.j0().setText(ao.cloneSpans(charSequence2, 3));
            }
        }
    }

    @Override // ss8, ys8
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
    }

    @Override // ss8, ys8
    public final oz5 k(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        un8 w0 = this.b.w0(i);
        if (w0 != null) {
            return w0.getImageView().getImageReceiver().o();
        }
        return null;
    }

    @Override // ss8, ys8
    public final boolean l() {
        s42 s42Var = this.b.d;
        return s42Var != null && (s42Var.n1 instanceof qx1);
    }

    @Override // ss8, ys8
    public final boolean p() {
        s42 s42Var = this.b.d;
        return (s42Var == null || s42Var.O2 == null) ? false : true;
    }

    @Override // ss8, ys8
    public final void r() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        this.b.O0(-1, false);
    }

    @Override // ss8, ys8
    public final boolean v() {
        hh7 hh7Var;
        s42 s42Var = this.b.d;
        return (s42Var == null || (hh7Var = s42Var.O2) == null || !hh7Var.D5()) ? false : true;
    }

    @Override // ss8, ys8
    public final boolean y() {
        s42 s42Var = this.b.d;
        return (s42Var.J0 || s42Var.L0) ? false : true;
    }

    @Override // ss8, ys8
    public final boolean z() {
        s42 s42Var = this.b.d;
        return s42Var != null && s42Var.k1;
    }
}
