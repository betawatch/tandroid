// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.mediarouter.app.OverlayListView;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class iy6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ qy6 b;

    public iy6(qy6 qy6Var, boolean z) {
        this.b = qy6Var;
        this.a = z;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i;
        HashMap hashMap;
        HashMap hashMap2;
        Bitmap bitmap;
        qy6 qy6Var = this.b;
        qy6Var.N.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (qy6Var.z0) {
            qy6Var.A0 = true;
            return;
        }
        xz6 xz6Var = qy6Var.r;
        int i2 = qy6Var.U.getLayoutParams().height;
        qy6.o(-1, qy6Var.U);
        qy6Var.u(qy6Var.h());
        View decorView = qy6Var.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(qy6Var.getWindow().getAttributes().width, TLObject.FLAG_30), 0);
        qy6.o(i2, qy6Var.U);
        if (!(qy6Var.O.getDrawable() instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) qy6Var.O.getDrawable()).getBitmap()) == null) {
            i = 0;
        } else {
            i = qy6Var.k(bitmap.getWidth(), bitmap.getHeight());
            qy6Var.O.setScaleType(bitmap.getWidth() >= bitmap.getHeight() ? ImageView.ScaleType.FIT_XY : ImageView.ScaleType.FIT_CENTER);
        }
        int l = qy6Var.l(qy6Var.h());
        int size = qy6Var.a0.size();
        int size2 = qy6Var.n() ? DesugarCollections.unmodifiableList(xz6Var.v).size() * qy6Var.i0 : 0;
        if (size > 0) {
            size2 += qy6Var.k0;
        }
        int min = Math.min(size2, qy6Var.j0);
        if (!qy6Var.y0) {
            min = 0;
        }
        int max = Math.max(i, min) + l;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int height = rect.height() - (qy6Var.M.getMeasuredHeight() - qy6Var.N.getMeasuredHeight());
        if (i <= 0 || max > height) {
            if (qy6Var.U.getMeasuredHeight() + qy6Var.Y.getLayoutParams().height >= qy6Var.N.getMeasuredHeight()) {
                qy6Var.O.setVisibility(8);
            }
            max = min + l;
            i = 0;
        } else {
            qy6Var.O.setVisibility(0);
            qy6.o(i, qy6Var.O);
        }
        if (!qy6Var.h() || max > height) {
            qy6Var.V.setVisibility(8);
        } else {
            qy6Var.V.setVisibility(0);
        }
        qy6Var.u(qy6Var.V.getVisibility() == 0);
        int l2 = qy6Var.l(qy6Var.V.getVisibility() == 0);
        int max2 = Math.max(i, min) + l2;
        if (max2 > height) {
            min -= max2 - height;
        } else {
            height = max2;
        }
        qy6Var.U.clearAnimation();
        qy6Var.Y.clearAnimation();
        qy6Var.N.clearAnimation();
        LinearLayout linearLayout = qy6Var.U;
        boolean z = this.a;
        if (z) {
            qy6Var.f(l2, linearLayout);
            qy6Var.f(min, qy6Var.Y);
            qy6Var.f(height, qy6Var.N);
        } else {
            qy6.o(l2, linearLayout);
            qy6.o(min, qy6Var.Y);
            qy6.o(height, qy6Var.N);
        }
        qy6.o(rect.height(), qy6Var.L);
        List unmodifiableList = DesugarCollections.unmodifiableList(xz6Var.v);
        boolean isEmpty = unmodifiableList.isEmpty();
        ArrayList arrayList = qy6Var.a0;
        if (isEmpty) {
            arrayList.clear();
            qy6Var.Z.notifyDataSetChanged();
            return;
        }
        if (new HashSet(arrayList).equals(new HashSet(unmodifiableList))) {
            qy6Var.Z.notifyDataSetChanged();
            return;
        }
        if (z) {
            OverlayListView overlayListView = qy6Var.Y;
            py6 py6Var = qy6Var.Z;
            hashMap = new HashMap();
            int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
            for (int i3 = 0; i3 < overlayListView.getChildCount(); i3++) {
                Object item = py6Var.getItem(firstVisiblePosition + i3);
                View childAt = overlayListView.getChildAt(i3);
                hashMap.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
            }
        } else {
            hashMap = null;
        }
        if (z) {
            Context context = qy6Var.s;
            OverlayListView overlayListView2 = qy6Var.Y;
            py6 py6Var2 = qy6Var.Z;
            hashMap2 = new HashMap();
            int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
            for (int i4 = 0; i4 < overlayListView2.getChildCount(); i4++) {
                Object item2 = py6Var2.getItem(firstVisiblePosition2 + i4);
                View childAt2 = overlayListView2.getChildAt(i4);
                Bitmap createBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                childAt2.draw(new Canvas(createBitmap));
                hashMap2.put(item2, new BitmapDrawable(context.getResources(), createBitmap));
            }
        } else {
            hashMap2 = null;
        }
        ArrayList arrayList2 = qy6Var.a0;
        HashSet hashSet = new HashSet(unmodifiableList);
        hashSet.removeAll(arrayList2);
        qy6Var.b0 = hashSet;
        HashSet hashSet2 = new HashSet(qy6Var.a0);
        hashSet2.removeAll(unmodifiableList);
        qy6Var.c0 = hashSet2;
        qy6Var.a0.addAll(0, qy6Var.b0);
        qy6Var.a0.removeAll(qy6Var.c0);
        qy6Var.Z.notifyDataSetChanged();
        if (z && qy6Var.y0) {
            if (qy6Var.c0.size() + qy6Var.b0.size() > 0) {
                qy6Var.Y.setEnabled(false);
                qy6Var.Y.requestLayout();
                qy6Var.z0 = true;
                qy6Var.Y.getViewTreeObserver().addOnGlobalLayoutListener(new ky6(qy6Var, hashMap, hashMap2));
                return;
            }
        }
        qy6Var.b0 = null;
        qy6Var.c0 = null;
    }
}
