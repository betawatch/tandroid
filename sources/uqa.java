// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class uqa extends xpa {
    public final HashSet l3;
    public final ArrayList m3;
    public final ArrayList n3;
    public final ArrayList o3;
    public TextPaint p3;
    public StaticLayout q3;
    public float r3;
    public float s3;
    public ojc t3;
    public int u3;
    public final ArrayList v3;

    public uqa(Context context) {
        super(context, null);
        this.l3 = new HashSet();
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new ArrayList();
        this.v3 = new ArrayList();
    }

    public abstract boolean H1();

    public boolean I1() {
        return true;
    }

    public boolean J1() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:205:0x0114, code lost:
    
        if (getAnimateToColumnsCount() > getColumnsCount()) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00fd, code lost:
    
        if (getAnimateToColumnsCount() >= getColumnsCount()) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0116, code lost:
    
        r23 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03ba A[SYNTHETIC] */
    @Override // ye9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        float f3;
        float f4;
        float f5;
        int i6;
        float f6;
        float f7;
        boolean z;
        int i7;
        Float valueOf = Float.valueOf(1.0f);
        ge9 movingAdapter = getMovingAdapter();
        ge9 supportingAdapter = getSupportingAdapter();
        if (!J1() || getAdapter() != movingAdapter) {
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                View childAt = getChildAt(i8);
                int S = era.S(childAt);
                float floatValue = (S == 0 || getMessageAlphaEnter() == null || getMessageAlphaEnter().get(S, null) == null) ? 1.0f : getMessageAlphaEnter().get(S, valueOf).floatValue();
                if (childAt instanceof wma) {
                    ((wma) childAt).setEnterAnimationAlpha(floatValue);
                } else if (childAt instanceof rma) {
                    ((rma) childAt).setEnterAnimationAlpha(floatValue);
                }
            }
            super.dispatchDraw(canvas);
            return;
        }
        float measuredHeight = getMeasuredHeight();
        boolean H1 = H1();
        HashSet hashSet = this.l3;
        ArrayList arrayList = this.n3;
        ArrayList arrayList2 = this.o3;
        ArrayList arrayList3 = this.m3;
        ArrayList arrayList4 = this.v3;
        if (H1) {
            int i9 = -1;
            int i10 = -1;
            f2 = 1.0f;
            int i11 = -1;
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                int S2 = RecyclerView.S(getChildAt(i12));
                if (S2 >= 0 && (S2 > i10 || i10 == -1)) {
                    i10 = S2;
                }
                if (S2 >= 0 && (S2 < i11 || i11 == -1)) {
                    i11 = S2;
                }
            }
            i2 = -1;
            int i13 = 0;
            while (true) {
                f = measuredHeight;
                if (i13 >= getSupportingListView().getChildCount()) {
                    break;
                }
                xpa supportingListView = getSupportingListView();
                View childAt2 = getSupportingListView().getChildAt(i13);
                supportingListView.getClass();
                int S3 = RecyclerView.S(childAt2);
                int i14 = i11;
                if (S3 >= 0 && (S3 > i9 || i9 == -1)) {
                    i9 = S3;
                }
                if (S3 >= 0 && (S3 < i2 || i2 == -1)) {
                    i2 = S3;
                }
                i13++;
                i11 = i14;
                measuredHeight = f;
            }
            i3 = i11;
            if (i3 < 0 || i2 < 0 || getPinchCenterPosition() < 0) {
                i7 = 0;
                i4 = 0;
            } else {
                int i15 = i9;
                int ceil = (int) Math.ceil(movingAdapter.b() / getColumnsCount());
                int i16 = i10;
                int ceil2 = (int) Math.ceil(movingAdapter.b() / getAnimateToColumnsCount());
                int pinchCenterPosition = ((getPinchCenterPosition() / getAnimateToColumnsCount()) - (i2 / getAnimateToColumnsCount())) - ((getPinchCenterPosition() / getColumnsCount()) - (i3 / getColumnsCount()));
                i4 = (i3 / getColumnsCount()) - pinchCenterPosition < 0 ? pinchCenterPosition : pinchCenterPosition;
                if ((i2 / getAnimateToColumnsCount()) + i4 < 0) {
                }
                if (((i15 / getColumnsCount()) + i4 >= ceil && getAnimateToColumnsCount() > getColumnsCount()) || ((i16 / getAnimateToColumnsCount()) - i4 >= ceil2 && getAnimateToColumnsCount() < getColumnsCount())) {
                    i4 = 0;
                }
                i7 = (int) ((getAnimateToColumnsCount() - getColumnsCount()) * ((getPinchCenterPosition() % getColumnsCount()) / (getColumnsCount() - 1)));
            }
            arrayList4.clear();
            hashSet.clear();
            arrayList3.clear();
            arrayList.clear();
            arrayList2.clear();
            this.u3 = 0;
            for (int i17 = 0; i17 < getSupportingListView().getChildCount(); i17++) {
                View childAt3 = getSupportingListView().getChildAt(i17);
                if (childAt3.getTop() <= getMeasuredHeight() && childAt3.getBottom() >= 0) {
                    if (childAt3 instanceof hra) {
                        arrayList4.add((hra) childAt3);
                    } else if (childAt3 instanceof TextView) {
                        this.u3++;
                    }
                }
            }
            arrayList3.addAll(arrayList4);
            fe9 fastScroll = getFastScroll();
            if (fastScroll != null && fastScroll.getTag() != null) {
                float H = movingAdapter.H(this);
                float H2 = supportingAdapter.H(getSupportingListView());
                float f8 = movingAdapter.E(this) ? 1.0f : 0.0f;
                float f9 = supportingAdapter.E(getSupportingListView()) ? 1.0f : 0.0f;
                fastScroll.setProgress((getChangeColumnsProgress() * H2) + ((1.0f - getChangeColumnsProgress()) * H));
                fastScroll.setVisibilityAlpha((getChangeColumnsProgress() * f9) + ((1.0f - getChangeColumnsProgress()) * f8));
            }
            i = i7;
        } else {
            f = measuredHeight;
            f2 = 1.0f;
            i = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
        }
        int i18 = 0;
        while (i18 < getChildCount()) {
            View childAt4 = getChildAt(i18);
            if (childAt4.getTop() > getMeasuredHeight() || childAt4.getBottom() < 0) {
                if (childAt4 instanceof hra) {
                    hra hraVar = (hra) getChildAt(i18);
                    hraVar.w = null;
                    hraVar.T = 0.0f;
                    hraVar.U = 0.0f;
                    hraVar.setTranslationX(0.0f);
                    hraVar.setTranslationY(0.0f);
                    hraVar.j(!H1(), 1.0f);
                }
            } else if (childAt4 instanceof hra) {
                hra hraVar2 = (hra) getChildAt(i18);
                G1(hraVar2);
                ca7 messageObject = hraVar2.getMessageObject();
                if (messageObject == null || getMessageAlphaEnter() == null) {
                    f6 = 2.0f;
                } else {
                    f6 = 2.0f;
                    if (getMessageAlphaEnter().get(messageObject.f1(), null) != null) {
                        f7 = getMessageAlphaEnter().get(messageObject.f1(), valueOf).floatValue();
                        boolean H12 = H1();
                        if (hraVar2.x != f7) {
                            hraVar2.x = f7;
                            if (!H12) {
                                hraVar2.invalidate();
                            }
                        }
                        if (H1()) {
                            int a = (((fb5) hraVar2.getLayoutParams()).a() % getColumnsCount()) + i;
                            int animateToColumnsCount = (getAnimateToColumnsCount() * (((((fb5) hraVar2.getLayoutParams()).a() - i3) / getColumnsCount()) + i4)) + a + this.u3;
                            if (a >= 0 && a < getAnimateToColumnsCount() && animateToColumnsCount >= 0 && animateToColumnsCount < arrayList4.size()) {
                                float U1 = am.U1(f2, (((hra) arrayList4.get(animateToColumnsCount)).getMeasuredWidth() - am.O(f6)) / (hraVar2.getMeasuredWidth() - am.O(f6)), getChangeColumnsProgress());
                                float left = hraVar2.getLeft();
                                float top = hraVar2.getTop();
                                float left2 = ((hra) arrayList4.get(animateToColumnsCount)).getLeft();
                                float top2 = ((hra) arrayList4.get(animateToColumnsCount)).getTop();
                                hraVar2.setPivotX(0.0f);
                                hraVar2.setPivotY(0.0f);
                                hraVar2.j(!H1(), U1);
                                hraVar2.setTranslationX(getChangeColumnsProgress() * (left2 - left));
                                hraVar2.setTranslationY(getChangeColumnsProgress() * (top2 - top));
                                hra hraVar3 = (hra) arrayList4.get(animateToColumnsCount);
                                float changeColumnsProgress = getChangeColumnsProgress();
                                int animateToColumnsCount2 = getAnimateToColumnsCount();
                                hraVar2.w = hraVar3;
                                hraVar2.T = changeColumnsProgress;
                                hraVar2.U = animateToColumnsCount2;
                                hashSet.add((hra) arrayList4.get(animateToColumnsCount));
                                arrayList2.add(hraVar2);
                                canvas.save();
                                canvas.translate(hraVar2.getX(), hraVar2.getY());
                                hraVar2.draw(canvas);
                                canvas.restore();
                                if (hraVar2.getY() < f) {
                                    f = hraVar2.getY();
                                }
                                z = true;
                                if (!z) {
                                    if (H1()) {
                                        arrayList.add(hraVar2);
                                    }
                                    hraVar2.w = null;
                                    hraVar2.T = 0.0f;
                                    hraVar2.U = 0.0f;
                                    hraVar2.setTranslationX(0.0f);
                                    hraVar2.setTranslationY(0.0f);
                                    hraVar2.j(!H1(), 1.0f);
                                }
                            }
                        }
                        z = false;
                        if (!z) {
                        }
                    }
                }
                f7 = f2;
                boolean H122 = H1();
                if (hraVar2.x != f7) {
                }
                if (H1()) {
                }
                z = false;
                if (!z) {
                }
            }
            i18++;
            f2 = 1.0f;
        }
        float f10 = 1.25f;
        float f11 = 255.0f;
        if (H1() && !arrayList3.isEmpty()) {
            float changeColumnsProgress2 = getChangeColumnsProgress() + ((1.0f - getChangeColumnsProgress()) * (getAnimateToColumnsCount() / getColumnsCount()));
            float changeColumnsProgress3 = getChangeColumnsProgress() + ((1.0f - getChangeColumnsProgress()) * (((getMeasuredWidth() / getColumnsCount()) - am.O(2.0f)) / ((getMeasuredWidth() / getAnimateToColumnsCount()) - am.O(2.0f))));
            float measuredWidth = getMeasuredWidth() / getColumnsCount();
            float measuredWidth2 = getMeasuredWidth() / getAnimateToColumnsCount();
            float ceil3 = (float) (((Math.ceil(getMeasuredWidth() / getAnimateToColumnsCount()) - am.O(2.0f)) * changeColumnsProgress3) + am.O(2.0f));
            if (I1()) {
                ceil3 *= 1.25f;
            }
            float f12 = ceil3;
            int i19 = 0;
            while (i19 < arrayList3.size()) {
                hra hraVar4 = (hra) arrayList3.get(i19);
                if (hashSet.contains(hraVar4)) {
                    f5 = changeColumnsProgress3;
                    i6 = i19;
                    f4 = f10;
                } else {
                    hraVar4.w = null;
                    hraVar4.T = 0.0f;
                    hraVar4.U = 0.0f;
                    int a2 = ((fb5) hraVar4.getLayoutParams()).a() % getAnimateToColumnsCount();
                    int i20 = a2 - i;
                    int a3 = ((((fb5) hraVar4.getLayoutParams()).a() - i2) / getAnimateToColumnsCount()) - i4;
                    canvas.save();
                    f4 = f10;
                    canvas.translate((getChangeColumnsProgress() * a2 * measuredWidth2) + ((1.0f - getChangeColumnsProgress()) * i20 * measuredWidth), (a3 * f12) + f);
                    hraVar4.j(!H1(), changeColumnsProgress3);
                    if (i20 < getColumnsCount()) {
                        f5 = changeColumnsProgress3;
                        i6 = i19;
                        canvas.saveLayerAlpha(0.0f, 0.0f, hraVar4.getMeasuredWidth() * changeColumnsProgress2, hraVar4.getMeasuredHeight() * changeColumnsProgress2, (int) (getChangeColumnsProgress() * 255.0f), 31);
                        hraVar4.draw(canvas);
                        canvas.restore();
                    } else {
                        f5 = changeColumnsProgress3;
                        i6 = i19;
                        hraVar4.draw(canvas);
                    }
                    canvas.restore();
                }
                i19 = i6 + 1;
                f10 = f4;
                changeColumnsProgress3 = f5;
            }
        }
        float f13 = f10;
        super.dispatchDraw(canvas);
        if (H1()) {
            float changeColumnsProgress4 = (1.0f - getChangeColumnsProgress()) + (getChangeColumnsProgress() * (getColumnsCount() / getAnimateToColumnsCount()));
            float changeColumnsProgress5 = (1.0f - getChangeColumnsProgress()) + (getChangeColumnsProgress() * (((getMeasuredWidth() / getAnimateToColumnsCount()) - am.O(2.0f)) / ((getMeasuredWidth() / getColumnsCount()) - am.O(2.0f))));
            float ceil4 = (float) (((Math.ceil(getMeasuredWidth() / getColumnsCount()) - am.O(2.0f)) * changeColumnsProgress5) + am.O(2.0f));
            if (I1()) {
                ceil4 *= f13;
            }
            float f14 = ceil4;
            float measuredWidth3 = getMeasuredWidth() / getColumnsCount();
            float measuredWidth4 = getMeasuredWidth() / getAnimateToColumnsCount();
            int i21 = 0;
            while (i21 < arrayList.size()) {
                hra hraVar5 = (hra) arrayList.get(i21);
                int a4 = ((fb5) hraVar5.getLayoutParams()).a() % getColumnsCount();
                int a5 = ((((fb5) hraVar5.getLayoutParams()).a() - i3) / getColumnsCount()) + i4;
                int i22 = a4 + i;
                canvas.save();
                hraVar5.j(!H1(), changeColumnsProgress5);
                canvas.translate((getChangeColumnsProgress() * i22 * measuredWidth4) + ((1.0f - getChangeColumnsProgress()) * a4 * measuredWidth3), (a5 * f14) + f);
                if (i22 < getAnimateToColumnsCount()) {
                    i5 = i21;
                    f3 = f11;
                    canvas.saveLayerAlpha(0.0f, 0.0f, hraVar5.getMeasuredWidth() * changeColumnsProgress4, hraVar5.getMeasuredHeight() * changeColumnsProgress4, (int) ((1.0f - getChangeColumnsProgress()) * f11), 31);
                    hraVar5.draw(canvas);
                    canvas.restore();
                } else {
                    i5 = i21;
                    f3 = f11;
                    hraVar5.draw(canvas);
                }
                canvas.restore();
                i21 = i5 + 1;
                f11 = f3;
            }
            float f15 = f11;
            if (arrayList2.isEmpty()) {
                return;
            }
            canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (getChangeColumnsProgress() * f15), 31);
            for (int i23 = 0; i23 < arrayList2.size(); i23++) {
                hra hraVar6 = (hra) arrayList2.get(i23);
                if (hraVar6.w != null) {
                    canvas.save();
                    canvas.translate(hraVar6.getX(), hraVar6.getY());
                    hraVar6.w.j(false, ((hraVar6.getMeasuredWidth() - am.M(2.0f)) * hraVar6.y) / (hraVar6.w.getMeasuredWidth() - am.M(2.0f)));
                    hraVar6.w.draw(canvas);
                    canvas.restore();
                }
            }
            canvas.restore();
        }
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ge9 movingAdapter = getMovingAdapter();
        if (J1() && getAdapter() == movingAdapter && H1() && (view instanceof hra)) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public int getAnimateToColumnsCount() {
        return 3;
    }

    public float getChangeColumnsProgress() {
        return 0.0f;
    }

    public int getColumnsCount() {
        return 3;
    }

    public SparseArray<Float> getMessageAlphaEnter() {
        return null;
    }

    public ge9 getMovingAdapter() {
        return null;
    }

    public int getPinchCenterPosition() {
        return 0;
    }

    public ge9 getSupportingAdapter() {
        return null;
    }

    public xpa getSupportingListView() {
        return null;
    }

    public void G1(hra hraVar) {
    }

    public uqa(Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.l3 = new HashSet();
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new ArrayList();
        this.v3 = new ArrayList();
    }
}
