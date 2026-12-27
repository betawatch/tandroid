package org.telegram.ui.Components;

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n extends View {
    public float a;
    public float b;
    public float c;
    public boolean d;
    public final sq1 e;
    public final /* synthetic */ ChatActivityEnterView f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.f = chatActivityEnterView;
        this.e = new sq1(this, (byte) 20);
    }

    public final void a() {
        float M = an.M(186.0f);
        ChatActivityEnterView chatActivityEnterView = this.f;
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
        if (this.d && (recordCircle = (chatActivityEnterView = this.f).F2) != null && recordCircle.getVisibility() == 0 && chatActivityEnterView.F2.isAttachedToWindow()) {
            a();
            nje njeVar = chatActivityEnterView.T7;
            if (njeVar == null) {
                njeVar = new nje();
                chatActivityEnterView.T7 = njeVar;
            }
            nje njeVar2 = njeVar;
            float f = chatActivityEnterView.F2.b;
            long uptimeMillis = SystemClock.uptimeMillis();
            float min = njeVar2.h == 0 ? 0.016f : Math.min(0.05f, (uptimeMillis - r5) / 1000.0f);
            njeVar2.h = uptimeMillis;
            float max = Math.max(0.0f, Math.min(1.0f, f));
            float f2 = njeVar2.g;
            float f3 = njeVar2.f;
            float f4 = ((((max - f3) * 631.6547f) - (50.265484f * f2)) * min) + f2;
            njeVar2.g = f4;
            njeVar2.f = (f4 * min) + f3;
            float f5 = this.c;
            njeVar2.a(getWidth() / 2.0f, getHeight() / 2.0f, f5, Math.min(1.0f, f5), chatActivityEnterView.M0(fqd.Je), canvas);
            sq1 sq1Var = this.e;
            removeCallbacks(sq1Var);
            if (chatActivityEnterView.b2) {
                postDelayed(sq1Var, 50L);
            } else {
                invalidate();
            }
        }
    }
}
