// default package

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class cr4 implements LayoutInflater.Factory2 {
    public final mr4 a;

    public cr4(mr4 mr4Var) {
        this.a = mr4Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        zr4 g;
        boolean equals = nq4.class.getName().equals(str);
        mr4 mr4Var = this.a;
        if (equals) {
            return new nq4(context, attributeSet, mr4Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j49.a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = jq4.class.isAssignableFrom(gr4.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    jq4 C = resourceId != -1 ? mr4Var.C(resourceId) : null;
                    if (C == null && string != null) {
                        C = mr4Var.D(string);
                    }
                    if (C == null && id != -1) {
                        C = mr4Var.C(id);
                    }
                    if (C == null) {
                        gr4 H = mr4Var.H();
                        context.getClassLoader();
                        C = H.a(attributeValue);
                        C.E = true;
                        C.O = resourceId != 0 ? resourceId : id;
                        C.P = id;
                        C.Q = string;
                        C.F = true;
                        C.K = mr4Var;
                        lq4 lq4Var = mr4Var.w;
                        C.L = lq4Var;
                        Context context2 = lq4Var.b;
                        C.V = true;
                        if ((lq4Var == null ? null : lq4Var.a) != null) {
                            C.V = true;
                        }
                        g = mr4Var.a(C);
                        if (mr4.K(2)) {
                            Log.v("FragmentManager", "Fragment " + C + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (C.F) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        C.F = true;
                        C.K = mr4Var;
                        lq4 lq4Var2 = mr4Var.w;
                        C.L = lq4Var2;
                        Context context3 = lq4Var2.b;
                        C.V = true;
                        if ((lq4Var2 == null ? null : lq4Var2.a) != null) {
                            C.V = true;
                        }
                        g = mr4Var.g(C);
                        if (mr4.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + C + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    as4 as4Var = bs4.a;
                    bs4.b(new rr4(C, "Attempting to use <fragment> tag to add fragment " + C + " to container " + viewGroup));
                    bs4.a(C).getClass();
                    C.W = viewGroup;
                    g.j();
                    g.i();
                    okb.g(te4.y("Fragment ", attributeValue, " did not create a view."));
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
