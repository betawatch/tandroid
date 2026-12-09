// default package

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class l14 extends kte {
    public final TextView a;
    public final a04 b;
    public boolean c = true;

    public l14(TextView textView) {
        this.a = textView;
        this.b = new a04(textView);
    }

    @Override // kte
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        if (!this.c) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof a04) {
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
            a04 a04Var = this.b;
            if (i4 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = a04Var;
                return inputFilterArr3;
            }
            if (inputFilterArr[i4] == a04Var) {
                return inputFilterArr;
            }
            i4++;
        }
    }

    @Override // kte
    public final void b(boolean z) {
        if (z) {
            d();
        }
    }

    @Override // kte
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
            if (!(transformationMethod instanceof s14) && !(transformationMethod instanceof PasswordTransformationMethod)) {
                transformationMethod = new s14(transformationMethod);
            }
        } else if (transformationMethod instanceof s14) {
            transformationMethod = ((s14) transformationMethod).a;
        }
        textView.setTransformationMethod(transformationMethod);
    }
}
