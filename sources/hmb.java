// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class hmb extends ep5 {
    public final /* synthetic */ smb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hmb(smb smbVar, Context context) {
        super(context);
        this.d = smbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        smb smbVar = this.d;
        hf8 currentPeerView = smbVar.o0.getCurrentPeerView();
        hda hdaVar = smbVar.x;
        if (hdaVar != null && currentPeerView != null) {
            ne8 ne8Var = currentPeerView.D0;
            hdaVar.setOffset(smbVar.f0);
            float f = smbVar.x.f;
            imb imbVar = smbVar.o0;
            if (f == 1.0f) {
                imbVar.setVisibility(4);
            } else {
                imbVar.setVisibility(0);
            }
            smbVar.o0.B();
            float top = ne8Var.getTop() + currentPeerView.getTop();
            float f2 = smbVar.x.f;
            getMeasuredHeight();
            getMeasuredHeight();
            if (ne8Var.getMeasuredHeight() > 0) {
                smbVar.q1 = ne8Var.getMeasuredHeight();
            }
            float U1 = bm.U1(1.0f, smbVar.x.n / smbVar.q1, f2);
            smbVar.o0.setPivotY(top);
            smbVar.o0.setPivotX(getMeasuredWidth() / 2.0f);
            smbVar.o0.setScaleX(U1);
            smbVar.o0.setScaleY(U1);
            currentPeerView.w2 = true;
            if (smbVar.f0 == 0.0f) {
                currentPeerView.M0(0.0f, 0.0f, null);
            } else {
                currentPeerView.M0(f2, U1, smbVar.x.getCrossfadeToImage());
            }
            currentPeerView.invalidate();
            currentPeerView.Z0.b = (int) bm.U1(10.0f, 6.0f / r6, smbVar.x.f);
            ne8Var.invalidateOutline();
            smbVar.o0.setTranslationY((smbVar.x.b - top) * f2);
        }
        if (currentPeerView != null) {
            smbVar.d1.setTranslationY(((currentPeerView.D0.getY() + currentPeerView.getY()) - smbVar.d1.getTop()) - bm.M(4.0f));
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        smb smbVar = this.d;
        if (!smbVar.b || smbVar.c) {
            View rootView = getRootView();
            Rect rect = bm.Q;
            getWindowVisibleDisplayFrame(rect);
            int i3 = 0;
            if (rect.bottom != 0 || rect.top != 0) {
                i3 = Math.max(0, ((rootView.getHeight() - (rect.top != 0 ? bm.m : 0)) - bm.r1(rootView)) - (rect.bottom - rect.top));
            }
            smbVar.g(i3);
            size += smbVar.q0;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int i4 = (int) ((size2 * 16.0f) / 9.0f);
        imb imbVar = smbVar.o0;
        if (size > i4) {
            imbVar.getLayoutParams().width = -1;
            size = i4;
        } else {
            int i5 = (int) ((size / 16.0f) * 9.0f);
            imbVar.getLayoutParams().width = i5;
            size2 = i5;
        }
        smbVar.z0.getLayoutParams().height = size + 1;
        smbVar.z0.getLayoutParams().width = size2;
        ((FrameLayout.LayoutParams) smbVar.z0.getLayoutParams()).topMargin = bm.m;
        super.onMeasure(i, i2);
    }
}
