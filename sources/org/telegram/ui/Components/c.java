package org.telegram.ui.Components;

import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class c {
    public final /* synthetic */ ChatActivityEnterView a;

    public c(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    public final View a() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        View view = chatActivityEnterView;
        while (view != null && view.getParent() != chatActivityEnterView.e2) {
            view = view.getParent() instanceof View ? (View) view.getParent() : null;
        }
        return view;
    }

    public final boolean b(float[] fArr) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        pn9 pn9Var = chatActivityEnterView.l1;
        boolean z = false;
        if (pn9Var != null && chatActivityEnterView.T3 != null && pn9Var.getVisibility() == 0) {
            fArr[0] = chatActivityEnterView.l1.getAudioLeft();
            z = true;
            fArr[1] = chatActivityEnterView.l1.getAudioRight();
            fArr[2] = chatActivityEnterView.l1.s0 ? 1.0f : 0.0f;
        }
        return z;
    }

    public final boolean c() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        return chatActivityEnterView.x3 || chatActivityEnterView.T3 != null || MediaController.x().I();
    }

    public final boolean d() {
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (!chatActivityEnterView.x3 || chatActivityEnterView.Q2 || chatActivityEnterView.b3) {
            return false;
        }
        if ((chatActivityEnterView.W2 && chatActivityEnterView.g1) || !chatActivityEnterView.C0 || chatActivityEnterView.o1 || chatActivityEnterView.H3 == null || chatActivityEnterView.I0 == null || MediaController.x().J()) {
            return false;
        }
        ut3 ut3Var = chatActivityEnterView.m1;
        return (ut3Var == null || !ut3Var.q()) && !chatActivityEnterView.W1;
    }

    public final void e() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (!chatActivityEnterView.x3 || MediaController.x().J()) {
            return;
        }
        ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
        if (recordCircle != null && ChatActivityEnterView.this.m5) {
            chatActivityEnterView.A4 = true;
        }
        MediaController.x().B0(chatActivityEnterView.S);
        chatActivityEnterView.R3.v0(0);
        ChatActivityEnterView.SlideTextView slideTextView = chatActivityEnterView.c2;
        if (slideTextView != null) {
            slideTextView.setEnabled(false);
        }
    }

    public final void f(Object obj, String str, kyc kycVar) {
        if (!(obj instanceof ns3)) {
            kycVar.a(null);
            return;
        }
        float f = ChatActivityEnterView.s9;
        ut3 F0 = this.a.F0();
        F0.m();
        long uptimeMillis = SystemClock.uptimeMillis();
        F0.K.a((ns3) obj, str, new l32(F0, uptimeMillis, kycVar));
    }

    public final void g(float f, float f2) {
        float f3;
        float f4;
        float f5;
        float f6 = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        i6b i6bVar = chatActivityEnterView.e2;
        RectF rectF = chatActivityEnterView.J4;
        if (chatActivityEnterView.G2 != null) {
            boolean z = true;
            if (Float.isNaN(f) || rectF.isEmpty() || i6bVar == null) {
                f3 = 0.0f;
                f4 = 1.0f;
                f5 = 1.0f;
            } else {
                chatActivityEnterView.G2.getLocationInWindow(new int[2]);
                i6bVar.getLocationInWindow(new int[2]);
                f3 = Math.min(0.0f, f - (rectF.centerY() + (((r6[1] - r2[1]) - chatActivityEnterView.G2.getTranslationY()) + chatActivityEnterView.f6)));
                float i = Utilities.i(f2, 1.0f, 0.0f);
                if (f3 > -1.0f) {
                    f3 = 0.0f;
                } else if (f3 > (-cn.M(90.0f))) {
                    f3 *= (3.0f - (i * 2.0f)) * i * i;
                } else {
                    if (i < 0.42f) {
                        float f7 = i / 0.42f;
                        float f8 = 1.0f - f7;
                        f4 = 1.0f - (f7 * 0.25f);
                        f5 = f8;
                        f3 = 0.0f;
                    } else {
                        float f9 = (i - 0.42f) / 0.58000004f;
                        float f10 = 1.0f - f9;
                        float f11 = (ds1.f(f10, f10, f10, 1.0f) * 0.25f) + 0.75f;
                        f5 = Math.min(1.0f, f9 * 1.4f);
                        f4 = f11;
                    }
                    chatActivityEnterView.G2.setPivotX(rectF.centerX());
                    chatActivityEnterView.G2.setPivotY(rectF.centerY());
                }
                f4 = 1.0f;
                f5 = 1.0f;
                chatActivityEnterView.G2.setPivotX(rectF.centerX());
                chatActivityEnterView.G2.setPivotY(rectF.centerY());
            }
            if (Float.isNaN(f)) {
                chatActivityEnterView.h6 = 1.0f;
            }
            if (f5 >= 1.0f && (!chatActivityEnterView.k6 || !Float.isNaN(f))) {
                z = false;
            }
            chatActivityEnterView.k6 = z;
            if (Math.abs(f3 - chatActivityEnterView.g6) >= 0.5f || (f3 == 0.0f && chatActivityEnterView.g6 != 0.0f)) {
                chatActivityEnterView.g6 = f3;
                chatActivityEnterView.G2.setTranslationY(chatActivityEnterView.f6 + f3 + chatActivityEnterView.l9);
            }
            if (Math.abs(f4 - chatActivityEnterView.i6) > 0.001f || Math.abs(f5 - chatActivityEnterView.j6) > 0.001f) {
                chatActivityEnterView.i6 = f4;
                chatActivityEnterView.j6 = f5;
                chatActivityEnterView.G2.setScaleX(f4);
                chatActivityEnterView.G2.setScaleY(f4);
                chatActivityEnterView.G2.setAlpha(f5 * chatActivityEnterView.h6);
            }
        }
    }
}
