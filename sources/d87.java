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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class d87 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ l87 b;

    public d87(l87 l87Var, boolean z) {
        this.b = l87Var;
        this.a = z;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i;
        HashMap hashMap;
        HashMap hashMap2;
        Bitmap bitmap;
        l87 l87Var = this.b;
        l87Var.N.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (l87Var.z0) {
            l87Var.A0 = true;
            return;
        }
        t97 t97Var = l87Var.r;
        int i2 = l87Var.U.getLayoutParams().height;
        l87.o(-1, l87Var.U);
        l87Var.u(l87Var.h());
        View decorView = l87Var.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(l87Var.getWindow().getAttributes().width, TLObject.FLAG_30), 0);
        l87.o(i2, l87Var.U);
        if (!(l87Var.O.getDrawable() instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) l87Var.O.getDrawable()).getBitmap()) == null) {
            i = 0;
        } else {
            i = l87Var.k(bitmap.getWidth(), bitmap.getHeight());
            l87Var.O.setScaleType(bitmap.getWidth() >= bitmap.getHeight() ? ImageView.ScaleType.FIT_XY : ImageView.ScaleType.FIT_CENTER);
        }
        int l = l87Var.l(l87Var.h());
        int size = l87Var.a0.size();
        int size2 = l87Var.n() ? DesugarCollections.unmodifiableList(t97Var.v).size() * l87Var.i0 : 0;
        if (size > 0) {
            size2 += l87Var.k0;
        }
        int min = Math.min(size2, l87Var.j0);
        if (!l87Var.y0) {
            min = 0;
        }
        int max = Math.max(i, min) + l;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int height = rect.height() - (l87Var.M.getMeasuredHeight() - l87Var.N.getMeasuredHeight());
        if (i <= 0 || max > height) {
            if (l87Var.U.getMeasuredHeight() + l87Var.Y.getLayoutParams().height >= l87Var.N.getMeasuredHeight()) {
                l87Var.O.setVisibility(8);
            }
            max = min + l;
            i = 0;
        } else {
            l87Var.O.setVisibility(0);
            l87.o(i, l87Var.O);
        }
        if (!l87Var.h() || max > height) {
            l87Var.V.setVisibility(8);
        } else {
            l87Var.V.setVisibility(0);
        }
        l87Var.u(l87Var.V.getVisibility() == 0);
        int l2 = l87Var.l(l87Var.V.getVisibility() == 0);
        int max2 = Math.max(i, min) + l2;
        if (max2 > height) {
            min -= max2 - height;
        } else {
            height = max2;
        }
        l87Var.U.clearAnimation();
        l87Var.Y.clearAnimation();
        l87Var.N.clearAnimation();
        LinearLayout linearLayout = l87Var.U;
        boolean z = this.a;
        if (z) {
            l87Var.f(l2, linearLayout);
            l87Var.f(min, l87Var.Y);
            l87Var.f(height, l87Var.N);
        } else {
            l87.o(l2, linearLayout);
            l87.o(min, l87Var.Y);
            l87.o(height, l87Var.N);
        }
        l87.o(rect.height(), l87Var.L);
        List unmodifiableList = DesugarCollections.unmodifiableList(t97Var.v);
        boolean isEmpty = unmodifiableList.isEmpty();
        ArrayList arrayList = l87Var.a0;
        if (isEmpty) {
            arrayList.clear();
            l87Var.Z.notifyDataSetChanged();
            return;
        }
        if (new HashSet(arrayList).equals(new HashSet(unmodifiableList))) {
            l87Var.Z.notifyDataSetChanged();
            return;
        }
        if (z) {
            OverlayListView overlayListView = l87Var.Y;
            k87 k87Var = l87Var.Z;
            hashMap = new HashMap();
            int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
            for (int i3 = 0; i3 < overlayListView.getChildCount(); i3++) {
                Object item = k87Var.getItem(firstVisiblePosition + i3);
                View childAt = overlayListView.getChildAt(i3);
                hashMap.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
            }
        } else {
            hashMap = null;
        }
        if (z) {
            Context context = l87Var.s;
            OverlayListView overlayListView2 = l87Var.Y;
            k87 k87Var2 = l87Var.Z;
            hashMap2 = new HashMap();
            int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
            for (int i4 = 0; i4 < overlayListView2.getChildCount(); i4++) {
                Object item2 = k87Var2.getItem(firstVisiblePosition2 + i4);
                View childAt2 = overlayListView2.getChildAt(i4);
                Bitmap createBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                childAt2.draw(new Canvas(createBitmap));
                hashMap2.put(item2, new BitmapDrawable(context.getResources(), createBitmap));
            }
        } else {
            hashMap2 = null;
        }
        ArrayList arrayList2 = l87Var.a0;
        HashSet hashSet = new HashSet(unmodifiableList);
        hashSet.removeAll(arrayList2);
        l87Var.b0 = hashSet;
        HashSet hashSet2 = new HashSet(l87Var.a0);
        hashSet2.removeAll(unmodifiableList);
        l87Var.c0 = hashSet2;
        l87Var.a0.addAll(0, l87Var.b0);
        l87Var.a0.removeAll(l87Var.c0);
        l87Var.Z.notifyDataSetChanged();
        if (z && l87Var.y0) {
            if (l87Var.c0.size() + l87Var.b0.size() > 0) {
                l87Var.Y.setEnabled(false);
                l87Var.Y.requestLayout();
                l87Var.z0 = true;
                l87Var.Y.getViewTreeObserver().addOnGlobalLayoutListener(new f87(l87Var, hashMap, hashMap2));
                return;
            }
        }
        l87Var.b0 = null;
        l87Var.c0 = null;
    }
}
