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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class qy6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ yy6 b;

    public qy6(yy6 yy6Var, boolean z) {
        this.b = yy6Var;
        this.a = z;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i;
        HashMap hashMap;
        HashMap hashMap2;
        Bitmap bitmap;
        yy6 yy6Var = this.b;
        yy6Var.K.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (yy6Var.w0) {
            yy6Var.x0 = true;
            return;
        }
        g07 g07Var = yy6Var.r;
        int i2 = yy6Var.R.getLayoutParams().height;
        yy6.o(-1, yy6Var.R);
        yy6Var.u(yy6Var.h());
        View decorView = yy6Var.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(yy6Var.getWindow().getAttributes().width, TLObject.FLAG_30), 0);
        yy6.o(i2, yy6Var.R);
        if (!(yy6Var.L.getDrawable() instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) yy6Var.L.getDrawable()).getBitmap()) == null) {
            i = 0;
        } else {
            i = yy6Var.k(bitmap.getWidth(), bitmap.getHeight());
            yy6Var.L.setScaleType(bitmap.getWidth() >= bitmap.getHeight() ? ImageView.ScaleType.FIT_XY : ImageView.ScaleType.FIT_CENTER);
        }
        int l = yy6Var.l(yy6Var.h());
        int size = yy6Var.X.size();
        int size2 = yy6Var.n() ? DesugarCollections.unmodifiableList(g07Var.v).size() * yy6Var.f0 : 0;
        if (size > 0) {
            size2 += yy6Var.h0;
        }
        int min = Math.min(size2, yy6Var.g0);
        if (!yy6Var.v0) {
            min = 0;
        }
        int max = Math.max(i, min) + l;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int height = rect.height() - (yy6Var.J.getMeasuredHeight() - yy6Var.K.getMeasuredHeight());
        if (i <= 0 || max > height) {
            if (yy6Var.R.getMeasuredHeight() + yy6Var.V.getLayoutParams().height >= yy6Var.K.getMeasuredHeight()) {
                yy6Var.L.setVisibility(8);
            }
            max = min + l;
            i = 0;
        } else {
            yy6Var.L.setVisibility(0);
            yy6.o(i, yy6Var.L);
        }
        if (!yy6Var.h() || max > height) {
            yy6Var.S.setVisibility(8);
        } else {
            yy6Var.S.setVisibility(0);
        }
        yy6Var.u(yy6Var.S.getVisibility() == 0);
        int l2 = yy6Var.l(yy6Var.S.getVisibility() == 0);
        int max2 = Math.max(i, min) + l2;
        if (max2 > height) {
            min -= max2 - height;
        } else {
            height = max2;
        }
        yy6Var.R.clearAnimation();
        yy6Var.V.clearAnimation();
        yy6Var.K.clearAnimation();
        LinearLayout linearLayout = yy6Var.R;
        boolean z = this.a;
        if (z) {
            yy6Var.f(l2, linearLayout);
            yy6Var.f(min, yy6Var.V);
            yy6Var.f(height, yy6Var.K);
        } else {
            yy6.o(l2, linearLayout);
            yy6.o(min, yy6Var.V);
            yy6.o(height, yy6Var.K);
        }
        yy6.o(rect.height(), yy6Var.I);
        List unmodifiableList = DesugarCollections.unmodifiableList(g07Var.v);
        boolean isEmpty = unmodifiableList.isEmpty();
        ArrayList arrayList = yy6Var.X;
        if (isEmpty) {
            arrayList.clear();
            yy6Var.W.notifyDataSetChanged();
            return;
        }
        if (new HashSet(arrayList).equals(new HashSet(unmodifiableList))) {
            yy6Var.W.notifyDataSetChanged();
            return;
        }
        if (z) {
            OverlayListView overlayListView = yy6Var.V;
            xy6 xy6Var = yy6Var.W;
            hashMap = new HashMap();
            int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
            for (int i3 = 0; i3 < overlayListView.getChildCount(); i3++) {
                Object item = xy6Var.getItem(firstVisiblePosition + i3);
                View childAt = overlayListView.getChildAt(i3);
                hashMap.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
            }
        } else {
            hashMap = null;
        }
        if (z) {
            Context context = yy6Var.s;
            OverlayListView overlayListView2 = yy6Var.V;
            xy6 xy6Var2 = yy6Var.W;
            hashMap2 = new HashMap();
            int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
            for (int i4 = 0; i4 < overlayListView2.getChildCount(); i4++) {
                Object item2 = xy6Var2.getItem(firstVisiblePosition2 + i4);
                View childAt2 = overlayListView2.getChildAt(i4);
                Bitmap createBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                childAt2.draw(new Canvas(createBitmap));
                hashMap2.put(item2, new BitmapDrawable(context.getResources(), createBitmap));
            }
        } else {
            hashMap2 = null;
        }
        ArrayList arrayList2 = yy6Var.X;
        HashSet hashSet = new HashSet(unmodifiableList);
        hashSet.removeAll(arrayList2);
        yy6Var.Y = hashSet;
        HashSet hashSet2 = new HashSet(yy6Var.X);
        hashSet2.removeAll(unmodifiableList);
        yy6Var.Z = hashSet2;
        yy6Var.X.addAll(0, yy6Var.Y);
        yy6Var.X.removeAll(yy6Var.Z);
        yy6Var.W.notifyDataSetChanged();
        if (z && yy6Var.v0) {
            if (yy6Var.Z.size() + yy6Var.Y.size() > 0) {
                yy6Var.V.setEnabled(false);
                yy6Var.V.requestLayout();
                yy6Var.w0 = true;
                yy6Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new sy6(yy6Var, hashMap, hashMap2));
                return;
            }
        }
        yy6Var.Y = null;
        yy6Var.Z = null;
    }
}
