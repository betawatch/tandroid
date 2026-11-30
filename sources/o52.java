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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class o52 extends w52 {
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ChatAttachAlertPhotoLayout c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        super(chatAttachAlertPhotoLayout);
        this.c = chatAttachAlertPhotoLayout;
        this.b = z;
    }

    @Override // gg8, mg8
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        chatAttachAlertPhotoLayout.q0();
        chatAttachAlertPhotoLayout.E(ChatAttachAlertPhotoLayout.z1.size());
    }

    @Override // gg8, mg8
    public final void F() {
        n52 n52Var = this.c.F;
        int childCount = n52Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = n52Var.getChildAt(i);
            if (childAt instanceof ib8) {
                ib8 ib8Var = (ib8) childAt;
                ib8Var.a.getImageReceiver().v0(true, true);
                ib8Var.g(true);
            }
        }
    }

    @Override // gg8, mg8
    public final boolean J() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (!chatAttachAlertPhotoLayout.b.P1) {
            int i = Settings.System.getInt(chatAttachAlertPhotoLayout.getContext().getContentResolver(), "accelerometer_rotation", 0);
            if (this.b || i == 1) {
                return true;
            }
        }
        return false;
    }

    @Override // gg8, mg8
    public final void L(int i, nic nicVar, boolean z, int i2, int i3, boolean z2) {
        s12 s12Var = this.c.b;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.y1;
        if (arrayList.isEmpty() || s12Var.P1) {
            return;
        }
        if (nicVar != null && i >= 0 && i < arrayList.size()) {
            ((uq6) arrayList.get(i)).s = nicVar;
        }
        e eVar = s12Var.Z1;
        if (!(eVar instanceof cv1) || !((cv1) eVar).x()) {
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                uq6 uq6Var = (uq6) ChatAttachAlertPhotoLayout.y1.get(i4);
                if (uq6Var.x <= 0) {
                    hl.e(uq6Var.I);
                }
            }
        }
        s12Var.F0();
        PhotoViewer.r0();
        PhotoViewer.r0().P = false;
        PhotoViewer.r0().v2 = false;
        jj.X(s12Var.G3, s12Var.W0(), s12Var.S0() + ChatAttachAlertPhotoLayout.z1.size(), new i52(this, z2, z, i2));
    }

    @Override // gg8, mg8
    public final boolean T() {
        return false;
    }

    @Override // gg8, mg8
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        this.c.o0();
    }

    @Override // gg8, mg8
    public final boolean h() {
        return this.c.b.P3 != 1;
    }

    @Override // gg8, mg8
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.x1;
    }

    @Override // gg8, mg8
    public final pp5 k(int i) {
        return null;
    }

    @Override // gg8, mg8
    public final void n() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        TextView textView = chatAttachAlertPhotoLayout.q0;
        chatAttachAlertPhotoLayout.u0 = false;
        if (ChatAttachAlertPhotoLayout.x1) {
            s12 s12Var = chatAttachAlertPhotoLayout.b;
            s12Var.W3.H0(0, true, true, 0, 0, 0L, s12Var.b1(), false, 0L);
            return;
        }
        if (!chatAttachAlertPhotoLayout.c0) {
            chatAttachAlertPhotoLayout.l0(false);
        }
        textView.setVisibility(0);
        chatAttachAlertPhotoLayout.r.setVisibility(0);
        textView.setAlpha(1.0f);
        chatAttachAlertPhotoLayout.C0(false);
    }

    @Override // gg8, mg8
    public final boolean t() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (chatAttachAlertPhotoLayout.c0 && chatAttachAlertPhotoLayout.Q != null) {
            hl.e3(new io1(this, (byte) 23), 1000L);
            chatAttachAlertPhotoLayout.m0.b(false, 0.0f);
            chatAttachAlertPhotoLayout.C0 = 0.0f;
            chatAttachAlertPhotoLayout.Q.setZoom(0.0f);
            CameraController.getInstance().startPreview(chatAttachAlertPhotoLayout.Q.getCameraSession());
        }
        if (chatAttachAlertPhotoLayout.u0) {
            ArrayList arrayList = ChatAttachAlertPhotoLayout.y1;
            if (arrayList.size() == 1) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    uq6 uq6Var = (uq6) ChatAttachAlertPhotoLayout.y1.get(i);
                    new File(uq6Var.I).delete();
                    if (uq6Var.h != null) {
                        new File(uq6Var.h).delete();
                    }
                    if (uq6Var.c != null) {
                        new File(uq6Var.c).delete();
                    }
                }
                ChatAttachAlertPhotoLayout.y1.clear();
                ChatAttachAlertPhotoLayout.A1.clear();
                ChatAttachAlertPhotoLayout.z1.clear();
                chatAttachAlertPhotoLayout.q0.setVisibility(4);
                chatAttachAlertPhotoLayout.r.setVisibility(8);
                chatAttachAlertPhotoLayout.H.f();
                chatAttachAlertPhotoLayout.w.f();
                chatAttachAlertPhotoLayout.b.G1(0);
            }
        }
        return true;
    }

    @Override // gg8, mg8
    public final boolean y() {
        s12 s12Var = this.c.b;
        return (s12Var.z1 || s12Var.B1) ? false : true;
    }
}
