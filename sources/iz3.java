// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class iz3 extends FrameLayout {
    public final /* synthetic */ qz3 E;
    public final Paint a;
    private Path b;
    public Boolean c;
    public boolean d;
    public final SparseArray e;
    public final ArrayList f;
    public final ArrayList h;
    public final ArrayList n;
    public final ArrayList r;
    public final mn s;
    public ImageReceiver w;
    public boolean x;
    public final mn y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iz3(qz3 qz3Var, Context context) {
        super(context);
        this.E = qz3Var;
        this.a = new Paint();
        this.b = new Path();
        this.c = null;
        this.e = new SparseArray();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.r = new ArrayList();
        r53 r53Var = r53.h;
        this.s = new mn(this, 0L, 350L, r53Var);
        this.y = new mn(this, 0L, 320L, r53Var);
    }

    public final void a() {
        hn[] hnVarArr;
        qz3 qz3Var = this.E;
        hx hxVar = qz3Var.q1;
        if (hxVar == null) {
            hnVarArr = new hn[0];
        } else {
            hn[] hnVarArr2 = new hn[hxVar.getChildCount()];
            for (int i = 0; i < hxVar.getChildCount(); i++) {
                View childAt = hxVar.getChildAt(i);
                if (childAt instanceof jz3) {
                    hnVarArr2[i] = ((jz3) childAt).c;
                }
            }
            hnVarArr = hnVarArr2;
        }
        qz3Var.l1 = hn.update(3, this, hnVarArr, (LongSparseArray<wm>) qz3Var.l1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        hz3 hz3Var;
        float f3;
        float f4;
        hn hnVar;
        PorterDuffColorFilter porterDuffColorFilter;
        Canvas canvas2 = canvas;
        qz3 qz3Var = this.E;
        kj2 kj2Var = qz3Var.z1;
        hx hxVar = qz3Var.q1;
        if (this.d) {
            int v0 = brb.v0(brb.h5, qz3Var.J0);
            Paint paint = this.a;
            paint.setColor(v0);
            brb.m(paint);
            this.b.reset();
            float E0 = qz3Var.E0();
            float d = this.s.d(E0 <= ((float) qz3Var.b.getPaddingTop()));
            float f5 = 0.0f;
            float R1 = hm.R1(E0, 0.0f, d);
            if (this.w != null) {
                float L = hm.L(140.0f);
                float L2 = hm.L(20.0f);
                if (R1 < L + L2) {
                    this.x = false;
                }
                f = 20.0f;
                f2 = 2.0f;
                this.w.setAlpha(this.y.d(this.x));
                float alpha = this.w.getAlpha();
                ImageReceiver imageReceiver = this.w;
                if (alpha > 0.0f) {
                    float alpha2 = ((imageReceiver.getAlpha() * 0.4f) + 0.6f) * L;
                    float f6 = (R1 - L2) - (L / 2.0f);
                    float f7 = alpha2 / 2.0f;
                    this.w.i0((getWidth() / 2.0f) - f7, f6 - f7, alpha2, alpha2);
                    this.w.h(canvas2, null);
                } else {
                    imageReceiver.K();
                    this.w = null;
                }
            } else {
                f = 20.0f;
                f2 = 2.0f;
            }
            float f8 = 1.0f;
            float L3 = hm.L((1.0f - d) * 14.0f);
            RectF rectF = hm.P;
            rectF.set(getPaddingLeft(), R1, getWidth() - getPaddingRight(), getBottom() + L3);
            this.b.addRoundRect(rectF, L3, L3, Path.Direction.CW);
            canvas2.drawPath(this.b, paint);
            boolean z = d > 0.5f;
            Boolean bool = this.c;
            if (bool == null || z != bool.booleanValue()) {
                this.c = Boolean.valueOf(z);
                qz3Var.K0(z);
            }
            brb.s0.setColor(brb.v0(brb.zj, qz3Var.J0));
            brb.s0.setAlpha((int) (owe.a(R1 / hm.L(f), 0.0f, 1.0f) * brb.s0.getAlpha()));
            int L4 = hm.L(36.0f);
            float L5 = R1 + hm.L(10.0f);
            rectF.set((getMeasuredWidth() - L4) / 2, L5, (getMeasuredWidth() + L4) / 2, hm.L(4.0f) + L5);
            canvas2.drawRoundRect(rectF, hm.L(f2), hm.L(f2), brb.s0);
            qz3Var.s1.setVisibility((hxVar.canScrollVertically(1) || qz3Var.v1.getVisibility() == 0) ? 0 : 4);
            if (hxVar != null) {
                canvas2.save();
                canvas2.translate(hxVar.getLeft(), hxVar.getY() + 0.0f);
                canvas2.clipRect(0, 0, hxVar.getWidth(), hxVar.getHeight());
                float f9 = 255.0f;
                canvas2.saveLayerAlpha(0.0f, 0.0f, hxVar.getWidth(), hxVar.getHeight(), (int) (hxVar.getAlpha() * 255.0f), 31);
                int i = 0;
                while (true) {
                    sparseArray = this.e;
                    int size = sparseArray.size();
                    arrayList = this.n;
                    if (i >= size) {
                        break;
                    }
                    ArrayList arrayList3 = (ArrayList) sparseArray.valueAt(i);
                    arrayList3.clear();
                    arrayList.add(arrayList3);
                    i++;
                }
                sparseArray.clear();
                int i2 = 0;
                while (i2 < hxVar.getChildCount()) {
                    View childAt = hxVar.getChildAt(i2);
                    if (childAt instanceof jz3) {
                        jz3 jz3Var = (jz3) childAt;
                        if (jz3Var.isPressed()) {
                            float f10 = jz3Var.e;
                            if (f10 != f8) {
                                jz3Var.e = Utilities.i(f10 + 0.16f, f8, f5);
                                jz3Var.invalidate();
                            }
                        }
                        if (qz3Var.l1 == null || (hnVar = jz3Var.c) == null) {
                            f3 = f8;
                        } else {
                            f3 = f8;
                            wm wmVar = (wm) qz3Var.l1.get(hnVar.getDocumentId());
                            if (wmVar != null) {
                                int v02 = brb.v0(brb.G6, qz3Var.J0);
                                if (v02 != qz3Var.O1 || (porterDuffColorFilter = qz3Var.N1) == null) {
                                    qz3Var.O1 = v02;
                                    f4 = f9;
                                    porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN);
                                    qz3Var.N1 = porterDuffColorFilter;
                                } else {
                                    f4 = f9;
                                }
                                wmVar.setColorFilter(porterDuffColorFilter);
                                ArrayList arrayList4 = (ArrayList) sparseArray.get(childAt.getTop());
                                if (arrayList4 == null) {
                                    arrayList4 = !arrayList.isEmpty() ? (ArrayList) te4.l(1, arrayList) : new ArrayList();
                                    sparseArray.put(childAt.getTop(), arrayList4);
                                }
                                arrayList4.add(jz3Var);
                            }
                        }
                        f4 = f9;
                    } else {
                        f3 = f8;
                        f4 = f9;
                        canvas2.save();
                        canvas2.translate(childAt.getLeft(), childAt.getTop());
                        childAt.draw(canvas2);
                        canvas2.restore();
                    }
                    i2++;
                    f8 = f3;
                    f9 = f4;
                    f5 = 0.0f;
                }
                float f11 = f8;
                float f12 = f9;
                ArrayList arrayList5 = this.h;
                arrayList5.clear();
                ArrayList arrayList6 = this.f;
                arrayList5.addAll(arrayList6);
                arrayList6.clear();
                long currentTimeMillis = System.currentTimeMillis();
                int i3 = 0;
                while (true) {
                    int size2 = sparseArray.size();
                    arrayList2 = this.r;
                    if (i3 >= size2) {
                        break;
                    }
                    ArrayList arrayList7 = (ArrayList) sparseArray.valueAt(i3);
                    View view = (View) arrayList7.get(0);
                    hxVar.getClass();
                    int S = RecyclerView.S(view);
                    SparseArray sparseArray2 = sparseArray;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList5.size()) {
                            hz3Var = null;
                            break;
                        } else {
                            if (((hz3) arrayList5.get(i4)).N == S) {
                                hz3Var = (hz3) arrayList5.get(i4);
                                arrayList5.remove(i4);
                                break;
                            }
                            i4++;
                        }
                    }
                    if (hz3Var == null) {
                        if (arrayList2.isEmpty()) {
                            hz3Var = new hz3(this);
                            hz3Var.l(7);
                        } else {
                            hz3Var = (hz3) te4.l(1, arrayList2);
                        }
                        hz3Var.N = S;
                        hz3Var.e();
                    }
                    arrayList6.add(hz3Var);
                    hz3Var.O = arrayList7;
                    canvas2.save();
                    canvas2.translate(0.0f, view.getY() + view.getPaddingTop());
                    hz3 hz3Var2 = hz3Var;
                    Canvas canvas3 = canvas2;
                    hz3Var2.a(canvas3, currentTimeMillis, getMeasuredWidth(), view.getMeasuredHeight() - view.getPaddingBottom(), 1.0f);
                    canvas2 = canvas3;
                    canvas2.restore();
                    i3++;
                    sparseArray = sparseArray2;
                }
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    if (arrayList2.size() < 3) {
                        arrayList2.add((hz3) arrayList5.get(i5));
                        ((hz3) arrayList5.get(i5)).O = null;
                        ((hz3) arrayList5.get(i5)).k();
                    } else {
                        ((hz3) arrayList5.get(i5)).f();
                    }
                }
                arrayList5.clear();
                canvas2.restore();
                canvas2.restore();
                if (hxVar.getAlpha() < f11) {
                    int width = getWidth() / 2;
                    int height = (getHeight() + ((int) L5)) / 2;
                    int L6 = hm.L(16.0f);
                    kj2Var.setAlpha((int) ((f11 - hxVar.getAlpha()) * f12));
                    kj2Var.setBounds(width - L6, height - L6, width + L6, height + L6);
                    kj2Var.draw(canvas2);
                    invalidate();
                }
            }
            super.dispatchDraw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            qz3 qz3Var = this.E;
            if (y < qz3Var.E0() - hm.L(6.0f)) {
                qz3Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d = true;
        ImageReceiver imageReceiver = this.w;
        if (imageReceiver != null) {
            imageReceiver.I();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ArrayList arrayList;
        super.onDetachedFromWindow();
        int i = 0;
        this.d = false;
        int i2 = 0;
        while (true) {
            arrayList = this.f;
            if (i2 >= arrayList.size()) {
                break;
            }
            ((hz3) arrayList.get(i2)).f();
            i2++;
        }
        while (true) {
            ArrayList arrayList2 = this.r;
            if (i >= arrayList2.size()) {
                break;
            }
            ((hz3) arrayList2.get(i)).f();
            i++;
        }
        arrayList.clear();
        hn.release(this, (LongSparseArray<wm>) this.E.l1);
        ImageReceiver imageReceiver = this.w;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
    }
}
