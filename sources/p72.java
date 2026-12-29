// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class p72 extends k22 {
    public static final HashMap n0 = new HashMap();
    public ule M;
    public ov N;
    public xb6 O;
    public o72 P;
    public UndoView Q;
    public TextView R;
    public float S;
    public float T;
    public float U;
    public float V;
    public float W;
    public float a0;
    public m72 b0;
    public boolean c0;
    public ValueAnimator d0;
    public float e0;
    public Drawable f0;
    public ViewPropertyAnimator g0;
    public ChatAttachAlertPhotoLayout h0;
    public boolean i0;
    public int j0;
    public int k0;
    public boolean l0;
    public boolean m0;

    /* JADX INFO: Access modifiers changed from: private */
    public int getColumnWidth() {
        w22 w22Var = this.d;
        yz yzVar = w22Var.i3;
        int i = yzVar.i - yzVar.h;
        if (i <= 0) {
            i = w22Var.j0 - (w22Var.w << 1);
        }
        return Math.max(1, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getGroupHeightUnit() {
        w22 w22Var = this.d;
        return Math.max(1, Math.max(w22Var.j0, w22Var.k0)) * 0.5f;
    }

    private Drawable getWallpaper() {
        wv1 wv1Var = this.d.C0;
        if (wv1Var != null) {
            return wv1Var.m();
        }
        return null;
    }

    private int getWallpaperTop() {
        if (getWallpaper() == null) {
            return -1;
        }
        int currentItemTop = getCurrentItemTop();
        w22 w22Var = this.d;
        int i = w22Var.m() ? 16 : w22Var.o() ? 6 : 12;
        if (currentItemTop < w22Var.N0()) {
            currentItemTop -= nm.M((1.0f - (currentItemTop / w22Var.N0())) * i);
        }
        return Math.max(0, currentItemTop);
    }

    private void setAnchor(int i) {
        if (i == Integer.MAX_VALUE) {
            this.k0 = TLObject.FLAG_31;
            this.O.g1(0, 0);
        } else {
            if (i <= nm.M(7.0f)) {
                i = -2147483647;
            }
            this.k0 = i;
            requestLayout();
        }
    }

    @Override // k22
    public final void B() {
        bw6 bw6Var;
        this.b0 = null;
        UndoView undoView = this.Q;
        if (undoView != null) {
            undoView.d(0, false);
        }
        ArrayList arrayList = this.P.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((n72) obj).h;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                m72 m72Var = (m72) obj2;
                if (m72Var.e && (bw6Var = m72Var.b) != null) {
                    bw6Var.R = false;
                }
            }
        }
    }

    @Override // k22
    public final void C() {
        this.i0 = false;
        ViewPropertyAnimator viewPropertyAnimator = this.g0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator interpolator = this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(i63.j);
        this.g0 = interpolator;
        interpolator.start();
        if (getSelectedItemsCount() > 1) {
            g0();
        }
        this.P.i(this.h0, true);
    }

    @Override // k22
    public final void J(int i) {
        try {
            this.d.s1.J(i);
        } catch (Exception unused) {
        }
    }

    @Override // k22
    public final void M(int i, int i2) {
        int i3;
        ov ovVar = this.N;
        this.l0 = true;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        w22 w22Var = this.d;
        layoutParams.topMargin = w22Var.N0();
        if (w22Var.l()) {
            i3 = (int) (i2 / 3.5f);
            this.j0 = i3;
        } else {
            i3 = (i2 / 5) << 1;
            this.j0 = i3;
        }
        int M = i3 - nm.M(52.0f);
        this.j0 = M;
        if (M < 0) {
            this.j0 = 0;
        }
        if (ovVar.getPaddingTop() != this.j0 || ovVar.getPaddingBottom() != this.f) {
            ovVar.y1(ovVar.getPaddingLeft(), this.j0, ovVar.getPaddingRight(), this.f);
            invalidate();
        }
        int i4 = this.k0;
        if (i4 != Integer.MIN_VALUE) {
            this.O.g1(0, i4 == -2147483647 ? -this.j0 : Math.min(0, (i4 - layoutParams.topMargin) - this.j0));
        }
        this.R.setTextSize(w22Var.l() ? 18.0f : 20.0f);
        this.l0 = false;
    }

    @Override // k22
    public final void O(int i) {
        w22 w22Var = this.d;
        if (i > 1) {
            w22Var.t2.T(0);
        } else {
            w22Var.t2.u(0);
        }
    }

    @Override // k22
    public final void T(k22 k22Var) {
        o72 o72Var = this.P;
        this.i0 = true;
        if (k22Var instanceof ChatAttachAlertPhotoLayout) {
            this.h0 = (ChatAttachAlertPhotoLayout) k22Var;
            o72Var.c.clear();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.h0;
            o72Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            o72Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
            o72Var.c();
            o72Var.requestLayout();
            setAnchor(k22Var.getCurrentItemTop());
            postDelayed(new jp1(this, (byte) 28), 250L);
            o72Var.i(this.h0, false);
        } else {
            W();
        }
        ViewPropertyAnimator viewPropertyAnimator = this.g0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator interpolator = this.R.animate().alpha(1.0f).setDuration(150L).setInterpolator(i63.f);
        this.g0 = interpolator;
        interpolator.start();
        this.d.D(true);
    }

    @Override // k22
    public final void W() {
        this.N.E0(0);
    }

    @Override // k22
    public final boolean Y() {
        return true;
    }

    @Override // k22
    public final void c(Editable editable) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.h0;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.c(editable);
        }
    }

    @Override // k22
    public final void c0(ur urVar) {
        urVar.a(getWallpaperTop());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean f0 = f0(canvas);
        super.dispatchDraw(canvas);
        if (f0) {
            canvas.restore();
        }
    }

    @Override // k22
    public final void f(Canvas canvas, RectF rectF) {
        boolean f0 = f0(canvas);
        super.f(canvas, rectF);
        if (f0) {
            canvas.restore();
        }
    }

    public final boolean f0(Canvas canvas) {
        Drawable wallpaper;
        w22 w22Var = this.d;
        if (w22Var.C0 == null || (wallpaper = getWallpaper()) == null) {
            return false;
        }
        int wallpaperTop = getWallpaperTop();
        canvas.save();
        canvas.clipRect(0, wallpaperTop, getWidth(), getHeight());
        wallpaper.setBounds(0, wallpaperTop, getWidth(), w22Var.k0 + wallpaperTop);
        wallpaper.draw(canvas);
        return true;
    }

    public final void g0() {
        w22 w22Var = this.d;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.s1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.A1.setIcon(R.drawable.msg_view_file);
            w22Var.s1.A1.setText(fj6.M0(2131753910, null));
            w22Var.s1.A1.setRightIcon(R.drawable.msg_arrowright);
        }
    }

    @Override // k22
    public int getCurrentItemTop() {
        ov ovVar = this.N;
        if (ovVar.getChildCount() <= 0) {
            ovVar.setTopGlowOffset(ovVar.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = ovVar.getChildAt(0);
        mg9 mg9Var = (mg9) ovVar.J(childAt);
        int top = childAt.getTop();
        int M = nm.M(8.0f);
        if (top < nm.M(8.0f) || mg9Var == null || mg9Var.b() != 0) {
            top = M;
        }
        ovVar.setTopGlowOffset(top);
        return top;
    }

    @Override // k22
    public int getFirstOffset() {
        return nm.M(56.0f) + getListTopPadding();
    }

    @Override // k22
    public r22 getHeaderSpec() {
        r22 headerSpec = super.getHeaderSpec();
        TextView textView = this.R;
        headerSpec.a = textView != null ? textView.getText() : null;
        this.d.c0(headerSpec, true);
        return headerSpec;
    }

    @Override // k22
    public RecyclerView getKeyboardList() {
        return this.N;
    }

    @Override // k22
    public int getListTopPadding() {
        return this.N.getPaddingTop();
    }

    public float getPreviewScale() {
        return !this.d.o() ? 0.8f : 0.45f;
    }

    @Override // k22
    public int getSelectedItemsCount() {
        j72 j72Var;
        ArrayList arrayList;
        ArrayList arrayList2 = this.P.b;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            n72 n72Var = (n72) arrayList2.get(i2);
            if (n72Var != null && (j72Var = n72Var.k) != null && (arrayList = (ArrayList) j72Var.f) != null) {
                i = arrayList.size() + i;
            }
        }
        return i;
    }

    public final void h0() {
        ArrayList arrayList = this.P.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((n72) obj).h;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                m72 m72Var = (m72) obj2;
                RectF b = m72Var.b();
                Bitmap createBitmap = Bitmap.createBitmap(Math.max(1, Math.round(b.width())), Math.max(1, Math.round(b.height())), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.save();
                canvas.translate(-b.left, -b.top);
                m72Var.a(canvas, false);
                canvas.restore();
                Bitmap bitmap = m72Var.v;
                if (bitmap != null && !bitmap.isRecycled()) {
                    m72Var.v.recycle();
                }
                m72Var.v = createBitmap;
                m72Var.w = 0.0f;
                m72Var.O.z.invalidate();
            }
        }
    }

    @Override // k22
    public final boolean k() {
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        o72 o72Var = this.P;
        super.onLayout(z, i, i2, i3, i4);
        if (this.k0 != Integer.MIN_VALUE && this.N.getChildCount() > 0) {
            this.k0 = TLObject.FLAG_31;
        }
        boolean z2 = !this.d.o();
        if (this.m0 != z2) {
            this.m0 = z2;
            int size = o72Var.b.size();
            for (int i5 = 0; i5 < size; i5++) {
                n72 n72Var = (n72) o72Var.b.get(i5);
                if (((ArrayList) n72Var.k.f).size() == 1) {
                    n72Var.b(n72Var.k, true);
                }
            }
        }
    }

    @Override // k22
    public final int r() {
        return 1;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.l0) {
            return;
        }
        super.requestLayout();
    }

    @Override // k22
    public final boolean s() {
        this.d.s1(false);
        return true;
    }
}
