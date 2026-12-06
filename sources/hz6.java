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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class hz6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ pz6 b;

    public hz6(pz6 pz6Var, boolean z) {
        this.b = pz6Var;
        this.a = z;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i;
        HashMap hashMap;
        HashMap hashMap2;
        Bitmap bitmap;
        pz6 pz6Var = this.b;
        pz6Var.K.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (pz6Var.w0) {
            pz6Var.x0 = true;
            return;
        }
        x07 x07Var = pz6Var.r;
        int i2 = pz6Var.R.getLayoutParams().height;
        pz6.o(-1, pz6Var.R);
        pz6Var.u(pz6Var.h());
        View decorView = pz6Var.getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(pz6Var.getWindow().getAttributes().width, TLObject.FLAG_30), 0);
        pz6.o(i2, pz6Var.R);
        if (!(pz6Var.L.getDrawable() instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) pz6Var.L.getDrawable()).getBitmap()) == null) {
            i = 0;
        } else {
            i = pz6Var.k(bitmap.getWidth(), bitmap.getHeight());
            pz6Var.L.setScaleType(bitmap.getWidth() >= bitmap.getHeight() ? ImageView.ScaleType.FIT_XY : ImageView.ScaleType.FIT_CENTER);
        }
        int l = pz6Var.l(pz6Var.h());
        int size = pz6Var.X.size();
        int size2 = pz6Var.n() ? DesugarCollections.unmodifiableList(x07Var.v).size() * pz6Var.f0 : 0;
        if (size > 0) {
            size2 += pz6Var.h0;
        }
        int min = Math.min(size2, pz6Var.g0);
        if (!pz6Var.v0) {
            min = 0;
        }
        int max = Math.max(i, min) + l;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int height = rect.height() - (pz6Var.J.getMeasuredHeight() - pz6Var.K.getMeasuredHeight());
        if (i <= 0 || max > height) {
            if (pz6Var.R.getMeasuredHeight() + pz6Var.V.getLayoutParams().height >= pz6Var.K.getMeasuredHeight()) {
                pz6Var.L.setVisibility(8);
            }
            max = min + l;
            i = 0;
        } else {
            pz6Var.L.setVisibility(0);
            pz6.o(i, pz6Var.L);
        }
        if (!pz6Var.h() || max > height) {
            pz6Var.S.setVisibility(8);
        } else {
            pz6Var.S.setVisibility(0);
        }
        pz6Var.u(pz6Var.S.getVisibility() == 0);
        int l2 = pz6Var.l(pz6Var.S.getVisibility() == 0);
        int max2 = Math.max(i, min) + l2;
        if (max2 > height) {
            min -= max2 - height;
        } else {
            height = max2;
        }
        pz6Var.R.clearAnimation();
        pz6Var.V.clearAnimation();
        pz6Var.K.clearAnimation();
        LinearLayout linearLayout = pz6Var.R;
        boolean z = this.a;
        if (z) {
            pz6Var.f(l2, linearLayout);
            pz6Var.f(min, pz6Var.V);
            pz6Var.f(height, pz6Var.K);
        } else {
            pz6.o(l2, linearLayout);
            pz6.o(min, pz6Var.V);
            pz6.o(height, pz6Var.K);
        }
        pz6.o(rect.height(), pz6Var.I);
        List unmodifiableList = DesugarCollections.unmodifiableList(x07Var.v);
        boolean isEmpty = unmodifiableList.isEmpty();
        ArrayList arrayList = pz6Var.X;
        if (isEmpty) {
            arrayList.clear();
            pz6Var.W.notifyDataSetChanged();
            return;
        }
        if (new HashSet(arrayList).equals(new HashSet(unmodifiableList))) {
            pz6Var.W.notifyDataSetChanged();
            return;
        }
        if (z) {
            OverlayListView overlayListView = pz6Var.V;
            oz6 oz6Var = pz6Var.W;
            hashMap = new HashMap();
            int firstVisiblePosition = overlayListView.getFirstVisiblePosition();
            for (int i3 = 0; i3 < overlayListView.getChildCount(); i3++) {
                Object item = oz6Var.getItem(firstVisiblePosition + i3);
                View childAt = overlayListView.getChildAt(i3);
                hashMap.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
            }
        } else {
            hashMap = null;
        }
        if (z) {
            Context context = pz6Var.s;
            OverlayListView overlayListView2 = pz6Var.V;
            oz6 oz6Var2 = pz6Var.W;
            hashMap2 = new HashMap();
            int firstVisiblePosition2 = overlayListView2.getFirstVisiblePosition();
            for (int i4 = 0; i4 < overlayListView2.getChildCount(); i4++) {
                Object item2 = oz6Var2.getItem(firstVisiblePosition2 + i4);
                View childAt2 = overlayListView2.getChildAt(i4);
                Bitmap createBitmap = Bitmap.createBitmap(childAt2.getWidth(), childAt2.getHeight(), Bitmap.Config.ARGB_8888);
                childAt2.draw(new Canvas(createBitmap));
                hashMap2.put(item2, new BitmapDrawable(context.getResources(), createBitmap));
            }
        } else {
            hashMap2 = null;
        }
        ArrayList arrayList2 = pz6Var.X;
        HashSet hashSet = new HashSet(unmodifiableList);
        hashSet.removeAll(arrayList2);
        pz6Var.Y = hashSet;
        HashSet hashSet2 = new HashSet(pz6Var.X);
        hashSet2.removeAll(unmodifiableList);
        pz6Var.Z = hashSet2;
        pz6Var.X.addAll(0, pz6Var.Y);
        pz6Var.X.removeAll(pz6Var.Z);
        pz6Var.W.notifyDataSetChanged();
        if (z && pz6Var.v0) {
            if (pz6Var.Z.size() + pz6Var.Y.size() > 0) {
                pz6Var.V.setEnabled(false);
                pz6Var.V.requestLayout();
                pz6Var.w0 = true;
                pz6Var.V.getViewTreeObserver().addOnGlobalLayoutListener(new jz6(pz6Var, hashMap, hashMap2));
                return;
            }
        }
        pz6Var.Y = null;
        pz6Var.Z = null;
    }
}
