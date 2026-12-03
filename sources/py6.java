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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class py6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ xy6 b;

    public py6(xy6 xy6Var, boolean z) {
        this.b = xy6Var;
        this.a = z;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i;
        HashMap hashMap;
        HashMap hashMap2;
        Bitmap bitmap;
        xy6 xy6Var = this.b;
        xy6Var.K.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (xy6Var.w0) {
            xy6Var.x0 = true;
            return;
        }
        f07 f07Var = xy6Var.r;
        int i2 = xy6Var.R.getLayoutParams().height;
        xy6.o(-1, xy6Var.R);
        xy6Var.u(xy6Var.h());
        View decorView = xy6Var.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(xy6Var.getWindow().getAttributes().width, TLObject.FLAG_30), 0);
        xy6.o(i2, xy6Var.R);
        if (!(xy6Var.L.getDrawable() instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) xy6Var.L.getDrawable()).getBitmap()) == null) {
            i = 0;
        } else {
            i = xy6Var.k(bitmap.getWidth(), bitmap.getHeight());
            xy6Var.L.setScaleType(bitmap.getWidth() >= bitmap.getHeight() ? ImageView.ScaleType.FIT_XY : ImageView.ScaleType.FIT_CENTER);
        }
        int l = xy6Var.l(xy6Var.h());
        int size = xy6Var.X.size();
        int size2 = xy6Var.n() ? DesugarCollections.unmodifiableList(f07Var.v).size() * xy6Var.f0 : 0;
        if (size > 0) {
            size2 += xy6Var.h0;
        }
        int min = Math.min(size2, xy6Var.g0);
        if (!xy6Var.v0) {
            min = 0;
        }
        int max = Math.max(i, min) + l;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int height = rect.height() - (xy6Var.J.getMeasuredHeight() - xy6Var.K.getMeasuredHeight());
        if (i <= 0 || max > height) {
            if (xy6Var.R.getMeasuredHeight() + xy6Var.V.getLayoutParams().height >= xy6Var.K.getMeasuredHeight()) {
                xy6Var.L.setVisibility(8);
            }
            max = min + l;
            i = 0;
        } else {
            xy6Var.L.setVisibility(0);
            xy6.o(i, xy6Var.L);
        }
        if (!xy6Var.h() || max > height) {
            xy6Var.S.setVisibility(8);
        } else {
            xy6Var.S.setVisibility(0);
        }
        xy6Var.u(xy6Var.S.getVisibility() == 0);
        int l2 = xy6Var.l(xy6Var.S.getVisibility() == 0);
        int max2 = Math.max(i, min) + l2;
        if (max2 > height) {
            min -= max2 - height;
        } else {
            height = max2;
        }
        xy6Var.R.clearAnimation();
        xy6Var.V.clearAnimation();
        xy6Var.K.clearAnimation();
        LinearLayout linearLayout = xy6Var.R;
        boolean z = this.a;
        if (z) {
            xy6Var.f(l2, linearLayout);
            xy6Var.f(min, xy6Var.V);
            xy6Var.f(height, xy6Var.K);
        } else {
            xy6.o(l2, linearLayout);
            xy6.o(min, xy6Var.V);
            xy6.o(height, xy6Var.K);
        }
        xy6.o(rect.height(), xy6Var.I);
        List unmodifiableList = DesugarCollections.unmodifiableList(f07Var.v);
        boolean isEmpty = unmodifiableList.isEmpty();
        ArrayList arrayList = xy6Var.X;
        if (isEmpty) {
            arrayList.clear();
            xy6Var.W.notifyDataSetChanged();
            return;
        }
        if (new HashSet(arrayList).equals(new HashSet(unmodifiableList))) {
            xy6Var.W.notifyDataSetChanged();
            return;
        }
        if (z) {
            OverlayListView overlayListView = xy6Var.V;
            wy6 wy6Var = xy6Var.W;
            hashMap = new HashMap();
            int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
            for (int i3 = 0; i3 < overlayListView.getChildCount(); i3++) {
                Object item = wy6Var.getItem(firstVisiblePosition + i3);
                View childAt = overlayListView.getChildAt(i3);
                hashMap.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
            }
        } else {
            hashMap = null;
        }
        if (z) {
            Context context = xy6Var.s;
            OverlayListView overlayListView2 = xy6Var.V;
            wy6 wy6Var2 = xy6Var.W;
            hashMap2 = new HashMap();
            int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
            for (int i4 = 0; i4 < overlayListView2.getChildCount(); i4++) {
                Object item2 = wy6Var2.getItem(firstVisiblePosition2 + i4);
                View childAt2 = overlayListView2.getChildAt(i4);
                Bitmap createBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                childAt2.draw(new Canvas(createBitmap));
                hashMap2.put(item2, new BitmapDrawable(context.getResources(), createBitmap));
            }
        } else {
            hashMap2 = null;
        }
        ArrayList arrayList2 = xy6Var.X;
        HashSet hashSet = new HashSet(unmodifiableList);
        hashSet.removeAll(arrayList2);
        xy6Var.Y = hashSet;
        HashSet hashSet2 = new HashSet(xy6Var.X);
        hashSet2.removeAll(unmodifiableList);
        xy6Var.Z = hashSet2;
        xy6Var.X.addAll(0, xy6Var.Y);
        xy6Var.X.removeAll(xy6Var.Z);
        xy6Var.W.notifyDataSetChanged();
        if (z && xy6Var.v0) {
            if (xy6Var.Z.size() + xy6Var.Y.size() > 0) {
                xy6Var.V.setEnabled(false);
                xy6Var.V.requestLayout();
                xy6Var.w0 = true;
                xy6Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new ry6(xy6Var, hashMap, hashMap2));
                return;
            }
        }
        xy6Var.Y = null;
        xy6Var.Z = null;
    }
}
