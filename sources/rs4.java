// default package

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class rs4 implements LayoutInflater.Factory2 {
    public final bt4 a;

    public rs4(bt4 bt4Var) {
        this.a = bt4Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        ot4 g;
        boolean equals = cs4.class.getName().equals(str);
        bt4 bt4Var = this.a;
        if (equals) {
            return new cs4(context, attributeSet, bt4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d79.a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = yr4.class.isAssignableFrom(vs4.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    yr4 C = resourceId != -1 ? bt4Var.C(resourceId) : null;
                    if (C == null && string != null) {
                        C = bt4Var.D(string);
                    }
                    if (C == null && id != -1) {
                        C = bt4Var.C(id);
                    }
                    if (C == null) {
                        vs4 H = bt4Var.H();
                        context.getClassLoader();
                        C = H.a(attributeValue);
                        C.E = true;
                        C.O = resourceId != 0 ? resourceId : id;
                        C.P = id;
                        C.Q = string;
                        C.F = true;
                        C.K = bt4Var;
                        as4 as4Var = bt4Var.w;
                        C.L = as4Var;
                        Context context2 = as4Var.b;
                        C.V = true;
                        if ((as4Var == null ? null : as4Var.a) != null) {
                            C.V = true;
                        }
                        g = bt4Var.a(C);
                        if (bt4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + C + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (C.F) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        C.F = true;
                        C.K = bt4Var;
                        as4 as4Var2 = bt4Var.w;
                        C.L = as4Var2;
                        Context context3 = as4Var2.b;
                        C.V = true;
                        if ((as4Var2 == null ? null : as4Var2.a) != null) {
                            C.V = true;
                        }
                        g = bt4Var.g(C);
                        if (bt4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + C + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    pt4 pt4Var = qt4.a;
                    qt4.b(new gt4(C, "Attempting to use <fragment> tag to add fragment " + C + " to container " + viewGroup));
                    qt4.a(C).getClass();
                    C.W = viewGroup;
                    g.j();
                    g.i();
                    jnb.g(ig4.y("Fragment ", attributeValue, " did not create a view."));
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
