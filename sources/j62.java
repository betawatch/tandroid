// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class j62 extends k12 {
    public static final HashMap V = new HashMap();
    public float E;
    public float F;
    public float G;
    public float H;
    public float I;
    public float J;
    public g62 K;
    public boolean L;
    public ValueAnimator M;
    public float N;
    public Drawable O;
    public ViewPropertyAnimator P;
    public ChatAttachAlertPhotoLayout Q;
    public boolean R;
    public int S;
    public boolean T;
    public boolean U;
    public trb n;
    public fu r;
    public e76 s;
    public i62 w;
    public UndoView x;
    public TextView y;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    @Override // k12
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(int i, int i2) {
        int i3;
        int M;
        float f;
        fu fuVar = this.r;
        this.T = true;
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        if (!hl.P1()) {
            Point point = hl.q;
            if (point.x > point.y) {
                i3 = (int) (i2 / 3.5f);
                this.S = i3;
                M = i3 - hl.M(52.0f);
                this.S = M;
                if (M < 0) {
                    this.S = 0;
                }
                if (fuVar.getPaddingTop() == this.S || fuVar.getPaddingBottom() != this.e) {
                    fuVar.t1(fuVar.getPaddingLeft(), this.S, fuVar.getPaddingRight(), this.e);
                    invalidate();
                }
                TextView textView = this.y;
                if (!hl.P1()) {
                    Point point2 = hl.q;
                    if (point2.x > point2.y) {
                        f = 18.0f;
                        textView.setTextSize(f);
                        this.T = false;
                    }
                }
                f = 20.0f;
                textView.setTextSize(f);
                this.T = false;
            }
        }
        i3 = (i2 / 5) << 1;
        this.S = i3;
        M = i3 - hl.M(52.0f);
        this.S = M;
        if (M < 0) {
        }
        if (fuVar.getPaddingTop() == this.S) {
        }
        fuVar.t1(fuVar.getPaddingLeft(), this.S, fuVar.getPaddingRight(), this.e);
        invalidate();
        TextView textView2 = this.y;
        if (!hl.P1()) {
        }
        f = 20.0f;
        textView2.setTextSize(f);
        this.T = false;
    }

    @Override // k12
    public final void E(int i) {
        s12 s12Var = this.b;
        if (i > 1) {
            s12Var.X2.S(0);
        } else {
            s12Var.X2.u(0);
        }
    }

    @Override // k12
    public final void H(k12 k12Var) {
        i62 i62Var = this.w;
        this.R = true;
        if (k12Var instanceof ChatAttachAlertPhotoLayout) {
            this.Q = (ChatAttachAlertPhotoLayout) k12Var;
            i62Var.c.clear();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.Q;
            i62Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            i62Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
            i62Var.c();
            i62Var.requestLayout();
            this.s.g1(0, 0);
            this.r.post(new gy1(this, k12Var, (byte) 21));
            postDelayed(new io1(this, (byte) 24), 250L);
            i62Var.i(this.Q, false);
        } else {
            J();
        }
        ViewPropertyAnimator viewPropertyAnimator = this.P;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator interpolator = this.y.animate().alpha(1.0f).setDuration(150L).setInterpolator(v43.f);
        this.P = interpolator;
        interpolator.start();
    }

    @Override // k12
    public final void J() {
        this.r.B0(0);
    }

    @Override // k12
    public final boolean M() {
        return true;
    }

    public final void O() {
        ArrayList arrayList = this.w.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((h62) obj).h;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                g62 g62Var = (g62) obj2;
                RectF b = g62Var.b();
                Bitmap createBitmap = Bitmap.createBitmap(Math.max(1, Math.round(b.width())), Math.max(1, Math.round(b.height())), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.save();
                canvas.translate(-b.left, -b.top);
                g62Var.a(canvas, false);
                canvas.restore();
                Bitmap bitmap = g62Var.v;
                if (bitmap != null && !bitmap.isRecycled()) {
                    g62Var.v.recycle();
                }
                g62Var.v = createBitmap;
                g62Var.w = 0.0f;
                g62Var.O.z.invalidate();
            }
        }
    }

    @Override // k12
    public final void a(Editable editable) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.Q;
        if (chatAttachAlertPhotoLayout != null) {
            chatAttachAlertPhotoLayout.a(editable);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable l;
        int i;
        av1 av1Var = this.b.s1;
        boolean z = false;
        if (av1Var != null && (l = av1Var.l()) != null) {
            int currentItemTop = getCurrentItemTop();
            if (hl.P1()) {
                i = 16;
            } else {
                Point point = hl.q;
                i = point.x > point.y ? 6 : 12;
            }
            if (currentItemTop < a.getCurrentActionBarHeight()) {
                currentItemTop -= hl.M((1.0f - (currentItemTop / a.getCurrentActionBarHeight())) * i);
            }
            int max = Math.max(0, currentItemTop);
            canvas.save();
            canvas.clipRect(0, max, getWidth(), getHeight());
            l.setBounds(0, max, getWidth(), hl.q.y + max);
            l.draw(canvas);
            z = true;
        }
        super.dispatchDraw(canvas);
        if (z) {
            canvas.restore();
        }
    }

    @Override // k12
    public int getCurrentItemTop() {
        fu fuVar = this.r;
        if (fuVar.getChildCount() <= 0) {
            fuVar.setTopGlowOffset(fuVar.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = fuVar.getChildAt(0);
        ba9 ba9Var = (ba9) fuVar.H(childAt);
        int top = childAt.getTop();
        int M = hl.M(8.0f);
        if (top < hl.M(8.0f) || ba9Var == null || ba9Var.b() != 0) {
            top = M;
        }
        fuVar.setTopGlowOffset(top);
        return top;
    }

    @Override // k12
    public int getFirstOffset() {
        return hl.M(56.0f) + getListTopPadding();
    }

    @Override // k12
    public int getListTopPadding() {
        return this.r.getPaddingTop();
    }

    public float getPreviewScale() {
        Point point = hl.q;
        return point.y > point.x ? 0.8f : 0.45f;
    }

    @Override // k12
    public int getSelectedItemsCount() {
        d62 d62Var;
        ArrayList arrayList;
        ArrayList arrayList2 = this.w.b;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            h62 h62Var = (h62) arrayList2.get(i2);
            if (h62Var != null && (d62Var = h62Var.k) != null && (arrayList = (ArrayList) d62Var.f) != null) {
                i = arrayList.size() + i;
            }
        }
        return i;
    }

    @Override // k12
    public final int j() {
        return 1;
    }

    @Override // k12
    public final boolean k() {
        this.b.K1(false);
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        i62 i62Var = this.w;
        super.onLayout(z, i, i2, i3, i4);
        Point point = hl.q;
        boolean z2 = point.y > point.x;
        if (this.U != z2) {
            this.U = z2;
            int size = i62Var.b.size();
            for (int i5 = 0; i5 < size; i5++) {
                h62 h62Var = (h62) i62Var.b.get(i5);
                if (((ArrayList) h62Var.k.f).size() == 1) {
                    h62Var.b(h62Var.k, true);
                }
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.T) {
            return;
        }
        super.requestLayout();
    }

    @Override // k12
    public final void t() {
        uq6 uq6Var;
        this.K = null;
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, false);
        }
        ArrayList arrayList = this.w.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((h62) obj).h;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                g62 g62Var = (g62) obj2;
                if (g62Var.e && (uq6Var = g62Var.b) != null) {
                    uq6Var.R = false;
                }
            }
        }
    }

    @Override // k12
    public final void u() {
        s12 s12Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        this.R = false;
        ViewPropertyAnimator viewPropertyAnimator = this.P;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator interpolator = this.y.animate().alpha(0.0f).setDuration(150L).setInterpolator(v43.j);
        this.P = interpolator;
        interpolator.start();
        if (getSelectedItemsCount() > 1 && (chatAttachAlertPhotoLayout = (s12Var = this.b).d2) != null) {
            chatAttachAlertPhotoLayout.h1.setIcon(R.drawable.msg_view_file);
            s12Var.d2.h1.setText(xd6.M0(2131753942, null));
            s12Var.d2.h1.setRightIcon(R.drawable.msg_arrowright);
        }
        this.w.i(this.Q, true);
    }

    @Override // k12
    public final void w(int i) {
        try {
            this.b.d2.w(i);
        } catch (Exception unused) {
        }
    }
}
