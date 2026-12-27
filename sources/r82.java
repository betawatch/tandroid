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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class r82 extends a92 {
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ChatAttachAlertPhotoLayout c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        super(chatAttachAlertPhotoLayout);
        this.c = chatAttachAlertPhotoLayout;
        this.b = z;
    }

    @Override // st8, yt8
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        chatAttachAlertPhotoLayout.L0();
        chatAttachAlertPhotoLayout.N(ChatAttachAlertPhotoLayout.V1.size());
    }

    @Override // st8, yt8
    public final void F() {
        q82 q82Var = this.c.T;
        int childCount = q82Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = q82Var.getChildAt(i);
            if (childAt instanceof uo8) {
                uo8 uo8Var = (uo8) childAt;
                uo8Var.a.getImageReceiver().u0(true, true);
                uo8Var.k(true);
            }
        }
    }

    @Override // st8, yt8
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

    @Override // st8, yt8
    public final void L(int i, sje sjeVar, boolean z, int i2, int i3, boolean z2) {
        t42 t42Var = this.c.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
        if (arrayList.isEmpty() || t42Var.Z0) {
            return;
        }
        if (sjeVar != null && i >= 0 && i < arrayList.size()) {
            ((t17) arrayList.get(i)).s = sjeVar;
        }
        e eVar = t42Var.n1;
        if (!(eVar instanceof rx1) || !((rx1) eVar).B()) {
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                t17 t17Var = (t17) ChatAttachAlertPhotoLayout.U1.get(i4);
                if (t17Var.x <= 0) {
                    an.e(t17Var.I);
                }
            }
        }
        t42Var.B();
        PhotoViewer.s0();
        PhotoViewer.s0().S = false;
        PhotoViewer.s0().y2 = false;
        dl.X(t42Var.Q2, t42Var.k0(), t42Var.f0() + ChatAttachAlertPhotoLayout.V1.size(), new l82(this, z2, z, i2));
    }

    @Override // st8, yt8
    public final boolean T() {
        return false;
    }

    @Override // st8, yt8
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        this.c.J0();
    }

    @Override // st8, yt8
    public final boolean h() {
        return this.c.d.Z2 != 1;
    }

    @Override // st8, yt8
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
    }

    @Override // st8, yt8
    public final qz5 k(int i) {
        return null;
    }

    @Override // st8, yt8
    public final void n() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        TextView textView = chatAttachAlertPhotoLayout.E0;
        chatAttachAlertPhotoLayout.I0 = false;
        if (ChatAttachAlertPhotoLayout.T1) {
            t42 t42Var = chatAttachAlertPhotoLayout.d;
            t42Var.g3.J0(0, true, true, 0, 0, 0L, t42Var.w0(), false, 0L);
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

    @Override // st8, yt8
    public final boolean t() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (chatAttachAlertPhotoLayout.q0 && chatAttachAlertPhotoLayout.h0 != null) {
            an.i3(new tq1(this, (byte) 27), 1000L);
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
                    t17 t17Var = (t17) ChatAttachAlertPhotoLayout.U1.get(i);
                    new File(t17Var.I).delete();
                    if (t17Var.h != null) {
                        new File(t17Var.h).delete();
                    }
                    if (t17Var.c != null) {
                        new File(t17Var.c).delete();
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

    @Override // st8, yt8
    public final boolean y() {
        t42 t42Var = this.c.d;
        return (t42Var.J0 || t42Var.L0) ? false : true;
    }
}
