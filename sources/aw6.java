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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class aw6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ iw6 b;

    public aw6(iw6 iw6Var, boolean z) {
        this.b = iw6Var;
        this.a = z;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i;
        HashMap hashMap;
        HashMap hashMap2;
        Bitmap bitmap;
        iw6 iw6Var = this.b;
        iw6Var.N.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (iw6Var.z0) {
            iw6Var.A0 = true;
            return;
        }
        qx6 qx6Var = iw6Var.r;
        int i2 = iw6Var.U.getLayoutParams().height;
        iw6.o(-1, iw6Var.U);
        iw6Var.u(iw6Var.h());
        View decorView = iw6Var.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(iw6Var.getWindow().getAttributes().width, TLObject.FLAG_30), 0);
        iw6.o(i2, iw6Var.U);
        if (!(iw6Var.O.getDrawable() instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) iw6Var.O.getDrawable()).getBitmap()) == null) {
            i = 0;
        } else {
            i = iw6Var.k(bitmap.getWidth(), bitmap.getHeight());
            iw6Var.O.setScaleType(bitmap.getWidth() >= bitmap.getHeight() ? ImageView.ScaleType.FIT_XY : ImageView.ScaleType.FIT_CENTER);
        }
        int l = iw6Var.l(iw6Var.h());
        int size = iw6Var.a0.size();
        int size2 = iw6Var.n() ? DesugarCollections.unmodifiableList(qx6Var.v).size() * iw6Var.i0 : 0;
        if (size > 0) {
            size2 += iw6Var.k0;
        }
        int min = Math.min(size2, iw6Var.j0);
        if (!iw6Var.y0) {
            min = 0;
        }
        int max = Math.max(i, min) + l;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int height = rect.height() - (iw6Var.M.getMeasuredHeight() - iw6Var.N.getMeasuredHeight());
        if (i <= 0 || max > height) {
            if (iw6Var.U.getMeasuredHeight() + iw6Var.Y.getLayoutParams().height >= iw6Var.N.getMeasuredHeight()) {
                iw6Var.O.setVisibility(8);
            }
            max = min + l;
            i = 0;
        } else {
            iw6Var.O.setVisibility(0);
            iw6.o(i, iw6Var.O);
        }
        if (!iw6Var.h() || max > height) {
            iw6Var.V.setVisibility(8);
        } else {
            iw6Var.V.setVisibility(0);
        }
        iw6Var.u(iw6Var.V.getVisibility() == 0);
        int l2 = iw6Var.l(iw6Var.V.getVisibility() == 0);
        int max2 = Math.max(i, min) + l2;
        if (max2 > height) {
            min -= max2 - height;
        } else {
            height = max2;
        }
        iw6Var.U.clearAnimation();
        iw6Var.Y.clearAnimation();
        iw6Var.N.clearAnimation();
        LinearLayout linearLayout = iw6Var.U;
        boolean z = this.a;
        if (z) {
            iw6Var.f(l2, linearLayout);
            iw6Var.f(min, iw6Var.Y);
            iw6Var.f(height, iw6Var.N);
        } else {
            iw6.o(l2, linearLayout);
            iw6.o(min, iw6Var.Y);
            iw6.o(height, iw6Var.N);
        }
        iw6.o(rect.height(), iw6Var.L);
        List unmodifiableList = DesugarCollections.unmodifiableList(qx6Var.v);
        boolean isEmpty = unmodifiableList.isEmpty();
        ArrayList arrayList = iw6Var.a0;
        if (isEmpty) {
            arrayList.clear();
            iw6Var.Z.notifyDataSetChanged();
            return;
        }
        if (new HashSet(arrayList).equals(new HashSet(unmodifiableList))) {
            iw6Var.Z.notifyDataSetChanged();
            return;
        }
        if (z) {
            OverlayListView overlayListView = iw6Var.Y;
            hw6 hw6Var = iw6Var.Z;
            hashMap = new HashMap();
            int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
            for (int i3 = 0; i3 < overlayListView.getChildCount(); i3++) {
                Object item = hw6Var.getItem(firstVisiblePosition + i3);
                View childAt = overlayListView.getChildAt(i3);
                hashMap.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
            }
        } else {
            hashMap = null;
        }
        if (z) {
            Context context = iw6Var.s;
            OverlayListView overlayListView2 = iw6Var.Y;
            hw6 hw6Var2 = iw6Var.Z;
            hashMap2 = new HashMap();
            int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
            for (int i4 = 0; i4 < overlayListView2.getChildCount(); i4++) {
                Object item2 = hw6Var2.getItem(firstVisiblePosition2 + i4);
                View childAt2 = overlayListView2.getChildAt(i4);
                Bitmap createBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                childAt2.draw(new Canvas(createBitmap));
                hashMap2.put(item2, new BitmapDrawable(context.getResources(), createBitmap));
            }
        } else {
            hashMap2 = null;
        }
        ArrayList arrayList2 = iw6Var.a0;
        HashSet hashSet = new HashSet(unmodifiableList);
        hashSet.removeAll(arrayList2);
        iw6Var.b0 = hashSet;
        HashSet hashSet2 = new HashSet(iw6Var.a0);
        hashSet2.removeAll(unmodifiableList);
        iw6Var.c0 = hashSet2;
        iw6Var.a0.addAll(0, iw6Var.b0);
        iw6Var.a0.removeAll(iw6Var.c0);
        iw6Var.Z.notifyDataSetChanged();
        if (z && iw6Var.y0) {
            if (iw6Var.c0.size() + iw6Var.b0.size() > 0) {
                iw6Var.Y.setEnabled(false);
                iw6Var.Y.requestLayout();
                iw6Var.z0 = true;
                iw6Var.Y.getViewTreeObserver().addOnGlobalLayoutListener(new cw6(iw6Var, hashMap, hashMap2));
                return;
            }
        }
        iw6Var.b0 = null;
        iw6Var.c0 = null;
    }
}
