// default package

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ht4 implements LayoutInflater.Factory2 {
    public final st4 a;

    public ht4(st4 st4Var) {
        this.a = st4Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        fu4 g;
        boolean equals = ss4.class.getName().equals(str);
        st4 st4Var = this.a;
        if (equals) {
            return new ss4(context, attributeSet, st4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s99.a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = os4.class.isAssignableFrom(mt4.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    os4 C = resourceId != -1 ? st4Var.C(resourceId) : null;
                    if (C == null && string != null) {
                        C = st4Var.D(string);
                    }
                    if (C == null && id != -1) {
                        C = st4Var.C(id);
                    }
                    if (C == null) {
                        mt4 H = st4Var.H();
                        context.getClassLoader();
                        C = H.a(attributeValue);
                        C.E = true;
                        C.O = resourceId != 0 ? resourceId : id;
                        C.P = id;
                        C.Q = string;
                        C.F = true;
                        C.K = st4Var;
                        qs4 qs4Var = st4Var.w;
                        C.L = qs4Var;
                        Context context2 = qs4Var.b;
                        C.V = true;
                        if ((qs4Var == null ? null : qs4Var.a) != null) {
                            C.V = true;
                        }
                        g = st4Var.a(C);
                        if (st4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + C + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (C.F) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        C.F = true;
                        C.K = st4Var;
                        qs4 qs4Var2 = st4Var.w;
                        C.L = qs4Var2;
                        Context context3 = qs4Var2.b;
                        C.V = true;
                        if ((qs4Var2 == null ? null : qs4Var2.a) != null) {
                            C.V = true;
                        }
                        g = st4Var.g(C);
                        if (st4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + C + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    gu4 gu4Var = hu4.a;
                    hu4.b(new xt4(C, "Attempting to use <fragment> tag to add fragment " + C + " to container " + viewGroup));
                    hu4.a(C).getClass();
                    C.W = viewGroup;
                    g.j();
                    g.i();
                    xpb.d(ah4.y("Fragment ", attributeValue, " did not create a view."));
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
