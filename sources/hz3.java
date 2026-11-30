// default package

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class hz3 extends sme {
    public final TextView a;
    public final wx3 b;
    public boolean c = true;

    public hz3(TextView textView) {
        this.a = textView;
        this.b = new wx3(textView);
    }

    @Override // sme
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        if (!this.c) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof wx3) {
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
            wx3 wx3Var = this.b;
            if (i4 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = wx3Var;
                return inputFilterArr3;
            }
            if (inputFilterArr[i4] == wx3Var) {
                return inputFilterArr;
            }
            i4++;
        }
    }

    @Override // sme
    public final void b(boolean z) {
        if (z) {
            d();
        }
    }

    @Override // sme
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
            if (!(transformationMethod instanceof oz3) && !(transformationMethod instanceof PasswordTransformationMethod)) {
                transformationMethod = new oz3(transformationMethod);
            }
        } else if (transformationMethod instanceof oz3) {
            transformationMethod = ((oz3) transformationMethod).a;
        }
        textView.setTransformationMethod(transformationMethod);
    }
}
