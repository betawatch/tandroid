// default package

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class jt4 implements LayoutInflater.Factory2 {
    public final ut4 a;

    public jt4(ut4 ut4Var) {
        this.a = ut4Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        hu4 g;
        boolean equals = us4.class.getName().equals(str);
        ut4 ut4Var = this.a;
        if (equals) {
            return new us4(context, attributeSet, ut4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ba9.a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = qs4.class.isAssignableFrom(ot4.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    qs4 C = resourceId != -1 ? ut4Var.C(resourceId) : null;
                    if (C == null && string != null) {
                        C = ut4Var.D(string);
                    }
                    if (C == null && id != -1) {
                        C = ut4Var.C(id);
                    }
                    if (C == null) {
                        ot4 H = ut4Var.H();
                        context.getClassLoader();
                        C = H.a(attributeValue);
                        C.E = true;
                        C.O = resourceId != 0 ? resourceId : id;
                        C.P = id;
                        C.Q = string;
                        C.F = true;
                        C.K = ut4Var;
                        ss4 ss4Var = ut4Var.w;
                        C.L = ss4Var;
                        Context context2 = ss4Var.b;
                        C.V = true;
                        if ((ss4Var == null ? null : ss4Var.a) != null) {
                            C.V = true;
                        }
                        g = ut4Var.a(C);
                        if (ut4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + C + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (C.F) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        C.F = true;
                        C.K = ut4Var;
                        ss4 ss4Var2 = ut4Var.w;
                        C.L = ss4Var2;
                        Context context3 = ss4Var2.b;
                        C.V = true;
                        if ((ss4Var2 == null ? null : ss4Var2.a) != null) {
                            C.V = true;
                        }
                        g = ut4Var.g(C);
                        if (ut4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + C + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    iu4 iu4Var = ju4.a;
                    ju4.b(new zt4(C, "Attempting to use <fragment> tag to add fragment " + C + " to container " + viewGroup));
                    ju4.a(C).getClass();
                    C.W = viewGroup;
                    g.j();
                    g.i();
                    bqb.d(bh4.y("Fragment ", attributeValue, " did not create a view."));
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
