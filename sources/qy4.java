// default package

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qy4 implements LayoutInflater.Factory2 {
    public final az4 a;

    public qy4(az4 az4Var) {
        this.a = az4Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        nz4 g;
        boolean equals = by4.class.getName().equals(str);
        az4 az4Var = this.a;
        if (equals) {
            return new by4(context, attributeSet, az4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ji9.a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = xx4.class.isAssignableFrom(uy4.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    xx4 C = resourceId != -1 ? az4Var.C(resourceId) : null;
                    if (C == null && string != null) {
                        C = az4Var.D(string);
                    }
                    if (C == null && id != -1) {
                        C = az4Var.C(id);
                    }
                    if (C == null) {
                        uy4 H = az4Var.H();
                        context.getClassLoader();
                        C = H.a(attributeValue);
                        C.H = true;
                        C.R = resourceId != 0 ? resourceId : id;
                        C.S = id;
                        C.T = string;
                        C.I = true;
                        C.N = az4Var;
                        zx4 zx4Var = az4Var.w;
                        C.O = zx4Var;
                        Context context2 = zx4Var.b;
                        C.Y = true;
                        if ((zx4Var == null ? null : zx4Var.a) != null) {
                            C.Y = true;
                        }
                        g = az4Var.a(C);
                        if (az4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + C + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (C.I) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        C.I = true;
                        C.N = az4Var;
                        zx4 zx4Var2 = az4Var.w;
                        C.O = zx4Var2;
                        Context context3 = zx4Var2.b;
                        C.Y = true;
                        if ((zx4Var2 == null ? null : zx4Var2.a) != null) {
                            C.Y = true;
                        }
                        g = az4Var.g(C);
                        if (az4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + C + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    oz4 oz4Var = pz4.a;
                    pz4.b(new fz4(C, "Attempting to use <fragment> tag to add fragment " + C + " to container " + viewGroup));
                    pz4.a(C).getClass();
                    C.Z = viewGroup;
                    g.j();
                    g.i();
                    ujd.b(cz6.n("Fragment ", attributeValue, " did not create a view."));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
