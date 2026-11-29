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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class f72 extends g22 {
    public static final HashMap V = new HashMap();
    public float E;
    public float F;
    public float G;
    public float H;
    public float I;
    public float J;
    public c72 K;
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
    public wqb n;
    public fv r;
    public v66 s;
    public e72 w;
    public UndoView x;
    public TextView y;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    @Override // g22
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(int i, int i2) {
        int i3;
        int L;
        float f;
        fv fvVar = this.r;
        this.T = true;
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        if (!hm.O1()) {
            Point point = hm.q;
            if (point.x > point.y) {
                i3 = (int) (i2 / 3.5f);
                this.S = i3;
                L = i3 - hm.L(52.0f);
                this.S = L;
                if (L < 0) {
                    this.S = 0;
                }
                if (fvVar.getPaddingTop() == this.S || fvVar.getPaddingBottom() != this.e) {
                    fvVar.s1(fvVar.getPaddingLeft(), this.S, fvVar.getPaddingRight(), this.e);
                    invalidate();
                }
                TextView textView = this.y;
                if (!hm.O1()) {
                    Point point2 = hm.q;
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
        L = i3 - hm.L(52.0f);
        this.S = L;
        if (L < 0) {
        }
        if (fvVar.getPaddingTop() == this.S) {
        }
        fvVar.s1(fvVar.getPaddingLeft(), this.S, fvVar.getPaddingRight(), this.e);
        invalidate();
        TextView textView2 = this.y;
        if (!hm.O1()) {
        }
        f = 20.0f;
        textView2.setTextSize(f);
        this.T = false;
    }

    @Override // g22
    public final void E(int i) {
        o22 o22Var = this.b;
        if (i > 1) {
            o22Var.X2.S(0);
        } else {
            o22Var.X2.u(0);
        }
    }

    @Override // g22
    public final void H(g22 g22Var) {
        e72 e72Var = this.w;
        this.R = true;
        if (g22Var instanceof ChatAttachAlertPhotoLayout) {
            this.Q = (ChatAttachAlertPhotoLayout) g22Var;
            e72Var.c.clear();
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.Q;
            e72Var.h = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            e72Var.d = chatAttachAlertPhotoLayout.getSelectedPhotos();
            e72Var.c();
            e72Var.requestLayout();
            this.s.g1(0, 0);
            this.r.post(new zy1(this, g22Var, (byte) 22));
            postDelayed(new zo1(this, (byte) 26), 250L);
            e72Var.i(this.Q, false);
        } else {
            J();
        }
        ViewPropertyAnimator viewPropertyAnimator = this.P;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator interpolator = this.y.animate().alpha(1.0f).setDuration(150L).setInterpolator(r53.f);
        this.P = interpolator;
        interpolator.start();
    }

    @Override // g22
    public final void J() {
        this.r.A0(0);
    }

    @Override // g22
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
            ArrayList arrayList2 = ((d72) obj).h;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                c72 c72Var = (c72) obj2;
                RectF b = c72Var.b();
                Bitmap createBitmap = Bitmap.createBitmap(Math.max(1, Math.round(b.width())), Math.max(1, Math.round(b.height())), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.save();
                canvas.translate(-b.left, -b.top);
                c72Var.a(canvas, false);
                canvas.restore();
                Bitmap bitmap = c72Var.v;
                if (bitmap != null && !bitmap.isRecycled()) {
                    c72Var.v.recycle();
                }
                c72Var.v = createBitmap;
                c72Var.w = 0.0f;
                c72Var.O.z.invalidate();
            }
        }
    }

    @Override // g22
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
        xv1 xv1Var = this.b.s1;
        boolean z = false;
        if (xv1Var != null && (l = xv1Var.l()) != null) {
            int currentItemTop = getCurrentItemTop();
            if (hm.O1()) {
                i = 16;
            } else {
                Point point = hm.q;
                i = point.x > point.y ? 6 : 12;
            }
            if (currentItemTop < a.getCurrentActionBarHeight()) {
                currentItemTop -= hm.L((1.0f - (currentItemTop / a.getCurrentActionBarHeight())) * i);
            }
            int max = Math.max(0, currentItemTop);
            canvas.save();
            canvas.clipRect(0, max, getWidth(), getHeight());
            l.setBounds(0, max, getWidth(), hm.q.y + max);
            l.draw(canvas);
            z = true;
        }
        super.dispatchDraw(canvas);
        if (z) {
            canvas.restore();
        }
    }

    @Override // g22
    public int getCurrentItemTop() {
        fv fvVar = this.r;
        if (fvVar.getChildCount() <= 0) {
            fvVar.setTopGlowOffset(fvVar.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = fvVar.getChildAt(0);
        e99 e99Var = (e99) fvVar.H(childAt);
        int top = childAt.getTop();
        int L = hm.L(8.0f);
        if (top < hm.L(8.0f) || e99Var == null || e99Var.b() != 0) {
            top = L;
        }
        fvVar.setTopGlowOffset(top);
        return top;
    }

    @Override // g22
    public int getFirstOffset() {
        return hm.L(56.0f) + getListTopPadding();
    }

    @Override // g22
    public int getListTopPadding() {
        return this.r.getPaddingTop();
    }

    public float getPreviewScale() {
        Point point = hm.q;
        return point.y > point.x ? 0.8f : 0.45f;
    }

    @Override // g22
    public int getSelectedItemsCount() {
        z62 z62Var;
        ArrayList arrayList;
        ArrayList arrayList2 = this.w.b;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            d72 d72Var = (d72) arrayList2.get(i2);
            if (d72Var != null && (z62Var = d72Var.k) != null && (arrayList = (ArrayList) z62Var.f) != null) {
                i = arrayList.size() + i;
            }
        }
        return i;
    }

    @Override // g22
    public final int j() {
        return 1;
    }

    @Override // g22
    public final boolean k() {
        this.b.K1(false);
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        e72 e72Var = this.w;
        super.onLayout(z, i, i2, i3, i4);
        Point point = hm.q;
        boolean z2 = point.y > point.x;
        if (this.U != z2) {
            this.U = z2;
            int size = e72Var.b.size();
            for (int i5 = 0; i5 < size; i5++) {
                d72 d72Var = (d72) e72Var.b.get(i5);
                if (((ArrayList) d72Var.k.f).size() == 1) {
                    d72Var.b(d72Var.k, true);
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

    @Override // g22
    public final void t() {
        lq6 lq6Var;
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
            ArrayList arrayList2 = ((d72) obj).h;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                c72 c72Var = (c72) obj2;
                if (c72Var.e && (lq6Var = c72Var.b) != null) {
                    lq6Var.R = false;
                }
            }
        }
    }

    @Override // g22
    public final void u() {
        o22 o22Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        this.R = false;
        ViewPropertyAnimator viewPropertyAnimator = this.P;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator interpolator = this.y.animate().alpha(0.0f).setDuration(150L).setInterpolator(r53.j);
        this.P = interpolator;
        interpolator.start();
        if (getSelectedItemsCount() > 1 && (chatAttachAlertPhotoLayout = (o22Var = this.b).d2) != null) {
            chatAttachAlertPhotoLayout.h1.setIcon(R.drawable.msg_view_file);
            o22Var.d2.h1.setText(nd6.M0(2131753918, null));
            o22Var.d2.h1.setRightIcon(R.drawable.msg_arrowright);
        }
        this.w.i(this.Q, true);
    }

    @Override // g22
    public final void w(int i) {
        try {
            this.b.d2.w(i);
        } catch (Exception unused) {
        }
    }
}
