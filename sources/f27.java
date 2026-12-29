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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class f27 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ n27 b;

    public f27(n27 n27Var, boolean z) {
        this.b = n27Var;
        this.a = z;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i;
        HashMap hashMap;
        HashMap hashMap2;
        Bitmap bitmap;
        n27 n27Var = this.b;
        n27Var.N.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (n27Var.z0) {
            n27Var.A0 = true;
            return;
        }
        v37 v37Var = n27Var.r;
        int i2 = n27Var.U.getLayoutParams().height;
        n27.o(-1, n27Var.U);
        n27Var.u(n27Var.h());
        View decorView = n27Var.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(n27Var.getWindow().getAttributes().width, TLObject.FLAG_30), 0);
        n27.o(i2, n27Var.U);
        if (!(n27Var.O.getDrawable() instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) n27Var.O.getDrawable()).getBitmap()) == null) {
            i = 0;
        } else {
            i = n27Var.k(bitmap.getWidth(), bitmap.getHeight());
            n27Var.O.setScaleType(bitmap.getWidth() >= bitmap.getHeight() ? ImageView.ScaleType.FIT_XY : ImageView.ScaleType.FIT_CENTER);
        }
        int l = n27Var.l(n27Var.h());
        int size = n27Var.a0.size();
        int size2 = n27Var.n() ? DesugarCollections.unmodifiableList(v37Var.v).size() * n27Var.i0 : 0;
        if (size > 0) {
            size2 += n27Var.k0;
        }
        int min = Math.min(size2, n27Var.j0);
        if (!n27Var.y0) {
            min = 0;
        }
        int max = Math.max(i, min) + l;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int height = rect.height() - (n27Var.M.getMeasuredHeight() - n27Var.N.getMeasuredHeight());
        if (i <= 0 || max > height) {
            if (n27Var.U.getMeasuredHeight() + n27Var.Y.getLayoutParams().height >= n27Var.N.getMeasuredHeight()) {
                n27Var.O.setVisibility(8);
            }
            max = min + l;
            i = 0;
        } else {
            n27Var.O.setVisibility(0);
            n27.o(i, n27Var.O);
        }
        if (!n27Var.h() || max > height) {
            n27Var.V.setVisibility(8);
        } else {
            n27Var.V.setVisibility(0);
        }
        n27Var.u(n27Var.V.getVisibility() == 0);
        int l2 = n27Var.l(n27Var.V.getVisibility() == 0);
        int max2 = Math.max(i, min) + l2;
        if (max2 > height) {
            min -= max2 - height;
        } else {
            height = max2;
        }
        n27Var.U.clearAnimation();
        n27Var.Y.clearAnimation();
        n27Var.N.clearAnimation();
        LinearLayout linearLayout = n27Var.U;
        boolean z = this.a;
        if (z) {
            n27Var.f(l2, linearLayout);
            n27Var.f(min, n27Var.Y);
            n27Var.f(height, n27Var.N);
        } else {
            n27.o(l2, linearLayout);
            n27.o(min, n27Var.Y);
            n27.o(height, n27Var.N);
        }
        n27.o(rect.height(), n27Var.L);
        List unmodifiableList = DesugarCollections.unmodifiableList(v37Var.v);
        boolean isEmpty = unmodifiableList.isEmpty();
        ArrayList arrayList = n27Var.a0;
        if (isEmpty) {
            arrayList.clear();
            n27Var.Z.notifyDataSetChanged();
            return;
        }
        if (new HashSet(arrayList).equals(new HashSet(unmodifiableList))) {
            n27Var.Z.notifyDataSetChanged();
            return;
        }
        if (z) {
            OverlayListView overlayListView = n27Var.Y;
            m27 m27Var = n27Var.Z;
            hashMap = new HashMap();
            int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
            for (int i3 = 0; i3 < overlayListView.getChildCount(); i3++) {
                Object item = m27Var.getItem(firstVisiblePosition + i3);
                View childAt = overlayListView.getChildAt(i3);
                hashMap.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
            }
        } else {
            hashMap = null;
        }
        if (z) {
            Context context = n27Var.s;
            OverlayListView overlayListView2 = n27Var.Y;
            m27 m27Var2 = n27Var.Z;
            hashMap2 = new HashMap();
            int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
            for (int i4 = 0; i4 < overlayListView2.getChildCount(); i4++) {
                Object item2 = m27Var2.getItem(firstVisiblePosition2 + i4);
                View childAt2 = overlayListView2.getChildAt(i4);
                Bitmap createBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                childAt2.draw(new Canvas(createBitmap));
                hashMap2.put(item2, new BitmapDrawable(context.getResources(), createBitmap));
            }
        } else {
            hashMap2 = null;
        }
        ArrayList arrayList2 = n27Var.a0;
        HashSet hashSet = new HashSet(unmodifiableList);
        hashSet.removeAll(arrayList2);
        n27Var.b0 = hashSet;
        HashSet hashSet2 = new HashSet(n27Var.a0);
        hashSet2.removeAll(unmodifiableList);
        n27Var.c0 = hashSet2;
        n27Var.a0.addAll(0, n27Var.b0);
        n27Var.a0.removeAll(n27Var.c0);
        n27Var.Z.notifyDataSetChanged();
        if (z && n27Var.y0) {
            if (n27Var.c0.size() + n27Var.b0.size() > 0) {
                n27Var.Y.setEnabled(false);
                n27Var.Y.requestLayout();
                n27Var.z0 = true;
                n27Var.Y.getViewTreeObserver().addOnGlobalLayoutListener(new h27(n27Var, hashMap, hashMap2));
                return;
            }
        }
        n27Var.b0 = null;
        n27Var.c0 = null;
    }
}
