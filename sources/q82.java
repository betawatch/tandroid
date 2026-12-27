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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class q82 extends z82 {
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ChatAttachAlertPhotoLayout c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        super(chatAttachAlertPhotoLayout);
        this.c = chatAttachAlertPhotoLayout;
        this.b = z;
    }

    @Override // ss8, ys8
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        chatAttachAlertPhotoLayout.L0();
        chatAttachAlertPhotoLayout.N(ChatAttachAlertPhotoLayout.V1.size());
    }

    @Override // ss8, ys8
    public final void F() {
        p82 p82Var = this.c.T;
        int childCount = p82Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = p82Var.getChildAt(i);
            if (childAt instanceof un8) {
                un8 un8Var = (un8) childAt;
                un8Var.a.getImageReceiver().u0(true, true);
                un8Var.k(true);
            }
        }
    }

    @Override // ss8, ys8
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

    @Override // ss8, ys8
    public final void L(int i, die dieVar, boolean z, int i2, int i3, boolean z2) {
        s42 s42Var = this.c.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
        if (arrayList.isEmpty() || s42Var.Z0) {
            return;
        }
        if (dieVar != null && i >= 0 && i < arrayList.size()) {
            ((f17) arrayList.get(i)).s = dieVar;
        }
        e eVar = s42Var.n1;
        if (!(eVar instanceof qx1) || !((qx1) eVar).B()) {
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                f17 f17Var = (f17) ChatAttachAlertPhotoLayout.U1.get(i4);
                if (f17Var.x <= 0) {
                    an.e(f17Var.I);
                }
            }
        }
        s42Var.B();
        PhotoViewer.s0();
        PhotoViewer.s0().S = false;
        PhotoViewer.s0().y2 = false;
        dl.X(s42Var.Q2, s42Var.k0(), s42Var.f0() + ChatAttachAlertPhotoLayout.V1.size(), new k82(this, z2, z, i2));
    }

    @Override // ss8, ys8
    public final boolean T() {
        return false;
    }

    @Override // ss8, ys8
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        this.c.J0();
    }

    @Override // ss8, ys8
    public final boolean h() {
        return this.c.d.Z2 != 1;
    }

    @Override // ss8, ys8
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
    }

    @Override // ss8, ys8
    public final oz5 k(int i) {
        return null;
    }

    @Override // ss8, ys8
    public final void n() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        TextView textView = chatAttachAlertPhotoLayout.E0;
        chatAttachAlertPhotoLayout.I0 = false;
        if (ChatAttachAlertPhotoLayout.T1) {
            s42 s42Var = chatAttachAlertPhotoLayout.d;
            s42Var.g3.I0(0, true, true, 0, 0, 0L, s42Var.w0(), false, 0L);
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

    @Override // ss8, ys8
    public final boolean t() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (chatAttachAlertPhotoLayout.q0 && chatAttachAlertPhotoLayout.h0 != null) {
            an.i3(new sq1(this, (byte) 27), 1000L);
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
                    f17 f17Var = (f17) ChatAttachAlertPhotoLayout.U1.get(i);
                    new File(f17Var.I).delete();
                    if (f17Var.h != null) {
                        new File(f17Var.h).delete();
                    }
                    if (f17Var.c != null) {
                        new File(f17Var.c).delete();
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

    @Override // ss8, ys8
    public final boolean y() {
        s42 s42Var = this.c.d;
        return (s42Var.J0 || s42Var.L0) ? false : true;
    }
}
