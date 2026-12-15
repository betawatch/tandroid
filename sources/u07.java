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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class u07 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ c17 b;

    public u07(c17 c17Var, boolean z) {
        this.b = c17Var;
        this.a = z;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i;
        HashMap hashMap;
        HashMap hashMap2;
        Bitmap bitmap;
        c17 c17Var = this.b;
        c17Var.K.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (c17Var.w0) {
            c17Var.x0 = true;
            return;
        }
        j27 j27Var = c17Var.r;
        int i2 = c17Var.R.getLayoutParams().height;
        c17.o(-1, c17Var.R);
        c17Var.u(c17Var.h());
        View decorView = c17Var.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(c17Var.getWindow().getAttributes().width, TLObject.FLAG_30), 0);
        c17.o(i2, c17Var.R);
        if (!(c17Var.L.getDrawable() instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) c17Var.L.getDrawable()).getBitmap()) == null) {
            i = 0;
        } else {
            i = c17Var.k(bitmap.getWidth(), bitmap.getHeight());
            c17Var.L.setScaleType(bitmap.getWidth() >= bitmap.getHeight() ? ImageView.ScaleType.FIT_XY : ImageView.ScaleType.FIT_CENTER);
        }
        int l = c17Var.l(c17Var.h());
        int size = c17Var.X.size();
        int size2 = c17Var.n() ? DesugarCollections.unmodifiableList(j27Var.v).size() * c17Var.f0 : 0;
        if (size > 0) {
            size2 += c17Var.h0;
        }
        int min = Math.min(size2, c17Var.g0);
        if (!c17Var.v0) {
            min = 0;
        }
        int max = Math.max(i, min) + l;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int height = rect.height() - (c17Var.J.getMeasuredHeight() - c17Var.K.getMeasuredHeight());
        if (i <= 0 || max > height) {
            if (c17Var.R.getMeasuredHeight() + c17Var.V.getLayoutParams().height >= c17Var.K.getMeasuredHeight()) {
                c17Var.L.setVisibility(8);
            }
            max = min + l;
            i = 0;
        } else {
            c17Var.L.setVisibility(0);
            c17.o(i, c17Var.L);
        }
        if (!c17Var.h() || max > height) {
            c17Var.S.setVisibility(8);
        } else {
            c17Var.S.setVisibility(0);
        }
        c17Var.u(c17Var.S.getVisibility() == 0);
        int l2 = c17Var.l(c17Var.S.getVisibility() == 0);
        int max2 = Math.max(i, min) + l2;
        if (max2 > height) {
            min -= max2 - height;
        } else {
            height = max2;
        }
        c17Var.R.clearAnimation();
        c17Var.V.clearAnimation();
        c17Var.K.clearAnimation();
        LinearLayout linearLayout = c17Var.R;
        boolean z = this.a;
        if (z) {
            c17Var.f(l2, linearLayout);
            c17Var.f(min, c17Var.V);
            c17Var.f(height, c17Var.K);
        } else {
            c17.o(l2, linearLayout);
            c17.o(min, c17Var.V);
            c17.o(height, c17Var.K);
        }
        c17.o(rect.height(), c17Var.I);
        List unmodifiableList = DesugarCollections.unmodifiableList(j27Var.v);
        boolean isEmpty = unmodifiableList.isEmpty();
        ArrayList arrayList = c17Var.X;
        if (isEmpty) {
            arrayList.clear();
            c17Var.W.notifyDataSetChanged();
            return;
        }
        if (new HashSet(arrayList).equals(new HashSet(unmodifiableList))) {
            c17Var.W.notifyDataSetChanged();
            return;
        }
        if (z) {
            OverlayListView overlayListView = c17Var.V;
            b17 b17Var = c17Var.W;
            hashMap = new HashMap();
            int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
            for (int i3 = 0; i3 < overlayListView.getChildCount(); i3++) {
                Object item = b17Var.getItem(firstVisiblePosition + i3);
                View childAt = overlayListView.getChildAt(i3);
                hashMap.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
            }
        } else {
            hashMap = null;
        }
        if (z) {
            Context context = c17Var.s;
            OverlayListView overlayListView2 = c17Var.V;
            b17 b17Var2 = c17Var.W;
            hashMap2 = new HashMap();
            int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
            for (int i4 = 0; i4 < overlayListView2.getChildCount(); i4++) {
                Object item2 = b17Var2.getItem(firstVisiblePosition2 + i4);
                View childAt2 = overlayListView2.getChildAt(i4);
                Bitmap createBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                childAt2.draw(new Canvas(createBitmap));
                hashMap2.put(item2, new BitmapDrawable(context.getResources(), createBitmap));
            }
        } else {
            hashMap2 = null;
        }
        ArrayList arrayList2 = c17Var.X;
        HashSet hashSet = new HashSet(unmodifiableList);
        hashSet.removeAll(arrayList2);
        c17Var.Y = hashSet;
        HashSet hashSet2 = new HashSet(c17Var.X);
        hashSet2.removeAll(unmodifiableList);
        c17Var.Z = hashSet2;
        c17Var.X.addAll(0, c17Var.Y);
        c17Var.X.removeAll(c17Var.Z);
        c17Var.W.notifyDataSetChanged();
        if (z && c17Var.v0) {
            if (c17Var.Z.size() + c17Var.Y.size() > 0) {
                c17Var.V.setEnabled(false);
                c17Var.V.requestLayout();
                c17Var.w0 = true;
                c17Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new w07(c17Var, hashMap, hashMap2));
                return;
            }
        }
        c17Var.Y = null;
        c17Var.Z = null;
    }
}
