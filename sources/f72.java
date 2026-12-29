// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class f72 extends mh9 {
    public int d;
    public int n;
    public final /* synthetic */ ChatAttachAlertPhotoLayout r;
    public final Paint a = new Paint();
    public final Paint b = new Paint();
    public float[] c = new float[64];
    public float[] e = new float[32];
    public int[] f = new int[16];
    public float[] h = new float[32];

    public f72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.r = chatAttachAlertPhotoLayout;
    }

    @Override // mh9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float[] fArr;
        int h;
        int i;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.r;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        float f = w22Var.t4 ? w22Var.u4 : Float.NaN;
        float width = recyclerView.getWidth();
        float height = recyclerView.getHeight();
        boolean z = ChatAttachAlertPhotoLayout.T1;
        boolean C0 = chatAttachAlertPhotoLayout.C0();
        Paint paint = this.a;
        if (C0) {
            int childCount = recyclerView.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = recyclerView.getChildAt(i2);
                if (childAt instanceof ei8) {
                    ((ei8) childAt).setSquareFilledByGrid(false);
                }
            }
            if (Float.isNaN(f) || f >= height) {
                return;
            }
            paint.setColor(w22Var.i4);
            canvas.drawRect(0.0f, f, width, height, paint);
            return;
        }
        if (Float.isNaN(f) || f >= height) {
            int childCount2 = recyclerView.getChildCount();
            for (int i3 = 0; i3 < childCount2; i3++) {
                View childAt2 = recyclerView.getChildAt(i3);
                if (childAt2 instanceof ei8) {
                    ((ei8) childAt2).setSquareFilledByGrid(false);
                }
            }
            return;
        }
        paint.setColor(w22Var.i4);
        this.d = 0;
        int childCount3 = recyclerView.getChildCount();
        int i4 = 0;
        while (i4 < childCount3) {
            View childAt3 = recyclerView.getChildAt(i4);
            if (childAt3 instanceof ei8) {
                ei8 ei8Var = (ei8) childAt3;
                float x = childAt3.getX();
                float y = childAt3.getY();
                float width2 = x + childAt3.getWidth();
                float width3 = childAt3.getWidth() + y;
                ai8 ai8Var = ei8Var.a;
                tx5 tx5Var = ei8Var.b;
                i = childCount3;
                boolean z2 = ei8Var.H && ei8Var.getVisibility() == 0 && ei8Var.getAlpha() == 1.0f && ei8Var.getScaleX() == 1.0f && ei8Var.getScaleY() == 1.0f && tx5Var.getVisibility() == 0 && tx5Var.getAlpha() == 1.0f && tx5Var.getScaleX() == 1.0f && tx5Var.getScaleY() == 1.0f && tx5Var.getTranslationX() == 0.0f && tx5Var.getTranslationY() == 0.0f && ai8Var.getVisibility() == 0 && ai8Var.getAlpha() == 1.0f && ai8Var.getLeft() == 0 && ai8Var.getTop() == 0 && ai8Var.getWidth() >= ei8Var.getWidth() && ai8Var.getHeight() >= ei8Var.getWidth();
                int gridSquareColor = z2 ? 0 : ei8Var.getGridSquareColor();
                ei8Var.setSquareFilledByGrid(gridSquareColor != 0);
                if (z2 || gridSquareColor != 0) {
                    if (childAt3.getClipToOutline()) {
                        y += nm.M(16.0f);
                    }
                    float max = Math.max(y, f);
                    float min = Math.min(width3, height);
                    if (min > max && width2 > x) {
                        if (gridSquareColor != 0) {
                            Paint paint2 = this.b;
                            paint2.setColor(gridSquareColor);
                            canvas.drawRect(x, y, width2, Math.min(width3, height), paint2);
                        }
                        float[] fArr2 = this.c;
                        int i5 = (this.d + 1) << 2;
                        if (fArr2.length < i5) {
                            fArr2 = Arrays.copyOf(fArr2, Math.max(i5, fArr2.length << 1));
                        }
                        this.c = fArr2;
                        int i6 = this.d;
                        int i7 = i6 << 2;
                        fArr2[i7] = x;
                        fArr2[i7 + 1] = max;
                        fArr2[i7 + 2] = width2;
                        fArr2[i7 + 3] = min;
                        this.d = i6 + 1;
                    }
                }
            } else {
                i = childCount3;
            }
            i4++;
            childCount3 = i;
        }
        int i8 = this.d;
        if (i8 == 0) {
            canvas.drawRect(0.0f, f, width, height, paint);
            return;
        }
        float[] fArr3 = this.e;
        int i9 = i8 << 1;
        if (fArr3.length < i9) {
            fArr3 = Arrays.copyOf(fArr3, Math.max(i9, fArr3.length << 1));
        }
        this.e = fArr3;
        float f2 = Float.MAX_VALUE;
        float f3 = -3.4028235E38f;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = this.d;
            fArr = this.e;
            if (i10 >= i12) {
                break;
            }
            int i13 = i11 + 1;
            float[] fArr4 = this.c;
            int i14 = i10 << 2;
            int i15 = i14 + 1;
            fArr[i11] = fArr4[i15];
            i11 += 2;
            int i16 = i14 + 3;
            fArr[i13] = fArr4[i16];
            f2 = Math.min(f2, fArr4[i15]);
            f3 = Math.max(f3, this.c[i16]);
            i10++;
        }
        Arrays.sort(fArr, 0, i11);
        if (f2 > f) {
            canvas.drawRect(0.0f, f, width, f2 + 1.0f, paint);
        }
        if (f3 < height) {
            canvas.drawRect(0.0f, f3 - 1.0f, width, height, paint);
            width = width;
            paint = paint;
        }
        this.n = 0;
        int i17 = 0;
        while (true) {
            int i18 = i17 + 1;
            if (i18 >= i11) {
                break;
            }
            float[] fArr5 = this.e;
            float f4 = fArr5[i17];
            float f5 = fArr5[i18];
            if (f5 > f4 && (h = h(f4, f5)) != 0) {
                float f6 = 0.0f;
                int i19 = 0;
                while (i19 <= h) {
                    float f7 = i19 < h ? this.c[this.f[i19] << 2] : width;
                    if (f7 > f6) {
                        float f8 = f6 == 0.0f ? 0.0f : f6 - 1.0f;
                        float f9 = f7 < width ? f7 + 1.0f : width;
                        int i20 = 0;
                        while (true) {
                            int i21 = this.n;
                            float[] fArr6 = this.h;
                            if (i20 < i21) {
                                int i22 = i20 << 2;
                                if (fArr6[i22] == f8 && fArr6[i22 + 1] == f9 && fArr6[i22 + 2] <= f4) {
                                    fArr6[i22 + 3] = f5;
                                    break;
                                }
                                i20++;
                            } else {
                                int i23 = (i21 + 1) << 2;
                                if (fArr6.length < i23) {
                                    fArr6 = Arrays.copyOf(fArr6, Math.max(i23, fArr6.length << 1));
                                }
                                this.h = fArr6;
                                int i24 = this.n;
                                int i25 = i24 << 2;
                                fArr6[i25] = f8;
                                fArr6[i25 + 1] = f9;
                                fArr6[i25 + 2] = f4;
                                fArr6[i25 + 3] = f5;
                                this.n = i24 + 1;
                            }
                        }
                    }
                    if (i19 < h) {
                        f6 = Math.max(f6, this.c[(this.f[i19] << 2) + 2]);
                    }
                    i19++;
                }
                int i26 = 0;
                for (int i27 = 0; i27 < this.n; i27++) {
                    float[] fArr7 = this.h;
                    int i28 = i27 << 2;
                    float f10 = fArr7[i28 + 3];
                    if (f10 < f5) {
                        Paint paint3 = paint;
                        canvas.drawRect(fArr7[i28], fArr7[i28 + 2], fArr7[i28 + 1], f10, paint3);
                        paint = paint3;
                    } else {
                        if (i26 != i27) {
                            System.arraycopy(fArr7, i28, fArr7, i26 << 2, 4);
                        }
                        i26++;
                    }
                }
                this.n = i26;
            }
            i17 = i18;
        }
        for (int i29 = 0; i29 < this.n; i29++) {
            float[] fArr8 = this.h;
            int i30 = i29 << 2;
            Paint paint4 = paint;
            canvas.drawRect(fArr8[i30], fArr8[i30 + 2], fArr8[i30 + 1], fArr8[i30 + 3], paint4);
            paint = paint4;
        }
        int i31 = 0;
        while (true) {
            int i32 = i31 + 1;
            if (i32 >= i11) {
                return;
            }
            float[] fArr9 = this.e;
            float f11 = fArr9[i31];
            float f12 = fArr9[i32];
            if (f12 > f11 && h(f11, f12) == 0) {
                float f13 = width;
                Paint paint5 = paint;
                canvas.drawRect(0.0f, f11 - 1.0f, f13, f12 + 1.0f, paint5);
                width = f13;
                paint = paint5;
            }
            i31 = i32;
        }
    }

    public final int h(float f, float f2) {
        int i = 0;
        for (int i2 = 0; i2 < this.d; i2++) {
            float[] fArr = this.c;
            int i3 = i2 << 2;
            if (fArr[i3 + 1] <= f && fArr[i3 + 3] >= f2) {
                int[] iArr = this.f;
                int i4 = i + 1;
                if (iArr.length < i4) {
                    iArr = Arrays.copyOf(iArr, Math.max(i4, iArr.length << 1));
                }
                this.f = iArr;
                while (i > 0) {
                    float[] fArr2 = this.c;
                    int[] iArr2 = this.f;
                    int i5 = iArr2[i - 1];
                    if (fArr2[i5 << 2] <= fArr2[i3]) {
                        break;
                    }
                    iArr2[i] = i5;
                    i--;
                }
                this.f[i] = i2;
                i = i4;
            }
        }
        return i;
    }
}
