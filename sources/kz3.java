// default package

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class kz3 extends uoe {
    public final TextView a;
    public final zx3 b;
    public boolean c = true;

    public kz3(TextView textView) {
        this.a = textView;
        this.b = new zx3(textView);
    }

    @Override // uoe
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        if (!this.c) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof zx3) {
                    sparseArray.put(i, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (sparseArray.indexOfKey(i3) < 0) {
                    inputFilterArr2[i2] = inputFilterArr[i3];
                    i2++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i4 = 0;
        while (true) {
            zx3 zx3Var = this.b;
            if (i4 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = zx3Var;
                return inputFilterArr3;
            }
            if (inputFilterArr[i4] == zx3Var) {
                return inputFilterArr;
            }
            i4++;
        }
    }

    @Override // uoe
    public final void b(boolean z) {
        if (z) {
            d();
        }
    }

    @Override // uoe
    public final void c(boolean z) {
        this.c = z;
        d();
        TextView textView = this.a;
        textView.setFilters(a(textView.getFilters()));
    }

    public final void d() {
        TextView textView = this.a;
        TransformationMethod transformationMethod = textView.getTransformationMethod();
        if (this.c) {
            if (!(transformationMethod instanceof rz3) && !(transformationMethod instanceof PasswordTransformationMethod)) {
                transformationMethod = new rz3(transformationMethod);
            }
        } else if (transformationMethod instanceof rz3) {
            transformationMethod = ((rz3) transformationMethod).a;
        }
        textView.setTransformationMethod(transformationMethod);
    }
}
