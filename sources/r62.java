// default package

import android.provider.Settings;
import android.view.View;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class r62 extends a72 {
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ChatAttachAlertPhotoLayout c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        super(chatAttachAlertPhotoLayout);
        this.c = chatAttachAlertPhotoLayout;
        this.b = z;
    }

    @Override // hl8, nl8
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        chatAttachAlertPhotoLayout.L0();
        chatAttachAlertPhotoLayout.O(ChatAttachAlertPhotoLayout.V1.size());
    }

    @Override // hl8, nl8
    public final void F() {
        q62 q62Var = this.c.T;
        int childCount = q62Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = q62Var.getChildAt(i);
            if (childAt instanceof lg8) {
                lg8 lg8Var = (lg8) childAt;
                lg8Var.a.getImageReceiver().t0(true, true);
                lg8Var.k(true);
            }
        }
    }

    @Override // hl8, nl8
    public final boolean J() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (!chatAttachAlertPhotoLayout.d.Z0) {
            int i = Settings.System.getInt(chatAttachAlertPhotoLayout.getContext().getContentResolver(), "accelerometer_rotation", 0);
            if (this.b || i == 1) {
                return true;
            }
        }
        return false;
    }

    @Override // hl8, nl8
    public final void L(int i, daf dafVar, boolean z, int i2, int i3, boolean z2) {
        v22 v22Var = this.c.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
        if (arrayList.isEmpty() || v22Var.Z0) {
            return;
        }
        if (dafVar != null && i >= 0 && i < arrayList.size()) {
            ((uu6) arrayList.get(i)).s = dafVar;
        }
        e eVar = v22Var.n1;
        if (!(eVar instanceof yv1) || !((yv1) eVar).C()) {
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                uu6 uu6Var = (uu6) ChatAttachAlertPhotoLayout.U1.get(i4);
                if (uu6Var.x <= 0) {
                    nm.e(uu6Var.I);
                }
            }
        }
        v22Var.B();
        PhotoViewer.s0();
        PhotoViewer.s0().S = false;
        PhotoViewer.s0().y2 = false;
        qk.X(v22Var.Q2, v22Var.k0(), v22Var.f0() + ChatAttachAlertPhotoLayout.V1.size(), new l62(this, z2, z, i2));
    }

    @Override // hl8, nl8
    public final boolean T() {
        return false;
    }

    @Override // hl8, nl8
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        this.c.J0();
    }

    @Override // hl8, nl8
    public final boolean h() {
        return this.c.d.Z2 != 1;
    }

    @Override // hl8, nl8
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
    }

    @Override // hl8, nl8
    public final au5 k(int i) {
        return null;
    }

    @Override // hl8, nl8
    public final void n() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        TextView textView = chatAttachAlertPhotoLayout.E0;
        chatAttachAlertPhotoLayout.I0 = false;
        if (ChatAttachAlertPhotoLayout.T1) {
            v22 v22Var = chatAttachAlertPhotoLayout.d;
            v22Var.g3.r1(0, true, true, 0, 0, 0L, v22Var.w0(), false, 0L);
            return;
        }
        if (!chatAttachAlertPhotoLayout.q0) {
            chatAttachAlertPhotoLayout.G0(false);
        }
        textView.setVisibility(0);
        chatAttachAlertPhotoLayout.N.setVisibility(0);
        textView.setAlpha(1.0f);
        chatAttachAlertPhotoLayout.a1(false);
    }

    @Override // hl8, nl8
    public final boolean t() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (chatAttachAlertPhotoLayout.q0 && chatAttachAlertPhotoLayout.h0 != null) {
            nm.i3(new ep1(this, (byte) 27), 1000L);
            chatAttachAlertPhotoLayout.A0.b(false, 0.0f);
            chatAttachAlertPhotoLayout.Q0 = 0.0f;
            chatAttachAlertPhotoLayout.h0.setZoom(0.0f);
            CameraController.getInstance().startPreview(chatAttachAlertPhotoLayout.h0.getCameraSession());
        }
        if (chatAttachAlertPhotoLayout.I0) {
            ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
            if (arrayList.size() == 1) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    uu6 uu6Var = (uu6) ChatAttachAlertPhotoLayout.U1.get(i);
                    new File(uu6Var.I).delete();
                    if (uu6Var.h != null) {
                        new File(uu6Var.h).delete();
                    }
                    if (uu6Var.c != null) {
                        new File(uu6Var.c).delete();
                    }
                }
                ChatAttachAlertPhotoLayout.U1.clear();
                ChatAttachAlertPhotoLayout.W1.clear();
                ChatAttachAlertPhotoLayout.V1.clear();
                chatAttachAlertPhotoLayout.E0.setVisibility(4);
                chatAttachAlertPhotoLayout.N.setVisibility(8);
                chatAttachAlertPhotoLayout.V.f();
                chatAttachAlertPhotoLayout.P.f();
                chatAttachAlertPhotoLayout.d.m1(0);
            }
        }
        return true;
    }

    @Override // hl8, nl8
    public final boolean y() {
        v22 v22Var = this.c.d;
        return (v22Var.J0 || v22Var.L0) ? false : true;
    }
}
