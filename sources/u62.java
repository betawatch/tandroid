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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class u62 extends c72 {
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ChatAttachAlertPhotoLayout c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        super(chatAttachAlertPhotoLayout);
        this.c = chatAttachAlertPhotoLayout;
        this.b = z;
    }

    @Override // bi8, hi8
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        chatAttachAlertPhotoLayout.F0();
        chatAttachAlertPhotoLayout.P(ChatAttachAlertPhotoLayout.L1.size());
    }

    @Override // bi8, hi8
    public final void F() {
        t62 t62Var = this.c.Q;
        int childCount = t62Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = t62Var.getChildAt(i);
            if (childAt instanceof dd8) {
                dd8 dd8Var = (dd8) childAt;
                dd8Var.a.getImageReceiver().v0(true, true);
                dd8Var.h(true);
            }
        }
    }

    @Override // bi8, hi8
    public final boolean J() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (!chatAttachAlertPhotoLayout.d.W0) {
            int i = Settings.System.getInt(chatAttachAlertPhotoLayout.getContext().getContentResolver(), "accelerometer_rotation", 0);
            if (this.b || i == 1) {
                return true;
            }
        }
        return false;
    }

    @Override // bi8, hi8
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        x22 x22Var = this.c.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.K1;
        if (arrayList.isEmpty() || x22Var.W0) {
            return;
        }
        if (pkcVar != null && i >= 0 && i < arrayList.size()) {
            ((ms6) arrayList.get(i)).s = pkcVar;
        }
        e eVar = x22Var.k1;
        if (!(eVar instanceof cw1) || !((cw1) eVar).y()) {
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                ms6 ms6Var = (ms6) ChatAttachAlertPhotoLayout.K1.get(i4);
                if (ms6Var.x <= 0) {
                    pl.e(ms6Var.I);
                }
            }
        }
        x22Var.B();
        PhotoViewer.r0();
        PhotoViewer.r0().P = false;
        PhotoViewer.r0().v2 = false;
        rj.X(x22Var.N2, x22Var.k0(), x22Var.f0() + ChatAttachAlertPhotoLayout.L1.size(), new o62(this, z2, z, i2));
    }

    @Override // bi8, hi8
    public final boolean T() {
        return false;
    }

    @Override // bi8, hi8
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        this.c.D0();
    }

    @Override // bi8, hi8
    public final boolean h() {
        return this.c.d.W2 != 1;
    }

    @Override // bi8, hi8
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
    }

    @Override // bi8, hi8
    public final hr5 k(int i) {
        return null;
    }

    @Override // bi8, hi8
    public final void n() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        TextView textView = chatAttachAlertPhotoLayout.B0;
        chatAttachAlertPhotoLayout.F0 = false;
        if (ChatAttachAlertPhotoLayout.J1) {
            x22 x22Var = chatAttachAlertPhotoLayout.d;
            x22Var.d3.t0(0, true, true, 0, 0, 0L, x22Var.w0(), false, 0L);
            return;
        }
        if (!chatAttachAlertPhotoLayout.n0) {
            chatAttachAlertPhotoLayout.A0(false);
        }
        textView.setVisibility(0);
        chatAttachAlertPhotoLayout.K.setVisibility(0);
        textView.setAlpha(1.0f);
        chatAttachAlertPhotoLayout.R0(false);
    }

    @Override // bi8, hi8
    public final boolean t() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (chatAttachAlertPhotoLayout.n0 && chatAttachAlertPhotoLayout.e0 != null) {
            pl.f3(new cp1(this, (byte) 25), 1000L);
            chatAttachAlertPhotoLayout.x0.b(false, 0.0f);
            chatAttachAlertPhotoLayout.N0 = 0.0f;
            chatAttachAlertPhotoLayout.e0.setZoom(0.0f);
            CameraController.getInstance().startPreview(chatAttachAlertPhotoLayout.e0.getCameraSession());
        }
        if (chatAttachAlertPhotoLayout.F0) {
            ArrayList arrayList = ChatAttachAlertPhotoLayout.K1;
            if (arrayList.size() == 1) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ms6 ms6Var = (ms6) ChatAttachAlertPhotoLayout.K1.get(i);
                    new File(ms6Var.I).delete();
                    if (ms6Var.h != null) {
                        new File(ms6Var.h).delete();
                    }
                    if (ms6Var.c != null) {
                        new File(ms6Var.c).delete();
                    }
                }
                ChatAttachAlertPhotoLayout.K1.clear();
                ChatAttachAlertPhotoLayout.M1.clear();
                ChatAttachAlertPhotoLayout.L1.clear();
                chatAttachAlertPhotoLayout.B0.setVisibility(4);
                chatAttachAlertPhotoLayout.K.setVisibility(8);
                chatAttachAlertPhotoLayout.S.f();
                chatAttachAlertPhotoLayout.M.f();
                chatAttachAlertPhotoLayout.d.m1(0);
            }
        }
        return true;
    }

    @Override // bi8, hi8
    public final boolean y() {
        x22 x22Var = this.c.d;
        return (x22Var.G0 || x22Var.I0) ? false : true;
    }
}
