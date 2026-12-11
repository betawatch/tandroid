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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class a07 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ i07 b;

    public a07(i07 i07Var, boolean z) {
        this.b = i07Var;
        this.a = z;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i;
        HashMap hashMap;
        HashMap hashMap2;
        Bitmap bitmap;
        i07 i07Var = this.b;
        i07Var.K.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (i07Var.w0) {
            i07Var.x0 = true;
            return;
        }
        p17 p17Var = i07Var.r;
        int i2 = i07Var.R.getLayoutParams().height;
        i07.o(-1, i07Var.R);
        i07Var.u(i07Var.h());
        View decorView = i07Var.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(i07Var.getWindow().getAttributes().width, TLObject.FLAG_30), 0);
        i07.o(i2, i07Var.R);
        if (!(i07Var.L.getDrawable() instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) i07Var.L.getDrawable()).getBitmap()) == null) {
            i = 0;
        } else {
            i = i07Var.k(bitmap.getWidth(), bitmap.getHeight());
            i07Var.L.setScaleType(bitmap.getWidth() >= bitmap.getHeight() ? ImageView.ScaleType.FIT_XY : ImageView.ScaleType.FIT_CENTER);
        }
        int l = i07Var.l(i07Var.h());
        int size = i07Var.X.size();
        int size2 = i07Var.n() ? DesugarCollections.unmodifiableList(p17Var.v).size() * i07Var.f0 : 0;
        if (size > 0) {
            size2 += i07Var.h0;
        }
        int min = Math.min(size2, i07Var.g0);
        if (!i07Var.v0) {
            min = 0;
        }
        int max = Math.max(i, min) + l;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int height = rect.height() - (i07Var.J.getMeasuredHeight() - i07Var.K.getMeasuredHeight());
        if (i <= 0 || max > height) {
            if (i07Var.R.getMeasuredHeight() + i07Var.V.getLayoutParams().height >= i07Var.K.getMeasuredHeight()) {
                i07Var.L.setVisibility(8);
            }
            max = min + l;
            i = 0;
        } else {
            i07Var.L.setVisibility(0);
            i07.o(i, i07Var.L);
        }
        if (!i07Var.h() || max > height) {
            i07Var.S.setVisibility(8);
        } else {
            i07Var.S.setVisibility(0);
        }
        i07Var.u(i07Var.S.getVisibility() == 0);
        int l2 = i07Var.l(i07Var.S.getVisibility() == 0);
        int max2 = Math.max(i, min) + l2;
        if (max2 > height) {
            min -= max2 - height;
        } else {
            height = max2;
        }
        i07Var.R.clearAnimation();
        i07Var.V.clearAnimation();
        i07Var.K.clearAnimation();
        LinearLayout linearLayout = i07Var.R;
        boolean z = this.a;
        if (z) {
            i07Var.f(l2, linearLayout);
            i07Var.f(min, i07Var.V);
            i07Var.f(height, i07Var.K);
        } else {
            i07.o(l2, linearLayout);
            i07.o(min, i07Var.V);
            i07.o(height, i07Var.K);
        }
        i07.o(rect.height(), i07Var.I);
        List unmodifiableList = DesugarCollections.unmodifiableList(p17Var.v);
        boolean isEmpty = unmodifiableList.isEmpty();
        ArrayList arrayList = i07Var.X;
        if (isEmpty) {
            arrayList.clear();
            i07Var.W.notifyDataSetChanged();
            return;
        }
        if (new HashSet(arrayList).equals(new HashSet(unmodifiableList))) {
            i07Var.W.notifyDataSetChanged();
            return;
        }
        if (z) {
            OverlayListView overlayListView = i07Var.V;
            h07 h07Var = i07Var.W;
            hashMap = new HashMap();
            int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
            for (int i3 = 0; i3 < overlayListView.getChildCount(); i3++) {
                Object item = h07Var.getItem(firstVisiblePosition + i3);
                View childAt = overlayListView.getChildAt(i3);
                hashMap.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
            }
        } else {
            hashMap = null;
        }
        if (z) {
            Context context = i07Var.s;
            OverlayListView overlayListView2 = i07Var.V;
            h07 h07Var2 = i07Var.W;
            hashMap2 = new HashMap();
            int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
            for (int i4 = 0; i4 < overlayListView2.getChildCount(); i4++) {
                Object item2 = h07Var2.getItem(firstVisiblePosition2 + i4);
                View childAt2 = overlayListView2.getChildAt(i4);
                Bitmap createBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                childAt2.draw(new Canvas(createBitmap));
                hashMap2.put(item2, new BitmapDrawable(context.getResources(), createBitmap));
            }
        } else {
            hashMap2 = null;
        }
        ArrayList arrayList2 = i07Var.X;
        HashSet hashSet = new HashSet(unmodifiableList);
        hashSet.removeAll(arrayList2);
        i07Var.Y = hashSet;
        HashSet hashSet2 = new HashSet(i07Var.X);
        hashSet2.removeAll(unmodifiableList);
        i07Var.Z = hashSet2;
        i07Var.X.addAll(0, i07Var.Y);
        i07Var.X.removeAll(i07Var.Z);
        i07Var.W.notifyDataSetChanged();
        if (z && i07Var.v0) {
            if (i07Var.Z.size() + i07Var.Y.size() > 0) {
                i07Var.V.setEnabled(false);
                i07Var.V.requestLayout();
                i07Var.w0 = true;
                i07Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new c07(i07Var, hashMap, hashMap2));
                return;
            }
        }
        i07Var.Y = null;
        i07Var.Z = null;
    }
}
