package org.telegram.ui.Components;

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class n extends View {
    public float a;
    public float b;
    public float c;
    public boolean d;
    public final /* synthetic */ ChatActivityEnterView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.e = chatActivityEnterView;
    }

    public final void a() {
        float M = cn.M(186.0f);
        ChatActivityEnterView chatActivityEnterView = this.e;
        float f = M / 2.0f;
        setTranslationX(((chatActivityEnterView.F2.getX() + this.a) - f) - getLeft());
        setTranslationY(((chatActivityEnterView.F2.getY() + this.b) - f) - getTop());
        setAlpha(chatActivityEnterView.F2.getAlpha());
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ChatActivityEnterView chatActivityEnterView;
        ChatActivityEnterView.RecordCircle recordCircle;
        if (this.d && (recordCircle = (chatActivityEnterView = this.e).F2) != null && recordCircle.getVisibility() == 0 && chatActivityEnterView.F2.isAttachedToWindow()) {
            a();
            x1d x1dVar = chatActivityEnterView.T7;
            if (x1dVar == null) {
                x1dVar = new x1d();
                chatActivityEnterView.T7 = x1dVar;
            }
            x1d x1dVar2 = x1dVar;
            float f = chatActivityEnterView.F2.b;
            long uptimeMillis = SystemClock.uptimeMillis();
            float min = x1dVar2.h == 0 ? 0.016f : Math.min(0.05f, (uptimeMillis - r5) / 1000.0f);
            x1dVar2.h = uptimeMillis;
            float max = Math.max(0.0f, Math.min(1.0f, f));
            float f2 = x1dVar2.g;
            float f3 = x1dVar2.f;
            float f4 = ((((max - f3) * 631.6547f) - (50.265484f * f2)) * min) + f2;
            x1dVar2.g = f4;
            x1dVar2.f = (f4 * min) + f3;
            float f5 = this.c;
            x1dVar2.a(getWidth() / 2.0f, getHeight() / 2.0f, f5, Math.min(1.0f, f5), chatActivityEnterView.M0(l8c.Je), canvas);
            invalidate();
        }
    }
}
