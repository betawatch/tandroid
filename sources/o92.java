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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class o92 extends h42 {
    public static final HashMap n0 = new HashMap();
    public krd M;
    public cw N;
    public xh6 O;
    public n92 P;
    public UndoView Q;
    public TextView R;
    public float S;
    public float T;
    public float U;
    public float V;
    public float W;
    public float a0;
    public l92 b0;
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
        t42 t42Var = this.d;
        n00 n00Var = t42Var.i3;
        int i = n00Var.i - n00Var.h;
        if (i <= 0) {
            i = t42Var.j0 - (t42Var.w << 1);
        }
        return Math.max(1, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getGroupHeightUnit() {
        t42 t42Var = this.d;
        return Math.max(1, Math.max(t42Var.j0, t42Var.k0)) * 0.5f;
    }

    private Drawable getWallpaper() {
        px1 px1Var = this.d.C0;
        if (px1Var != null) {
            return px1Var.m();
        }
        return null;
    }

    private int getWallpaperTop() {
        if (getWallpaper() == null) {
            return -1;
        }
        int currentItemTop = getCurrentItemTop();
        t42 t42Var = this.d;
        int i = t42Var.m() ? 16 : t42Var.o() ? 6 : 12;
        if (currentItemTop < t42Var.N0()) {
            currentItemTop -= an.M((1.0f - (currentItemTop / t42Var.N0())) * i);
        }
        return Math.max(0, currentItemTop);
    }

    private void setAnchor(int i) {
        if (i == Integer.MAX_VALUE) {
            this.k0 = TLObject.FLAG_31;
            this.O.g1(0, 0);
        } else {
            if (i <= an.M(7.0f)) {
                i = -2147483647;
            }
            this.k0 = i;
            requestLayout();
        }
    }

    @Override // h42
    public final void B() {
        t17 t17Var;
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
            ArrayList arrayList2 = ((m92) obj).h;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                l92 l92Var = (l92) obj2;
                if (l92Var.e && (t17Var = l92Var.b) != null) {
                    t17Var.R = false;
                }
            }
        }
    }

    @Override // h42
    public final void C() {
        this.i0 = false;
        ViewPropertyAnimator viewPropertyAnimator = this.g0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator interpolator = this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(d93.j);
        this.g0 = interpolator;
        interpolator.start();
        if (getSelectedItemsCount() > 1) {
            g0();
        }
        this.P.i(this.h0, true);
    }

    @Override // h42
    public final void I(int i) {
        try {
            this.d.s1.I(i);
        } catch (Exception unused) {
        }
    }

    @Override // h42
    public final void L(int i, int i2) {
        int i3;
        cw cwVar = this.N;
        this.l0 = true;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        t42 t42Var = this.d;
        layoutParams.topMargin = t42Var.N0();
        if (t42Var.l()) {
            i3 = (int) (i2 / 3.5f);
            this.j0 = i3;
        } else {
            i3 = (i2 / 5) << 1;
            this.j0 = i3;
        }
        int M = i3 - an.M(52.0f);
        this.j0 = M;
        if (M < 0) {
            this.j0 = 0;
        }
        if (cwVar.getPaddingTop() != this.j0 || cwVar.getPaddingBottom() != this.f) {
            cwVar.y1(cwVar.getPaddingLeft(), this.j0, cwVar.getPaddingRight(), this.f);
            invalidate();
        }
        int i4 = this.k0;
        if (i4 != Integer.MIN_VALUE) {
            this.O.g1(0, i4 == -2147483647 ? -this.j0 : Math.min(0, (i4 - layoutParams.topMargin) - this.j0));
        }
        this.R.setTextSize(t42Var.l() ? 18.0f : 20.0f);
        this.l0 = false;
    }

    @Override // h42
    public final void N(int i) {
        t42 t42Var = this.d;
        if (i > 1) {
            t42Var.t2.S(0);
        } else {
            t42Var.t2.u(0);
        }
    }

    @Override // h42
    public final void T(h42 h42Var) {
        n92 n92Var = this.P;
        this.i0 = true;
        if (h42Var instanceof ChatAttachAlertPhotoLayout) {
            this.h0 = (ChatAttachAlertPhotoLayout) h42Var;
            n92Var.c.clear();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.h0;
            n92Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            n92Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
            n92Var.c();
            n92Var.requestLayout();
            setAnchor(h42Var.getCurrentItemTop());
            postDelayed(new tq1(this, (byte) 28), 250L);
            n92Var.i(this.h0, false);
        } else {
            V();
        }
        ViewPropertyAnimator viewPropertyAnimator = this.g0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator interpolator = this.R.animate().alpha(1.0f).setDuration(150L).setInterpolator(d93.f);
        this.g0 = interpolator;
        interpolator.start();
        this.d.D(true);
    }

    @Override // h42
    public final void V() {
        this.N.E0(0);
    }

    @Override // h42
    public final boolean X() {
        return true;
    }

    @Override // h42
    public final void b0(hs hsVar) {
        hsVar.a(getWallpaperTop());
    }

    @Override // h42
    public final void c(Editable editable) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.h0;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.c(editable);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean f0 = f0(canvas);
        super.dispatchDraw(canvas);
        if (f0) {
            canvas.restore();
        }
    }

    @Override // h42
    public final void f(Canvas canvas, RectF rectF) {
        boolean f0 = f0(canvas);
        super.f(canvas, rectF);
        if (f0) {
            canvas.restore();
        }
    }

    public final boolean f0(Canvas canvas) {
        Drawable wallpaper;
        t42 t42Var = this.d;
        if (t42Var.C0 == null || (wallpaper = getWallpaper()) == null) {
            return false;
        }
        int wallpaperTop = getWallpaperTop();
        canvas.save();
        canvas.clipRect(0, wallpaperTop, getWidth(), getHeight());
        wallpaper.setBounds(0, wallpaperTop, getWidth(), t42Var.k0 + wallpaperTop);
        wallpaper.draw(canvas);
        return true;
    }

    public final void g0() {
        t42 t42Var = this.d;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = t42Var.s1;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.A1.setIcon(R.drawable.msg_view_file);
            t42Var.s1.A1.setText(qo6.M0(2131753910, null));
            t42Var.s1.A1.setRightIcon(R.drawable.msg_arrowright);
        }
    }

    @Override // h42
    public int getCurrentItemTop() {
        cw cwVar = this.N;
        if (cwVar.getChildCount() <= 0) {
            cwVar.setTopGlowOffset(cwVar.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = cwVar.getChildAt(0);
        yn9 yn9Var = (yn9) cwVar.J(childAt);
        int top = childAt.getTop();
        int M = an.M(8.0f);
        if (top < an.M(8.0f) || yn9Var == null || yn9Var.b() != 0) {
            top = M;
        }
        cwVar.setTopGlowOffset(top);
        return top;
    }

    @Override // h42
    public int getFirstOffset() {
        return an.M(56.0f) + getListTopPadding();
    }

    @Override // h42
    public o42 getHeaderSpec() {
        o42 headerSpec = super.getHeaderSpec();
        TextView textView = this.R;
        headerSpec.a = textView != null ? textView.getText() : null;
        this.d.b0(headerSpec, true);
        return headerSpec;
    }

    @Override // h42
    public RecyclerView getKeyboardList() {
        return this.N;
    }

    @Override // h42
    public int getListTopPadding() {
        return this.N.getPaddingTop();
    }

    public float getPreviewScale() {
        return !this.d.o() ? 0.8f : 0.45f;
    }

    @Override // h42
    public int getSelectedItemsCount() {
        i92 i92Var;
        ArrayList arrayList;
        ArrayList arrayList2 = this.P.b;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            m92 m92Var = (m92) arrayList2.get(i2);
            if (m92Var != null && (i92Var = m92Var.k) != null && (arrayList = (ArrayList) i92Var.f) != null) {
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
            ArrayList arrayList2 = ((m92) obj).h;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                l92 l92Var = (l92) obj2;
                RectF b = l92Var.b();
                Bitmap createBitmap = Bitmap.createBitmap(Math.max(1, Math.round(b.width())), Math.max(1, Math.round(b.height())), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.save();
                canvas.translate(-b.left, -b.top);
                l92Var.a(canvas, false);
                canvas.restore();
                Bitmap bitmap = l92Var.v;
                if (bitmap != null && !bitmap.isRecycled()) {
                    l92Var.v.recycle();
                }
                l92Var.v = createBitmap;
                l92Var.w = 0.0f;
                l92Var.O.z.invalidate();
            }
        }
    }

    @Override // h42
    public final boolean k() {
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        n92 n92Var = this.P;
        super.onLayout(z, i, i2, i3, i4);
        if (this.k0 != Integer.MIN_VALUE && this.N.getChildCount() > 0) {
            this.k0 = TLObject.FLAG_31;
        }
        boolean z2 = !this.d.o();
        if (this.m0 != z2) {
            this.m0 = z2;
            int size = n92Var.b.size();
            for (int i5 = 0; i5 < size; i5++) {
                m92 m92Var = (m92) n92Var.b.get(i5);
                if (((ArrayList) m92Var.k.f).size() == 1) {
                    m92Var.b(m92Var.k, true);
                }
            }
        }
    }

    @Override // h42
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

    @Override // h42
    public final boolean s() {
        this.d.s1(false);
        return true;
    }
}
