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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class a17 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ i17 b;

    public a17(i17 i17Var, boolean z) {
        this.b = i17Var;
        this.a = z;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i;
        HashMap hashMap;
        HashMap hashMap2;
        Bitmap bitmap;
        i17 i17Var = this.b;
        i17Var.K.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (i17Var.w0) {
            i17Var.x0 = true;
            return;
        }
        p27 p27Var = i17Var.r;
        int i2 = i17Var.R.getLayoutParams().height;
        i17.o(-1, i17Var.R);
        i17Var.u(i17Var.h());
        View decorView = i17Var.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(i17Var.getWindow().getAttributes().width, TLObject.FLAG_30), 0);
        i17.o(i2, i17Var.R);
        if (!(i17Var.L.getDrawable() instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) i17Var.L.getDrawable()).getBitmap()) == null) {
            i = 0;
        } else {
            i = i17Var.k(bitmap.getWidth(), bitmap.getHeight());
            i17Var.L.setScaleType(bitmap.getWidth() >= bitmap.getHeight() ? ImageView.ScaleType.FIT_XY : ImageView.ScaleType.FIT_CENTER);
        }
        int l = i17Var.l(i17Var.h());
        int size = i17Var.X.size();
        int size2 = i17Var.n() ? DesugarCollections.unmodifiableList(p27Var.v).size() * i17Var.f0 : 0;
        if (size > 0) {
            size2 += i17Var.h0;
        }
        int min = Math.min(size2, i17Var.g0);
        if (!i17Var.v0) {
            min = 0;
        }
        int max = Math.max(i, min) + l;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int height = rect.height() - (i17Var.J.getMeasuredHeight() - i17Var.K.getMeasuredHeight());
        if (i <= 0 || max > height) {
            if (i17Var.R.getMeasuredHeight() + i17Var.V.getLayoutParams().height >= i17Var.K.getMeasuredHeight()) {
                i17Var.L.setVisibility(8);
            }
            max = min + l;
            i = 0;
        } else {
            i17Var.L.setVisibility(0);
            i17.o(i, i17Var.L);
        }
        if (!i17Var.h() || max > height) {
            i17Var.S.setVisibility(8);
        } else {
            i17Var.S.setVisibility(0);
        }
        i17Var.u(i17Var.S.getVisibility() == 0);
        int l2 = i17Var.l(i17Var.S.getVisibility() == 0);
        int max2 = Math.max(i, min) + l2;
        if (max2 > height) {
            min -= max2 - height;
        } else {
            height = max2;
        }
        i17Var.R.clearAnimation();
        i17Var.V.clearAnimation();
        i17Var.K.clearAnimation();
        LinearLayout linearLayout = i17Var.R;
        boolean z = this.a;
        if (z) {
            i17Var.f(l2, linearLayout);
            i17Var.f(min, i17Var.V);
            i17Var.f(height, i17Var.K);
        } else {
            i17.o(l2, linearLayout);
            i17.o(min, i17Var.V);
            i17.o(height, i17Var.K);
        }
        i17.o(rect.height(), i17Var.I);
        List unmodifiableList = DesugarCollections.unmodifiableList(p27Var.v);
        boolean isEmpty = unmodifiableList.isEmpty();
        ArrayList arrayList = i17Var.X;
        if (isEmpty) {
            arrayList.clear();
            i17Var.W.notifyDataSetChanged();
            return;
        }
        if (new HashSet(arrayList).equals(new HashSet(unmodifiableList))) {
            i17Var.W.notifyDataSetChanged();
            return;
        }
        if (z) {
            OverlayListView overlayListView = i17Var.V;
            h17 h17Var = i17Var.W;
            hashMap = new HashMap();
            int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
            for (int i3 = 0; i3 < overlayListView.getChildCount(); i3++) {
                Object item = h17Var.getItem(firstVisiblePosition + i3);
                View childAt = overlayListView.getChildAt(i3);
                hashMap.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
            }
        } else {
            hashMap = null;
        }
        if (z) {
            Context context = i17Var.s;
            OverlayListView overlayListView2 = i17Var.V;
            h17 h17Var2 = i17Var.W;
            hashMap2 = new HashMap();
            int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
            for (int i4 = 0; i4 < overlayListView2.getChildCount(); i4++) {
                Object item2 = h17Var2.getItem(firstVisiblePosition2 + i4);
                View childAt2 = overlayListView2.getChildAt(i4);
                Bitmap createBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                childAt2.draw(new Canvas(createBitmap));
                hashMap2.put(item2, new BitmapDrawable(context.getResources(), createBitmap));
            }
        } else {
            hashMap2 = null;
        }
        ArrayList arrayList2 = i17Var.X;
        HashSet hashSet = new HashSet(unmodifiableList);
        hashSet.removeAll(arrayList2);
        i17Var.Y = hashSet;
        HashSet hashSet2 = new HashSet(i17Var.X);
        hashSet2.removeAll(unmodifiableList);
        i17Var.Z = hashSet2;
        i17Var.X.addAll(0, i17Var.Y);
        i17Var.X.removeAll(i17Var.Z);
        i17Var.W.notifyDataSetChanged();
        if (z && i17Var.v0) {
            if (i17Var.Z.size() + i17Var.Y.size() > 0) {
                i17Var.V.setEnabled(false);
                i17Var.V.requestLayout();
                i17Var.w0 = true;
                i17Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new c17(i17Var, hashMap, hashMap2));
                return;
            }
        }
        i17Var.Y = null;
        i17Var.Z = null;
    }
}
