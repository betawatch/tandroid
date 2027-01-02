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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class b52 extends j52 {
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ChatAttachAlertPhotoLayout c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        super(chatAttachAlertPhotoLayout);
        this.c = chatAttachAlertPhotoLayout;
        this.b = z;
    }

    @Override // kf8, qf8
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        chatAttachAlertPhotoLayout.L0();
        chatAttachAlertPhotoLayout.O(ChatAttachAlertPhotoLayout.V1.size());
    }

    @Override // kf8, qf8
    public final void F() {
        a52 a52Var = this.c.T;
        int childCount = a52Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = a52Var.getChildAt(i);
            if (childAt instanceof qa8) {
                qa8 qa8Var = (qa8) childAt;
                qa8Var.a.getImageReceiver().t0(true, true);
                qa8Var.k(true);
            }
        }
    }

    @Override // kf8, qf8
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

    @Override // kf8, qf8
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        f12 f12Var = this.c.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
        if (arrayList.isEmpty() || f12Var.Z0) {
            return;
        }
        if (bmfVar != null && i >= 0 && i < arrayList.size()) {
            ((vp6) arrayList.get(i)).s = bmfVar;
        }
        e eVar = f12Var.n1;
        if (!(eVar instanceof ku1) || !((ku1) eVar).B()) {
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                vp6 vp6Var = (vp6) ChatAttachAlertPhotoLayout.U1.get(i4);
                if (vp6Var.x <= 0) {
                    pm.e(vp6Var.I);
                }
            }
        }
        f12Var.B();
        PhotoViewer.s0();
        PhotoViewer.s0().S = false;
        PhotoViewer.s0().y2 = false;
        sk.X(f12Var.Q2, f12Var.k0(), f12Var.e0() + ChatAttachAlertPhotoLayout.V1.size(), new v42(this, z2, z, i2));
    }

    @Override // kf8, qf8
    public final boolean T() {
        return false;
    }

    @Override // kf8, qf8
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        this.c.J0();
    }

    @Override // kf8, qf8
    public final boolean h() {
        return this.c.d.Z2 != 1;
    }

    @Override // kf8, qf8
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
    }

    @Override // kf8, qf8
    public final xo5 k(int i) {
        return null;
    }

    @Override // kf8, qf8
    public final void n() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        TextView textView = chatAttachAlertPhotoLayout.E0;
        chatAttachAlertPhotoLayout.I0 = false;
        if (ChatAttachAlertPhotoLayout.T1) {
            f12 f12Var = chatAttachAlertPhotoLayout.d;
            f12Var.g3.T1(0, true, true, 0, 0, 0L, f12Var.w0(), false, 0L);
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

    @Override // kf8, qf8
    public final boolean t() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (chatAttachAlertPhotoLayout.q0 && chatAttachAlertPhotoLayout.h0 != null) {
            pm.i3(new ko1(this, (byte) 27), 1000L);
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
                    vp6 vp6Var = (vp6) ChatAttachAlertPhotoLayout.U1.get(i);
                    new File(vp6Var.I).delete();
                    if (vp6Var.h != null) {
                        new File(vp6Var.h).delete();
                    }
                    if (vp6Var.c != null) {
                        new File(vp6Var.c).delete();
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

    @Override // kf8, qf8
    public final boolean y() {
        f12 f12Var = this.c.d;
        return (f12Var.J0 || f12Var.L0) ? false : true;
    }
}
