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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class i77 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ q77 b;

    public i77(q77 q77Var, boolean z) {
        this.b = q77Var;
        this.a = z;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i;
        HashMap hashMap;
        HashMap hashMap2;
        Bitmap bitmap;
        q77 q77Var = this.b;
        q77Var.N.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (q77Var.z0) {
            q77Var.A0 = true;
            return;
        }
        x87 x87Var = q77Var.r;
        int i2 = q77Var.U.getLayoutParams().height;
        q77.o(-1, q77Var.U);
        q77Var.u(q77Var.h());
        View decorView = q77Var.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(q77Var.getWindow().getAttributes().width, TLObject.FLAG_30), 0);
        q77.o(i2, q77Var.U);
        if (!(q77Var.O.getDrawable() instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) q77Var.O.getDrawable()).getBitmap()) == null) {
            i = 0;
        } else {
            i = q77Var.k(bitmap.getWidth(), bitmap.getHeight());
            q77Var.O.setScaleType(bitmap.getWidth() >= bitmap.getHeight() ? ImageView.ScaleType.FIT_XY : ImageView.ScaleType.FIT_CENTER);
        }
        int l = q77Var.l(q77Var.h());
        int size = q77Var.a0.size();
        int size2 = q77Var.n() ? DesugarCollections.unmodifiableList(x87Var.v).size() * q77Var.i0 : 0;
        if (size > 0) {
            size2 += q77Var.k0;
        }
        int min = Math.min(size2, q77Var.j0);
        if (!q77Var.y0) {
            min = 0;
        }
        int max = Math.max(i, min) + l;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int height = rect.height() - (q77Var.M.getMeasuredHeight() - q77Var.N.getMeasuredHeight());
        if (i <= 0 || max > height) {
            if (q77Var.U.getMeasuredHeight() + q77Var.Y.getLayoutParams().height >= q77Var.N.getMeasuredHeight()) {
                q77Var.O.setVisibility(8);
            }
            max = min + l;
            i = 0;
        } else {
            q77Var.O.setVisibility(0);
            q77.o(i, q77Var.O);
        }
        if (!q77Var.h() || max > height) {
            q77Var.V.setVisibility(8);
        } else {
            q77Var.V.setVisibility(0);
        }
        q77Var.u(q77Var.V.getVisibility() == 0);
        int l2 = q77Var.l(q77Var.V.getVisibility() == 0);
        int max2 = Math.max(i, min) + l2;
        if (max2 > height) {
            min -= max2 - height;
        } else {
            height = max2;
        }
        q77Var.U.clearAnimation();
        q77Var.Y.clearAnimation();
        q77Var.N.clearAnimation();
        LinearLayout linearLayout = q77Var.U;
        boolean z = this.a;
        if (z) {
            q77Var.f(l2, linearLayout);
            q77Var.f(min, q77Var.Y);
            q77Var.f(height, q77Var.N);
        } else {
            q77.o(l2, linearLayout);
            q77.o(min, q77Var.Y);
            q77.o(height, q77Var.N);
        }
        q77.o(rect.height(), q77Var.L);
        List unmodifiableList = DesugarCollections.unmodifiableList(x87Var.v);
        boolean isEmpty = unmodifiableList.isEmpty();
        ArrayList arrayList = q77Var.a0;
        if (isEmpty) {
            arrayList.clear();
            q77Var.Z.notifyDataSetChanged();
            return;
        }
        if (new HashSet(arrayList).equals(new HashSet(unmodifiableList))) {
            q77Var.Z.notifyDataSetChanged();
            return;
        }
        if (z) {
            OverlayListView overlayListView = q77Var.Y;
            p77 p77Var = q77Var.Z;
            hashMap = new HashMap();
            int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
            for (int i3 = 0; i3 < overlayListView.getChildCount(); i3++) {
                Object item = p77Var.getItem(firstVisiblePosition + i3);
                View childAt = overlayListView.getChildAt(i3);
                hashMap.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
            }
        } else {
            hashMap = null;
        }
        if (z) {
            Context context = q77Var.s;
            OverlayListView overlayListView2 = q77Var.Y;
            p77 p77Var2 = q77Var.Z;
            hashMap2 = new HashMap();
            int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
            for (int i4 = 0; i4 < overlayListView2.getChildCount(); i4++) {
                Object item2 = p77Var2.getItem(firstVisiblePosition2 + i4);
                View childAt2 = overlayListView2.getChildAt(i4);
                Bitmap createBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                childAt2.draw(new Canvas(createBitmap));
                hashMap2.put(item2, new BitmapDrawable(context.getResources(), createBitmap));
            }
        } else {
            hashMap2 = null;
        }
        ArrayList arrayList2 = q77Var.a0;
        HashSet hashSet = new HashSet(unmodifiableList);
        hashSet.removeAll(arrayList2);
        q77Var.b0 = hashSet;
        HashSet hashSet2 = new HashSet(q77Var.a0);
        hashSet2.removeAll(unmodifiableList);
        q77Var.c0 = hashSet2;
        q77Var.a0.addAll(0, q77Var.b0);
        q77Var.a0.removeAll(q77Var.c0);
        q77Var.Z.notifyDataSetChanged();
        if (z && q77Var.y0) {
            if (q77Var.c0.size() + q77Var.b0.size() > 0) {
                q77Var.Y.setEnabled(false);
                q77Var.Y.requestLayout();
                q77Var.z0 = true;
                q77Var.Y.getViewTreeObserver().addOnGlobalLayoutListener(new k77(q77Var, hashMap, hashMap2));
                return;
            }
        }
        q77Var.b0 = null;
        q77Var.c0 = null;
    }
}
