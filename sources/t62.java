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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class t62 extends a72 {
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        super(chatAttachAlertPhotoLayout);
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override // hl8, nl8
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        q62 q62Var = chatAttachAlertPhotoLayout.T;
        uz uzVar = chatAttachAlertPhotoLayout.d.b;
        if (uzVar != null) {
            uzVar.setScaleX(1.0f);
            uzVar.setScaleY(1.0f);
        }
        int childCount = q62Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = q62Var.getChildAt(i);
            if (childAt instanceof lg8) {
                lg8 lg8Var = (lg8) childAt;
                lg8Var.getImageView().getImageReceiver().t0(true, true);
                lg8Var.k(true);
            }
        }
        chatAttachAlertPhotoLayout.L0();
        nm.i3(new ep1(this, (byte) 26), 150L);
        chatAttachAlertPhotoLayout.O(ChatAttachAlertPhotoLayout.V1.size());
    }

    @Override // hl8, nl8
    public final void E(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        v22 v22Var = chatAttachAlertPhotoLayout.d;
        if (v22Var == null || v22Var.k1 == z) {
            return;
        }
        v22Var.T0(z, true);
        chatAttachAlertPhotoLayout.B1.a(!v22Var.k1, true);
    }

    @Override // hl8, nl8
    public final void F() {
        q62 q62Var = this.b.T;
        int childCount = q62Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = q62Var.getChildAt(i);
            if (childAt instanceof lg8) {
                ((lg8) childAt).k(true);
            }
        }
    }

    @Override // hl8, nl8
    public final void L(int i, daf dafVar, boolean z, int i2, int i3, boolean z2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        v22 v22Var = chatAttachAlertPhotoLayout.d;
        v22Var.x4 = true;
        boolean z3 = ChatAttachAlertPhotoLayout.T1;
        uu6 x0 = chatAttachAlertPhotoLayout.x0(i);
        if (x0 != null) {
            x0.s = dafVar;
        }
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        if (hashMap.isEmpty() && x0 != null) {
            chatAttachAlertPhotoLayout.f0(x0, -1);
        }
        if (v22Var.L(v22Var.j0().getText())) {
            return;
        }
        v22Var.B();
        if (PhotoViewer.s0().z7) {
            ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
            if (!hashMap.isEmpty()) {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    Object obj = hashMap.get(arrayList.get(i4));
                    if (obj instanceof uu6) {
                        uu6 uu6Var = (uu6) obj;
                        if (i4 == 0) {
                            CharSequence[] charSequenceArr = {PhotoViewer.s0().A7};
                            uu6Var.n = sy6.e0(b6f.w0).Z(charSequenceArr, false, true);
                            CharSequence charSequence = charSequenceArr[0];
                            uu6Var.a = charSequence;
                            if (v22Var.L(charSequence)) {
                                return;
                            }
                        } else {
                            uu6Var.a = null;
                        }
                    }
                }
            }
        }
        if (v22Var != null) {
            v22Var.P2 = false;
        }
        PhotoViewer.s0();
        PhotoViewer.s0().S = false;
        PhotoViewer.s0().y2 = false;
        qk.X(v22Var.Q2, v22Var.k0(), v22Var.f0() + ChatAttachAlertPhotoLayout.V1.size(), new l62(this, z, i2, z2));
    }

    @Override // hl8, nl8
    public final ol8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        wh0 wh0Var;
        ol8 closeIntoObject;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        v22 v22Var = chatAttachAlertPhotoLayout.d;
        if (z2 && (wh0Var = v22Var.d2) != null && (closeIntoObject = ((nu5) wh0Var.b).getCloseIntoObject()) != null) {
            return closeIntoObject;
        }
        boolean z3 = ChatAttachAlertPhotoLayout.T1;
        lg8 w0 = chatAttachAlertPhotoLayout.w0(i);
        if (w0 == null) {
            return null;
        }
        int[] iArr = new int[2];
        w0.getImageView().getLocationInWindow(iArr);
        ol8 ol8Var = new ol8();
        ol8Var.b = iArr[0];
        ol8Var.c = iArr[1];
        ol8Var.d = chatAttachAlertPhotoLayout.T;
        ImageReceiver imageReceiver = w0.getImageView().getImageReceiver();
        ol8Var.a = imageReceiver;
        ol8Var.e = imageReceiver.o();
        ol8Var.k = w0.getScale();
        ol8Var.i = (int) v22Var.i0();
        w0.k(false);
        return ol8Var;
    }

    @Override // hl8, nl8
    public final void X(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        lg8 w0 = chatAttachAlertPhotoLayout.w0(i);
        if (w0 != null) {
            w0.getImageView().r();
            uu6 x0 = chatAttachAlertPhotoLayout.x0(i);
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
                    cg0 imageView = w0.getImageView();
                    StringBuilder m = emb.m(i2, "vthumb://", ":");
                    m.append(x0.I);
                    imageView.p(m.toString(), null, w0.getPlaceholder());
                    return;
                }
                cg0 imageView2 = w0.getImageView();
                StringBuilder m2 = emb.m(i2, "thumb://", ":");
                m2.append(x0.I);
                imageView2.p(m2.toString(), null, w0.getPlaceholder());
            }
        }
    }

    @Override // hl8, nl8
    public final long a() {
        e eVar = this.b.d.n1;
        if (eVar instanceof yv1) {
            return ((yv1) eVar).a();
        }
        return 0L;
    }

    @Override // hl8, nl8
    public final void b0(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        lg8 w0 = this.b.w0(i);
        if (w0 != null) {
            w0.k(true);
        }
    }

    @Override // hl8, nl8
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        chatAttachAlertPhotoLayout.J0();
        chatAttachAlertPhotoLayout.O0(-1, true);
    }

    @Override // hl8, nl8
    public final void f(CharSequence charSequence) {
        CharSequence charSequence2;
        ArrayList arrayList;
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        if (hashMap.size() > 0) {
            ArrayList arrayList2 = ChatAttachAlertPhotoLayout.W1;
            if (arrayList2.size() > 0) {
                Object obj = hashMap.get(arrayList2.get(0));
                if (obj instanceof uu6) {
                    uu6 uu6Var = (uu6) obj;
                    charSequence2 = uu6Var.a;
                    arrayList = uu6Var.n;
                } else {
                    charSequence2 = null;
                    arrayList = null;
                }
                if (obj instanceof yu6) {
                    yu6 yu6Var = (yu6) obj;
                    charSequence2 = yu6Var.I;
                    arrayList = yu6Var.n;
                }
                ArrayList arrayList3 = arrayList;
                if (charSequence2 != null && arrayList3 != null) {
                    CharSequence spannableStringBuilder = !(charSequence2 instanceof Spannable) ? new SpannableStringBuilder(charSequence2) : charSequence2;
                    xa7.b(spannableStringBuilder, arrayList3, false, false, false, false, 0);
                    charSequence2 = spannableStringBuilder;
                }
                this.b.d.j0().setText(nn.cloneSpans(charSequence2, 3));
            }
        }
    }

    @Override // hl8, nl8
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
    }

    @Override // hl8, nl8
    public final au5 k(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        lg8 w0 = this.b.w0(i);
        if (w0 != null) {
            return w0.getImageView().getImageReceiver().o();
        }
        return null;
    }

    @Override // hl8, nl8
    public final boolean l() {
        v22 v22Var = this.b.d;
        return v22Var != null && (v22Var.n1 instanceof yv1);
    }

    @Override // hl8, nl8
    public final boolean p() {
        v22 v22Var = this.b.d;
        return (v22Var == null || v22Var.O2 == null) ? false : true;
    }

    @Override // hl8, nl8
    public final void r() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        this.b.O0(-1, false);
    }

    @Override // hl8, nl8
    public final boolean v() {
        xa7 xa7Var;
        v22 v22Var = this.b.d;
        return (v22Var == null || (xa7Var = v22Var.O2) == null || !xa7Var.E5()) ? false : true;
    }

    @Override // hl8, nl8
    public final boolean y() {
        v22 v22Var = this.b.d;
        return (v22Var.J0 || v22Var.L0) ? false : true;
    }

    @Override // hl8, nl8
    public final boolean z() {
        v22 v22Var = this.b.d;
        return v22Var != null && v22Var.k1;
    }
}
